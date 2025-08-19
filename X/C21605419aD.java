package X;

import Y.AObjectS522S0100000_44;
import android.animation.Animator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;

/* renamed from: X.19aD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21605419aD implements Animator.AnimatorListener {
    public DelegateAnimatorListener _d_p;
    public final /* synthetic */ C21604219a1 a;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }

    public C21605419aD(C21604219a1 c21604219a1) {
        this.a = c21604219a1;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.b.LJJ(new AObjectS522S0100000_44(this, 9));
    }
}
