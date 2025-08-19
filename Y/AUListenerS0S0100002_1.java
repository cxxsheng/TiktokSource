package Y;

import X.C1665330tKS;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.InputSendBtnView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class AUListenerS0S0100002_1 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public float f1;
    public float f2;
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
            case 4:
                onAnimationUpdate$4(this, valueAnimator);
                break;
            case 5:
                onAnimationUpdate$5(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS0S0100002_1 aUListenerS0S0100002_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup.LayoutParams layoutParams = ((C1665330tKS) aUListenerS0S0100002_1.l0).getView().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        float f = aUListenerS0S0100002_1.f1;
        float f2 = aUListenerS0S0100002_1.f2;
        layoutParams2.bottomMargin = (int) (f * fFloatValue);
        layoutParams2.topMargin = (int) (fFloatValue * f2);
        ((C1665330tKS) aUListenerS0S0100002_1.l0).getView().requestLayout();
    }

    public static final void onAnimationUpdate$1(AUListenerS0S0100002_1 aUListenerS0S0100002_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f = aUListenerS0S0100002_1.f1;
        float f2 = f + ((aUListenerS0S0100002_1.f2 - f) * fFloatValue);
        ViewGroup.LayoutParams layoutParams = ((InputSendBtnView) aUListenerS0S0100002_1.l0).getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = (int) f2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((InputSendBtnView) aUListenerS0S0100002_1.l0, layoutParams);
    }

    public static final void onAnimationUpdate$2(AUListenerS0S0100002_1 aUListenerS0S0100002_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f = aUListenerS0S0100002_1.f1;
        float f2 = f - ((f - aUListenerS0S0100002_1.f2) * fFloatValue);
        ViewGroup.LayoutParams layoutParams = ((InputSendBtnView) aUListenerS0S0100002_1.l0).getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = (int) f2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((InputSendBtnView) aUListenerS0S0100002_1.l0, layoutParams);
    }

    public static final void onAnimationUpdate$3(AUListenerS0S0100002_1 aUListenerS0S0100002_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS0S0100002_1.l0;
        float f = aUListenerS0S0100002_1.f1;
        float f2 = aUListenerS0S0100002_1.f2;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setTranslationY(f + (f2 * ((Float) animatedValue).floatValue()));
    }

    public static final void onAnimationUpdate$4(AUListenerS0S0100002_1 aUListenerS0S0100002_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS0S0100002_1.l0;
        float f = aUListenerS0S0100002_1.f1;
        float f2 = aUListenerS0S0100002_1.f2;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setTranslationX(f + (f2 * ((Float) animatedValue).floatValue()));
    }

    public static final void onAnimationUpdate$5(AUListenerS0S0100002_1 aUListenerS0S0100002_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS0S0100002_1.l0;
        float f = aUListenerS0S0100002_1.f1;
        float f2 = aUListenerS0S0100002_1.f2;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setTranslationX(f + (f2 * ((Float) animatedValue).floatValue()));
    }

    public AUListenerS0S0100002_1(float f, float f2, Object obj, int i) {
        this.$t = i;
        this.f1 = f;
        this.f2 = f2;
        this.l0 = obj;
    }
}
