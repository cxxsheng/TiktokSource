package X;

import Y.AUListenerS189S0100000_1;
import Y.AUListenerS192S0100000_4;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.DecelerateInterpolator;

/* renamed from: X.08I5, reason: invalid class name */
/* loaded from: classes45.dex */
public class C08I5 extends AbstractC2275221Dun {
    @Override // X.AbstractC2275091Dua
    public final void LJ(Class cls, Class cls2) {
    }

    @Override // X.AbstractC2275221Dun
    public final void LJI() {
    }

    @Override // X.AbstractC2275221Dun
    public Animator LJII(C2275191Duk c2275191Duk, C2275191Duk c2275191Duk2) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(c2275191Duk.LIZ.getAlpha(), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(c2275191Duk, 207));
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.setDuration(150L);
        return valueAnimatorOfFloat;
    }

    @Override // X.AbstractC2275221Dun
    public Animator LJIIIIZZ(C2275191Duk c2275191Duk, C2275191Duk c2275191Duk2) {
        View view = c2275191Duk2.LIZ;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, view.getAlpha());
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(view, 348));
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.setDuration(150L);
        return valueAnimatorOfFloat;
    }
}
