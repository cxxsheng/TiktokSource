package Y;

import X.InterfaceC1378060lr7;
import android.animation.ValueAnimator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class AUListenerS1S0101001_29 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public float f2;
    public int i1;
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

    public static final void onAnimationUpdate$0(AUListenerS1S0101001_29 aUListenerS1S0101001_29, ValueAnimator animation) {
        float f = aUListenerS1S0101001_29.f2;
        int i = aUListenerS1S0101001_29.i1;
        InterfaceC1378060lr7 interfaceC1378060lr7 = (InterfaceC1378060lr7) aUListenerS1S0101001_29.l0;
        Intrinsics.checkNotNullParameter(animation, "animation");
        float f2 = 1;
        float animatedFraction = f2 - ((f2 - f) * animation.getAnimatedFraction());
        float animatedFraction2 = i * animation.getAnimatedFraction();
        if (interfaceC1378060lr7 != null) {
            interfaceC1378060lr7.LIZIZ(animatedFraction, animatedFraction, animation.getAnimatedFraction(), (int) animatedFraction2, true);
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS1S0101001_29 aUListenerS1S0101001_29, ValueAnimator animation) {
        float f = aUListenerS1S0101001_29.f2;
        int i = aUListenerS1S0101001_29.i1;
        InterfaceC1378060lr7 interfaceC1378060lr7 = (InterfaceC1378060lr7) aUListenerS1S0101001_29.l0;
        Intrinsics.checkNotNullParameter(animation, "animation");
        float f2 = 1;
        float animatedFraction = f - ((f - f2) * animation.getAnimatedFraction());
        float animatedFraction2 = i * (f2 - animation.getAnimatedFraction());
        if (interfaceC1378060lr7 != null) {
            interfaceC1378060lr7.LIZIZ(animatedFraction, animatedFraction, animation.getAnimatedFraction(), (int) animatedFraction2, false);
        }
    }

    public AUListenerS1S0101001_29(float f, int i, Object obj, int i2) {
        this.$t = i2;
        this.f2 = f;
        this.i1 = i;
        this.l0 = obj;
    }
}
