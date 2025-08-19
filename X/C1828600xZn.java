package X;

import android.animation.Animator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xZn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1828600xZn extends C1828620xZp {
    public DelegateAnimatorListener _d_p;
    public final /* synthetic */ Function1<Animator, Unit> a;

    /* JADX WARN: Multi-variable type inference failed */
    public C1828600xZn(Function1<? super Animator, Unit> function1) {
        this.a = function1;
    }

    @Override // X.C1828620xZp, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        this.a.invoke(animation);
    }
}
