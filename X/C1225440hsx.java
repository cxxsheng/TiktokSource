package X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hsx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1225440hsx implements ValueAnimator.AnimatorUpdateListener, Animator.AnimatorListener {
    public DelegateAnimatorListener _d_p;
    public final Drawable a;
    public final View b;
    public C1225460hsz c;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        this.c = null;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        this.c = null;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        C1225460hsz c1225460hsz = (C1225460hsz) animation;
        float animatedFraction = c1225460hsz.getAnimatedFraction();
        this.a.setBounds(0, 0, (int) (c1225460hsz.a + ((c1225460hsz.b - r2) * animatedFraction)), c1225460hsz.c + ((int) ((c1225460hsz.d - r1) * animatedFraction)));
        this.b.invalidate();
    }

    public C1225440hsx(View destView, Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        Intrinsics.checkNotNullParameter(destView, "destView");
        this.a = drawable;
        this.b = destView;
    }
}
