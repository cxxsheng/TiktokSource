package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WFf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C824320WFf extends AnimatorListenerAdapter {
    public DelegateAnimatorListener _d_p;
    public final /* synthetic */ C824290WFc a;

    public C824320WFf(C824290WFc c824290WFc) {
        this.a = c824290WFc;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        this.a.LIZLLL();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        this.a.LJIILJJIL = false;
    }
}
