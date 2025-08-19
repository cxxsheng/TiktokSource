package X;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Ll0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C556270Ll0 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final View target, final Function0 onAnimationEnd) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(onAnimationEnd, "onAnimationEnd");
        final int height = target.getHeight();
        final float alpha = target.getAlpha();
        ValueAnimator valueAnimatorOfFloat = ObjectAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(320L);
        valueAnimatorOfFloat.setStartDelay(160L);
        valueAnimatorOfFloat.setInterpolator(new InterpolatorC836940Wld(0.4f, 0.0f, 0.2f, 1.0f));
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0LcY
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Float f;
                Intrinsics.checkNotNullParameter(it, "it");
                Object animatedValue = it.getAnimatedValue();
                if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
                    float fFloatValue = f.floatValue();
                    C1044620dBJ.LJJJLL(target, (int) (height * fFloatValue));
                    target.setAlpha(alpha * fFloatValue);
                }
            }
        });
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.07v3
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                onAnimationEnd.invoke();
            }
        });
        valueAnimatorOfFloat.start();
    }

    public static void LIZIZ(final int i, final View target) {
        Intrinsics.checkNotNullParameter(target, "target");
        ValueAnimator valueAnimatorOfFloat = ObjectAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(320L);
        valueAnimatorOfFloat.setStartDelay(160L);
        valueAnimatorOfFloat.setInterpolator(new InterpolatorC836940Wld(0.4f, 0.0f, 0.2f, 1.0f));
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0LcZ
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Float f;
                Intrinsics.checkNotNullParameter(it, "it");
                Object animatedValue = it.getAnimatedValue();
                if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
                    float fFloatValue = f.floatValue();
                    C1044620dBJ.LJJJLL(target, (int) (i * fFloatValue));
                    target.setAlpha(fFloatValue);
                }
            }
        });
        C1044620dBJ.LJJJLL(target, 0);
        target.setAlpha(0.0f);
        valueAnimatorOfFloat.start();
    }
}
