package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;

/* renamed from: X.0hh1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1218040hh1 implements InterfaceC1218060hh3 {
    public final /* synthetic */ View LIZ;
    public final /* synthetic */ C153U LIZIZ;

    public final void LIZIZ() {
        int i;
        C153U c153u = this.LIZIZ;
        if (c153u.LJFF || c153u.LJI || (i = c153u.LJIIIIZZ) >= 0) {
            return;
        }
        if ((-i) < this.LIZ.getMeasuredHeight() / 2) {
            C043B.LIZLLL(this.LIZIZ.LJIIIIZZ, 0.0f, null, this.LIZ);
        } else {
            C043B.LIZLLL(this.LIZIZ.LJIIIIZZ, -r2.getMeasuredHeight(), null, this.LIZ);
        }
    }

    public final void LIZ(boolean z) {
        C153U c153u = this.LIZIZ;
        if (!c153u.LJFF && !c153u.LJI && z) {
            C043B.LIZLLL(this.LIZIZ.LJIIIIZZ, -this.LIZ.getMeasuredHeight(), new AnimatorListenerAdapter() { // from class: X.0hh2
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    super.onAnimationCancel(animator);
                    C1218040hh1 c1218040hh1 = this.a;
                    c1218040hh1.LIZIZ.LIZLLL(c1218040hh1.LIZ);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    C1218040hh1 c1218040hh1 = this.a;
                    c1218040hh1.LIZIZ.LIZLLL(c1218040hh1.LIZ);
                }
            }, this.LIZ);
        }
    }

    public C1218040hh1(C153U c153u, View view) {
        this.LIZIZ = c153u;
        this.LIZ = view;
    }
}
