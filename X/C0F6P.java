package X;

import androidx.compose.foundation.layout.LayoutOrientation;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0F6P, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F6P {
    public static final float LIZIZ(C0F6Q c0f6q) {
        if (c0f6q != null) {
            return c0f6q.LIZ;
        }
        return 0.0f;
    }

    public static final C0F6Q LIZ(C0F4Z c0f4z) {
        Object objLJJJ = c0f4z.LJJJ();
        if (objLJJJ instanceof C0F6Q) {
            return (C0F6Q) objLJJJ;
        }
        return null;
    }

    public static final int LIZJ(List<? extends C0F4Z> list, Function2<? super C0F4Z, ? super Integer, Integer> function2, Function2<? super C0F4Z, ? super Integer, Integer> function22, int i, int i2, LayoutOrientation layoutOrientation, LayoutOrientation layoutOrientation2) {
        int iRoundToInt;
        int iRoundToInt2;
        if (layoutOrientation == layoutOrientation2) {
            if (!list.isEmpty()) {
                int size = list.size();
                float f = 0.0f;
                int iMax = 0;
                int i3 = 0;
                for (int i4 = 0; i4 < size; i4++) {
                    C0F4Z c0f4z = list.get(i4);
                    float fLIZIZ = LIZIZ(LIZ(c0f4z));
                    int iIntValue = function2.invoke(c0f4z, Integer.valueOf(i)).intValue();
                    if (fLIZIZ == 0.0f) {
                        i3 += iIntValue;
                    } else if (fLIZIZ > 0.0f) {
                        f += fLIZIZ;
                        iMax = Math.max(iMax, MathKt__MathJVMKt.roundToInt(iIntValue / fLIZIZ));
                    }
                }
                return MathKt__MathJVMKt.roundToInt(iMax * f) + i3 + ((list.size() - 1) * i2);
            }
        } else if (!list.isEmpty()) {
            int iMin = Math.min((list.size() - 1) * i2, i);
            int size2 = list.size();
            float f2 = 0.0f;
            int iMax2 = 0;
            for (int i5 = 0; i5 < size2; i5++) {
                C0F4Z c0f4z2 = list.get(i5);
                float fLIZIZ2 = LIZIZ(LIZ(c0f4z2));
                if (fLIZIZ2 == 0.0f) {
                    int iMin2 = Math.min(function22.invoke(c0f4z2, Integer.valueOf(UserPublishActiveness.INVALID_VALUE)).intValue(), i - iMin);
                    iMin += iMin2;
                    iMax2 = Math.max(iMax2, function2.invoke(c0f4z2, Integer.valueOf(iMin2)).intValue());
                } else if (fLIZIZ2 > 0.0f) {
                    f2 += fLIZIZ2;
                }
            }
            if (f2 == 0.0f) {
                iRoundToInt = 0;
            } else if (i == Integer.MAX_VALUE) {
                iRoundToInt = UserPublishActiveness.INVALID_VALUE;
            } else {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(Math.max(i - iMin, 0) / f2);
            }
            int size3 = list.size();
            for (int i6 = 0; i6 < size3; i6++) {
                C0F4Z c0f4z3 = list.get(i6);
                float fLIZIZ3 = LIZIZ(LIZ(c0f4z3));
                if (fLIZIZ3 > 0.0f) {
                    if (iRoundToInt != Integer.MAX_VALUE) {
                        iRoundToInt2 = MathKt__MathJVMKt.roundToInt(iRoundToInt * fLIZIZ3);
                    } else {
                        iRoundToInt2 = UserPublishActiveness.INVALID_VALUE;
                    }
                    iMax2 = Math.max(iMax2, function2.invoke(c0f4z3, Integer.valueOf(iRoundToInt2)).intValue());
                }
            }
            return iMax2;
        }
        return 0;
    }
}
