package Y;

import X.C0N5J;
import X.C0N5K;
import X.C0N5L;
import X.C1635000sXX;
import X.C584150Mos;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.TrayContainerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes7.dex */
public class AUListenerS215S0200000_14 implements ValueAnimator.AnimatorUpdateListener {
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
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS215S0200000_14 aUListenerS215S0200000_14, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type android.graphics.PointF");
        PointF pointF = (PointF) animatedValue;
        ((View) aUListenerS215S0200000_14.l0).setX(pointF.x - (((View) aUListenerS215S0200000_14.l1).getMeasuredWidth() / 2));
        ((View) aUListenerS215S0200000_14.l0).setY(pointF.y - (((View) aUListenerS215S0200000_14.l1).getMeasuredHeight() / 2));
    }

    public static final void onAnimationUpdate$0(AUListenerS215S0200000_14 aUListenerS215S0200000_14, ValueAnimator it) {
        Integer num;
        TrayContainerView trayContainerView;
        boolean z;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            C1635000sXX c1635000sXX = (C1635000sXX) aUListenerS215S0200000_14.l0;
            Pair pair = (Pair) aUListenerS215S0200000_14.l1;
            int iIntValue = num.intValue();
            ViewGroup viewGroup = c1635000sXX.LIZIZ;
            if ((viewGroup instanceof TrayContainerView) && (trayContainerView = (TrayContainerView) viewGroup) != null) {
                float f = iIntValue;
                if (((Number) pair.getSecond()).intValue() > f) {
                    z = true;
                } else {
                    z = false;
                }
                boolean z2 = c1635000sXX.LJ;
                trayContainerView.b = f;
                trayContainerView.a = z;
                trayContainerView.c = z2;
                trayContainerView.invalidate();
            }
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS215S0200000_14 aUListenerS215S0200000_14, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ViewGroup viewGroup = (ViewGroup) aUListenerS215S0200000_14.l0;
        viewGroup.setPadding(viewGroup.getPaddingLeft(), ((ViewGroup) aUListenerS215S0200000_14.l0).getPaddingTop() - (iIntValue - ((C584150Mos) aUListenerS215S0200000_14.l1).LIZLLL), ((ViewGroup) aUListenerS215S0200000_14.l0).getPaddingRight(), ((ViewGroup) aUListenerS215S0200000_14.l0).getPaddingBottom());
        C584150Mos c584150Mos = (C584150Mos) aUListenerS215S0200000_14.l1;
        c584150Mos.LIZLLL = iIntValue;
        View view = c584150Mos.LIZIZ;
        if (view != null) {
            view.setAlpha(RangesKt___RangesKt.coerceAtLeast(1 - ((iIntValue * 1.5f) / c584150Mos.LIZJ), 0.0f));
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS215S0200000_14 aUListenerS215S0200000_14, ValueAnimator animation) {
        Integer numValueOf;
        C0N5L c0n5l;
        C0N5L c0n5l2;
        Intrinsics.checkNotNullParameter(animation, "animation");
        try {
            Object animatedValue = animation.getAnimatedValue();
            LottieComposition composition = ((LottieAnimationView) aUListenerS215S0200000_14.l0).getComposition();
            C0N5K c0n5k = ((C0N5J) aUListenerS215S0200000_14.l1).f;
            Integer numValueOf2 = null;
            if (c0n5k != null && (c0n5l2 = c0n5k.LJFF) != null) {
                numValueOf = Integer.valueOf(c0n5l2.LIZIZ);
            } else {
                numValueOf = null;
            }
            C0N5K c0n5k2 = ((C0N5J) aUListenerS215S0200000_14.l1).f;
            if (c0n5k2 != null && (c0n5l = c0n5k2.LJFF) != null) {
                numValueOf2 = Integer.valueOf(c0n5l.LIZJ);
            }
            if (composition != null && (animatedValue instanceof Float) && numValueOf != null && numValueOf.intValue() >= 0 && numValueOf2 != null && numValueOf2.intValue() > 0) {
                int iFloatValue = (int) (((Number) animatedValue).floatValue() * composition.getDurationFrames());
                if (iFloatValue != 1 && iFloatValue != numValueOf2.intValue()) {
                    if (iFloatValue == numValueOf.intValue()) {
                        ((C0N5J) aUListenerS215S0200000_14.l1).c.setVisibility(0);
                        return;
                    }
                    return;
                }
                ((C0N5J) aUListenerS215S0200000_14.l1).c.setVisibility(8);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.hea1.cha1.ite3.BigCardTitleView$lottieView$1$2", "onAnimationUpdate", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
    }

    public AUListenerS215S0200000_14(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
