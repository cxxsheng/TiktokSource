package Y;

import X.C1708710uSQ;
import X.C1709190uTC;
import android.animation.ValueAnimator;
import com.ss.android.ugc.aweme.im.business.awemereplypage.view.ShowImCameraAnimHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class AUListenerS30S0101000_34 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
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

    public static final void onAnimationUpdate$0(AUListenerS30S0101000_34 aUListenerS30S0101000_34, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ShowImCameraAnimHelper showImCameraAnimHelper = (ShowImCameraAnimHelper) aUListenerS30S0101000_34.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        showImCameraAnimHelper.LJIILIIL(((Float) animatedValue).floatValue(), aUListenerS30S0101000_34.i1);
    }

    public static final void onAnimationUpdate$1(AUListenerS30S0101000_34 aUListenerS30S0101000_34, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((C1709190uTC) aUListenerS30S0101000_34.l0).LIZ.getLayoutParams().height = (int) fFloatValue;
        ((C1709190uTC) aUListenerS30S0101000_34.l0).LIZ.setAlpha(fFloatValue / aUListenerS30S0101000_34.i1);
        ((C1709190uTC) aUListenerS30S0101000_34.l0).LIZ.requestLayout();
        EventBusWrapper.post(new C1708710uSQ(true));
    }

    public AUListenerS30S0101000_34(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
