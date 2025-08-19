package Y;

import X.C1181130gjU;
import X.C1204760hLb;
import X.InterfaceC1204840hLj;
import X.RunnableC839760WqB;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.search.common.view.ECAISearchEditView;
import com.ss.android.ugc.aweme.search.filter.good.GoodFilterBoardDialog;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public class AUListenerS26S0101000_26 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public int i1;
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
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS26S0101000_26 aUListenerS26S0101000_26, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            float fFloatValue = aUListenerS26S0101000_26.i1 * f.floatValue();
            LinearLayout linearLayout = ((GoodFilterBoardDialog) aUListenerS26S0101000_26.l0).clContainer;
            if (linearLayout != null) {
                linearLayout.setTranslationY(fFloatValue);
            }
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS26S0101000_26 aUListenerS26S0101000_26, ValueAnimator it) {
        int width;
        int height;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f = aUListenerS26S0101000_26.i1;
        float f2 = f - (fFloatValue * f);
        SmartImageView smartImageView = ((ECAISearchEditView) aUListenerS26S0101000_26.l0).H;
        if (smartImageView != null) {
            IndicatorExternalsKt.LIZ(smartImageView, (int) f2);
        }
        ECAISearchEditView eCAISearchEditView = (ECAISearchEditView) aUListenerS26S0101000_26.l0;
        SmartImageView smartImageView2 = eCAISearchEditView.H;
        if (smartImageView2 != null) {
            ImageInfo imageInfo = eCAISearchEditView.S;
            if (imageInfo != null) {
                width = imageInfo.getWidth();
            } else {
                width = 237;
            }
            ImageInfo imageInfo2 = ((ECAISearchEditView) aUListenerS26S0101000_26.l0).S;
            if (imageInfo2 != null) {
                height = imageInfo2.getHeight();
            } else {
                height = 24;
            }
            TimonTransmit.android_view_View_post(smartImageView2, new RunnableC839760WqB(smartImageView2, height, width, (int) f2));
            return;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    public static final void onAnimationUpdate$2(AUListenerS26S0101000_26 aUListenerS26S0101000_26, ValueAnimator it) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        View view = ((C1204760hLb) aUListenerS26S0101000_26.l0).LIZJ;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.bottomMargin = iIntValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
            }
        }
        String str = ((C1204760hLb) aUListenerS26S0101000_26.l0).LJIIIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handlePanelSwitchAnimator animatedValue ");
        sb.append(iIntValue);
        C1181130gjU.LIZJ(str, StringBuilderCache.release(sb));
        ((C1204760hLb) aUListenerS26S0101000_26.l0).getClass();
        if (aUListenerS26S0101000_26.i1 != -1) {
            if (Intrinsics.areEqual(((C1204760hLb) aUListenerS26S0101000_26.l0).LJIILJJIL, Boolean.TRUE)) {
                InterfaceC1204840hLj interfaceC1204840hLj = ((C1204760hLb) aUListenerS26S0101000_26.l0).LIZ;
                if (interfaceC1204840hLj != null) {
                    interfaceC1204840hLj.LIZIZ();
                    return;
                }
                return;
            }
            InterfaceC1204840hLj interfaceC1204840hLj2 = ((C1204760hLb) aUListenerS26S0101000_26.l0).LIZ;
            if (interfaceC1204840hLj2 == null) {
                return;
            }
            interfaceC1204840hLj2.LIZIZ();
        }
    }

    public AUListenerS26S0101000_26(int i, Object obj, int i2) {
        this.$t = i2;
        this.i1 = i;
        this.l0 = obj;
    }

    public AUListenerS26S0101000_26(C1204760hLb c1204760hLb, int i, int i2, int i3) {
        this.$t = i3;
        this.l0 = c1204760hLb;
        this.i1 = i2;
    }
}
