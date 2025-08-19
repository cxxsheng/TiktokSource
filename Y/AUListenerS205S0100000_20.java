package Y;

import X.C085A;
import X.C0WTD;
import X.C0XT8;
import X.C1621630sBy;
import X.C2253571D2i;
import X.C822280W7j;
import X.C834010Wgu;
import X.C834430Wha;
import X.C834670Why;
import X.C835390Wj8;
import X.C837510WmY;
import X.C837530Wma;
import X.C839610Wpw;
import X.C839630Wpy;
import X.C841830WtW;
import X.C841930Wtg;
import X.C844870WyQ;
import X.C844910WyU;
import X.C847480X6h;
import X.C847520X6l;
import X.C850810XJc;
import X.C854920XYx;
import X.C856950Xco;
import X.C857260XdJ;
import X.C858480XfH;
import X.InterfaceC832290We8;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.alligator.tools.now.camera.ui.NotesMomentTabHost;
import com.bytedance.android.ec.hybrid.ui.ECMallBolderView;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.message.FormatLiveMessageClipLayout;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.GiftMVIPanelView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.view.GiftListEdgeTransparentView;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.push.DuxPush;
import com.bytedance.dux.push.NotificationLabel;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.ies.ugc.aweme.classroom.ui.view.stikcy.ClassroomStickyNestedScrollLayout;
import com.bytedance.ies.ugc.aweme.commercialize.splash.view.BDASplashBlingRoundLayout;
import com.bytedance.keva.Keva;
import com.bytedance.live.photoviewer.transition.TransitionLayout;
import com.bytedance.oscar.common.view.SwipeMenuLayout;
import com.bytedance.oscar.common.view.panel.PanelView;
import com.ss.android.ad.splash.core.anim.WaveDrawable;
import com.ss.android.ad.splash.core.ui.compliance.button.BlingDrawable;
import com.ss.android.ad.splash.core.ui.compliance.slide.SplashAdLeftSlideView;
import com.ss.android.ad.splash.creative.CreativeWaveDrawable;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.PoiMallCardDislikeDialog;
import com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.ui.IconTextEntranceStageView;
import com.ss.android.ugc.aweme.commercialize.button.shinestyle.ShineGradientDraweeView;
import com.ss.android.ugc.aweme.commercialize.uikit.animator.MaskAnimationView;
import com.ss.android.ugc.aweme.dsp.playpage.widget.MDPlayerSeekBar;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.danmaku.view.DanmakuPortraitFragment;
import com.ss.android.ugc.aweme.feed.experiment.FeedMusicAnchorMarqueeOpt;
import com.ss.android.ugc.aweme.feed.widget.MarqueeView;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.widget.ImAwardCenterDialog;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.plugin.common.ui.PluginCircularProgressView;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.nickname.PandaNickNameUser;
import com.ss.android.ugc.aweme.profile.ui.ProfileTabView;
import com.ss.android.ugc.aweme.search.common.ab.ECSearchABFragment;
import com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.ui.BreathingDotView;
import com.ss.android.ugc.aweme.search.visualsearch.fragment.VisualSearchResultMainFragment;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.theme.SkinPreviewManager;
import com.ss.android.ugc.aweme.setting.theme.ThemeSwitchActivity;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.specact.mesentra.LoadingWebPageActivity;
import com.ss.android.ugc.aweme.sticker.music.MusicMarqueeView;
import com.ss.android.ugc.aweme.tools.beauty.views.SwitchButton;
import com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.view.CenterMaskView;
import com.ss.android.ugc.aweme.ui.ScanLightView;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.incentive_social.goldlike.GoldLikeSendBottomDialog;
import com.ss.android.ugc.tools.view.widget.BgAnimRadioGroup;
import com.ss.android.ugc.tools.view.widget.CircularProgressView;
import com.xiaomi.camera.sdk.BuildConfig;
import java.text.DecimalFormat;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class AUListenerS205S0100000_20 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;

    public static final void onAnimationUpdate$103(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        SwitchButton.LIZ((SwitchButton) aUListenerS205S0100000_20.l0, valueAnimator);
    }

    public static final void onAnimationUpdate$30(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        ALambdaS851S0100000_20.lambda$semisugar$invoke$lambda$1$lambda$0$0$1((BlingDrawable) aUListenerS205S0100000_20.l0, valueAnimator);
    }

    public static final void onAnimationUpdate$34(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        ALambdaS545S0200000_20.lambda$semisugar$invoke$lambda$1$lambda$0$0$5((SplashAdLeftSlideView) aUListenerS205S0100000_20.l0, valueAnimator);
    }

    public static final void onAnimationUpdate$35(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        ALambdaS545S0200000_20.lambda$semisugar$invoke$lambda$3$lambda$2$0$6((SplashAdLeftSlideView) aUListenerS205S0100000_20.l0, valueAnimator);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) throws NumberFormatException {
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
            case 57:
                onAnimationUpdate$57(this, valueAnimator);
                break;
            case 58:
                onAnimationUpdate$58(this, valueAnimator);
                break;
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                onAnimationUpdate$59(this, valueAnimator);
                break;
            case 60:
                onAnimationUpdate$60(this, valueAnimator);
                break;
            case 61:
                onAnimationUpdate$61(this, valueAnimator);
                break;
            case BaseNotice.CREATOR /* 62 */:
                onAnimationUpdate$62(this, valueAnimator);
                break;
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                onAnimationUpdate$63(this, valueAnimator);
                break;
            case 64:
                onAnimationUpdate$64(this, valueAnimator);
                break;
            case 65:
                onAnimationUpdate$65(this, valueAnimator);
                break;
            case 66:
                onAnimationUpdate$66(this, valueAnimator);
                break;
            case 67:
                onAnimationUpdate$67(this, valueAnimator);
                break;
            case 68:
                onAnimationUpdate$68(this, valueAnimator);
                break;
            case 69:
                onAnimationUpdate$69(this, valueAnimator);
                break;
            case 70:
                onAnimationUpdate$70(this, valueAnimator);
                break;
            case 71:
                onAnimationUpdate$71(this, valueAnimator);
                break;
            case 72:
                onAnimationUpdate$72(this, valueAnimator);
                break;
            case 73:
                onAnimationUpdate$73(this, valueAnimator);
                break;
            case 74:
                onAnimationUpdate$74(this, valueAnimator);
                break;
            case 75:
                onAnimationUpdate$75(this, valueAnimator);
                break;
            case 76:
                onAnimationUpdate$76(this, valueAnimator);
                break;
            case 77:
                onAnimationUpdate$77(this, valueAnimator);
                break;
            case 78:
                onAnimationUpdate$78(this, valueAnimator);
                break;
            case 79:
                onAnimationUpdate$79(this, valueAnimator);
                break;
            case 80:
                onAnimationUpdate$80(this, valueAnimator);
                break;
            case 81:
                onAnimationUpdate$81(this, valueAnimator);
                break;
            case 82:
                onAnimationUpdate$82(this, valueAnimator);
                break;
            case 83:
                onAnimationUpdate$83(this, valueAnimator);
                break;
            case 84:
                onAnimationUpdate$84(this, valueAnimator);
                break;
            case 85:
                onAnimationUpdate$85(this, valueAnimator);
                break;
            case 86:
                onAnimationUpdate$86(this, valueAnimator);
                break;
            case 87:
                onAnimationUpdate$87(this, valueAnimator);
                break;
            case 88:
                onAnimationUpdate$88(this, valueAnimator);
                break;
            case 89:
                onAnimationUpdate$89(this, valueAnimator);
                break;
            case 90:
                onAnimationUpdate$90(this, valueAnimator);
                break;
            case 91:
                onAnimationUpdate$91(this, valueAnimator);
                break;
            case 92:
                onAnimationUpdate$92(this, valueAnimator);
                break;
            case 93:
                onAnimationUpdate$93(this, valueAnimator);
                break;
            case 94:
                onAnimationUpdate$94(this, valueAnimator);
                break;
            case 95:
                onAnimationUpdate$95(this, valueAnimator);
                break;
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                onAnimationUpdate$96(this, valueAnimator);
                break;
            case 97:
                onAnimationUpdate$97(this, valueAnimator);
                break;
            case 98:
                onAnimationUpdate$98(this, valueAnimator);
                break;
            case 99:
                onAnimationUpdate$99(this, valueAnimator);
                break;
            case 100:
                onAnimationUpdate$100(this, valueAnimator);
                break;
            case 101:
                onAnimationUpdate$101(this, valueAnimator);
                break;
            case 102:
                onAnimationUpdate$102(this, valueAnimator);
                break;
            case 103:
                onAnimationUpdate$103(this, valueAnimator);
                break;
            case 104:
                onAnimationUpdate$104(this, valueAnimator);
                break;
            case 105:
                onAnimationUpdate$105(this, valueAnimator);
                break;
            case 106:
                onAnimationUpdate$106(this, valueAnimator);
                break;
            case 107:
                onAnimationUpdate$107(this, valueAnimator);
                break;
            case 108:
                onAnimationUpdate$108(this, valueAnimator);
                break;
            case 109:
                onAnimationUpdate$109(this, valueAnimator);
                break;
            case 110:
                onAnimationUpdate$110(this, valueAnimator);
                break;
            case 111:
                onAnimationUpdate$111(this, valueAnimator);
                break;
            case 112:
                onAnimationUpdate$112(this, valueAnimator);
                break;
            case 113:
                onAnimationUpdate$113(this, valueAnimator);
                break;
            case 114:
                onAnimationUpdate$114(this, valueAnimator);
                break;
            case 115:
                onAnimationUpdate$115(this, valueAnimator);
                break;
            case 116:
                onAnimationUpdate$116(this, valueAnimator);
                break;
            case 117:
                onAnimationUpdate$117(this, valueAnimator);
                break;
            case 118:
                onAnimationUpdate$118(this, valueAnimator);
                break;
            case 119:
                onAnimationUpdate$119(this, valueAnimator);
                break;
            case 120:
                onAnimationUpdate$120(this, valueAnimator);
                break;
            case BuildConfig.VERSION_CODE /* 121 */:
                onAnimationUpdate$121(this, valueAnimator);
                break;
            case 122:
                onAnimationUpdate$122(this, valueAnimator);
                break;
            case 123:
                onAnimationUpdate$123(this, valueAnimator);
                break;
            case 124:
                onAnimationUpdate$124(this, valueAnimator);
                break;
            case 125:
                onAnimationUpdate$125(this, valueAnimator);
                break;
            case 126:
                onAnimationUpdate$126(this, valueAnimator);
                break;
            case NitaOptAB.OPEN_ALL /* 127 */:
                onAnimationUpdate$127(this, valueAnimator);
                break;
            case 128:
                onAnimationUpdate$128(this, valueAnimator);
                break;
            case 129:
                onAnimationUpdate$129(this, valueAnimator);
                break;
            case 130:
                onAnimationUpdate$130(this, valueAnimator);
                break;
            case 131:
                onAnimationUpdate$131(this, valueAnimator);
                break;
            case 132:
                onAnimationUpdate$132(this, valueAnimator);
                break;
            case 133:
                onAnimationUpdate$133(this, valueAnimator);
                break;
            case 134:
                onAnimationUpdate$134(this, valueAnimator);
                break;
            case 135:
                onAnimationUpdate$135(this, valueAnimator);
                break;
            case 136:
                onAnimationUpdate$136(this, valueAnimator);
                break;
            case 137:
                onAnimationUpdate$137(this, valueAnimator);
                break;
            case 138:
                onAnimationUpdate$138(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$76(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        ((ProfileTabView) aUListenerS205S0100000_20.l0).LIZIZ(valueAnimator);
    }

    public static final void onAnimationUpdate$77(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        ((ProfileTabView) aUListenerS205S0100000_20.l0).LIZIZ(valueAnimator);
    }

    public AUListenerS205S0100000_20(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$102(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((MusicMarqueeView) aUListenerS205S0100000_20.l0).postInvalidate();
    }

    public static final void onAnimationUpdate$27(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        WaveDrawable this$0 = (WaveDrawable) aUListenerS205S0100000_20.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.invalidateSelf();
    }

    public static final void onAnimationUpdate$31(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        Function1 tmp0 = (Function1) aUListenerS205S0100000_20.l0;
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(valueAnimator);
    }

    public static final void onAnimationUpdate$32(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        Function1 tmp0 = (Function1) aUListenerS205S0100000_20.l0;
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(valueAnimator);
    }

    public static final void onAnimationUpdate$40(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        CreativeWaveDrawable this$0 = (CreativeWaveDrawable) aUListenerS205S0100000_20.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.invalidateSelf();
    }

    public static final void onAnimationUpdate$66(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((C834670Why) aUListenerS205S0100000_20.l0).postInvalidate();
    }

    public static final void onAnimationUpdate$104(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Paint paint = ((CenterMaskView) aUListenerS205S0100000_20.l0).g;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        paint.setColor(((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$111(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        CircularProgressView circularProgressView = (CircularProgressView) aUListenerS205S0100000_20.l0;
        if (circularProgressView.h != 0.0f) {
            circularProgressView.q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            ((CircularProgressView) aUListenerS205S0100000_20.l0).invalidate();
        }
    }

    public static final void onAnimationUpdate$113(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        ((CircularProgressView) aUListenerS205S0100000_20.l0).j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ((CircularProgressView) aUListenerS205S0100000_20.l0).invalidate();
    }

    public static final void onAnimationUpdate$114(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        ((CircularProgressView) aUListenerS205S0100000_20.l0).k = ((Float) valueAnimator.getAnimatedValue()).floatValue();
    }

    public static final void onAnimationUpdate$115(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        ((CircularProgressView) aUListenerS205S0100000_20.l0).k = ((Float) valueAnimator.getAnimatedValue()).floatValue();
    }

    public static final void onAnimationUpdate$119(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        ((com.bytedance.android.uicomponent.loading.CircularProgressView) aUListenerS205S0100000_20.l0).j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ((com.bytedance.android.uicomponent.loading.CircularProgressView) aUListenerS205S0100000_20.l0).invalidate();
    }

    public static final void onAnimationUpdate$120(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        ((com.bytedance.android.uicomponent.loading.CircularProgressView) aUListenerS205S0100000_20.l0).k = ((Float) valueAnimator.getAnimatedValue()).floatValue();
    }

    public static final void onAnimationUpdate$121(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        ((com.bytedance.android.uicomponent.loading.CircularProgressView) aUListenerS205S0100000_20.l0).k = ((Float) valueAnimator.getAnimatedValue()).floatValue();
    }

    public static final void onAnimationUpdate$122(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        ((com.github.rahatarmanahmed.cpv.CircularProgressView) aUListenerS205S0100000_20.l0).h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ((com.github.rahatarmanahmed.cpv.CircularProgressView) aUListenerS205S0100000_20.l0).invalidate();
    }

    public static final void onAnimationUpdate$123(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        ((com.github.rahatarmanahmed.cpv.CircularProgressView) aUListenerS205S0100000_20.l0).i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
    }

    public static final void onAnimationUpdate$124(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        ((com.github.rahatarmanahmed.cpv.CircularProgressView) aUListenerS205S0100000_20.l0).i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
    }

    public static final void onAnimationUpdate$125(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        Float f;
        Object animatedValue = null;
        if (valueAnimator != null) {
            animatedValue = valueAnimator.getAnimatedValue();
        }
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            ((C822280W7j) aUListenerS205S0100000_20.l0).e.setX(f.floatValue());
        }
    }

    public static final void onAnimationUpdate$126(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        BDASplashBlingRoundLayout bDASplashBlingRoundLayout = (BDASplashBlingRoundLayout) aUListenerS205S0100000_20.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        bDASplashBlingRoundLayout.setCurrentBlingTranslation(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$129(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ImageView imageView = ((C841830WtW) aUListenerS205S0100000_20.l0).LIZ;
        if (imageView != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            imageView.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$130(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((C841830WtW) aUListenerS205S0100000_20.l0).LIZIZ;
        if (view != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setScaleY(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$131(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ImageView imageView = ((C841830WtW) aUListenerS205S0100000_20.l0).LIZ;
        if (imageView != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            imageView.setScaleY(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$133(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((C841830WtW) aUListenerS205S0100000_20.l0).LIZIZ;
        if (view != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setScaleX(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$134(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ImageView imageView = ((C841830WtW) aUListenerS205S0100000_20.l0).LIZ;
        if (imageView != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            imageView.setScaleX(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$138(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            C835390Wj8 c835390Wj8 = (C835390Wj8) aUListenerS205S0100000_20.l0;
            c835390Wj8.g = num.intValue();
            c835390Wj8.invalidate();
        }
    }

    public static final void onAnimationUpdate$14(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ((BottomSheetBehavior) aUListenerS205S0100000_20.l0).getClass();
    }

    public static final void onAnimationUpdate$15(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        ((DmtTabLayout) aUListenerS205S0100000_20.l0).scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
    }

    public static final void onAnimationUpdate$18(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        BDASplashBlingRoundLayout bDASplashBlingRoundLayout = (BDASplashBlingRoundLayout) aUListenerS205S0100000_20.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        bDASplashBlingRoundLayout.setButtonColor(((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$19(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        BDASplashBlingRoundLayout bDASplashBlingRoundLayout = (BDASplashBlingRoundLayout) aUListenerS205S0100000_20.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        bDASplashBlingRoundLayout.setCornerRadius(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$20(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        ((SwipeMenuLayout) aUListenerS205S0100000_20.l0).scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
    }

    public static final void onAnimationUpdate$21(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        ((SwipeMenuLayout) aUListenerS205S0100000_20.l0).scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
    }

    public static final void onAnimationUpdate$24(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        ((com.github.rahatarmanahmed.cpv.CircularProgressView) aUListenerS205S0100000_20.l0).r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ((com.github.rahatarmanahmed.cpv.CircularProgressView) aUListenerS205S0100000_20.l0).invalidate();
    }

    public static final void onAnimationUpdate$25(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        ((com.github.rahatarmanahmed.cpv.CircularProgressView) aUListenerS205S0100000_20.l0).q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ((com.github.rahatarmanahmed.cpv.CircularProgressView) aUListenerS205S0100000_20.l0).invalidate();
    }

    public static final void onAnimationUpdate$26(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        ((com.github.rahatarmanahmed.cpv.CircularProgressView) aUListenerS205S0100000_20.l0).r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ((com.github.rahatarmanahmed.cpv.CircularProgressView) aUListenerS205S0100000_20.l0).invalidate();
    }

    public static final void onAnimationUpdate$33(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        C847480X6h this$0 = (C847480X6h) aUListenerS205S0100000_20.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        this$0.setBgColor(((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$38(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        com.ss.android.ad.splash.core.ui.compliance.slide.WaveDrawable this$0 = (com.ss.android.ad.splash.core.ui.compliance.slide.WaveDrawable) aUListenerS205S0100000_20.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.e = ((Float) animatedValue).floatValue();
    }

    public static final void onAnimationUpdate$39(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        com.ss.android.ad.splash.core.ui.compliance.slide.WaveDrawable this$0 = (com.ss.android.ad.splash.core.ui.compliance.slide.WaveDrawable) aUListenerS205S0100000_20.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.e = ((Float) animatedValue).floatValue();
    }

    public static final void onAnimationUpdate$4(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        ((com.bytedance.android.gamecp.common.ui.CircularProgressView) aUListenerS205S0100000_20.l0).j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ((com.bytedance.android.gamecp.common.ui.CircularProgressView) aUListenerS205S0100000_20.l0).invalidate();
    }

    public static final void onAnimationUpdate$44(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        ((com.ss.android.ugc.aweme.base.widget.CircularProgressView) aUListenerS205S0100000_20.l0).q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ((com.ss.android.ugc.aweme.base.widget.CircularProgressView) aUListenerS205S0100000_20.l0).invalidate();
    }

    public static final void onAnimationUpdate$45(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        ((com.ss.android.ugc.aweme.base.widget.CircularProgressView) aUListenerS205S0100000_20.l0).j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ((com.ss.android.ugc.aweme.base.widget.CircularProgressView) aUListenerS205S0100000_20.l0).invalidate();
    }

    public static final void onAnimationUpdate$46(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        ((com.ss.android.ugc.aweme.base.widget.CircularProgressView) aUListenerS205S0100000_20.l0).k = ((Float) valueAnimator.getAnimatedValue()).floatValue();
    }

    public static final void onAnimationUpdate$47(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        ((com.ss.android.ugc.aweme.base.widget.CircularProgressView) aUListenerS205S0100000_20.l0).k = ((Float) valueAnimator.getAnimatedValue()).floatValue();
    }

    public static final void onAnimationUpdate$5(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        ((com.bytedance.android.gamecp.common.ui.CircularProgressView) aUListenerS205S0100000_20.l0).k = ((Float) valueAnimator.getAnimatedValue()).floatValue();
    }

    public static final void onAnimationUpdate$54(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        DuxTextView duxTextView = ((IconTextEntranceStageView) aUListenerS205S0100000_20.l0).j;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        duxTextView.setTextColor(((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$55(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Paint paint = ((ShineGradientDraweeView) aUListenerS205S0100000_20.l0).i;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        paint.setAlpha(((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$58(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator animatedValue) {
        Intrinsics.checkNotNullParameter(animatedValue, "animatedValue");
        C834430Wha c834430Wha = (C834430Wha) aUListenerS205S0100000_20.l0;
        Object animatedValue2 = animatedValue.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        c834430Wha.setProgress(((Float) animatedValue2).floatValue());
    }

    public static final void onAnimationUpdate$59(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator animatedValue) {
        Intrinsics.checkNotNullParameter(animatedValue, "animatedValue");
        C834430Wha c834430Wha = (C834430Wha) aUListenerS205S0100000_20.l0;
        Object animatedValue2 = animatedValue.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        c834430Wha.setProgress(((Float) animatedValue2).floatValue());
    }

    public static final void onAnimationUpdate$6(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        ((com.bytedance.android.gamecp.common.ui.CircularProgressView) aUListenerS205S0100000_20.l0).k = ((Float) valueAnimator.getAnimatedValue()).floatValue();
    }

    public static final void onAnimationUpdate$62(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        TextView textView = ((C0WTD) aUListenerS205S0100000_20.l0).LJ;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ViewExtensionFunctionsKt.updateLayoutSize(((Integer) animatedValue).intValue(), -1, textView);
    }

    public static final void onAnimationUpdate$63(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        TextView textView = ((C0WTD) aUListenerS205S0100000_20.l0).LJ;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ViewExtensionFunctionsKt.updateLayoutSize(((Integer) animatedValue).intValue(), -1, textView);
    }

    public static final void onAnimationUpdate$7(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS205S0100000_20.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        LayoutParamExtensionsKt.LJIIJ(view, ((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$70(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        ((PluginCircularProgressView) aUListenerS205S0100000_20.l0).o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ((PluginCircularProgressView) aUListenerS205S0100000_20.l0).invalidate();
    }

    public static final void onAnimationUpdate$71(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        ((PluginCircularProgressView) aUListenerS205S0100000_20.l0).h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ((PluginCircularProgressView) aUListenerS205S0100000_20.l0).invalidate();
    }

    public static final void onAnimationUpdate$72(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        ((PluginCircularProgressView) aUListenerS205S0100000_20.l0).i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
    }

    public static final void onAnimationUpdate$73(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        ((PluginCircularProgressView) aUListenerS205S0100000_20.l0).i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
    }

    public static final void onAnimationUpdate$74(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        PandaNickNameUser pandaNickNameUser = (PandaNickNameUser) aUListenerS205S0100000_20.l0;
        User user = pandaNickNameUser.f;
        if (user != null) {
            pandaNickNameUser.LJLIIL(iIntValue, user);
        }
    }

    public static final void onAnimationUpdate$8(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        ((com.bytedance.android.livesdk.chatroom.replay.cache.ui.customui.SwipeMenuLayout) aUListenerS205S0100000_20.l0).scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
    }

    public static final void onAnimationUpdate$88(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((C841930Wtg) aUListenerS205S0100000_20.l0).LIZIZ;
        if (view != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setScaleY(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$89(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ImageView imageView = ((C841930Wtg) aUListenerS205S0100000_20.l0).LIZ;
        if (imageView != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            imageView.setScaleY(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$9(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        ((com.bytedance.android.livesdk.chatroom.replay.cache.ui.customui.SwipeMenuLayout) aUListenerS205S0100000_20.l0).scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
    }

    public static final void onAnimationUpdate$91(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((C841930Wtg) aUListenerS205S0100000_20.l0).LIZIZ;
        if (view != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setScaleX(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$92(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ImageView imageView = ((C841930Wtg) aUListenerS205S0100000_20.l0).LIZ;
        if (imageView != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            imageView.setScaleX(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C857260XdJ c857260XdJ = (C857260XdJ) aUListenerS205S0100000_20.l0;
        Intrinsics.checkNotNull(it.getAnimatedValue(), "null cannot be cast to non-null type kotlin.Int");
        c857260XdJ.a = ((Integer) r1).intValue();
        ((C857260XdJ) aUListenerS205S0100000_20.l0).invalidateSelf();
    }

    public static final void onAnimationUpdate$1(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        NotesMomentTabHost notesMomentTabHost = (NotesMomentTabHost) aUListenerS205S0100000_20.l0;
        View view = notesMomentTabHost.b;
        float f = notesMomentTabHost.g;
        view.setX(f + ((notesMomentTabHost.h - f) * fFloatValue));
    }

    public static final void onAnimationUpdate$100(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        C0XT8 c0xt8 = (C0XT8) aUListenerS205S0100000_20.l0;
        c0xt8.update(c0xt8.LJI, c0xt8.LJII, (int) (c0xt8.LJIIIIZZ * fFloatValue), (int) (c0xt8.LJIIIZ * fFloatValue));
    }

    public static final void onAnimationUpdate$105(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Paint paint = ((CenterMaskView) aUListenerS205S0100000_20.l0).h;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        paint.setColor(((Integer) animatedValue).intValue());
        ((CenterMaskView) aUListenerS205S0100000_20.l0).invalidate();
    }

    public static final void onAnimationUpdate$106(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ScanLightView scanLightView = (ScanLightView) aUListenerS205S0100000_20.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        scanLightView.g = ((Float) animatedValue).floatValue();
        ((ScanLightView) aUListenerS205S0100000_20.l0).postInvalidate();
    }

    public static final void onAnimationUpdate$107(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        com.ss.android.ugc.cut_ui_impl.process.clip.view.CenterMaskView this$0 = (com.ss.android.ugc.cut_ui_impl.process.clip.view.CenterMaskView) aUListenerS205S0100000_20.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        Paint paint = this$0.g;
        Object animatedValue = it.getAnimatedValue();
        if (animatedValue != null) {
            paint.setColor(((Integer) animatedValue).intValue());
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
    }

    public static final void onAnimationUpdate$108(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        com.ss.android.ugc.cut_ui_impl.process.clip.view.CenterMaskView this$0 = (com.ss.android.ugc.cut_ui_impl.process.clip.view.CenterMaskView) aUListenerS205S0100000_20.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        Paint paint = this$0.h;
        Object animatedValue = it.getAnimatedValue();
        if (animatedValue != null) {
            paint.setColor(((Integer) animatedValue).intValue());
            this$0.invalidate();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
    }

    public static final void onAnimationUpdate$110(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        com.ss.android.ugc.pendant_base.view.base.ScanLightView scanLightView = (com.ss.android.ugc.pendant_base.view.base.ScanLightView) aUListenerS205S0100000_20.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        scanLightView.g = ((Float) animatedValue).floatValue();
        ((com.ss.android.ugc.pendant_base.view.base.ScanLightView) aUListenerS205S0100000_20.l0).postInvalidate();
    }

    public static final void onAnimationUpdate$117(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        Object animatedValue;
        if (valueAnimator != null && (animatedValue = valueAnimator.getAnimatedValue()) != null) {
            float fFloatValue = ((Float) animatedValue).floatValue();
            View viewLIZIZ = ((TransitionLayout) aUListenerS205S0100000_20.l0).LIZIZ();
            if (viewLIZIZ != null) {
                viewLIZIZ.setAlpha(fFloatValue);
                return;
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Float");
    }

    public static final void onAnimationUpdate$12(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        NotificationLabel notificationLabel = ((DuxPush) aUListenerS205S0100000_20.l0).LIZIZ;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) notificationLabel.getLayoutParams();
        if (marginLayoutParams != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            marginLayoutParams.topMargin = ((Integer) animatedValue).intValue();
        } else {
            marginLayoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(notificationLabel, marginLayoutParams);
    }

    public static final void onAnimationUpdate$127(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        MDPlayerSeekBar mDPlayerSeekBar = (MDPlayerSeekBar) aUListenerS205S0100000_20.l0;
        float animatedFraction = it.getAnimatedFraction();
        float width = ((MDPlayerSeekBar) aUListenerS205S0100000_20.l0).getWidth();
        MDPlayerSeekBar mDPlayerSeekBar2 = (MDPlayerSeekBar) aUListenerS205S0100000_20.l0;
        mDPlayerSeekBar.f9641t = (int) (animatedFraction * (width + (2 * mDPlayerSeekBar2.y)));
        mDPlayerSeekBar2.invalidate();
    }

    public static final void onAnimationUpdate$128(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ImageView imageView = ((C841830WtW) aUListenerS205S0100000_20.l0).LIZ;
        if (imageView != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            imageView.setAlpha(((Float) animatedValue).floatValue());
        }
        View view = ((C841830WtW) aUListenerS205S0100000_20.l0).LIZIZ;
        if (view != null) {
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(1 - ((Float) animatedValue2).floatValue());
        }
    }

    public static final void onAnimationUpdate$13(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        NotificationLabel notificationLabel = ((DuxPush) aUListenerS205S0100000_20.l0).LIZIZ;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) notificationLabel.getLayoutParams();
        if (marginLayoutParams != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            marginLayoutParams.topMargin = ((Integer) animatedValue).intValue();
        } else {
            marginLayoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(notificationLabel, marginLayoutParams);
    }

    public static final void onAnimationUpdate$135(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ImageView imageView = ((C841830WtW) aUListenerS205S0100000_20.l0).LIZ;
        if (imageView != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            imageView.setTranslationX(((Float) animatedValue).floatValue());
        }
        View view = ((C841830WtW) aUListenerS205S0100000_20.l0).LIZIZ;
        if (view != null) {
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            view.setTranslationX(((Float) animatedValue2).floatValue());
        }
    }

    public static final void onAnimationUpdate$136(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ImageView imageView = ((C841830WtW) aUListenerS205S0100000_20.l0).LIZ;
        if (imageView != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            imageView.setTranslationY(((Float) animatedValue).floatValue());
        }
        View view = ((C841830WtW) aUListenerS205S0100000_20.l0).LIZIZ;
        if (view != null) {
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            view.setTranslationY(((Float) animatedValue2).floatValue());
        }
    }

    public static final void onAnimationUpdate$137(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((C841830WtW) aUListenerS205S0100000_20.l0).LIZLLL;
        if (view != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(1 - ((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$16(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C844870WyQ c844870WyQ = ((ClassroomStickyNestedScrollLayout) aUListenerS205S0100000_20.l0).b;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        c844870WyQ.onScrollChanged(0, -((int) ((Float) animatedValue).floatValue()), 0, 0);
    }

    public static final void onAnimationUpdate$17(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Pair pair;
        float fFloatValue;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if (animatedValue instanceof Pair) {
            pair = (Pair) animatedValue;
        } else {
            pair = null;
        }
        View view = (View) aUListenerS205S0100000_20.l0;
        float fFloatValue2 = 0.0f;
        if (pair != null) {
            fFloatValue = ((Number) pair.getFirst()).floatValue();
            fFloatValue2 = ((Number) pair.getSecond()).floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        view.dispatchTouchEvent(C844910WyU.LIZ(fFloatValue, fFloatValue2, 2));
    }

    public static final void onAnimationUpdate$2(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ECMallBolderView eCMallBolderView = (ECMallBolderView) aUListenerS205S0100000_20.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        eCMallBolderView.f = ((Float) animatedValue).floatValue();
        ((ECMallBolderView) aUListenerS205S0100000_20.l0).invalidate();
    }

    public static final void onAnimationUpdate$28(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        WaveDrawable this$0 = (WaveDrawable) aUListenerS205S0100000_20.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Paint paint = this$0.a;
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        paint.setAlpha(((Integer) animatedValue).intValue());
        this$0.invalidateSelf();
    }

    public static final void onAnimationUpdate$29(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        WaveDrawable this$0 = (WaveDrawable) aUListenerS205S0100000_20.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Paint paint = this$0.a;
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        paint.setAlpha(((Integer) animatedValue).intValue());
        this$0.invalidateSelf();
    }

    public static final void onAnimationUpdate$3(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FormatLiveMessageClipLayout formatLiveMessageClipLayout = (FormatLiveMessageClipLayout) aUListenerS205S0100000_20.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        formatLiveMessageClipLayout.b = ((Integer) animatedValue).intValue();
        ((FormatLiveMessageClipLayout) aUListenerS205S0100000_20.l0).invalidate();
    }

    public static final void onAnimationUpdate$36(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        com.ss.android.ad.splash.core.ui.compliance.slide.WaveDrawable this$0 = (com.ss.android.ad.splash.core.ui.compliance.slide.WaveDrawable) aUListenerS205S0100000_20.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Paint paint = this$0.a;
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        paint.setAlpha(((Integer) animatedValue).intValue());
        this$0.invalidateSelf();
    }

    public static final void onAnimationUpdate$37(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        com.ss.android.ad.splash.core.ui.compliance.slide.WaveDrawable this$0 = (com.ss.android.ad.splash.core.ui.compliance.slide.WaveDrawable) aUListenerS205S0100000_20.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Paint paint = this$0.a;
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        paint.setAlpha(((Integer) animatedValue).intValue());
        this$0.invalidateSelf();
    }

    public static final void onAnimationUpdate$41(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        CreativeWaveDrawable this$0 = (CreativeWaveDrawable) aUListenerS205S0100000_20.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Paint paint = this$0.d;
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        paint.setAlpha(((Integer) animatedValue).intValue());
        this$0.invalidateSelf();
    }

    public static final void onAnimationUpdate$42(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        CreativeWaveDrawable this$0 = (CreativeWaveDrawable) aUListenerS205S0100000_20.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Paint paint = this$0.d;
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        paint.setAlpha(((Integer) animatedValue).intValue());
        this$0.invalidateSelf();
    }

    public static final void onAnimationUpdate$48(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type android.graphics.PointF");
        PointF pointF = (PointF) animatedValue;
        LinearLayout linearLayout = ((PoiMallCardDislikeDialog) aUListenerS205S0100000_20.l0).mOptionsView;
        Intrinsics.checkNotNull(linearLayout);
        linearLayout.setX(pointF.x);
        LinearLayout linearLayout2 = ((PoiMallCardDislikeDialog) aUListenerS205S0100000_20.l0).mOptionsView;
        Intrinsics.checkNotNull(linearLayout2);
        linearLayout2.setY(pointF.y);
    }

    public static final void onAnimationUpdate$49(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type android.graphics.PointF");
        PointF pointF = (PointF) animatedValue;
        View view = ((PoiMallCardDislikeDialog) aUListenerS205S0100000_20.l0).mSecondInfoView;
        Intrinsics.checkNotNull(view);
        view.setX(pointF.x);
        View view2 = ((PoiMallCardDislikeDialog) aUListenerS205S0100000_20.l0).mSecondInfoView;
        Intrinsics.checkNotNull(view2);
        view2.setY(pointF.y);
    }

    public static final void onAnimationUpdate$50(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type android.graphics.PointF");
        PointF pointF = (PointF) animatedValue;
        LinearLayout linearLayout = ((PoiMallCardDislikeDialog) aUListenerS205S0100000_20.l0).mOptionsView;
        Intrinsics.checkNotNull(linearLayout);
        linearLayout.setX(pointF.x);
        LinearLayout linearLayout2 = ((PoiMallCardDislikeDialog) aUListenerS205S0100000_20.l0).mOptionsView;
        Intrinsics.checkNotNull(linearLayout2);
        linearLayout2.setY(pointF.y);
    }

    public static final void onAnimationUpdate$51(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type android.graphics.PointF");
        PointF pointF = (PointF) animatedValue;
        View view = ((PoiMallCardDislikeDialog) aUListenerS205S0100000_20.l0).mSecondInfoView;
        Intrinsics.checkNotNull(view);
        view.setX(pointF.x);
        View view2 = ((PoiMallCardDislikeDialog) aUListenerS205S0100000_20.l0).mSecondInfoView;
        Intrinsics.checkNotNull(view2);
        view2.setY(pointF.y);
    }

    public static final void onAnimationUpdate$52(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        GradientDrawable gradientDrawable;
        Intrinsics.checkNotNullParameter(it, "it");
        RelativeLayout relativeLayout = ((IconTextEntranceStageView) aUListenerS205S0100000_20.l0).h;
        Drawable background = null;
        if (relativeLayout != null) {
            background = relativeLayout.getBackground();
        }
        if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            gradientDrawable.setColor(((Integer) animatedValue).intValue());
        }
    }

    public static final void onAnimationUpdate$53(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Drawable drawable = ((IconTextEntranceStageView) aUListenerS205S0100000_20.l0).i.getDrawable();
        if (drawable != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            DrawableCompat.setTint(drawable, ((Integer) animatedValue).intValue());
        }
    }

    public static final void onAnimationUpdate$60(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator animation) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(animation, "animation");
        DmtTextView dmtTextView = ((C2253571D2i) aUListenerS205S0100000_20.l0).h;
        LinearLayout.LayoutParams layoutParams2 = null;
        if (dmtTextView != null) {
            layoutParams = dmtTextView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof LinearLayout.LayoutParams) && (layoutParams2 = (LinearLayout.LayoutParams) layoutParams) != null) {
            Object animatedValue = animation.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams2.width = ((Integer) animatedValue).intValue();
        }
        DmtTextView dmtTextView2 = ((C2253571D2i) aUListenerS205S0100000_20.l0).h;
        if (dmtTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView2, layoutParams2);
        }
    }

    public static final void onAnimationUpdate$61(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator animation) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(animation, "animation");
        LinearLayout linearLayout = ((C2253571D2i) aUListenerS205S0100000_20.l0).d;
        LinearLayout.LayoutParams layoutParams2 = null;
        if (linearLayout != null) {
            layoutParams = linearLayout.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof LinearLayout.LayoutParams) && (layoutParams2 = (LinearLayout.LayoutParams) layoutParams) != null) {
            Object animatedValue = animation.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams2.width = ((Integer) animatedValue).intValue();
        }
        LinearLayout linearLayout2 = ((C2253571D2i) aUListenerS205S0100000_20.l0).d;
        if (linearLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, layoutParams2);
        }
    }

    public static final void onAnimationUpdate$64(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((C0WTD) aUListenerS205S0100000_20.l0).LIZLLL.setScaleX(fFloatValue);
        ((C0WTD) aUListenerS205S0100000_20.l0).LIZLLL.setScaleY(fFloatValue);
    }

    public static final void onAnimationUpdate$67(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            f.floatValue();
            ViewGroup viewGroup = ((ImAwardCenterDialog) aUListenerS205S0100000_20.l0).contentView;
            if (viewGroup != null) {
                viewGroup.setAlpha(f.floatValue());
            }
        }
    }

    public static final void onAnimationUpdate$68(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            f.floatValue();
            ViewGroup viewGroup = ((ImAwardCenterDialog) aUListenerS205S0100000_20.l0).contentView;
            if (viewGroup != null) {
                viewGroup.setAlpha(f.floatValue());
            }
        }
    }

    public static final void onAnimationUpdate$78(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C850810XJc c850810XJc = (C850810XJc) aUListenerS205S0100000_20.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        c850810XJc.p = ((Float) animatedValue).floatValue();
        ((C850810XJc) aUListenerS205S0100000_20.l0).invalidate();
    }

    public static final void onAnimationUpdate$80(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        BreathingDotView breathingDotView = (BreathingDotView) aUListenerS205S0100000_20.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        breathingDotView.a = ((Float) animatedValue).floatValue();
        ((BreathingDotView) aUListenerS205S0100000_20.l0).invalidate();
    }

    public static final void onAnimationUpdate$81(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        ViewGroup.LayoutParams layoutParams;
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        DuxButton duxButton = ((VisualSearchResultMainFragment) aUListenerS205S0100000_20.l0).l;
        if (duxButton != null && (layoutParams = duxButton.getLayoutParams()) != null) {
            Object animatedValue = it.getAnimatedValue();
            Integer numValueOf = null;
            if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
                numValueOf = Integer.valueOf((int) f.floatValue());
            }
            Intrinsics.checkNotNull(numValueOf);
            layoutParams.width = numValueOf.intValue();
        }
        DuxButton duxButton2 = ((VisualSearchResultMainFragment) aUListenerS205S0100000_20.l0).l;
        if (duxButton2 != null) {
            duxButton2.requestLayout();
        }
    }

    public static final void onAnimationUpdate$82(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Float f;
        float fFloatValue;
        Float f2;
        Intrinsics.checkNotNullParameter(it, "it");
        DuxButton duxButton = ((VisualSearchResultMainFragment) aUListenerS205S0100000_20.l0).l;
        float fFloatValue2 = 0.0f;
        if (duxButton != null) {
            Object animatedValue = it.getAnimatedValue();
            if ((animatedValue instanceof Float) && (f2 = (Float) animatedValue) != null) {
                fFloatValue = f2.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            duxButton.setTranslationX(fFloatValue);
        }
        DmtTextView dmtTextView = ((VisualSearchResultMainFragment) aUListenerS205S0100000_20.l0).n;
        if (dmtTextView != null) {
            Object animatedValue2 = it.getAnimatedValue();
            if ((animatedValue2 instanceof Float) && (f = (Float) animatedValue2) != null) {
                fFloatValue2 = f.floatValue();
            }
            dmtTextView.setTranslationX(fFloatValue2);
        }
    }

    public static final void onAnimationUpdate$84(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        int iIntValue;
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        DuxButton duxButton = ((VisualSearchResultMainFragment) aUListenerS205S0100000_20.l0).l;
        if (duxButton != null) {
            duxButton.setBackgroundTintList(ColorStateList.valueOf(iIntValue));
        }
    }

    public static final void onAnimationUpdate$85(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C837530Wma c837530Wma = (C837530Wma) aUListenerS205S0100000_20.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        c837530Wma.k = ((Float) animatedValue).floatValue();
        ((C837530Wma) aUListenerS205S0100000_20.l0).invalidate();
    }

    public static final void onAnimationUpdate$86(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C837510WmY c837510WmY = (C837510WmY) aUListenerS205S0100000_20.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        c837510WmY.n = ((Float) animatedValue).floatValue();
        ((C837510WmY) aUListenerS205S0100000_20.l0).invalidate();
    }

    public static final void onAnimationUpdate$87(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ImageView imageView = ((C841930Wtg) aUListenerS205S0100000_20.l0).LIZ;
        if (imageView != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            imageView.setAlpha(((Float) animatedValue).floatValue());
        }
        View view = ((C841930Wtg) aUListenerS205S0100000_20.l0).LIZIZ;
        if (view != null) {
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(1 - ((Float) animatedValue2).floatValue());
        }
    }

    public static final void onAnimationUpdate$93(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ImageView imageView = ((C841930Wtg) aUListenerS205S0100000_20.l0).LIZ;
        if (imageView != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            imageView.setTranslationX(((Float) animatedValue).floatValue());
        }
        View view = ((C841930Wtg) aUListenerS205S0100000_20.l0).LIZIZ;
        if (view != null) {
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            view.setTranslationX(((Float) animatedValue2).floatValue());
        }
    }

    public static final void onAnimationUpdate$94(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ImageView imageView = ((C841930Wtg) aUListenerS205S0100000_20.l0).LIZ;
        if (imageView != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            imageView.setTranslationY(((Float) animatedValue).floatValue());
        }
        View view = ((C841930Wtg) aUListenerS205S0100000_20.l0).LIZIZ;
        if (view != null) {
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            view.setTranslationY(((Float) animatedValue2).floatValue());
        }
    }

    public static final void onAnimationUpdate$96(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view_$_findCachedViewById = ((ThemeSwitchActivity) aUListenerS205S0100000_20.l0)._$_findCachedViewById(R.id.awi);
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view_$_findCachedViewById.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$98(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        C0XT8 c0xt8 = (C0XT8) aUListenerS205S0100000_20.l0;
        c0xt8.update(c0xt8.LJI, c0xt8.LJII, (int) (c0xt8.LJIIIIZZ * fFloatValue), (int) (c0xt8.LJIIIZ * fFloatValue));
    }

    public static final void onAnimationUpdate$10(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Float f;
        float fFloatValue;
        GiftListEdgeTransparentView giftListEdgeTransparentView;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if (animatedValue instanceof Float) {
            f = (Float) animatedValue;
        } else {
            f = null;
        }
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        ViewGroup viewGroupLJIJI = ((GiftMVIPanelView) aUListenerS205S0100000_20.l0).LJIJI();
        if ((viewGroupLJIJI instanceof GiftListEdgeTransparentView) && (giftListEdgeTransparentView = (GiftListEdgeTransparentView) viewGroupLJIJI) != null) {
            giftListEdgeTransparentView.e = new int[]{-1, 0};
            giftListEdgeTransparentView.f = new float[]{1.0f, 1.0f};
            giftListEdgeTransparentView.g = 0.0f;
            giftListEdgeTransparentView.h = C1621630sBy.LIZJ(58.0f) + fFloatValue;
            giftListEdgeTransparentView.invalidate();
            giftListEdgeTransparentView.LIZ();
            giftListEdgeTransparentView.invalidate();
        }
    }

    public static final void onAnimationUpdate$101(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue() + 1.0f;
        RelativeLayout relativeLayout = ((LoadingWebPageActivity) aUListenerS205S0100000_20.l0).a;
        RelativeLayout relativeLayout2 = null;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingLayer");
            relativeLayout = null;
        }
        relativeLayout.setScaleX(fFloatValue);
        RelativeLayout relativeLayout3 = ((LoadingWebPageActivity) aUListenerS205S0100000_20.l0).a;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingLayer");
            relativeLayout3 = null;
        }
        relativeLayout3.setScaleY(fFloatValue);
        RelativeLayout relativeLayout4 = ((LoadingWebPageActivity) aUListenerS205S0100000_20.l0).a;
        if (relativeLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingLayer");
        } else {
            relativeLayout2 = relativeLayout4;
        }
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        relativeLayout2.setAlpha(1.0f - ((Float) animatedValue2).floatValue());
    }

    public static final void onAnimationUpdate$109(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        GoldLikeSendBottomDialog goldLikeSendBottomDialog = (GoldLikeSendBottomDialog) aUListenerS205S0100000_20.l0;
        if (!goldLikeSendBottomDialog.hasPause) {
            goldLikeSendBottomDialog.hasPause = true;
            LottieAnimationView animationView = goldLikeSendBottomDialog.getAnimationView();
            if (animationView != null) {
                animationView.pauseAnimation();
            }
        }
        if (it.getAnimatedFraction() == 1.0f) {
            LottieAnimationView animationView2 = ((GoldLikeSendBottomDialog) aUListenerS205S0100000_20.l0).getAnimationView();
            if (animationView2 != null) {
                animationView2.setVisibility(8);
            }
            LottieAnimationView animationView3 = ((GoldLikeSendBottomDialog) aUListenerS205S0100000_20.l0).getAnimationView();
            if (animationView3 != null) {
                GoldLikeSendBottomDialog goldLikeSendBottomDialog2 = (GoldLikeSendBottomDialog) aUListenerS205S0100000_20.l0;
                if (StringUtilKt.isNotNullOrEmpty(goldLikeSendBottomDialog2.lottieToast)) {
                    DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                    Context context = animationView3.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    DuxToastV2.makeShowSystemToast$default(duxToastV2, context, goldLikeSendBottomDialog2.lottieToast, null, null, 0, true, null, false, 220, null);
                }
            }
        }
    }

    public static final void onAnimationUpdate$11(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Float f;
        float fFloatValue;
        GiftListEdgeTransparentView giftListEdgeTransparentView;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if (animatedValue instanceof Float) {
            f = (Float) animatedValue;
        } else {
            f = null;
        }
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        ViewGroup viewGroupLJIJI = ((GiftMVIPanelView) aUListenerS205S0100000_20.l0).LJIJI();
        if ((viewGroupLJIJI instanceof GiftListEdgeTransparentView) && (giftListEdgeTransparentView = (GiftListEdgeTransparentView) viewGroupLJIJI) != null) {
            giftListEdgeTransparentView.e = new int[]{-1, 0};
            giftListEdgeTransparentView.f = new float[]{1.0f, 1.0f};
            giftListEdgeTransparentView.g = 0.0f;
            giftListEdgeTransparentView.h = C1621630sBy.LIZJ(58.0f) + fFloatValue;
            giftListEdgeTransparentView.invalidate();
            giftListEdgeTransparentView.LIZ();
            giftListEdgeTransparentView.invalidate();
        }
    }

    public static final void onAnimationUpdate$112(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        BgAnimRadioGroup bgAnimRadioGroup = (BgAnimRadioGroup) aUListenerS205S0100000_20.l0;
        View view = bgAnimRadioGroup.h;
        float f = bgAnimRadioGroup.b;
        view.setX(f + ((bgAnimRadioGroup.c - f) * fFloatValue));
        if (fFloatValue == 1.0f) {
            BgAnimRadioGroup bgAnimRadioGroup2 = (BgAnimRadioGroup) aUListenerS205S0100000_20.l0;
            bgAnimRadioGroup2.LIZIZ(((BgAnimRadioGroup) aUListenerS205S0100000_20.l0).getItemTextSelectColor(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(bgAnimRadioGroup2.getContainer(), ((BgAnimRadioGroup) aUListenerS205S0100000_20.l0).a));
        }
    }

    public static final void onAnimationUpdate$118(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        C834010Wgu c834010Wgu = (C834010Wgu) aUListenerS205S0100000_20.l0;
        c834010Wgu.G.getValues(c834010Wgu.f2417m);
        float f = c834010Wgu.f2417m[0];
        C834010Wgu c834010Wgu2 = (C834010Wgu) aUListenerS205S0100000_20.l0;
        c834010Wgu2.r.getValues(c834010Wgu2.f2417m);
        float f2 = c834010Wgu2.f2417m[0] / f;
        Iterator<InterfaceC832290We8> it = ((C834010Wgu) aUListenerS205S0100000_20.l0).B.iterator();
        while (it.hasNext()) {
            it.next().onTransitionChanged(((C834010Wgu) aUListenerS205S0100000_20.l0).D, f2);
        }
    }

    public static final void onAnimationUpdate$132(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        C839610Wpw c839610Wpw;
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((C841830WtW) aUListenerS205S0100000_20.l0).LIZIZ;
        if (view != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            float fLIZ = ViewUtilsKt.LIZ(((Float) animatedValue).floatValue());
            Drawable background = view.getBackground();
            if (background instanceof C839610Wpw) {
                c839610Wpw = (C839610Wpw) background;
            } else {
                c839610Wpw = null;
            }
            if (c839610Wpw != null) {
                if (fLIZ != c839610Wpw.LIZ) {
                    c839610Wpw.LIZ = fLIZ;
                    c839610Wpw.LIZIZ(null);
                    c839610Wpw.invalidateSelf();
                    return;
                }
                return;
            }
            view.setBackground(new C839610Wpw(fLIZ));
            view.setClipToOutline(true);
            view.setElevation(0.0f);
        }
    }

    public static final void onAnimationUpdate$22(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        WindowManager.LayoutParams layoutParams = ((PanelView) aUListenerS205S0100000_20.l0).windowLayoutParams;
        Intrinsics.checkExpressionValueIsNotNull(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if (animatedValue != null) {
            layoutParams.x = ((Integer) animatedValue).intValue();
            int i = ((PanelView) aUListenerS205S0100000_20.l0).windowLayoutParams.x;
            Keva keva = C856950Xco.LIZ;
            if (keva == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mKeva");
            }
            keva.storeInt("position_x", i);
            PanelView panelView = (PanelView) aUListenerS205S0100000_20.l0;
            WindowManager windowManager = panelView.windowManager;
            if (windowManager != null) {
                windowManager.updateViewLayout(panelView, panelView.windowLayoutParams);
                return;
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
    }

    public static final void onAnimationUpdate$23(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        WindowManager.LayoutParams layoutParams = ((PanelView) aUListenerS205S0100000_20.l0).windowLayoutParams;
        Intrinsics.checkExpressionValueIsNotNull(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if (animatedValue != null) {
            layoutParams.y = ((Integer) animatedValue).intValue();
            int i = ((PanelView) aUListenerS205S0100000_20.l0).windowLayoutParams.y;
            Keva keva = C856950Xco.LIZ;
            if (keva == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mKeva");
            }
            keva.storeInt("position_y", i);
            PanelView panelView = (PanelView) aUListenerS205S0100000_20.l0;
            WindowManager windowManager = panelView.windowManager;
            if (windowManager != null) {
                windowManager.updateViewLayout(panelView, panelView.windowLayoutParams);
                return;
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
    }

    public static final void onAnimationUpdate$43(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        C847520X6l this$0 = (C847520X6l) aUListenerS205S0100000_20.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        this$0.f = fFloatValue;
        float f = this$0.h;
        float f2 = (fFloatValue - f) / (this$0.g - f);
        float f3 = this$0.j;
        this$0.i = f3 - ((f3 - this$0.k) * f2);
        float f4 = this$0.n;
        float f5 = f4 + ((this$0.o - f4) * f2);
        this$0.r = Color.argb((int) (this$0.p * f5), 255, 255, 255);
        this$0.s = Color.argb((int) (this$0.q * f5), 255, 255, 255);
        this$0.LIZ();
        this$0.invalidate();
    }

    public static final void onAnimationUpdate$56(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float width = (((MaskAnimationView) aUListenerS205S0100000_20.l0).getWidth() / 2) * fFloatValue;
        float height = (((MaskAnimationView) aUListenerS205S0100000_20.l0).getHeight() / 2) * fFloatValue;
        MaskAnimationView maskAnimationView = (MaskAnimationView) aUListenerS205S0100000_20.l0;
        RectF rectF = maskAnimationView.b;
        PointF pointF = maskAnimationView.a;
        float f = pointF.x;
        rectF.left = f - width;
        rectF.right = f + width;
        float f2 = pointF.y;
        rectF.top = f2 - height;
        rectF.bottom = f2 + height;
        maskAnimationView.postInvalidate();
    }

    public static final void onAnimationUpdate$57(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator animator) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Query queryFind;
        View viewViewNullable;
        Query queryFind2;
        View viewViewNullable2;
        Intrinsics.checkNotNullParameter(animator, "animator");
        Query query = ((DanmakuPortraitFragment) aUListenerS205S0100000_20.l0).getQuery();
        ViewGroup.LayoutParams layoutParams = null;
        if (query != null && (queryFind2 = query.find(R.id.fm7)) != null && (viewViewNullable2 = queryFind2.viewNullable()) != null) {
            layoutParams = viewViewNullable2.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            Object animatedValue = animator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            marginLayoutParams.rightMargin = ((Integer) animatedValue).intValue();
            Query query2 = ((DanmakuPortraitFragment) aUListenerS205S0100000_20.l0).getQuery();
            if (query2 != null && (queryFind = query2.find(R.id.fm7)) != null && (viewViewNullable = queryFind.viewNullable()) != null) {
                viewViewNullable.requestLayout();
            }
        }
    }

    public static final void onAnimationUpdate$65(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        Lazy lazy = FeedMusicAnchorMarqueeOpt.LIZ;
        if (((Number) lazy.getValue()).longValue() > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - ((MarqueeView) aUListenerS205S0100000_20.l0).q >= ((Number) lazy.getValue()).longValue()) {
                ((MarqueeView) aUListenerS205S0100000_20.l0).postInvalidate();
                ((MarqueeView) aUListenerS205S0100000_20.l0).q = jCurrentTimeMillis;
                return;
            }
            return;
        }
        ((MarqueeView) aUListenerS205S0100000_20.l0).postInvalidate();
    }

    public static final void onAnimationUpdate$69(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator animation) {
        float fFloatValue;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Float f = (Float) animation.getAnimatedValue();
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        if (((C858480XfH) aUListenerS205S0100000_20.l0).LJFF == ((C1621630sBy.LJJI() - 20) - C1621630sBy.LIZJ(40.0f)) - r3.LJI) {
            return;
        }
        int i = (int) fFloatValue;
        C858480XfH c858480XfH = (C858480XfH) aUListenerS205S0100000_20.l0;
        if (i == ((int) c858480XfH.LJFF)) {
            return;
        }
        c858480XfH.LJFF = fFloatValue;
        MotionEvent motionEventLIZ = c858480XfH.LIZ(fFloatValue, 2);
        RecyclerView recyclerView = c858480XfH.LIZJ;
        if (recyclerView != null) {
            recyclerView.onTouchEvent(motionEventLIZ);
        }
        motionEventLIZ.recycle();
    }

    public static final void onAnimationUpdate$75(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator animation) {
        boolean z;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        C854920XYx c854920XYx = (C854920XYx) aUListenerS205S0100000_20.l0;
        View viewLJLIIL = c854920XYx.LJLIIL();
        if (viewLJLIIL != null) {
            viewLJLIIL.setAlpha(fFloatValue);
        }
        View viewLJLIIL2 = c854920XYx.LJLIIL();
        boolean z2 = false;
        if (viewLJLIIL2 != null) {
            if (fFloatValue == 1.0f) {
                z = true;
            } else {
                z = false;
            }
            viewLJLIIL2.setEnabled(z);
        }
        View viewLJLIIL3 = c854920XYx.LJLIIL();
        if (viewLJLIIL3 != null) {
            if (fFloatValue == 1.0f) {
                z2 = true;
            }
            viewLJLIIL3.setClickable(z2);
        }
        if (c854920XYx.LJL() != null) {
            View viewLJL = c854920XYx.LJL();
            Intrinsics.checkNotNull(viewLJL);
            viewLJL.setAlpha(Math.min(Math.max(0.0f, 1 - fFloatValue), 1.0f));
        }
        View viewLJJZZIII = c854920XYx.LJJZZIII();
        if (viewLJJZZIII != null) {
            viewLJJZZIII.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$79(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) throws NumberFormatException {
        int iIntValue;
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 1;
        }
        String str = new DecimalFormat("0.0").format(Float.valueOf(iIntValue / 255));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        float f = Float.parseFloat(str);
        View view_$_findCachedViewById = ((ECSearchABFragment) aUListenerS205S0100000_20.l0)._$_findCachedViewById(R.id.w4w);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setAlpha(f);
        }
    }

    public static final void onAnimationUpdate$83(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        DmtTextView dmtTextView;
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        DmtTextView dmtTextView2 = ((VisualSearchResultMainFragment) aUListenerS205S0100000_20.l0).n;
        Float f2 = null;
        if (dmtTextView2 != null) {
            Object animatedValue = it.getAnimatedValue();
            if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = 1.0f;
            }
            dmtTextView2.setAlpha(fFloatValue);
        }
        Object animatedValue2 = it.getAnimatedValue();
        if (animatedValue2 instanceof Float) {
            f2 = (Float) animatedValue2;
        }
        if (Intrinsics.areEqual(f2, 0.0f) && (dmtTextView = ((VisualSearchResultMainFragment) aUListenerS205S0100000_20.l0).n) != null) {
            dmtTextView.setVisibility(4);
        }
    }

    public static final void onAnimationUpdate$90(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        C839630Wpy c839630Wpy;
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((C841930Wtg) aUListenerS205S0100000_20.l0).LIZIZ;
        if (view != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            float fLIZ = ViewUtilsKt.LIZ(((Float) animatedValue).floatValue());
            Drawable background = view.getBackground();
            if (background instanceof C839630Wpy) {
                c839630Wpy = (C839630Wpy) background;
            } else {
                c839630Wpy = null;
            }
            if (c839630Wpy != null) {
                if (fLIZ != c839630Wpy.LIZ) {
                    c839630Wpy.LIZ = fLIZ;
                    c839630Wpy.LIZIZ(null);
                    c839630Wpy.invalidateSelf();
                    return;
                }
                return;
            }
            view.setBackground(new C839630Wpy(fLIZ));
            view.setClipToOutline(true);
            view.setElevation(0.0f);
        }
    }

    public static final void onAnimationUpdate$95(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((Guideline) ((ThemeSwitchActivity) aUListenerS205S0100000_20.l0)._$_findCachedViewById(R.id.k6x)).setGuidelineEnd((int) (((ThemeSwitchActivity) aUListenerS205S0100000_20.l0).g + (it.getAnimatedFraction() * ((ThemeSwitchActivity) aUListenerS205S0100000_20.l0).f) + DimensUtilKt.getDp(24) + ((ThemeSwitchActivity) aUListenerS205S0100000_20.l0)._$_findCachedViewById(R.id.d_p_res_0x7f0a1fe3).getHeight()));
    }

    public static final void onAnimationUpdate$99(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        C0XT8 c0xt8 = (C0XT8) aUListenerS205S0100000_20.l0;
        int i = c0xt8.LJI;
        int iLIZIZ = c0xt8.LJII - ((int) (C085A.LIZIZ(38) * fFloatValue));
        C0XT8 c0xt82 = (C0XT8) aUListenerS205S0100000_20.l0;
        int i2 = c0xt82.LJIIIIZZ;
        double d = fFloatValue;
        int i3 = c0xt82.LJIIIZ;
        c0xt8.update(i, iLIZIZ, (int) (i2 - ((i2 * 0.7d) * d)), (int) (i3 - ((i3 * 0.7d) * d)));
    }

    public static final void onAnimationUpdate$116(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator valueAnimator) {
        Object animatedValue;
        View viewLIZIZ = ((TransitionLayout) aUListenerS205S0100000_20.l0).LIZIZ();
        if (viewLIZIZ != null) {
            if (valueAnimator != null && (animatedValue = valueAnimator.getAnimatedValue()) != null) {
                float fFloatValue = ((Float) animatedValue).floatValue();
                TransitionLayout transitionLayout = (TransitionLayout) aUListenerS205S0100000_20.l0;
                Rect rect = transitionLayout.c;
                Rect rect2 = transitionLayout.a;
                int i = rect2.left;
                Rect rect3 = transitionLayout.b;
                rect.left = (int) (i + ((rect3.left - i) * fFloatValue));
                rect.top = (int) (rect2.top + ((rect3.top - r2) * fFloatValue));
                rect.right = (int) (rect2.right + ((rect3.right - r2) * fFloatValue));
                rect.bottom = (int) (rect2.bottom + ((rect3.bottom - r2) * fFloatValue));
                transitionLayout.LIZLLL(rect, viewLIZIZ);
                TransitionLayout transitionLayout2 = (TransitionLayout) aUListenerS205S0100000_20.l0;
                int i2 = transitionLayout2.k;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            Iterator<InterfaceC832290We8> it = transitionLayout2.n.iterator();
                            while (it.hasNext()) {
                                InterfaceC832290We8 next = it.next();
                                TransitionLayout transitionLayout3 = (TransitionLayout) aUListenerS205S0100000_20.l0;
                                next.onTransitionChanged(transitionLayout3.k, transitionLayout3.o * (1 - fFloatValue));
                            }
                            return;
                        }
                        return;
                    }
                    Iterator<InterfaceC832290We8> it2 = transitionLayout2.n.iterator();
                    while (it2.hasNext()) {
                        InterfaceC832290We8 next2 = it2.next();
                        TransitionLayout transitionLayout4 = (TransitionLayout) aUListenerS205S0100000_20.l0;
                        int i3 = transitionLayout4.k;
                        float f = transitionLayout4.o;
                        next2.onTransitionChanged(i3, f + ((1 - f) * fFloatValue));
                    }
                    return;
                }
                Iterator<InterfaceC832290We8> it3 = transitionLayout2.n.iterator();
                while (it3.hasNext()) {
                    it3.next().onTransitionChanged(((TransitionLayout) aUListenerS205S0100000_20.l0).k, fFloatValue);
                }
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Float");
        }
    }

    public static final void onAnimationUpdate$97(AUListenerS205S0100000_20 aUListenerS205S0100000_20, ValueAnimator it) {
        boolean z;
        SkinPreviewManager skinPreviewManager;
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        MutableLiveData<Integer> mutableLiveData2;
        Integer value2;
        Intrinsics.checkNotNullParameter(it, "it");
        SkinPreviewManager skinPreviewManager2 = ((ThemeSwitchActivity) aUListenerS205S0100000_20.l0).d;
        if (skinPreviewManager2 != null && (mutableLiveData2 = skinPreviewManager2.a) != null && (value2 = mutableLiveData2.getValue()) != null && value2.intValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        if ((z && ((ThemeSwitchActivity) aUListenerS205S0100000_20.l0).o) || ((skinPreviewManager = ((ThemeSwitchActivity) aUListenerS205S0100000_20.l0).d) != null && (mutableLiveData = skinPreviewManager.a) != null && (value = mutableLiveData.getValue()) != null && value.intValue() == 1 && !((ThemeSwitchActivity) aUListenerS205S0100000_20.l0).o)) {
            View view_$_findCachedViewById = ((ThemeSwitchActivity) aUListenerS205S0100000_20.l0)._$_findCachedViewById(R.id.wcb);
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view_$_findCachedViewById.setScaleX(((Float) animatedValue).floatValue());
            View view_$_findCachedViewById2 = ((ThemeSwitchActivity) aUListenerS205S0100000_20.l0)._$_findCachedViewById(R.id.wcb);
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            view_$_findCachedViewById2.setScaleY(((Float) animatedValue2).floatValue());
            return;
        }
        View view_$_findCachedViewById3 = ((ThemeSwitchActivity) aUListenerS205S0100000_20.l0)._$_findCachedViewById(R.id.wdf);
        Object animatedValue3 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
        view_$_findCachedViewById3.setScaleX(((Float) animatedValue3).floatValue());
        View view_$_findCachedViewById4 = ((ThemeSwitchActivity) aUListenerS205S0100000_20.l0)._$_findCachedViewById(R.id.wdf);
        Object animatedValue4 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue4, "null cannot be cast to non-null type kotlin.Float");
        view_$_findCachedViewById4.setScaleY(((Float) animatedValue4).floatValue());
    }
}
