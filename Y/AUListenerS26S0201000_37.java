package Y;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.locallife.host.tempo2.view.PoiTempo2View;
import com.bytedance.locallife.poi.poidetail.container.component.PoiBaseLynxView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class AUListenerS26S0201000_37 implements ValueAnimator.AnimatorUpdateListener {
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

    public static final void onAnimationUpdate$0(AUListenerS26S0201000_37 aUListenerS26S0201000_37, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        float animatedFraction = (1.0f - it.getAnimatedFraction()) * aUListenerS26S0201000_37.i2;
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) aUListenerS26S0201000_37.l0;
        layoutParams.height = (int) animatedFraction;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((PoiTempo2View) aUListenerS26S0201000_37.l1, layoutParams);
    }

    public static final void onAnimationUpdate$1(AUListenerS26S0201000_37 aUListenerS26S0201000_37, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        float animatedFraction = (1.0f - it.getAnimatedFraction()) * aUListenerS26S0201000_37.i2;
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) aUListenerS26S0201000_37.l0;
        layoutParams.height = (int) animatedFraction;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((PoiBaseLynxView) aUListenerS26S0201000_37.l1, layoutParams);
    }

    public AUListenerS26S0201000_37(int i, Object obj, Object obj2, int i2) {
        this.$t = i2;
        this.i2 = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
