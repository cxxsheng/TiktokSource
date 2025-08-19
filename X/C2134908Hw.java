package X;

import Y.AUListenerS22S0101000_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.08Hw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2134908Hw extends AbstractC2275221Dun {
    public final Function0<Unit> LIZJ;

    @Override // X.AbstractC2275091Dua
    public final void LJ(Class from, Class to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
    }

    @Override // X.AbstractC2275221Dun
    public final void LJI() {
    }

    public C2134908Hw(Function0<Unit> onPushAnimEnd) {
        Intrinsics.checkNotNullParameter(onPushAnimEnd, "onPushAnimEnd");
        this.LIZJ = onPushAnimEnd;
    }

    @Override // X.AbstractC2275221Dun
    public final Animator LJII(C2275191Duk from, C2275191Duk c2275191Duk) {
        Intrinsics.checkNotNullParameter(from, "from");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        View view = from.LIZ;
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS22S0101000_4(view.getMeasuredHeight(), view, 5));
        valueAnimatorOfFloat.setDuration(300L);
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }

    @Override // X.AbstractC2275221Dun
    public final Animator LJIIIIZZ(C2275191Duk c2275191Duk, C2275191Duk to) {
        Intrinsics.checkNotNullParameter(to, "to");
        View view = to.LIZ;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS22S0101000_4(view.getMeasuredHeight(), view, 6));
        valueAnimatorOfFloat.setDuration(200L);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.08I3
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LIZJ.invoke();
            }
        });
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }
}
