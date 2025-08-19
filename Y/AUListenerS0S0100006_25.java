package Y;

import X.C1112500ewn;
import X.C1113960ez9;
import android.animation.ValueAnimator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class AUListenerS0S0100006_25 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public float f1;
    public float f2;
    public float f3;
    public float f4;
    public float f5;
    public float f6;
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

    public static final void onAnimationUpdate$0(AUListenerS0S0100006_25 aUListenerS0S0100006_25, ValueAnimator it) {
        C1112500ewn this$0 = (C1112500ewn) aUListenerS0S0100006_25.l0;
        float f = aUListenerS0S0100006_25.f1;
        float f2 = aUListenerS0S0100006_25.f2;
        float f3 = aUListenerS0S0100006_25.f3;
        float f4 = aUListenerS0S0100006_25.f4;
        float f5 = aUListenerS0S0100006_25.f5;
        float f6 = aUListenerS0S0100006_25.f6;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        this$0.LJIILJJIL = f + ((f2 - f) * animatedFraction);
        this$0.LJIILL = f3 + ((f4 - f3) * animatedFraction);
        this$0.LJIILLIIL = f5 + ((f6 - f5) * animatedFraction);
        this$0.LIZ(false);
    }

    public static final void onAnimationUpdate$1(AUListenerS0S0100006_25 aUListenerS0S0100006_25, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        C1113960ez9 c1113960ez9 = (C1113960ez9) aUListenerS0S0100006_25.l0;
        float f = aUListenerS0S0100006_25.f1;
        c1113960ez9.LJIILJJIL = f + ((aUListenerS0S0100006_25.f2 - f) * animatedFraction);
        float f2 = aUListenerS0S0100006_25.f3;
        c1113960ez9.LJIILL = f2 + ((aUListenerS0S0100006_25.f4 - f2) * animatedFraction);
        float f3 = aUListenerS0S0100006_25.f5;
        c1113960ez9.LJIILLIIL = f3 + ((aUListenerS0S0100006_25.f6 - f3) * animatedFraction);
        c1113960ez9.LIZIZ(false);
    }

    public AUListenerS0S0100006_25(Object obj, float f, float f2, float f3, float f4, float f5, float f6, int i) {
        this.$t = i;
        this.l0 = obj;
        this.f1 = f;
        this.f2 = f2;
        this.f3 = f3;
        this.f4 = f4;
        this.f5 = f5;
        this.f6 = f6;
    }
}
