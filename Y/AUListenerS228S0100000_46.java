package Y;

import X.C1AM0;
import X.C2181861AKn;
import X.C2182241ALz;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LiveData;
import com.bytedance.android.livesdk.drawer.LiveDrawerContainerDialog;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aweme.learning.view.LearningRefreshLayout;
import com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business.EntranceByPinchComponent;
import com.ss.android.ugc.aweme.closefriends.runtime.textsticker.view.MomentSizeSlider;
import com.ss.android.ugc.aweme.dsp.minibar.MinibarView;
import com.ss.android.ugc.aweme.dsp.playpage.mainpage.MDMainPlayerFragment;
import com.ss.android.ugc.aweme.dsp.playpage.widget.vvpager.MDVerticalViewPager;
import com.ss.android.ugc.aweme.editSticker.text.view.SizeSlider;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketDetailHeaderViewHolder;
import com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketSpringDetailHeaderViewHolder;
import com.ss.android.ugc.aweme.infoSticker.customsticker.scene.EditPreviewStickerSceneV2;
import com.ss.android.ugc.aweme.miniluna.playpage.MDLunaMainPlayerFragment;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.LyricTextView;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.indicator.IndicatorView;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.indicator.IndicatorViewController;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.lyrics.view.viewholder.LyricView;
import com.ss.android.ugc.aweme.minilunaplayer.views.seek.SeekbarAnimationController;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoBottomBarViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoSpeedViewModel;
import com.ss.android.ugc.aweme.shortvideo.duet.DuetLayoutDragGuide;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes42.dex */
public class AUListenerS228S0100000_46 implements ValueAnimator.AnimatorUpdateListener {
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
        }
    }

    public AUListenerS228S0100000_46(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$0(AUListenerS228S0100000_46 aUListenerS228S0100000_46, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        View view = ((LiveDrawerContainerDialog) aUListenerS228S0100000_46.l0).rootView;
        if (view != null) {
            Object animatedValue = animation.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setX(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$16(AUListenerS228S0100000_46 aUListenerS228S0100000_46, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((SizeSlider.AnimatorHelper) aUListenerS228S0100000_46.l0).LIZ;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$17(AUListenerS228S0100000_46 aUListenerS228S0100000_46, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getAnimatedFraction() == 1.0f) {
            ((RedPacketDetailHeaderViewHolder) aUListenerS228S0100000_46.l0).q2().setVisibility(4);
        }
    }

    public static final void onAnimationUpdate$18(AUListenerS228S0100000_46 aUListenerS228S0100000_46, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getAnimatedFraction() == 1.0f) {
            ((RedPacketSpringDetailHeaderViewHolder) aUListenerS228S0100000_46.l0).z2().setVisibility(4);
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS228S0100000_46 aUListenerS228S0100000_46, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        LearningRefreshLayout learningRefreshLayout = (LearningRefreshLayout) aUListenerS228S0100000_46.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        learningRefreshLayout.LJFF(((Integer) animatedValue).intValue(), false);
    }

    public static final void onAnimationUpdate$23(AUListenerS228S0100000_46 aUListenerS228S0100000_46, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        IndicatorView indicatorView = ((IndicatorViewController) aUListenerS228S0100000_46.l0).LIZIZ;
        if (indicatorView != null) {
            indicatorView.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$4(AUListenerS228S0100000_46 aUListenerS228S0100000_46, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((EntranceByPinchComponent) aUListenerS228S0100000_46.l0).LJJIIZI(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$8(AUListenerS228S0100000_46 aUListenerS228S0100000_46, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((MomentSizeSlider.AnimatorHelper) aUListenerS228S0100000_46.l0).LIZ;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$1(AUListenerS228S0100000_46 aUListenerS228S0100000_46, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        LearningRefreshLayout learningRefreshLayout = (LearningRefreshLayout) aUListenerS228S0100000_46.l0;
        if (learningRefreshLayout.p != null) {
            Object animatedValue = animation.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            learningRefreshLayout.LJFF(((Integer) animatedValue).intValue(), false);
        }
    }

    public static final void onAnimationUpdate$11(AUListenerS228S0100000_46 aUListenerS228S0100000_46, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        float animatedFraction = animation.getAnimatedFraction();
        MDVerticalViewPager mDVerticalViewPager = ((MDMainPlayerFragment) aUListenerS228S0100000_46.l0).p;
        if (mDVerticalViewPager != null) {
            mDVerticalViewPager.scrollTo(0, (int) (UIUtils.dip2Px(mDVerticalViewPager.getContext(), 200.0f) * (1 - animatedFraction)));
        }
    }

    public static final void onAnimationUpdate$12(AUListenerS228S0100000_46 aUListenerS228S0100000_46, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        float animatedFraction = animation.getAnimatedFraction();
        MDVerticalViewPager mDVerticalViewPager = ((MDMainPlayerFragment) aUListenerS228S0100000_46.l0).p;
        if (mDVerticalViewPager != null) {
            mDVerticalViewPager.scrollTo(0, (int) (UIUtils.dip2Px(mDVerticalViewPager.getContext(), 200.0f) * animatedFraction));
        }
    }

    public static final void onAnimationUpdate$13(AUListenerS228S0100000_46 aUListenerS228S0100000_46, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        SizeSlider.AnimatorHelper animatorHelper = (SizeSlider.AnimatorHelper) aUListenerS228S0100000_46.l0;
        View view = animatorHelper.LIZ;
        view.setAlpha(fFloatValue);
        animatorHelper.LIZJ = (animatorHelper.LJI * (1 - fFloatValue)) + (fFloatValue * animatorHelper.LJ);
        view.invalidate();
    }

    public static final void onAnimationUpdate$14(AUListenerS228S0100000_46 aUListenerS228S0100000_46, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SizeSlider.AnimatorHelper animatorHelper = (SizeSlider.AnimatorHelper) aUListenerS228S0100000_46.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        animatorHelper.LIZJ = ((Float) animatedValue).floatValue();
        ((SizeSlider.AnimatorHelper) aUListenerS228S0100000_46.l0).LIZ.invalidate();
    }

    public static final void onAnimationUpdate$15(AUListenerS228S0100000_46 aUListenerS228S0100000_46, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SizeSlider.AnimatorHelper animatorHelper = (SizeSlider.AnimatorHelper) aUListenerS228S0100000_46.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        animatorHelper.LIZJ = ((Float) animatedValue).floatValue();
        ((SizeSlider.AnimatorHelper) aUListenerS228S0100000_46.l0).LIZ.invalidate();
    }

    public static final void onAnimationUpdate$19(AUListenerS228S0100000_46 aUListenerS228S0100000_46, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ImageView imageView = ((EditPreviewStickerSceneV2) aUListenerS228S0100000_46.l0).s;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cropFlipIV");
            imageView = null;
        }
        imageView.setAlpha(fFloatValue);
        ImageView imageView3 = ((EditPreviewStickerSceneV2) aUListenerS228S0100000_46.l0).r;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cropRotateIV");
        } else {
            imageView2 = imageView3;
        }
        imageView2.setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$20(AUListenerS228S0100000_46 aUListenerS228S0100000_46, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ImageView imageView = ((EditPreviewStickerSceneV2) aUListenerS228S0100000_46.l0).s;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cropFlipIV");
            imageView = null;
        }
        imageView.setAlpha(fFloatValue);
        ImageView imageView3 = ((EditPreviewStickerSceneV2) aUListenerS228S0100000_46.l0).r;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cropRotateIV");
        } else {
            imageView2 = imageView3;
        }
        imageView2.setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$21(AUListenerS228S0100000_46 aUListenerS228S0100000_46, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        MDLunaMainPlayerFragment mDLunaMainPlayerFragment = (MDLunaMainPlayerFragment) aUListenerS228S0100000_46.l0;
        MDVerticalViewPager mDVerticalViewPager = mDLunaMainPlayerFragment.q;
        if (mDVerticalViewPager != null) {
            mDVerticalViewPager.scrollTo(0, (int) (UIUtils.dip2Px(mDLunaMainPlayerFragment.getContext(), 200.0f) * (1 - animation.getAnimatedFraction())));
        }
    }

    public static final void onAnimationUpdate$22(AUListenerS228S0100000_46 aUListenerS228S0100000_46, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        MDLunaMainPlayerFragment mDLunaMainPlayerFragment = (MDLunaMainPlayerFragment) aUListenerS228S0100000_46.l0;
        MDVerticalViewPager mDVerticalViewPager = mDLunaMainPlayerFragment.q;
        if (mDVerticalViewPager != null) {
            mDVerticalViewPager.scrollTo(0, (int) (UIUtils.dip2Px(mDLunaMainPlayerFragment.getContext(), 200.0f) * animation.getAnimatedFraction()));
        }
    }

    public static final void onAnimationUpdate$24(AUListenerS228S0100000_46 aUListenerS228S0100000_46, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            float fFloatValue = f.floatValue();
            LyricTextView lyricTextView = ((LyricView) aUListenerS228S0100000_46.l0).c;
            if (lyricTextView != null) {
                lyricTextView.setScaleX(fFloatValue);
                lyricTextView.setScaleY(fFloatValue);
            }
        }
    }

    public static final void onAnimationUpdate$25(AUListenerS228S0100000_46 aUListenerS228S0100000_46, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            float fFloatValue = f.floatValue();
            LyricTextView lyricTextView = ((LyricView) aUListenerS228S0100000_46.l0).c;
            if (lyricTextView != null) {
                lyricTextView.setScaleX(fFloatValue);
                lyricTextView.setScaleY(fFloatValue);
            }
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS228S0100000_46 aUListenerS228S0100000_46, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        LearningRefreshLayout learningRefreshLayout = (LearningRefreshLayout) aUListenerS228S0100000_46.l0;
        if (learningRefreshLayout.p != null) {
            Object animatedValue = animation.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            learningRefreshLayout.LJFF(((Integer) animatedValue).intValue(), true);
        }
    }

    public static final void onAnimationUpdate$30(AUListenerS228S0100000_46 aUListenerS228S0100000_46, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        DuetLayoutDragGuide duetLayoutDragGuide = (DuetLayoutDragGuide) aUListenerS228S0100000_46.l0;
        Function2<? super Float, ? super Float, Unit> function2 = duetLayoutDragGuide.k;
        if (function2 != null) {
            Float fValueOf = Float.valueOf(duetLayoutDragGuide.j);
            Object animatedValue = animation.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            function2.invoke(fValueOf, animatedValue);
        }
        Object animatedValue2 = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        duetLayoutDragGuide.c.setTranslationY(((Float) animatedValue2).floatValue() + duetLayoutDragGuide.j);
    }

    public static final void onAnimationUpdate$5(AUListenerS228S0100000_46 aUListenerS228S0100000_46, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        MomentSizeSlider.AnimatorHelper animatorHelper = (MomentSizeSlider.AnimatorHelper) aUListenerS228S0100000_46.l0;
        View view = animatorHelper.LIZ;
        view.setAlpha(fFloatValue);
        animatorHelper.LIZJ = (animatorHelper.LJI * (1 - fFloatValue)) + (fFloatValue * animatorHelper.LJ);
        view.invalidate();
    }

    public static final void onAnimationUpdate$6(AUListenerS228S0100000_46 aUListenerS228S0100000_46, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        MomentSizeSlider.AnimatorHelper animatorHelper = (MomentSizeSlider.AnimatorHelper) aUListenerS228S0100000_46.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        animatorHelper.LIZJ = ((Float) animatedValue).floatValue();
        ((MomentSizeSlider.AnimatorHelper) aUListenerS228S0100000_46.l0).LIZ.invalidate();
    }

    public static final void onAnimationUpdate$7(AUListenerS228S0100000_46 aUListenerS228S0100000_46, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        MomentSizeSlider.AnimatorHelper animatorHelper = (MomentSizeSlider.AnimatorHelper) aUListenerS228S0100000_46.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        animatorHelper.LIZJ = ((Float) animatedValue).floatValue();
        ((MomentSizeSlider.AnimatorHelper) aUListenerS228S0100000_46.l0).LIZ.invalidate();
    }

    public static final void onAnimationUpdate$10(AUListenerS228S0100000_46 aUListenerS228S0100000_46, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        float animatedFraction = animation.getAnimatedFraction();
        if (animatedFraction <= 0.5f) {
            ((MinibarView) aUListenerS228S0100000_46.l0).setAlpha(1 - (2 * animatedFraction));
            if (((MinibarView) aUListenerS228S0100000_46.l0).getAlpha() < 0.0f) {
                ((MinibarView) aUListenerS228S0100000_46.l0).setAlpha(0.0f);
            }
        } else {
            ((MinibarView) aUListenerS228S0100000_46.l0).setAlpha(0.0f);
        }
        MinibarView minibarView = (MinibarView) aUListenerS228S0100000_46.l0;
        minibarView.setTranslationY(minibarView.z * animatedFraction);
    }

    public static final void onAnimationUpdate$9(AUListenerS228S0100000_46 aUListenerS228S0100000_46, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        float animatedFraction = animation.getAnimatedFraction();
        if (animatedFraction <= 0.5f) {
            ((MinibarView) aUListenerS228S0100000_46.l0).setAlpha(2 * animatedFraction);
            if (((MinibarView) aUListenerS228S0100000_46.l0).getAlpha() > 1.0f) {
                ((MinibarView) aUListenerS228S0100000_46.l0).setAlpha(1.0f);
            }
        } else {
            ((MinibarView) aUListenerS228S0100000_46.l0).setAlpha(1.0f);
        }
        MinibarView minibarView = (MinibarView) aUListenerS228S0100000_46.l0;
        minibarView.setTranslationY(minibarView.z * (1 - animatedFraction));
    }

    public static final void onAnimationUpdate$26(AUListenerS228S0100000_46 aUListenerS228S0100000_46, ValueAnimator it) {
        Float f;
        LayerDrawable layerDrawable;
        Drawable drawable;
        Drawable drawable2;
        GradientDrawable gradientDrawable;
        DrawableWrapper drawableWrapper;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            float fFloatValue = f.floatValue();
            SeekbarAnimationController seekbarAnimationController = (SeekbarAnimationController) aUListenerS228S0100000_46.l0;
            seekbarAnimationController.LJIIIIZZ = fFloatValue;
            Drawable progressDrawable = seekbarAnimationController.LIZ.getProgressDrawable();
            if (progressDrawable instanceof LayerDrawable) {
                layerDrawable = (LayerDrawable) progressDrawable;
            } else {
                layerDrawable = null;
            }
            RectF rectF = new RectF(seekbarAnimationController.LJ);
            rectF.inset(0.0f, -(((SeekbarAnimationController.LJIIIZ - SeekbarAnimationController.LJIIJ) / 2.0f) * fFloatValue));
            Rect rect = new Rect(MathKt__MathJVMKt.roundToInt(rectF.left), MathKt__MathJVMKt.roundToInt(rectF.top), MathKt__MathJVMKt.roundToInt(rectF.right), MathKt__MathJVMKt.roundToInt(rectF.bottom));
            if (layerDrawable != null) {
                layerDrawable.setBounds(rect);
            }
            int i = 0;
            do {
                if (layerDrawable != null) {
                    drawable = layerDrawable.getDrawable(i);
                } else {
                    drawable = null;
                }
                if ((drawable instanceof ClipDrawable) && (drawableWrapper = (DrawableWrapper) drawable) != null) {
                    drawable2 = drawableWrapper.getDrawable();
                } else {
                    drawable2 = null;
                }
                if ((drawable2 instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawable2) != null) {
                    float f2 = SeekbarAnimationController.LJIIL;
                    gradientDrawable.setCornerRadius(f2 + ((SeekbarAnimationController.LJIIJJI - f2) * fFloatValue));
                }
                i++;
            } while (i < 2);
            RectF rectF2 = new RectF(seekbarAnimationController.LJFF);
            rectF2.inset(0.0f, -(((SeekbarAnimationController.LJIIIZ - SeekbarAnimationController.LJIIJ) / 2.0f) * fFloatValue));
            seekbarAnimationController.LIZIZ.set(rectF2);
            float f3 = SeekbarAnimationController.LJIILJJIL;
            seekbarAnimationController.LIZJ = f3 + ((SeekbarAnimationController.LJIILIIL - f3) * fFloatValue);
            seekbarAnimationController.LIZ.invalidate();
        }
    }

    public static final void onAnimationUpdate$27(AUListenerS228S0100000_46 aUListenerS228S0100000_46, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        TextView textView = ((C1AM0) aUListenerS228S0100000_46.l0).f;
        CutVideoSpeedViewModel cutVideoSpeedViewModel = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selfAdaptionToast");
            textView = null;
        }
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        textView.setAlpha(((Float) animatedValue).floatValue());
        CutVideoBottomBarViewModel cutVideoBottomBarViewModel = ((C1AM0) aUListenerS228S0100000_46.l0).k;
        if (cutVideoBottomBarViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomBarViewModel");
            cutVideoBottomBarViewModel = null;
        }
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        ((LiveData) cutVideoBottomBarViewModel.a.getValue()).setValue(Float.valueOf(1.0f - ((Float) animatedValue2).floatValue()));
        CutVideoSpeedViewModel cutVideoSpeedViewModel2 = ((C1AM0) aUListenerS228S0100000_46.l0).p;
        if (cutVideoSpeedViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("speedViewModel");
        } else {
            cutVideoSpeedViewModel = cutVideoSpeedViewModel2;
        }
        Object animatedValue3 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
        ((LiveData) cutVideoSpeedViewModel.b.getValue()).setValue(Float.valueOf(1.0f - ((Float) animatedValue3).floatValue()));
    }

    public static final void onAnimationUpdate$28(AUListenerS228S0100000_46 aUListenerS228S0100000_46, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        TextView textView = ((C1AM0) aUListenerS228S0100000_46.l0).f;
        CutVideoSpeedViewModel cutVideoSpeedViewModel = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selfAdaptionToast");
            textView = null;
        }
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        textView.setAlpha(((Float) animatedValue).floatValue());
        CutVideoBottomBarViewModel cutVideoBottomBarViewModel = ((C1AM0) aUListenerS228S0100000_46.l0).k;
        if (cutVideoBottomBarViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomBarViewModel");
            cutVideoBottomBarViewModel = null;
        }
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        ((LiveData) cutVideoBottomBarViewModel.a.getValue()).setValue(Float.valueOf(1.0f - ((Float) animatedValue2).floatValue()));
        CutVideoSpeedViewModel cutVideoSpeedViewModel2 = ((C1AM0) aUListenerS228S0100000_46.l0).p;
        if (cutVideoSpeedViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("speedViewModel");
        } else {
            cutVideoSpeedViewModel = cutVideoSpeedViewModel2;
        }
        Object animatedValue3 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
        ((LiveData) cutVideoSpeedViewModel.b.getValue()).setValue(Float.valueOf(1.0f - ((Float) animatedValue3).floatValue()));
    }

    public static final void onAnimationUpdate$29(AUListenerS228S0100000_46 aUListenerS228S0100000_46, ValueAnimator animation) {
        int iLLLLL;
        int iLLLLL2;
        float f;
        Intrinsics.checkNotNullParameter(animation, "animation");
        C2182241ALz c2182241ALz = (C2182241ALz) aUListenerS228S0100000_46.l0;
        C2181861AKn c2181861AKn = c2182241ALz.a;
        if (c2181861AKn != null) {
            iLLLLL = c2181861AKn.LLLLL(c2182241ALz.LLJJJ(), ((C2182241ALz) aUListenerS228S0100000_46.l0).B);
        } else {
            iLLLLL = 0;
        }
        C2182241ALz c2182241ALz2 = (C2182241ALz) aUListenerS228S0100000_46.l0;
        C2181861AKn c2181861AKn2 = c2182241ALz2.a;
        if (c2181861AKn2 != null) {
            iLLLLL2 = c2181861AKn2.LLLLL(c2182241ALz2.LLJJJ(), ((C2182241ALz) aUListenerS228S0100000_46.l0).C);
        } else {
            iLLLLL2 = 0;
        }
        View view = null;
        if (iLLLLL == -1) {
            if (iLLLLL2 == -1) {
                View view2 = ((C2182241ALz) aUListenerS228S0100000_46.l0).g;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("animTabDot");
                    view2 = null;
                }
                view2.setTranslationX(0.0f);
                View view3 = ((C2182241ALz) aUListenerS228S0100000_46.l0).g;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("animTabDot");
                } else {
                    view = view3;
                }
                view.setVisibility(4);
                return;
            }
        } else if (iLLLLL >= 0 && iLLLLL2 >= 0) {
            View view4 = ((C2182241ALz) aUListenerS228S0100000_46.l0).g;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("animTabDot");
                view4 = null;
            }
            view4.setVisibility(0);
            Object animatedValue = animation.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue = (((Float) animatedValue).floatValue() * (iLLLLL2 - iLLLLL)) + iLLLLL;
            View view5 = ((C2182241ALz) aUListenerS228S0100000_46.l0).g;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("animTabDot");
                view5 = null;
            }
            View view6 = ((C2182241ALz) aUListenerS228S0100000_46.l0).g;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("animTabDot");
            } else {
                view = view6;
            }
            view5.setX(fFloatValue - (view.getMeasuredWidth() / 2));
            return;
        }
        View view7 = ((C2182241ALz) aUListenerS228S0100000_46.l0).g;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("animTabDot");
            view7 = null;
        }
        view7.setVisibility(0);
        View view8 = ((C2182241ALz) aUListenerS228S0100000_46.l0).g;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("animTabDot");
            view8 = null;
        }
        if (iLLLLL2 == -1) {
            f = iLLLLL;
        } else {
            f = iLLLLL2;
        }
        View view9 = ((C2182241ALz) aUListenerS228S0100000_46.l0).g;
        if (view9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("animTabDot");
        } else {
            view = view9;
        }
        view8.setX(f - (view.getMeasuredWidth() / 2));
    }
}
