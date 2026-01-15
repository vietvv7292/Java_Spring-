package com.viet.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.HashMap;
import java.util.Map;

@Controller
public class LessonController {

    // Dữ liệu bài học
    private Map<Integer, Map<String, String>> lessons = new HashMap<>() {{
        // PHẦN I – NỀN TẢNG JAVA
        put(1, Map.of(
            "title", "Java là gì? Khác gì PHP?",
            "description", "Tìm hiểu JVM, JDK, JRE, Compile vs runtime, Khi nào Java mạnh hơn PHP",
            "section", "PHẦN I – NỀN TẢNG JAVA",
            "content", """
                <h3>🎯 Mục tiêu</h3>
                <p>Hiểu rõ bản chất Java vs PHP, nắm được các khái niệm JVM, JDK, JRE và biết khi nào nên dùng Java.</p>
                
                <h4>📋 Java vs PHP - Khác biệt cơ bản</h4>
                <div class="comparison-table">
                    <table>
                        <tr><th>Tiêu chí</th><th>Java</th><th>PHP</th></tr>
                        <tr><td>Kiểu</td><td>Compiled → Bytecode</td><td>Interpreted Script</td></tr>
                        <tr><td>Platform</td><td>Cross-platform (JVM)</td><td>Chủ yếu Web</td></tr>
                        <tr><td>Performance</td><td>Cao (bytecode)</td><td>Thấp hơn (interpreted)</td></tr>
                        <tr><td>Type Safety</td><td>Strong typing</td><td>Weak typing</td></tr>
                    </table>
                </div>
                
                <h4>🔧 JDK vs JRE vs JVM</h4>
                <ul>
                    <li><strong>JVM (Java Virtual Machine):</strong> Môi trường chạy bytecode</li>
                    <li><strong>JRE (Java Runtime Environment):</strong> JVM + thư viện runtime</li>
                    <li><strong>JDK (Java Development Kit):</strong> JRE + công cụ development (javac, jar...)</li>
                </ul>
                
                <h4>⚡ Compile vs Runtime</h4>
                <pre><code>// Java: Compile time check
String name = "John";
int age = name; // ❌ Lỗi compile time
                
// PHP: Runtime check  
$name = "John";
$age = $name + 5; // ✅ Chạy được, nhưng kết quả sai</code></pre>
                
                <h4>🎯 Ví dụ thực hành: Tạo program Java đầu tiên</h4>
                <pre><code>// HelloWorld.java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("🎉 Hello from Java!");
        System.out.println("✅ JVM đã khởi chạy thành công");
        
        // Kiểm tra Java version
        String javaVersion = System.getProperty("java.version");
        System.out.println("Java version: " + javaVersion);
        
        // So sánh với PHP
        System.out.println("📊 Performance test:");
        
        long startTime = System.nanoTime();
        for (int i = 0; i < 1000000; i++) {
            String result = "Java" + i;
        }
        long endTime = System.nanoTime();
        
        System.out.println("⚡ Java thực thi 1M operations trong: " + 
                          (endTime - startTime) / 1000000 + " ms");
    }
}

// Compile và chạy:
// javac HelloWorld.java
// java HelloWorld</code></pre>
                
                <h4>🔍 Thực hành JVM Memory</h4>
                <pre><code>public class MemoryDemo {
    public static void main(String[] args) {
        Runtime runtime = Runtime.getRuntime();
        
        System.out.println("🧠 JVM Memory Info:");
        System.out.println("Max memory: " + runtime.maxMemory() / 1024 / 1024 + " MB");
        System.out.println("Total memory: " + runtime.totalMemory() / 1024 / 1024 + " MB");
        System.out.println("Free memory: " + runtime.freeMemory() / 1024 / 1024 + " MB");
        
        // Tạo nhiều objects để test GC
        for (int i = 0; i < 100000; i++) {
            String temp = new String("Test " + i);
        }
        
        // Force garbage collection
        System.gc();
        
        System.out.println("📉 After GC:");
        System.out.println("Free memory: " + runtime.freeMemory() / 1024 / 1024 + " MB");
    }
}</code></pre>
                """
        ));
        
        put(2, Map.of(
            "title", "Cấu trúc project Java & Maven",
            "description", "Hiểu về src/main/java, src/main/resources, pom.xml",
            "section", "PHẦN I – NỀN TẢNG JAVA",
            "content", """
                <h3>🎯 Mục tiêu</h3>
                <p>Nắm vững cấu trúc project Java chuẩn và hiểu cách Maven quản lý dependencies.</p>
                
                <h4>📁 Cấu trúc Project Java Standard</h4>
                <pre><code>my-project/
├── src/
│   ├── main/
│   │   ├── java/          # ✅ Source code chính
│   │   └── resources/     # ✅ Config, properties, templates
│   └── test/
│       └── java/          # ✅ Unit tests
├── target/                # ✅ Build output (auto-generated)
└── pom.xml               # ✅ Maven configuration</code></pre>
                
                <h4>🔧 Maven pom.xml - Cấu hình quan trọng</h4>
                <pre><code>&lt;?xml version="1.0" encoding="UTF-8"?&gt;
&lt;project&gt;
    &lt;groupId&gt;com.viet&lt;/groupId&gt;        &lt;!-- Tổ chức/company --&gt;
    &lt;artifactId&gt;demo&lt;/artifactId&gt;     &lt;!-- Tên project --&gt;
    &lt;version&gt;1.0.0&lt;/version&gt;          &lt;!-- Phiên bản --&gt;
    
    &lt;dependencies&gt;
        &lt;dependency&gt;
            &lt;groupId&gt;org.springframework.boot&lt;/groupId&gt;
            &lt;artifactId&gt;spring-boot-starter-web&lt;/artifactId&gt;
        &lt;/dependency&gt;
    &lt;/dependencies&gt;
&lt;/project&gt;</code></pre>
                
                <h4>🎯 Ví dụ thực hành: Setup Maven project</h4>
                <pre><code># Tạo project mới từ archetype
mvn archetype:generate \
    -DgroupId=com.viet.bookstore \
    -DartifactId=bookstore-api \
    -DarchetypeArtifactId=maven-archetype-quickstart \
    -DinteractiveMode=false

# Cấu trúc project sẽ được tạo:
bookstore-api/
├── src/
│   ├── main/java/com/viet/bookstore/
│   │   └── App.java
│   └── test/java/com/viet/bookstore/
│       └── AppTest.java
└── pom.xml</code></pre>
                
                <h4>🛠️ Thực hành: Tùy chỉnh pom.xml</h4>
                <pre><code>&lt;!-- Thêm dependencies cho web API --&gt;
&lt;dependencies&gt;
    &lt;!-- Spring Boot Web --&gt;
    &lt;dependency&gt;
        &lt;groupId&gt;org.springframework.boot&lt;/groupId&gt;
        &lt;artifactId&gt;spring-boot-starter-web&lt;/artifactId&gt;
    &lt;/dependency&gt;
    
    &lt;!-- JSON processing --&gt;
    &lt;dependency&gt;
        &lt;groupId&gt;com.fasterxml.jackson.core&lt;/groupId&gt;
        &lt;artifactId&gt;jackson-databind&lt;/artifactId&gt;
    &lt;/dependency&gt;
    
    &lt;!-- Testing --&gt;
    &lt;dependency&gt;
        &lt;groupId&gt;junit&lt;/groupId&gt;
        &lt;artifactId&gt;junit&lt;/artifactId&gt;
        &lt;scope&gt;test&lt;/scope&gt;
    &lt;/dependency&gt;
&lt;/dependencies&gt;

&lt;!-- Build plugins --&gt;
&lt;build&gt;
    &lt;plugins&gt;
        &lt;plugin&gt;
            &lt;groupId&gt;org.apache.maven.plugins&lt;/groupId&gt;
            &lt;artifactId&gt;maven-compiler-plugin&lt;/artifactId&gt;
            &lt;version&gt;3.8.1&lt;/version&gt;
            &lt;configuration&gt;
                &lt;source&gt;17&lt;/source&gt;
                &lt;target&gt;17&lt;/target&gt;
            &lt;/configuration&gt;
        &lt;/plugin&gt;
    &lt;/plugins&gt;
&lt;/build&gt;</code></pre>
                
                <h4>📦 Thực hành: Quản lý dependencies</h4>
                <pre><code># Xem dependency tree
mvn dependency:tree

# Tải dependencies về local repository
mvn dependency:resolve

# Kiểm tra dependencies cũ
mvn versions:display-dependency-updates

# Clean và install
mvn clean install

# Chạy với profile cụ thể
mvn clean package -Pproduction</code></pre>
                """
        ));
        
        put(3, Map.of(
            "title", "Class, Object & Method trong Java",
            "description", "So sánh với class PHP, public static, main() là gì?",
            "section", "PHẦN I – NỀN TẢNG JAVA", 
            "content", """
                <h3>🎯 Mục tiêu</h3>
                <p>Hiểu rõ Class, Object, Method trong Java và sự khác biệt với PHP. Nắm được ý nghĩa public static void main().</p>
                
                <h4>📋 Class vs Object</h4>
                <pre><code>// Class = Blueprint (Khuôn mẫu)
public class User {
    private String name;
    private int age;
    
    // Constructor
    public User(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    // Method
    public void sayHello() {
        System.out.println("Hello, I'm " + name);
    }
}

// Object = Instance (Thể hiện cụ thể)
public class Main {
    public static void main(String[] args) {
        User user1 = new User("John", 25);  // Object 1
        User user2 = new User("Jane", 30);  // Object 2
        
        user1.sayHello(); // Hello, I'm John
        user2.sayHello(); // Hello, I'm Jane
    }
}</code></pre>
                
                <h4>🔍 public static void main() - Phân tích</h4>
                <ul>
                    <li><strong>public:</strong> JVM có thể gọi từ bên ngoài</li>
                    <li><strong>static:</strong> Gọi được mà không cần tạo object</li>
                    <li><strong>void:</strong> Không trả về giá trị</li>
                    <li><strong>main:</strong> Tên method đặc biệt - entry point</li>
                    <li><strong>String[] args:</strong> Nhận tham số command line</li>
                </ul>
                
                <h4>⚡ Static vs Non-static</h4>
                <pre><code>public class Calculator {
    private int result = 0;                    // Instance variable
    private static int totalCalculations = 0;  // Static variable
    
    // Static method - gọi được mà không cần object
    public static int add(int a, int b) {
        totalCalculations++;
        return a + b;
    }
    
    // Instance method - cần object mới gọi được
    public void addToResult(int value) {
        this.result += value;
    }
}

// Sử dụng:
int sum = Calculator.add(5, 3);        // ✅ Static - gọi trực tiếp
Calculator calc = new Calculator();     
calc.addToResult(10);                  // ✅ Instance - cần object</code></pre>
                
                <h4>🎯 Ví dụ thực hành: Xây dựng class Car</h4>
                <pre><code>// Car.java
public class Car {
    private String brand;
    private String model;
    private int year;
    private boolean isRunning;
    
    // Constructor
    public Car(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.isRunning = false;
    }
    
    // Methods
    public void start() {
        if (!isRunning) {
            isRunning = true;
            System.out.println(brand + " " + model + " đã khởi động!");
        } else {
            System.out.println("Xe đã chạy rồi!");
        }
    }
    
    public void stop() {
        if (isRunning) {
            isRunning = false;
            System.out.println("Xe đã tắt máy");
        }
    }
    
    public String getInfo() {
        return String.format("%s %s (%d) - %s", 
            brand, model, year, 
            isRunning ? "Đang chạy" : "Đã tắt máy");
    }
    
    // Static method - Utility
    public static int calculateAge(int currentYear, int carYear) {
        return currentYear - carYear;
    }
}

// CarDemo.java - Test class
public class CarDemo {
    public static void main(String[] args) {
        // Tạo objects
        Car car1 = new Car("Toyota", "Camry", 2020);
        Car car2 = new Car("Honda", "Civic", 2019);
        
        // Test methods
        car1.start();
        System.out.println(car1.getInfo());
        
        car2.start();
        car2.stop();
        System.out.println(car2.getInfo());
        
        // Static method
        int age = Car.calculateAge(2025, 2020);
        System.out.println("Tuổi xe: " + age + " năm");
    }
}</code></pre>
                
                <h4>🔍 Thực hành: Static vs Instance</h4>
                <pre><code>public class Counter {
    private int instanceCount = 0;        // Instance variable
    private static int totalCount = 0;    // Static variable
    
    public void increment() {
        instanceCount++;      // Chỉ tăng cho object này
        totalCount++;         // Tăng cho tất cả objects
    }
    
    public void showCount() {
        System.out.printf("Instance: %d, Total: %d%n", 
                         instanceCount, totalCount);
    }
    
    public static void showTotalCount() {
        System.out.println("Total count: " + totalCount);
        // System.out.println(instanceCount); // ❌ Error - không thể access instance variable
    }
}

// Test static vs instance
public class CounterTest {
    public static void main(String[] args) {
        Counter c1 = new Counter();
        Counter c2 = new Counter();
        
        c1.increment();
        c1.increment();
        c1.showCount();  // Instance: 2, Total: 2
        
        c2.increment();
        c2.showCount();  // Instance: 1, Total: 3
        
        Counter.showTotalCount();  // Total count: 3
    }
}</code></pre>
                """
        ));
        
        put(4, Map.of(
            "title", "Biến, kiểu dữ liệu & String",
            "description", "Primitive vs Object, String immutable, null trong Java",
            "section", "PHẦN I – NỀN TẢNG JAVA",
            "content", """
                <h3>🎯 Mục tiêu</h3>
                <p>Phân biệt rõ Primitive vs Object types, hiểu String immutable và cách xử lý null safety.</p>
                
                <h4>📋 Primitive vs Object Types</h4>
                <pre><code>// Primitive Types (8 loại cơ bản)
boolean isActive = true;     // true/false
byte age = 25;               // -128 to 127  
short year = 2024;           // -32,768 to 32,767
int count = 1000;            // -2^31 to 2^31-1
long population = 8000000L;   // -2^63 to 2^63-1
float price = 99.99f;        // 32-bit floating point
double salary = 50000.50;    // 64-bit floating point
char grade = 'A';            // Single character

// Object Types (Wrapper Classes)
Boolean isActiveObj = Boolean.valueOf(true);
Integer countObj = Integer.valueOf(1000);
String name = "John Doe";</code></pre>
                
                <h4>🔒 String Immutable - Điều quan trọng</h4>
                <pre><code>// String immutable - không thay đổi được
String original = "Hello";
String result = original.concat(" World");  // Tạo string mới
System.out.println(original);   // "Hello" (không đổi)
System.out.println(result);     // "Hello World" (string mới)

// StringBuilder cho việc nối nhiều string
StringBuilder sb = new StringBuilder();
sb.append("Hello");
sb.append(" ");
sb.append("World");
String final = sb.toString();   // "Hello World"</code></pre>
                
                <h4>⚠️ Null Safety trong Java</h4>
                <pre><code>// Primitive không thể null
int number = null;        // ❌ Compile error

// Object có thể null
String text = null;       // ✅ OK
Integer num = null;       // ✅ OK

// NullPointerException - lỗi runtime phổ biến
String name = null;
int length = name.length();  // ❌ NullPointerException

// Cách xử lý null an toàn
if (name != null) {
    int length = name.length();  // ✅ Safe
}

// Java 8+ Optional
Optional<String> optionalName = Optional.ofNullable(getName());
int length = optionalName.map(String::length).orElse(0);</code></pre>
                
                <h4>💡 So sánh với PHP</h4>
                <table>
                    <tr><th>Java</th><th>PHP</th></tr>
                    <tr><td>int age = 25; (type cố định)</td><td>$age = 25; (dynamic)</td></tr>
                    <tr><td>String immutable</td><td>String mutable</td></tr>
                    <tr><td>null chỉ cho Object</td><td>null cho mọi kiểu</td></tr>
                    <tr><td>NullPointerException</td><td>Warning/Notice</td></tr>
                </table>
                
                <h4>🎯 Ví dụ thực hành: Quản lý thông tin sinh viên</h4>
                <pre><code>public class StudentManager {
    public static void main(String[] args) {
        // Primitive types
        int studentId = 12345;
        double gpa = 3.75;
        boolean isActive = true;
        char grade = 'A';
        
        // Object types
        String fullName = "Nguyen Van Nam";
        String email = "nam.nguyen@university.edu";
        Integer credits = 120;  // Wrapper class
        
        // String immutable demo
        String originalName = "John Doe";
        String modifiedName = originalName.toLowerCase();
        System.out.println("Original: " + originalName);    // John Doe (unchanged)
        System.out.println("Modified: " + modifiedName);    // john doe
        
        // StringBuilder for efficient string operations
        StringBuilder transcript = new StringBuilder();
        transcript.append("Student ID: ").append(studentId).append("\\n");
        transcript.append("Name: ").append(fullName).append("\\n");
        transcript.append("GPA: ").append(gpa).append("\\n");
        transcript.append("Grade: ").append(grade);
        
        System.out.println(transcript.toString());
        
        // Null safety
        String nickname = null;
        String displayName = (nickname != null) ? nickname : fullName;
        System.out.println("Display name: " + displayName);
        
        // Type casting
        double preciseGPA = 3.75678;
        int roundedGPA = (int) preciseGPA;  // 3
        System.out.println("Rounded GPA: " + roundedGPA);
    }
}</code></pre>
                
                <h4>🔍 Thực hành: String Performance</h4>
                <pre><code>public class StringPerformanceTest {
    public static void main(String[] args) {
        int iterations = 10000;
        
        // ❌ BAD - String concatenation in loop
        long startTime = System.nanoTime();
        String result1 = "";
        for (int i = 0; i < iterations; i++) {
            result1 += "Java ";  // Creates new String object each time
        }
        long endTime = System.nanoTime();
        System.out.println("String concatenation: " + (endTime - startTime) / 1000000 + " ms");
        
        // ✅ GOOD - StringBuilder
        startTime = System.nanoTime();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < iterations; i++) {
            sb.append("Java ");
        }
        String result2 = sb.toString();
        endTime = System.nanoTime();
        System.out.println("StringBuilder: " + (endTime - startTime) / 1000000 + " ms");
    }
}</code></pre>
                """
        ));
        
        put(5, Map.of(
            "title", "Control Flow (if, for, while)",
            "description", "for-each, switch, So sánh với PHP",
            "section", "PHẦN I – NỀN TẢNG JAVA",
            "content", """
                <h3>🎯 Mục tiêu</h3>
                <p>Nắm vững các cấu trúc điều khiển trong Java và biết khi nào dùng for-each, switch expression.</p>
                
                <h4>🔄 Các loại vòng lặp</h4>
                <pre><code>// Traditional For Loop
for (int i = 0; i < 10; i++) {
    System.out.println("Count: " + i);
}

// Enhanced For Loop (for-each) - Java 5+
String[] names = {"John", "Jane", "Bob"};
for (String name : names) {
    System.out.println("Hello " + name);
}

// While Loop
int count = 0;
while (count < 5) {
    System.out.println("Count: " + count);
    count++;
}

// Do-While Loop
int number;
do {
    number = getUserInput();
} while (number < 0);</code></pre>
                
                <h4>🎛️ Switch - Old vs New (Java 14+)</h4>
                <pre><code>// Traditional Switch
String day = "MONDAY";
switch (day) {
    case "MONDAY":
        System.out.println("Start of work week");
        break;
    case "FRIDAY":
        System.out.println("TGIF!");
        break;
    default:
        System.out.println("Regular day");
}

// New Switch Expression (Java 14+)
String message = switch (day) {
    case "MONDAY" -> "Start of work week";
    case "FRIDAY" -> "TGIF!";
    default -> "Regular day";
};</code></pre>
                
                <h4>❓ Conditional Statements</h4>
                <pre><code>// If-else
int score = 85;
if (score >= 90) {
    grade = "A";
} else if (score >= 80) {
    grade = "B";
} else if (score >= 70) {
    grade = "C";
} else {
    grade = "F";
}

// Ternary Operator
String result = score >= 60 ? "Pass" : "Fail";

// Null-safe comparison
if (Objects.equals(name1, name2)) {
    // Safe comparison, handles null
}</code></pre>
                
                <h4>💡 So sánh với PHP</h4>
                <table>
                    <tr><th>Java</th><th>PHP</th></tr>
                    <tr><td>for (Type item : collection)</td><td>foreach ($array as $item)</td></tr>
                    <tr><td>switch (expression)</td><td>switch ($expression)</td></tr>
                    <tr><td>Bắt buộc break</td><td>Bắt buộc break</td></tr>
                    <tr><td>Type checking nghiêm ngặt</td><td>Loose comparison</td></tr>
                </table>
                
                <h4>🎯 Ví dụ thực hành: Xử lý điểm thi</h4>
                <pre><code>import java.util.Scanner;

public class GradeProcessor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập số lượng sinh viên: ");
        int studentCount = scanner.nextInt();
        
        double[] scores = new double[studentCount];
        String[] grades = new String[studentCount];
        
        // Input scores using traditional for loop
        for (int i = 0; i < studentCount; i++) {
            System.out.printf("Nhập điểm sinh viên %d: ", i + 1);
            scores[i] = scanner.nextDouble();
        }
        
        // Calculate grades using enhanced for loop
        int index = 0;
        for (double score : scores) {
            // Using if-else chain
            if (score >= 90) {
                grades[index] = "A";
            } else if (score >= 80) {
                grades[index] = "B";
            } else if (score >= 70) {
                grades[index] = "C";
            } else if (score >= 60) {
                grades[index] = "D";
            } else {
                grades[index] = "F";
            }
            index++;
        }
        
        // Display results with while loop
        System.out.println("\\n📊 Kết quả:");
        int i = 0;
        while (i < studentCount) {
            System.out.printf("Sinh viên %d: %.1f điểm - Xếp loại %s%n", 
                             i + 1, scores[i], grades[i]);
            i++;
        }
        
        // Statistics
        calculateStatistics(scores, grades);
        scanner.close();
    }
    
    private static void calculateStatistics(double[] scores, String[] grades) {
        double total = 0;
        int passCount = 0;
        
        for (double score : scores) {
            total += score;
            if (score >= 60) passCount++;
        }
        
        double average = total / scores.length;
        double passRate = (double) passCount / scores.length * 100;
        
        System.out.printf("\\n📈 Thống kê:%n");
        System.out.printf("Điểm trung bình: %.2f%n", average);
        System.out.printf("Tỷ lệ đậu: %.1f%%%n", passRate);
    }
}</code></pre>
                
                <h4>🎮 Thực hành: Game đoán số</h4>
                <pre><code>import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        boolean playAgain = true;
        
        System.out.println("🎮 Chào mừng đến với game đoán số!");
        
        // Game loop
        while (playAgain) {
            int targetNumber = random.nextInt(100) + 1;
            int attempts = 0;
            int maxAttempts = 7;
            boolean hasWon = false;
            
            System.out.println("\\n🎯 Tôi đã nghĩ ra một số từ 1-100. Bạn có " + maxAttempts + " lượt đoán!");
            
            // Guessing loop
            do {
                System.out.printf("Lượt %d/%d - Nhập số dự đoán: ", attempts + 1, maxAttempts);
                int guess = scanner.nextInt();
                attempts++;
                
                // Switch expression for feedback (Java 14+)
                String feedback = switch (Integer.compare(guess, targetNumber)) {
                    case 0 -> {
                        hasWon = true;
                        yield "🎉 Chính xác! Bạn đã thắng!";
                    }
                    case 1 -> "📉 Số bạn đoán lớn hơn";
                    case -1 -> "📈 Số bạn đoán nhỏ hơn";
                    default -> "Error";
                };
                
                System.out.println(feedback);
                
                if (hasWon) break;
                
                if (attempts >= maxAttempts) {
                    System.out.println("💔 Hết lượt! Số đúng là: " + targetNumber);
                    break;
                }
                
            } while (attempts < maxAttempts && !hasWon);
            
            // Play again?
            System.out.print("\\nChơi lại? (y/n): ");
            String choice = scanner.next().toLowerCase();
            playAgain = choice.equals("y") || choice.equals("yes");
        }
        
        System.out.println("👋 Cảm ơn bạn đã chơi!");
        scanner.close();
    }
}</code></pre>
                """
        ));
        
        // PHẦN II – OOP CHUẨN JAVA
        put(6, Map.of(
            "title", "OOP trong Java (Encapsulation)",
            "description", "private, getter/setter, Khác với PHP public property",
            "section", "PHẦN II – OOP CHUẨN JAVA",
            "content", """
                <h3>🎯 Mục tiêu</h3>
                <p>Hiểu nguyên lý Encapsulation, biết cách dùng private + getter/setter để bảo vệ dữ liệu.</p>
                
                <h4>🔒 Encapsulation - Đóng gói dữ liệu</h4>
                <pre><code>// ❌ BAD - Dữ liệu không được bảo vệ
public class BadUser {
    public String email;     // Ai cũng có thể thay đổi
    public int age;          // Có thể set age = -5
}

// ✅ GOOD - Encapsulation
public class User {
    private String email;    // Chỉ class này truy cập được
    private int age;
    
    // Constructor
    public User(String email, int age) {
        setEmail(email);
        setAge(age);
    }
    
    // Getter
    public String getEmail() {
        return email;
    }
    
    // Setter với validation
    public void setEmail(String email) {
        if (email != null && email.contains("@")) {
            this.email = email;
        } else {
            throw new IllegalArgumentException("Invalid email");
        }
    }
    
    public int getAge() {
        return age;
    }
    
    public void setAge(int age) {
        if (age >= 0 && age <= 150) {
            this.age = age;
        } else {
            throw new IllegalArgumentException("Invalid age");
        }
    }
}</code></pre>
                
                <h4>🔑 Access Modifiers</h4>
                <table>
                    <tr><th>Modifier</th><th>Same Class</th><th>Same Package</th><th>Subclass</th><th>Other</th></tr>
                    <tr><td>private</td><td>✅</td><td>❌</td><td>❌</td><td>❌</td></tr>
                    <tr><td>default</td><td>✅</td><td>✅</td><td>❌</td><td>❌</td></tr>
                    <tr><td>protected</td><td>✅</td><td>✅</td><td>✅</td><td>❌</td></tr>
                    <tr><td>public</td><td>✅</td><td>✅</td><td>✅</td><td>✅</td></tr>
                </table>
                
                <h4>⚡ Ví dụ thực tế - BankAccount</h4>
                <pre><code>public class BankAccount {
    private double balance;        // Không thể truy cập trực tiếp
    private final String accountNumber;
    
    public BankAccount(String accountNumber) {
        this.accountNumber = accountNumber;
        this.balance = 0.0;
    }
    
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }
    
    public boolean withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            return true;
        }
        return false;
    }
    
    public double getBalance() {
        return balance;  // Chỉ đọc, không thể set từ ngoài
    }
}</code></pre>
                
                <h4>💡 So sánh với PHP</h4>
                <table>
                    <tr><th>Java</th><th>PHP</th></tr>
                    <tr><td>private $property</td><td>private $property</td></tr>
                    <tr><td>Bắt buộc getter/setter</td><td>Có thể truy cập trực tiếp</td></tr>
                    <tr><td>Compile time check</td><td>Runtime error</td></tr>
                    <tr><td>IDE hỗ trợ generate</td><td>Magic methods __get/__set</td></tr>
                </table>
                """
        ));
        
        put(7, Map.of(
            "title", "Inheritance & Polymorphism",
            "description", "extends, @Override, Khi nào nên dùng",
            "section", "PHẦN II – OOP CHUẨN JAVA",
            "content", """
                <h3>🎯 Mục tiêu</h3>
                <p>Nắm vững kế thừa và đa hình, biết khi nào nên dùng và cách implement đúng cách.</p>
                
                <h4>🏗️ Inheritance - Kế thừa</h4>
                <pre><code>// Base class (Lớp cha)
public abstract class Animal {
    protected String name;
    protected int age;
    
    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    // Method chung
    public void sleep() {
        System.out.println(name + " is sleeping...");
    }
    
    // Abstract method - bắt buộc override
    public abstract void makeSound();
}

// Child class (Lớp con)
public class Dog extends Animal {
    private String breed;
    
    public Dog(String name, int age, String breed) {
        super(name, age);  // Gọi constructor của lớp cha
        this.breed = breed;
    }
    
    @Override
    public void makeSound() {
        System.out.println(name + " says: Woof!");
    }
    
    // Method riêng của Dog
    public void wagTail() {
        System.out.println(name + " is wagging tail!");
    }
}

public class Cat extends Animal {
    public Cat(String name, int age) {
        super(name, age);
    }
    
    @Override
    public void makeSound() {
        System.out.println(name + " says: Meow!");
    }
}</code></pre>
                
                <h4>🎭 Polymorphism - Đa hình</h4>
                <pre><code>public class AnimalManager {
    public static void main(String[] args) {
        // Polymorphism - cùng kiểu Animal nhưng hành vi khác nhau
        Animal[] animals = {
            new Dog("Buddy", 3, "Golden Retriever"),
            new Cat("Whiskers", 2),
            new Dog("Max", 5, "Bulldog")
        };
        
        // Runtime polymorphism
        for (Animal animal : animals) {
            animal.makeSound();  // Gọi đúng method của từng loại
            // Buddy says: Woof!
            // Whiskers says: Meow!
            // Max says: Woof!
        }
        
        // Type checking và casting
        for (Animal animal : animals) {
            if (animal instanceof Dog) {
                Dog dog = (Dog) animal;
                dog.wagTail();  // Method riêng của Dog
            }
        }
    }
}</code></pre>
                
                <h4>⚡ Method Overriding vs Overloading</h4>
                <pre><code>public class Calculator {
    // Method Overloading - cùng tên, khác tham số
    public int add(int a, int b) {
        return a + b;
    }
    
    public double add(double a, double b) {
        return a + b;
    }
    
    public int add(int a, int b, int c) {
        return a + b + c;
    }
}

public class AdvancedCalculator extends Calculator {
    // Method Overriding - ghi đè method của lớp cha
    @Override
    public int add(int a, int b) {
        System.out.println("Using advanced addition");
        return super.add(a, b);  // Gọi method của lớp cha
    }
}</code></pre>
                
                <h4>✅ Khi nào nên dùng Inheritance?</h4>
                <ul>
                    <li><strong>"is-a" relationship:</strong> Dog IS-A Animal ✅</li>
                    <li><strong>Shared behavior:</strong> Có method/property chung</li>
                    <li><strong>Code reuse:</strong> Tránh duplicate code</li>
                </ul>
                
                <h4>❌ Khi nào KHÔNG nên dùng?</h4>
                <ul>
                    <li><strong>"has-a" relationship:</strong> Car HAS-A Engine → Composition</li>
                    <li><strong>Không có logic chung:</strong> Dùng Interface</li>
                    <li><strong>Multiple inheritance:</strong> Java không hỗ trợ</li>
                </ul>
                """
        ));
        
        put(8, Map.of(
            "title", "Interface & Abstract Class", 
            "description", "Khác nhau thế nào? Vì sao Spring dùng Interface nhiều",
            "section", "PHẦN II – OOP CHUẨN JAVA",
            "content", """
                <h3>🎯 Mục tiêu</h3>
                <p>Hiểu rõ sự khác biệt Interface vs Abstract Class và tại sao Spring Framework ưa chuộng Interface.</p>
                
                <h4>📋 Interface - Contract (Hợp đồng)</h4>
                <pre><code>// Interface định nghĩa "CÓ THỂ LÀM GÌ"
public interface Flyable {
    // Tất cả method đều public abstract (mặc định)
    void fly();
    void land();
    
    // Default method (Java 8+)
    default void takeOff() {
        System.out.println("Preparing for takeoff...");
        fly();
    }
    
    // Static method (Java 8+)
    static void checkWeather() {
        System.out.println("Weather is good for flying");
    }
    
    // Constant (public static final)
    int MAX_ALTITUDE = 10000;
}

// Multiple interfaces implementation
public class Airplane implements Flyable, Drivable {
    @Override
    public void fly() {
        System.out.println("Airplane is flying with engines");
    }
    
    @Override
    public void land() {
        System.out.println("Airplane is landing on runway");
    }
    
    @Override
    public void drive() {
        System.out.println("Airplane is taxiing");
    }
}

public class Bird implements Flyable {
    @Override
    public void fly() {
        System.out.println("Bird is flying with wings");
    }
    
    @Override
    public void land() {
        System.out.println("Bird is landing on tree");
    }
}</code></pre>
                
                <h4>🏗️ Abstract Class - Partial Implementation</h4>
                <pre><code>// Abstract class có thể có method đã implement
public abstract class Vehicle {
    protected String brand;
    protected int year;
    
    // Constructor
    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }
    
    // Concrete method
    public void start() {
        System.out.println(brand + " is starting...");
    }
    
    // Abstract method - bắt buộc implement
    public abstract void move();
    public abstract double calculateFuelConsumption();
    
    // Protected method cho subclass
    protected void checkEngine() {
        System.out.println("Engine check completed");
    }
}

public class Car extends Vehicle {
    private int doors;
    
    public Car(String brand, int year, int doors) {
        super(brand, year);
        this.doors = doors;
    }
    
    @Override
    public void move() {
        checkEngine();  // Sử dụng protected method
        System.out.println("Car is driving on road");
    }
    
    @Override
    public double calculateFuelConsumption() {
        return 8.5;  // Lít/100km
    }
}</code></pre>
                
                <h4>⚖️ Interface vs Abstract Class</h4>
                <table>
                    <tr><th>Tiêu chí</th><th>Interface</th><th>Abstract Class</th></tr>
                    <tr><td>Múltiple inheritance</td><td>✅ implements nhiều</td><td>❌ extends 1 class</td></tr>
                    <tr><td>Constructor</td><td>❌ Không có</td><td>✅ Có constructor</td></tr>
                    <tr><td>Fields</td><td>public static final</td><td>Mọi loại field</td></tr>
                    <tr><td>Method implementation</td><td>default/static only</td><td>✅ Concrete methods</td></tr>
                    <tr><td>Access modifiers</td><td>public only</td><td>public/protected/private</td></tr>
                </table>
                
                <h4>🌱 Tại sao Spring ưa chuộng Interface?</h4>
                <pre><code>// Repository pattern với Interface
public interface UserRepository {
    User findById(Long id);
    List<User> findAll();
    User save(User user);
    void delete(Long id);
}

// Multiple implementations
@Repository
public class DatabaseUserRepository implements UserRepository {
    // Implementation với database
}

@Repository
public class MemoryUserRepository implements UserRepository {
    // Implementation với memory (for testing)
}

// Service chỉ phụ thuộc vào Interface
@Service
public class UserService {
    private final UserRepository userRepository;
    
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;  // Loose coupling
    }
}</code></pre>
                
                <h4>💡 Lợi ích Interface trong Spring</h4>
                <ul>
                    <li><strong>Loose Coupling:</strong> Service không phụ thuộc implementation cụ thể</li>
                    <li><strong>Testability:</strong> Dễ tạo mock objects cho unit test</li>
                    <li><strong>Flexibility:</strong> Dễ thay đổi implementation</li>
                    <li><strong>Proxy:</strong> Spring AOP tạo proxy dựa trên Interface</li>
                </ul>
                """
        ));
        
        put(9, Map.of(
            "title", "Package & Import",
            "description", "Namespace Java, Lỗi sai package kinh điển",
            "section", "PHẦN II – OOP CHUẨN JAVA",
            "content", """
                <h3>🎯 Mục tiêu</h3>
                <p>Hiểu cách tổ chức code với package, tránh lỗi package phổ biến và quản lý import hiệu quả.</p>
                
                <h4>📋 Package - Tổ chức code</h4>
                <pre><code>// File: src/main/java/com/viet/demo/model/User.java
package com.viet.demo.model;  // Bắt buộc ở dòng đầu

import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

public class User {
    private String name;
    private LocalDate birthDate;
    private List<String> hobbies;
    
    public User() {
        this.hobbies = new ArrayList<>();
    }
}

// File: src/main/java/com/viet/demo/service/UserService.java
package com.viet.demo.service;

import com.viet.demo.model.User;           // Import class từ package khác
import java.util.List;
import java.util.Optional;

public class UserService {
    public Optional<User> findUser(String name) {
        // Implementation
        return Optional.empty();
    }
}</code></pre>
                
                <h4>📋 Cấu trúc Package chuẩn Spring Boot</h4>
                <pre><code>com.viet.demo/
├── DemoApplication.java          # Main class
├── controller/                   # REST Controllers
│   ├── UserController.java
│   └── ProductController.java
├── service/                      # Business Logic
│   ├── UserService.java
│   └── ProductService.java  
├── repository/                   # Data Access
│   ├── UserRepository.java
│   └── ProductRepository.java
├── model/                        # Entities/DTOs
│   ├── User.java
│   └── Product.java
├── config/                       # Configuration
│   └── DatabaseConfig.java
└── dto/                          # Data Transfer Objects
    ├── UserDto.java
    └── ProductDto.java</code></pre>
                
                <h4>❌ Lỗi Package kinh điển</h4>
                <div class="error-example">
                    <h5>1. Package không khớp thư mục:</h5>
                    <pre><code>// File ở: src/main/java/com/viet/demo/User.java
package com.example.demo;  // ❌ SAI - package không match đường dẫn

// Đúng phải là:
package com.viet.demo;     // ✅ ĐÚNg</code></pre>
                
                    <h5>2. Import không đúng:</h5>
                    <pre><code>// ❌ SAI
import java.util.*;        // Import tất cả - gây chậm
import com.viet.demo.*;    // Wildcard import

// ✅ ĐÚNg  
import java.util.List;
import java.util.ArrayList;
import com.viet.demo.model.User;</code></pre>
                
                    <h5>3. Component không được scan:</h5>
                    <pre><code>// Main class: com.viet.demo.DemoApplication
// Controller: com.example.controller.UserController  // ❌ Ngoài package scan

// Fix: Move to com.viet.demo.controller.UserController  // ✅</code></pre>
                </div>
                
                <h4>✅ Best Practices</h4>
                <ul>
                    <li><strong>Naming:</strong> com.company.project.module (reverse domain)</li>
                    <li><strong>Structure:</strong> Tổ chức theo chức năng, không theo layer</li>
                    <li><strong>Import:</strong> Specific import, tránh wildcard (*)</li>
                    <li><strong>Access:</strong> package-private cho internal classes</li>
                </ul>
                
                <h4>📝 IDE Shortcuts</h4>
                <ul>
                    <li><strong>IntelliJ:</strong> Ctrl+Alt+O → Optimize imports</li>
                    <li><strong>Eclipse:</strong> Ctrl+Shift+O → Organize imports</li>
                    <li><strong>Auto-import:</strong> Alt+Enter on unresolved class</li>
                </ul>
                """
        ));
        
        put(10, Map.of(
            "title", "Exception Handling",
            "description", "try / catch, Checked vs Unchecked Exception",
            "section", "PHẦN II – OOP CHUẨN JAVA", 
            "content", """
                <h3>🎯 Mục tiêu</h3>
                <p>Nắm vững Exception handling, phân biệt Checked vs Unchecked Exception và biết cách xử lý lỗi hiệu quả.</p>
                
                <h4>⚠️ Exception Hierarchy</h4>
                <pre><code>Throwable
├── Error (System errors - không handle)
│   ├── OutOfMemoryError
│   └── StackOverflowError
└── Exception
    ├── RuntimeException (Unchecked)
    │   ├── NullPointerException
    │   ├── IllegalArgumentException
    │   └── ArrayIndexOutOfBoundsException
    └── Checked Exceptions
        ├── IOException
        ├── SQLException
        └── ClassNotFoundException</code></pre>
                
                <h4>🚫 Unchecked Exceptions - Runtime</h4>
                <pre><code>public class UncheckedException {
    public static void main(String[] args) {
        // NullPointerException
        String text = null;
        // System.out.println(text.length());  // ❌ Runtime crash
        
        // IllegalArgumentException
        if (args.length == 0) {
            throw new IllegalArgumentException("Missing arguments");
        }
        
        // ArrayIndexOutOfBoundsException
        int[] numbers = {1, 2, 3};
        // System.out.println(numbers[5]);     // ❌ Runtime crash
        
        // Safe handling
        if (text != null && text.length() > 0) {
            System.out.println(text.toUpperCase());
        }
    }
}</code></pre>
                
                <h4>✅ Checked Exceptions - Must Handle</h4>
                <pre><code>import java.io.*;
import java.sql.*;

public class CheckedException {
    
    // Method 1: Handle with try-catch
    public void readFile(String filename) {
        try {
            FileReader file = new FileReader(filename);
            BufferedReader reader = new BufferedReader(file);
            String line = reader.readLine();
            System.out.println(line);
            reader.close();
        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }
    
    // Method 2: Propagate with throws
    public void connectDatabase() throws SQLException {
        Connection conn = DriverManager.getConnection(
            "jdbc:mysql://localhost/test", "user", "pass");
        // Caller phải handle SQLException
    }
    
    // Method 3: Try-with-resources (Java 7+)
    public void readFileModern(String filename) {
        try (BufferedReader reader = new BufferedReader(
                new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
        // Auto-close, không cần finally
    }
}</code></pre>
                
                <h4>🔧 Custom Exceptions</h4>
                <pre><code>// Business Exception
public class InsufficientFundsException extends Exception {
    private double amount;
    private double balance;
    
    public InsufficientFundsException(double amount, double balance) {
        super(String.format("Insufficient funds: tried to withdraw %.2f, balance %.2f", 
                            amount, balance));
        this.amount = amount;
        this.balance = balance;
    }
    
    public double getAmount() { return amount; }
    public double getBalance() { return balance; }
}

// Service class
public class BankService {
    public void withdraw(double amount, double balance) 
            throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException(amount, balance);
        }
        // Process withdrawal
    }
    
    // Usage
    public void processTransaction() {
        try {
            withdraw(1000, 500);
        } catch (InsufficientFundsException e) {
            System.err.println("Transaction failed: " + e.getMessage());
            // Log for audit
            // Send notification
        }
    }
}</code></pre>
                
                <h4>⚖️ Checked vs Unchecked</h4>
                <table>
                    <tr><th>Aspect</th><th>Checked</th><th>Unchecked</th></tr>
                    <tr><td>Compile time</td><td>Bắt buộc handle</td><td>Không bắt buộc</td></tr>
                    <tr><td>Khi nào dùng</td><td>External failures</td><td>Programming errors</td></tr>
                    <tr><td>Ví dụ</td><td>File not found, Network</td><td>Null pointer, Wrong index</td></tr>
                    <tr><td>Recovery</td><td>Có thể recover</td><td>Khó recover</td></tr>
                </table>
                
                <h4>💡 Best Practices</h4>
                <ul>
                    <li><strong>Specific catch:</strong> Catch cụ thể, tránh catch(Exception e)</li>
                    <li><strong>Log errors:</strong> Ghi log để debug</li>
                    <li><strong>Clean resources:</strong> Dùng try-with-resources</li>
                    <li><strong>Fail fast:</strong> Throw early, catch late</li>
                    <li><strong>Custom exceptions:</strong> Tạo exception riêng cho business logic</li>
                </ul>
                """
        ));
        
        // PHẦN III – SPRING BOOT CƠ BẢN
        put(11, Map.of(
            "title", "Spring Boot là gì?",
            "description", "Vì sao không dùng Spring thuần, Auto Configuration",
            "section", "PHẦN III – SPRING BOOT CƠ BẢN",
            "content", """
                <h3>🎯 Mục tiêu</h3>
                <p>Hiểu rõ Spring Boot là gì, ưu điểm so với Spring thuần và cách Auto Configuration hoạt động.</p>
                
                <h4>🌱 Spring Framework vs Spring Boot</h4>
                <table>
                    <tr><th>Spring Framework</th><th>Spring Boot</th></tr>
                    <tr><td>Cần cấu hình phức tạp</td><td>Auto-configuration</td></tr>
                    <tr><td>XML hoặc Java config</td><td>Annotation-based</td></tr>
                    <tr><td>Cần external server</td><td>Embedded server</td></tr>
                    <tr><td>Manual dependency</td><td>Starter dependencies</td></tr>
                    <tr><td>Production setup phức tạp</td><td>Production-ready features</td></tr>
                </table>
                
                <h4>⚡ Spring Boot Auto Configuration</h4>
                <pre><code>// Traditional Spring - Cần cấu hình thủ công
@Configuration
@EnableWebMvc
@ComponentScan("com.viet.demo")
public class WebConfig implements WebMvcConfigurer {
    
    @Bean
    public ViewResolver viewResolver() {
        InternalResourceViewResolver resolver = new InternalResourceViewResolver();
        resolver.setPrefix("/WEB-INF/views/");
        resolver.setSuffix(".jsp");
        return resolver;
    }
    
    @Bean
    public DataSource dataSource() {
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
        dataSource.setUrl("jdbc:mysql://localhost:3306/testdb");
        dataSource.setUsername("root");
        dataSource.setPassword("password");
        return dataSource;
    }
    
    // + hàng chục dòng config khác...
}

// Spring Boot - Auto config dựa trên dependencies
@SpringBootApplication  // = @Configuration + @EnableAutoConfiguration + @ComponentScan
public class DemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
}

// Chỉ cần config trong application.properties
# spring.datasource.url=jdbc:mysql://localhost:3306/testdb
# spring.datasource.username=root
# spring.datasource.password=password
# spring.jpa.hibernate.ddl-auto=update</code></pre>
                
                <h4>📦 Starter Dependencies</h4>
                <pre><code>// Traditional Spring - Manual dependencies
&lt;dependency&gt;
    &lt;groupId&gt;org.springframework&lt;/groupId&gt;
    &lt;artifactId&gt;spring-webmvc&lt;/artifactId&gt;
&lt;/dependency&gt;
&lt;dependency&gt;
    &lt;groupId&gt;org.springframework&lt;/groupId&gt;
    &lt;artifactId&gt;spring-tx&lt;/artifactId&gt;
&lt;/dependency&gt;
&lt;dependency&gt;
    &lt;groupId&gt;org.springframework&lt;/groupId&gt;
    &lt;artifactId&gt;spring-orm&lt;/artifactId&gt;
&lt;/dependency&gt;
&lt;dependency&gt;
    &lt;groupId&gt;org.hibernate&lt;/groupId&gt;
    &lt;artifactId&gt;hibernate-core&lt;/artifactId&gt;
&lt;/dependency&gt;
// ... hàng chục dependencies khác

// Spring Boot - Một starter chứa tất cả
&lt;dependency&gt;
    &lt;groupId&gt;org.springframework.boot&lt;/groupId&gt;
    &lt;artifactId&gt;spring-boot-starter-web&lt;/artifactId&gt;
&lt;/dependency&gt;
&lt;dependency&gt;
    &lt;groupId&gt;org.springframework.boot&lt;/groupId&gt;
    &lt;artifactId&gt;spring-boot-starter-data-jpa&lt;/artifactId&gt;
&lt;/dependency&gt;</code></pre>
                
                <h4>🌍 Embedded Server</h4>
                <pre><code>// Traditional Spring - Cần deploy lên Tomcat external
// 1. Build WAR file
// 2. Deploy lên Tomcat
// 3. Start Tomcat
// 4. Access qua http://localhost:8080/myapp

// Spring Boot - Embedded Tomcat
public class DemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);  // Tự start server
    }
}

// Build JAR và chạy đơn giản
// java -jar demo.jar
// Tự start trên http://localhost:8080</code></pre>
                
                <h4>📊 Production-Ready Features</h4>
                <ul>
                    <li><strong>Health Checks:</strong> /actuator/health - Kiểm tra tình trạng app</li>
                    <li><strong>Metrics:</strong> /actuator/metrics - Thống kê performance</li>
                    <li><strong>Environment:</strong> /actuator/env - Config properties</li>
                    <li><strong>Logging:</strong> Auto config với Logback</li>
                    <li><strong>Externalized Config:</strong> application.properties/yml</li>
                </ul>
                
                <h4>💡 Tại sao dùng Spring Boot?</h4>
                <ul>
                    <li><strong>Rapid Development:</strong> Tạo project trong vài phút</li>
                    <li><strong>Opinionated:</strong> Best practices mặc định</li>
                    <li><strong>Microservices Ready:</strong> Ideal cho architecture hiện đại</li>
                    <li><strong>Large Ecosystem:</strong> Hàng ngàn starters sẵn có</li>
                    <li><strong>Community:</strong> Cộng đồng lớn, tài liệu phong phú</li>
                </ul>
                """
        ));
        
        put(12, Map.of(
            "title", "@SpringBootApplication & Component Scan",
            "description", "Vì sao Controller không chạy, Debug lỗi 404",
            "section", "PHẦN III – SPRING BOOT Cƒơ BẢN",
            "content", "@SpringBootApplication tự động scan component trong package hiện tại và sub-package. Controller không chạy thường do sai package hoặc thiếu annotation. Lỗi 404 do routing không đúng."
        ));
        
        put(13, Map.of(
            "title", "Controller & Routing",
            "description", "@Controller, @RestController, @GetMapping, @PostMapping",
            "section", "PHẦN III – SPRING BOOT CƠ BẢN",
            "content", "@Controller trả về view, @RestController trả về JSON. @GetMapping xử lý HTTP GET, @PostMapping xử lý HTTP POST. Đây là cách Spring Boot handle HTTP requests."
        ));
        
        put(14, Map.of(
            "title", "View với Thymeleaf",
            "description", "So sánh Blade / Twig, Render HTML trong Spring",
            "section", "PHẦN III – SPRING BOOT CƠ BẢN",
            "content", "Thymeleaf là template engine của Java, tương tự Blade (Laravel) hay Twig (Symfony). Cho phép render HTML động với dữ liệu từ Controller. Cú pháp th:text, th:if, th:each."
        ));
        
        // PHẦN IV – ỨNG DỤNG THỰC TẾ  
        put(15, Map.of(
            "title", "Layout chung & Static Resource",
            "description", "CSS, JS trong Spring, Header / Footer",
            "section", "PHẦN IV – ỨNG DỤNG THỰC TẾ",
            "content", """
                <h3>🎯 Mục tiêu</h3>
                <p>Tạo layout chung cho website, quản lý CSS/JS và tạo header/footer có thể tái sử dụng.</p>
                
                <h4>📁 Cấu trúc Static Resources</h4>
                <pre><code>src/main/resources/
├── static/           # Static files (CSS, JS, images)
│   ├── css/
│   │   ├── bootstrap.min.css
│   │   └── style.css
│   ├── js/
│   │   ├── bootstrap.min.js
│   │   └── script.js
│   └── images/
│       ├── logo.png
│       └── banner.jpg
├── templates/        # Thymeleaf templates
│   ├── fragments/
│   │   ├── header.html
│   │   └── footer.html
│   ├── layout/
│   │   └── main.html
│   ├── index.html
│   └── lesson.html
└── application.properties</code></pre>
                
                <h4>🎨 Tạo CSS chính - style.css</h4>
                <pre><code>/* src/main/resources/static/css/style.css */
:root {
    --primary-color: #007bff;
    --secondary-color: #6c757d;
    --success-color: #28a745;
    --danger-color: #dc3545;
    --warning-color: #ffc107;
    --info-color: #17a2b8;
    --light-color: #f8f9fa;
    --dark-color: #343a40;
}

body {
    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
    line-height: 1.6;
    color: #333;
    background-color: #f8f9fa;
}

.navbar-brand {
    font-weight: bold;
    font-size: 1.5rem;
}

.lesson-card {
    transition: transform 0.2s ease-in-out;
    border: none;
    box-shadow: 0 2px 8px rgba(0,0,0,0.1);
}

.lesson-card:hover {
    transform: translateY(-5px);
    box-shadow: 0 4px 16px rgba(0,0,0,0.15);
}

.section-header {
    background: linear-gradient(45deg, var(--primary-color), var(--info-color));
    color: white;
    padding: 1rem;
    border-radius: 0.5rem;
    margin: 2rem 0 1rem 0;
}

footer {
    background-color: var(--dark-color);
    color: white;
    padding: 2rem 0;
    margin-top: 3rem;
}</code></pre>
                
                <h4>🧩 Tạo Layout Fragments</h4>
                <p><strong>Header Fragment - templates/fragments/header.html</strong></p>
                <pre><code>&lt;!DOCTYPE html&gt;
&lt;html xmlns:th="http://www.thymeleaf.org"&gt;
&lt;head th:fragment="head(title)"&gt;
    &lt;meta charset="UTF-8"&gt;
    &lt;meta name="viewport" content="width=device-width, initial-scale=1.0"&gt;
    &lt;title th:text="${title} + ' - Java Spring Boot Tutorial'"&gt;Java Tutorial&lt;/title&gt;
    
    &lt;!-- Bootstrap CSS --&gt;
    &lt;link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" 
          rel="stylesheet"&gt;
    &lt;!-- Font Awesome --&gt;
    &lt;link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" 
          rel="stylesheet"&gt;
    &lt;!-- Custom CSS --&gt;
    &lt;link th:href="@{/css/style.css}" rel="stylesheet"&gt;
&lt;/head&gt;

&lt;nav th:fragment="navbar" class="navbar navbar-expand-lg navbar-dark bg-primary"&gt;
    &lt;div class="container"&gt;
        &lt;a class="navbar-brand" th:href="@{/}"&gt;
            &lt;i class="fas fa-graduation-cap me-2"&gt;&lt;/i&gt;
            Java Spring Tutorial
        &lt;/a&gt;
        
        &lt;button class="navbar-toggler" type="button" 
                data-bs-toggle="collapse" data-bs-target="#navbarNav"&gt;
            &lt;span class="navbar-toggler-icon"&gt;&lt;/span&gt;
        &lt;/button&gt;
        
        &lt;div class="collapse navbar-collapse" id="navbarNav"&gt;
            &lt;ul class="navbar-nav ms-auto"&gt;
                &lt;li class="nav-item"&gt;
                    &lt;a class="nav-link" th:href="@{/}"&gt;
                        &lt;i class="fas fa-home me-1"&gt;&lt;/i&gt;Trang chủ
                    &lt;/a&gt;
                &lt;/li&gt;
                &lt;li class="nav-item"&gt;
                    &lt;a class="nav-link" th:href="@{/lesson/1}"&gt;
                        &lt;i class="fas fa-book me-1"&gt;&lt;/i&gt;Bắt đầu học
                    &lt;/a&gt;
                &lt;/li&gt;
                &lt;li class="nav-item"&gt;
                    &lt;a class="nav-link" href="#"&gt;
                        &lt;i class="fas fa-user me-1"&gt;&lt;/i&gt;Tài khoản
                    &lt;/a&gt;
                &lt;/li&gt;
            &lt;/ul&gt;
        &lt;/div&gt;
    &lt;/div&gt;
&lt;/nav&gt;
&lt;/html&gt;</code></pre>
                
                <p><strong>Footer Fragment - templates/fragments/footer.html</strong></p>
                <pre><code>&lt;footer th:fragment="footer" class="footer mt-auto"&gt;
    &lt;div class="container"&gt;
        &lt;div class="row"&gt;
            &lt;div class="col-md-6"&gt;
                &lt;h5&gt;&lt;i class="fas fa-graduation-cap me-2"&gt;&lt;/i&gt;Java Spring Tutorial&lt;/h5&gt;
                &lt;p&gt;Học Java Spring Boot từ cơ bản đến nâng cao. 
                   Từ concept đến ứng dụng thực tế.&lt;/p&gt;
            &lt;/div&gt;
            &lt;div class="col-md-3"&gt;
                &lt;h6&gt;Liên kết&lt;/h6&gt;
                &lt;ul class="list-unstyled"&gt;
                    &lt;li&gt;&lt;a href="#" class="text-light"&gt;Về chúng tôi&lt;/a&gt;&lt;/li&gt;
                    &lt;li&gt;&lt;a href="#" class="text-light"&gt;Liên hệ&lt;/a&gt;&lt;/li&gt;
                    &lt;li&gt;&lt;a href="#" class="text-light"&gt;Blog&lt;/a&gt;&lt;/li&gt;
                &lt;/ul&gt;
            &lt;/div&gt;
            &lt;div class="col-md-3"&gt;
                &lt;h6&gt;Theo dõi&lt;/h6&gt;
                &lt;a href="#" class="text-light me-3"&gt;&lt;i class="fab fa-facebook-f"&gt;&lt;/i&gt;&lt;/a&gt;
                &lt;a href="#" class="text-light me-3"&gt;&lt;i class="fab fa-twitter"&gt;&lt;/i&gt;&lt;/a&gt;
                &lt;a href="#" class="text-light me-3"&gt;&lt;i class="fab fa-linkedin-in"&gt;&lt;/i&gt;&lt;/a&gt;
                &lt;a href="#" class="text-light"&gt;&lt;i class="fab fa-github"&gt;&lt;/i&gt;&lt;/a&gt;
            &lt;/div&gt;
        &lt;/div&gt;
        &lt;hr class="mt-4 mb-3"&gt;
        &lt;div class="row"&gt;
            &lt;div class="col-12 text-center"&gt;
                &lt;p class="mb-0"&gt;&amp;copy; 2025 Java Spring Tutorial. All rights reserved.&lt;/p&gt;
            &lt;/div&gt;
        &lt;/div&gt;
    &lt;/div&gt;
&lt;/footer&gt;

&lt;!-- Bootstrap JS --&gt;
&lt;script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"&gt;&lt;/script&gt;
&lt;!-- Custom JS --&gt;
&lt;script th:src="@{/js/script.js}"&gt;&lt;/script&gt;</code></pre>
                
                <h4>⚡ JavaScript Enhancement - script.js</h4>
                <pre><code>// src/main/resources/static/js/script.js
document.addEventListener('DOMContentLoaded', function() {
    // Smooth scrolling for anchor links
    document.querySelectorAll('a[href^="#"]').forEach(anchor => {
        anchor.addEventListener('click', function (e) {
            e.preventDefault();
            const target = document.querySelector(this.getAttribute('href'));
            if (target) {
                target.scrollIntoView({
                    behavior: 'smooth',
                    block: 'start'
                });
            }
        });
    });
    
    // Progress bar for lesson reading
    if (window.location.pathname.includes('/lesson/')) {
        const progressBar = document.createElement('div');
        progressBar.style.cssText = `
            position: fixed; top: 0; left: 0; width: 0%; height: 3px;
            background: linear-gradient(45deg, #007bff, #17a2b8);
            transition: width 0.3s ease; z-index: 9999;
        `;
        document.body.appendChild(progressBar);
        
        window.addEventListener('scroll', function() {
            const winScroll = document.body.scrollTop || document.documentElement.scrollTop;
            const height = document.documentElement.scrollHeight - document.documentElement.clientHeight;
            const scrolled = (winScroll / height) * 100;
            progressBar.style.width = scrolled + '%';
        });
    }
    
    // Code syntax highlighting enhancement
    document.querySelectorAll('pre code').forEach(block => {
        block.addEventListener('click', function() {
            navigator.clipboard.writeText(this.textContent);
            
            // Show copy confirmation
            const tooltip = document.createElement('div');
            tooltip.textContent = 'Copied!';
            tooltip.style.cssText = `
                position: absolute; background: #28a745; color: white;
                padding: 0.5rem; border-radius: 0.25rem; font-size: 0.8rem;
                z-index: 1000; opacity: 0; transition: opacity 0.3s;
            `;
            this.parentElement.style.position = 'relative';
            this.parentElement.appendChild(tooltip);
            
            setTimeout(() => tooltip.style.opacity = '1', 10);
            setTimeout(() => {
                tooltip.style.opacity = '0';
                setTimeout(() => tooltip.remove(), 300);
            }, 1500);
        });
    });
});
</code></pre>
                
                <h4>💡 URL Mapping cho Static Resources</h4>
                <table>
                    <tr><th>File Location</th><th>URL</th></tr>
                    <tr><td>/static/css/style.css</td><td>/css/style.css</td></tr>
                    <tr><td>/static/js/script.js</td><td>/js/script.js</td></tr>
                    <tr><td>/static/images/logo.png</td><td>/images/logo.png</td></tr>
                </table>
                
                <h4>🔧 Configuration (application.properties)</h4>
                <pre><code># Static resource caching
spring.web.resources.cache.cachecontrol.max-age=3600

# Thymeleaf configuration
spring.thymeleaf.cache=false
spring.thymeleaf.prefix=classpath:/templates/
spring.thymeleaf.suffix=.html
spring.thymeleaf.encoding=UTF-8
spring.thymeleaf.mode=HTML</code></pre>
                
                <h4>🎯 Ví dụ thực hành: Blog Layout</h4>
                <pre><code>@Controller
public class BlogController {
    
    @GetMapping("/blog")
    public String blogList(Model model) {
        List&lt;BlogPost&gt; posts = Arrays.asList(
            new BlogPost("Học Java cơ bản", "java-co-ban", "2025-01-15"),
            new BlogPost("Spring Boot Tutorial", "spring-boot-tutorial", "2025-01-14"),
            new BlogPost("Database với JPA", "database-jpa", "2025-01-13")
        );
        
        model.addAttribute("title", "Blog");
        model.addAttribute("posts", posts);
        return "blog/list";
    }
    
    @GetMapping("/blog/{slug}")
    public String blogDetail(@PathVariable String slug, Model model) {
        BlogPost post = findPostBySlug(slug);
        model.addAttribute("title", post.getTitle());
        model.addAttribute("post", post);
        return "blog/detail";
    }
}

// blog/list.html
&lt;!DOCTYPE html&gt;
&lt;html xmlns:th="http://www.thymeleaf.org"&gt;
&lt;head th:replace="fragments/header :: head(${title})"&gt;&lt;/head&gt;
&lt;body&gt;
    &lt;nav th:replace="fragments/header :: navbar"&gt;&lt;/nav&gt;
    
    &lt;div class="container mt-4"&gt;
        &lt;h1 class="mb-4"&gt;📝 Blog Posts&lt;/h1&gt;
        
        &lt;div class="row"&gt;
            &lt;div class="col-md-8"&gt;
                &lt;div th:each="post : ${posts}" class="card mb-3"&gt;
                    &lt;div class="card-body"&gt;
                        &lt;h5 class="card-title" th:text="${post.title}"&gt;Post Title&lt;/h5&gt;
                        &lt;p class="card-text text-muted" th:text="${post.excerpt}"&gt;Excerpt&lt;/p&gt;
                        &lt;a th:href="@{/blog/{slug}(slug=${post.slug})}" 
                           class="btn btn-primary"&gt;Đọc thêm&lt;/a&gt;
                    &lt;/div&gt;
                &lt;/div&gt;
            &lt;/div&gt;
            
            &lt;div class="col-md-4"&gt;
                &lt;div class="card"&gt;
                    &lt;div class="card-header"&gt;📚 Categories&lt;/div&gt;
                    &lt;div class="card-body"&gt;
                        &lt;a href="#" class="badge bg-primary me-1"&gt;Java&lt;/a&gt;
                        &lt;a href="#" class="badge bg-success me-1"&gt;Spring&lt;/a&gt;
                        &lt;a href="#" class="badge bg-info me-1"&gt;Database&lt;/a&gt;
                    &lt;/div&gt;
                &lt;/div&gt;
            &lt;/div&gt;
        &lt;/div&gt;
    &lt;/div&gt;
    
    &lt;footer th:replace="fragments/footer :: footer"&gt;&lt;/footer&gt;
&lt;/body&gt;
&lt;/html&gt;</code></pre>
                """
        ));
        
        put(16, Map.of(
            "title", "Truyền dữ liệu từ Controller sang View", 
            "description", "Model, Loop, condition trong Thymeleaf",
            "section", "PHẦN IV – ỨNG DỤNG THỰC TẾ",
            "content", """
                <h3>🎯 Mục tiêu</h3>
                <p>Hiểu cách truyền dữ liệu từ Controller sang View, sử dụng Thymeleaf để hiển thị và xử lý dữ liệu động.</p>
                
                <h4>📤 Controller - Truyền dữ liệu</h4>
                <pre><code>@Controller
public class StudentController {
    
    @GetMapping("/students")
    public String listStudents(Model model) {
        // Tạo danh sách sinh viên
        List&lt;Student&gt; students = Arrays.asList(
            new Student(1, "Nguyen Van A", 22, "CNTT", 3.5),
            new Student(2, "Tran Thi B", 21, "Kinh tế", 3.8),
            new Student(3, "Le Van C", 23, "Cơ khí", 3.2)
        );
        
        // Truyền dữ liệu đơn lẻ
        model.addAttribute("title", "Danh sách sinh viên");
        model.addAttribute("totalCount", students.size());
        model.addAttribute("currentYear", Year.now().getValue());
        
        // Truyền collection
        model.addAttribute("students", students);
        
        // Truyền Map
        Map&lt;String, Integer&gt; statsMap = new HashMap&lt;&gt;();
        statsMap.put("CNTT", 150);
        statsMap.put("Kinh tế", 200);
        statsMap.put("Cơ khí", 120);
        model.addAttribute("departmentStats", statsMap);
        
        // Truyền boolean
        model.addAttribute("hasStudents", !students.isEmpty());
        
        return "students/list";  // -> templates/students/list.html
    }
    
    @GetMapping("/student/{id}")
    public String studentDetail(@PathVariable Long id, Model model) {
        Student student = findStudentById(id);
        
        if (student == null) {
            model.addAttribute("errorMessage", "Sinh viên không tồn tại");
            return "error/404";
        }
        
        model.addAttribute("student", student);
        model.addAttribute("pageTitle", "Chi tiết: " + student.getName());
        
        return "students/detail";
    }
}</code></pre>
                
                <h4>🎨 View - Nhận và hiển thị dữ liệu</h4>
                <p><strong>templates/students/list.html</strong></p>
                <pre><code>&lt;!DOCTYPE html&gt;
&lt;html xmlns:th="http://www.thymeleaf.org"&gt;
&lt;head&gt;
    &lt;title th:text="${title}"&gt;Student List&lt;/title&gt;
&lt;/head&gt;
&lt;body&gt;
    &lt;div class="container"&gt;
        &lt;!-- Hiển thị text đơn giản --&gt;
        &lt;h1 th:text="${title}"&gt;Danh sách sinh viên&lt;/h1&gt;
        &lt;p&gt;Năm học: &lt;span th:text="${currentYear}"&gt;2025&lt;/span&gt;&lt;/p&gt;
        
        &lt;!-- Conditional rendering --&gt;
        &lt;div th:if="${hasStudents}" class="alert alert-info"&gt;
            Có &lt;strong th:text="${totalCount}"&gt;0&lt;/strong&gt; sinh viên trong hệ thống
        &lt;/div&gt;
        
        &lt;div th:unless="${hasStudents}" class="alert alert-warning"&gt;
            Chưa có sinh viên nào trong hệ thống.
        &lt;/div&gt;
        
        &lt;!-- Loop through collection --&gt;
        &lt;div th:if="${hasStudents}"&gt;
            &lt;table class="table table-striped"&gt;
                &lt;thead&gt;
                    &lt;tr&gt;
                        &lt;th&gt;STT&lt;/th&gt;
                        &lt;th&gt;Tên&lt;/th&gt;
                        &lt;th&gt;Tuổi&lt;/th&gt;
                        &lt;th&gt;Khoa&lt;/th&gt;
                        &lt;th&gt;GPA&lt;/th&gt;
                        &lt;th&gt;Xếp loại&lt;/th&gt;
                        &lt;th&gt;Hành động&lt;/th&gt;
                    &lt;/tr&gt;
                &lt;/thead&gt;
                &lt;tbody&gt;
                    &lt;!-- th:each với status variables --&gt;
                    &lt;tr th:each="student, iterStat : ${students}" 
                        th:class="${iterStat.even} ? 'table-light' : ''"&gt;
                        
                        &lt;td th:text="${iterStat.index + 1}"&gt;1&lt;/td&gt;
                        &lt;td th:text="${student.name}"&gt;Tên sinh viên&lt;/td&gt;
                        &lt;td th:text="${student.age}"&gt;20&lt;/td&gt;
                        &lt;td th:text="${student.department}"&gt;CNTT&lt;/td&gt;
                        &lt;td th:text="${#numbers.formatDecimal(student.gpa, 1, 1)}"&gt;3.5&lt;/td&gt;
                        
                        &lt;!-- Conditional class và content --&gt;
                        &lt;td th:class="${student.gpa &gt;= 3.5} ? 'text-success' : 
                                     ${student.gpa &gt;= 3.0} ? 'text-warning' : 'text-danger'"&gt;
                            &lt;span th:if="${student.gpa &gt;= 3.5}"&gt;Giỏi&lt;/span&gt;
                            &lt;span th:if="${student.gpa &gt;= 3.0 and student.gpa &lt; 3.5}"&gt;Khá&lt;/span&gt;
                            &lt;span th:if="${student.gpa &lt; 3.0}"&gt;Trung bình&lt;/span&gt;
                        &lt;/td&gt;
                        
                        &lt;td&gt;
                            &lt;a th:href="@{/student/{id}(id=${student.id})}" 
                               class="btn btn-primary btn-sm"&gt;
                                Chi tiết
                            &lt;/a&gt;
                        &lt;/td&gt;
                    &lt;/tr&gt;
                &lt;/tbody&gt;
            &lt;/table&gt;
        &lt;/div&gt;
        
        &lt;!-- Loop through Map --&gt;
        &lt;div class="mt-4"&gt;
            &lt;h3&gt;Thống kê theo khoa&lt;/h3&gt;
            &lt;ul class="list-group"&gt;
                &lt;li th:each="entry : ${departmentStats}" 
                    class="list-group-item d-flex justify-content-between"&gt;
                    &lt;span th:text="${entry.key}"&gt;CNTT&lt;/span&gt;
                    &lt;badge class="badge bg-primary" th:text="${entry.value}"&gt;150&lt;/badge&gt;
                &lt;/li&gt;
            &lt;/ul&gt;
        &lt;/div&gt;
    &lt;/div&gt;
&lt;/body&gt;
&lt;/html&gt;</code></pre>
                
                <h4>🔧 Thymeleaf Utility Objects</h4>
                <pre><code>&lt;!-- Date/Time formatting --&gt;
&lt;span th:text="${#dates.format(student.birthDate, 'dd/MM/yyyy')}"&gt;&lt;/span&gt;
&lt;span th:text="${#temporals.format(student.createTime, 'HH:mm dd/MM/yyyy')}"&gt;&lt;/span&gt;

&lt;!-- Number formatting --&gt;
&lt;span th:text="${#numbers.formatCurrency(student.tuition)}"&gt;&lt;/span&gt;
&lt;span th:text="${#numbers.formatPercent(student.gpa / 4.0, 1, 1)}"&gt;&lt;/span&gt;

&lt;!-- String operations --&gt;
&lt;span th:text="${#strings.toUpperCase(student.department)}"&gt;&lt;/span&gt;
&lt;span th:text="${#strings.length(student.name)}"&gt;&lt;/span&gt;
&lt;span th:if="${#strings.contains(student.email, '@gmail.com')}"&gt;Gmail user&lt;/span&gt;

&lt;!-- Collection operations --&gt;
&lt;span th:text="${#lists.size(students)}"&gt;&lt;/span&gt;
&lt;span th:text="${#lists.isEmpty(students)}"&gt;&lt;/span&gt;

&lt;!-- Arrays --&gt;
&lt;span th:each="subject : ${#arrays.toStringArray(student.subjects)}" 
      th:text="${subject}"&gt;&lt;/span&gt;</code></pre>
                
                <h4>⚡ Advanced Thymeleaf Features</h4>
                <pre><code>&lt;!-- Elvis operator (null-safe) --&gt;
&lt;span th:text="${student.nickname} ?: 'Chưa có nickname'"&gt;&lt;/span&gt;

&lt;!-- Multiple conditions --&gt;
&lt;div th:if="${student.age &gt; 18 and student.gpa &gt; 3.0}"&gt;
    Đủ điều kiện học bổng
&lt;/div&gt;

&lt;!-- Switch-case --&gt;
&lt;div th:switch="${student.department}"&gt;
    &lt;span th:case="'CNTT'" class="badge bg-info"&gt;Công nghệ thông tin&lt;/span&gt;
    &lt;span th:case="'Kinh tế'" class="badge bg-success"&gt;Kinh tế&lt;/span&gt;
    &lt;span th:case="*" class="badge bg-secondary"&gt;Khác&lt;/span&gt;
&lt;/div&gt;

&lt;!-- Fragment inclusion --&gt;
&lt;div th:insert="fragments/student-card :: card(${student})"&gt;&lt;/div&gt;

&lt;!-- Inline expressions --&gt;
&lt;script th:inline="javascript"&gt;
    var students = [[${students}]];
    var totalCount = [[${totalCount}]];
    console.log('Loaded ' + totalCount + ' students');
&lt;/script&gt;</code></pre>
                
                <h4>🎯 Ví dụ thực hành: Dashboard Analytics</h4>
                <pre><code>@Controller
public class DashboardController {
    
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        // Sales data
        Map&lt;String, Object&gt; salesData = new HashMap&lt;&gt;();
        salesData.put("totalRevenue", 125000.50);
        salesData.put("totalOrders", 1250);
        salesData.put("avgOrderValue", 100.0);
        salesData.put("growthRate", 15.5);
        
        // Monthly sales
        List&lt;SalesMonth&gt; monthlySales = Arrays.asList(
            new SalesMonth("Jan", 10000, 100),
            new SalesMonth("Feb", 12000, 120),
            new SalesMonth("Mar", 15000, 140)
        );
        
        // Top products
        List&lt;Product&gt; topProducts = getTopProducts(5);
        
        // User statistics
        Map&lt;String, Integer&gt; userStats = new HashMap&lt;&gt;();
        userStats.put("activeUsers", 1205);
        userStats.put("newUsers", 89);
        userStats.put("returningUsers", 1116);
        
        model.addAttribute("salesData", salesData);
        model.addAttribute("monthlySales", monthlySales);
        model.addAttribute("topProducts", topProducts);
        model.addAttribute("userStats", userStats);
        model.addAttribute("lastUpdated", LocalDateTime.now());
        
        return "admin/dashboard";
    }
}

// dashboard.html
&lt;div class="container-fluid"&gt;
    &lt;div class="row"&gt;
        &lt;!-- Sales cards --&gt;
        &lt;div class="col-md-3"&gt;
            &lt;div class="card text-white bg-primary"&gt;
                &lt;div class="card-body"&gt;
                    &lt;h4 th:text="${#numbers.formatCurrency(salesData.totalRevenue)}"&gt;$125,000&lt;/h4&gt;
                    &lt;p&gt;Total Revenue&lt;/p&gt;
                &lt;/div&gt;
            &lt;/div&gt;
        &lt;/div&gt;
        
        &lt;div class="col-md-3"&gt;
            &lt;div class="card text-white bg-success"&gt;
                &lt;div class="card-body"&gt;
                    &lt;h4 th:text="${salesData.totalOrders}"&gt;1,250&lt;/h4&gt;
                    &lt;p&gt;Total Orders&lt;/p&gt;
                &lt;/div&gt;
            &lt;/div&gt;
        &lt;/div&gt;
    &lt;/div&gt;
    
    &lt;!-- Charts --&gt;
    &lt;div class="row mt-4"&gt;
        &lt;div class="col-md-8"&gt;
            &lt;div class="card"&gt;
                &lt;div class="card-header"&gt;Monthly Sales&lt;/div&gt;
                &lt;div class="card-body"&gt;
                    &lt;canvas id="salesChart"&gt;&lt;/canvas&gt;
                &lt;/div&gt;
            &lt;/div&gt;
        &lt;/div&gt;
        
        &lt;div class="col-md-4"&gt;
            &lt;div class="card"&gt;
                &lt;div class="card-header"&gt;Top Products&lt;/div&gt;
                &lt;div class="card-body"&gt;
                    &lt;div th:each="product, iterStat : ${topProducts}" 
                         th:if="${iterStat.index &lt; 5}"
                         class="d-flex justify-content-between mb-2"&gt;
                        &lt;span th:text="${product.name}"&gt;Product Name&lt;/span&gt;
                        &lt;span th:text="${product.sales}"&gt;100&lt;/span&gt;
                    &lt;/div&gt;
                &lt;/div&gt;
            &lt;/div&gt;
        &lt;/div&gt;
    &lt;/div&gt;
&lt;/div&gt;

&lt;script th:inline="javascript"&gt;
    // Pass data to JavaScript
    var salesData = [[${monthlySales}]];
    var months = [];
    var revenues = [];
    
    salesData.forEach(function(item) {
        months.push(item.month);
        revenues.push(item.revenue);
    });
    
    // Create chart
    var ctx = document.getElementById('salesChart').getContext('2d');
    new Chart(ctx, {
        type: 'line',
        data: {
            labels: months,
            datasets: [{
                label: 'Revenue',
                data: revenues,
                borderColor: 'rgb(75, 192, 192)',
                fill: false
            }]
        }
    });
&lt;/script&gt;</code></pre>
                
                <h4>💡 Best Practices</h4>
                <ul>
                    <li><strong>Null safety:</strong> Luôn check null với th:if hoặc Elvis operator</li>
                    <li><strong>Performance:</strong> Tránh logic phức tạp trong view, xử lý ở Controller</li>
                    <li><strong>Security:</strong> Dùng th:text thay vì th:utext để tránh XSS</li>
                    <li><strong>Internationalization:</strong> Dùng #{message.key} cho đa ngôn ngữ</li>
                    <li><strong>URL building:</strong> Luôn dùng @{/path} cho URL</li>
                </ul>
                """
        ));
        
        put(17, Map.of(
            "title", "Tạo trang danh sách & trang chi tiết",
            "description", "Routing động, /lesson/{id}",
            "section", "PHẦN IV – ỨNG DỤNG THỰC TẾ", 
            "content", """
                <h3>🎯 Mục tiêu</h3>
                <p>Tạo hệ thống routing động để hiển thị danh sách và trang chi tiết với URL parameters.</p>
                
                <h4>🚀 Dynamic Routing với @PathVariable</h4>
                <pre><code>@Controller
@RequestMapping("/products")
public class ProductController {
    
    // Danh sách sản phẩm với phân trang
    @GetMapping
    public String list(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String category,
            Model model) {
        
        Page<Product> products = productService.findAll(page, size, category);
        
        model.addAttribute("products", products);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", products.getTotalPages());
        model.addAttribute("selectedCategory", category);
        model.addAttribute("categories", categoryService.findAll());
        
        return "products/list";
    }
    
    // Chi tiết sản phẩm
    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        try {
            Product product = productService.findById(id);
            List<Product> relatedProducts = productService.findRelated(product.getCategory(), 4);
            List<Review> reviews = reviewService.findByProductId(id);
            
            model.addAttribute("product", product);
            model.addAttribute("relatedProducts", relatedProducts);
            model.addAttribute("reviews", reviews);
            model.addAttribute("avgRating", reviews.stream()
                .mapToDouble(Review::getRating)
                .average()
                .orElse(0.0));
                
            return "products/detail";
            
        } catch (ProductNotFoundException e) {
            model.addAttribute("errorMessage", "Sản phẩm không tồn tại");
            return "error/404";
        }
    }
    
    // Multiple path variables
    @GetMapping("/category/{categorySlug}/brand/{brandSlug}")
    public String categoryBrand(
            @PathVariable String categorySlug, 
            @PathVariable String brandSlug,
            Model model) {
        
        Category category = categoryService.findBySlug(categorySlug);
        Brand brand = brandService.findBySlug(brandSlug);
        List<Product> products = productService.findByCategoryAndBrand(category, brand);
        
        model.addAttribute("category", category);
        model.addAttribute("brand", brand);
        model.addAttribute("products", products);
        model.addAttribute("breadcrumb", 
            String.format("Trang chủ > %s > %s", category.getName(), brand.getName()));
        
        return "products/category-brand";
    }
    
    // Optional path variables
    @GetMapping({"/search", "/search/{keyword}"})
    public String search(
            @PathVariable(required = false) String keyword,
            @RequestParam(defaultValue = "0") int page,
            Model model) {
        
        if (keyword == null || keyword.trim().isEmpty()) {
            return "products/search-form";
        }
        
        Page<Product> searchResults = productService.search(keyword, page);
        
        model.addAttribute("keyword", keyword);
        model.addAttribute("products", searchResults);
        model.addAttribute("totalResults", searchResults.getTotalElements());
        
        return "products/search-results";
    }
}</code></pre>

                <h4>📝 Service Layer Implementation</h4>
                <pre><code>@Service
public class ProductService {
    
    @Autowired
    private ProductRepository productRepository;
    
    public Page<Product> findAll(int page, int size, String category) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("name"));
        
        if (category != null && !category.isEmpty()) {
            return productRepository.findByCategory(category, pageable);
        }
        
        return productRepository.findAll(pageable);
    }
    
    public Product findById(Long id) {
        return productRepository.findById(id)
            .orElseThrow(() -> new ProductNotFoundException("Product not found: " + id));
    }
    
    public List<Product> findRelated(String category, int limit) {
        return productRepository.findTop4ByCategoryOrderByCreatedAtDesc(category);
    }
    
    public Page<Product> search(String keyword, int page) {
        Pageable pageable = PageRequest.of(page, 12);
        return productRepository.findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(
            keyword, keyword, pageable);
    }
}</code></pre>

                <h4>🎨 View Templates</h4>
                <p><strong>products/list.html - Trang danh sách</strong></p>
                <pre><code>&lt;!DOCTYPE html&gt;
&lt;html xmlns:th="http://www.thymeleaf.org"&gt;
&lt;head&gt;
    &lt;title&gt;Danh sách sản phẩm&lt;/title&gt;
    &lt;link th:href="@{/css/bootstrap.min.css}" rel="stylesheet"&gt;
&lt;/head&gt;
&lt;body&gt;
    &lt;div class="container mt-4"&gt;
        &lt;!-- Header với filter --&gt;
        &lt;div class="row mb-4"&gt;
            &lt;div class="col-md-8"&gt;
                &lt;h2&gt;Danh sách sản phẩm&lt;/h2&gt;
                &lt;p class="text-muted"&gt;
                    Hiển thị &lt;span th:text="${products.numberOfElements}"&gt;10&lt;/span&gt;
                    trong tổng &lt;span th:text="${products.totalElements}"&gt;100&lt;/span&gt; sản phẩm
                &lt;/p&gt;
            &lt;/div&gt;
            &lt;div class="col-md-4"&gt;
                &lt;form th:action="@{/products}" method="get" class="d-flex"&gt;
                    &lt;select name="category" class="form-select me-2"&gt;
                        &lt;option value=""&gt;Tất cả danh mục&lt;/option&gt;
                        &lt;option th:each="cat : ${categories}" 
                                th:value="${cat.slug}"
                                th:text="${cat.name}"
                                th:selected="${cat.slug == selectedCategory}"&gt;
                        &lt;/option&gt;
                    &lt;/select&gt;
                    &lt;button type="submit" class="btn btn-primary"&gt;Lọc&lt;/button&gt;
                &lt;/form&gt;
            &lt;/div&gt;
        &lt;/div&gt;

        &lt;!-- Product grid --&gt;
        &lt;div class="row"&gt;
            &lt;div class="col-md-4 mb-4" th:each="product : ${products}"&gt;
                &lt;div class="card h-100"&gt;
                    &lt;img th:src="@{'/images/' + ${product.image}}" 
                         class="card-img-top" style="height: 200px; object-fit: cover;"&gt;
                    &lt;div class="card-body d-flex flex-column"&gt;
                        &lt;h5 class="card-title" th:text="${product.name}"&gt;Product Name&lt;/h5&gt;
                        &lt;p class="card-text text-muted" th:text="${product.shortDescription}"&gt;Description&lt;/p&gt;
                        &lt;div class="mt-auto"&gt;
                            &lt;div class="d-flex justify-content-between align-items-center"&gt;
                                &lt;strong class="text-primary" 
                                        th:text="${#numbers.formatCurrency(product.price)}"&gt;$99.99&lt;/strong&gt;
                                &lt;a th:href="@{/products/{id}(id=${product.id})}" 
                                   class="btn btn-outline-primary btn-sm"&gt;
                                    Chi tiết
                                &lt;/a&gt;
                            &lt;/div&gt;
                        &lt;/div&gt;
                    &lt;/div&gt;
                &lt;/div&gt;
            &lt;/div&gt;
        &lt;/div&gt;

        &lt;!-- Pagination --&gt;
        &lt;nav th:if="${totalPages &gt; 1}"&gt;
            &lt;ul class="pagination justify-content-center"&gt;
                &lt;li class="page-item" th:classappend="${currentPage == 0} ? 'disabled'"&gt;
                    &lt;a class="page-link" 
                       th:href="@{/products(page=${currentPage-1}, category=${selectedCategory})}"&gt;
                        Trước
                    &lt;/a&gt;
                &lt;/li&gt;
                
                &lt;li class="page-item" 
                    th:each="pageNum : ${#numbers.sequence(0, totalPages-1)}"
                    th:classappend="${pageNum == currentPage} ? 'active'"&gt;
                    &lt;a class="page-link" 
                       th:href="@{/products(page=${pageNum}, category=${selectedCategory})}"
                       th:text="${pageNum + 1}"&gt;1&lt;/a&gt;
                &lt;/li&gt;
                
                &lt;li class="page-item" th:classappend="${currentPage == totalPages-1} ? 'disabled'"&gt;
                    &lt;a class="page-link" 
                       th:href="@{/products(page=${currentPage+1}, category=${selectedCategory})}"&gt;
                        Sau
                    &lt;/a&gt;
                &lt;/li&gt;
            &lt;/ul&gt;
        &lt;/nav&gt;
    &lt;/div&gt;
&lt;/body&gt;
&lt;/html&gt;</code></pre>

                <p><strong>products/detail.html - Trang chi tiết</strong></p>
                <pre><code>&lt;div class="container mt-4"&gt;
    &lt;!-- Breadcrumb --&gt;
    &lt;nav aria-label="breadcrumb"&gt;
        &lt;ol class="breadcrumb"&gt;
            &lt;li class="breadcrumb-item"&gt;&lt;a th:href="@{/}"&gt;Trang chủ&lt;/a&gt;&lt;/li&gt;
            &lt;li class="breadcrumb-item"&gt;&lt;a th:href="@{/products}"&gt;Sản phẩm&lt;/a&gt;&lt;/li&gt;
            &lt;li class="breadcrumb-item active" th:text="${product.name}"&gt;Chi tiết&lt;/li&gt;
        &lt;/ol&gt;
    &lt;/nav&gt;

    &lt;div class="row"&gt;
        &lt;!-- Product images --&gt;
        &lt;div class="col-md-6"&gt;
            &lt;img th:src="@{'/images/' + ${product.image}}" 
                 class="img-fluid rounded" th:alt="${product.name}"&gt;
        &lt;/div&gt;
        
        &lt;!-- Product info --&gt;
        &lt;div class="col-md-6"&gt;
            &lt;h1 th:text="${product.name}"&gt;Product Name&lt;/h1&gt;
            &lt;div class="mb-3"&gt;
                &lt;span class="badge bg-secondary me-2" th:text="${product.category}"&gt;Category&lt;/span&gt;
                &lt;span class="text-muted"&gt;SKU: &lt;span th:text="${product.sku}"&gt;ABC123&lt;/span&gt;&lt;/span&gt;
            &lt;/div&gt;
            
            &lt;!-- Rating --&gt;
            &lt;div class="mb-3" th:if="${!#lists.isEmpty(reviews)}"&gt;
                &lt;div class="d-flex align-items-center"&gt;
                    &lt;div class="stars me-2"&gt;
                        &lt;span th:each="star : ${#numbers.sequence(1, 5)}"
                              th:class="${star &lt;= avgRating} ? 'text-warning' : 'text-muted'"&gt;
                            ⭐
                        &lt;/span&gt;
                    &lt;/div&gt;
                    &lt;span th:text="${#numbers.formatDecimal(avgRating, 1, 1)}"&gt;4.5&lt;/span&gt;
                    &lt;span class="text-muted ms-1"&gt;
                        (&lt;span th:text="${#lists.size(reviews)}"&gt;10&lt;/span&gt; đánh giá)
                    &lt;/span&gt;
                &lt;/div&gt;
            &lt;/div&gt;
            
            &lt;h3 class="text-primary mb-3" 
                th:text="${#numbers.formatCurrency(product.price)}"&gt;$299.99&lt;/h3&gt;
            
            &lt;p th:text="${product.description}"&gt;Product description&lt;/p&gt;
            
            &lt;!-- Add to cart form --&gt;
            &lt;form class="mb-3"&gt;
                &lt;div class="row"&gt;
                    &lt;div class="col-md-3"&gt;
                        &lt;input type="number" class="form-control" value="1" min="1"&gt;
                    &lt;/div&gt;
                    &lt;div class="col-md-6"&gt;
                        &lt;button type="submit" class="btn btn-primary"&gt;
                            &lt;i class="fas fa-shopping-cart"&gt;&lt;/i&gt; Thêm vào giỏ
                        &lt;/button&gt;
                    &lt;/div&gt;
                &lt;/div&gt;
            &lt;/form&gt;
        &lt;/div&gt;
    &lt;/div&gt;
    
    &lt;!-- Related products --&gt;
    &lt;div class="row mt-5" th:if="${!#lists.isEmpty(relatedProducts)}"&gt;
        &lt;div class="col-12"&gt;
            &lt;h4&gt;Sản phẩm liên quan&lt;/h4&gt;
            &lt;div class="row"&gt;
                &lt;div class="col-md-3" th:each="related : ${relatedProducts}"&gt;
                    &lt;div class="card"&gt;
                        &lt;img th:src="@{'/images/' + ${related.image}}" class="card-img-top"&gt;
                        &lt;div class="card-body"&gt;
                            &lt;h6 class="card-title" th:text="${related.name}"&gt;Related Product&lt;/h6&gt;
                            &lt;p class="text-primary" th:text="${#numbers.formatCurrency(related.price)}"&gt;$199&lt;/p&gt;
                            &lt;a th:href="@{/products/{id}(id=${related.id})}" 
                               class="btn btn-outline-primary btn-sm"&gt;Xem&lt;/a&gt;
                        &lt;/div&gt;
                    &lt;/div&gt;
                &lt;/div&gt;
            &lt;/div&gt;
        &lt;/div&gt;
    &lt;/div&gt;
&lt;/div&gt;</code></pre>

                <h4>🔗 URL Pattern Examples</h4>
                <table>
                    <tr><th>URL</th><th>Controller Method</th><th>Description</th></tr>
                    <tr><td>/products</td><td>list()</td><td>Tất cả sản phẩm</td></tr>
                    <tr><td>/products?page=1</td><td>list(page=1)</td><td>Trang 2</td></tr>
                    <tr><td>/products?category=laptop</td><td>list(category="laptop")</td><td>Lọc theo danh mục</td></tr>
                    <tr><td>/products/123</td><td>detail(id=123)</td><td>Chi tiết sản phẩm</td></tr>
                    <tr><td>/products/search/laptop</td><td>search(keyword="laptop")</td><td>Tìm kiếm</td></tr>
                </table>

                <h4>💡 Best Practices</h4>
                <ul>
                    <li><strong>SEO friendly:</strong> Dùng slug thay vì ID trong URL</li>
                    <li><strong>Pagination:</strong> Luôn có phân trang cho danh sách lớn</li>
                    <li><strong>Error handling:</strong> Handle các trường hợp không tìm thấy</li>
                    <li><strong>Breadcrumb:</strong> Giúp user dễ navigation</li>
                    <li><strong>Related content:</strong> Tăng engagement</li>
                </ul>
                """
        ));
        
        put(18, Map.of(
            "title", "Build & Run Spring Boot",
            "description", "./mvnw spring-boot:run, Tạo file JAR",
            "section", "PHẦN IV – ỨNG DỤNG THỰC TẾ",
            "content", """
                <h3>🎯 Mục tiêu</h3>
                <p>Học cách build, run và deploy Spring Boot application trong các môi trường khác nhau.</p>
                
                <h4>🚀 Development Mode</h4>
                <pre><code># Chạy ứng dụng trong development
./mvnw spring-boot:run

# Windows
mvnw.cmd spring-boot:run

# Với profile cụ thể
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev

# Với JVM arguments
./mvnw spring-boot:run -Dspring-boot.run.jvmArguments="-Xmx512m -Xdebug"

# Với program arguments
./mvnw spring-boot:run -Dspring-boot.run.arguments="--server.port=8081 --debug"</code></pre>

                <h4>📦 Production Build</h4>
                <pre><code># Clean và build JAR
./mvnw clean package

# Skip tests (nhanh hơn)
./mvnw clean package -DskipTests

# Build với profile production
./mvnw clean package -Pprod

# Build với specific main class
./mvnw clean package -Dstart-class=com.viet.demo.DemoApplication</code></pre>

                <h4>📂 Cấu trúc Build Output</h4>
                <pre><code>target/
├── classes/                      # Compiled .class files
├── test-classes/                 # Test compiled files
├── generated-sources/            # Generated source code
├── maven-archiver/
├── maven-status/
├── demo-0.0.1-SNAPSHOT.jar      # Fat JAR (executable)
└── demo-0.0.1-SNAPSHOT.jar.original # Thin JAR (chỉ có code của mình)</code></pre>

                <h4>⚡ Chạy JAR File</h4>
                <pre><code># Chạy JAR file cơ bản
java -jar target/demo-0.0.1-SNAPSHOT.jar

# Với custom port
java -jar target/demo-0.0.1-SNAPSHOT.jar --server.port=9090

# Với profile
java -jar target/demo-0.0.1-SNAPSHOT.jar --spring.profiles.active=prod

# Với external config
java -jar target/demo-0.0.1-SNAPSHOT.jar --spring.config.location=classpath:/application.yml,./config/

# Với JVM tuning cho production
java -Xms512m -Xmx2048m -XX:+UseG1GC -jar target/demo-0.0.1-SNAPSHOT.jar

# Background execution (Linux/Mac)
nohup java -jar target/demo-0.0.1-SNAPSHOT.jar > app.log 2>&1 &

# Với logging level
java -jar target/demo-0.0.1-SNAPSHOT.jar --logging.level.com.viet.demo=DEBUG</code></pre>

                <h4>🔧 Maven Configuration</h4>
                <p><strong>pom.xml - Build settings</strong></p>
                <pre><code>&lt;build&gt;
    &lt;finalName&gt;my-spring-app&lt;/finalName&gt;
    
    &lt;plugins&gt;
        &lt;plugin&gt;
            &lt;groupId&gt;org.springframework.boot&lt;/groupId&gt;
            &lt;artifactId&gt;spring-boot-maven-plugin&lt;/artifactId&gt;
            &lt;configuration&gt;
                &lt;!-- Main class specification --&gt;
                &lt;mainClass&gt;com.viet.demo.DemoApplication&lt;/mainClass&gt;
                
                &lt;!-- Include/exclude dependencies --&gt;
                &lt;excludes&gt;
                    &lt;exclude&gt;
                        &lt;groupId&gt;org.projectlombok&lt;/groupId&gt;
                        &lt;artifactId&gt;lombok&lt;/artifactId&gt;
                    &lt;/exclude&gt;
                &lt;/excludes&gt;
                
                &lt;!-- Build info for actuator --&gt;
                &lt;executions&gt;
                    &lt;execution&gt;
                        &lt;goals&gt;
                            &lt;goal&gt;build-info&lt;/goal&gt;
                        &lt;/goals&gt;
                    &lt;/execution&gt;
                &lt;/executions&gt;
            &lt;/configuration&gt;
        &lt;/plugin&gt;
        
        &lt;!-- Surefire for testing --&gt;
        &lt;plugin&gt;
            &lt;groupId&gt;org.apache.maven.plugins&lt;/groupId&gt;
            &lt;artifactId&gt;maven-surefire-plugin&lt;/artifactId&gt;
            &lt;configuration&gt;
                &lt;skipTests&gt;false&lt;/skipTests&gt;
            &lt;/configuration&gt;
        &lt;/plugin&gt;
    &lt;/plugins&gt;
&lt;/build&gt;

&lt;!-- Profiles for different environments --&gt;
&lt;profiles&gt;
    &lt;profile&gt;
        &lt;id&gt;dev&lt;/id&gt;
        &lt;activation&gt;
            &lt;activeByDefault&gt;true&lt;/activeByDefault&gt;
        &lt;/activation&gt;
        &lt;properties&gt;
            &lt;spring.profiles.active&gt;dev&lt;/spring.profiles.active&gt;
        &lt;/properties&gt;
    &lt;/profile&gt;
    
    &lt;profile&gt;
        &lt;id&gt;prod&lt;/id&gt;
        &lt;properties&gt;
            &lt;spring.profiles.active&gt;prod&lt;/spring.profiles.active&gt;
        &lt;/properties&gt;
        &lt;build&gt;
            &lt;plugins&gt;
                &lt;plugin&gt;
                    &lt;groupId&gt;org.springframework.boot&lt;/groupId&gt;
                    &lt;artifactId&gt;spring-boot-maven-plugin&lt;/artifactId&gt;
                    &lt;configuration&gt;
                        &lt;optimizedLaunch&gt;true&lt;/optimizedLaunch&gt;
                    &lt;/configuration&gt;
                &lt;/plugin&gt;
            &lt;/plugins&gt;
        &lt;/build&gt;
    &lt;/profile&gt;
&lt;/profiles&gt;</code></pre>

                <h4>⚙️ Application Properties cho Build</h4>
                <pre><code># application.properties - Default
server.port=8080
spring.application.name=demo

# application-dev.properties - Development
server.port=8080
logging.level.com.viet.demo=DEBUG
spring.devtools.livereload.enabled=true

# application-prod.properties - Production
server.port=8080
logging.level.com.viet.demo=INFO
logging.pattern.console=%d{yyyy-MM-dd HH:mm:ss} - %msg%n
logging.pattern.file=%d{yyyy-MM-dd HH:mm:ss} [%thread] %-5level %logger{36} - %msg%n

# JVM optimizations for production
spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=false</code></pre>

                <h4>🐳 Docker Build</h4>
                <pre><code># Dockerfile
FROM openjdk:17-jre-slim

WORKDIR /app

# Copy JAR file
COPY target/demo-0.0.1-SNAPSHOT.jar app.jar

# Expose port
EXPOSE 8080

# Health check
HEALTHCHECK --interval=30s --timeout=3s --start-period=5s --retries=3 \
    CMD curl -f http://localhost:8080/actuator/health || exit 1

# Run application
ENTRYPOINT ["java", "-jar", "app.jar"]

# Build image
docker build -t my-spring-app .

# Run container
docker run -d -p 8080:8080 --name spring-container my-spring-app

# Run với environment variables
docker run -d -p 8080:8080 \
    -e SPRING_PROFILES_ACTIVE=prod \
    -e SERVER_PORT=8080 \
    --name spring-container my-spring-app</code></pre>

                <h4>🔍 Build Verification</h4>
                <pre><code># Check JAR contents
jar -tf target/demo-0.0.1-SNAPSHOT.jar | head -20

# Check main class
jar -xf target/demo-0.0.1-SNAPSHOT.jar META-INF/MANIFEST.MF
cat META-INF/MANIFEST.MF

# Run health check sau khi start
curl http://localhost:8080/actuator/health

# Check memory usage
jps -v | grep demo</code></pre>

                <h4>📊 Build Optimization</h4>
                <ul>
                    <li><strong>Layered JARs:</strong> Tách layers để optimize Docker builds</li>
                    <li><strong>Native compilation:</strong> GraalVM cho startup nhanh hơn</li>
                    <li><strong>Dependency management:</strong> Exclude unused dependencies</li>
                    <li><strong>Profile-specific builds:</strong> Khác nhau cho dev/prod</li>
                    <li><strong>Build caching:</strong> Sử dụng Maven local repository</li>
                </ul>

                <h4>⚠️ Common Build Issues</h4>
                <table>
                    <tr><th>Issue</th><th>Solution</th></tr>
                    <tr><td>Port already in use</td><td>Kill process: lsof -ti:8080 | xargs kill -9</td></tr>
                    <tr><td>Out of memory</td><td>Increase heap: -Xmx2048m</td></tr>
                    <tr><td>ClassNotFoundException</td><td>Check dependencies in pom.xml</td></tr>
                    <tr><td>Tests failing</td><td>Run with -DskipTests or fix tests</td></tr>
                    <tr><td>Permission denied</td><td>chmod +x mvnw</td></tr>
                </table>
                """
        ));
        
        put(19, Map.of(
            "title", "Triển khai Spring Boot lên EC2", 
            "description", "Chạy Java service, Reverse Proxy với Nginx",
            "section", "PHẦN IV – ỨNG DỤNG THỰC TẾ",
            "content", """
                <h3>🎯 Mục tiêu</h3>
                <p>Triển khai ứng dụng Spring Boot lên AWS EC2 với Nginx reverse proxy và auto-restart service.</p>
                
                <h4>☁️ Chuẩn bị EC2 Instance</h4>
                <pre><code># Connect to EC2
ssh -i "your-key.pem" ec2-user@your-ec2-public-ip

# Update system
sudo yum update -y

# Install Java 17
sudo yum install -y java-17-amazon-corretto-devel

# Verify Java installation
java -version
javac -version

# Create application user
sudo useradd -r -m -U -d /opt/spring-app -s /bin/false spring-app
sudo usermod -a -G spring-app ec2-user</code></pre>

                <h4>📦 Deploy Application</h4>
                <pre><code># Create application directory
sudo mkdir -p /opt/spring-app/{app,logs,config}
sudo chown -R spring-app:spring-app /opt/spring-app

# Upload JAR file (from local machine)
scp -i "your-key.pem" target/demo-0.0.1-SNAPSHOT.jar ec2-user@your-ec2-ip:/tmp/

# Move to application directory
sudo mv /tmp/demo-0.0.1-SNAPSHOT.jar /opt/spring-app/app/
sudo chown spring-app:spring-app /opt/spring-app/app/demo-0.0.1-SNAPSHOT.jar

# Create symbolic link for easy updates
sudo ln -sf /opt/spring-app/app/demo-0.0.1-SNAPSHOT.jar /opt/spring-app/app/spring-app.jar</code></pre>

                <h4>⚙️ Production Configuration</h4>
                <pre><code># Create production config
sudo tee /opt/spring-app/config/application-prod.properties << 'EOF'
# Server configuration
server.port=8080
server.address=127.0.0.1

# Database (if using RDS)
spring.datasource.url=jdbc:mysql://your-rds-endpoint:3306/mydb
spring.datasource.username=dbuser
spring.datasource.password=your-secure-password

# Logging configuration
logging.file.name=/opt/spring-app/logs/spring-app.log
logging.level.com.viet.demo=INFO
logging.level.org.springframework.security=WARN
logging.pattern.console=
logging.pattern.file=%d{yyyy-MM-dd HH:mm:ss} [%thread] %-5level %logger{36} - %msg%n

# JPA configuration
spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=false

# Actuator security
management.endpoints.web.exposure.include=health,info,metrics
management.endpoints.web.base-path=/actuator
management.endpoint.health.show-details=when-authorized

# Security
server.error.include-stacktrace=never
server.error.include-message=never
EOF

sudo chown spring-app:spring-app /opt/spring-app/config/application-prod.properties</code></pre>

                <h4>🔧 SystemD Service</h4>
                <pre><code># Create systemd service file
sudo tee /etc/systemd/system/spring-app.service << 'EOF'
[Unit]
Description=Spring Boot Application
After=syslog.target network.target

[Service]
Type=simple
User=spring-app
Group=spring-app
ExecStart=/usr/bin/java \
    -Xms512m \
    -Xmx1024m \
    -XX:+UseG1GC \
    -XX:+UseStringDeduplication \
    -Dspring.profiles.active=prod \
    -Dspring.config.location=classpath:/application.properties,/opt/spring-app/config/application-prod.properties \
    -jar /opt/spring-app/app/spring-app.jar

ExecStop=/bin/kill -15 $MAINPID
Restart=always
RestartSec=10
StandardOutput=journal
StandardError=journal
SyslogIdentifier=spring-app

# Security settings
NoNewPrivileges=yes
PrivateTmp=yes
PrivateDevices=yes
ProtectHome=yes
ProtectSystem=strict
ReadWritePaths=/opt/spring-app

# Environment
Environment=JAVA_HOME=/usr/lib/jvm/java-17-amazon-corretto
Environment=SPRING_PROFILES_ACTIVE=prod

[Install]
WantedBy=multi-user.target
EOF

# Reload systemd
sudo systemctl daemon-reload

# Enable service to start on boot
sudo systemctl enable spring-app

# Start service
sudo systemctl start spring-app

# Check status
sudo systemctl status spring-app

# View logs
sudo journalctl -u spring-app -f</code></pre>

                <h4>🌐 Nginx Reverse Proxy</h4>
                <pre><code># Install Nginx
sudo yum install -y nginx

# Create Nginx configuration
sudo tee /etc/nginx/conf.d/spring-app.conf << 'EOF'
# Rate limiting
limit_req_zone $binary_remote_addr zone=api:10m rate=10r/s;

upstream spring_backend {
    server 127.0.0.1:8080 max_fails=3 fail_timeout=30s;
    keepalive 32;
}

server {
    listen 80;
    server_name your-domain.com www.your-domain.com;
    
    # Security headers
    add_header X-Frame-Options "SAMEORIGIN" always;
    add_header X-Content-Type-Options "nosniff" always;
    add_header X-XSS-Protection "1; mode=block" always;
    add_header Referrer-Policy "strict-origin-when-cross-origin" always;
    
    # Gzip compression
    gzip on;
    gzip_types text/plain text/css application/json application/javascript text/xml application/xml application/xml+rss text/javascript;
    
    # Static files caching
    location ~* \\.(css|js|png|jpg|jpeg|gif|ico|svg|woff2?)$ {
        proxy_pass http://spring_backend;
        proxy_set_header Host $host;
        proxy_cache_valid 200 1h;
        add_header Cache-Control "public, max-age=3600";
    }
    
    # Health check endpoint
    location /actuator/health {
        proxy_pass http://spring_backend;
        proxy_set_header Host $host;
        access_log off;
    }
    
    # Main application
    location / {
        # Rate limiting
        limit_req zone=api burst=20 nodelay;
        
        proxy_pass http://spring_backend;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
        proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
        proxy_set_header X-Forwarded-Proto $scheme;
        
        # Timeouts
        proxy_connect_timeout 60s;
        proxy_send_timeout 60s;
        proxy_read_timeout 60s;
        
        # Buffer size
        proxy_buffer_size 4k;
        proxy_buffers 8 4k;
        proxy_busy_buffers_size 8k;
    }
    
    # Error pages
    error_page 502 503 504 /50x.html;
    location = /50x.html {
        root /usr/share/nginx/html;
    }
}
EOF

# Test Nginx configuration
sudo nginx -t

# Start and enable Nginx
sudo systemctl enable nginx
sudo systemctl start nginx

# Check status
sudo systemctl status nginx</code></pre>

                <h4>🔒 SSL Certificate (Let's Encrypt)</h4>
                <pre><code># Install Certbot
sudo yum install -y certbot python3-certbot-nginx

# Get SSL certificate
sudo certbot --nginx -d your-domain.com -d www.your-domain.com

# Verify auto-renewal
sudo certbot renew --dry-run

# Check certificate status
sudo certbot certificates</code></pre>

                <h4>📊 Monitoring & Logging</h4>
                <pre><code># Install CloudWatch agent (optional)
sudo yum install -y amazon-cloudwatch-agent

# Log rotation for application logs
sudo tee /etc/logrotate.d/spring-app << 'EOF'
/opt/spring-app/logs/*.log {
    daily
    missingok
    rotate 30
    compress
    delaycompress
    notifempty
    copytruncate
    create 644 spring-app spring-app
}
EOF

# Create monitoring script
sudo tee /opt/spring-app/monitor.sh << 'EOF'
#!/bin/bash

# Check if application is running
if ! systemctl is-active --quiet spring-app; then
    echo "$(date): Spring app is down, restarting..."
    sudo systemctl restart spring-app
fi

# Check memory usage
MEMORY_USAGE=$(ps aux | grep spring-app.jar | grep -v grep | awk '{print $4}')
if (( $(echo "$MEMORY_USAGE > 80" | bc -l) )); then
    echo "$(date): High memory usage: $MEMORY_USAGE%"
fi

# Check disk space
DISK_USAGE=$(df -h /opt/spring-app | tail -1 | awk '{print $5}' | sed 's/%//')
if [ $DISK_USAGE -gt 80 ]; then
    echo "$(date): High disk usage: $DISK_USAGE%"
fi
EOF

sudo chmod +x /opt/spring-app/monitor.sh

# Add to crontab
echo "*/5 * * * * /opt/spring-app/monitor.sh >> /opt/spring-app/logs/monitor.log 2>&1" | sudo crontab -</code></pre>

                <h4>🚀 Deployment Script</h4>
                <pre><code>#!/bin/bash
# deploy.sh - Automated deployment script

set -e

APP_NAME="spring-app"
APP_USER="spring-app"
APP_DIR="/opt/spring-app"
JAR_NAME="demo-0.0.1-SNAPSHOT.jar"
BACKUP_DIR="$APP_DIR/backup"

echo "Starting deployment..."

# Create backup
sudo mkdir -p $BACKUP_DIR
sudo cp $APP_DIR/app/spring-app.jar $BACKUP_DIR/spring-app-$(date +%Y%m%d-%H%M%S).jar

# Upload new JAR
scp -i ~/.ssh/your-key.pem target/$JAR_NAME ec2-user@your-ec2-ip:/tmp/

# Deploy
ssh -i ~/.ssh/your-key.pem ec2-user@your-ec2-ip << 'ENDSSH'
    # Stop application
    sudo systemctl stop spring-app
    
    # Replace JAR
    sudo mv /tmp/demo-0.0.1-SNAPSHOT.jar /opt/spring-app/app/
    sudo chown spring-app:spring-app /opt/spring-app/app/demo-0.0.1-SNAPSHOT.jar
    sudo ln -sf /opt/spring-app/app/demo-0.0.1-SNAPSHOT.jar /opt/spring-app/app/spring-app.jar
    
    # Start application
    sudo systemctl start spring-app
    
    # Wait for startup
    sleep 30
    
    # Health check
    curl -f http://localhost:8080/actuator/health || exit 1
ENDSSH

echo "Deployment completed successfully!"</code></pre>

                <h4>🔧 Troubleshooting Commands</h4>
                <pre><code># Check application status
sudo systemctl status spring-app

# View application logs
sudo journalctl -u spring-app -f

# Check application file logs
sudo tail -f /opt/spring-app/logs/spring-app.log

# Check Nginx status
sudo systemctl status nginx
sudo tail -f /var/log/nginx/access.log
sudo tail -f /var/log/nginx/error.log

# Check port usage
sudo netstat -tulpn | grep :8080
sudo netstat -tulpn | grep :80

# Check memory/CPU usage
top -p $(pgrep -f spring-app.jar)
htop

# Check disk space
df -h
du -sh /opt/spring-app/*

# Restart services
sudo systemctl restart spring-app
sudo systemctl restart nginx

# Check firewall (if using)
sudo firewall-cmd --list-all</code></pre>

                <h4>💡 Production Best Practices</h4>
                <ul>
                    <li><strong>Security Groups:</strong> Chỉ mở port 22, 80, 443</li>
                    <li><strong>Database:</strong> Dùng RDS thay vì database trên EC2</li>
                    <li><strong>Load Balancer:</strong> ELB cho multiple instances</li>
                    <li><strong>Auto Scaling:</strong> Tự động scale theo load</li>
                    <li><strong>Backup:</strong> Automated snapshot và application backup</li>
                    <li><strong>Monitoring:</strong> CloudWatch, alerts</li>
                    <li><strong>Blue-Green Deployment:</strong> Zero downtime deployment</li>
                </ul>
                """
        ));
    }};

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("lessons", lessons);
        return "index";
    }

    @GetMapping("/lesson/{id}")
    public String lesson(@PathVariable int id, Model model) {
        Map<String, String> lesson = lessons.get(id);
        if (lesson == null) {
            return "redirect:/";
        }
        
        model.addAttribute("lesson", lesson);
        model.addAttribute("lessonId", id);
        
        // Tìm bài trước và sau
        Integer prevId = id > 1 ? id - 1 : null;
        Integer nextId = id < 19 ? id + 1 : null;
        
        model.addAttribute("prevId", prevId);
        model.addAttribute("nextId", nextId);
        model.addAttribute("prevTitle", prevId != null ? lessons.get(prevId).get("title") : null);
        model.addAttribute("nextTitle", nextId != null ? lessons.get(nextId).get("title") : null);
        
        return "lesson";
    }
}