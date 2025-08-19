package Y;

import X.C1FPS;
import android.animation.ValueAnimator;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes19.dex */
public class AUListenerS1S0200001_25 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public float f2;
    public Object l0;
    public Object l1;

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
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS1S0200001_25 aUListenerS1S0200001_25, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C1FPS c1fps = (C1FPS) aUListenerS1S0200001_25.l0;
        float f = aUListenerS1S0200001_25.f2;
        Ref.FloatRef floatRef = (Ref.FloatRef) aUListenerS1S0200001_25.l1;
        View view = c1fps.b;
        float f2 = floatRef.element;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setTranslationX(f + (f2 * ((Float) animatedValue).floatValue()));
    }

    public static final void onAnimationUpdate$1(AUListenerS1S0200001_25 aUListenerS1S0200001_25, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((C1FPS) aUListenerS1S0200001_25.l0).b;
        float f = aUListenerS1S0200001_25.f2;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setTranslationX(f + (((Float) animatedValue).floatValue() * ((Ref.FloatRef) aUListenerS1S0200001_25.l1).element));
    }

    public static final void onAnimationUpdate$2(AUListenerS1S0200001_25 aUListenerS1S0200001_25, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((C1FPS) aUListenerS1S0200001_25.l0).b;
        float f = aUListenerS1S0200001_25.f2;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setTranslationX(f + (((Float) animatedValue).floatValue() * ((Ref.FloatRef) aUListenerS1S0200001_25.l1).element));
    }

    public AUListenerS1S0200001_25(C1FPS c1fps, float f, Ref.FloatRef floatRef, int i) {
        this.$t = i;
        this.l0 = c1fps;
        this.f2 = f;
        this.l1 = floatRef;
    }
}
