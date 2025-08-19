package Y;

import X.C14GN;
import X.C14GR;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public class AUListenerS2S0100002_40 implements ValueAnimator.AnimatorUpdateListener {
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
            case 2:
                onAnimationUpdate$2(this, valueAnimator);
                break;
            case 3:
                onAnimationUpdate$3(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS2S0100002_40 aUListenerS2S0100002_40, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = ((C14GN) aUListenerS2S0100002_40.l0).LIZJ;
        if (view != null) {
            view.setTranslationY(aUListenerS2S0100002_40.f1 * fFloatValue);
        }
        View view2 = ((C14GN) aUListenerS2S0100002_40.l0).LJFF;
        if (view2 != null) {
            view2.setTranslationY(aUListenerS2S0100002_40.f2 * fFloatValue);
        }
        View view3 = ((C14GN) aUListenerS2S0100002_40.l0).LJFF;
        if (view3 != null) {
            view3.setAlpha(1 - (2 * fFloatValue));
        }
        View view4 = ((C14GN) aUListenerS2S0100002_40.l0).LIZIZ;
        if (view4 != null) {
            view4.setAlpha((fFloatValue * 2) - 1);
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS2S0100002_40 aUListenerS2S0100002_40, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = ((C14GN) aUListenerS2S0100002_40.l0).LIZJ;
        if (view != null) {
            view.setTranslationY(aUListenerS2S0100002_40.f1 * fFloatValue);
        }
        View view2 = ((C14GN) aUListenerS2S0100002_40.l0).LJFF;
        if (view2 != null) {
            view2.setTranslationY(aUListenerS2S0100002_40.f2 * fFloatValue);
        }
        View view3 = ((C14GN) aUListenerS2S0100002_40.l0).LJFF;
        if (view3 != null) {
            view3.setAlpha(1 - (2 * fFloatValue));
        }
        View view4 = ((C14GN) aUListenerS2S0100002_40.l0).LIZIZ;
        if (view4 != null) {
            view4.setAlpha((fFloatValue * 2) - 1);
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS2S0100002_40 aUListenerS2S0100002_40, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = ((C14GR) aUListenerS2S0100002_40.l0).LIZIZ;
        if (view != null) {
            view.setTranslationY(aUListenerS2S0100002_40.f1 * fFloatValue);
        }
        View view2 = ((C14GR) aUListenerS2S0100002_40.l0).LIZ;
        if (view2 != null) {
            view2.setTranslationY(aUListenerS2S0100002_40.f2 * fFloatValue);
        }
        View view3 = ((C14GR) aUListenerS2S0100002_40.l0).LIZ;
        if (view3 != null) {
            view3.setAlpha(1 - (2 * fFloatValue));
        }
        TextView textView = ((C14GR) aUListenerS2S0100002_40.l0).LIZLLL;
        if (textView != null) {
            textView.setAlpha((fFloatValue * 2) - 1);
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS2S0100002_40 aUListenerS2S0100002_40, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = ((C14GR) aUListenerS2S0100002_40.l0).LIZIZ;
        if (view != null) {
            view.setTranslationY(aUListenerS2S0100002_40.f1 * fFloatValue);
        }
        View view2 = ((C14GR) aUListenerS2S0100002_40.l0).LIZ;
        if (view2 != null) {
            view2.setTranslationY(aUListenerS2S0100002_40.f2 * fFloatValue);
        }
        View view3 = ((C14GR) aUListenerS2S0100002_40.l0).LIZ;
        if (view3 != null) {
            view3.setAlpha(1 - (2 * fFloatValue));
        }
        TextView textView = ((C14GR) aUListenerS2S0100002_40.l0).LIZLLL;
        if (textView != null) {
            textView.setAlpha((fFloatValue * 2) - 1);
        }
    }

    public AUListenerS2S0100002_40(Object obj, float f, float f2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.f1 = f;
        this.f2 = f2;
    }
}
