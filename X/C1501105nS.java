package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import kotlin.NoWhenBranchMatchedException;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.05nS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1501105nS {
    public static void LIZJ(TextView textView, float f, float f2, int i) {
        float f3;
        int iRoundToInt;
        if ((i & 2) != 0) {
            f3 = 1.15f;
        } else {
            f3 = 0.0f;
        }
        if ((i & 4) != 0) {
            f2 = 1.3f;
        }
        if (textView != null) {
            int i2 = C08WM.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        iRoundToInt = MathKt__MathJVMKt.roundToInt(f * f2);
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(f * f3);
                }
            } else {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(f);
            }
            textView.setTextSize(1, iRoundToInt);
        }
    }

    public static final void LIZ(View view, Integer num, Integer num2, float f, float f2) {
        ViewGroup.LayoutParams layoutParams;
        if (view == null || (layoutParams = view.getLayoutParams()) == null) {
            return;
        }
        int i = C08WM.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    if (num != null) {
                        layoutParams.width = C1501905na.LIZIZ(MathKt__MathJVMKt.roundToInt(num.intValue() * f2));
                    }
                    if (num2 != null) {
                        layoutParams.height = C1501905na.LIZIZ(MathKt__MathJVMKt.roundToInt(num2.intValue() * f2));
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            if (num != null) {
                layoutParams.width = C1501905na.LIZIZ(MathKt__MathJVMKt.roundToInt(num.intValue() * f));
            }
            if (num2 != null) {
                layoutParams.height = C1501905na.LIZIZ(MathKt__MathJVMKt.roundToInt(num2.intValue() * f));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            return;
        }
        if (num != null) {
            layoutParams.width = C1501905na.LIZIZ(num.intValue());
        }
        if (num2 == null) {
            return;
        }
        layoutParams.height = C1501905na.LIZIZ(num2.intValue());
    }
}
