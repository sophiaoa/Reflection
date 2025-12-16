package org.example;
import java.lang.reflect.Field;
import java.util.Scanner;

public class Reflection {
    static void main(String[] args) {
        try {
            // Частина 1: Рядок як літерал (створений в коді)
            System.out.println("=== СПОСІБ 1: Рядок-літерал ===");
            String strLiteral = "Hello";
            System.out.println("До зміни: " + strLiteral);

            // Викликаємо наш метод для "зламу"
            changeStringValue(strLiteral, "Bye!!");

            System.out.println("Після зміни: " + strLiteral);

            // Оскільки ми змінили сам оригінал "Hello" в пам'яті,
            // навіть новий рядок "Hello" тепер буде "Bye!!"
            System.out.println("Новий рядок \"Hello\" тепер теж: " + "Hello");

            // Частина 2: Рядок введений з клавіатури
            System.out.println("\n=== СПОСІБ 2: Введення з клавіатури ===");
            Scanner scanner = new Scanner(System.in);

            System.out.print("Введіть будь-яке слово: ");
            String strInput = scanner.nextLine();

            System.out.print("Введіть на що змінити це слово: ");
            String replacement = scanner.nextLine();

            System.out.println("До зміни: " + strInput);

            // Міняємо введене слово на нове
            changeStringValue(strInput, replacement);

            System.out.println("Після зміни: " + strInput);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Метод, який використовує рефлексію
    private static void changeStringValue(String target, String newValue) throws Exception {
        // Отримуємо доступ до класу String
        Field valueField = String.class.getDeclaredField("value");

        // Дозволяємо доступ до приватного поля (вимикаємо захист)
        valueField.setAccessible(true);

        // Беремо байти нового рядка
        byte[] newBytes = newValue.getBytes();

        // Записуємо нові байти в старий рядок
        valueField.set(target, newBytes);
    }
}
