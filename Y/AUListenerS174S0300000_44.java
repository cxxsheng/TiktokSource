package Y;

import X.C1573790qwo;
import X.C21342318Xi;
import X.C21544219Cz;
import X.C21588619Ub;
import X.C21588719Uc;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.commercialize.splash.view.BDASplashBlingRoundLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.generalvideoscaling.VideoScaleServiceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes40.dex */
public class AUListenerS174S0300000_44 implements ValueAnimator.AnimatorUpdateListener {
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
            case 2:
                onAnimationUpdate$2(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS174S0300000_44 aUListenerS174S0300000_44, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        BDASplashBlingRoundLayout bDASplashBlingRoundLayout = (BDASplashBlingRoundLayout) aUListenerS174S0300000_44.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        bDASplashBlingRoundLayout.LIZJ(((Float) animatedValue).floatValue(), C21342318Xi.LJIIL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Activity) aUListenerS174S0300000_44.l2, R.color.__res_0x7f06007e), ((AwemeSplashInfo.ClickArea) aUListenerS174S0300000_44.l1).getBorderColor()));
    }

    public static final void onAnimationUpdate$1(AUListenerS174S0300000_44 aUListenerS174S0300000_44, ValueAnimator it) {
        Float f;
        float fFloatValue;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = ((ValueAnimator) aUListenerS174S0300000_44.l0).getAnimatedValue();
        if (animatedValue instanceof Float) {
            f = (Float) animatedValue;
        } else {
            f = null;
        }
        if (f != null) {
            fFloatValue = f.floatValue();
            if (fFloatValue < 0.0f) {
                return;
            }
        } else {
            fFloatValue = 0.0f;
        }
        ((C21588719Uc) aUListenerS174S0300000_44.l1).LIZ = fFloatValue;
        VideoScaleServiceImpl.LIZ().startScaleVideo(((C1573790qwo) aUListenerS174S0300000_44.l2).LIZ, C21588619Ub.LIZ((C21588719Uc) aUListenerS174S0300000_44.l1));
    }

    public static final void onAnimationUpdate$2(AUListenerS174S0300000_44 aUListenerS174S0300000_44, ValueAnimator valueAnimator) {
        View target = (View) aUListenerS174S0300000_44.l0;
        Ref.FloatRef scale = (Ref.FloatRef) aUListenerS174S0300000_44.l1;
        C21544219Cz this$0 = (C21544219Cz) aUListenerS174S0300000_44.l2;
        Intrinsics.checkNotNullParameter(target, "$target");
        Intrinsics.checkNotNullParameter(scale, "$scale");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f = 1;
        float f2 = scale.element;
        target.setScaleX(((f - f2) * fFloatValue) + f2);
        float f3 = scale.element;
        target.setScaleY(((f - f3) * fFloatValue) + f3);
        float f4 = 1.0f - fFloatValue;
        this$0.LJII = (int) (this$0.LJIILIIL * f4);
        this$0.LJIIIIZZ = (int) (this$0.LJIILJJIL * f4);
        target.invalidateOutline();
    }

    public AUListenerS174S0300000_44(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
