package X;

import android.animation.Animator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;

/* renamed from: X.0vlz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1759280vlz implements Animator.AnimatorListener {
    public DelegateAnimatorListener _d_p;
    public final /* synthetic */ InterfaceC1759270vly a;

    public C1759280vlz(InterfaceC1759270vly interfaceC1759270vly) {
        this.a = interfaceC1759270vly;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        InterfaceC1759270vly interfaceC1759270vly = this.a;
        if (interfaceC1759270vly != null) {
            interfaceC1759270vly.LIZIZ();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        InterfaceC1759270vly interfaceC1759270vly = this.a;
        if (interfaceC1759270vly != null) {
            interfaceC1759270vly.LIZIZ();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        InterfaceC1759270vly interfaceC1759270vly = this.a;
        if (interfaceC1759270vly != null) {
            interfaceC1759270vly.LIZ();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        InterfaceC1759270vly interfaceC1759270vly = this.a;
        if (interfaceC1759270vly != null) {
            interfaceC1759270vly.onAnimationStart();
        }
    }
}
