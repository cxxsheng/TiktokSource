package Y;

import X.C1313280kAd;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class AUListenerS0S0100003_28 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public float f1;
    public float f2;
    public float f3;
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

    public static final void onAnimationUpdate$0(AUListenerS0S0100003_28 aUListenerS0S0100003_28, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = ((C1313280kAd) aUListenerS0S0100003_28.l0).LIZJ;
        if (view != null) {
            view.setTranslationY(aUListenerS0S0100003_28.f1 * fFloatValue);
        }
        View view2 = ((C1313280kAd) aUListenerS0S0100003_28.l0).LJFF;
        if (view2 != null) {
            view2.setTranslationY(aUListenerS0S0100003_28.f2 * fFloatValue);
        }
        View view3 = ((C1313280kAd) aUListenerS0S0100003_28.l0).LJFF;
        if (view3 != null) {
            view3.setAlpha(1 - (2 * fFloatValue));
        }
        View view4 = ((C1313280kAd) aUListenerS0S0100003_28.l0).LJ;
        if (view4 != null) {
            view4.setTranslationY(aUListenerS0S0100003_28.f3 * fFloatValue);
        }
        View view5 = ((C1313280kAd) aUListenerS0S0100003_28.l0).LJ;
        if (view5 != null) {
            view5.setAlpha(1 - (2 * fFloatValue));
        }
        List<View> list = ((C1313280kAd) aUListenerS0S0100003_28.l0).LJI;
        if (list != null) {
            float f = aUListenerS0S0100003_28.f3;
            for (View view6 : list) {
                if (view6 != null) {
                    view6.setAlpha(1 - (2 * fFloatValue));
                    view6.setTranslationY(f * fFloatValue);
                }
            }
        }
        View view7 = ((C1313280kAd) aUListenerS0S0100003_28.l0).LIZLLL;
        if (view7 != null) {
            view7.setTranslationY(aUListenerS0S0100003_28.f3 * fFloatValue);
        }
        View view8 = ((C1313280kAd) aUListenerS0S0100003_28.l0).LIZLLL;
        if (view8 != null) {
            view8.setAlpha(1 - (2 * fFloatValue));
        }
        View view9 = ((C1313280kAd) aUListenerS0S0100003_28.l0).LIZIZ;
        if (view9 != null) {
            view9.setAlpha((fFloatValue * 2) - 1);
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS0S0100003_28 aUListenerS0S0100003_28, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = ((C1313280kAd) aUListenerS0S0100003_28.l0).LIZJ;
        if (view != null) {
            view.setTranslationY(aUListenerS0S0100003_28.f1 * fFloatValue);
        }
        View view2 = ((C1313280kAd) aUListenerS0S0100003_28.l0).LJFF;
        if (view2 != null) {
            view2.setTranslationY(aUListenerS0S0100003_28.f2 * fFloatValue);
        }
        View view3 = ((C1313280kAd) aUListenerS0S0100003_28.l0).LJFF;
        if (view3 != null) {
            view3.setAlpha(1 - (2 * fFloatValue));
        }
        View view4 = ((C1313280kAd) aUListenerS0S0100003_28.l0).LJ;
        if (view4 != null) {
            view4.setTranslationY(aUListenerS0S0100003_28.f3 * fFloatValue);
        }
        View view5 = ((C1313280kAd) aUListenerS0S0100003_28.l0).LJ;
        if (view5 != null) {
            view5.setAlpha(1 - (2 * fFloatValue));
        }
        View view6 = ((C1313280kAd) aUListenerS0S0100003_28.l0).LIZLLL;
        if (view6 != null) {
            view6.setTranslationY(aUListenerS0S0100003_28.f3 * fFloatValue);
        }
        View view7 = ((C1313280kAd) aUListenerS0S0100003_28.l0).LIZLLL;
        if (view7 != null) {
            view7.setAlpha(1 - (2 * fFloatValue));
        }
        List<View> list = ((C1313280kAd) aUListenerS0S0100003_28.l0).LJI;
        if (list != null) {
            float f = aUListenerS0S0100003_28.f3;
            for (View view8 : list) {
                if (view8 != null) {
                    view8.setAlpha(1 - (2 * fFloatValue));
                    view8.setTranslationY(f * fFloatValue);
                }
            }
        }
        View view9 = ((C1313280kAd) aUListenerS0S0100003_28.l0).LIZIZ;
        if (view9 != null) {
            view9.setAlpha((fFloatValue * 2) - 1);
        }
    }

    public AUListenerS0S0100003_28(C1313280kAd c1313280kAd, float f, float f2, float f3, int i) {
        this.$t = i;
        this.l0 = c1313280kAd;
        this.f1 = f;
        this.f2 = f2;
        this.f3 = f3;
    }
}
