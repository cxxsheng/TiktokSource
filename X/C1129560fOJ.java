package X;

import Y.AUListenerS210S0100000_25;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0fOJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1129560fOJ {
    public final View LIZ;
    public Animator LIZIZ;

    public C1129560fOJ(View view) {
        this.LIZ = view;
    }

    public final void LIZ(C1129790fOg config, final Animator.AnimatorListener animatorListener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Animator animator = this.LIZIZ;
        if (animator != null) {
            animator.cancel();
        }
        this.LIZIZ = null;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 1.06f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(new C1138540fcn());
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS210S0100000_25(this, 32));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.06f, 0.0f);
        valueAnimatorOfFloat2.setDuration(200L);
        valueAnimatorOfFloat2.setInterpolator(new C1138540fcn());
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS210S0100000_25(this, 33));
        animatorListener.onAnimationStart(ValueAnimator.ofInt(new int[0]));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0fOI
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C1129560fOJ c1129560fOJ = this.a;
                c1129560fOJ.LIZIZ = null;
                View view = c1129560fOJ.LIZ;
                if (view != null) {
                    view.setScaleX(1.0f);
                }
                View view2 = this.a.LIZ;
                if (view2 != null) {
                    view2.setScaleY(1.0f);
                }
                View view3 = this.a.LIZ;
                if (view3 != null) {
                    view3.setVisibility(8);
                }
                Animator.AnimatorListener animatorListener2 = animatorListener;
                if (animatorListener2 != null) {
                    animatorListener2.onAnimationEnd(animation);
                }
            }
        });
        animatorSet.start();
        this.LIZIZ = animatorSet;
    }
}
