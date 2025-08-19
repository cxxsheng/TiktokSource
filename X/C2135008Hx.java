package X;

import Y.AUListenerS22S0101000_4;
import Y.AUListenerS3S0100001_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.08Hx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2135008Hx extends AbstractC2275221Dun {
    public final Function0<Unit> LIZJ;
    public final Function0<Unit> LIZLLL;

    @Override // X.AbstractC2275091Dua
    public final void LJ(Class from, Class to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
    }

    @Override // X.AbstractC2275221Dun
    public final void LJI() {
    }

    public C2135008Hx(Function0<Unit> onPushAnimEnd, Function0<Unit> onPopAnimEnd) {
        Intrinsics.checkNotNullParameter(onPushAnimEnd, "onPushAnimEnd");
        Intrinsics.checkNotNullParameter(onPopAnimEnd, "onPopAnimEnd");
        this.LIZJ = onPushAnimEnd;
        this.LIZLLL = onPopAnimEnd;
    }

    @Override // X.AbstractC2275221Dun
    public final Animator LJII(C2275191Duk from, C2275191Duk c2275191Duk) {
        Intrinsics.checkNotNullParameter(from, "from");
        View view = from.LIZ;
        float measuredHeight = view.getMeasuredHeight();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS3S0100001_4(measuredHeight, view, 2));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.08I1
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LIZLLL.invoke();
            }
        });
        return valueAnimatorOfFloat;
    }

    @Override // X.AbstractC2275221Dun
    public final Animator LJIIIIZZ(C2275191Duk c2275191Duk, C2275191Duk to) {
        Intrinsics.checkNotNullParameter(to, "to");
        View view = to.LIZ;
        int measuredHeight = view.getMeasuredHeight();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS22S0101000_4(measuredHeight, view, 3));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.08I2
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LIZJ.invoke();
            }
        });
        return valueAnimatorOfFloat;
    }
}
