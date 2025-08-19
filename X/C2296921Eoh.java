package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;

/* renamed from: X.1Eoh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2296921Eoh extends AnimatorListenerAdapter {
    public DelegateAnimatorListener _d_p;
    public boolean a;

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        super.onAnimationCancel(animator);
        this.a = true;
    }
}
