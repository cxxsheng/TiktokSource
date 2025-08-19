package Y;

import android.animation.ValueAnimator;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public class AUListenerS3S0111000_4 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public int i2;
    public Object l0;
    public boolean z1;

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

    public static final void onAnimationUpdate$0(AUListenerS3S0111000_4 aUListenerS3S0111000_4, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        float animatedFraction = animation.getAnimatedFraction();
        int i = aUListenerS3S0111000_4.i2;
        float f = i - (i * animatedFraction);
        View view = (View) aUListenerS3S0111000_4.l0;
        if (!aUListenerS3S0111000_4.z1) {
            f = (-i) * animatedFraction;
        }
        view.setTranslationY(f);
    }

    public static final void onAnimationUpdate$1(AUListenerS3S0111000_4 aUListenerS3S0111000_4, ValueAnimator valueAnimator) {
        float f;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        int i = aUListenerS3S0111000_4.i2;
        int i2 = (int) (i - (i * animatedFraction));
        View view = (View) aUListenerS3S0111000_4.l0;
        if (aUListenerS3S0111000_4.z1) {
            f = i2;
        } else {
            f = animatedFraction * (-i);
        }
        view.setTranslationY(f);
    }

    public AUListenerS3S0111000_4(int i, View view, boolean z, int i2) {
        this.$t = i2;
        this.i2 = i;
        this.l0 = view;
        this.z1 = z;
    }
}
