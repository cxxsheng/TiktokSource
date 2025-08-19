package X;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import com.bytedance.lighten.loader.SmartImageView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cJL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1011160cJL {
    public final View LIZ;
    public final Lazy LIZIZ;

    public C1011160cJL(SmartImageView mAnimatorView) {
        Intrinsics.checkNotNullParameter(mAnimatorView, "mAnimatorView");
        this.LIZ = mAnimatorView;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 285));
    }

    public final AnimatorSet LIZ(float f, float f2) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.LIZ, "scaleX", f, f2), ObjectAnimator.ofFloat(this.LIZ, "scaleY", f, f2));
        return animatorSet;
    }
}
