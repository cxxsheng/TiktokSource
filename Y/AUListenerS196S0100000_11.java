package Y;

import X.C0JK8;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.minigame.merge.miniapp.livecast.view.CastFloatMessageDialog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class AUListenerS196S0100000_11 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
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

    public AUListenerS196S0100000_11(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$1(AUListenerS196S0100000_11 aUListenerS196S0100000_11, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = ((C0JK8) aUListenerS196S0100000_11.l0).i;
        if (view != null) {
            view.setTranslationX(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS196S0100000_11 aUListenerS196S0100000_11, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        CastFloatMessageDialog castFloatMessageDialog = (CastFloatMessageDialog) aUListenerS196S0100000_11.l0;
        float f = castFloatMessageDialog.messageFoldWidth + ((castFloatMessageDialog.messageAreaWidth - r1) * fFloatValue);
        float f2 = castFloatMessageDialog.messageAreaHeight * fFloatValue;
        FrameLayout frameLayout = castFloatMessageDialog.detailContainer;
        TextView textView = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailContainer");
            frameLayout = null;
        }
        FrameLayout frameLayout2 = ((CastFloatMessageDialog) aUListenerS196S0100000_11.l0).detailContainer;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailContainer");
            frameLayout2 = null;
        }
        ViewGroup.LayoutParams layoutParams = frameLayout2.getLayoutParams();
        layoutParams.width = (int) f;
        layoutParams.height = (int) f2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
        TextView textView2 = ((CastFloatMessageDialog) aUListenerS196S0100000_11.l0).castTipsTV;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("castTipsTV");
        } else {
            textView = textView2;
        }
        textView.setPadding(0, 0, (int) (((CastFloatMessageDialog) aUListenerS196S0100000_11.l0).animPaddingEnd * (1 - fFloatValue)), 0);
    }
}
