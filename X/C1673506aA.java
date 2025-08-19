package X;

/* renamed from: X.06aA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1673506aA {
    public static volatile C078V LIZ;
    public static volatile C06RT LIZIZ;
    public static volatile C06RT LIZJ;
    public static volatile C1673806aD LIZLLL;
    public static volatile C078V LJ;

    public static C06RT LIZJ() {
        if (LIZIZ == null) {
            synchronized (C1673506aA.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C06RT();
                }
            }
        }
        return LIZIZ;
    }

    public static C06RT LIZLLL() {
        if (LIZJ == null) {
            synchronized (C1673506aA.class) {
                if (LIZJ == null) {
                    LIZJ = new C06RT();
                }
            }
        }
        return LIZJ;
    }

    public static C078V LJFF() {
        if (LIZ == null) {
            synchronized (C1673506aA.class) {
                if (LIZ == null) {
                    LIZ = new C078V(true);
                }
            }
        }
        return LIZ;
    }

    public static C1673806aD LIZ() {
        if (LIZLLL == null) {
            synchronized (C1673506aA.class) {
                if (LIZLLL == null) {
                    LIZLLL = new C1673806aD(LJFF(), LIZJ());
                }
            }
        }
        return LIZLLL;
    }

    public static synchronized void LJ() {
        if (LIZIZ != null) {
            LIZIZ.LJJIIZI(true);
        }
        if (LIZ != null) {
            LIZ.LJJIIZI(true);
        }
        if (LIZJ != null) {
            LIZJ.LJJIIZI(true);
        }
        if (LJ != null) {
            LJ.LJJIIZI(true);
        }
        LIZLLL = null;
        LIZIZ = null;
        LIZ = null;
        LIZJ = null;
        LJ = null;
    }

    public static synchronized void LIZIZ() {
        if (LIZ != null) {
            LIZ.LJJIIZI(true);
        }
        if (LIZIZ != null) {
            LIZIZ.LJJIIZI(true);
        }
        if (LIZJ != null) {
            LIZJ.LJJIIZI(true);
        }
        if (LJ != null) {
            LJ.LJJIIZI(true);
        }
        LIZ = new C078V(true);
        LIZIZ = new C06RT();
        LIZJ = new C06RT();
        LIZLLL = new C1673806aD(LIZ, LIZIZ);
        LJ = new C078V(true);
    }
}
