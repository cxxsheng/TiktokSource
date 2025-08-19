package X;

/* renamed from: X.1HqX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2374501HqX {
    public static String LIZLLL(int i) {
        if (i == ((char) i)) {
            return LIZJ(i);
        }
        return LJ(i);
    }

    public static String LIZIZ(int i) {
        char[] cArr = new char[2];
        int i2 = 0;
        do {
            cArr[1 - i2] = Character.forDigit(i & 15, 16);
            i >>= 4;
            i2++;
        } while (i2 < 2);
        return new String(cArr);
    }

    public static String LIZJ(int i) {
        char[] cArr = new char[4];
        int i2 = 0;
        do {
            cArr[3 - i2] = Character.forDigit(i & 15, 16);
            i >>= 4;
            i2++;
        } while (i2 < 4);
        return new String(cArr);
    }

    public static String LJ(int i) {
        char[] cArr = new char[8];
        int i2 = 0;
        do {
            cArr[7 - i2] = Character.forDigit(i & 15, 16);
            i >>= 4;
            i2++;
        } while (i2 < 8);
        return new String(cArr);
    }

    public static String LJFF(long j) {
        char[] cArr = new char[16];
        int i = 0;
        do {
            cArr[15 - i] = Character.forDigit(((int) j) & 15, 16);
            j >>= 4;
            i++;
        } while (i < 16);
        return new String(cArr);
    }

    public static String LJI(int i) {
        return new String(new char[]{Character.forDigit(i & 15, 16)});
    }

    public static String LIZ(int i) {
        char[] cArr = new char[9];
        int i2 = 0;
        if (i < 0) {
            cArr[0] = '-';
            i = -i;
        } else {
            cArr[0] = '+';
        }
        do {
            cArr[8 - i2] = Character.forDigit(i & 15, 16);
            i >>= 4;
            i2++;
        } while (i2 < 8);
        return new String(cArr);
    }
}
