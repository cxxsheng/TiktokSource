package Y;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.core.graphics.ColorUtils;
import com.ss.android.ugc.aweme.search.vision.PhotoSearchContainerFragment;
import com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchContainerV1Fragment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class AUListenerS2S0102001_26 implements ValueAnimator.AnimatorUpdateListener {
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

    public static final void onAnimationUpdate$0(AUListenerS2S0102001_26 aUListenerS2S0102001_26, ValueAnimator animation) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = aUListenerS2S0102001_26.f3;
        }
        int alphaComponent = ColorUtils.setAlphaComponent(aUListenerS2S0102001_26.i1, (int) (fFloatValue * aUListenerS2S0102001_26.i2));
        View view = ((PhotoSearchContainerFragment) aUListenerS2S0102001_26.l0).h;
        if (view != null) {
            view.setBackgroundColor(alphaComponent);
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS2S0102001_26 aUListenerS2S0102001_26, ValueAnimator animation) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = aUListenerS2S0102001_26.f3;
        }
        int alphaComponent = ColorUtils.setAlphaComponent(aUListenerS2S0102001_26.i1, (int) (fFloatValue * aUListenerS2S0102001_26.i2));
        View view = ((PhotoSearchContainerV1Fragment) aUListenerS2S0102001_26.l0).h;
        if (view != null) {
            view.setBackgroundColor(alphaComponent);
        }
    }

    public AUListenerS2S0102001_26(float f, int i, int i2, Object obj, int i3) {
        this.$t = i3;
        this.f3 = f;
        this.i1 = i;
        this.i2 = i2;
        this.l0 = obj;
    }
}
