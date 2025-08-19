package X;

/* renamed from: X.0iw3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1265800iw3 {
    public static final char[] LIZ = {'C', 'a', 'u', 's', 'e', 'd', ' ', 'b', 'y', ':', ' '};
    public static final char[] LIZIZ = {'S', 'u', 'p', 'p', 'r', 'e', 's', 's', 'e', 'd', ':', ' '};
    public static final char[] LIZJ = {'\t', 'a', 't', ' '};
    public static final char[] LIZLLL = {'\t', '.', '.', '.', ' '};
    public static final char[] LJ = {' ', 'm', 'o', 'r', 'e', '\n'};
    public static final char[] LJFF = {' ', 's', 'k', 'i', 'p', '\n'};

    public static void LIZ(C1265810iw4 c1265810iw4, StackTraceElement[] stackTraceElementArr, int i) {
        char[] cArr = LIZJ;
        int i2 = 0;
        if (i > 256) {
            do {
                c1265810iw4.LIZJ(cArr);
                c1265810iw4.LIZIZ(stackTraceElementArr[i2]);
                c1265810iw4.LIZ('\n');
                i2++;
            } while (i2 < 128);
            c1265810iw4.LIZJ(LIZLLL);
            c1265810iw4.LIZ.LIZIZ(i - 256);
            c1265810iw4.LIZJ(LJFF);
            for (int i3 = i - 128; i3 < i; i3++) {
                c1265810iw4.LIZJ(cArr);
                c1265810iw4.LIZIZ(stackTraceElementArr[i3]);
                c1265810iw4.LIZ('\n');
            }
            return;
        }
        while (i2 < i) {
            c1265810iw4.LIZJ(cArr);
            c1265810iw4.LIZIZ(stackTraceElementArr[i2]);
            c1265810iw4.LIZ('\n');
            i2++;
        }
    }

    public static void LIZIZ(C1265810iw4 c1265810iw4, char[] cArr, int i, Throwable th, Throwable th2) {
        StackTraceElement[] stackTrace = th2.getStackTrace();
        StackTraceElement[] stackTrace2 = th.getStackTrace();
        int length = stackTrace2.length - 1;
        int length2 = stackTrace.length;
        while (true) {
            length2--;
            if (length < 0 || length2 < 0 || !stackTrace2[length].equals(stackTrace[length2])) {
                break;
            } else {
                length--;
            }
        }
        int length3 = (stackTrace2.length - 1) - length;
        for (int i2 = 0; i2 < i; i2++) {
            c1265810iw4.LIZ.LIZ('\t');
        }
        c1265810iw4.LIZJ(cArr);
        c1265810iw4.LIZ.LJ(th);
        c1265810iw4.LIZ('\n');
        LIZ(c1265810iw4, stackTrace2, stackTrace2.length - length3);
        if (length3 != 0) {
            for (int i3 = 0; i3 < i; i3++) {
                c1265810iw4.LIZ.LIZ('\t');
            }
            c1265810iw4.LIZJ(LIZLLL);
            c1265810iw4.LIZ.LIZIZ(length3);
            c1265810iw4.LIZJ(LJ);
        }
        for (Throwable th3 : th.getSuppressed()) {
            LIZIZ(c1265810iw4, LIZIZ, i + 1, th3, th);
        }
        Throwable cause = th.getCause();
        if (cause != null) {
            LIZIZ(c1265810iw4, LIZ, i, cause, th);
        }
    }
}
