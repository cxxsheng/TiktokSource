package Y;

import X.C1114904Ho;
import X.C1414705Yw;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.LivePlayFragment;
import com.ss.android.ugc.aweme.im.picker.rips.search.PickerSearchEditUI;
import com.ss.android.ugc.aweme.shortvideo.payment.PaymentPreviewConfigBottomPanel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public class AUListenerS1S0100001_2 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public float f1;
    public Object l0;

    public static final void onAnimationUpdate$0(AUListenerS1S0100001_2 aUListenerS1S0100001_2, ValueAnimator valueAnimator) {
        ((LivePlayFragment) aUListenerS1S0100001_2.l0).lambda$resizeVideoAreaWhenSpiltAreaShowOrDismissNew$75(aUListenerS1S0100001_2.f1, valueAnimator);
    }

    public static final void onAnimationUpdate$1(AUListenerS1S0100001_2 aUListenerS1S0100001_2, ValueAnimator valueAnimator) {
        ((LivePlayFragment) aUListenerS1S0100001_2.l0).lambda$resizeVideoAreaWhenSpiltAreaShowOrDismissNew$76(aUListenerS1S0100001_2.f1, valueAnimator);
    }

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
            case 6:
                onAnimationUpdate$6(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$5(AUListenerS1S0100001_2 aUListenerS1S0100001_2, ValueAnimator valueAnimator) {
        C1114904Ho c1114904Ho = (C1114904Ho) aUListenerS1S0100001_2.l0;
        float f = aUListenerS1S0100001_2.f1;
        c1114904Ho.getClass();
        c1114904Ho.p.LIZJ.getPlayerView().setPadding((int) f, 0, (int) ((Float) valueAnimator.getAnimatedValue()).floatValue(), 0);
    }

    public static final void onAnimationUpdate$6(AUListenerS1S0100001_2 aUListenerS1S0100001_2, ValueAnimator valueAnimator) {
        C1114904Ho c1114904Ho = (C1114904Ho) aUListenerS1S0100001_2.l0;
        float f = aUListenerS1S0100001_2.f1;
        c1114904Ho.getClass();
        c1114904Ho.p.LIZJ.getPlayerView().setPadding((int) f, 0, (int) ((Float) valueAnimator.getAnimatedValue()).floatValue(), 0);
    }

    public static final void onAnimationUpdate$2(AUListenerS1S0100001_2 aUListenerS1S0100001_2, ValueAnimator it) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(it, "it");
        FrameLayout frameLayout = ((PickerSearchEditUI) aUListenerS1S0100001_2.l0).cancelAction;
        if (frameLayout != null) {
            layoutParams = frameLayout.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            layoutParams.width = (int) (((Float) animatedValue).floatValue() * aUListenerS1S0100001_2.f1);
        }
        FrameLayout frameLayout2 = ((PickerSearchEditUI) aUListenerS1S0100001_2.l0).cancelAction;
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams);
        }
        FrameLayout frameLayout3 = ((PickerSearchEditUI) aUListenerS1S0100001_2.l0).cancelAction;
        if (frameLayout3 != null) {
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            frameLayout3.setAlpha(((Float) animatedValue2).floatValue());
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS1S0100001_2 aUListenerS1S0100001_2, ValueAnimator it) {
        Window window;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((PaymentPreviewConfigBottomPanel) aUListenerS1S0100001_2.l0).getContext() == null) {
            return;
        }
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = ((PaymentPreviewConfigBottomPanel) aUListenerS1S0100001_2.l0).getView();
        if (view != null) {
            PaymentPreviewConfigBottomPanel paymentPreviewConfigBottomPanel = (PaymentPreviewConfigBottomPanel) aUListenerS1S0100001_2.l0;
            float f = aUListenerS1S0100001_2.f1;
            view.setTranslationY(view.getHeight() * fFloatValue);
            Dialog dialog = paymentPreviewConfigBottomPanel.getDialog();
            if (dialog != null && (window = dialog.getWindow()) != null) {
                window.setDimAmount(f * (1 - fFloatValue));
            }
        }
        if (fFloatValue == 1.0f) {
            ((PaymentPreviewConfigBottomPanel) aUListenerS1S0100001_2.l0).dismiss();
        }
    }

    public static final void onAnimationUpdate$4(AUListenerS1S0100001_2 aUListenerS1S0100001_2, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        View view = ((C1414705Yw) aUListenerS1S0100001_2.l0).b;
        if (view != null) {
            Object animatedValue = animation.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setTranslationY(((Float) animatedValue).floatValue());
        }
        if (animation.getAnimatedFraction() >= 0.99f) {
            View view2 = ((C1414705Yw) aUListenerS1S0100001_2.l0).b;
            if (view2 != null) {
                view2.setScaleX(1.0f);
            }
            View view3 = ((C1414705Yw) aUListenerS1S0100001_2.l0).b;
            if (view3 != null) {
                view3.setScaleY(1.0f);
            }
            C1414705Yw c1414705Yw = (C1414705Yw) aUListenerS1S0100001_2.l0;
            if (c1414705Yw.g != null) {
                c1414705Yw.xh().setAlpha(0.0f);
            }
            if (c1414705Yw.h != null) {
                c1414705Yw.Jg().setAlpha(0.0f);
            }
            c1414705Yw.Bh(false);
            return;
        }
        float animatedFraction = aUListenerS1S0100001_2.f1 + (animation.getAnimatedFraction() * (1 - aUListenerS1S0100001_2.f1));
        if (animatedFraction - 1.0E-4f >= 1.0f) {
            View view4 = ((C1414705Yw) aUListenerS1S0100001_2.l0).b;
            if (view4 != null) {
                view4.setScaleX(1.0f);
            }
            View view5 = ((C1414705Yw) aUListenerS1S0100001_2.l0).b;
            if (view5 == null) {
                return;
            }
            view5.setScaleY(1.0f);
            return;
        }
        View view6 = ((C1414705Yw) aUListenerS1S0100001_2.l0).b;
        if (view6 != null) {
            view6.setScaleX(animatedFraction);
        }
        View view7 = ((C1414705Yw) aUListenerS1S0100001_2.l0).b;
        if (view7 == null) {
            return;
        }
        view7.setScaleY(animatedFraction);
    }

    public AUListenerS1S0100001_2(Object obj, float f, int i) {
        this.$t = i;
        this.l0 = obj;
        this.f1 = f;
    }
}
