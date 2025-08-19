package Y;

import X.C207719169y;
import android.animation.ValueAnimator;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class AUListenerS7S0100001_42 implements ValueAnimator.AnimatorUpdateListener {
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

    public static final void onAnimationUpdate$1(AUListenerS7S0100001_42 aUListenerS7S0100001_42, ValueAnimator it) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        int i = (int) (C207719169y.x * fFloatValue);
        int i2 = C207719169y.v + i;
        int i3 = C207719169y.y;
        int i4 = i3 - (i / 2);
        ((C207719169y) aUListenerS7S0100001_42.l0).n.getLayoutParams().height = i2;
        ((C207719169y) aUListenerS7S0100001_42.l0).n.getLayoutParams().width = i2;
        ViewGroup.LayoutParams layoutParams = ((C207719169y) aUListenerS7S0100001_42.l0).n.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            C207719169y c207719169y = (C207719169y) aUListenerS7S0100001_42.l0;
            marginLayoutParams.setMargins(i4, i4, i3 + i4, i4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c207719169y.n, marginLayoutParams);
        }
        ((C207719169y) aUListenerS7S0100001_42.l0).f4253m.setAlpha(fFloatValue);
        ((C207719169y) aUListenerS7S0100001_42.l0).o.setTranslationX(aUListenerS7S0100001_42.f1 + (C207719169y.u * fFloatValue));
        ((C207719169y) aUListenerS7S0100001_42.l0).n.requestLayout();
    }

    public static final void onAnimationUpdate$0(AUListenerS7S0100001_42 aUListenerS7S0100001_42, ValueAnimator it) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        int i = (int) (C207719169y.x * fFloatValue);
        int i2 = i / 2;
        int i3 = C207719169y.z - i;
        ((C207719169y) aUListenerS7S0100001_42.l0).g.getLayoutParams().height = i3;
        ((C207719169y) aUListenerS7S0100001_42.l0).g.getLayoutParams().width = i3;
        ViewGroup.LayoutParams layoutParams = ((C207719169y) aUListenerS7S0100001_42.l0).g.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            C207719169y c207719169y = (C207719169y) aUListenerS7S0100001_42.l0;
            marginLayoutParams.setMargins(i2, i2, C207719169y.y + i2, i2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c207719169y.g, marginLayoutParams);
        }
        float f = 1 - fFloatValue;
        ((C207719169y) aUListenerS7S0100001_42.l0).g.setAlpha(f);
        ((C207719169y) aUListenerS7S0100001_42.l0).f.setAlpha(f);
        ((C207719169y) aUListenerS7S0100001_42.l0).q.setTranslationX(aUListenerS7S0100001_42.f1 + (C207719169y.u * fFloatValue));
        ((C207719169y) aUListenerS7S0100001_42.l0).g.requestLayout();
    }

    public AUListenerS7S0100001_42(C207719169y c207719169y, float f, int i) {
        this.$t = i;
        this.l0 = c207719169y;
        this.f1 = f;
    }
}
