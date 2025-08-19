package Y;

import X.C1821620xOX;
import X.C1821650xOa;
import X.C1831950xfC;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.floating.XrFloatingWindow;
import com.ss.android.ugc.aweme.sticker.generic.view.gesture.StickerViewGestureLayout;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class AUListenerS220S0100000_36 implements ValueAnimator.AnimatorUpdateListener {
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
            case 7:
                onAnimationUpdate$7(this, valueAnimator);
                break;
            case 8:
                onAnimationUpdate$8(this, valueAnimator);
                break;
        }
    }

    public AUListenerS220S0100000_36(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$1(AUListenerS220S0100000_36 aUListenerS220S0100000_36, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((XrFloatingWindow) aUListenerS220S0100000_36.l0).LIZJ().setX(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$3(AUListenerS220S0100000_36 aUListenerS220S0100000_36, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((XrFloatingWindow) aUListenerS220S0100000_36.l0).LIZJ().setY(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$4(AUListenerS220S0100000_36 aUListenerS220S0100000_36, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ((C1821650xOa) aUListenerS220S0100000_36.l0).setAlpha(animation.getAnimatedFraction());
    }

    public static final void onAnimationUpdate$5(AUListenerS220S0100000_36 aUListenerS220S0100000_36, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ((C1821620xOX) aUListenerS220S0100000_36.l0).setAlpha(animation.getAnimatedFraction());
    }

    public static final void onAnimationUpdate$8(AUListenerS220S0100000_36 aUListenerS220S0100000_36, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        StickerViewGestureLayout stickerViewGestureLayout = (StickerViewGestureLayout) aUListenerS220S0100000_36.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        stickerViewGestureLayout.LIZ(((Float) animatedValue).floatValue(), false);
    }

    public static final void onAnimationUpdate$0(AUListenerS220S0100000_36 aUListenerS220S0100000_36, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        XrFloatingWindow xrFloatingWindow = (XrFloatingWindow) aUListenerS220S0100000_36.l0;
        WindowManager.LayoutParams layoutParams = xrFloatingWindow.LIZLLL;
        if (layoutParams != null) {
            layoutParams.x = (int) fFloatValue;
        }
        FrameLayout frameLayout = xrFloatingWindow.LJ;
        if (frameLayout != null && frameLayout.getParent() != null) {
            WindowManager windowManagerLIZLLL = ((XrFloatingWindow) aUListenerS220S0100000_36.l0).LIZLLL();
            XrFloatingWindow xrFloatingWindow2 = (XrFloatingWindow) aUListenerS220S0100000_36.l0;
            windowManagerLIZLLL.updateViewLayout(xrFloatingWindow2.LJ, xrFloatingWindow2.LIZLLL);
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS220S0100000_36 aUListenerS220S0100000_36, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        XrFloatingWindow xrFloatingWindow = (XrFloatingWindow) aUListenerS220S0100000_36.l0;
        WindowManager.LayoutParams layoutParams = xrFloatingWindow.LIZLLL;
        if (layoutParams != null) {
            layoutParams.y = (int) fFloatValue;
        }
        FrameLayout frameLayout = xrFloatingWindow.LJ;
        if (frameLayout != null && frameLayout.getParent() != null) {
            WindowManager windowManagerLIZLLL = ((XrFloatingWindow) aUListenerS220S0100000_36.l0).LIZLLL();
            XrFloatingWindow xrFloatingWindow2 = (XrFloatingWindow) aUListenerS220S0100000_36.l0;
            windowManagerLIZLLL.updateViewLayout(xrFloatingWindow2.LJ, xrFloatingWindow2.LIZLLL);
        }
    }

    public static final void onAnimationUpdate$7(AUListenerS220S0100000_36 aUListenerS220S0100000_36, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((C1831950xfC) aUListenerS220S0100000_36.l0).LIZIZ.setTranslationY(r0.LIZJ.getHeight() * (1 - fFloatValue));
        ((C1831950xfC) aUListenerS220S0100000_36.l0).LIZ.setBackgroundColor(((int) (77 * fFloatValue)) << 24);
    }

    public static final void onAnimationUpdate$6(AUListenerS220S0100000_36 aUListenerS220S0100000_36, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((C1831950xfC) aUListenerS220S0100000_36.l0).LJII.setAlpha(fFloatValue);
        ((C1831950xfC) aUListenerS220S0100000_36.l0).LJIIIIZZ.setAlpha(fFloatValue);
        C1831950xfC c1831950xfC = (C1831950xfC) aUListenerS220S0100000_36.l0;
        View view = c1831950xfC.LIZLLL;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.rightMargin = c1831950xfC.LJIILIIL + ((int) (c1831950xfC.LJIILJJIL * fFloatValue));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }
}
