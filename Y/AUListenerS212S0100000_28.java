package Y;

import X.C1307500k1J;
import X.C1307530k1M;
import X.C1312720k9j;
import X.C1319170kK8;
import X.C1319220kKD;
import X.C1322290kPA;
import X.C1333720khb;
import X.C1333730khc;
import X.C1333750khe;
import X.C1333760khf;
import X.C1345080kzv;
import X.C1349740l7R;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.xr.floating.XrFloatingWindowView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.widget.scrollablelayout.ScrollableLayout;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.view.HalfPopupSlider;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.view.TimeManagerSlider;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.widget.FeedMusicCoverInvisibleAnimOpt;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedMusicCoverPresenterNew;
import com.ss.android.ugc.aweme.feed.ui.musiccover.MusicCoverView;
import com.ss.android.ugc.aweme.feed.widget.feedbottommusicanchor.controller.musicact.MusicActivityController;
import com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.music.uipack.adapter.viewholder.ChooseMusicGeneralViewHolder;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenLandscapePlayControlWidgetView;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.teen.search.ui.VoiceInputDialog;
import com.ss.android.ugc.aweme.tools.external.hometab.bottom.PublishButton;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class AUListenerS212S0100000_28 implements ValueAnimator.AnimatorUpdateListener {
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
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                onAnimationUpdate$41(this, valueAnimator);
                break;
        }
    }

    public AUListenerS212S0100000_28(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$0(AUListenerS212S0100000_28 aUListenerS212S0100000_28, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((XrFloatingWindowView.XrFloatingDisplayView) aUListenerS212S0100000_28.l0).setAlpha(it.getAnimatedFraction());
    }

    public static final void onAnimationUpdate$1(AUListenerS212S0100000_28 aUListenerS212S0100000_28, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ((ScrollableLayout) aUListenerS212S0100000_28.l0).scrollTo(0, ((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$2(AUListenerS212S0100000_28 aUListenerS212S0100000_28, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ((ScrollableLayout) aUListenerS212S0100000_28.l0).scrollTo(0, ((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$23(AUListenerS212S0100000_28 aUListenerS212S0100000_28, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        C1322290kPA c1322290kPA = (C1322290kPA) aUListenerS212S0100000_28.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        c1322290kPA.LIZIZ = ((Float) animatedValue).floatValue();
        c1322290kPA.invalidateSelf();
    }

    public static final void onAnimationUpdate$24(AUListenerS212S0100000_28 aUListenerS212S0100000_28, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        C1322290kPA c1322290kPA = (C1322290kPA) aUListenerS212S0100000_28.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        c1322290kPA.LIZIZ = ((Float) animatedValue).floatValue();
        c1322290kPA.invalidateSelf();
    }

    public static final void onAnimationUpdate$26(AUListenerS212S0100000_28 aUListenerS212S0100000_28, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ((VerticalViewPager) aUListenerS212S0100000_28.l0).scrollTo(0, ((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$28(AUListenerS212S0100000_28 aUListenerS212S0100000_28, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((C1319220kKD) aUListenerS212S0100000_28.l0).LJI.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$3(AUListenerS212S0100000_28 aUListenerS212S0100000_28, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((HalfPopupSlider) aUListenerS212S0100000_28.l0).LIZLLL(((Float) animatedValue).floatValue(), false);
    }

    public static final void onAnimationUpdate$31(AUListenerS212S0100000_28 aUListenerS212S0100000_28, ValueAnimator valueAnimator) {
        ((AnimatedDrawable2) aUListenerS212S0100000_28.l0).setLevel(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }

    public static final void onAnimationUpdate$40(AUListenerS212S0100000_28 aUListenerS212S0100000_28, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((C1312720k9j) aUListenerS212S0100000_28.l0).i;
        if (view != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setRotation(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$8(AUListenerS212S0100000_28 aUListenerS212S0100000_28, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((C1319170kK8) aUListenerS212S0100000_28.l0).LIZ.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$9(AUListenerS212S0100000_28 aUListenerS212S0100000_28, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((C1319170kK8) aUListenerS212S0100000_28.l0).LIZ.setTranslationY(-((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$10(AUListenerS212S0100000_28 aUListenerS212S0100000_28, ValueAnimator valueAnimator) {
        ((ViewGroup.MarginLayoutParams) ((C1345080kzv) aUListenerS212S0100000_28.l0).l.getLayoutParams()).rightMargin = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        ((C1345080kzv) aUListenerS212S0100000_28.l0).l.requestLayout();
    }

    public static final void onAnimationUpdate$11(AUListenerS212S0100000_28 aUListenerS212S0100000_28, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        DmtTextView dmtTextView = ((C1349740l7R) aUListenerS212S0100000_28.l0).c;
        ImageView imageView = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mText");
            dmtTextView = null;
        }
        dmtTextView.setAlpha(fFloatValue);
        ImageView imageView2 = ((C1349740l7R) aUListenerS212S0100000_28.l0).d;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mImage");
        } else {
            imageView = imageView2;
        }
        imageView.setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$13(AUListenerS212S0100000_28 aUListenerS212S0100000_28, ValueAnimator it) {
        int iIntValue;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        View view = ((MusicActivityController) aUListenerS212S0100000_28.l0).LJIIJJI;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.leftMargin = iIntValue;
                view.requestLayout();
            }
        }
    }

    public static final void onAnimationUpdate$18(AUListenerS212S0100000_28 aUListenerS212S0100000_28, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ((ChooseMusicGeneralViewHolder) aUListenerS212S0100000_28.l0).x.getLayoutParams().height = ((Integer) animatedValue).intValue();
    }

    public static final void onAnimationUpdate$19(AUListenerS212S0100000_28 aUListenerS212S0100000_28, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ((ChooseMusicGeneralViewHolder) aUListenerS212S0100000_28.l0).x.getLayoutParams().height = ((Integer) animatedValue).intValue();
    }

    public static final void onAnimationUpdate$22(AUListenerS212S0100000_28 aUListenerS212S0100000_28, ValueAnimator animation) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        View view = ((TeenLandscapePlayControlWidgetView) aUListenerS212S0100000_28.l0).k;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
        View view2 = ((TeenLandscapePlayControlWidgetView) aUListenerS212S0100000_28.l0).f12918J;
        if (view2 != null) {
            view2.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$25(AUListenerS212S0100000_28 aUListenerS212S0100000_28, ValueAnimator animation) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        View view = ((TeenLandscapePlayControlWidgetView) aUListenerS212S0100000_28.l0).k;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
        View view2 = ((TeenLandscapePlayControlWidgetView) aUListenerS212S0100000_28.l0).f12918J;
        if (view2 != null) {
            view2.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$27(AUListenerS212S0100000_28 aUListenerS212S0100000_28, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (animation.getAnimatedFraction() > 0.0f) {
            UiExtKt.LJJIFFI(((VoiceInputDialog) aUListenerS212S0100000_28.l0).findViewById(R.id.r_g), false);
            ((LottieAnimationView) ((VoiceInputDialog) aUListenerS212S0100000_28.l0).findViewById(R.id.bvg)).removeUpdateListener(aUListenerS212S0100000_28);
        }
    }

    public static final void onAnimationUpdate$29(AUListenerS212S0100000_28 aUListenerS212S0100000_28, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((C1319220kKD) aUListenerS212S0100000_28.l0).LJFF.setAlpha(fFloatValue);
        ((C1319220kKD) aUListenerS212S0100000_28.l0).LIZIZ.setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$30(AUListenerS212S0100000_28 aUListenerS212S0100000_28, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup viewGroup = ((C1333750khe) aUListenerS212S0100000_28.l0).a;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mItemMusicQuickRecordGuideLayout");
            viewGroup = null;
        }
        C1333760khf c1333760khf = C1333750khe.c;
        c1333760khf.getClass();
        int i = (C1333750khe.e * 260) / 375;
        c1333760khf.getClass();
        UIUtils.updateLayout(viewGroup, i, (int) (((int) C1333750khe.f) * fFloatValue));
    }

    public static final void onAnimationUpdate$33(AUListenerS212S0100000_28 aUListenerS212S0100000_28, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = 1.0f - (((Float) animatedValue).floatValue() * 0.4f);
        TextView mTabTitle = ((C1307530k1M) aUListenerS212S0100000_28.l0).getMTabTitle();
        if (mTabTitle != null) {
            mTabTitle.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$36(AUListenerS212S0100000_28 aUListenerS212S0100000_28, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = 1.0f - (((Float) animatedValue).floatValue() * 0.4f);
        TextView mTabTitle = ((C1307500k1J) aUListenerS212S0100000_28.l0).getMTabTitle();
        if (mTabTitle != null) {
            mTabTitle.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$4(AUListenerS212S0100000_28 aUListenerS212S0100000_28, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        HalfPopupSlider halfPopupSlider = (HalfPopupSlider) aUListenerS212S0100000_28.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        halfPopupSlider.h = ((Float) animatedValue).floatValue();
        ViewCompat.postInvalidateOnAnimation((HalfPopupSlider) aUListenerS212S0100000_28.l0);
    }

    public static final void onAnimationUpdate$41(AUListenerS212S0100000_28 aUListenerS212S0100000_28, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup viewGroup = ((C1333730khc) aUListenerS212S0100000_28.l0).a;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mItemMusicQuickRecordGuideLayout");
            viewGroup = null;
        }
        C1333720khb c1333720khb = C1333730khc.d;
        c1333720khb.getClass();
        int i = (C1333730khc.f * 260) / 375;
        c1333720khb.getClass();
        UIUtils.updateLayout(viewGroup, i, (int) (((int) C1333730khc.g) * fFloatValue));
    }

    public static final void onAnimationUpdate$5(AUListenerS212S0100000_28 aUListenerS212S0100000_28, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        HalfPopupSlider halfPopupSlider = (HalfPopupSlider) aUListenerS212S0100000_28.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        halfPopupSlider.z = ((Float) animatedValue).floatValue();
        ViewCompat.postInvalidateOnAnimation((HalfPopupSlider) aUListenerS212S0100000_28.l0);
    }

    public static final void onAnimationUpdate$6(AUListenerS212S0100000_28 aUListenerS212S0100000_28, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        TimeManagerSlider timeManagerSlider = (TimeManagerSlider) aUListenerS212S0100000_28.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        timeManagerSlider.h = ((Float) animatedValue).floatValue();
        ViewCompat.postInvalidateOnAnimation((TimeManagerSlider) aUListenerS212S0100000_28.l0);
    }

    public static final void onAnimationUpdate$7(AUListenerS212S0100000_28 aUListenerS212S0100000_28, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((C1319170kK8) aUListenerS212S0100000_28.l0).LIZIZ.setAlpha(fFloatValue);
        ((C1319170kK8) aUListenerS212S0100000_28.l0).LIZJ.setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$14(AUListenerS212S0100000_28 aUListenerS212S0100000_28, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FrameLayout frameLayout = (FrameLayout) aUListenerS212S0100000_28.l0;
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        if (layoutParams != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue = ((Float) animatedValue).floatValue();
            SearchShareFragment.Companion.getClass();
            layoutParams.width = (int) (fFloatValue * SearchShareFragment.DP_46);
        } else {
            layoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
        FrameLayout frameLayout2 = (FrameLayout) aUListenerS212S0100000_28.l0;
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        frameLayout2.setAlpha(((Float) animatedValue2).floatValue());
    }

    public static final void onAnimationUpdate$16(AUListenerS212S0100000_28 aUListenerS212S0100000_28, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FrameLayout frameLayout = (FrameLayout) aUListenerS212S0100000_28.l0;
        if (frameLayout != null) {
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            if (layoutParams != null) {
                Object animatedValue = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) animatedValue).floatValue();
                SearchShareFragment.Companion.getClass();
                layoutParams.width = (int) (fFloatValue * SearchShareFragment.DP_46);
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
        }
        FrameLayout frameLayout2 = (FrameLayout) aUListenerS212S0100000_28.l0;
        if (frameLayout2 != null) {
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            frameLayout2.setAlpha(((Float) animatedValue2).floatValue());
        }
    }

    public static final void onAnimationUpdate$20(AUListenerS212S0100000_28 aUListenerS212S0100000_28, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        int iIntValue = ((Number) ((ChooseMusicGeneralViewHolder) aUListenerS212S0100000_28.l0).K.getValue()).intValue();
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup.LayoutParams layoutParams = ((ChooseMusicGeneralViewHolder) aUListenerS212S0100000_28.l0).q.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolder = (ChooseMusicGeneralViewHolder) aUListenerS212S0100000_28.l0;
        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = (int) (chooseMusicGeneralViewHolder.H + ((iIntValue - r0) * fFloatValue));
        chooseMusicGeneralViewHolder.q.requestLayout();
        ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolder2 = (ChooseMusicGeneralViewHolder) aUListenerS212S0100000_28.l0;
        DmtTextView dmtTextView = chooseMusicGeneralViewHolder2.r;
        float f = chooseMusicGeneralViewHolder2.I;
        dmtTextView.setAlpha(f + (fFloatValue * (0.0f - f)));
    }

    public static final void onAnimationUpdate$21(AUListenerS212S0100000_28 aUListenerS212S0100000_28, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        int iIntValue = ((Number) ((ChooseMusicGeneralViewHolder) aUListenerS212S0100000_28.l0).f11382J.getValue()).intValue();
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup.LayoutParams layoutParams = ((ChooseMusicGeneralViewHolder) aUListenerS212S0100000_28.l0).q.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolder = (ChooseMusicGeneralViewHolder) aUListenerS212S0100000_28.l0;
        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = (int) (chooseMusicGeneralViewHolder.H + ((iIntValue - r0) * fFloatValue));
        chooseMusicGeneralViewHolder.q.requestLayout();
        ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolder2 = (ChooseMusicGeneralViewHolder) aUListenerS212S0100000_28.l0;
        DmtTextView dmtTextView = chooseMusicGeneralViewHolder2.r;
        float f = chooseMusicGeneralViewHolder2.I;
        dmtTextView.setAlpha(f + (fFloatValue * (1.0f - f)));
    }

    public static final void onAnimationUpdate$32(AUListenerS212S0100000_28 aUListenerS212S0100000_28, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        if (fFloatValue <= 0.66f) {
            float f = (fFloatValue / 0.66f) * 0.04f;
            TextView mTabTitle = ((C1307530k1M) aUListenerS212S0100000_28.l0).getMTabTitle();
            if (mTabTitle != null) {
                mTabTitle.setScaleX(f + 1.0f);
            }
            TextView mTabTitle2 = ((C1307530k1M) aUListenerS212S0100000_28.l0).getMTabTitle();
            if (mTabTitle2 != null) {
                mTabTitle2.setScaleY(f + 1.0f);
            }
        } else {
            float f2 = ((fFloatValue - 0.66f) / 0.33f) * 0.04f;
            TextView mTabTitle3 = ((C1307530k1M) aUListenerS212S0100000_28.l0).getMTabTitle();
            if (mTabTitle3 != null) {
                mTabTitle3.setScaleX(1.04f - f2);
            }
            TextView mTabTitle4 = ((C1307530k1M) aUListenerS212S0100000_28.l0).getMTabTitle();
            if (mTabTitle4 != null) {
                mTabTitle4.setScaleY(1.04f - f2);
            }
        }
        float f3 = (fFloatValue * 0.4f) + 0.6f;
        TextView mTabTitle5 = ((C1307530k1M) aUListenerS212S0100000_28.l0).getMTabTitle();
        if (mTabTitle5 != null) {
            mTabTitle5.setAlpha(f3);
        }
    }

    public static final void onAnimationUpdate$34(AUListenerS212S0100000_28 aUListenerS212S0100000_28, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        TextView mTabTitle = ((C1307530k1M) aUListenerS212S0100000_28.l0).getMTabTitle();
        if (mTabTitle != null) {
            mTabTitle.setScaleX(fFloatValue);
        }
        TextView mTabTitle2 = ((C1307530k1M) aUListenerS212S0100000_28.l0).getMTabTitle();
        if (mTabTitle2 != null) {
            mTabTitle2.setScaleY(fFloatValue);
        }
        C1307530k1M c1307530k1M = (C1307530k1M) aUListenerS212S0100000_28.l0;
        if (!c1307530k1M.c) {
            TextView mTabTitle3 = c1307530k1M.getMTabTitle();
            if (mTabTitle3 != null) {
                mTabTitle3.setAlpha(fFloatValue * 0.6f);
                return;
            }
            return;
        }
        TextView mTabTitle4 = c1307530k1M.getMTabTitle();
        if (mTabTitle4 == null) {
            return;
        }
        mTabTitle4.setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$35(AUListenerS212S0100000_28 aUListenerS212S0100000_28, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        if (fFloatValue <= 0.66f) {
            float f = (fFloatValue / 0.66f) * 0.04f;
            TextView mTabTitle = ((C1307500k1J) aUListenerS212S0100000_28.l0).getMTabTitle();
            if (mTabTitle != null) {
                mTabTitle.setScaleX(f + 1.0f);
            }
            TextView mTabTitle2 = ((C1307500k1J) aUListenerS212S0100000_28.l0).getMTabTitle();
            if (mTabTitle2 != null) {
                mTabTitle2.setScaleY(f + 1.0f);
            }
        } else {
            float f2 = ((fFloatValue - 0.66f) / 0.33f) * 0.04f;
            TextView mTabTitle3 = ((C1307500k1J) aUListenerS212S0100000_28.l0).getMTabTitle();
            if (mTabTitle3 != null) {
                mTabTitle3.setScaleX(1.04f - f2);
            }
            TextView mTabTitle4 = ((C1307500k1J) aUListenerS212S0100000_28.l0).getMTabTitle();
            if (mTabTitle4 != null) {
                mTabTitle4.setScaleY(1.04f - f2);
            }
        }
        float f3 = (fFloatValue * 0.4f) + 0.6f;
        TextView mTabTitle5 = ((C1307500k1J) aUListenerS212S0100000_28.l0).getMTabTitle();
        if (mTabTitle5 != null) {
            mTabTitle5.setAlpha(f3);
        }
    }

    public static final void onAnimationUpdate$37(AUListenerS212S0100000_28 aUListenerS212S0100000_28, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ImageView refreshTab = ((C1307500k1J) aUListenerS212S0100000_28.l0).getRefreshTab();
        if (refreshTab != null) {
            refreshTab.setScaleX(1.0f - fFloatValue);
        }
        ImageView refreshTab2 = ((C1307500k1J) aUListenerS212S0100000_28.l0).getRefreshTab();
        if (refreshTab2 != null) {
            refreshTab2.setScaleY(1.0f - fFloatValue);
        }
        ImageView refreshTab3 = ((C1307500k1J) aUListenerS212S0100000_28.l0).getRefreshTab();
        if (refreshTab3 != null) {
            refreshTab3.setAlpha(1.0f - fFloatValue);
        }
    }

    public static final void onAnimationUpdate$38(AUListenerS212S0100000_28 aUListenerS212S0100000_28, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        TextView mTabTitle = ((C1307500k1J) aUListenerS212S0100000_28.l0).getMTabTitle();
        if (mTabTitle != null) {
            mTabTitle.setScaleX(fFloatValue);
        }
        TextView mTabTitle2 = ((C1307500k1J) aUListenerS212S0100000_28.l0).getMTabTitle();
        if (mTabTitle2 != null) {
            mTabTitle2.setScaleY(fFloatValue);
        }
        C1307500k1J c1307500k1J = (C1307500k1J) aUListenerS212S0100000_28.l0;
        if (!c1307500k1J.c) {
            TextView mTabTitle3 = c1307500k1J.getMTabTitle();
            if (mTabTitle3 != null) {
                mTabTitle3.setAlpha(fFloatValue * 0.6f);
                return;
            }
            return;
        }
        TextView mTabTitle4 = c1307500k1J.getMTabTitle();
        if (mTabTitle4 == null) {
            return;
        }
        mTabTitle4.setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$39(AUListenerS212S0100000_28 aUListenerS212S0100000_28, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View refreshTab = ((PublishButton) aUListenerS212S0100000_28.l0).getRefreshTab();
        if (fFloatValue <= 0.66f) {
            float f = (fFloatValue / 0.66f) * 0.04f;
            if (refreshTab != null) {
                refreshTab.setScaleX(f + 1.0f);
                refreshTab.setScaleY(f + 1.0f);
                return;
            }
            return;
        }
        float f2 = ((fFloatValue - 0.66f) / 0.33f) * 0.04f;
        if (refreshTab == null) {
            return;
        }
        refreshTab.setScaleX(1.04f - f2);
        refreshTab.setScaleY(1.04f - f2);
    }

    public static final void onAnimationUpdate$12(AUListenerS212S0100000_28 aUListenerS212S0100000_28, ValueAnimator animation) {
        Float f;
        View view;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            float fFloatValue = f.floatValue();
            long jCurrentTimeMillis = System.currentTimeMillis();
            FeedMusicCoverPresenterNew feedMusicCoverPresenterNew = (FeedMusicCoverPresenterNew) aUListenerS212S0100000_28.l0;
            if (jCurrentTimeMillis - feedMusicCoverPresenterNew.z > feedMusicCoverPresenterNew.N) {
                feedMusicCoverPresenterNew.z = jCurrentTimeMillis;
                Lazy lazy = FeedMusicCoverInvisibleAnimOpt.LIZ;
                if (((Boolean) FeedMusicCoverInvisibleAnimOpt.LIZ.getValue()).booleanValue()) {
                    ViewGroup viewGroup = ((FeedMusicCoverPresenterNew) aUListenerS212S0100000_28.l0).F;
                    if (viewGroup != null && !ViewExtensionsKt.isVisibile(viewGroup)) {
                        return;
                    }
                    MusicCoverView musicCoverView = ((FeedMusicCoverPresenterNew) aUListenerS212S0100000_28.l0).I;
                    if (musicCoverView != null && !ViewExtensionsKt.isVisibile(musicCoverView) && (view = ((FeedMusicCoverPresenterNew) aUListenerS212S0100000_28.l0).f10039J) != null && !ViewExtensionsKt.isVisibile(view)) {
                        return;
                    }
                    ViewGroup viewGroup2 = ((FeedMusicCoverPresenterNew) aUListenerS212S0100000_28.l0).F;
                    if (viewGroup2 != null && viewGroup2.getTranslationX() < -40.0f) {
                        return;
                    }
                }
                ViewGroup viewGroup3 = ((FeedMusicCoverPresenterNew) aUListenerS212S0100000_28.l0).F;
                if (viewGroup3 != null) {
                    viewGroup3.setRotation(fFloatValue);
                }
            }
        }
    }

    public static final void onAnimationUpdate$15(AUListenerS212S0100000_28 aUListenerS212S0100000_28, ValueAnimator it) {
        ViewParent parent;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        SearchShareFragment searchShareFragment = (SearchShareFragment) aUListenerS212S0100000_28.l0;
        if (searchShareFragment.enableFragmentHeightConstants) {
            iIntValue = searchShareFragment.getINIT_HEIGHT();
        }
        EnterRelationParams mEnterRelationParams = ((SearchShareFragment) aUListenerS212S0100000_28.l0).getMEnterRelationParams();
        boolean z = true;
        if (mEnterRelationParams != null && mEnterRelationParams.f10891J) {
            ((SearchShareFragment) aUListenerS212S0100000_28.l0).setPeekHeight(iIntValue);
        } else {
            ViewGroup bottomSheetContentView = ((SearchShareFragment) aUListenerS212S0100000_28.l0).getBottomSheetContentView();
            if (bottomSheetContentView != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomSheetContentView, R.id.pl3)) != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
                layoutParams.height = iIntValue;
            }
            ViewGroup bottomSheetContentView2 = ((SearchShareFragment) aUListenerS212S0100000_28.l0).getBottomSheetContentView();
            View view = null;
            if (bottomSheetContentView2 != null) {
                parent = bottomSheetContentView2.getParent();
            } else {
                parent = null;
            }
            if (parent instanceof View) {
                view = (View) parent;
            }
            BottomSheetBehavior.from(view).setPeekHeight(iIntValue);
        }
        ((SearchShareFragment) aUListenerS212S0100000_28.l0).setMHeight(iIntValue);
        SearchShareFragment searchShareFragment2 = (SearchShareFragment) aUListenerS212S0100000_28.l0;
        if (searchShareFragment2.getMHeight() == ((SearchShareFragment) aUListenerS212S0100000_28.l0).getINIT_HEIGHT()) {
            z = false;
        }
        searchShareFragment2.mAnimRunning = z;
    }

    public static final void onAnimationUpdate$17(AUListenerS212S0100000_28 aUListenerS212S0100000_28, ValueAnimator it) {
        ViewParent parent;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        SearchShareFragment searchShareFragment = (SearchShareFragment) aUListenerS212S0100000_28.l0;
        if (searchShareFragment.enableFragmentHeightConstants) {
            iIntValue = searchShareFragment.getINIT_HEIGHT();
        }
        EnterRelationParams mEnterRelationParams = ((SearchShareFragment) aUListenerS212S0100000_28.l0).getMEnterRelationParams();
        boolean z = false;
        if (mEnterRelationParams != null && mEnterRelationParams.f10891J) {
            ((SearchShareFragment) aUListenerS212S0100000_28.l0).setPeekHeight(iIntValue);
        } else {
            ViewGroup bottomSheetContentView = ((SearchShareFragment) aUListenerS212S0100000_28.l0).getBottomSheetContentView();
            if (bottomSheetContentView != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomSheetContentView, R.id.pl3)) != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
                layoutParams.height = iIntValue;
            }
            ViewGroup bottomSheetContentView2 = ((SearchShareFragment) aUListenerS212S0100000_28.l0).getBottomSheetContentView();
            View view = null;
            if (bottomSheetContentView2 != null) {
                parent = bottomSheetContentView2.getParent();
            } else {
                parent = null;
            }
            if (parent instanceof View) {
                view = (View) parent;
            }
            BottomSheetBehavior.from(view).setPeekHeight(iIntValue);
        }
        SearchShareFragment searchShareFragment2 = (SearchShareFragment) aUListenerS212S0100000_28.l0;
        searchShareFragment2.mAnimRunning = true;
        searchShareFragment2.setMHeight(iIntValue);
        SearchShareFragment searchShareFragment3 = (SearchShareFragment) aUListenerS212S0100000_28.l0;
        if (searchShareFragment3.getMHeight() != ((SearchShareFragment) aUListenerS212S0100000_28.l0).getSearchHeight()) {
            z = true;
        }
        searchShareFragment3.mAnimRunning = z;
    }
}
