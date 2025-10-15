package teszt;

import main.Szamologep;

public class SzamologepTeszt {
    
    public static void main(String[] args) {
        SzamologepTeszt szgt = new SzamologepTeszt();
        szgt.helyesHasznalat();

    }

    void helyesHasznalat() {
        testOsszead0_0();
        testOsszead2_2();
        testOsszead2_3();
        //testOsztas0_0();
        testOsztas3_1();
    }
    
    public void testOsszead0_0() {
        System.out.println("Összead 0+0:");
        int kapott = Szamologep.osszead("0","0");
        int vart = 0;
        assert kapott == vart : "Hibás összeadás";
    }
    
    public void testOsszead2_2() {
        String a = "2";
        String b = "2";
        System.out.printf("Összead %s+%s:\n",a,b);
        int kapott = Szamologep.osszead("2","2");
        int vart = 4;
        String hiba = "Hibás összeadás => %s+%s:\n".formatted(a,b);
        hiba = "Várt: %d | Kapott: %d\n".formatted(vart,kapott);
        assert kapott == vart : hiba;
    }
    
    public void testOsszead2_3() {
        String a = "2";
        String b = "3";
        System.out.printf("Összead %s+%s:\n",a,b);
        int kapott = Szamologep.osszead("2","3");
        int vart = 5;
        String hiba = "Hibás összeadás => %s+%s:\n".formatted(a,b);
        hiba = "Várt: %d | Kapott: %d\n".formatted(vart,kapott);
        assert kapott == vart : hiba;
    }
    
    public void testOsztas0_0() {
        String a = "0";
        String b = "0";
        System.out.printf("Osztás %s+%s:\n",a,b);
        int kapott = Szamologep.osztas("0","0");
        int vart = 0;
        String hiba = "Hibás osztás => %s+%s:\n".formatted(a,b);
        hiba = "Várt: %d | Kapott: %d\n".formatted(vart,kapott);
        assert kapott == vart : hiba;
    }
    
    public void testOsztas3_1() {
        String a = "3";
        String b = "1";
        System.out.printf("Osztás %s+%s:\n",a,b);
        int kapott = Szamologep.osztas("3","1");
        int vart = 3;
        String hiba = "Hibás osztás => %s+%s:\n".formatted(a,b);
        hiba = "Várt: %d | Kapott: %d\n".formatted(vart,kapott);
        assert kapott == vart : hiba;
    }
}
