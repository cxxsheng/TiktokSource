package X;

import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import java.util.List;

/* renamed from: X.0C3A, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C3A {
    public static final C315230CHe LIZ = C0C3B.LIZ.getValue();

    public static boolean LIZJ() {
        boolean z;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        List<Integer> list;
        int iLJ = C309430Bxq.LJ();
        Integer numLJI = C309430Bxq.LJI();
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null && (list = c0c5mLJJIII.LIZIZ) != null && list.contains(4)) {
            z = true;
        } else {
            z = false;
        }
        if (iLJ == 12 && numLJI != null && (numLJI.intValue() == 6 || numLJI.intValue() == 112)) {
            return false;
        }
        return z;
    }

    public static boolean LJ(Integer num, Integer num2) {
        if (!LIZLLL(num, num2) && !LIZIZ(num, num2)) {
            return false;
        }
        return true;
    }

    public static boolean LJFF(Integer num, Integer num2) {
        if (num2 != null && num2.intValue() == 15) {
            return true;
        }
        if (num != null && num.intValue() == 30) {
            return true;
        }
        return false;
    }

    public static boolean LJI(Integer num, Integer num2) {
        if (num2 != null && num2.intValue() == 16) {
            return true;
        }
        if (num != null && num.intValue() == 35) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(Integer num, Integer num2) {
        if (num2 != null && (num2.intValue() == 7 || num2.intValue() == 25 || num2.intValue() == 29)) {
            return true;
        }
        if (num != null && num.intValue() == 15) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL(Integer num, Integer num2) {
        if (num2 == null || (num2.intValue() != 1 && num2.intValue() != 6 && num2.intValue() != 9)) {
            if (num != null) {
                if (num.intValue() == 8 || num.intValue() == 10 || num.intValue() == 12) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public static boolean LJII(Integer num, Integer num2) {
        if (num2 != null && (num2.intValue() == 110 || num2.intValue() == 109 || num2.intValue() == 111)) {
            return true;
        }
        if (num != null) {
            if (num.intValue() == 26 || num.intValue() == 25 || num.intValue() == 27) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJIIIZ(Integer num, Integer num2) {
        if (num2 != null && (num2.intValue() == 110 || num2.intValue() == 109 || num2.intValue() == 111 || num2.intValue() == 112)) {
            return true;
        }
        if (num != null) {
            if (num.intValue() == 26 || num.intValue() == 25 || num.intValue() == 27 || num.intValue() == 28) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(X.C0CI6 r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 569
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0C3A.LIZ(X.0CI6, java.lang.String):boolean");
    }

    public static boolean LJIIIIZZ(Integer num, Integer num2, Integer num3) {
        if (num != null) {
            if (num.intValue() == 12 && num2 != null && (num2.intValue() == 12 || num2.intValue() == 28)) {
                return true;
            }
            if (num.intValue() == 12 && num3 != null) {
                if (num3.intValue() == 6 || num3.intValue() == 112) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static boolean LJIIJ(int i, int i2, int i3) {
        boolean z;
        if ((i == 5 || i == 9 || i == 1) && i2 / i3 > 0.5625f) {
            z = true;
        } else {
            z = false;
        }
        if (!FoldScreenUtils.LJ() && !PadConfigUtils.LIZJ() && !z) {
            return false;
        }
        return true;
    }
}
