package Y;

import X.C21600119Ym;
import android.animation.ValueAnimator;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class AUListenerS3S0100002_44 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public float f1;
    public float f2;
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

    public static final void onAnimationUpdate$0(AUListenerS3S0100002_44 aUListenerS3S0100002_44, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = ((C21600119Ym) aUListenerS3S0100002_44.l0).LIZJ;
        if (view != null) {
            view.setTranslationY(aUListenerS3S0100002_44.f1 * fFloatValue);
        }
        View view2 = ((C21600119Ym) aUListenerS3S0100002_44.l0).LJFF;
        if (view2 != null) {
            view2.setTranslationY(aUListenerS3S0100002_44.f2 * fFloatValue);
        }
        View view3 = ((C21600119Ym) aUListenerS3S0100002_44.l0).LJFF;
        if (view3 != null) {
            view3.setAlpha(1 - (2 * fFloatValue));
        }
        View view4 = ((C21600119Ym) aUListenerS3S0100002_44.l0).LIZIZ;
        if (view4 != null) {
            view4.setAlpha((fFloatValue * 2) - 1);
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS3S0100002_44 aUListenerS3S0100002_44, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = ((C21600119Ym) aUListenerS3S0100002_44.l0).LIZJ;
        if (view != null) {
            view.setTranslationY(aUListenerS3S0100002_44.f1 * fFloatValue);
        }
        View view2 = ((C21600119Ym) aUListenerS3S0100002_44.l0).LJFF;
        if (view2 != null) {
            view2.setTranslationY(aUListenerS3S0100002_44.f2 * fFloatValue);
        }
        View view3 = ((C21600119Ym) aUListenerS3S0100002_44.l0).LJFF;
        if (view3 != null) {
            view3.setAlpha(1 - (2 * fFloatValue));
        }
        View view4 = ((C21600119Ym) aUListenerS3S0100002_44.l0).LIZIZ;
        if (view4 != null) {
            view4.setAlpha((fFloatValue * 2) - 1);
        }
    }

    public AUListenerS3S0100002_44(C21600119Ym c21600119Ym, float f, float f2, int i) {
        this.$t = i;
        this.l0 = c21600119Ym;
        this.f1 = f;
        this.f2 = f2;
    }
}
