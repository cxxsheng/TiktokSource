package Y;

import X.C1044620dBJ;
import X.C20556115Oy;
import X.InterfaceC548090LUu;
import X.ViewOnAttachStateChangeListenerC579660Mhd;
import X.ViewOnAttachStateChangeListenerC579670Mhe;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.message.FormatLiveMessageUI;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.promotioncard.FormatLivePromotionCardUI;
import com.bytedance.dux.button.DuxRightIconButton;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.idletips.bottomcard.BottomCardUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.EmojiReplyCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.backreply.BaseReplyMsgViewRightLayout;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.voice.GeneralNewVoiceViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.consult.ConsultTrayUI;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.video.IMChangeStoryVideoAnimFeedViewHolder;
import com.ss.android.ugc.aweme.im.sdk.widget.CircleProgressView;
import com.ss.android.ugc.aweme.live_ad.landing_page.LiveAdPlayableLandingPageDialogFragment;
import com.ss.android.ugc.aweme.mix.refactor.inner.module.CompilationRightBottomIAATaskPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.route.MLVideoLargeDetailAnim;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class AUListenerS198S0100000_13 implements ValueAnimator.AnimatorUpdateListener {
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
        }
    }

    public AUListenerS198S0100000_13(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$11(AUListenerS198S0100000_13 aUListenerS198S0100000_13, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        IMViewExtKt.LIZIZ((View) aUListenerS198S0100000_13.l0, ((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$15(AUListenerS198S0100000_13 aUListenerS198S0100000_13, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View myView = ((ConsultTrayUI) aUListenerS198S0100000_13.l0).getMyView();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        myView.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$17(AUListenerS198S0100000_13 aUListenerS198S0100000_13, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View myView = ((ConsultTrayUI) aUListenerS198S0100000_13.l0).getMyView();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        myView.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$2(AUListenerS198S0100000_13 aUListenerS198S0100000_13, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS198S0100000_13.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        C1044620dBJ.LJJJLL(view, ((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$20(AUListenerS198S0100000_13 aUListenerS198S0100000_13, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        IMViewExtKt.LIZIZ((View) aUListenerS198S0100000_13.l0, ((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$24(AUListenerS198S0100000_13 aUListenerS198S0100000_13, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((MLVideoLargeDetailAnim) aUListenerS198S0100000_13.l0).videoView;
        if (view != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS198S0100000_13 aUListenerS198S0100000_13, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS198S0100000_13.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        C1044620dBJ.LJJJLL(view, ((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$4(AUListenerS198S0100000_13 aUListenerS198S0100000_13, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewCompat.isAttachedToWindow(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView((Window) aUListenerS198S0100000_13.l0));
    }

    public static final void onAnimationUpdate$6(AUListenerS198S0100000_13 aUListenerS198S0100000_13, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View myView = ((BottomCardUI) aUListenerS198S0100000_13.l0).getMyView();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        myView.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$7(AUListenerS198S0100000_13 aUListenerS198S0100000_13, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View myView = ((BottomCardUI) aUListenerS198S0100000_13.l0).getMyView();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        myView.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$0(AUListenerS198S0100000_13 aUListenerS198S0100000_13, ValueAnimator valueAnimator) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        View myView = ((FormatLiveMessageUI) aUListenerS198S0100000_13.l0).getMyView();
        if (myView != null) {
            ViewGroup.LayoutParams layoutParams = myView.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (marginLayoutParams != null) {
                    marginLayoutParams.bottomMargin = iIntValue;
                }
            } else {
                marginLayoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(myView, marginLayoutParams);
            myView.requestLayout();
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS198S0100000_13 aUListenerS198S0100000_13, ValueAnimator valueAnimator) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        View myView = ((FormatLivePromotionCardUI) aUListenerS198S0100000_13.l0).getMyView();
        if (myView != null) {
            ViewGroup.LayoutParams layoutParams = myView.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (marginLayoutParams != null) {
                    marginLayoutParams.bottomMargin = iIntValue;
                }
            } else {
                marginLayoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(myView, marginLayoutParams);
            myView.requestLayout();
        }
    }

    public static final void onAnimationUpdate$16(AUListenerS198S0100000_13 aUListenerS198S0100000_13, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams = ((ConsultTrayUI) aUListenerS198S0100000_13.l0).getMyView().getLayoutParams();
        if (layoutParams != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.height = ((Integer) animatedValue).intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((ConsultTrayUI) aUListenerS198S0100000_13.l0).getMyView(), layoutParams);
        }
    }

    public static final void onAnimationUpdate$18(AUListenerS198S0100000_13 aUListenerS198S0100000_13, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams = ((ConsultTrayUI) aUListenerS198S0100000_13.l0).getMyView().getLayoutParams();
        if (layoutParams != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.height = ((Integer) animatedValue).intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((ConsultTrayUI) aUListenerS198S0100000_13.l0).getMyView(), layoutParams);
        }
    }

    public static final void onAnimationUpdate$19(AUListenerS198S0100000_13 aUListenerS198S0100000_13, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SimpleDraweeView simpleDraweeView = ((IMChangeStoryVideoAnimFeedViewHolder) aUListenerS198S0100000_13.l0).P1;
        if (simpleDraweeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mosaicsCoverView");
            simpleDraweeView = null;
        }
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        simpleDraweeView.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$21(AUListenerS198S0100000_13 aUListenerS198S0100000_13, ValueAnimator animator) {
        Window window;
        Intrinsics.checkNotNullParameter(animator, "animator");
        FragmentActivity activity = ((LiveAdPlayableLandingPageDialogFragment) aUListenerS198S0100000_13.l0).getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            Object animatedValue = animator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            window.setStatusBarColor(((Integer) animatedValue).intValue());
        }
    }

    public static final void onAnimationUpdate$23(AUListenerS198S0100000_13 aUListenerS198S0100000_13, ValueAnimator valueAnimator) {
        ViewGroup.LayoutParams layoutParams;
        TextView textView;
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        TextView textView2 = ((CompilationRightBottomIAATaskPresenter) aUListenerS198S0100000_13.l0).d;
        if (textView2 != null) {
            layoutParams = textView2.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = iIntValue;
            }
        } else {
            layoutParams = null;
        }
        TextView textView3 = ((CompilationRightBottomIAATaskPresenter) aUListenerS198S0100000_13.l0).d;
        if (textView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView3, layoutParams);
        }
        if (iIntValue > 0 && (textView = ((CompilationRightBottomIAATaskPresenter) aUListenerS198S0100000_13.l0).d) != null) {
            textView.setVisibility(0);
        }
    }

    public static final void onAnimationUpdate$25(AUListenerS198S0100000_13 aUListenerS198S0100000_13, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        GenerateSmartChapterWithFlowHelper generateSmartChapterWithFlowHelper = (GenerateSmartChapterWithFlowHelper) aUListenerS198S0100000_13.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        generateSmartChapterWithFlowHelper.LJJIFFI = ((Integer) animatedValue).intValue();
        GenerateSmartChapterWithFlowHelper generateSmartChapterWithFlowHelper2 = (GenerateSmartChapterWithFlowHelper) aUListenerS198S0100000_13.l0;
        InterfaceC548090LUu interfaceC548090LUu = generateSmartChapterWithFlowHelper2.LIZJ;
        if (interfaceC548090LUu != null) {
            interfaceC548090LUu.T1(generateSmartChapterWithFlowHelper2.LJJIFFI);
        }
    }

    public static final void onAnimationUpdate$26(AUListenerS198S0100000_13 aUListenerS198S0100000_13, ValueAnimator it) {
        Number numberValueOf;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        if (fFloatValue > 1.0f) {
            numberValueOf = Double.valueOf(1.0d);
        } else {
            numberValueOf = Float.valueOf(fFloatValue);
        }
        CircleProgressView circleProgressView = ((ViewOnAttachStateChangeListenerC579670Mhe) aUListenerS198S0100000_13.l0).h;
        if (circleProgressView != null) {
            circleProgressView.setProgress(numberValueOf.doubleValue());
        }
    }

    public static final void onAnimationUpdate$27(AUListenerS198S0100000_13 aUListenerS198S0100000_13, ValueAnimator it) {
        Number numberValueOf;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        if (fFloatValue > 1.0f) {
            numberValueOf = Double.valueOf(1.0d);
        } else {
            numberValueOf = Float.valueOf(fFloatValue);
        }
        CircleProgressView circleProgressView = ((ViewOnAttachStateChangeListenerC579660Mhd) aUListenerS198S0100000_13.l0).j;
        if (circleProgressView != null) {
            circleProgressView.setProgress(numberValueOf.doubleValue());
        }
    }

    public static final void onAnimationUpdate$5(AUListenerS198S0100000_13 aUListenerS198S0100000_13, ValueAnimator it) {
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            ((DuxRightIconButton) aUListenerS198S0100000_13.l0).setBackgroundTintList(ColorStateList.valueOf(num.intValue()));
        }
    }

    public static final void onAnimationUpdate$8(AUListenerS198S0100000_13 aUListenerS198S0100000_13, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams = ((BottomCardUI) aUListenerS198S0100000_13.l0).getMyView().getLayoutParams();
        if (layoutParams != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.height = ((Integer) animatedValue).intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((BottomCardUI) aUListenerS198S0100000_13.l0).getMyView(), layoutParams);
        }
    }

    public static final void onAnimationUpdate$10(AUListenerS198S0100000_13 aUListenerS198S0100000_13, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((EmojiReplyCellUI) aUListenerS198S0100000_13.l0).getMMyView().setAlpha(fFloatValue);
        float f = (float) ((fFloatValue * 0.4d) + 0.6d);
        ((EmojiReplyCellUI) aUListenerS198S0100000_13.l0).getMMyView().setScaleX(f);
        ((EmojiReplyCellUI) aUListenerS198S0100000_13.l0).getMMyView().setScaleY(f);
    }

    public static final void onAnimationUpdate$12(AUListenerS198S0100000_13 aUListenerS198S0100000_13, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View parentView = ((BaseReplyMsgViewRightLayout) aUListenerS198S0100000_13.l0).getParentView();
        if (parentView != null) {
            parentView.setAlpha(fFloatValue);
        }
        View parentView2 = ((BaseReplyMsgViewRightLayout) aUListenerS198S0100000_13.l0).getParentView();
        if (parentView2 != null) {
            parentView2.setScaleX((float) ((fFloatValue * 0.4d) + 0.6d));
        }
        View parentView3 = ((BaseReplyMsgViewRightLayout) aUListenerS198S0100000_13.l0).getParentView();
        if (parentView3 != null) {
            parentView3.setScaleY((float) ((fFloatValue * 0.4d) + 0.6d));
        }
    }

    public static final void onAnimationUpdate$13(AUListenerS198S0100000_13 aUListenerS198S0100000_13, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View parentView = ((BaseReplyMsgViewRightLayout) aUListenerS198S0100000_13.l0).getParentView();
        if (parentView != null) {
            parentView.setAlpha(fFloatValue);
        }
        View parentView2 = ((BaseReplyMsgViewRightLayout) aUListenerS198S0100000_13.l0).getParentView();
        if (parentView2 != null) {
            parentView2.setScaleX((float) ((fFloatValue * 0.4d) + 0.6d));
        }
        View parentView3 = ((BaseReplyMsgViewRightLayout) aUListenerS198S0100000_13.l0).getParentView();
        if (parentView3 != null) {
            parentView3.setScaleY((float) ((fFloatValue * 0.4d) + 0.6d));
        }
    }

    public static final void onAnimationUpdate$14(AUListenerS198S0100000_13 aUListenerS198S0100000_13, ValueAnimator it) {
        float fFloatValue;
        View parentView;
        View parentView2;
        Float fValueOf;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue2 = ((Float) animatedValue).floatValue();
        C20556115Oy c20556115Oy = ((GeneralNewVoiceViewHolder) aUListenerS198S0100000_13.l0).X4;
        if (c20556115Oy != null && (parentView2 = c20556115Oy.getParentView()) != null && (fValueOf = Float.valueOf(parentView2.getAlpha())) != null) {
            fFloatValue = fValueOf.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        float fMax = Math.max(fFloatValue2, fFloatValue);
        C20556115Oy c20556115Oy2 = ((GeneralNewVoiceViewHolder) aUListenerS198S0100000_13.l0).X4;
        if (c20556115Oy2 != null && (parentView = c20556115Oy2.getParentView()) != null) {
            parentView.setAlpha(fMax);
        }
    }

    public static final void onAnimationUpdate$22(AUListenerS198S0100000_13 aUListenerS198S0100000_13, ValueAnimator valueAnimator) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        TextView textView = ((CompilationRightBottomIAATaskPresenter) aUListenerS198S0100000_13.l0).d;
        if (textView != null) {
            layoutParams = textView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = iIntValue;
            }
        } else {
            layoutParams = null;
        }
        TextView textView2 = ((CompilationRightBottomIAATaskPresenter) aUListenerS198S0100000_13.l0).d;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams);
        }
        if (iIntValue <= 0) {
            TextView textView3 = ((CompilationRightBottomIAATaskPresenter) aUListenerS198S0100000_13.l0).d;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            ((CompilationRightBottomIAATaskPresenter) aUListenerS198S0100000_13.l0).i = true;
        }
    }

    public static final void onAnimationUpdate$9(AUListenerS198S0100000_13 aUListenerS198S0100000_13, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((EmojiReplyCellUI) aUListenerS198S0100000_13.l0).getMMyView().setAlpha(fFloatValue);
        float f = (float) ((fFloatValue * 0.4d) + 0.6d);
        ((EmojiReplyCellUI) aUListenerS198S0100000_13.l0).getMMyView().setScaleX(f);
        ((EmojiReplyCellUI) aUListenerS198S0100000_13.l0).getMMyView().setScaleY(f);
    }
}
