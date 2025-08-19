package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0yR4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1861630yR4 {
    public static final /* synthetic */ int LIZ = 0;

    public static Animator LIZ(final C1IJ9 skylight, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(skylight, "skylight");
        if (i != i2 && i >= 0 && i2 >= 0) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(400L);
            valueAnimatorOfFloat.setInterpolator(new InterpolatorC291820BPd(0.65f, 0.0f, 0.35f, 1.0f));
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0yR5
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object animatedValue = it.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    float fFloatValue = ((Float) animatedValue).floatValue();
                    skylight.updateContentHeight(i + ((int) (fFloatValue * (i2 - r1))));
                }
            });
            return valueAnimatorOfFloat;
        }
        return null;
    }

    public static Animator LIZIZ(final C1IJ9 skylight, final String from, final Function0 function0) {
        Intrinsics.checkNotNullParameter(skylight, "skylight");
        Intrinsics.checkNotNullParameter(from, "from");
        if (skylight.isShowing() && skylight.getContentHeight() > 0) {
            final int contentHeight = skylight.getContentHeight();
            Animator animatorLIZ = LIZ(skylight, contentHeight, 0);
            if (animatorLIZ != null) {
                TimonTransmit.android_animation_Animator_addListener(animatorLIZ, new AnimatorListenerAdapter() { // from class: X.0yR3
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        skylight.hide(from);
                        skylight.updateContentHeight(contentHeight);
                        Function0<Unit> function02 = function0;
                        if (function02 != null) {
                            function02.invoke();
                        }
                    }
                });
            }
            return animatorLIZ;
        }
        return null;
    }
}
