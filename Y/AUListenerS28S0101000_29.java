package Y;

import X.C1391310mCU;
import X.RunnableC1394510mHe;
import android.animation.ValueAnimator;
import android.os.Build;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.ss.android.ugc.aweme.commercialize.lynx.AbsLynxAdButtonViewComponent;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.InfiniStickerPanelScene;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.StickerPanelScene;
import com.ss.android.ugc.gamora.editor.sticker.panel.EditStickerPanelScene;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class AUListenerS28S0101000_29 implements ValueAnimator.AnimatorUpdateListener {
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
            case 9:
                onAnimationUpdate$9(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS28S0101000_29 aUListenerS28S0101000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        int i = aUListenerS28S0101000_29.i1;
        LinearLayout linearLayoutLLJJJ = ((StickerPanelScene) aUListenerS28S0101000_29.l0).LLJJJ();
        if (linearLayoutLLJJJ != null) {
            linearLayoutLLJJJ.setTranslationY(i * animatedFraction);
        }
    }

    public static final void onAnimationUpdate$5(AUListenerS28S0101000_29 aUListenerS28S0101000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        int i = aUListenerS28S0101000_29.i1;
        LinearLayout linearLayoutLLJJJ = ((InfiniStickerPanelScene) aUListenerS28S0101000_29.l0).LLJJJ();
        if (linearLayoutLLJJJ != null) {
            linearLayoutLLJJJ.setTranslationY(i * animatedFraction);
        }
    }

    public static final void onAnimationUpdate$6(AUListenerS28S0101000_29 aUListenerS28S0101000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        int i = aUListenerS28S0101000_29.i1;
        LinearLayout linearLayoutLLJJJ = ((EditStickerPanelScene) aUListenerS28S0101000_29.l0).LLJJJ();
        if (linearLayoutLLJJJ != null) {
            linearLayoutLLJJJ.setTranslationY(i * animatedFraction);
        }
    }

    public static final void onAnimationUpdate$8(AUListenerS28S0101000_29 aUListenerS28S0101000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((C1391310mCU) aUListenerS28S0101000_29.l0).LJ(it.getAnimatedFraction(), 0, aUListenerS28S0101000_29.i1);
    }

    public static final void onAnimationUpdate$9(AUListenerS28S0101000_29 aUListenerS28S0101000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((C1391310mCU) aUListenerS28S0101000_29.l0).LIZLLL(it.getAnimatedFraction(), 0, aUListenerS28S0101000_29.i1);
    }

    public static final void onAnimationUpdate$1(AUListenerS28S0101000_29 aUListenerS28S0101000_29, ValueAnimator valueAnimator) {
        ((RunnableC1394510mHe) aUListenerS28S0101000_29.l0).b.LIZ.LIZLLL(valueAnimator.getAnimatedFraction(), 0, aUListenerS28S0101000_29.i1);
        ((RunnableC1394510mHe) aUListenerS28S0101000_29.l0).b.LIZLLL(valueAnimator.getAnimatedFraction(), 0, aUListenerS28S0101000_29.i1);
        ((RunnableC1394510mHe) aUListenerS28S0101000_29.l0).a.LIZLLL(valueAnimator.getAnimatedFraction(), 0, aUListenerS28S0101000_29.i1);
    }

    public static final void onAnimationUpdate$2(AUListenerS28S0101000_29 aUListenerS28S0101000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        int i = aUListenerS28S0101000_29.i1;
        LinearLayout linearLayoutLLJJJ = ((InfiniStickerPanelScene) aUListenerS28S0101000_29.l0).LLJJJ();
        if (linearLayoutLLJJJ != null) {
            linearLayoutLLJJJ.setTranslationY(i + ((-i) * animatedFraction));
        }
        LinearLayout linearLayoutLLJJJ2 = ((InfiniStickerPanelScene) aUListenerS28S0101000_29.l0).LLJJJ();
        if (linearLayoutLLJJJ2 != null) {
            linearLayoutLLJJJ2.setAlpha(animatedFraction);
        }
    }

    public static final void onAnimationUpdate$4(AUListenerS28S0101000_29 aUListenerS28S0101000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        int i = aUListenerS28S0101000_29.i1;
        LinearLayout linearLayoutLLJJJ = ((StickerPanelScene) aUListenerS28S0101000_29.l0).LLJJJ();
        if (linearLayoutLLJJJ != null) {
            linearLayoutLLJJJ.setTranslationY(i + ((-i) * animatedFraction));
        }
        LinearLayout linearLayoutLLJJJ2 = ((StickerPanelScene) aUListenerS28S0101000_29.l0).LLJJJ();
        if (linearLayoutLLJJJ2 != null) {
            linearLayoutLLJJJ2.setAlpha(animatedFraction);
        }
    }

    public static final void onAnimationUpdate$7(AUListenerS28S0101000_29 aUListenerS28S0101000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        int i = aUListenerS28S0101000_29.i1;
        LinearLayout linearLayoutLLJJJ = ((EditStickerPanelScene) aUListenerS28S0101000_29.l0).LLJJJ();
        if (linearLayoutLLJJJ != null) {
            linearLayoutLLJJJ.setTranslationY(i + ((-i) * animatedFraction));
        }
        LinearLayout linearLayoutLLJJJ2 = ((EditStickerPanelScene) aUListenerS28S0101000_29.l0).LLJJJ();
        if (linearLayoutLLJJJ2 != null) {
            linearLayoutLLJJJ2.setAlpha(animatedFraction);
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS28S0101000_29 aUListenerS28S0101000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        AbsLynxAdButtonViewComponent absLynxAdButtonViewComponent = (AbsLynxAdButtonViewComponent) aUListenerS28S0101000_29.l0;
        FrameLayout frameLayoutLJJLJ = absLynxAdButtonViewComponent.LJJLJ();
        float f = iIntValue / ((AbsLynxAdButtonViewComponent) aUListenerS28S0101000_29.l0).G;
        absLynxAdButtonViewComponent.getClass();
        if (Build.VERSION.SDK_INT >= 28) {
            if (f <= Float.MAX_VALUE && frameLayoutLJJLJ != null) {
                frameLayoutLJJLJ.setScaleY(f);
            }
        } else if (frameLayoutLJJLJ != null) {
            frameLayoutLJJLJ.setScaleY(f);
        }
        ((AbsLynxAdButtonViewComponent) aUListenerS28S0101000_29.l0).LJLLI();
        ((AbsLynxAdButtonViewComponent) aUListenerS28S0101000_29.l0).LJJLJ().setAlpha((iIntValue - r3) / (((AbsLynxAdButtonViewComponent) aUListenerS28S0101000_29.l0).G - aUListenerS28S0101000_29.i1));
        if (Intrinsics.areEqual(((AbsLynxAdButtonViewComponent) aUListenerS28S0101000_29.l0).P0, "full_screen_container")) {
            ((AbsLynxAdButtonViewComponent) aUListenerS28S0101000_29.l0).LJJLJ().requestLayout();
        }
    }

    public AUListenerS28S0101000_29(int i, Object obj, int i2) {
        this.$t = i2;
        this.i1 = i;
        this.l0 = obj;
    }
}
