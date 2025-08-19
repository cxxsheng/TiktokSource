package Y;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.core.graphics.ColorUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public class AUListenerS0S0102001_14 implements ValueAnimator.AnimatorUpdateListener {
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

    public static final void onAnimationUpdate$0(AUListenerS0S0102001_14 aUListenerS0S0102001_14, ValueAnimator animation) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = aUListenerS0S0102001_14.f3;
        }
        int alphaComponent = ColorUtils.setAlphaComponent(aUListenerS0S0102001_14.i1, (int) (fFloatValue * aUListenerS0S0102001_14.i2));
        View view = (View) aUListenerS0S0102001_14.l0;
        if (view != null) {
            view.setBackgroundColor(alphaComponent);
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS0S0102001_14 aUListenerS0S0102001_14, ValueAnimator animation) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = aUListenerS0S0102001_14.f3;
        }
        int alphaComponent = ColorUtils.setAlphaComponent(aUListenerS0S0102001_14.i1, (int) (fFloatValue * aUListenerS0S0102001_14.i2));
        View view = (View) aUListenerS0S0102001_14.l0;
        if (view != null) {
            view.setBackgroundColor(alphaComponent);
        }
    }

    public AUListenerS0S0102001_14(View view, int i, float f, int i2, int i3) {
        this.$t = i3;
        this.f3 = f;
        this.i1 = i;
        this.i2 = i2;
        this.l0 = view;
    }
}
