package com.computerstore;

import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class MainApp extends JPanel {

    private final int[] snowX = new int[30];
    private final int[] snowY = new int[30];
    private final Random random = new Random();

    public MainApp() {
        setPreferredSize(new Dimension(900, 600));

        for (int i = 0; i < snowX.length; i++) {
            snowX[i] = random.nextInt(900);
            snowY[i] = random.nextInt(600);
        }

        Timer timer = new Timer(40, e -> {
            for (int i = 0; i < snowY.length; i++) {
                snowY[i] += 4;

                if (snowY[i] > 600) {
                    snowY[i] = 0;
                    snowX[i] = random.nextInt(900);
                }
            }

            repaint();
        });

        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        // фон
        g2.setColor(new Color(20, 40, 90));
        g2.fillRect(0, 0, getWidth(), getHeight());

        // снег на земле
        g2.setColor(Color.WHITE);
        g2.fillRect(0, 500, getWidth(), 100);

        // заголовок
        g2.setFont(new Font("Arial", Font.BOLD, 32));
        g2.drawString("Новогодние скидки на компьютерную технику!", 100, 100);

        // логотип магазина
        g2.setFont(new Font("Arial", Font.BOLD, 28));
        g2.setColor(Color.YELLOW);
        g2.drawString("COMPUTER STORE", 30, 50);

        // ноутбук
        g2.setColor(Color.DARK_GRAY);
        g2.fillRoundRect(120, 250, 220, 130, 20, 20);

        g2.setColor(new Color(100, 180, 255));
        g2.fillRect(140, 270, 180, 90);

        g2.setColor(Color.GRAY);
        g2.fillRoundRect(100, 380, 260, 20, 10, 10);

        // текст на ноутбуке
        g2.setColor(Color.WHITE);
        g2.drawString("SALE -30%", 180, 320);

        // елка
        g2.setColor(new Color(20, 120, 40));
        int[] x1 = {700, 760, 820};
        int[] y1 = {340, 220, 340};
        g2.fillPolygon(x1, y1, 3);

        int[] x2 = {715, 760, 805};
        int[] y2 = {400, 280, 400};
        g2.fillPolygon(x2, y2, 3);

        g2.setColor(new Color(120, 70, 20));
        g2.fillRect(745, 400, 30, 70);

        // снежинки
        g2.setColor(Color.WHITE);
        for (int i = 0; i < snowX.length; i++) {
            g2.fillOval(snowX[i], snowY[i], 10, 10);
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Интернет-магазин компьютерной техники");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setContentPane(new MainApp());
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}