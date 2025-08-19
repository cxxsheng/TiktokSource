package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yHl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1855860yHl {
    public static int LIZJ(Integer num) {
        if (num != null && num.intValue() != -1 && num != null) {
            if (num.intValue() == 0) {
                return 1;
            }
            if (num.intValue() == 1) {
                return 3;
            }
            if (num != null) {
                if (num.intValue() == 2) {
                    return 4;
                }
                if (num.intValue() == 4) {
                    return 5;
                }
                return 0;
            }
            return 0;
        }
        return 0;
    }

    public static C1855830yHi LIZIZ(C1855750yHa quote, C1855830yHi c1855830yHi, boolean z) {
        C1855830yHi c1855830yHi2;
        Intrinsics.checkNotNullParameter(quote, "quote");
        if (c1855830yHi != null) {
            c1855830yHi2 = C1855830yHi.LIZ(c1855830yHi, 0, null, null, 0, null, false, null, 0, 1023);
        } else {
            c1855830yHi2 = new C1855830yHi(0);
        }
        if (z) {
            c1855830yHi2.LJ = !quote.LIZJ();
        } else {
            c1855830yHi2.LJFF = !quote.LIZJ();
        }
        if (c1855830yHi2.equals(c1855830yHi)) {
            return null;
        }
        return c1855830yHi2;
    }

    public static C1855870yHm LIZ(C1855860yHl c1855860yHl, Boolean bool, Float f, Integer num, C504940JkP c504940JkP, C504940JkP c504940JkP2, C504950JkQ c504950JkQ, C1855870yHm c1855870yHm, boolean z, int i) {
        boolean zBooleanValue;
        float fFloatValue;
        C1855870yHm c1855870yHm2 = c1855870yHm;
        C504950JkQ c504950JkQ2 = c504950JkQ;
        C504940JkP c504940JkP3 = c504940JkP2;
        C504940JkP c504940JkP4 = c504940JkP;
        if ((i & 1) != 0) {
            bool = null;
        }
        if ((i & 2) != 0) {
            f = null;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            c504940JkP4 = null;
        }
        if ((i & 16) != 0) {
            c504940JkP3 = null;
        }
        if ((i & 32) != 0) {
            c504950JkQ2 = null;
        }
        if ((i & 64) != 0) {
            c1855870yHm2 = null;
        }
        int iIntValue = 0;
        if ((i & 128) != 0) {
            z = false;
        }
        c1855860yHl.getClass();
        if (f == null) {
            if (c1855870yHm2 != null) {
                f = Float.valueOf(c1855870yHm2.LIZIZ);
            } else {
                f = null;
            }
        }
        if (num == null) {
            if (c1855870yHm2 != null) {
                num = Integer.valueOf(c1855870yHm2.LIZJ);
            } else {
                num = null;
            }
        }
        if (c504940JkP4 == null) {
            if (!z && c1855870yHm2 != null) {
                c504940JkP4 = c1855870yHm2.LIZLLL;
            } else {
                c504940JkP4 = null;
            }
        }
        if (c504940JkP3 == null) {
            if (!z && c1855870yHm2 != null) {
                c504940JkP3 = c1855870yHm2.LJ;
            } else {
                c504940JkP3 = null;
            }
        }
        if (c504950JkQ2 == null) {
            if (!z && c1855870yHm2 != null) {
                c504950JkQ2 = c1855870yHm2.LJFF;
            } else {
                c504950JkQ2 = null;
            }
        }
        if (bool != null || (c1855870yHm2 != null && (bool = Boolean.valueOf(c1855870yHm2.LIZ)) != null)) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        if (num != null) {
            iIntValue = num.intValue();
        }
        C1855870yHm c1855870yHm3 = new C1855870yHm(zBooleanValue, fFloatValue, iIntValue, c504940JkP4, c504940JkP3, c504950JkQ2);
        if (c1855870yHm3.equals(c1855870yHm2)) {
            return null;
        }
        return c1855870yHm3;
    }
}
