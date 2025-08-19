package Y;

import X.C047S;
import X.C099H;
import X.C1033960cu7;
import X.C1044620dBJ;
import X.C149I;
import X.RunnableC1034040cuF;
import X.RunnableC1034050cuG;
import X.ViewOnClickListenerC1726870uvi;
import X.ViewOnLongClickListenerC1078020e3B;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.landscape.gallery.LandscapePhotosGalleryLayout;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.pinch.bar.PinchVisualSearchPresenter;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.base.ui.anchor.BaseAnimateAnchor;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.FoldableViewComponent;
import com.ss.android.ugc.aweme.comment.audiocomment.keyboard.AudioRecordAnimView;
import com.ss.android.ugc.aweme.comment.keyboard.fragment.PortraitKeyboardFragment;
import com.ss.android.ugc.aweme.comment.keyboard.ref.CommentKeyboardFragmentPanel;
import com.ss.android.ugc.aweme.comment.ui.diggbury.view.BuryView2;
import com.ss.android.ugc.aweme.comment.ui.immersive.ImmerseFullWrapper;
import com.ss.android.ugc.aweme.commentfeed.animate.CommentFeedAnimate;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.page.markpage.MarkDialogFragment;
import com.ss.android.ugc.aweme.commercialize.views.HeaderFrameLayout;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.long_press_panel.impl.LongPressPanelFragmentImpl;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelContext;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelViewModel;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.CircleProgressView;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.IMContactDescItemLayout;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.OptionDescItemLayout;
import com.ss.android.ugc.aweme.hotspot.discuss.view.HotSpotDiscussView;
import com.ss.android.ugc.aweme.im.feedguide.unreadshare.CommentBottomInputPresenter;
import com.ss.android.ugc.aweme.keyboard.KeyboardFragment;
import com.ss.android.ugc.aweme.pinch.inner.presenter.PinchSlidesButtonBarPresenter;
import com.ss.android.ugc.aweme.social.at.ui.CommentAtSearchLayout;
import com.ss.android.ugc.aweme.views.MentionTextView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class AUListenerS209S0100000_24 implements ValueAnimator.AnimatorUpdateListener {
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
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                onAnimationUpdate$42(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                onAnimationUpdate$43(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                onAnimationUpdate$44(this, valueAnimator);
                break;
        }
    }

    public AUListenerS209S0100000_24(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$13(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        View view = ((PortraitKeyboardFragment) aUListenerS209S0100000_24.l0).d;
        if (view != null) {
            Object animatedValue = animator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            view.setBackgroundColor(((Integer) animatedValue).intValue());
        }
    }

    public static final void onAnimationUpdate$15(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        View view = ((CommentKeyboardFragmentPanel) aUListenerS209S0100000_24.l0).containerView;
        if (view != null) {
            Object animatedValue = animator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            view.setBackgroundColor(((Integer) animatedValue).intValue());
        }
    }

    public static final void onAnimationUpdate$16(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ImmerseFullWrapper immerseFullWrapper = (ImmerseFullWrapper) aUListenerS209S0100000_24.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        immerseFullWrapper.LJII(((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$19(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SmartImageView smartImageView = ((CommentFeedAnimate) aUListenerS209S0100000_24.l0).LIZJ;
        if (smartImageView != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            smartImageView.setTranslationX(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$20(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SmartImageView smartImageView = ((CommentFeedAnimate) aUListenerS209S0100000_24.l0).LIZJ;
        if (smartImageView != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            smartImageView.setTranslationY(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$21(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((MarkDialogFragment) aUListenerS209S0100000_24.l0).onOffset(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$22(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((MarkDialogFragment) aUListenerS209S0100000_24.l0).onOffset(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$23(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        HeaderFrameLayout headerFrameLayout = (HeaderFrameLayout) aUListenerS209S0100000_24.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        headerFrameLayout.setScrollOffset(((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$24(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        HeaderFrameLayout headerFrameLayout = (HeaderFrameLayout) aUListenerS209S0100000_24.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        headerFrameLayout.setScrollOffset(((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$34(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        MentionTextView mentionTextView = ((ViewOnLongClickListenerC1078020e3B) aUListenerS209S0100000_24.l0).e;
        if (mentionTextView != null) {
            Object animatedValue = anim.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            mentionTextView.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$35(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        MentionTextView mentionTextView = ((ViewOnLongClickListenerC1078020e3B) aUListenerS209S0100000_24.l0).n;
        if (mentionTextView != null) {
            Object animatedValue = anim.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            mentionTextView.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$36(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        MentionTextView mentionTextView = ((ViewOnLongClickListenerC1078020e3B) aUListenerS209S0100000_24.l0).e;
        if (mentionTextView != null) {
            Object animatedValue = anim.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            mentionTextView.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$41(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator valueAnimator) {
        C1033960cu7 c1033960cu7 = (C1033960cu7) aUListenerS209S0100000_24.l0;
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        c1033960cu7.setScrollOffset(((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$42(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator valueAnimator) {
        C1033960cu7 c1033960cu7 = (C1033960cu7) aUListenerS209S0100000_24.l0;
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        c1033960cu7.setScrollOffset(((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$0(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            float fFloatValue = f.floatValue();
            ViewGroup viewGroup = ((C149I) aUListenerS209S0100000_24.l0).LJI;
            if (viewGroup != null) {
                viewGroup.setTranslationY(C047S.LIZ(300) * fFloatValue);
            }
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            float fFloatValue = f.floatValue();
            ViewGroup viewGroup = ((C149I) aUListenerS209S0100000_24.l0).LJI;
            if (viewGroup != null) {
                viewGroup.setTranslationY(C047S.LIZ(300) * fFloatValue);
            }
        }
    }

    public static final void onAnimationUpdate$11(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        FoldableViewComponent foldableViewComponent = (FoldableViewComponent) aUListenerS209S0100000_24.l0;
        Object animatedValue = anim.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        Iterator it = ((ArrayList) foldableViewComponent.LJII).iterator();
        while (it.hasNext()) {
            ((View) it.next()).setAlpha(fFloatValue);
        }
        foldableViewComponent.LJJIJ(fFloatValue);
    }

    public static final void onAnimationUpdate$12(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((AudioRecordAnimView) aUListenerS209S0100000_24.l0).setBgColorWhenExit(((Float) animatedValue).floatValue());
        ((AudioRecordAnimView) aUListenerS209S0100000_24.l0).invalidate();
    }

    public static final void onAnimationUpdate$14(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (animation.getAnimatedFraction() > 0.4f) {
            View view = ((PortraitKeyboardFragment) aUListenerS209S0100000_24.l0).getView();
            if (view != null) {
                view.setVisibility(0);
            }
            animation.cancel();
        }
    }

    public static final void onAnimationUpdate$17(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator it) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(it, "it");
        SmartImageView smartImageView = ((CommentFeedAnimate) aUListenerS209S0100000_24.l0).LIZJ;
        if (smartImageView != null) {
            layoutParams = smartImageView.getLayoutParams();
            if (layoutParams != null) {
                Object animatedValue = it.getAnimatedValue();
                Intrinsics.checkNotNullExpressionValue(animatedValue, "getAnimatedValue(...)");
                Integer numLIZ = C099H.LIZ(animatedValue);
                Intrinsics.checkNotNull(numLIZ);
                layoutParams.height = numLIZ.intValue();
            }
        } else {
            layoutParams = null;
        }
        SmartImageView smartImageView2 = ((CommentFeedAnimate) aUListenerS209S0100000_24.l0).LIZJ;
        if (smartImageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView2, layoutParams);
        }
    }

    public static final void onAnimationUpdate$18(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator it) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(it, "it");
        SmartImageView smartImageView = ((CommentFeedAnimate) aUListenerS209S0100000_24.l0).LIZJ;
        if (smartImageView != null) {
            layoutParams = smartImageView.getLayoutParams();
            if (layoutParams != null) {
                Object animatedValue = it.getAnimatedValue();
                Intrinsics.checkNotNullExpressionValue(animatedValue, "getAnimatedValue(...)");
                Integer numLIZ = C099H.LIZ(animatedValue);
                Intrinsics.checkNotNull(numLIZ);
                layoutParams.width = numLIZ.intValue();
            }
        } else {
            layoutParams = null;
        }
        SmartImageView smartImageView2 = ((CommentFeedAnimate) aUListenerS209S0100000_24.l0).LIZJ;
        if (smartImageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView2, layoutParams);
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        LandscapePhotosGalleryLayout landscapePhotosGalleryLayout = (LandscapePhotosGalleryLayout) aUListenerS209S0100000_24.l0;
        View view = landscapePhotosGalleryLayout.p;
        Context context = landscapePhotosGalleryLayout.getContext();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        C1044620dBJ.LJJJZ(view, (int) UIUtils.dip2Px(context, ((Float) animatedValue).floatValue()));
    }

    public static final void onAnimationUpdate$25(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator it) {
        LiveData liveData;
        Intrinsics.checkNotNullParameter(it, "it");
        LongPressPanelContext longPressPanelContext = ((LongPressPanelFragmentImpl) aUListenerS209S0100000_24.l0).panelContext;
        if (longPressPanelContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelContext");
            longPressPanelContext = null;
        }
        LongPressPanelViewModel longPressPanelViewModelLIZLLL = longPressPanelContext.LIZLLL();
        if (longPressPanelViewModelLIZLLL != null && (liveData = (LiveData) longPressPanelViewModelLIZLLL.g.getValue()) != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            liveData.setValue(animatedValue);
        }
    }

    public static final void onAnimationUpdate$26(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator it) {
        LiveData liveData;
        Intrinsics.checkNotNullParameter(it, "it");
        LongPressPanelContext longPressPanelContext = ((LongPressPanelFragmentImpl) aUListenerS209S0100000_24.l0).panelContext;
        if (longPressPanelContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelContext");
            longPressPanelContext = null;
        }
        LongPressPanelViewModel longPressPanelViewModelLIZLLL = longPressPanelContext.LIZLLL();
        if (longPressPanelViewModelLIZLLL != null && (liveData = (LiveData) longPressPanelViewModelLIZLLL.g.getValue()) != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            liveData.setValue(animatedValue);
        }
    }

    public static final void onAnimationUpdate$27(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        CircleProgressView circleProgressView = ((IMContactDescItemLayout) aUListenerS209S0100000_24.l0).n;
        if (circleProgressView != null) {
            Intrinsics.checkNotNull(it.getAnimatedValue(), "null cannot be cast to non-null type kotlin.Float");
            circleProgressView.setProgress(((Float) r1).floatValue());
        }
    }

    public static final void onAnimationUpdate$28(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        CircleProgressView circleProgressView = ((OptionDescItemLayout) aUListenerS209S0100000_24.l0).c;
        if (circleProgressView != null) {
            Intrinsics.checkNotNull(it.getAnimatedValue(), "null cannot be cast to non-null type kotlin.Float");
            circleProgressView.setProgress(((Float) r1).floatValue());
        }
    }

    public static final void onAnimationUpdate$29(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((HotSpotDiscussView) aUListenerS209S0100000_24.l0).getMBackView().setAlpha(fFloatValue / 2.5f);
        ((HotSpotDiscussView) aUListenerS209S0100000_24.l0).getMClose().setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$3(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        LandscapePhotosGalleryLayout landscapePhotosGalleryLayout = (LandscapePhotosGalleryLayout) aUListenerS209S0100000_24.l0;
        View view = landscapePhotosGalleryLayout.r;
        Context context = landscapePhotosGalleryLayout.getContext();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        C1044620dBJ.LJJJZ(view, (int) UIUtils.dip2Px(context, ((Float) animatedValue).floatValue()));
    }

    public static final void onAnimationUpdate$30(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator it) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(it, "it");
        View parentView = ((ViewOnClickListenerC1726870uvi) aUListenerS209S0100000_24.l0).getParentView();
        if (parentView != null && (layoutParams = parentView.getLayoutParams()) != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.height = ((Integer) animatedValue).intValue();
            View parentView2 = ((ViewOnClickListenerC1726870uvi) aUListenerS209S0100000_24.l0).getParentView();
            if (parentView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(parentView2, layoutParams);
            }
        }
    }

    public static final void onAnimationUpdate$32(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator it) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = ((CommentBottomInputPresenter) aUListenerS209S0100000_24.l0).q;
        if (view != null) {
            layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = (int) (((CommentBottomInputPresenter) aUListenerS209S0100000_24.l0).v * fFloatValue);
            }
        } else {
            layoutParams = null;
        }
        View view2 = ((CommentBottomInputPresenter) aUListenerS209S0100000_24.l0).q;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
        }
    }

    public static final void onAnimationUpdate$33(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator it) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = ((CommentBottomInputPresenter) aUListenerS209S0100000_24.l0).q;
        if (view != null) {
            layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = (int) (((CommentBottomInputPresenter) aUListenerS209S0100000_24.l0).v * fFloatValue);
            }
        } else {
            layoutParams = null;
        }
        View view2 = ((CommentBottomInputPresenter) aUListenerS209S0100000_24.l0).q;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
        }
    }

    public static final void onAnimationUpdate$37(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        RelativeLayout relativeLayout = ((PinchSlidesButtonBarPresenter) aUListenerS209S0100000_24.l0).n;
        RelativeLayout relativeLayout2 = null;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llVSearchContainer");
            relativeLayout = null;
        }
        ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
        if (layoutParams != null) {
            Object animatedValue = animator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.width = ((Integer) animatedValue).intValue();
        }
        RelativeLayout relativeLayout3 = ((PinchSlidesButtonBarPresenter) aUListenerS209S0100000_24.l0).n;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llVSearchContainer");
        } else {
            relativeLayout2 = relativeLayout3;
        }
        relativeLayout2.requestLayout();
    }

    public static final void onAnimationUpdate$38(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        RelativeLayout relativeLayout = ((PinchSlidesButtonBarPresenter) aUListenerS209S0100000_24.l0).n;
        RelativeLayout relativeLayout2 = null;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llVSearchContainer");
            relativeLayout = null;
        }
        ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
        if (layoutParams != null) {
            Object animatedValue = animator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.width = ((Integer) animatedValue).intValue();
        }
        RelativeLayout relativeLayout3 = ((PinchSlidesButtonBarPresenter) aUListenerS209S0100000_24.l0).n;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llVSearchContainer");
        } else {
            relativeLayout2 = relativeLayout3;
        }
        relativeLayout2.requestLayout();
    }

    public static final void onAnimationUpdate$39(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.MarginLayoutParams marginLayoutParams = ((CommentAtSearchLayout) aUListenerS209S0100000_24.l0).getMarginLayoutParams();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        marginLayoutParams.bottomMargin = ((Integer) animatedValue).intValue();
        ((CommentAtSearchLayout) aUListenerS209S0100000_24.l0).requestLayout();
    }

    public static final void onAnimationUpdate$4(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        LandscapePhotosGalleryLayout landscapePhotosGalleryLayout = (LandscapePhotosGalleryLayout) aUListenerS209S0100000_24.l0;
        View view = landscapePhotosGalleryLayout.l;
        Context context = landscapePhotosGalleryLayout.getContext();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        C1044620dBJ.LJJJZ(view, (int) UIUtils.dip2Px(context, ((Float) animatedValue).floatValue()));
    }

    public static final void onAnimationUpdate$40(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (animation.getAnimatedFraction() > 0.4f) {
            View view = ((KeyboardFragment) aUListenerS209S0100000_24.l0).getView();
            if (view != null) {
                view.setVisibility(0);
            }
            animation.cancel();
        }
    }

    public static final void onAnimationUpdate$43(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator it) {
        com.bytedance.ies.android.rifle.views.HeaderFrameLayout headerFrameLayout = ((RunnableC1034050cuG) aUListenerS209S0100000_24.l0).a;
        Intrinsics.checkExpressionValueIsNotNull(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if (animatedValue != null) {
            headerFrameLayout.setScrollOffset(((Integer) animatedValue).intValue());
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
    }

    public static final void onAnimationUpdate$44(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator it) {
        com.bytedance.ies.android.rifle.views.HeaderFrameLayout headerFrameLayout = ((RunnableC1034040cuF) aUListenerS209S0100000_24.l0).a;
        Intrinsics.checkExpressionValueIsNotNull(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if (animatedValue != null) {
            headerFrameLayout.setScrollOffset(((Integer) animatedValue).intValue());
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
    }

    public static final void onAnimationUpdate$5(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        LandscapePhotosGalleryLayout landscapePhotosGalleryLayout = (LandscapePhotosGalleryLayout) aUListenerS209S0100000_24.l0;
        View view = landscapePhotosGalleryLayout.n;
        Context context = landscapePhotosGalleryLayout.getContext();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        C1044620dBJ.LJJJZ(view, (int) UIUtils.dip2Px(context, ((Float) animatedValue).floatValue()));
    }

    public static final void onAnimationUpdate$6(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator animator) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(animator, "animator");
        RelativeLayout relativeLayout = ((PinchVisualSearchPresenter) aUListenerS209S0100000_24.l0).i;
        if (relativeLayout != null && (layoutParams = relativeLayout.getLayoutParams()) != null) {
            Object animatedValue = animator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.width = ((Integer) animatedValue).intValue();
        }
        RelativeLayout relativeLayout2 = ((PinchVisualSearchPresenter) aUListenerS209S0100000_24.l0).i;
        if (relativeLayout2 != null) {
            relativeLayout2.requestLayout();
        }
    }

    public static final void onAnimationUpdate$7(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        ViewGroup.LayoutParams layoutParams = ((BaseAnimateAnchor) aUListenerS209S0100000_24.l0).b.getLayoutParams();
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.width = ((Integer) animatedValue).intValue();
        ((BaseAnimateAnchor) aUListenerS209S0100000_24.l0).b.requestLayout();
    }

    public static final void onAnimationUpdate$8(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams = ((BaseAnimateAnchor) aUListenerS209S0100000_24.l0).b.getLayoutParams();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.width = ((Integer) animatedValue).intValue();
        ((BaseAnimateAnchor) aUListenerS209S0100000_24.l0).b.requestLayout();
    }

    public static final void onAnimationUpdate$10(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        DuxTextView duxTextView = ((FoldableViewComponent) aUListenerS209S0100000_24.l0).LJIIIIZZ;
        if (duxTextView != null) {
            Object animatedValue = anim.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            duxTextView.setAlpha(((Float) animatedValue).floatValue());
        }
        View viewLJJIIJZLJL = ((FoldableViewComponent) aUListenerS209S0100000_24.l0).LJJIIJZLJL();
        if (viewLJJIIJZLJL != null) {
            Object animatedValue2 = anim.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            viewLJJIIJZLJL.setAlpha(((Float) animatedValue2).floatValue());
        }
        BuryView2 buryView2LJJIIJ = ((FoldableViewComponent) aUListenerS209S0100000_24.l0).LJJIIJ();
        if (buryView2LJJIIJ != null) {
            Object animatedValue3 = anim.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
            buryView2LJJIIJ.setAlpha(((Float) animatedValue3).floatValue());
        }
    }

    public static final void onAnimationUpdate$31(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator it) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(it, "it");
        View parentView = ((ViewOnClickListenerC1726870uvi) aUListenerS209S0100000_24.l0).getParentView();
        if (parentView != null && (layoutParams = parentView.getLayoutParams()) != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.height = ((Integer) animatedValue).intValue();
            View parentView2 = ((ViewOnClickListenerC1726870uvi) aUListenerS209S0100000_24.l0).getParentView();
            if (parentView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(parentView2, layoutParams);
            }
            ((ViewOnClickListenerC1726870uvi) aUListenerS209S0100000_24.l0).getClass();
        }
        Object animatedValue2 = it.getAnimatedValue();
        if ((animatedValue2 instanceof Integer) && ((Number) animatedValue2).intValue() == 0) {
            ((ViewOnClickListenerC1726870uvi) aUListenerS209S0100000_24.l0).setVisibility(0);
            View parentView3 = ((ViewOnClickListenerC1726870uvi) aUListenerS209S0100000_24.l0).getParentView();
            if (parentView3 != null) {
                parentView3.setAlpha(0.0f);
            }
        }
    }

    public static final void onAnimationUpdate$9(AUListenerS209S0100000_24 aUListenerS209S0100000_24, ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        FoldableViewComponent foldableViewComponent = (FoldableViewComponent) aUListenerS209S0100000_24.l0;
        Object animatedValue = anim.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        Iterator it = ((ArrayList) foldableViewComponent.LJII).iterator();
        while (it.hasNext()) {
            ((View) it.next()).setAlpha(fFloatValue);
        }
        foldableViewComponent.LJJIJ(fFloatValue);
        View viewLJJIIJZLJL = foldableViewComponent.LJJIIJZLJL();
        if (viewLJJIIJZLJL != null) {
            viewLJJIIJZLJL.setAlpha(fFloatValue);
        }
        BuryView2 buryView2LJJIIJ = foldableViewComponent.LJJIIJ();
        if (buryView2LJJIIJ != null) {
            buryView2LJJIIJ.setAlpha(fFloatValue);
        }
    }
}
