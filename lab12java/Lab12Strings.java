import java.util.*;

public class Lab12Strings {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите строку: ");
        String input = scanner.nextLine();

        // 1. Длина строки
        System.out.println("Длина строки: " + input.length());

        // 2. Регистр
        System.out.println("Верхний регистр: " + input.toUpperCase());
        System.out.println("Нижний регистр: " + input.toLowerCase());

        // 3. Подсчёт слов
        String[] words = input.trim().split("\\s+");
        System.out.println("Количество слов: " + words.length);

        // 4. Обратный порядок слов (каждого)
        System.out.print("Слова наоборот: ");
        for (String word : words) {
            String reversed = new StringBuilder(word).reverse().toString();
            System.out.print(reversed + " ");
        }
        System.out.println();

        // 5. Поиск слова
        System.out.print("Введите слово для поиска: ");
        String search = scanner.nextLine();
        System.out.println("Содержится? " + input.contains(search));

        // 6. Замена слова
        System.out.print("Что заменить: ");
        String oldWord = scanner.nextLine();
        System.out.print("На что заменить: ");
        String newWord = scanner.nextLine();
        System.out.println("Результат: " + input.replace(oldWord, newWord));

        // 7. Палиндром
        String clean = input.replaceAll("\\s+", "").toLowerCase();
        String reversed = new StringBuilder(clean).reverse().toString();
        System.out.println("Палиндром? " + clean.equals(reversed));

        // 8. Сравнение строк
        System.out.print("Введите строку для сравнения: ");
        String str2 = scanner.nextLine();
        System.out.println("Равны? " + input.equals(str2));

        // 9. Разделение строки
        System.out.println("Разделение по пробелам:");
        for (String w : words) {
            System.out.println(w);
        }

        // --- ДОП ЗАДАНИЯ ---

        // 10. Гласные и согласные
        int vowels = 0, consonants = 0;
        String vowelsStr = "aeiouаеёиоуыэюя";
        for (char c : input.toLowerCase().toCharArray()) {
            if (Character.isLetter(c)) {
                if (vowelsStr.indexOf(c) != -1)
                    vowels++;
                else
                    consonants++;
            }
        }
        System.out.println("Гласные: " + vowels + ", согласные: " + consonants);

        // 11. Удалить пробелы
        System.out.println("Без пробелов: " + input.replace(" ", ""));

        // 12. Самое длинное слово
        String longest = "";
        for (String w : words) {
            if (w.length() > longest.length()) {
                longest = w;
            }
        }
        System.out.println("Самое длинное слово: " + longest);

        // 13. Символы без пробелов
        System.out.println("Символов без пробелов: " + input.replace(" ", "").length());

        // 14. startsWith
        System.out.print("Проверка начала строки: ");
        String start = scanner.nextLine();
        System.out.println(input.startsWith(start));

        // 15. endsWith
        System.out.print("Проверка конца строки (символ): ");
        String end = scanner.nextLine();
        System.out.println(input.endsWith(end));

        // 16. Полностью наоборот
        System.out.println("Строка наоборот: " + new StringBuilder(input).reverse());

        // 17. Удалить цифры
        System.out.println("Без цифр: " + input.replaceAll("\\d", ""));

        // 18. Заменить гласные на *
        String replacedVowels = input.replaceAll("(?i)[aeiouаеёиоуыэюя]", "*");
        System.out.println("Гласные заменены: " + replacedVowels);

        // 19. Частота символов
        Map<Character, Integer> map = new HashMap<>();
        for (char c : input.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        System.out.println("Частота символов:");
        for (char c : map.keySet()) {
            System.out.println(c + ": " + map.get(c));
        }

        // 20. Только цифры?
        System.out.println("Только цифры? " + input.matches("\\d+"));

        scanner.close();
    }
}