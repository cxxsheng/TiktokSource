package X;

import Y.AUListenerS208S0100000_23;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.animation.LinearInterpolator;
import com.ss.android.ugc.aweme.setting.TakePhotoAnimationConfigExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;

/* renamed from: X.0cT0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public class C1017150cT0 implements Animator.AnimatorListener {
    public DelegateAnimatorListener _d_p;
    public final /* synthetic */ AbstractViewOnTouchListenerC2384681IGp a;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }

    public C1017150cT0(AbstractViewOnTouchListenerC2384681IGp abstractViewOnTouchListenerC2384681IGp) {
        this.a = abstractViewOnTouchListenerC2384681IGp;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        TakePhotoAnimationConfigExperiment takePhotoAnimationConfigExperiment = TakePhotoAnimationConfigExperiment.INSTANCE;
        long animationDuring = takePhotoAnimationConfigExperiment.getConfig().getAnimationDuring();
        if (animationDuring <= 0) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(takePhotoAnimationConfigExperiment.getConfig().getAnimationScale(), 1.0f);
        valueAnimatorOfFloat.setDuration(animationDuring);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS208S0100000_23(this, 15));
        valueAnimatorOfFloat.start();
    }
}
