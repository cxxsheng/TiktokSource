package X;

import com.ss.android.ugc.aweme.launcher.config.impl.ABMockInitConfigImpl;

/* renamed from: X.02F1, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02F1 {
    public static volatile C02EK LIZ;
    public static volatile Boolean LIZIZ;
    public static volatile Boolean LIZJ;
    public static volatile Integer LIZLLL;
    public static volatile Boolean LJ;
    public static volatile Integer LJFF;
    public static volatile Boolean LJI;

    public static C02EK LJ() {
        if (LIZ == null) {
            synchronized (C02F1.class) {
                if (LIZ == null) {
                    LIZ = ABMockInitConfigImpl.LJIIIIZZ().getProvider();
                }
            }
        }
        return LIZ;
    }

    public static boolean LIZ() {
        if (LIZIZ == null) {
            synchronized (C02F1.class) {
                if (LIZIZ == null) {
                    LIZIZ = Boolean.valueOf(ABMockInitConfigImpl.LJIIIIZZ().LIZIZ());
                }
            }
        }
        return LIZIZ.booleanValue();
    }

    public static boolean LIZIZ() {
        if (LIZJ == null) {
            synchronized (C02F1.class) {
                if (LIZJ == null) {
                    LIZJ = Boolean.valueOf(ABMockInitConfigImpl.LJIIIIZZ().LJ());
                }
            }
        }
        return LIZJ.booleanValue();
    }

    public static int LIZJ() {
        if (LJFF == null) {
            synchronized (C02F1.class) {
                if (LJFF == null) {
                    LJFF = Integer.valueOf(ABMockInitConfigImpl.LJIIIIZZ().LIZ());
                    if (LJFF == null) {
                        LJFF = -1;
                    }
                }
            }
        }
        return LJFF.intValue();
    }

    public static int LIZLLL() {
        if (LIZLLL == null) {
            synchronized (C02F1.class) {
                if (LIZLLL == null) {
                    ABMockInitConfigImpl.LJIIIIZZ().LJFF();
                    LIZLLL = -1;
                }
            }
        }
        return LIZLLL.intValue();
    }

    public static boolean LJFF() {
        if (LJ == null) {
            synchronized (C02F1.class) {
                if (LJ == null) {
                    LJ = Boolean.valueOf(ABMockInitConfigImpl.LJIIIIZZ().LJII());
                }
            }
        }
        return LJ.booleanValue();
    }
}
