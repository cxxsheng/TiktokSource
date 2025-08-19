package X;

import android.animation.Animator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0zOI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1898350zOI implements Animator.AnimatorListener {
    public DelegateAnimatorListener _d_p;
    public final InterfaceC1898360zOJ a;

    public C1898350zOI(InterfaceC1898360zOJ davinciTransitionCallback) {
        Intrinsics.checkNotNullParameter(davinciTransitionCallback, "davinciTransitionCallback");
        this.a = davinciTransitionCallback;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        this.a.LIZIZ(animation);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        this.a.LIZ();
        TimonTransmit.android_animation_Animator_removeListener(animation, this);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        this.a.LIZLLL(animation);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        this.a.LIZJ();
    }
}
