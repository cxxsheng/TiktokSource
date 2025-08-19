package X;

import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.closefriends.runtime.widget.RoundedCornerMaskView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Ch, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1101204Ch {
    public static final Animator LIZIZ(int i, int i2, View zoomView) {
        Intrinsics.checkNotNullParameter(zoomView, "zoomView");
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        valueAnimatorOfInt.setDuration(250L);
        valueAnimatorOfInt.setInterpolator(new InterpolatorC699070RNm(0.0d, 0.0d, 0.35d));
        valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1(zoomView, 352));
        Intrinsics.checkNotNull(valueAnimatorOfInt);
        return valueAnimatorOfInt;
    }

    public static final Animator LIZ(final float f, final int i, final int i2, final int i3, final int i4, final int i5, final int i6, final int i7, final int i8, final int i9, final int i10, final View frameHolder, final RoundedCornerMaskView maskView) {
        Intrinsics.checkNotNullParameter(maskView, "maskView");
        Intrinsics.checkNotNullParameter(frameHolder, "frameHolder");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(100.0f, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.04Cg
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator an) {
                Intrinsics.checkNotNullParameter(an, "an");
                Object animatedValue = an.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) animatedValue).floatValue();
                int i11 = i;
                float f2 = (((i11 - r0) / 100.0f) * fFloatValue) + i2;
                int i12 = i7;
                float f3 = (((i12 - r0) / 100.0f) * fFloatValue) + i8;
                int i13 = i5;
                float f4 = (((i13 - r0) / 100.0f) * fFloatValue) + i6;
                int i14 = i3;
                float f5 = (((i14 - r0) / 100.0f) * fFloatValue) + i4;
                int i15 = 0;
                if (fFloatValue != 100.0f) {
                    i15 = 20;
                }
                int i16 = i9;
                int i17 = i10;
                RoundedCornerMaskView roundedCornerMaskView = maskView;
                int i18 = (int) f2;
                roundedCornerMaskView.a = f;
                roundedCornerMaskView.b = i18;
                roundedCornerMaskView.c = (int) ((((i16 - i17) / 100.0f) * fFloatValue) + i17);
                roundedCornerMaskView.invalidate();
                int i19 = (int) f5;
                maskView.setMaskWidth(i19);
                ViewGroup.LayoutParams layoutParams = frameHolder.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.height = ((int) f3) + i15;
                marginLayoutParams.topMargin = i18 - (i15 / 2);
                marginLayoutParams.setMarginStart(i19);
                marginLayoutParams.width = (int) f4;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameHolder, marginLayoutParams);
            }
        });
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator(new InterpolatorC699070RNm(0.25d, 0.1d, 0.1d));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }
}
