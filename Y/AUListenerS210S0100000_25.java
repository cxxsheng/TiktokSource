package Y;

import X.C1129560fOJ;
import X.C1131520fRT;
import X.C1134490fWG;
import X.C1135110fXG;
import X.C1135250fXU;
import X.C1136810fa0;
import X.C1142260fin;
import X.C1FPK;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.luckybird.pendant.core.view.MainPendantView;
import com.ss.android.ugc.pendant_base.normalize.block.NormalizedLottieGuideBlock;
import com.ss.android.ugc.pendant_base.view.block.ScheduleExtendBlock;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class AUListenerS210S0100000_25 implements ValueAnimator.AnimatorUpdateListener {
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
            case 9:
                onAnimationUpdate$9(this, valueAnimator);
                break;
            case 10:
                onAnimationUpdate$10(this, valueAnimator);
                break;
            case 11:
                onAnimationUpdate$11(this, valueAnimator);
                break;
            case 12:
                onAnimationUpdate$12(this, valueAnimator);
                break;
            case 13:
                onAnimationUpdate$13(this, valueAnimator);
                break;
            case 14:
                onAnimationUpdate$14(this, valueAnimator);
                break;
            case 15:
                onAnimationUpdate$15(this, valueAnimator);
                break;
            case 16:
                onAnimationUpdate$16(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onAnimationUpdate$17(this, valueAnimator);
                break;
            case 18:
                onAnimationUpdate$18(this, valueAnimator);
                break;
            case 19:
                onAnimationUpdate$19(this, valueAnimator);
                break;
            case 20:
                onAnimationUpdate$20(this, valueAnimator);
                break;
            case 21:
                onAnimationUpdate$21(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onAnimationUpdate$22(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onAnimationUpdate$23(this, valueAnimator);
                break;
            case 24:
                onAnimationUpdate$24(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onAnimationUpdate$25(this, valueAnimator);
                break;
            case 26:
                onAnimationUpdate$26(this, valueAnimator);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onAnimationUpdate$27(this, valueAnimator);
                break;
            case 28:
                onAnimationUpdate$28(this, valueAnimator);
                break;
            case 29:
                onAnimationUpdate$29(this, valueAnimator);
                break;
            case 30:
                onAnimationUpdate$30(this, valueAnimator);
                break;
            case 31:
                onAnimationUpdate$31(this, valueAnimator);
                break;
            case 32:
                onAnimationUpdate$32(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onAnimationUpdate$33(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                onAnimationUpdate$34(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                onAnimationUpdate$35(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                onAnimationUpdate$36(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                onAnimationUpdate$37(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                onAnimationUpdate$38(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                onAnimationUpdate$39(this, valueAnimator);
                break;
            case 40:
                onAnimationUpdate$40(this, valueAnimator);
                break;
        }
    }

    public AUListenerS210S0100000_25(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$0(AUListenerS210S0100000_25 aUListenerS210S0100000_25, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        LinearLayout linearLayout = ((C1135110fXG) aUListenerS210S0100000_25.l0).e;
        if (linearLayout != null) {
            Object animatedValue = v.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            linearLayout.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS210S0100000_25 aUListenerS210S0100000_25, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        LinearLayout linearLayout = ((C1135110fXG) aUListenerS210S0100000_25.l0).e;
        if (linearLayout != null) {
            Object animatedValue = v.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            linearLayout.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$10(AUListenerS210S0100000_25 aUListenerS210S0100000_25, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = ((C1142260fin) aUListenerS210S0100000_25.l0).LJIILJJIL;
        if (view != null) {
            view.setTranslationY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$11(AUListenerS210S0100000_25 aUListenerS210S0100000_25, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        TextView textView = ((C1142260fin) aUListenerS210S0100000_25.l0).LJIILL;
        if (textView != null) {
            Object animatedValue = value.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            textView.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$16(AUListenerS210S0100000_25 aUListenerS210S0100000_25, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        View view = ((C1142260fin) aUListenerS210S0100000_25.l0).LJI;
        if (view != null) {
            Object animatedValue = value.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$18(AUListenerS210S0100000_25 aUListenerS210S0100000_25, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        View view = ((C1142260fin) aUListenerS210S0100000_25.l0).LJFF;
        if (view != null) {
            Object animatedValue = value.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS210S0100000_25 aUListenerS210S0100000_25, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C1FPK c1fpk = (C1FPK) aUListenerS210S0100000_25.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        c1fpk.setX(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$20(AUListenerS210S0100000_25 aUListenerS210S0100000_25, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        View view = ((C1142260fin) aUListenerS210S0100000_25.l0).LIZLLL;
        if (view != null) {
            Object animatedValue = value.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$23(AUListenerS210S0100000_25 aUListenerS210S0100000_25, ValueAnimator v) {
        boolean z;
        Intrinsics.checkNotNullParameter(v, "v");
        MainPendantView mainPendantView = (MainPendantView) aUListenerS210S0100000_25.l0;
        if (v.getAnimatedFraction() == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        mainPendantView.V0 = !z;
    }

    public static final void onAnimationUpdate$27(AUListenerS210S0100000_25 aUListenerS210S0100000_25, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        View view = ((NormalizedLottieGuideBlock) aUListenerS210S0100000_25.l0).c;
        if (view != null) {
            Object animatedValue = v.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS210S0100000_25 aUListenerS210S0100000_25, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        View view = ((C1142260fin) aUListenerS210S0100000_25.l0).LJII;
        if (view != null) {
            Object animatedValue = value.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$30(AUListenerS210S0100000_25 aUListenerS210S0100000_25, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        View view = ((NormalizedLottieGuideBlock) aUListenerS210S0100000_25.l0).c;
        if (view != null) {
            Object animatedValue = v.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$36(AUListenerS210S0100000_25 aUListenerS210S0100000_25, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        TextView textView = ((C1131520fRT) aUListenerS210S0100000_25.l0).e;
        if (textView != null) {
            textView.setText(it.getAnimatedValue().toString());
        }
    }

    public static final void onAnimationUpdate$39(AUListenerS210S0100000_25 aUListenerS210S0100000_25, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        View view = ((C1135250fXU) aUListenerS210S0100000_25.l0).c;
        if (view != null) {
            Object animatedValue = v.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$40(AUListenerS210S0100000_25 aUListenerS210S0100000_25, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        View view = ((C1135250fXU) aUListenerS210S0100000_25.l0).c;
        if (view != null) {
            Object animatedValue = v.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$5(AUListenerS210S0100000_25 aUListenerS210S0100000_25, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = ((C1142260fin) aUListenerS210S0100000_25.l0).LJII;
        if (view != null) {
            view.setTranslationY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$7(AUListenerS210S0100000_25 aUListenerS210S0100000_25, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = ((C1142260fin) aUListenerS210S0100000_25.l0).LJIILIIL;
        if (view != null) {
            view.setTranslationY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$8(AUListenerS210S0100000_25 aUListenerS210S0100000_25, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = ((C1142260fin) aUListenerS210S0100000_25.l0).LJIILJJIL;
        if (view != null) {
            view.setTranslationY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$9(AUListenerS210S0100000_25 aUListenerS210S0100000_25, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = ((C1142260fin) aUListenerS210S0100000_25.l0).LJIILJJIL;
        if (view != null) {
            view.setTranslationY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$12(AUListenerS210S0100000_25 aUListenerS210S0100000_25, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        TextView textView = ((C1142260fin) aUListenerS210S0100000_25.l0).LJIILL;
        if (textView != null) {
            textView.setScaleX(fFloatValue);
        }
        TextView textView2 = ((C1142260fin) aUListenerS210S0100000_25.l0).LJIILL;
        if (textView2 != null) {
            textView2.setScaleY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$13(AUListenerS210S0100000_25 aUListenerS210S0100000_25, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        TextView textView = ((C1142260fin) aUListenerS210S0100000_25.l0).LJIILL;
        if (textView != null) {
            textView.setScaleX(fFloatValue);
        }
        TextView textView2 = ((C1142260fin) aUListenerS210S0100000_25.l0).LJIILL;
        if (textView2 != null) {
            textView2.setScaleY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$14(AUListenerS210S0100000_25 aUListenerS210S0100000_25, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        TextView textView = ((C1142260fin) aUListenerS210S0100000_25.l0).LJIILL;
        if (textView != null) {
            textView.setScaleX(fFloatValue);
        }
        TextView textView2 = ((C1142260fin) aUListenerS210S0100000_25.l0).LJIILL;
        if (textView2 != null) {
            textView2.setScaleY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$15(AUListenerS210S0100000_25 aUListenerS210S0100000_25, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        TextView textView = ((C1142260fin) aUListenerS210S0100000_25.l0).LJIILL;
        if (textView != null) {
            textView.setScaleX(fFloatValue);
        }
        TextView textView2 = ((C1142260fin) aUListenerS210S0100000_25.l0).LJIILL;
        if (textView2 != null) {
            textView2.setScaleY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$17(AUListenerS210S0100000_25 aUListenerS210S0100000_25, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = ((C1142260fin) aUListenerS210S0100000_25.l0).LJI;
        if (view != null) {
            view.setScaleX(fFloatValue);
        }
        View view2 = ((C1142260fin) aUListenerS210S0100000_25.l0).LJI;
        if (view2 != null) {
            view2.setScaleY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$19(AUListenerS210S0100000_25 aUListenerS210S0100000_25, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = ((C1142260fin) aUListenerS210S0100000_25.l0).LJFF;
        if (view != null) {
            view.setScaleX(fFloatValue);
        }
        View view2 = ((C1142260fin) aUListenerS210S0100000_25.l0).LJFF;
        if (view2 != null) {
            view2.setScaleY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$21(AUListenerS210S0100000_25 aUListenerS210S0100000_25, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = ((C1142260fin) aUListenerS210S0100000_25.l0).LJ;
        if (view != null) {
            view.setScaleX(fFloatValue);
        }
        View view2 = ((C1142260fin) aUListenerS210S0100000_25.l0).LJ;
        if (view2 != null) {
            view2.setScaleY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$22(AUListenerS210S0100000_25 aUListenerS210S0100000_25, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = ((C1142260fin) aUListenerS210S0100000_25.l0).LJ;
        if (view != null) {
            view.setScaleX(fFloatValue);
        }
        View view2 = ((C1142260fin) aUListenerS210S0100000_25.l0).LJ;
        if (view2 != null) {
            view2.setScaleY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$24(AUListenerS210S0100000_25 aUListenerS210S0100000_25, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        RemoteImageView remoteImageView = ((C1136810fa0) aUListenerS210S0100000_25.l0).c;
        if (remoteImageView != null) {
            remoteImageView.setScaleX(fFloatValue);
        }
        RemoteImageView remoteImageView2 = ((C1136810fa0) aUListenerS210S0100000_25.l0).c;
        if (remoteImageView2 != null) {
            remoteImageView2.setScaleY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$25(AUListenerS210S0100000_25 aUListenerS210S0100000_25, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        RemoteImageView remoteImageView = ((C1136810fa0) aUListenerS210S0100000_25.l0).c;
        if (remoteImageView != null) {
            remoteImageView.setScaleX(fFloatValue);
        }
        RemoteImageView remoteImageView2 = ((C1136810fa0) aUListenerS210S0100000_25.l0).c;
        if (remoteImageView2 != null) {
            remoteImageView2.setScaleY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$26(AUListenerS210S0100000_25 aUListenerS210S0100000_25, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = ((C1136810fa0) aUListenerS210S0100000_25.l0).d;
        if (view != null) {
            view.setScaleX(fFloatValue);
        }
        View view2 = ((C1136810fa0) aUListenerS210S0100000_25.l0).d;
        if (view2 != null) {
            view2.setScaleY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$28(AUListenerS210S0100000_25 aUListenerS210S0100000_25, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = ((NormalizedLottieGuideBlock) aUListenerS210S0100000_25.l0).c;
        if (view != null) {
            view.setScaleX(fFloatValue);
        }
        View view2 = ((NormalizedLottieGuideBlock) aUListenerS210S0100000_25.l0).c;
        if (view2 != null) {
            view2.setScaleY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$29(AUListenerS210S0100000_25 aUListenerS210S0100000_25, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = ((NormalizedLottieGuideBlock) aUListenerS210S0100000_25.l0).c;
        if (view != null) {
            view.setScaleX(fFloatValue);
        }
        View view2 = ((NormalizedLottieGuideBlock) aUListenerS210S0100000_25.l0).c;
        if (view2 != null) {
            view2.setScaleY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$31(AUListenerS210S0100000_25 aUListenerS210S0100000_25, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = ((NormalizedLottieGuideBlock) aUListenerS210S0100000_25.l0).c;
        if (view != null) {
            view.setScaleX(fFloatValue);
        }
        View view2 = ((NormalizedLottieGuideBlock) aUListenerS210S0100000_25.l0).c;
        if (view2 != null) {
            view2.setScaleY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$32(AUListenerS210S0100000_25 aUListenerS210S0100000_25, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = ((C1129560fOJ) aUListenerS210S0100000_25.l0).LIZ;
        if (view != null) {
            view.setScaleX(fFloatValue);
        }
        View view2 = ((C1129560fOJ) aUListenerS210S0100000_25.l0).LIZ;
        if (view2 != null) {
            view2.setScaleY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$33(AUListenerS210S0100000_25 aUListenerS210S0100000_25, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = ((C1129560fOJ) aUListenerS210S0100000_25.l0).LIZ;
        if (view != null) {
            view.setScaleX(fFloatValue);
        }
        View view2 = ((C1129560fOJ) aUListenerS210S0100000_25.l0).LIZ;
        if (view2 != null) {
            view2.setScaleY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$34(AUListenerS210S0100000_25 aUListenerS210S0100000_25, ValueAnimator animation) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(animation, "animation");
        View viewLJJLJ = ((ScheduleExtendBlock) aUListenerS210S0100000_25.l0).LJJLJ();
        if (viewLJJLJ != null && (layoutParams = viewLJJLJ.getLayoutParams()) != null) {
            Object animatedValue = animation.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.width = ((Integer) animatedValue).intValue();
        }
        View viewLJJLJ2 = ((ScheduleExtendBlock) aUListenerS210S0100000_25.l0).LJJLJ();
        if (viewLJJLJ2 != null) {
            viewLJJLJ2.requestLayout();
        }
    }

    public static final void onAnimationUpdate$35(AUListenerS210S0100000_25 aUListenerS210S0100000_25, ValueAnimator animation) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(animation, "animation");
        View viewLJJLJ = ((ScheduleExtendBlock) aUListenerS210S0100000_25.l0).LJJLJ();
        if (viewLJJLJ != null && (layoutParams = viewLJJLJ.getLayoutParams()) != null) {
            Object animatedValue = animation.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.width = ((Integer) animatedValue).intValue();
        }
        View viewLJJLJ2 = ((ScheduleExtendBlock) aUListenerS210S0100000_25.l0).LJJLJ();
        if (viewLJJLJ2 != null) {
            viewLJJLJ2.requestLayout();
        }
    }

    public static final void onAnimationUpdate$38(AUListenerS210S0100000_25 aUListenerS210S0100000_25, ValueAnimator animation) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        View view = ((C1134490fWG) aUListenerS210S0100000_25.l0).e;
        if (view != null && (layoutParams2 = view.getLayoutParams()) != null) {
            layoutParams2.width = iIntValue;
        }
        ImageView imageView = ((C1134490fWG) aUListenerS210S0100000_25.l0).g;
        if (imageView != null && (layoutParams = imageView.getLayoutParams()) != null) {
            layoutParams.width = iIntValue;
        }
        View view2 = ((C1134490fWG) aUListenerS210S0100000_25.l0).e;
        if (view2 != null) {
            view2.requestLayout();
        }
    }

    public static final void onAnimationUpdate$4(AUListenerS210S0100000_25 aUListenerS210S0100000_25, ValueAnimator v) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(v, "v");
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        View view = ((C1142260fin) aUListenerS210S0100000_25.l0).LJII;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            layoutParams.height = iIntValue;
        }
    }

    public static final void onAnimationUpdate$37(AUListenerS210S0100000_25 aUListenerS210S0100000_25, ValueAnimator it) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(it, "it");
        AppCompatTextView appCompatTextView = ((C1134490fWG) aUListenerS210S0100000_25.l0).d;
        if (appCompatTextView != null) {
            appCompatTextView.setText(it.getAnimatedValue().toString());
        }
        ((C1134490fWG) aUListenerS210S0100000_25.l0).LIZJ();
        View view = ((C1134490fWG) aUListenerS210S0100000_25.l0).e;
        if (view != null && (layoutParams2 = view.getLayoutParams()) != null) {
            layoutParams2.width = ((C1134490fWG) aUListenerS210S0100000_25.l0).h;
        }
        ImageView imageView = ((C1134490fWG) aUListenerS210S0100000_25.l0).g;
        if (imageView != null && (layoutParams = imageView.getLayoutParams()) != null) {
            layoutParams.width = ((C1134490fWG) aUListenerS210S0100000_25.l0).h;
        }
        View view2 = ((C1134490fWG) aUListenerS210S0100000_25.l0).e;
        if (view2 != null) {
            view2.requestLayout();
        }
    }

    public static final void onAnimationUpdate$6(AUListenerS210S0100000_25 aUListenerS210S0100000_25, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object animatedValue = value.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = ((C1142260fin) aUListenerS210S0100000_25.l0).LJIIIIZZ;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
        View view2 = ((C1142260fin) aUListenerS210S0100000_25.l0).LJIIJJI;
        if (view2 != null) {
            view2.setAlpha(fFloatValue);
        }
        TextView textView = ((C1142260fin) aUListenerS210S0100000_25.l0).LJIIIZ;
        if (textView != null) {
            textView.setAlpha(fFloatValue);
        }
        TextView textView2 = ((C1142260fin) aUListenerS210S0100000_25.l0).LJIIJ;
        if (textView2 != null) {
            textView2.setAlpha(fFloatValue);
        }
    }
}
