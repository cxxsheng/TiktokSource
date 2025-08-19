package X;

import android.animation.Animator;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;

/* renamed from: X.0fTR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class C1132740fTR implements Animator.AnimatorListener {
    public DelegateAnimatorListener _d_p;
    public final /* synthetic */ C1132710fTO a;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    public C1132740fTR(C1132710fTO c1132710fTO) {
        this.a = c1132710fTO;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        Animator.AnimatorListener animatorListener = this.a.LJFF;
        if (animatorListener != null) {
            animatorListener.onAnimationRepeat(animator);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        C1132710fTO c1132710fTO = this.a;
        if (c1132710fTO.LJFF != null) {
            UIUtils.setViewVisibility(c1132710fTO.LJI, 8);
            this.a.LJFF.onAnimationStart(animator);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.LIZJ();
        ViewOnClickListenerC1129930fOu viewOnClickListenerC1129930fOu = this.a.LJIIIZ;
        if (viewOnClickListenerC1129930fOu != null && viewOnClickListenerC1129930fOu.getShouldShowLoadingView()) {
            UIUtils.setViewVisibility(this.a.LJI, 0);
        }
        Animator.AnimatorListener animatorListener = this.a.LJFF;
        if (animatorListener != null) {
            animatorListener.onAnimationEnd(animator);
        }
    }
}
