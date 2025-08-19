package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WFe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C824310WFe extends AnimatorListenerAdapter {
    public DelegateAnimatorListener _d_p;
    public boolean a;
    public final /* synthetic */ C824290WFc b;

    public C824310WFe(C824290WFc c824290WFc) {
        this.b = c824290WFc;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        this.a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (!this.a) {
            C824290WFc c824290WFc = this.b;
            long j = c824290WFc.LIZIZ;
            if (j >= 0) {
                ThreadUtils.LIZJ(j, c824290WFc.LJIIIIZZ);
                this.b.LJIIIZ = true;
            }
        }
    }
}
