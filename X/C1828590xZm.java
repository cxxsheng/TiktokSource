package X;

import android.animation.Animator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xZm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1828590xZm extends C1828620xZp {
    public DelegateAnimatorListener _d_p;
    public boolean a;
    public final /* synthetic */ Function1<Animator, Unit> b;

    /* JADX WARN: Multi-variable type inference failed */
    public C1828590xZm(Function1<? super Animator, Unit> function1) {
        this.b = function1;
    }

    @Override // X.C1828620xZp, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        this.a = true;
    }

    @Override // X.C1828620xZp, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (!this.a) {
            this.b.invoke(animation);
        }
    }

    @Override // X.C1828620xZp, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        this.a = false;
    }
}
