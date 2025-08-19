package X;

/* renamed from: X.02bS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C662302bS {
    public static boolean LIZ;
    public static long LIZIZ;
    public static boolean LIZJ;
    public static int LIZLLL;

    public static void LIZ() {
        LIZ = false;
        LIZIZ = 0L;
        LIZJ = false;
        LIZLLL = 0;
    }

    public static void LIZIZ() {
        long j = LIZIZ;
        if (j == 0) {
            LIZIZ = C662102bQ.LIZIZ;
            return;
        }
        if (LIZ) {
            if (C662102bQ.LIZIZ - j > 30) {
                LIZ();
                return;
            }
            return;
        }
        int i = LIZLLL;
        if (i > 5) {
            LIZIZ = C662102bQ.LIZIZ;
            return;
        }
        long j2 = C662102bQ.LIZIZ;
        if (j2 <= j) {
            LIZIZ = j2;
            return;
        }
        if (j2 - j == 2) {
            LIZLLL = 0;
            LIZ = true;
            if (C662402bT.LIZLLL) {
                C662102bQ.LIZIZ = C662402bT.LIZIZ;
            } else {
                C662102bQ.LIZIZ = C662402bT.LIZIZ + 1;
            }
        } else {
            LIZ = false;
            LIZLLL = i + 1;
        }
        LIZIZ = C662102bQ.LIZIZ;
    }
}
