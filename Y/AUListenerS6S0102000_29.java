package Y;

import android.animation.ValueAnimator;
import com.bytedance.android.live.effect.base.AdjustPercentBar;
import com.ss.android.ugc.aweme.tools.beauty.views.BeautySeekBar;
import com.ss.android.ugc.aweme.tools.infini.beauty.view.CustomSeekBarView;
import com.ss.android.ugc.aweme.top.view.impl.CKBeautySeekBar;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class AUListenerS6S0102000_29 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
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
            case 2:
                onAnimationUpdate$2(this, valueAnimator);
                break;
            case 3:
                onAnimationUpdate$3(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS6S0102000_29 aUListenerS6S0102000_29, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        AdjustPercentBar adjustPercentBar = (AdjustPercentBar) aUListenerS6S0102000_29.l0;
        adjustPercentBar.v = (int) (aUListenerS6S0102000_29.i1 + ((aUListenerS6S0102000_29.i2 - r2) * fFloatValue));
        adjustPercentBar.invalidate();
    }

    public static final void onAnimationUpdate$1(AUListenerS6S0102000_29 aUListenerS6S0102000_29, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        BeautySeekBar beautySeekBar = (BeautySeekBar) aUListenerS6S0102000_29.l0;
        beautySeekBar.e = (int) (aUListenerS6S0102000_29.i1 + ((aUListenerS6S0102000_29.i2 - r2) * fFloatValue));
        beautySeekBar.invalidate();
    }

    public static final void onAnimationUpdate$2(AUListenerS6S0102000_29 aUListenerS6S0102000_29, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        CustomSeekBarView customSeekBarView = (CustomSeekBarView) aUListenerS6S0102000_29.l0;
        customSeekBarView.e = (int) (aUListenerS6S0102000_29.i1 + ((aUListenerS6S0102000_29.i2 - r2) * fFloatValue));
        customSeekBarView.invalidate();
    }

    public static final void onAnimationUpdate$3(AUListenerS6S0102000_29 aUListenerS6S0102000_29, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        CKBeautySeekBar cKBeautySeekBar = (CKBeautySeekBar) aUListenerS6S0102000_29.l0;
        cKBeautySeekBar.e = (int) (aUListenerS6S0102000_29.i1 + ((aUListenerS6S0102000_29.i2 - r2) * fFloatValue));
        cKBeautySeekBar.invalidate();
    }

    public AUListenerS6S0102000_29(int i, int i2, Object obj, int i3) {
        this.$t = i3;
        this.l0 = obj;
        this.i1 = i;
        this.i2 = i2;
    }
}
