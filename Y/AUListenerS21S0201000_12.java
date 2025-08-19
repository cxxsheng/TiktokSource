package Y;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.newdetail.component.PoiDetailLynxView;
import com.ss.android.ugc.aweme.poidetail.container.component.PoiBaseLynxView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class AUListenerS21S0201000_12 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public int i2;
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
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS21S0201000_12 aUListenerS21S0201000_12, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        float animatedFraction = (1.0f - it.getAnimatedFraction()) * aUListenerS21S0201000_12.i2;
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) aUListenerS21S0201000_12.l0;
        layoutParams.height = (int) animatedFraction;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((PoiDetailLynxView) aUListenerS21S0201000_12.l1, layoutParams);
    }

    public static final void onAnimationUpdate$1(AUListenerS21S0201000_12 aUListenerS21S0201000_12, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        float animatedFraction = (1.0f - it.getAnimatedFraction()) * aUListenerS21S0201000_12.i2;
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) aUListenerS21S0201000_12.l0;
        layoutParams.height = (int) animatedFraction;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((PoiBaseLynxView) aUListenerS21S0201000_12.l1, layoutParams);
    }

    public AUListenerS21S0201000_12(int i, Object obj, Object obj2, int i2) {
        this.$t = i2;
        this.i2 = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
