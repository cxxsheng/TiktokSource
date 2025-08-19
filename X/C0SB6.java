package X;

import Y.AUListenerS202S0100000_17;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.transition.Transition;
import com.ss.android.ugc.aweme.shortvideo.ui.VEVideoPublishPreviewActivity;
import com.ss.android.ugc.aweme.view.RoundedImageView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* renamed from: X.0SB6, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SB6 extends C0SB8 {
    public final /* synthetic */ VEVideoPublishPreviewActivity LIZ;

    public C0SB6(VEVideoPublishPreviewActivity vEVideoPublishPreviewActivity) {
        this.LIZ = vEVideoPublishPreviewActivity;
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionEnd(Transition transition) {
        this.LIZ.Y3();
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionStart(Transition transition) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS202S0100000_17(this, 6));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0SB7
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                RoundedImageView roundedImageView = this.a.LIZ.a;
                if (roundedImageView != null) {
                    roundedImageView.setVisibility(8);
                    this.a.LIZ.a.setAlpha(0.0f);
                }
            }
        });
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.start();
    }
}
