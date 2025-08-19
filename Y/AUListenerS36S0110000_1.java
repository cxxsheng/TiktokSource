package Y;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class AUListenerS36S0110000_1 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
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
            case 2:
                onAnimationUpdate$2(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS36S0110000_1 aUListenerS36S0110000_1, ValueAnimator it) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        if (aUListenerS36S0110000_1.z1) {
            fFloatValue = 1 - fFloatValue;
        }
        ((View) aUListenerS36S0110000_1.l0).setAlpha(1 - fFloatValue);
        ((View) aUListenerS36S0110000_1.l0).setTranslationY(r1.getHeight() * fFloatValue);
    }

    public static final void onAnimationUpdate$1(AUListenerS36S0110000_1 aUListenerS36S0110000_1, ValueAnimator it) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        if (aUListenerS36S0110000_1.z1) {
            fFloatValue = 1 - fFloatValue;
        }
        ((View) aUListenerS36S0110000_1.l0).setAlpha(1 - fFloatValue);
        ((View) aUListenerS36S0110000_1.l0).setTranslationY(r1.getHeight() * fFloatValue);
    }

    public static final void onAnimationUpdate$2(AUListenerS36S0110000_1 aUListenerS36S0110000_1, ValueAnimator valueAnimator) {
        ViewGroup viewGroup = (ViewGroup) aUListenerS36S0110000_1.l0;
        boolean z = aUListenerS36S0110000_1.z1;
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams();
        if (z) {
            marginLayoutParams.bottomMargin = iIntValue;
        } else {
            marginLayoutParams.topMargin = iIntValue;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, marginLayoutParams);
    }

    public AUListenerS36S0110000_1(Object obj, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z1 = z;
    }
}
