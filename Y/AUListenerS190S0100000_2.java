package Y;

import X.AnonymousClass0957;
import X.AnonymousClass0967;
import X.C049X;
import X.C05G7;
import X.C05Z8;
import X.C096A;
import X.C1375405Jt;
import X.C1439705dY;
import X.C1477205jb;
import X.C1702830uIw;
import X.C2137708Iy;
import X.C946070acM;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition;
import com.bytedance.android.livesdk.chatroom.LivePlayFragment;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.GiftSwitchImageView;
import com.bytedance.android.xr.business.chat.view.XrBottomDialogFragment;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.view.HorizontalOverScrollLayout;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.tag.template.element.TemplateTagContainer;
import com.ss.android.ugc.aweme.fund.transfer.panel.TransferOpenPanel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.PetAICellUI;
import com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiEditDialog;
import com.ss.android.ugc.aweme.im.sdk.messagepageactivity.MessagePageActivity;
import com.ss.android.ugc.aweme.newdetail.component.PoiRecommendDitoView;
import com.ss.android.ugc.aweme.poi.ui.comment.CommentGradeAutoWarpAdapter;
import com.ss.android.ugc.aweme.quick.flashmob.FeedButtonFlashMob4ServerPresenter;
import com.ss.android.ugc.aweme.quick.flashmob.FeedButtonFlashMobPresenter;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.savelocal.SaveLocalProgressDialog;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes23.dex */
public class AUListenerS190S0100000_2 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;

    public static final void onAnimationUpdate$4(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator valueAnimator) {
        LivePlayFragment.lambda$startVideoAnim$96((ILivePlayerPosition) aUListenerS190S0100000_2.l0, valueAnimator);
    }

    public static final void onAnimationUpdate$5(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator valueAnimator) {
        LivePlayFragment.lambda$startVideoAnim$97((ILivePlayerPosition) aUListenerS190S0100000_2.l0, valueAnimator);
    }

    public static final void onAnimationUpdate$6(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator valueAnimator) {
        LivePlayFragment.lambda$startVideoAnim$98((ILivePlayerPosition) aUListenerS190S0100000_2.l0, valueAnimator);
    }

    public static final void onAnimationUpdate$7(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator valueAnimator) {
        LivePlayFragment.lambda$startVideoAnim$99((ILivePlayerPosition) aUListenerS190S0100000_2.l0, valueAnimator);
    }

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
        }
    }

    public AUListenerS190S0100000_2(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$0(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            ((C946070acM) aUListenerS190S0100000_2.l0).setAlpha(f.floatValue());
        }
    }

    public static final void onAnimationUpdate$10(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        GiftSwitchImageView giftSwitchImageView = (GiftSwitchImageView) aUListenerS190S0100000_2.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        giftSwitchImageView.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$2(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            ((C946070acM) aUListenerS190S0100000_2.l0).setAlpha(f.floatValue());
        }
    }

    public static final void onAnimationUpdate$20(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        RecyclerView recyclerView = (RecyclerView) aUListenerS190S0100000_2.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        IMViewExtKt.LIZIZ(recyclerView, ((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$21(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        RecyclerView recyclerView = (RecyclerView) aUListenerS190S0100000_2.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        IMViewExtKt.LIZIZ(recyclerView, ((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$32(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((C1477205jb) aUListenerS190S0100000_2.l0).i;
        if (view != null) {
            view.setAlpha(it.getAnimatedFraction());
        }
    }

    public static final void onAnimationUpdate$33(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((C1477205jb) aUListenerS190S0100000_2.l0).i;
        if (view != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$42(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        C049X c049x = ((SaveLocalProgressDialog) aUListenerS190S0100000_2.l0).spinnerDrawable;
        c049x.LIZIZ = iIntValue;
        c049x.invalidateSelf();
    }

    public static final void onAnimationUpdate$44(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Button button = (Button) aUListenerS190S0100000_2.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        button.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$45(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Button button = (Button) aUListenerS190S0100000_2.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        button.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$46(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator valueAnimator) {
        ILivePlayerPosition iLivePlayerPosition = (ILivePlayerPosition) aUListenerS190S0100000_2.l0;
        iLivePlayerPosition.setTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
        iLivePlayerPosition.requestLayout("playfragment_startVideoAnim");
    }

    public static final void onAnimationUpdate$47(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator valueAnimator) {
        ILivePlayerPosition iLivePlayerPosition = (ILivePlayerPosition) aUListenerS190S0100000_2.l0;
        iLivePlayerPosition.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
        iLivePlayerPosition.requestLayout("playfragment_startVideoAnim");
    }

    public static final void onAnimationUpdate$48(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator valueAnimator) {
        ILivePlayerPosition iLivePlayerPosition = (ILivePlayerPosition) aUListenerS190S0100000_2.l0;
        iLivePlayerPosition.setTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
        iLivePlayerPosition.requestLayout("playfragment_startVideoAnim_else");
    }

    public static final void onAnimationUpdate$49(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator valueAnimator) {
        ILivePlayerPosition iLivePlayerPosition = (ILivePlayerPosition) aUListenerS190S0100000_2.l0;
        iLivePlayerPosition.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
        iLivePlayerPosition.requestLayout("playfragment_startVideoAnim_else");
    }

    public static final void onAnimationUpdate$9(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        GiftSwitchImageView giftSwitchImageView = (GiftSwitchImageView) aUListenerS190S0100000_2.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        giftSwitchImageView.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$1(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator it) {
        Integer num;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            int iIntValue = num.intValue();
            ViewGroup.LayoutParams layoutParams = ((C946070acM) aUListenerS190S0100000_2.l0).getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                C946070acM c946070acM = (C946070acM) aUListenerS190S0100000_2.l0;
                marginLayoutParams.leftMargin = iIntValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c946070acM, marginLayoutParams);
            }
        }
    }

    public static final void onAnimationUpdate$11(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        FrameLayout mContainer = ((XrBottomDialogFragment) aUListenerS190S0100000_2.l0).getMContainer();
        if (mContainer != null) {
            ViewGroup.LayoutParams layoutParams = mContainer.getLayoutParams();
            layoutParams.height = (int) fFloatValue;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(mContainer, layoutParams);
        }
    }

    public static final void onAnimationUpdate$12(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator it) {
        int iIntValue;
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        ((C096A) aUListenerS190S0100000_2.l0).getLayoutParams().height = iIntValue;
        C096A c096a = (C096A) aUListenerS190S0100000_2.l0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c096a, c096a.getLayoutParams());
    }

    public static final void onAnimationUpdate$13(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator it) {
        int iIntValue;
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        ((AnonymousClass0967) aUListenerS190S0100000_2.l0).getLayoutParams().height = iIntValue;
        AnonymousClass0967 anonymousClass0967 = (AnonymousClass0967) aUListenerS190S0100000_2.l0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(anonymousClass0967, anonymousClass0967.getLayoutParams());
    }

    public static final void onAnimationUpdate$14(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator it) {
        int iIntValue;
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        ((C096A) aUListenerS190S0100000_2.l0).getLayoutParams().height = iIntValue;
        C096A c096a = (C096A) aUListenerS190S0100000_2.l0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c096a, c096a.getLayoutParams());
    }

    public static final void onAnimationUpdate$15(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator it) {
        int iIntValue;
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        ((AnonymousClass0967) aUListenerS190S0100000_2.l0).getLayoutParams().height = iIntValue;
        AnonymousClass0967 anonymousClass0967 = (AnonymousClass0967) aUListenerS190S0100000_2.l0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(anonymousClass0967, anonymousClass0967.getLayoutParams());
    }

    public static final void onAnimationUpdate$16(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        HorizontalOverScrollLayout horizontalOverScrollLayout = (HorizontalOverScrollLayout) aUListenerS190S0100000_2.l0;
        RecyclerView recyclerView = horizontalOverScrollLayout.a;
        if (recyclerView != null) {
            Rect rect = horizontalOverScrollLayout.b;
            recyclerView.layout(rect.left + iIntValue, rect.top, rect.right + iIntValue, rect.bottom);
        }
    }

    public static final void onAnimationUpdate$17(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        TemplateTagContainer templateTagContainer = (TemplateTagContainer) aUListenerS190S0100000_2.l0;
        if (templateTagContainer != null) {
            templateTagContainer.setPadding(templateTagContainer.getPaddingLeft(), templateTagContainer.getPaddingTop(), iIntValue, templateTagContainer.getPaddingBottom());
        }
    }

    public static final void onAnimationUpdate$18(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams = ((TransferOpenPanel) aUListenerS190S0100000_2.l0).LJIJI().getLayoutParams();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        layoutParams.height = (int) ((Float) animatedValue).floatValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((TransferOpenPanel) aUListenerS190S0100000_2.l0).LJIJI(), layoutParams);
    }

    public static final void onAnimationUpdate$19(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams = ((View) ((TransferOpenPanel) aUListenerS190S0100000_2.l0).LJJIIZI.getValue()).getLayoutParams();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        layoutParams.height = (int) ((Float) animatedValue).floatValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) ((TransferOpenPanel) aUListenerS190S0100000_2.l0).LJJIIZI.getValue(), layoutParams);
    }

    public static final void onAnimationUpdate$24(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator it) {
        Integer num;
        Drawable background;
        Drawable drawableMutate;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null && num.intValue() >= 0 && num.intValue() <= 255 && (background = ((C1702830uIw) aUListenerS190S0100000_2.l0).itemView.getBackground()) != null && (drawableMutate = background.mutate()) != null) {
            drawableMutate.setAlpha(num.intValue());
        }
    }

    public static final void onAnimationUpdate$25(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator animation) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        FrameLayout frameLayout = ((DanmuEmojiEditDialog) aUListenerS190S0100000_2.l0).bottomPlaceHolder;
        if (frameLayout != null) {
            layoutParams = frameLayout.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = iIntValue;
            }
        } else {
            layoutParams = null;
        }
        FrameLayout frameLayout2 = ((DanmuEmojiEditDialog) aUListenerS190S0100000_2.l0).bottomPlaceHolder;
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams);
        }
    }

    public static final void onAnimationUpdate$26(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((MessagePageActivity) aUListenerS190S0100000_2.l0).getWindow()).setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$27(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C05G7 c05g7 = (C05G7) aUListenerS190S0100000_2.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        c05g7.setScaleX(((Float) animatedValue).floatValue());
        C05G7 c05g72 = (C05G7) aUListenerS190S0100000_2.l0;
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        c05g72.setScaleY(((Float) animatedValue2).floatValue());
    }

    public static final void onAnimationUpdate$28(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator it) {
        int iIntValue;
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        ((PoiRecommendDitoView) aUListenerS190S0100000_2.l0).getLayoutParams().height = iIntValue;
        PoiRecommendDitoView poiRecommendDitoView = (PoiRecommendDitoView) aUListenerS190S0100000_2.l0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(poiRecommendDitoView, poiRecommendDitoView.getLayoutParams());
    }

    public static final void onAnimationUpdate$29(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator it) {
        int iIntValue;
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        ((PoiRecommendDitoView) aUListenerS190S0100000_2.l0).getLayoutParams().height = iIntValue;
        PoiRecommendDitoView poiRecommendDitoView = (PoiRecommendDitoView) aUListenerS190S0100000_2.l0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(poiRecommendDitoView, poiRecommendDitoView.getLayoutParams());
    }

    public static final void onAnimationUpdate$3(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator it) {
        Integer num;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            int iIntValue = num.intValue();
            ViewGroup.LayoutParams layoutParams = ((C946070acM) aUListenerS190S0100000_2.l0).getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                C946070acM c946070acM = (C946070acM) aUListenerS190S0100000_2.l0;
                marginLayoutParams.leftMargin = iIntValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c946070acM, marginLayoutParams);
            }
        }
    }

    public static final void onAnimationUpdate$30(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator it) {
        int iIntValue;
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        ((AnonymousClass0957) aUListenerS190S0100000_2.l0).getLayoutParams().height = iIntValue;
        AnonymousClass0957 anonymousClass0957 = (AnonymousClass0957) aUListenerS190S0100000_2.l0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(anonymousClass0957, anonymousClass0957.getLayoutParams());
    }

    public static final void onAnimationUpdate$31(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator it) {
        int iIntValue;
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        ((AnonymousClass0957) aUListenerS190S0100000_2.l0).getLayoutParams().height = iIntValue;
        AnonymousClass0957 anonymousClass0957 = (AnonymousClass0957) aUListenerS190S0100000_2.l0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(anonymousClass0957, anonymousClass0957.getLayoutParams());
    }

    public static final void onAnimationUpdate$40(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator animation) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        for (View view : (View[]) aUListenerS190S0100000_2.l0) {
            if (view != null) {
                view.setAlpha(fFloatValue);
            }
        }
    }

    public static final void onAnimationUpdate$41(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator animation) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        for (View view : (View[]) aUListenerS190S0100000_2.l0) {
            if (view != null) {
                view.setAlpha(fFloatValue);
            }
        }
    }

    public static final void onAnimationUpdate$50(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Drawable background = ((C2137708Iy) aUListenerS190S0100000_2.l0).a.getBackground();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        background.setAlpha(((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$51(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Iterator it2 = ((ArrayList) ((C2137708Iy) aUListenerS190S0100000_2.l0).b).iterator();
        while (it2.hasNext()) {
            View view = (View) it2.next();
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$52(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator it) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        ((View) aUListenerS190S0100000_2.l0).setScaleX(fFloatValue);
        ((View) aUListenerS190S0100000_2.l0).setScaleY(fFloatValue);
    }

    public static final void onAnimationUpdate$53(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C1375405Jt c1375405Jt = (C1375405Jt) aUListenerS190S0100000_2.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        c1375405Jt.setScaleX(((Float) animatedValue).floatValue());
        C1375405Jt c1375405Jt2 = (C1375405Jt) aUListenerS190S0100000_2.l0;
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        c1375405Jt2.setScaleY(((Float) animatedValue2).floatValue());
    }

    public static final void onAnimationUpdate$22(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((PetAICellUI) aUListenerS190S0100000_2.l0).getMMyView().setAlpha(fFloatValue);
        float f = (float) ((fFloatValue * 0.4d) + 0.6d);
        ((PetAICellUI) aUListenerS190S0100000_2.l0).getMMyView().setScaleX(f);
        ((PetAICellUI) aUListenerS190S0100000_2.l0).getMMyView().setScaleY(f);
    }

    public static final void onAnimationUpdate$23(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((PetAICellUI) aUListenerS190S0100000_2.l0).getMMyView().setAlpha(fFloatValue);
        float f = (float) ((fFloatValue * 0.4d) + 0.6d);
        ((PetAICellUI) aUListenerS190S0100000_2.l0).getMMyView().setScaleX(f);
        ((PetAICellUI) aUListenerS190S0100000_2.l0).getMMyView().setScaleY(f);
    }

    public static final void onAnimationUpdate$34(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator it) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((C05Z8) aUListenerS190S0100000_2.l0).b;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            if (Intrinsics.areEqual(it.getAnimatedValue(), (Object) 0)) {
                iIntValue = 1;
            } else {
                Object animatedValue = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                iIntValue = ((Integer) animatedValue).intValue();
            }
            layoutParams.width = iIntValue;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            view.requestLayout();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("right new width: ");
            sb.append(it.getAnimatedValue());
            ALog.i("PlayletRightBottomMoreSeriesPresenter", StringBuilderCache.release(sb));
        }
    }

    public static final void onAnimationUpdate$35(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator values) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(values, "values");
        FrameLayout frameLayout = ((CommentGradeAutoWarpAdapter) aUListenerS190S0100000_2.l0).LJFF;
        if (frameLayout != null) {
            layoutParams = frameLayout.getLayoutParams();
            if (layoutParams != null) {
                Context context = ((CommentGradeAutoWarpAdapter) aUListenerS190S0100000_2.l0).LJ.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Intrinsics.checkNotNull(values.getAnimatedValue(), "null cannot be cast to non-null type kotlin.Int");
                layoutParams.height = DimensUtilKt.dp2Px(context, ((Integer) r1).intValue());
            }
        } else {
            layoutParams = null;
        }
        FrameLayout frameLayout2 = ((CommentGradeAutoWarpAdapter) aUListenerS190S0100000_2.l0).LJFF;
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams);
        }
    }

    public static final void onAnimationUpdate$36(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup.LayoutParams layoutParams = ((FeedButtonFlashMob4ServerPresenter) aUListenerS190S0100000_2.l0).getView().getLayoutParams();
        layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * ((int) fFloatValue);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((FeedButtonFlashMob4ServerPresenter) aUListenerS190S0100000_2.l0).getView(), layoutParams);
        ((FeedButtonFlashMob4ServerPresenter) aUListenerS190S0100000_2.l0).getView().requestLayout();
    }

    public static final void onAnimationUpdate$37(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup.LayoutParams layoutParams = ((FeedButtonFlashMobPresenter) aUListenerS190S0100000_2.l0).getView().getLayoutParams();
        layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * ((int) fFloatValue);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((FeedButtonFlashMobPresenter) aUListenerS190S0100000_2.l0).getView(), layoutParams);
        ((FeedButtonFlashMobPresenter) aUListenerS190S0100000_2.l0).getView().requestLayout();
    }

    public static final void onAnimationUpdate$38(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup.LayoutParams layoutParams = ((FeedButtonFlashMob4ServerPresenter) aUListenerS190S0100000_2.l0).getView().getLayoutParams();
        layoutParams.height = (int) (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * fFloatValue);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((FeedButtonFlashMob4ServerPresenter) aUListenerS190S0100000_2.l0).getView(), layoutParams);
        ((FeedButtonFlashMob4ServerPresenter) aUListenerS190S0100000_2.l0).getView().requestLayout();
    }

    public static final void onAnimationUpdate$39(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup.LayoutParams layoutParams = ((FeedButtonFlashMobPresenter) aUListenerS190S0100000_2.l0).getView().getLayoutParams();
        layoutParams.height = (int) (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * fFloatValue);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((FeedButtonFlashMobPresenter) aUListenerS190S0100000_2.l0).getView(), layoutParams);
        ((FeedButtonFlashMobPresenter) aUListenerS190S0100000_2.l0).getView().requestLayout();
    }

    public static final void onAnimationUpdate$43(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator it) {
        String str;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        if (((NewInfiniSubtitleScene) aUListenerS190S0100000_2.l0).getUiStates().getState().LJJI == 2) {
            str = "正在包装字幕...";
        } else {
            str = "字幕识别中...";
        }
        DmtTextView dmtTextView = ((NewInfiniSubtitleScene) aUListenerS190S0100000_2.l0).u;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingProgressTv");
            dmtTextView = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("...");
        sb.append(iIntValue);
        sb.append('%');
        dmtTextView.setText(StringBuilderCache.release(sb));
    }

    public static final void onAnimationUpdate$8(AUListenerS190S0100000_2 aUListenerS190S0100000_2, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        C1439705dY.LIZIZ(fFloatValue, ((C1439705dY) aUListenerS190S0100000_2.l0).LIZ(R.id.ssp));
        if (fFloatValue >= 0.5f) {
            C1439705dY.LIZIZ(fFloatValue - 0.5f, ((C1439705dY) aUListenerS190S0100000_2.l0).LIZ(R.id.ssq));
        } else {
            C1439705dY.LIZIZ(fFloatValue + 0.5f, ((C1439705dY) aUListenerS190S0100000_2.l0).LIZ(R.id.ssq));
        }
        View viewLIZ = ((C1439705dY) aUListenerS190S0100000_2.l0).LIZ(R.id.ssp);
        if (viewLIZ != null) {
            viewLIZ.requestLayout();
        }
    }
}
