package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FYX, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FYX extends AnimatorListenerAdapter {
    public DelegateAnimatorListener _d_p;
    public final /* synthetic */ C1FYV<T> a;
    public final /* synthetic */ T b;

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        C1FYV<T> c1fyv = this.a;
        T t2 = this.b;
        c1fyv.LIZLLL = t2;
        c1fyv.LIZ(c1fyv.LIZ, t2);
        this.a.LIZ.setAlpha(1.0f);
        this.a.LIZIZ.setVisibility(4);
    }

    public C1FYX(C1FYV<T> c1fyv, T t2) {
        this.a = c1fyv;
        this.b = t2;
    }
}
