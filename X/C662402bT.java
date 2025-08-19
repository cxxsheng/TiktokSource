package X;

/* renamed from: X.02bT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C662402bT {
    public static Boolean LIZ = Boolean.FALSE;
    public static int LIZIZ = 2;
    public static boolean LIZJ = false;
    public static boolean LIZLLL = false;
    public static boolean LJ = false;

    public static void LIZ(int i) {
        boolean z = false;
        if (i < 50) {
            LIZIZ = 100 / i;
            LIZLLL = false;
        } else {
            LIZIZ = 100 / (100 - i);
            LIZLLL = true;
        }
        if (LIZIZ % 2 == 1) {
            z = true;
        }
        LIZJ = z;
    }
}
