package X;

import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.094Z, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C094Z {
    public static final <T> void LJFF(MutableLiveData<T> mutableLiveData, T t2) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            mutableLiveData.setValue(t2);
        } else {
            mutableLiveData.postValue(t2);
        }
    }

    public static final <T> void LJI(NextLiveData<T> nextLiveData, T t2) {
        Intrinsics.checkNotNullParameter(nextLiveData, "<this>");
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            nextLiveData.setValue(t2);
        } else {
            nextLiveData.postValue(t2);
        }
    }

    public static final void LIZLLL(TextView textView, float f, float f2, float f3) {
        int iRoundToInt;
        if (textView == null) {
            return;
        }
        int i = C094Y.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(f * f3);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(f * f2);
            }
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(f);
        }
        textView.setTextSize(1, iRoundToInt);
    }

    public static boolean LIZ(Drawable drawable, Integer num, Integer num2, int i) {
        float f;
        int intrinsicWidth;
        int intrinsicHeight;
        if ((i & 1) != 0) {
            num = null;
        }
        if ((i & 2) != 0) {
            num2 = null;
        }
        float f2 = 0.0f;
        if ((i & 4) != 0) {
            f = 1.15f;
        } else {
            f = 0.0f;
        }
        if ((i & 8) != 0) {
            f2 = 1.3f;
        }
        if (drawable == null) {
            return false;
        }
        if (num != null) {
            intrinsicWidth = num.intValue();
        } else {
            intrinsicWidth = drawable.getIntrinsicWidth();
        }
        if (num2 != null) {
            intrinsicHeight = num2.intValue();
        } else {
            intrinsicHeight = drawable.getIntrinsicHeight();
        }
        int i2 = C094Y.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    drawable.setBounds(0, 0, MathKt__MathJVMKt.roundToInt(intrinsicWidth * f2), MathKt__MathJVMKt.roundToInt(intrinsicHeight * f2));
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                drawable.setBounds(0, 0, MathKt__MathJVMKt.roundToInt(intrinsicWidth * f), MathKt__MathJVMKt.roundToInt(intrinsicHeight * f));
            }
        } else {
            drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        }
        return true;
    }

    public static final void LIZIZ(View view, Integer num, Integer num2, float f, float f2) {
        ViewGroup.LayoutParams layoutParams;
        if (view == null || (layoutParams = view.getLayoutParams()) == null) {
            return;
        }
        int i = C094Y.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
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
