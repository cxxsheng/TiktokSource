package Y;

import X.C975170bNI;
import android.animation.ValueAnimator;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ugc.aweme.photos.widget.indicator.dotline.DotLineIndicatorViewImpl;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.sky.FullScreenSkyLightManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class AUListenerS4S0100001_23 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public float f1;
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

    public static final void onAnimationUpdate$0(AUListenerS4S0100001_23 aUListenerS4S0100001_23, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        DotLineIndicatorViewImpl dotLineIndicatorViewImpl = (DotLineIndicatorViewImpl) aUListenerS4S0100001_23.l0;
        C975170bNI c975170bNI = DotLineIndicatorViewImpl.LJIIJJI;
        float f = aUListenerS4S0100001_23.f1;
        float animatedFraction = it.getAnimatedFraction();
        c975170bNI.getClass();
        dotLineIndicatorViewImpl.LIZLLL = C975170bNI.LIZIZ(f, 0.0f, animatedFraction);
        dotLineIndicatorViewImpl.LIZ.invalidate();
    }

    public static final void onAnimationUpdate$1(AUListenerS4S0100001_23 aUListenerS4S0100001_23, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        MutableLiveData<Integer> mutableLiveData = ((FullScreenSkyLightManager) aUListenerS4S0100001_23.l0).LIZ.g;
        float f = aUListenerS4S0100001_23.f1;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        mutableLiveData.setValue(Integer.valueOf((int) (f - ((Float) animatedValue).floatValue())));
    }

    public AUListenerS4S0100001_23(Object obj, float f, int i) {
        this.$t = i;
        this.l0 = obj;
        this.f1 = f;
    }
}
