package Y;

import X.C1FJ2;
import X.C1FJF;
import X.C1FJN;
import X.C2207811BMi;
import X.C2307841FFb;
import X.C2307911FFi;
import android.animation.ValueAnimator;
import android.graphics.Point;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.ui.AutoPlayLottieView;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import com.ss.android.ugc.aweme.shortvideo.widget.live.LiveAnimation;
import com.ss.android.ugc.aweme.specact.interactVideo.AlphaPlayerVideoEntrance;
import com.ss.android.ugc.aweme.specact.interactVideo.LottieViewEntrance;
import com.ss.android.ugc.aweme.specact.pendant.view.OptimizedLottieAnimationView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class AUListenerS235S0200000_50 implements ValueAnimator.AnimatorUpdateListener {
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
            case 2:
                onAnimationUpdate$2(this, valueAnimator);
                break;
            case 3:
                onAnimationUpdate$3(this, valueAnimator);
                break;
            case 4:
                onAnimationUpdate$4(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS235S0200000_50 aUListenerS235S0200000_50, ValueAnimator animation) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        C2307841FFb c2307841FFb = (C2307841FFb) aUListenerS235S0200000_50.l0;
        if (c2307841FFb.LJ) {
            View view = (View) aUListenerS235S0200000_50.l1;
            if (view != null) {
                view.setAlpha(fFloatValue);
                return;
            }
            return;
        }
        View viewLJJIL = c2307841FFb.LIZ.LJJIL();
        if (viewLJJIL != null) {
            viewLJJIL.setAlpha(fFloatValue);
        }
        ((C2307841FFb) aUListenerS235S0200000_50.l0).LIZ.LIZIZ(fFloatValue, C2307911FFi.LIZ);
    }

    public static final void onAnimationUpdate$2(AUListenerS235S0200000_50 aUListenerS235S0200000_50, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "<unused var>");
        Object animatedValue = ((ValueAnimator) aUListenerS235S0200000_50.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        LiveAnimation liveAnimation = (LiveAnimation) aUListenerS235S0200000_50.l1;
        liveAnimation.LJIIJJI.LJ = iIntValue / 10000;
        liveAnimation.LIZLLL.invoke();
        ((LiveAnimation) aUListenerS235S0200000_50.l1).LIZJ.invoke();
    }

    public static final void onAnimationUpdate$3(AUListenerS235S0200000_50 aUListenerS235S0200000_50, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = ((ValueAnimator) aUListenerS235S0200000_50.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type android.graphics.Point");
        Point point = (Point) animatedValue;
        OptimizedLottieAnimationView optimizedLottieAnimationView = ((LottieViewEntrance) aUListenerS235S0200000_50.l1).s;
        if (optimizedLottieAnimationView != null) {
            optimizedLottieAnimationView.setX(point.x);
            optimizedLottieAnimationView.setY(point.y);
        }
    }

    public static final void onAnimationUpdate$4(AUListenerS235S0200000_50 aUListenerS235S0200000_50, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = ((ValueAnimator) aUListenerS235S0200000_50.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type android.graphics.Point");
        Point point = (Point) animatedValue;
        FrameLayout frameLayout = ((AlphaPlayerVideoEntrance) aUListenerS235S0200000_50.l1).f12740t;
        if (frameLayout != null) {
            frameLayout.setX(point.x);
            frameLayout.setY(point.y);
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS235S0200000_50 aUListenerS235S0200000_50, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAnimationUpdate ");
        sb.append(((C1FJ2) aUListenerS235S0200000_50.l0).LJIILL);
        sb.append(" selected: ");
        sb.append(((C1FJF) aUListenerS235S0200000_50.l1).LIZJ);
        sb.append(", isDarkMode: ");
        sb.append(((C1FJF) aUListenerS235S0200000_50.l1).LIZIZ);
        sb.append(", ");
        sb.append(((C1FJF) aUListenerS235S0200000_50.l1).LIZ);
        String strRelease = StringBuilderCache.release(sb);
        if (!HpHomeLogPerformanceOptExp.LIZ()) {
            c2207811BMi.getClass();
            PLog.LJFF("HomeLottieView", strRelease);
        }
        AutoPlayLottieView autoPlayLottieView = ((C1FJ2) aUListenerS235S0200000_50.l0).LJ;
        AutoPlayLottieView autoPlayLottieView2 = null;
        if (autoPlayLottieView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lottieShowingView");
            autoPlayLottieView = null;
        }
        autoPlayLottieView.removeUpdateListener(aUListenerS235S0200000_50);
        if (!Intrinsics.areEqual((C1FJF) aUListenerS235S0200000_50.l1, ((C1FJ2) aUListenerS235S0200000_50.l0).LJIL)) {
            c2207811BMi.LIZLLL("HomeLottieView", "onAnimationUpdate lottieTask is not equals");
            return;
        }
        AutoPlayLottieView autoPlayLottieView3 = ((C1FJ2) aUListenerS235S0200000_50.l0).LJ;
        if (autoPlayLottieView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lottieShowingView");
            autoPlayLottieView3 = null;
        }
        autoPlayLottieView3.setAlpha(1.0f);
        AutoPlayLottieView autoPlayLottieView4 = ((C1FJ2) aUListenerS235S0200000_50.l0).LJ;
        if (autoPlayLottieView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lottieShowingView");
        } else {
            autoPlayLottieView2 = autoPlayLottieView4;
        }
        autoPlayLottieView2.setVisibility(0);
        C1FJN c1fjn = ((C1FJ2) aUListenerS235S0200000_50.l0).LJIILLIIL;
        if (c1fjn != null) {
            c1fjn.LJIIJ();
        }
        ((C1FJ2) aUListenerS235S0200000_50.l0).LIZ();
    }

    public AUListenerS235S0200000_50(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
