package X;

import Y.AUListenerS198S0100000_13;
import Y.AUListenerS209S0200000_2;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.Window;
import android.view.animation.Interpolator;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0M5j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C566960M5j {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(boolean z, Window window, final View tooltip, Animator.AnimatorListener animatorListener) {
        float f;
        float f2;
        float f3;
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(tooltip, "tooltip");
        Intrinsics.checkNotNullParameter(animatorListener, "animatorListener");
        final AnimatorSet animatorSet = new AnimatorSet();
        float f4 = 0.0f;
        if (z) {
            f = 0.0f;
            f2 = 1.0f;
            f3 = 0.5f;
            f4 = 1.0f;
        } else {
            f = 1.0f;
            f2 = 0.0f;
            f3 = 1.0f;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(tooltip, "alpha", f, f2);
        objectAnimatorOfFloat.setDuration(80L);
        objectAnimatorOfFloat.setInterpolator(new InterpolatorC836940Wld(19));
        objectAnimatorOfFloat.addUpdateListener(new AUListenerS198S0100000_13(window, 4));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f3, f4);
        valueAnimatorOfFloat.setDuration(530L);
        valueAnimatorOfFloat.setInterpolator(new Interpolator() { // from class: X.0M5k
            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f5) {
                return (float) ((Math.pow(2.0d, (-10.0f) * f5) * Math.sin(((f5 - 0.275f) * 6.283185307179586d) / 1.1f)) + 1.0d);
            }
        });
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS209S0200000_2(window, tooltip, 6));
        TimonTransmit.android_animation_Animator_addListener(animatorSet, animatorListener);
        animatorSet.playTogether(objectAnimatorOfFloat, valueAnimatorOfFloat);
        if (tooltip.getVisibility() != 8 && tooltip.getVisibility() != 4) {
            if (tooltip.getMeasuredHeight() != 0 && tooltip.getMeasuredWidth() != 0) {
                animatorSet.start();
                return;
            } else {
                tooltip.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0M5l
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        tooltip.removeOnLayoutChangeListener(this);
                        animatorSet.start();
                    }
                });
                return;
            }
        }
        animatorListener.onAnimationEnd(animatorSet);
    }
}
