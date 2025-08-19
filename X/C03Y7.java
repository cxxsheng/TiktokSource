package X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Y7, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03Y7<T> implements Animator.AnimatorListener, ValueAnimator.AnimatorUpdateListener {
    public DelegateAnimatorListener _d_p;
    public Function1<? super Animator, Unit> a;
    public Function1<? super Animator, Unit> b;
    public Function1<? super T, Unit> c;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Function1<? super Animator, Unit> function1 = this.b;
        if (function1 != null) {
            function1.invoke(animation);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Function1<? super Animator, Unit> function1 = this.a;
        if (function1 != null) {
            function1.invoke(animation);
        }
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Function1<? super T, Unit> function1 = this.c;
        if (function1 != null) {
            function1.invoke(animation.getAnimatedValue());
        }
    }
}
