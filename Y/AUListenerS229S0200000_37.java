package Y;

import X.C1895640zJv;
import android.animation.ValueAnimator;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.newcombo.GiftComboProgressBar;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class AUListenerS229S0200000_37 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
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

    public static final void onAnimationUpdate$0(AUListenerS229S0200000_37 aUListenerS229S0200000_37, ValueAnimator valueAnimator) {
        ((C1895640zJv) aUListenerS229S0200000_37.l1).LIZJ.applyPendingAnimProp$slice_render_release((String) ((Map.Entry) aUListenerS229S0200000_37.l0).getKey(), valueAnimator.getAnimatedValue());
    }

    public static final void onAnimationUpdate$1(AUListenerS229S0200000_37 aUListenerS229S0200000_37, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        GiftComboProgressBar giftComboProgressBar = (GiftComboProgressBar) aUListenerS229S0200000_37.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        giftComboProgressBar.g = ((Float) animatedValue).floatValue();
        if (((GiftComboProgressBar) aUListenerS229S0200000_37.l0).getCountDownTime() > 4000) {
            if (((ValueAnimator) aUListenerS229S0200000_37.l1).getDuration() * ((GiftComboProgressBar) aUListenerS229S0200000_37.l0).g >= r1.getCountDownTime() - 4000 && Intrinsics.areEqual(((GiftComboProgressBar) aUListenerS229S0200000_37.l0).getShowCountDown().getValue(), Boolean.FALSE)) {
                ((GiftComboProgressBar) aUListenerS229S0200000_37.l0).getShowCountDown().setValue(Boolean.TRUE);
            }
        }
        ((GiftComboProgressBar) aUListenerS229S0200000_37.l0).invalidate();
    }

    public AUListenerS229S0200000_37(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
