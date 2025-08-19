package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Yr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C904603Yr extends AnimatorListenerAdapter {
    public DelegateAnimatorListener _d_p;
    public boolean a;
    public final /* synthetic */ Function1<Animator, Unit> b;

    /* JADX WARN: Multi-variable type inference failed */
    public C904603Yr(Function1<? super Animator, Unit> function1) {
        this.b = function1;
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
            this.b.invoke(animation);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        this.a = false;
    }
}
