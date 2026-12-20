/*
 * File: App.java
 * Author: Szabó Balázs
 * Copyright: 2026, Szabó Balázs
 * Group: 2026/27 SZOFT II/E
 * Date: 2026-12-20
 * Github: https://github.com
 * Licenc: MIT
 */

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        System.out.println("Feladat 0301 - Kor alaku kup terfogatanak szamitasa");
        System.out.println("Keszito: Szabo Balazs (2026/27 SZOFT II/E)");

        Scanner scanner = new Scanner(System.in);

        System.out.print("Sugar (r): ");
        double radius = Double.parseDouble(scanner.nextLine().replace(",", "."));

        System.out.print("Magassag (h): ");
        double height = Double.parseDouble(scanner.nextLine().replace(",", "."));

        double volume = (1.0 / 3.0) * Math.pow(radius, 2) * Math.PI * height;

        System.out.printf("A kup terfogata: %.2f\n", volume);

        scanner.close();
    }
}
