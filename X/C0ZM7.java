package X;

import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZM7, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZM7 {
    @JvmStatic
    public static int LIZIZ(C903150ZOk c903150ZOk) {
        if (c903150ZOk != null) {
            int i = c903150ZOk.LIZ;
            if (i == 16) {
                if (c903150ZOk.LIZIZ == 9) {
                    return 1;
                }
                return 0;
            }
            if (i == 4) {
                if (c903150ZOk.LIZIZ == 3) {
                    return 2;
                }
                return 0;
            }
            if (i == 1 && c903150ZOk.LIZIZ == 1) {
                return 3;
            }
            return 0;
        }
        return 0;
    }

    @JvmStatic
    public static C0ZP7 LIZ(C903150ZOk displayRatio, int i, int i2) {
        Intrinsics.checkNotNullParameter(displayRatio, "displayRatio");
        int iLJ = C0ZP9.LJ();
        int iLIZLLL = C0ZP9.LIZLLL();
        if (iLJ <= iLIZLLL && iLJ != 0 && iLIZLLL != 0 && i >= i2 && i != 0 && i2 != 0) {
            int i3 = displayRatio.LIZ;
            int i4 = displayRatio.LIZIZ;
            if (i3 == 0 || i4 == 0 || (i * 1.0f) / i2 < (i3 * 1.0f) / i4) {
                return null;
            }
            int i5 = (int) (((iLJ * i4) * 1.0f) / i3);
            int i6 = (int) (((i * i5) * 1.0f) / i2);
            if (i6 > 0 && i5 > 0) {
                C0ZP7 c0zp7 = new C0ZP7(NitaOptAB.OPEN_ALL);
                c0zp7.LIZIZ = i6;
                c0zp7.LIZJ = i5;
                return c0zp7;
            }
        }
        return null;
    }

    @JvmStatic
    public static Pair LIZJ(int i, int i2, Integer num, Integer num2) {
        int iIntValue;
        int iIntValue2 = 0;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        }
        C903150ZOk c903150ZOk = new C903150ZOk(iIntValue, iIntValue2);
        C0ZP7 c0zp7LIZ = LIZ(c903150ZOk, i, i2);
        if (c0zp7LIZ != null) {
            return TuplesKt.to(c903150ZOk, c0zp7LIZ);
        }
        return null;
    }
}
