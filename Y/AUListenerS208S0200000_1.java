package Y;

import X.C1051203x5;
import X.C10788043r;
import X.C1458720nxD;
import X.C568850MCq;
import X.C952703hC;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.tetris.vr.VrModeAudienceTetris;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.drawable.SpinnerProgressDrawable;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.classroom.player.EPVideoView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.c2recommend.view.C2SelectBtnLinearLayout;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.playlet.pocket.module.PlayletAdBottomPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.mix.searchfloat.SearchAiBottomAnimatePresenter;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.ChapterNonBlock2StepView;
import com.ss.android.ugc.closefriends.camera.ui.PublishBottomActionLayout;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes12.dex */
public class AUListenerS208S0200000_1 implements ValueAnimator.AnimatorUpdateListener {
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
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                onAnimationUpdate$41(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                onAnimationUpdate$42(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                onAnimationUpdate$43(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                onAnimationUpdate$44(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                onAnimationUpdate$45(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                onAnimationUpdate$46(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                onAnimationUpdate$47(this, valueAnimator);
                break;
            case 48:
                onAnimationUpdate$48(this, valueAnimator);
                break;
            case 49:
                onAnimationUpdate$49(this, valueAnimator);
                break;
            case 50:
                onAnimationUpdate$50(this, valueAnimator);
                break;
            case 51:
                onAnimationUpdate$51(this, valueAnimator);
                break;
            case 52:
                onAnimationUpdate$52(this, valueAnimator);
                break;
            case 53:
                onAnimationUpdate$53(this, valueAnimator);
                break;
            case 54:
                onAnimationUpdate$54(this, valueAnimator);
                break;
            case 55:
                onAnimationUpdate$55(this, valueAnimator);
                break;
            case 56:
                onAnimationUpdate$56(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$20(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        View view = (View) aUListenerS208S0200000_1.l0;
        Object animatedValue = ((ValueAnimator) aUListenerS208S0200000_1.l1).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$31(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        Function2 function2 = (Function2) aUListenerS208S0200000_1.l0;
        View view = (View) aUListenerS208S0200000_1.l1;
        Object animatedValue = anim.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        function2.invoke(view, animatedValue);
    }

    public static final void onAnimationUpdate$5(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        Function2 function2 = (Function2) aUListenerS208S0200000_1.l0;
        View view = (View) aUListenerS208S0200000_1.l1;
        Object animatedValue = anim.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        function2.invoke(view, animatedValue);
    }

    public static final void onAnimationUpdate$56(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        View view = (View) aUListenerS208S0200000_1.l0;
        if (view != null) {
            Drawable drawable = (Drawable) aUListenerS208S0200000_1.l1;
            C10788043r.LIZLLL(drawable, iIntValue);
            view.setBackground(drawable);
        }
    }

    public static final void onAnimationUpdate$6(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        Function2 function2 = (Function2) aUListenerS208S0200000_1.l0;
        View view = (View) aUListenerS208S0200000_1.l1;
        Object animatedValue = anim.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        function2.invoke(view, animatedValue);
    }

    public static final void onAnimationUpdate$1(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Function1 function1 = (Function1) aUListenerS208S0200000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        function1.invoke(new C1458720nxD((int) ((Float) animatedValue).floatValue(), ((C1458720nxD) aUListenerS208S0200000_1.l1).LIZIZ));
    }

    public static final void onAnimationUpdate$10(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        Object animatedValue = anim.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((LinearLayout) aUListenerS208S0200000_1.l0).setAlpha(fFloatValue);
        View view = (View) aUListenerS208S0200000_1.l1;
        if (view != null) {
            view.setAlpha(1 - fFloatValue);
        }
    }

    public static final void onAnimationUpdate$11(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((View) aUListenerS208S0200000_1.l0).setTranslationY(fFloatValue);
        ((View) aUListenerS208S0200000_1.l1).setTranslationY(fFloatValue);
    }

    public static final void onAnimationUpdate$12(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) aUListenerS208S0200000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = ((Integer) animatedValue).intValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aUListenerS208S0200000_1.l1, (ConstraintLayout.LayoutParams) aUListenerS208S0200000_1.l0);
    }

    public static final void onAnimationUpdate$13(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) aUListenerS208S0200000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = ((Integer) animatedValue).intValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aUListenerS208S0200000_1.l1, (ConstraintLayout.LayoutParams) aUListenerS208S0200000_1.l0);
    }

    public static final void onAnimationUpdate$14(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) aUListenerS208S0200000_1.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.topMargin = ((Integer) animatedValue).intValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((RecyclerView) aUListenerS208S0200000_1.l1, (RelativeLayout.LayoutParams) aUListenerS208S0200000_1.l0);
        ((RecyclerView) aUListenerS208S0200000_1.l1).requestLayout();
    }

    public static final void onAnimationUpdate$15(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) aUListenerS208S0200000_1.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.topMargin = ((Integer) animatedValue).intValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((RecyclerView) aUListenerS208S0200000_1.l1, (RelativeLayout.LayoutParams) aUListenerS208S0200000_1.l0);
        ((RecyclerView) aUListenerS208S0200000_1.l1).requestLayout();
    }

    public static final void onAnimationUpdate$16(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNull(it.getAnimatedValue(), "null cannot be cast to non-null type kotlin.Int");
        int iDp2px = UnitUtils.dp2px(((Integer) r1).intValue());
        View view = (View) aUListenerS208S0200000_1.l0;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = iDp2px;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
        View view2 = (View) aUListenerS208S0200000_1.l1;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
            layoutParams2.height = UnitUtils.dp2px(22.0d) - iDp2px;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
        }
    }

    public static final void onAnimationUpdate$17(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f = 1.0f - (0.2f * fFloatValue);
        ((View) aUListenerS208S0200000_1.l0).setScaleX(f);
        ((View) aUListenerS208S0200000_1.l0).setScaleY(f);
        if (fFloatValue == 1.0f) {
            ((ValueAnimator) aUListenerS208S0200000_1.l1).start();
        }
    }

    public static final void onAnimationUpdate$19(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f = (0.7f * fFloatValue) + 0.5f;
        ((C2SelectBtnLinearLayout) aUListenerS208S0200000_1.l0).setScaleX(f);
        ((C2SelectBtnLinearLayout) aUListenerS208S0200000_1.l0).setScaleY(f);
        if (fFloatValue == 1.0f) {
            ((ValueAnimator) aUListenerS208S0200000_1.l1).start();
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((HSImageView) aUListenerS208S0200000_1.l0).setAlpha(1.0f - fFloatValue);
        ((HSImageView) aUListenerS208S0200000_1.l1).setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$21(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        GradientDrawable gradientDrawable = (GradientDrawable) aUListenerS208S0200000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        gradientDrawable.setColor(((Integer) animatedValue).intValue());
        ((View) aUListenerS208S0200000_1.l1).setBackground((GradientDrawable) aUListenerS208S0200000_1.l0);
    }

    public static final void onAnimationUpdate$22(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((View) aUListenerS208S0200000_1.l0).setAlpha(fFloatValue);
        ((View) aUListenerS208S0200000_1.l1).setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$23(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        TextView textView = (TextView) aUListenerS208S0200000_1.l0;
        if (textView != null) {
            textView.setTextColor(iIntValue);
        }
        ImageView imageView = (ImageView) aUListenerS208S0200000_1.l1;
        if (imageView != null) {
            imageView.setImageTintList(ColorStateList.valueOf(iIntValue));
        }
    }

    public static final void onAnimationUpdate$24(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNull(it.getAnimatedValue(), "null cannot be cast to non-null type kotlin.Int");
        int iDp2px = UnitUtils.dp2px(((Integer) r1).intValue());
        View view = (View) aUListenerS208S0200000_1.l0;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = iDp2px;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
        View view2 = (View) aUListenerS208S0200000_1.l1;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
            layoutParams2.height = UnitUtils.dp2px(22.0d) - iDp2px;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
        }
    }

    public static final void onAnimationUpdate$25(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS208S0200000_1.l0;
        if (view != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
        View view2 = (View) aUListenerS208S0200000_1.l1;
        if (view2 != null) {
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            view2.setAlpha(1 - ((Float) animatedValue2).floatValue());
        }
    }

    public static final void onAnimationUpdate$26(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams = ((RelativeLayout) aUListenerS208S0200000_1.l0).getLayoutParams();
        Object animatedValue = ((ValueAnimator) aUListenerS208S0200000_1.l1).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        layoutParams.height = (int) ((Float) animatedValue).floatValue();
        ((RelativeLayout) aUListenerS208S0200000_1.l0).requestLayout();
    }

    public static final void onAnimationUpdate$27(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) aUListenerS208S0200000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.height = ((Integer) animatedValue).intValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aUListenerS208S0200000_1.l1, (ViewGroup.LayoutParams) aUListenerS208S0200000_1.l0);
    }

    public static final void onAnimationUpdate$28(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNull(it.getAnimatedValue(), "null cannot be cast to non-null type kotlin.Int");
        int iDp2px = UnitUtils.dp2px(((Integer) r1).intValue());
        View view = (View) aUListenerS208S0200000_1.l0;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = iDp2px;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
        View view2 = (View) aUListenerS208S0200000_1.l1;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
            layoutParams2.height = UnitUtils.dp2px(22.0d) - iDp2px;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
        }
    }

    public static final void onAnimationUpdate$29(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) aUListenerS208S0200000_1.l0;
        layoutParams.width = (int) fFloatValue;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aUListenerS208S0200000_1.l1, layoutParams);
    }

    public static final void onAnimationUpdate$30(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) aUListenerS208S0200000_1.l0;
        layoutParams.height = (int) fFloatValue;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aUListenerS208S0200000_1.l1, layoutParams);
    }

    public static final void onAnimationUpdate$32(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ProgressBar progressBar = (ProgressBar) aUListenerS208S0200000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        progressBar.setAlpha(((Float) animatedValue).floatValue());
        LottieAnimationView lottieAnimationView = (LottieAnimationView) aUListenerS208S0200000_1.l1;
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        lottieAnimationView.setAlpha(((Float) animatedValue2).floatValue());
    }

    public static final void onAnimationUpdate$34(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        View view = (View) aUListenerS208S0200000_1.l0;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        String str = ((PlayletAdBottomPresenter) aUListenerS208S0200000_1.l1).a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WidthAnimator doing :width");
        sb.append(layoutParams.width);
        ALog.d(str, StringBuilderCache.release(sb));
        layoutParams.width = iIntValue;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    public static final void onAnimationUpdate$35(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) aUListenerS208S0200000_1.l0;
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.topMargin = ((Integer) animatedValue).intValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((ViewGroup) aUListenerS208S0200000_1.l1, (FrameLayout.LayoutParams) aUListenerS208S0200000_1.l0);
    }

    public static final void onAnimationUpdate$36(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = ((ValueAnimator) aUListenerS208S0200000_1.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ViewGroup.LayoutParams layoutParams = ((SearchAiBottomAnimatePresenter) aUListenerS208S0200000_1.l1).getView().getLayoutParams();
        layoutParams.width = iIntValue;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((SearchAiBottomAnimatePresenter) aUListenerS208S0200000_1.l1).getView(), layoutParams);
    }

    public static final void onAnimationUpdate$37(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = ((ValueAnimator) aUListenerS208S0200000_1.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ViewGroup.LayoutParams layoutParams = ((SearchAiBottomAnimatePresenter) aUListenerS208S0200000_1.l1).getView().getLayoutParams();
        layoutParams.width = iIntValue;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((SearchAiBottomAnimatePresenter) aUListenerS208S0200000_1.l1).getView(), layoutParams);
    }

    public static final void onAnimationUpdate$38(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = ((ValueAnimator) aUListenerS208S0200000_1.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ViewGroup.LayoutParams layoutParams = ((SearchAiBottomAnimatePresenter) aUListenerS208S0200000_1.l1).getView().getLayoutParams();
        layoutParams.width = iIntValue;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((SearchAiBottomAnimatePresenter) aUListenerS208S0200000_1.l1).getView(), layoutParams);
    }

    public static final void onAnimationUpdate$39(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        if (animator.getAnimatedFraction() == 1.0f) {
            ChapterNonBlock2StepView chapterNonBlock2StepView = (ChapterNonBlock2StepView) aUListenerS208S0200000_1.l0;
            chapterNonBlock2StepView.i = ((Ref.IntRef) aUListenerS208S0200000_1.l1).element;
            chapterNonBlock2StepView.invalidate();
            Ref.IntRef intRef = (Ref.IntRef) aUListenerS208S0200000_1.l1;
            intRef.element = (intRef.element + 1) % 3;
            ChapterNonBlock2StepView.LIZ((ChapterNonBlock2StepView) aUListenerS208S0200000_1.l0, intRef);
        }
    }

    public static final void onAnimationUpdate$4(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "<unused var>");
        TextView textView = (TextView) aUListenerS208S0200000_1.l0;
        if (textView != null) {
            Object animatedValue = ((ValueAnimator) aUListenerS208S0200000_1.l1).getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            textView.setRotation(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$40(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNull(it.getAnimatedValue(), "null cannot be cast to non-null type kotlin.Int");
        int iDp2px = UnitUtils.dp2px(((Integer) r1).intValue());
        View view = (View) aUListenerS208S0200000_1.l0;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = iDp2px;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
        View view2 = (View) aUListenerS208S0200000_1.l1;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
            layoutParams2.height = UnitUtils.dp2px(22.0d) - iDp2px;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
        }
    }

    public static final void onAnimationUpdate$41(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SmartImageView smartImageView = (SmartImageView) aUListenerS208S0200000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        smartImageView.setAlpha(((Float) animatedValue).floatValue());
        TextView textView = (TextView) aUListenerS208S0200000_1.l1;
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        textView.setAlpha(((Float) animatedValue2).floatValue());
    }

    public static final void onAnimationUpdate$42(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SmartImageView smartImageView = (SmartImageView) aUListenerS208S0200000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        smartImageView.setAlpha(((Float) animatedValue).floatValue());
        TextView textView = (TextView) aUListenerS208S0200000_1.l1;
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        textView.setAlpha(((Float) animatedValue2).floatValue());
    }

    public static final void onAnimationUpdate$43(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SmartImageView smartImageView = (SmartImageView) aUListenerS208S0200000_1.l0;
        if (smartImageView != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            smartImageView.setAlpha(((Float) animatedValue).floatValue());
        }
        TextView textView = (TextView) aUListenerS208S0200000_1.l1;
        if (textView != null) {
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            textView.setAlpha(((Float) animatedValue2).floatValue());
        }
    }

    public static final void onAnimationUpdate$44(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SmartImageView smartImageView = (SmartImageView) aUListenerS208S0200000_1.l0;
        if (smartImageView != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            smartImageView.setAlpha(((Float) animatedValue).floatValue());
        }
        TextView textView = (TextView) aUListenerS208S0200000_1.l1;
        if (textView != null) {
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            textView.setAlpha(((Float) animatedValue2).floatValue());
        }
    }

    public static final void onAnimationUpdate$46(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) aUListenerS208S0200000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.width = ((Integer) animatedValue).intValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((DmtTextView) aUListenerS208S0200000_1.l1, (ViewGroup.LayoutParams) aUListenerS208S0200000_1.l0);
    }

    public static final void onAnimationUpdate$47(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        View view = (View) aUListenerS208S0200000_1.l0;
        if (view != null) {
            Drawable drawable = (Drawable) aUListenerS208S0200000_1.l1;
            if (drawable instanceof GradientDrawable) {
                ((GradientDrawable) drawable).setColor(iIntValue);
            }
            DrawableCompat.setTint(drawable, iIntValue);
            view.setBackground(drawable);
        }
    }

    public static final void onAnimationUpdate$48(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        LottieAnimationView lottieAnimationView = (LottieAnimationView) aUListenerS208S0200000_1.l0;
        if (lottieAnimationView != null) {
            lottieAnimationView.setScaleX(fFloatValue);
        }
        LottieAnimationView lottieAnimationView2 = (LottieAnimationView) aUListenerS208S0200000_1.l0;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setScaleY(fFloatValue);
        }
        View view = (View) aUListenerS208S0200000_1.l1;
        if (view != null) {
            view.setScaleX(fFloatValue);
        }
        View view2 = (View) aUListenerS208S0200000_1.l1;
        if (view2 != null) {
            view2.setScaleY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$49(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        LottieAnimationView lottieAnimationView = (LottieAnimationView) aUListenerS208S0200000_1.l0;
        if (lottieAnimationView != null) {
            lottieAnimationView.setScaleX(fFloatValue);
        }
        LottieAnimationView lottieAnimationView2 = (LottieAnimationView) aUListenerS208S0200000_1.l0;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setScaleY(fFloatValue);
        }
        View view = (View) aUListenerS208S0200000_1.l1;
        if (view != null) {
            view.setScaleX(fFloatValue);
        }
        View view2 = (View) aUListenerS208S0200000_1.l1;
        if (view2 != null) {
            view2.setScaleY(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$50(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) ((PublishBottomActionLayout) aUListenerS208S0200000_1.l0).LJI.getValue();
        if (view != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
        View view2 = (View) aUListenerS208S0200000_1.l1;
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        view2.setAlpha(((Float) animatedValue2).floatValue());
    }

    public static final void onAnimationUpdate$51(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((ConstraintLayout.LayoutParams) aUListenerS208S0200000_1.l0).setMarginEnd((int) ((Float) animatedValue).floatValue());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((ImageView) aUListenerS208S0200000_1.l1, (ConstraintLayout.LayoutParams) aUListenerS208S0200000_1.l0);
    }

    public static final void onAnimationUpdate$52(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) aUListenerS208S0200000_1.l0;
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = (int) fFloatValue;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((ImageView) aUListenerS208S0200000_1.l1, layoutParams);
    }

    public static final void onAnimationUpdate$53(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator valueAnimator) {
        View view = (View) aUListenerS208S0200000_1.l0;
        Drawable wrappedDrawable = (Drawable) aUListenerS208S0200000_1.l1;
        Intrinsics.checkNotNullParameter(wrappedDrawable, "$wrappedDrawable");
        Object animatedValue = valueAnimator.getAnimatedValue();
        if (animatedValue != null) {
            int iIntValue = ((Integer) animatedValue).intValue();
            if (view != null) {
                if (wrappedDrawable instanceof GradientDrawable) {
                    ((GradientDrawable) wrappedDrawable).setColor(iIntValue);
                }
                DrawableCompat.setTint(wrappedDrawable, iIntValue);
                view.setBackground(wrappedDrawable);
                return;
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
    }

    public static final void onAnimationUpdate$55(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams = ((View) aUListenerS208S0200000_1.l0).getLayoutParams();
        if (layoutParams != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.height = ((Integer) animatedValue).intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aUListenerS208S0200000_1.l0, layoutParams);
            Function0<Unit> function0 = ((C568850MCq) aUListenerS208S0200000_1.l1).f;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public static final void onAnimationUpdate$8(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((View) aUListenerS208S0200000_1.l0).setAlpha(fFloatValue);
        ((FrameLayout) aUListenerS208S0200000_1.l1).setAlpha(1 - fFloatValue);
    }

    public static final void onAnimationUpdate$9(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((Function2) aUListenerS208S0200000_1.l0).invoke((EPVideoView) aUListenerS208S0200000_1.l1, Float.valueOf(((Float) animatedValue).floatValue()));
    }

    public static final void onAnimationUpdate$0(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        C1051203x5 c1051203x5 = (C1051203x5) aUListenerS208S0200000_1.l0;
        c1051203x5.getClass();
        if (0.0f <= fFloatValue && fFloatValue <= 1.0f) {
            PointF pointF = c1051203x5.LIZ;
            float f = pointF.x;
            PointF pointF2 = c1051203x5.LIZIZ;
            float f2 = pointF2.x;
            PointF pointF3 = c1051203x5.LIZJ;
            float f3 = 1 - fFloatValue;
            float f4 = f3 * f3;
            float f5 = 2 * fFloatValue * f3;
            float f6 = fFloatValue * fFloatValue;
            PointF pointF4 = new PointF((f * f4) + (pointF3.x * f5) + (f2 * f6), (f4 * pointF.y) + (f5 * pointF3.y) + (f6 * pointF2.y));
            View view = (View) aUListenerS208S0200000_1.l1;
            view.setTranslationX(pointF4.x);
            view.setTranslationY(pointF4.y);
        }
    }

    public static final void onAnimationUpdate$18(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f = (0.2f * fFloatValue) + 0.8f;
        ((View) aUListenerS208S0200000_1.l0).setScaleX(f);
        ((View) aUListenerS208S0200000_1.l0).setScaleY(f);
        if (fFloatValue == 1.0f) {
            ((View) aUListenerS208S0200000_1.l0).setScaleX(1.0f);
            ((View) aUListenerS208S0200000_1.l0).setScaleY(1.0f);
            ((Function0) aUListenerS208S0200000_1.l1).invoke();
        }
    }

    public static final void onAnimationUpdate$33(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator animation) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        RelativeLayout relativeLayout = (RelativeLayout) aUListenerS208S0200000_1.l0;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (relativeLayout != null) {
            layoutParams = relativeLayout.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = iIntValue;
            }
        } else {
            layoutParams = null;
        }
        RelativeLayout relativeLayout2 = (RelativeLayout) aUListenerS208S0200000_1.l0;
        if (relativeLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout2, layoutParams);
        }
        RelativeLayout relativeLayout3 = (RelativeLayout) aUListenerS208S0200000_1.l1;
        if (relativeLayout3 != null && (layoutParams2 = relativeLayout3.getLayoutParams()) != null) {
            layoutParams2.height = iIntValue;
        }
        RelativeLayout relativeLayout4 = (RelativeLayout) aUListenerS208S0200000_1.l1;
        if (relativeLayout4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout4, layoutParams2);
        }
    }

    public static final void onAnimationUpdate$45(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SpinnerProgressDrawable spinnerProgressDrawable = (SpinnerProgressDrawable) aUListenerS208S0200000_1.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        spinnerProgressDrawable.setProgress(((Integer) animatedValue).intValue());
        TextView textView = (TextView) aUListenerS208S0200000_1.l1;
        if (textView != null) {
            StringBuilder sb = StringBuilderCache.get();
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
            sb.append(((Integer) animatedValue2).intValue());
            sb.append('%');
            textView.setText(StringBuilderCache.release(sb));
        }
    }

    public static final void onAnimationUpdate$54(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator updateListener) {
        Intrinsics.checkNotNullParameter(updateListener, "updateListener");
        Function2<? super View, ? super Float, Unit> function2 = ((C952703hC) aUListenerS208S0200000_1.l0).LJII;
        if (function2 != null) {
            View view = (View) aUListenerS208S0200000_1.l1;
            Object animatedValue = updateListener.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            function2.invoke(view, animatedValue);
            return;
        }
        View view2 = (View) aUListenerS208S0200000_1.l1;
        Object animatedValue2 = updateListener.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue2).floatValue();
        Intrinsics.checkNotNullParameter(view2, "view");
        if (!(view2 instanceof TextView)) {
            return;
        }
        ((TextView) view2).setText(String.valueOf(fFloatValue));
    }

    public static final void onAnimationUpdate$7(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            Object animatedValue = ((ValueAnimator) aUListenerS208S0200000_1.l0).getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue = ((Float) animatedValue).floatValue();
            float f = 0.96f + (0.04000002f * fFloatValue);
            ((View) aUListenerS208S0200000_1.l1).setScaleX(f);
            ((View) aUListenerS208S0200000_1.l1).setScaleY(f);
            ((View) aUListenerS208S0200000_1.l1).setAlpha(0.0f + (1.0f * fFloatValue));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.h.PdpAddCartAnimationV2$startAnimationImpl$startAnimator$1$1", "onAnimationUpdate", "java/lang/Exception", ProfileManager.VERSION);
            ((View) aUListenerS208S0200000_1.l1).setVisibility(4);
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS208S0200000_1 aUListenerS208S0200000_1, ValueAnimator it) {
        Pair pair;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        VrModeAudienceTetris vrModeAudienceTetris = (VrModeAudienceTetris) aUListenerS208S0200000_1.l0;
        String string = ((TextView) aUListenerS208S0200000_1.l1).getText().toString();
        TextPaint paint = ((TextView) aUListenerS208S0200000_1.l1).getPaint();
        Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
        int paddingLeft = (iIntValue - ((TextView) aUListenerS208S0200000_1.l1).getPaddingLeft()) - ((TextView) aUListenerS208S0200000_1.l1).getPaddingRight();
        vrModeAudienceTetris.getClass();
        int length = string.length();
        int i = length - 1;
        int i2 = 0;
        while (true) {
            if (i2 < i) {
                String string2 = string.subSequence(i2, length).toString();
                float fMeasureText = paint.measureText(string2);
                if (fMeasureText <= paddingLeft) {
                    pair = new Pair(string2, Float.valueOf(fMeasureText));
                    break;
                }
                i2++;
            } else {
                pair = new Pair("", Float.valueOf(0.0f));
                break;
            }
        }
        ((TextView) aUListenerS208S0200000_1.l1).getLayoutParams().width = iIntValue;
        ((TextView) aUListenerS208S0200000_1.l1).setText((CharSequence) pair.getFirst());
        ((TextView) aUListenerS208S0200000_1.l1).requestLayout();
    }

    public AUListenerS208S0200000_1(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public AUListenerS208S0200000_1(android.view.View r2, android.animation.ValueAnimator r3, int r4) {
        /*
            r1 = this;
            r1.$t = r4
            int r4 = 7 - r4
            if (r4 == 0) goto Lf
            r0 = r1
            r0.l0 = r2
            r0.l1 = r3
        Lb:
            r0.<init>()
            return
        Lf:
            r0 = r1
            r0.l0 = r3
            r0.l1 = r2
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AUListenerS208S0200000_1.<init>(android.view.View, android.animation.ValueAnimator, int):void");
    }

    public AUListenerS208S0200000_1(View view, Drawable drawable, int i) {
        this.$t = i;
        switch (i) {
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
            case 56:
                this.l0 = view;
                this.l1 = drawable;
                break;
            default:
                this.l0 = view;
                this.l1 = drawable;
                break;
        }
    }
}
