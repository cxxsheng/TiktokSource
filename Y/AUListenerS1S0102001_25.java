package Y;

import X.C05KN;
import X.C1140670fgE;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class AUListenerS1S0102001_25 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public float f3;
    public int i1;
    public int i2;
    public Object l0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$t) {
            case 0:
                onAnimationUpdate$0(this, valueAnimator);
                break;
            case 1:
                onAnimationUpdate$1(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS1S0102001_25 aUListenerS1S0102001_25, ValueAnimator it) {
        int iIntValue;
        Number numberValueOf;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        View containerView = null;
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        float f = 1;
        float f2 = iIntValue;
        float fLIZIZ = (f - ((((C1140670fgE) aUListenerS1S0102001_25.l0).LIZIZ() - f2) / ((C1140670fgE) aUListenerS1S0102001_25.l0).LIZIZ())) - (aUListenerS1S0102001_25.f3 * (f - ((iIntValue - aUListenerS1S0102001_25.i1) / (((C1140670fgE) aUListenerS1S0102001_25.l0).LIZIZ() - aUListenerS1S0102001_25.i1))));
        C1140670fgE c1140670fgE = (C1140670fgE) aUListenerS1S0102001_25.l0;
        float f3 = c1140670fgE.LJIILIIL;
        c1140670fgE.LJIILJJIL = f3 - (f3 * fLIZIZ);
        if (c1140670fgE.LIZJ()) {
            numberValueOf = Float.valueOf(((Number) ((C1140670fgE) aUListenerS1S0102001_25.l0).LJIIJJI.getValue()).floatValue() - (aUListenerS1S0102001_25.i2 * ((((C1140670fgE) aUListenerS1S0102001_25.l0).LIZIZ() - f2) / ((C1140670fgE) aUListenerS1S0102001_25.l0).LIZIZ())));
        } else {
            numberValueOf = Integer.valueOf(aUListenerS1S0102001_25.i2);
        }
        C05KN c05kn = ((C1140670fgE) aUListenerS1S0102001_25.l0).LJIILL;
        if (c05kn != null) {
            containerView = c05kn.getContainerView();
        }
        if ((containerView instanceof ConstraintLayout) && containerView != null && (layoutParams2 = containerView.getLayoutParams()) != null) {
            layoutParams2.height = numberValueOf.intValue();
        }
        C1140670fgE c1140670fgE2 = (C1140670fgE) aUListenerS1S0102001_25.l0;
        c1140670fgE2.update((int) c1140670fgE2.LJIILJJIL, -1, iIntValue, numberValueOf.intValue());
        C05KN c05kn2 = ((C1140670fgE) aUListenerS1S0102001_25.l0).LJIILL;
        if (c05kn2 != null && (layoutParams = c05kn2.getLayoutParams()) != null) {
            layoutParams.width = iIntValue;
        }
        C05KN c05kn3 = ((C1140670fgE) aUListenerS1S0102001_25.l0).LJIILL;
        if (c05kn3 != null) {
            c05kn3.setAlpha(fLIZIZ);
        }
        C05KN c05kn4 = ((C1140670fgE) aUListenerS1S0102001_25.l0).LJIILL;
        if (c05kn4 != null) {
            c05kn4.requestLayout();
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS1S0102001_25 aUListenerS1S0102001_25, ValueAnimator it) {
        int iIntValue;
        Number numberValueOf;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        View containerView = null;
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        float f = 1;
        float fLIZIZ = (f - ((((C1140670fgE) aUListenerS1S0102001_25.l0).LIZIZ() - iIntValue) / ((C1140670fgE) aUListenerS1S0102001_25.l0).LIZIZ())) - (aUListenerS1S0102001_25.f3 * (f - ((iIntValue - aUListenerS1S0102001_25.i1) / (((C1140670fgE) aUListenerS1S0102001_25.l0).LIZIZ() - aUListenerS1S0102001_25.i1))));
        C1140670fgE c1140670fgE = (C1140670fgE) aUListenerS1S0102001_25.l0;
        float f2 = c1140670fgE.LJIILIIL;
        float f3 = f2 - ((f2 - c1140670fgE.LJIILJJIL) * fLIZIZ);
        if (c1140670fgE.LIZJ()) {
            numberValueOf = Float.valueOf(aUListenerS1S0102001_25.i2 + ((((Number) ((C1140670fgE) aUListenerS1S0102001_25.l0).LJIIJJI.getValue()).floatValue() - aUListenerS1S0102001_25.i2) * fLIZIZ));
        } else {
            numberValueOf = Integer.valueOf(aUListenerS1S0102001_25.i2);
        }
        C05KN c05kn = ((C1140670fgE) aUListenerS1S0102001_25.l0).LJIILL;
        if (c05kn != null) {
            containerView = c05kn.getContainerView();
        }
        if ((containerView instanceof ConstraintLayout) && containerView != null && (layoutParams2 = containerView.getLayoutParams()) != null) {
            layoutParams2.height = numberValueOf.intValue();
        }
        ((C1140670fgE) aUListenerS1S0102001_25.l0).update((int) f3, -1, iIntValue, numberValueOf.intValue());
        C05KN c05kn2 = ((C1140670fgE) aUListenerS1S0102001_25.l0).LJIILL;
        if (c05kn2 != null && (layoutParams = c05kn2.getLayoutParams()) != null) {
            layoutParams.width = iIntValue;
        }
        C05KN c05kn3 = ((C1140670fgE) aUListenerS1S0102001_25.l0).LJIILL;
        if (c05kn3 != null) {
            c05kn3.setAlpha(fLIZIZ);
        }
        C05KN c05kn4 = ((C1140670fgE) aUListenerS1S0102001_25.l0).LJIILL;
        if (c05kn4 != null) {
            c05kn4.requestLayout();
        }
    }

    public AUListenerS1S0102001_25(int i, C1140670fgE c1140670fgE, float f, int i2, int i3) {
        this.$t = i3;
        this.i1 = i;
        this.l0 = c1140670fgE;
        this.f3 = f;
        this.i2 = i2;
    }
}
