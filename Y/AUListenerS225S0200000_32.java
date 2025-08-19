package Y;

import X.C1483580obJ;
import X.C1582740rBF;
import X.C1606020rmn;
import X.C1609330rs8;
import X.C1609360rsB;
import X.SurfaceHolderCallbackC849240XDb;
import X.ViewOnTouchListenerC1610940ruj;
import android.animation.ValueAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.room.incentiveinfo.viewholder.DouPlusHolder;
import com.bytedance.android.live.room.incentiveinfo.viewholder.RoomIndicatorHolder;
import com.bytedance.android.livesdk.interactivity.comment.newinput.LivePortraitInputDialogV3;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.ugc.live.barrage.controller.AbsBarrageController;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.LongRange;

/* loaded from: classes27.dex */
public class AUListenerS225S0200000_32 implements ValueAnimator.AnimatorUpdateListener {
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
        }
    }

    public static final void onAnimationUpdate$21(AUListenerS225S0200000_32 aUListenerS225S0200000_32, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Property property = (Property) aUListenerS225S0200000_32.l0;
        View view = (View) aUListenerS225S0200000_32.l1;
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        property.set(view, animatedValue);
    }

    public static final void onAnimationUpdate$22(AUListenerS225S0200000_32 aUListenerS225S0200000_32, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Property property = (Property) aUListenerS225S0200000_32.l0;
        View view = (View) aUListenerS225S0200000_32.l1;
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        property.set(view, animatedValue);
    }

    public static final void onAnimationUpdate$23(AUListenerS225S0200000_32 aUListenerS225S0200000_32, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Property property = (Property) aUListenerS225S0200000_32.l0;
        if (property != null) {
            View view = (View) aUListenerS225S0200000_32.l1;
            Object animatedValue = animator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            property.set(view, animatedValue);
        }
    }

    public static final void onAnimationUpdate$24(AUListenerS225S0200000_32 aUListenerS225S0200000_32, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Property property = (Property) aUListenerS225S0200000_32.l0;
        Object obj = aUListenerS225S0200000_32.l1;
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        property.set(obj, animatedValue);
    }

    public static final void onAnimationUpdate$25(AUListenerS225S0200000_32 aUListenerS225S0200000_32, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Property property = (Property) aUListenerS225S0200000_32.l0;
        Object obj = aUListenerS225S0200000_32.l1;
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        property.set(obj, animatedValue);
    }

    public static final void onAnimationUpdate$0(AUListenerS225S0200000_32 aUListenerS225S0200000_32, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = ((ValueAnimator) aUListenerS225S0200000_32.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        DouPlusHolder douPlusHolder = (DouPlusHolder) aUListenerS225S0200000_32.l1;
        douPlusHolder.LJIILIIL(douPlusHolder.LJIIJJI, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#29FF356F"), iIntValue);
    }

    public static final void onAnimationUpdate$1(AUListenerS225S0200000_32 aUListenerS225S0200000_32, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = ((ValueAnimator) aUListenerS225S0200000_32.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        DouPlusHolder douPlusHolder = (DouPlusHolder) aUListenerS225S0200000_32.l1;
        douPlusHolder.LJIILIIL(douPlusHolder.LJIIJJI, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000"), iIntValue);
    }

    public static final void onAnimationUpdate$10(AUListenerS225S0200000_32 aUListenerS225S0200000_32, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = ((ValueAnimator) aUListenerS225S0200000_32.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        C1606020rmn c1606020rmn = (C1606020rmn) aUListenerS225S0200000_32.l1;
        c1606020rmn.LJIILL(fFloatValue, c1606020rmn.LJIIZILJ);
    }

    public static final void onAnimationUpdate$11(AUListenerS225S0200000_32 aUListenerS225S0200000_32, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = ((ValueAnimator) aUListenerS225S0200000_32.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        RoomIndicatorHolder.LJIIZILJ(((Float) animatedValue).floatValue(), ((RoomIndicatorHolder) aUListenerS225S0200000_32.l1).LJIILIIL);
    }

    public static final void onAnimationUpdate$12(AUListenerS225S0200000_32 aUListenerS225S0200000_32, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = ((ValueAnimator) aUListenerS225S0200000_32.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        RoomIndicatorHolder.LJIJ(((RoomIndicatorHolder) aUListenerS225S0200000_32.l1).LJIIL, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000"), ((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$13(AUListenerS225S0200000_32 aUListenerS225S0200000_32, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = ((ValueAnimator) aUListenerS225S0200000_32.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        DouPlusHolder douPlusHolder = (DouPlusHolder) aUListenerS225S0200000_32.l1;
        douPlusHolder.LJIILIIL(douPlusHolder.LJIIJJI, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000"), iIntValue);
    }

    public static final void onAnimationUpdate$14(AUListenerS225S0200000_32 aUListenerS225S0200000_32, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = ((ValueAnimator) aUListenerS225S0200000_32.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        DouPlusHolder douPlusHolder = (DouPlusHolder) aUListenerS225S0200000_32.l1;
        douPlusHolder.LJIILJJIL(fFloatValue, douPlusHolder.LJIIL);
    }

    public static final void onAnimationUpdate$15(AUListenerS225S0200000_32 aUListenerS225S0200000_32, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = ((ValueAnimator) aUListenerS225S0200000_32.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        DouPlusHolder douPlusHolder = (DouPlusHolder) aUListenerS225S0200000_32.l1;
        douPlusHolder.LJIILIIL(douPlusHolder.LJIIJJI, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000"), iIntValue);
    }

    public static final void onAnimationUpdate$18(AUListenerS225S0200000_32 aUListenerS225S0200000_32, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "<unused var>");
        HorizontalScrollView horizontalScrollView = ((C1582740rBF) aUListenerS225S0200000_32.l0).e;
        Intrinsics.checkNotNullExpressionValue(horizontalScrollView, "access$getRightScrollContainer$p(...)");
        Object animatedValue = ((ValueAnimator) aUListenerS225S0200000_32.l1).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        LayoutParamExtensionsKt.LJIILL(horizontalScrollView, ((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$2(AUListenerS225S0200000_32 aUListenerS225S0200000_32, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = ((ValueAnimator) aUListenerS225S0200000_32.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        DouPlusHolder douPlusHolder = (DouPlusHolder) aUListenerS225S0200000_32.l1;
        douPlusHolder.LJIILJJIL(fFloatValue, douPlusHolder.LJIIL);
    }

    public static final void onAnimationUpdate$27(AUListenerS225S0200000_32 aUListenerS225S0200000_32, ValueAnimator valueAnimator) {
        Object animatedValue = valueAnimator.getAnimatedValue();
        if ((animatedValue instanceof Integer) && ((ViewOnTouchListenerC1610940ruj) aUListenerS225S0200000_32.l1).n.containerView != null) {
            ((ViewGroup.MarginLayoutParams) aUListenerS225S0200000_32.l0).topMargin = ((Integer) animatedValue).intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((ViewOnTouchListenerC1610940ruj) aUListenerS225S0200000_32.l1).n.containerView, (ViewGroup.MarginLayoutParams) aUListenerS225S0200000_32.l0);
        }
    }

    public static final void onAnimationUpdate$28(AUListenerS225S0200000_32 aUListenerS225S0200000_32, ValueAnimator valueAnimator) {
        Object animatedValue = valueAnimator.getAnimatedValue();
        if ((animatedValue instanceof Integer) && ((ViewOnTouchListenerC1610940ruj) aUListenerS225S0200000_32.l1).n.containerView != null) {
            ((ViewGroup.MarginLayoutParams) aUListenerS225S0200000_32.l0).topMargin = ((Integer) animatedValue).intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((ViewOnTouchListenerC1610940ruj) aUListenerS225S0200000_32.l1).n.containerView, (ViewGroup.MarginLayoutParams) aUListenerS225S0200000_32.l0);
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS225S0200000_32 aUListenerS225S0200000_32, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = ((ValueAnimator) aUListenerS225S0200000_32.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        RoomIndicatorHolder.LJIJ(((RoomIndicatorHolder) aUListenerS225S0200000_32.l1).LJIIL, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#29FF356F"), ((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$4(AUListenerS225S0200000_32 aUListenerS225S0200000_32, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = ((ValueAnimator) aUListenerS225S0200000_32.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        RoomIndicatorHolder.LJIJ(((RoomIndicatorHolder) aUListenerS225S0200000_32.l1).LJIIL, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000"), ((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$5(AUListenerS225S0200000_32 aUListenerS225S0200000_32, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = ((ValueAnimator) aUListenerS225S0200000_32.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        RoomIndicatorHolder.LJIIZILJ(((Float) animatedValue).floatValue(), ((RoomIndicatorHolder) aUListenerS225S0200000_32.l1).LJIILIIL);
    }

    public static final void onAnimationUpdate$6(AUListenerS225S0200000_32 aUListenerS225S0200000_32, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = ((ValueAnimator) aUListenerS225S0200000_32.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        C1606020rmn c1606020rmn = (C1606020rmn) aUListenerS225S0200000_32.l1;
        c1606020rmn.LJIILJJIL(c1606020rmn.LJIILLIIL, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000"), iIntValue);
    }

    public static final void onAnimationUpdate$7(AUListenerS225S0200000_32 aUListenerS225S0200000_32, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = ((ValueAnimator) aUListenerS225S0200000_32.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        C1606020rmn c1606020rmn = (C1606020rmn) aUListenerS225S0200000_32.l1;
        c1606020rmn.LJIILL(fFloatValue, c1606020rmn.LJIIZILJ);
    }

    public static final void onAnimationUpdate$8(AUListenerS225S0200000_32 aUListenerS225S0200000_32, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = ((ValueAnimator) aUListenerS225S0200000_32.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        C1606020rmn c1606020rmn = (C1606020rmn) aUListenerS225S0200000_32.l1;
        c1606020rmn.LJIILJJIL(c1606020rmn.LJIILLIIL, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000"), iIntValue);
    }

    public static final void onAnimationUpdate$9(AUListenerS225S0200000_32 aUListenerS225S0200000_32, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = ((ValueAnimator) aUListenerS225S0200000_32.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        RoomIndicatorHolder.LJIJ(((RoomIndicatorHolder) aUListenerS225S0200000_32.l1).LJIIL, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000"), ((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$16(AUListenerS225S0200000_32 aUListenerS225S0200000_32, ValueAnimator animator) {
        int height;
        Intrinsics.checkNotNullParameter(animator, "animator");
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) aUListenerS225S0200000_32.l0;
        if (layoutParams != null) {
            Object animatedValue = animator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.height = ((Integer) animatedValue).intValue();
        }
        FrameLayout frameLayout = ((LivePortraitInputDialogV3) aUListenerS225S0200000_32.l1).fragmentContainer;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, (ViewGroup.LayoutParams) aUListenerS225S0200000_32.l0);
        }
        FrameLayout frameLayout2 = ((LivePortraitInputDialogV3) aUListenerS225S0200000_32.l1).pageContainer;
        if (frameLayout2 != null) {
            height = frameLayout2.getHeight();
        } else {
            height = 0;
        }
        RxBus.LIZJ().LIZ(new C1483580obJ(height, true));
    }

    public static final void onAnimationUpdate$17(AUListenerS225S0200000_32 aUListenerS225S0200000_32, ValueAnimator animator) {
        int i;
        Intrinsics.checkNotNullParameter(animator, "animator");
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) aUListenerS225S0200000_32.l0;
        if (layoutParams != null) {
            Object animatedValue = animator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.height = ((Integer) animatedValue).intValue();
        }
        FrameLayout frameLayout = ((LivePortraitInputDialogV3) aUListenerS225S0200000_32.l1).fragmentContainer;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, (ViewGroup.LayoutParams) aUListenerS225S0200000_32.l0);
        }
        ViewGroup.LayoutParams layoutParams2 = (ViewGroup.LayoutParams) aUListenerS225S0200000_32.l0;
        if (layoutParams2 != null) {
            i = layoutParams2.height;
        } else {
            i = 0;
        }
        RxBus.LIZJ().LIZ(new C1483580obJ(i, true));
    }

    public static final void onAnimationUpdate$26(AUListenerS225S0200000_32 aUListenerS225S0200000_32, ValueAnimator animation) {
        float f = ((AbsBarrageController) aUListenerS225S0200000_32.l0).LJ;
        Intrinsics.checkExpressionValueIsNotNull(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        if (animatedValue != null) {
            float fFloatValue = ((Float) animatedValue).floatValue();
            AbsBarrageController absBarrageController = (AbsBarrageController) aUListenerS225S0200000_32.l0;
            absBarrageController.LJ = fFloatValue;
            float f2 = fFloatValue - f;
            if (fFloatValue < f) {
                f2 = (1000 - f) + fFloatValue;
            }
            absBarrageController.LJIIIZ(f2, absBarrageController.LIZ);
            if (((AbsBarrageController) aUListenerS225S0200000_32.l0).LIZIZ.isEmpty() && ((AbsBarrageController) aUListenerS225S0200000_32.l0).LIZJ.isEmpty() && ((AbsBarrageController) aUListenerS225S0200000_32.l0).LIZ.isEmpty()) {
                ((AbsBarrageController) aUListenerS225S0200000_32.l0).LJIILL();
            }
            View view = ((AbsBarrageController) aUListenerS225S0200000_32.l0).LJIIJ;
            if (view instanceof SurfaceHolderCallbackC849240XDb) {
                ((SurfaceHolderCallbackC849240XDb) view).LIZJ();
            } else {
                view.invalidate();
            }
            ((Ref.IntRef) aUListenerS225S0200000_32.l1).element++;
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Float");
    }

    public static final void onAnimationUpdate$19(AUListenerS225S0200000_32 aUListenerS225S0200000_32, ValueAnimator it) {
        float fFloatValue;
        int iIntValue;
        Integer num;
        float fFloatValue2;
        Float f;
        Float f2;
        Intrinsics.checkNotNullParameter(it, "it");
        C1609360rsB c1609360rsB = (C1609360rsB) aUListenerS225S0200000_32.l0;
        Object animatedValue = it.getAnimatedValue("scale");
        if ((animatedValue instanceof Float) && (f2 = (Float) animatedValue) != null) {
            fFloatValue = f2.floatValue();
        } else {
            fFloatValue = ((C1609360rsB) aUListenerS225S0200000_32.l0).LIZJ;
        }
        c1609360rsB.LIZJ = fFloatValue;
        ImageView imageView = c1609360rsB.LIZLLL;
        if (imageView != null) {
            imageView.setScaleX(fFloatValue);
            imageView.setScaleY(fFloatValue);
        }
        if (new LongRange(0L, 400L).contains(it.getCurrentPlayTime())) {
            C1609360rsB c1609360rsB2 = (C1609360rsB) aUListenerS225S0200000_32.l0;
            Object animatedValue2 = it.getAnimatedValue("rotate");
            if ((animatedValue2 instanceof Float) && (f = (Float) animatedValue2) != null) {
                fFloatValue2 = f.floatValue();
            } else {
                fFloatValue2 = ((C1609360rsB) aUListenerS225S0200000_32.l0).LIZIZ;
            }
            c1609360rsB2.LIZIZ = fFloatValue2;
            C1609360rsB c1609360rsB3 = (C1609360rsB) aUListenerS225S0200000_32.l0;
            ImageView imageView2 = c1609360rsB3.LIZLLL;
            if (imageView2 != null) {
                imageView2.setRotation(c1609360rsB3.LIZIZ);
            }
        }
        if (new LongRange(400L, 650L).contains(it.getCurrentPlayTime())) {
            C1609360rsB c1609360rsB4 = (C1609360rsB) aUListenerS225S0200000_32.l0;
            Object animatedValue3 = it.getAnimatedValue("alpha");
            if ((animatedValue3 instanceof Integer) && (num = (Integer) animatedValue3) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = ((C1609360rsB) aUListenerS225S0200000_32.l0).LIZ;
            }
            c1609360rsB4.LIZ = iIntValue;
            ImageView imageView3 = ((C1609360rsB) aUListenerS225S0200000_32.l0).LIZLLL;
            if (imageView3 != null) {
                imageView3.setAlpha(r0.LIZ / 255.0f);
            }
        }
        ((Ref.IntRef) aUListenerS225S0200000_32.l1).element++;
    }

    public static final void onAnimationUpdate$20(AUListenerS225S0200000_32 aUListenerS225S0200000_32, ValueAnimator it) {
        int iIntValue;
        Integer num;
        float fFloatValue;
        Float f;
        float fFloatValue2;
        Float f2;
        Intrinsics.checkNotNullParameter(it, "it");
        C1609330rs8 c1609330rs8 = (C1609330rs8) aUListenerS225S0200000_32.l0;
        if (!c1609330rs8.LIZ.LIZLLL) {
            Object animatedValue = it.getAnimatedValue("scale");
            if ((animatedValue instanceof Float) && (f2 = (Float) animatedValue) != null) {
                fFloatValue2 = f2.floatValue();
            } else {
                fFloatValue2 = ((C1609330rs8) aUListenerS225S0200000_32.l0).LIZLLL;
            }
            c1609330rs8.LIZLLL = fFloatValue2;
            ImageView imageView = c1609330rs8.LJ;
            if (imageView != null) {
                imageView.setScaleX(fFloatValue2);
                imageView.setScaleY(fFloatValue2);
            }
        }
        if (!((C1609330rs8) aUListenerS225S0200000_32.l0).LIZ.LJ && new LongRange(0L, 400L).contains(it.getCurrentPlayTime())) {
            C1609330rs8 c1609330rs82 = (C1609330rs8) aUListenerS225S0200000_32.l0;
            Object animatedValue2 = it.getAnimatedValue("rotate");
            if ((animatedValue2 instanceof Float) && (f = (Float) animatedValue2) != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = ((C1609330rs8) aUListenerS225S0200000_32.l0).LIZJ;
            }
            c1609330rs82.LIZJ = fFloatValue;
            C1609330rs8 c1609330rs83 = (C1609330rs8) aUListenerS225S0200000_32.l0;
            ImageView imageView2 = c1609330rs83.LJ;
            if (imageView2 != null) {
                imageView2.setRotation(c1609330rs83.LIZJ);
            }
        }
        if (!((C1609330rs8) aUListenerS225S0200000_32.l0).LIZ.LJFF && new LongRange(400L, 650L).contains(it.getCurrentPlayTime())) {
            C1609330rs8 c1609330rs84 = (C1609330rs8) aUListenerS225S0200000_32.l0;
            Object animatedValue3 = it.getAnimatedValue("alpha");
            if ((animatedValue3 instanceof Integer) && (num = (Integer) animatedValue3) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = ((C1609330rs8) aUListenerS225S0200000_32.l0).LIZIZ;
            }
            c1609330rs84.LIZIZ = iIntValue;
            ImageView imageView3 = ((C1609330rs8) aUListenerS225S0200000_32.l0).LJ;
            if (imageView3 != null) {
                imageView3.setAlpha(r0.LIZIZ / 255.0f);
            }
        }
        ((Ref.IntRef) aUListenerS225S0200000_32.l1).element++;
    }

    public AUListenerS225S0200000_32(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
