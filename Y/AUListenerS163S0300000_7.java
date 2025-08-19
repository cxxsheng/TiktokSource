package Y;

import android.animation.ValueAnimator;
import android.graphics.Point;
import android.view.View;
import com.bytedance.android.ec.core.sku.CommonMarqueeView;
import com.bytedance.android.shopping.anchorv4.helper.PdpAddCartAnimationV1;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public class AUListenerS163S0300000_7 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static final void onAnimationUpdate$0(AUListenerS163S0300000_7 aUListenerS163S0300000_7, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        if (((CommonMarqueeView) aUListenerS163S0300000_7.l0).a) {
            ((View) aUListenerS163S0300000_7.l1).setTranslationY(-iIntValue);
            ((View) aUListenerS163S0300000_7.l2).setTranslationY((((View) aUListenerS163S0300000_7.l1).getHeight() + ((CommonMarqueeView) aUListenerS163S0300000_7.l0).b) - iIntValue);
        } else {
            ((View) aUListenerS163S0300000_7.l1).setTranslationX(-iIntValue);
            ((View) aUListenerS163S0300000_7.l2).setTranslationX((((View) aUListenerS163S0300000_7.l1).getWidth() + ((CommonMarqueeView) aUListenerS163S0300000_7.l0).b) - iIntValue);
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS163S0300000_7 aUListenerS163S0300000_7, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            Object animatedValue = ((ValueAnimator) aUListenerS163S0300000_7.l0).getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type android.graphics.Point");
            Point point = (Point) animatedValue;
            float animatedFraction = 1 - ((ValueAnimator) aUListenerS163S0300000_7.l0).getAnimatedFraction();
            ((PdpAddCartAnimationV1) aUListenerS163S0300000_7.l1).LJ(point.x, point.y, (View) aUListenerS163S0300000_7.l2);
            ((View) aUListenerS163S0300000_7.l2).setAlpha(animatedFraction);
            ((View) aUListenerS163S0300000_7.l2).setScaleX(0.3f - (((ValueAnimator) aUListenerS163S0300000_7.l0).getAnimatedFraction() * 0.25f));
            ((View) aUListenerS163S0300000_7.l2).setScaleY(0.3f - (((ValueAnimator) aUListenerS163S0300000_7.l0).getAnimatedFraction() * 0.25f));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.h.PdpAddCartAnimationV1$startAnimationImpl$throwAnimator$1$1", "onAnimationUpdate", "java/lang/Throwable", ProfileManager.VERSION);
            ((View) aUListenerS163S0300000_7.l2).setVisibility(4);
        }
    }

    public AUListenerS163S0300000_7(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
