package Y;

import android.animation.ValueAnimator;
import com.ixigua.nestedswiperefreshlayout.TouchEventHelper;

/* loaded from: classes46.dex */
public class AUListenerS24S0100100_49 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public long j1;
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
            case 2:
                onAnimationUpdate$2(this, valueAnimator);
                break;
            case 3:
                onAnimationUpdate$3(this, valueAnimator);
                break;
            case 4:
                onAnimationUpdate$4(this, valueAnimator);
                break;
        }
    }

    public AUListenerS24S0100100_49(TouchEventHelper touchEventHelper, int i) {
        this.$t = i;
        this.l0 = touchEventHelper;
    }

    public static final void onAnimationUpdate$0(AUListenerS24S0100100_49 aUListenerS24S0100100_49, ValueAnimator valueAnimator) {
        if (System.currentTimeMillis() - aUListenerS24S0100100_49.j1 < 0) {
            return;
        }
        aUListenerS24S0100100_49.j1 = System.currentTimeMillis();
        ((TouchEventHelper) aUListenerS24S0100100_49.l0).b.LIZJ(((Integer) valueAnimator.getAnimatedValue()).intValue() - ((TouchEventHelper) aUListenerS24S0100100_49.l0).b.f8210m);
    }

    public static final void onAnimationUpdate$1(AUListenerS24S0100100_49 aUListenerS24S0100100_49, ValueAnimator valueAnimator) {
        if (System.currentTimeMillis() - aUListenerS24S0100100_49.j1 < 0) {
            return;
        }
        aUListenerS24S0100100_49.j1 = System.currentTimeMillis();
        ((TouchEventHelper) aUListenerS24S0100100_49.l0).b.LIZJ(((Integer) valueAnimator.getAnimatedValue()).intValue() - ((TouchEventHelper) aUListenerS24S0100100_49.l0).b.f8210m);
    }

    public static final void onAnimationUpdate$2(AUListenerS24S0100100_49 aUListenerS24S0100100_49, ValueAnimator valueAnimator) {
        if (System.currentTimeMillis() - aUListenerS24S0100100_49.j1 < 0) {
            return;
        }
        aUListenerS24S0100100_49.j1 = System.currentTimeMillis();
        ((TouchEventHelper) aUListenerS24S0100100_49.l0).b.LIZJ(((Integer) valueAnimator.getAnimatedValue()).intValue() - ((TouchEventHelper) aUListenerS24S0100100_49.l0).b.f8210m);
    }

    public static final void onAnimationUpdate$3(AUListenerS24S0100100_49 aUListenerS24S0100100_49, ValueAnimator valueAnimator) {
        if (System.currentTimeMillis() - aUListenerS24S0100100_49.j1 < 0) {
            return;
        }
        aUListenerS24S0100100_49.j1 = System.currentTimeMillis();
        ((TouchEventHelper) aUListenerS24S0100100_49.l0).b.LIZJ(((Integer) valueAnimator.getAnimatedValue()).intValue() - ((TouchEventHelper) aUListenerS24S0100100_49.l0).b.f8210m);
    }

    public static final void onAnimationUpdate$4(AUListenerS24S0100100_49 aUListenerS24S0100100_49, ValueAnimator valueAnimator) {
        if (System.currentTimeMillis() - aUListenerS24S0100100_49.j1 < 0) {
            return;
        }
        aUListenerS24S0100100_49.j1 = System.currentTimeMillis();
        ((TouchEventHelper) aUListenerS24S0100100_49.l0).b.LIZJ(((Integer) valueAnimator.getAnimatedValue()).intValue() - ((TouchEventHelper) aUListenerS24S0100100_49.l0).b.f8210m);
    }
}
