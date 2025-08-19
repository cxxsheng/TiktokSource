package Y;

import X.AbstractC20793016Ib;
import X.AbstractC21459318rk;
import X.AbstractC21601019Yv;
import X.AbstractViewOnClickListenerC2252161Cyh;
import X.AnonymousClass1938;
import X.AnonymousClass1955;
import X.AnonymousClass1957;
import X.C09BC;
import X.C0YU2;
import X.C1012950cME;
import X.C18W1;
import X.C18WD;
import X.C18WK;
import X.C18WL;
import X.C18WZ;
import X.C18XO;
import X.C18Y0;
import X.C18YD;
import X.C18ZD;
import X.C192240102p;
import X.C192F;
import X.C192H;
import X.C195J;
import X.C195K;
import X.C195L;
import X.C195N;
import X.C195Y;
import X.C197800ij;
import X.C1986107jU;
import X.C19Z9;
import X.C21290218Dh;
import X.C21313918Mk;
import X.C21331618Tf;
import X.C21339218Wd;
import X.C21340918Wu;
import X.C21341018Wv;
import X.C21348518Zs;
import X.C21358618bV;
import X.C21359218bb;
import X.C21381818fF;
import X.C21388218gH;
import X.C21410618jt;
import X.C21426618mT;
import X.C21458518rc;
import X.C21461518s6;
import X.C21461918sA;
import X.C21463318sO;
import X.C215237195c;
import X.C21586219Td;
import X.C21604219a1;
import X.C21604419a3;
import X.C21606819aR;
import X.C21607119aU;
import X.C21607219aV;
import X.C2198208cb;
import X.C847540X6n;
import X.C929230aBC;
import X.InterfaceC21355618b1;
import X.InterfaceC21459818rp;
import X.InterfaceC21462718sI;
import X.InterfaceC21467218t1;
import X.InterfaceC21598119Xs;
import X.ViewOnAttachStateChangeListenerC21488318wQ;
import X.ViewOnClickListenerC21413818kP;
import X.ViewTreeObserverOnDrawListenerC21381918fG;
import X.ViewTreeObserverOnDrawListenerC21382118fI;
import X.ViewTreeObserverOnGlobalLayoutListenerC21586319Te;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.media.MediaPlayer;
import android.text.TextUtils;
import android.util.LruCache;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsManager;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.bytedance.android.ad.sdk.api.applog.IAppLogDepend;
import com.bytedance.android.ad.sdk.api.image.IAdImageDownloadListener;
import com.bytedance.android.ad.sdk.impl.settings.SettingsManager;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.LiteBidHotAddLogoSettings;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdBlockMaskDurationExperiment;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ad.splash.core.event.SplashMonitorEventManager;
import com.ss.android.ad.splash.core.realtime.SplashAdRealtimeManager;
import com.ss.android.ad.splash.core.realtime.SplashRealtimeState;
import com.ss.android.ad.splash.core.ui.parallax.BDASplashParallaxStrategy;
import com.ss.android.ad.splash.flip.SplashAdFlipCardView;
import com.ss.android.ad.splash.parallax.SplashParallaxStyleView;
import com.ss.android.ad.splash.slide.giftmeet.SplashGiftMeetContainerView;
import com.ss.android.common.lib.MobClickCombiner;
import com.ss.android.excitingvideo.ExcitingVideoActivity;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils;
import com.ss.android.excitingvideo.network.BaseRequest;
import com.ss.android.excitingvideo.sdk.ExcitingVideoFragment;
import com.ss.android.excitingvideo.sdk.ExcitingVideoNativeFragmentV2;
import com.ss.android.excitingvideo.utils.extensions.ExtensionsKt;
import com.ss.android.excitingvideo.video.VideoController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.ui.FeedAnchorLayout;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.commercialize.abtest.AdDisableUnusedTraceExp;
import com.ss.android.ugc.aweme.commercialize.button.ButtonAdBottomLabelView;
import com.ss.android.ugc.aweme.commercialize.depend.AdCardDependManager;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.utils.AdCardTraceLogger;
import com.ss.android.ugc.aweme.commercialize.utils.AdShowUtilsServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.views.AdHalfWebPageContainer;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import com.ss.android.ugc.aweme.feed.ui.AvatarImageWithLive;
import com.ss.android.ugc.aweme.feed.ui.TreasureBoxView;
import com.ss.android.ugc.aweme.festival.common.FestivalResHandler;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.sub.sharevideotask.ShareVideoTaskManager;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.metrics.EnterPersonalDetailEvent;
import com.ss.android.ugc.aweme.metrics.VideoPlayEvent;
import com.ss.android.ugc.aweme.miniapp.card.MicroAppVideoCardView;
import com.ss.android.ugc.aweme.miniapp.live.LivePlayerInitHelper;
import com.ss.android.ugc.aweme.pad_api.experiment.PadLongPressSpeedExperiment;
import com.ss.android.ugc.aweme.playable.interactive.service.InteractivePlayableServiceImpl;
import com.ss.android.ugc.aweme.profile.settings.PrivacyPolicyEnterOnSlideConfig;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.views.MentionTextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS981S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public class ARunnableS380S0100000_44 implements Runnable {
    public final int $t;
    public Object l0;

    public static final void run$100(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ViewOnClickListenerC21413818kP.setWebReportStyle$lambda$1((ViewOnClickListenerC21413818kP) aRunnableS380S0100000_44.l0);
    }

    public static final void run$12(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ALambdaS981S0100000_44.lambda$semisugar$invoke$lambda$0$0$0((AtomicInteger) aRunnableS380S0100000_44.l0);
    }

    public static final void run$23(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ((BaseAd) aRunnableS380S0100000_44.l0).getSlimmedAdJsonObject();
    }

    public static final void run$24(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ((BaseRequest) aRunnableS380S0100000_44.l0).execute();
    }

    public static final void run$25(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ((ExcitingVideoFragment) aRunnableS380S0100000_44.l0).lambda$removeRewardStateView$1();
    }

    public static final void run$26(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ((ExcitingVideoFragment) aRunnableS380S0100000_44.l0).createNativeFragment();
    }

    public static final void run$27(ARunnableS380S0100000_44 aRunnableS380S0100000_44) throws JSONException {
        ((ExcitingVideoFragment) aRunnableS380S0100000_44.l0).createDrawAdFragment();
    }

    public static final void run$28(ARunnableS380S0100000_44 aRunnableS380S0100000_44) throws JSONException {
        ((ExcitingVideoFragment) aRunnableS380S0100000_44.l0).createDynamicAdFragment();
    }

    public static final void run$29(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ((ExcitingVideoFragment) aRunnableS380S0100000_44.l0).lambda$addRewardStateView$0();
    }

    public static final void run$32(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        VideoController.runOnUIThread$lambda$8((Function0) aRunnableS380S0100000_44.l0);
    }

    public static final void run$81(ARunnableS380S0100000_44 aRunnableS380S0100000_44) throws JSONException {
        ExcitingSdkMonitorUtils.monitorAdLifecycleTimestamp((VideoAd) aRunnableS380S0100000_44.l0);
    }

    public static final void run$84(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ((MicroAppVideoCardView) aRunnableS380S0100000_44.l0).getClass();
    }

    public static final void run$86(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ExtensionsKt.runOnUiThread$lambda$0((Function0) aRunnableS380S0100000_44.l0);
    }

    public static final void run$99(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ViewOnClickListenerC21413818kP.setReportViewVisible$lambda$0((ViewOnClickListenerC21413818kP) aRunnableS380S0100000_44.l0);
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException, Resources.NotFoundException {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
            case 11:
                run$11(this);
                break;
            case 12:
                run$12(this);
                break;
            case 13:
                run$13(this);
                break;
            case 14:
                run$14(this);
                break;
            case 15:
                run$15(this);
                break;
            case 16:
                run$16(this);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                run$17(this);
                break;
            case 18:
                run$18(this);
                break;
            case 19:
                run$19(this);
                break;
            case 20:
                run$20(this);
                break;
            case 21:
                run$21(this);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                run$22(this);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                run$23(this);
                break;
            case 24:
                run$24(this);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                run$25(this);
                break;
            case 26:
                run$26(this);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                run$27(this);
                break;
            case 28:
                run$28(this);
                break;
            case 29:
                run$29(this);
                break;
            case 30:
                run$30(this);
                break;
            case 31:
                run$31(this);
                break;
            case 32:
                run$32(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                run$33(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                run$34(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                run$35(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                run$36(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                run$37(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                run$38(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                run$39(this);
                break;
            case 40:
                run$40(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                run$41(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                run$42(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                run$43(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                run$44(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                run$45(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                run$46(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                run$47(this);
                break;
            case 48:
                run$48(this);
                break;
            case 49:
                run$49(this);
                break;
            case 50:
                run$50(this);
                break;
            case 51:
                run$51(this);
                break;
            case 52:
                run$52(this);
                break;
            case 53:
                run$53(this);
                break;
            case 54:
                run$54(this);
                break;
            case 55:
                run$55(this);
                break;
            case 56:
                run$56(this);
                break;
            case 57:
                run$57(this);
                break;
            case 58:
                run$58(this);
                break;
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                run$59(this);
                break;
            case 60:
                run$60(this);
                break;
            case 61:
                run$61(this);
                break;
            case BaseNotice.CREATOR /* 62 */:
                run$62(this);
                break;
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                run$63(this);
                break;
            case 64:
                run$64(this);
                break;
            case 65:
                run$65(this);
                break;
            case 66:
                run$66(this);
                break;
            case 67:
                run$67(this);
                break;
            case 68:
                run$68(this);
                break;
            case 69:
                run$69(this);
                break;
            case 70:
                run$70(this);
                break;
            case 71:
                run$71(this);
                break;
            case 72:
                run$72(this);
                break;
            case 73:
                run$73(this);
                break;
            case 74:
                run$74(this);
                break;
            case 75:
                run$75(this);
                break;
            case 76:
                run$76(this);
                break;
            case 77:
                run$77(this);
                break;
            case 78:
                run$78(this);
                break;
            case 79:
                run$79(this);
                break;
            case 80:
                run$80(this);
                break;
            case 81:
                run$81(this);
                break;
            case 82:
                run$82(this);
                break;
            case 83:
                run$83(this);
                break;
            case 84:
                run$84(this);
                break;
            case 85:
                run$85(this);
                break;
            case 86:
                run$86(this);
                break;
            case 87:
                run$87(this);
                break;
            case 88:
                run$88(this);
                break;
            case 89:
                run$89(this);
                break;
            case 90:
                run$90(this);
                break;
            case 91:
                run$91(this);
                break;
            case 92:
                run$92(this);
                break;
            case 93:
                run$93(this);
                break;
            case 94:
                run$94(this);
                break;
            case 95:
                run$95(this);
                break;
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                run$96(this);
                break;
            case 97:
                run$97(this);
                break;
            case 98:
                run$98(this);
                break;
            case 99:
                run$99(this);
                break;
            case 100:
                run$100(this);
                break;
            case 101:
                run$101(this);
                break;
            case 102:
                run$102(this);
                break;
            case 103:
                run$103(this);
                break;
            case 104:
                run$104(this);
                break;
            case 105:
                run$105(this);
                break;
            case 106:
                run$106(this);
                break;
            case 107:
                run$107(this);
                break;
            case 108:
                run$108(this);
                break;
            case 109:
                run$109(this);
                break;
            case 110:
                run$110(this);
                break;
            case 111:
                run$111(this);
                break;
            case 112:
                run$112(this);
                break;
            case 113:
                run$113(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$104(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ((AbstractC21601019Yv) aRunnableS380S0100000_44.l0).getClass();
    }

    public static final void run$105(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ((AbstractC21601019Yv) aRunnableS380S0100000_44.l0).LJIILJJIL();
    }

    public static final void run$107(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ((AbstractC21601019Yv) aRunnableS380S0100000_44.l0).LJIILL();
    }

    public static final void run$108(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ((AbstractC21601019Yv) aRunnableS380S0100000_44.l0).LJIIJJI();
    }

    public static final void run$110(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ((AbstractC21601019Yv) aRunnableS380S0100000_44.l0).getClass();
    }

    public static final void run$36(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ((FeedAnchorLayout) aRunnableS380S0100000_44.l0).LJIILL();
    }

    public static final void run$39(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ((ButtonAdBottomLabelView) aRunnableS380S0100000_44.l0).LJJ();
    }

    public static final void run$5(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ((C21381818fF) aRunnableS380S0100000_44.l0).LIZIZ = null;
    }

    public static final void run$51(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ((TreasureBoxView) aRunnableS380S0100000_44.l0).LJII();
    }

    public static final void run$54(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ((C0YU2) aRunnableS380S0100000_44.l0).LIZJ();
    }

    public static final void run$63(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ((TreasureBoxView) aRunnableS380S0100000_44.l0).LJII();
    }

    public static final void run$73(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ((VideoPlayEvent) aRunnableS380S0100000_44.l0).LJII = false;
    }

    public static final void run$75(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ((VideoPlayEvent) aRunnableS380S0100000_44.l0).LJII = true;
    }

    public static final void run$76(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ((VideoPlayEvent) aRunnableS380S0100000_44.l0).LJII = false;
    }

    public static final void run$77(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ((VideoPlayEvent) aRunnableS380S0100000_44.l0).LJII = true;
    }

    public static final void run$78(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ((LivePlayerInitHelper) aRunnableS380S0100000_44.l0).tryInitLivePlayer();
    }

    public static final void run$79(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ((C21388218gH) aRunnableS380S0100000_44.l0).LIZJ();
    }

    public static final void run$91(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ((LivePlayerInitHelper) aRunnableS380S0100000_44.l0).tryInitLivePlayer();
    }

    public static final void run$98(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ((AbstractC20793016Ib) aRunnableS380S0100000_44.l0).post();
    }

    public static final void run$0(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        C21410618jt this$0 = (C21410618jt) aRunnableS380S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.LIZIZ.LIZ();
    }

    public static final void run$1(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        IAdImageDownloadListener iAdImageDownloadListener = (IAdImageDownloadListener) aRunnableS380S0100000_44.l0;
        if (iAdImageDownloadListener != null) {
            iAdImageDownloadListener.onSuccess();
        }
    }

    public static final void run$10(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        C18Y0 it = (C18Y0) aRunnableS380S0100000_44.l0;
        Intrinsics.checkNotNullParameter(it, "$it");
        it.commit();
    }

    public static final void run$106(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ((AbstractC21601019Yv) aRunnableS380S0100000_44.l0).b.LJIJJ();
    }

    public static final void run$111(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        AbstractC21601019Yv abstractC21601019Yv = (AbstractC21601019Yv) aRunnableS380S0100000_44.l0;
        abstractC21601019Yv.LJFF(abstractC21601019Yv.j);
    }

    public static final void run$113(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        C18WL this$0 = (C18WL) aRunnableS380S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.LIZ();
    }

    public static final void run$19(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        View this_requestAccessibilityFocus = (View) aRunnableS380S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this_requestAccessibilityFocus, "$this_requestAccessibilityFocus");
        this_requestAccessibilityFocus.sendAccessibilityEvent(128);
    }

    public static final void run$22(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        C21463318sO this$0 = (C21463318sO) aRunnableS380S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.LIZLLL();
    }

    public static final void run$30(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ExcitingVideoNativeFragmentV2 this$0 = (ExcitingVideoNativeFragmentV2) aRunnableS380S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
    }

    public static final void run$31(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        Function0 block = (Function0) aRunnableS380S0100000_44.l0;
        Intrinsics.checkNotNullParameter(block, "$block");
        block.invoke();
    }

    public static final void run$33(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        InterfaceC21598119Xs interfaceC21598119Xs = ((FeedAnchorLayout) aRunnableS380S0100000_44.l0).r;
        if (interfaceC21598119Xs != null) {
            interfaceC21598119Xs.LJ();
        }
    }

    public static final void run$34(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        InterfaceC21598119Xs interfaceC21598119Xs = ((FeedAnchorLayout) aRunnableS380S0100000_44.l0).r;
        if (interfaceC21598119Xs != null) {
            interfaceC21598119Xs.LJII();
        }
    }

    public static final void run$35(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        InterfaceC21598119Xs interfaceC21598119Xs = ((FeedAnchorLayout) aRunnableS380S0100000_44.l0).r;
        if (interfaceC21598119Xs != null) {
            interfaceC21598119Xs.LIZLLL();
        }
    }

    public static final void run$37(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        InterfaceC21598119Xs interfaceC21598119Xs = ((FeedAnchorLayout) aRunnableS380S0100000_44.l0).r;
        if (interfaceC21598119Xs != null) {
            interfaceC21598119Xs.LJIILIIL();
        }
    }

    public static final void run$44(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        AnonymousClass1955 anonymousClass1955 = (AnonymousClass1955) aRunnableS380S0100000_44.l0;
        AnonymousClass1938.LIZ(anonymousClass1955.LJFF, anonymousClass1955.LJIIIZ);
    }

    public static final void run$49(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ((C21604219a1) aRunnableS380S0100000_44.l0).D.setAnimation("anim_follow_people_style_new_huoshan.json");
    }

    public static final void run$50(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ((C21604219a1) aRunnableS380S0100000_44.l0).D.setAnimation("anim_follow_people_style_new_jx.json");
    }

    public static final void run$52(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ((C21604219a1) aRunnableS380S0100000_44.l0).D.setAnimation("anim_follow_people_style_new.json");
    }

    public static final void run$53(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ((C21604419a3) aRunnableS380S0100000_44.l0).a.LJJLIIIJLLLLLLLZ();
    }

    public static final void run$56(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ((C21604219a1) aRunnableS380S0100000_44.l0).D.setAnimation("anim_show_follow_people_style_new_jx.json");
    }

    public static final void run$57(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ((C21607219aV) aRunnableS380S0100000_44.l0).c.setVisibility(0);
    }

    public static final void run$58(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ((C21604219a1) aRunnableS380S0100000_44.l0).D.setAnimation("anim_show_follow_people_style_new.json");
    }

    public static final void run$60(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        C1012950cME.LIZJ(((C21607119aU) aRunnableS380S0100000_44.l0).c);
    }

    public static final void run$66(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        C21606819aR c21606819aR = (C21606819aR) aRunnableS380S0100000_44.l0;
        c21606819aR.r.setImageDrawable(c21606819aR.A);
    }

    public static final void run$67(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        C21606819aR c21606819aR = (C21606819aR) aRunnableS380S0100000_44.l0;
        c21606819aR.r.setImageDrawable(c21606819aR.A);
    }

    public static final void run$69(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ((AvatarImageWithLive) aRunnableS380S0100000_44.l0).b.setBackgroundResource(R.drawable.__res_0x7f0813ef);
    }

    public static final void run$71(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ((C19Z9) aRunnableS380S0100000_44.l0).d.LJJI();
    }

    public static final void run$72(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ((AvatarImageWithLive) aRunnableS380S0100000_44.l0).b.setBackgroundResource(R.drawable.__res_0x7f0813f1);
    }

    public static final void run$8(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        C21359218bb this$0 = (C21359218bb) aRunnableS380S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.LIZLLL.LIZIZ();
    }

    public static final void run$85(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ((MicroAppVideoCardView) aRunnableS380S0100000_44.l0).setVisibility(8);
    }

    public static final void run$87(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        C847540X6n this_apply = (C847540X6n) aRunnableS380S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        this_apply.LIZIZ();
    }

    public static final void run$89(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        C21358618bV this$0 = (C21358618bV) aRunnableS380S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.LJIILIIL("sheo渲染超时");
    }

    public static final void run$9(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        C18Y0 it = (C18Y0) aRunnableS380S0100000_44.l0;
        Intrinsics.checkNotNullParameter(it, "$it");
        it.apply();
    }

    public static final void run$96(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        SettingsManager this$0 = (SettingsManager) aRunnableS380S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.LIZJ();
    }

    public static final void run$103(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        BDASplashParallaxStrategy this$0 = (BDASplashParallaxStrategy) aRunnableS380S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i = 0;
        this$0.LJII = false;
        float[] fArr = new float[3];
        do {
            fArr[i] = 0.0f;
            i++;
        } while (i < 3);
        this$0.LJIIIZ = fArr;
        this$0.LJIIJJI = null;
        this$0.LJIIL = null;
    }

    public static final void run$109(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        AbstractC21601019Yv abstractC21601019Yv = (AbstractC21601019Yv) aRunnableS380S0100000_44.l0;
        Object obj = abstractC21601019Yv.h.get("video_params");
        if (obj != null) {
            abstractC21601019Yv.onChanged(new C09BC("video_params", obj));
        }
    }

    public static final void run$112(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        C18WL this$0 = (C18WL) aRunnableS380S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        C18WZ.LIZIZ().submit(new ARunnableS380S0100000_44(this$0, 113));
        C18WL.LJIIIZ = false;
    }

    public static final void run$13(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        Runnable savePreloadDataRunnable = (Runnable) aRunnableS380S0100000_44.l0;
        Intrinsics.checkNotNullParameter(savePreloadDataRunnable, "$savePreloadDataRunnable");
        C18WZ.LIZIZ().submit(savePreloadDataRunnable);
    }

    public static final void run$18(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        SplashGiftMeetContainerView this$0 = (SplashGiftMeetContainerView) aRunnableS380S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        InterfaceC21355618b1 interfaceC21355618b1 = this$0.g;
        if (interfaceC21355618b1 != null) {
            interfaceC21355618b1.start();
        }
    }

    public static final void run$2(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        C21381818fF c21381818fF = (C21381818fF) aRunnableS380S0100000_44.l0;
        c21381818fF.getClass();
        EnsureManager.ensureNotReachHere("splash_apm_no_remove_load_mask");
        SplashAdLogger.COMMON.i("兜底逻辑，移除黑色抖音logo");
        c21381818fF.LIZ();
    }

    public static final void run$3(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        C21381818fF c21381818fF = (C21381818fF) aRunnableS380S0100000_44.l0;
        c21381818fF.LIZIZ.bringToFront();
        if (!SplashAdBlockMaskDurationExperiment.LIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(c21381818fF.LIZIZ.getViewTreeObserver(), c21381818fF.LJ);
        }
    }

    public static final void run$45(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        if (((C195N) aRunnableS380S0100000_44.l0).LIZ.LJI.e) {
            AdCardDependManager adCardDependManager = AdCardDependManager.LIZIZ;
            if (adCardDependManager.LIZ() != null) {
                adCardDependManager.LIZ().LJIIIZ();
            }
        }
    }

    public static final void run$46(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        if (((C195L) aRunnableS380S0100000_44.l0).LIZ.LJIILIIL.e) {
            AdCardDependManager adCardDependManager = AdCardDependManager.LIZIZ;
            if (adCardDependManager.LIZ() != null) {
                adCardDependManager.LIZ().LJIIIZ();
            }
        }
    }

    public static final void run$47(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        AnonymousClass1955 anonymousClass1955 = (AnonymousClass1955) aRunnableS380S0100000_44.l0;
        C195J c195j = anonymousClass1955.LJJIJL;
        if (c195j != null) {
            c195j.a.setValue(new C192F(false, AnonymousClass1938.LJIIZILJ(anonymousClass1955.LIZLLL)));
        }
        anonymousClass1955.LJIILLIIL();
    }

    public static final void run$55(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        C21604219a1 c21604219a1 = (C21604219a1) aRunnableS380S0100000_44.l0;
        C0YU2 c0yu2 = c21604219a1.f4523J;
        if (c0yu2 != null && C197800ij.LIZ) {
            c0yu2.LJIILIIL = true;
            c21604219a1.M = false;
            c21604219a1.LJJLIIIJLLLLLLLZ();
        }
    }

    public static final void run$6(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ViewTreeObserverOnDrawListenerC21382118fI viewTreeObserverOnDrawListenerC21382118fI = (ViewTreeObserverOnDrawListenerC21382118fI) aRunnableS380S0100000_44.l0;
        View view = viewTreeObserverOnDrawListenerC21382118fI.a.LIZIZ;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnDrawListener(view.getViewTreeObserver(), viewTreeObserverOnDrawListenerC21382118fI.a.LJ);
        }
    }

    public static final void run$62(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ((C21604219a1) aRunnableS380S0100000_44.l0).getClass();
        ((IAwemeHotsoonService) ServiceManager.get().getService(IAwemeHotsoonService.class)).LJI();
    }

    public static final void run$65(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ViewTreeObserverOnGlobalLayoutListenerC21586319Te viewTreeObserverOnGlobalLayoutListenerC21586319Te = (ViewTreeObserverOnGlobalLayoutListenerC21586319Te) aRunnableS380S0100000_44.l0;
        if (viewTreeObserverOnGlobalLayoutListenerC21586319Te.c.r.getLineCount() != 0) {
            MentionTextView mentionTextView = viewTreeObserverOnGlobalLayoutListenerC21586319Te.c.r;
            mentionTextView.setLines(mentionTextView.getLineCount());
            viewTreeObserverOnGlobalLayoutListenerC21586319Te.c.getClass();
        }
    }

    public static final void run$7(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ViewTreeObserverOnDrawListenerC21381918fG viewTreeObserverOnDrawListenerC21381918fG = (ViewTreeObserverOnDrawListenerC21381918fG) aRunnableS380S0100000_44.l0;
        ViewGroup viewGroup = viewTreeObserverOnDrawListenerC21381918fG.a.LIZ;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnDrawListener(viewGroup.getViewTreeObserver(), viewTreeObserverOnDrawListenerC21381918fG.a.LJII);
        }
    }

    public static final void run$70(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        C21606819aR c21606819aR = (C21606819aR) aRunnableS380S0100000_44.l0;
        c21606819aR.getClass();
        LruCache<String, Drawable> lruCache = FestivalResHandler.LIZ;
        c21606819aR.r.setTag(R.id.x_a_res_0x7f0a9eaa, Boolean.FALSE);
        c21606819aR.r.setImageDrawable(c21606819aR.A);
    }

    public static final void run$74(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        EnterPersonalDetailEvent enterPersonalDetailEvent = (EnterPersonalDetailEvent) aRunnableS380S0100000_44.l0;
        if (!TextUtils.isEmpty(enterPersonalDetailEvent.LJZL)) {
            enterPersonalDetailEvent.LIZLLL("task_id", enterPersonalDetailEvent.LJZL);
        }
    }

    public static final void run$83(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ViewOnAttachStateChangeListenerC21488318wQ this$0 = (ViewOnAttachStateChangeListenerC21488318wQ) aRunnableS380S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!this$0.d) {
            this$0.pauseWebView();
        }
    }

    public static final void run$88(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        C21461918sA this$0 = (C21461918sA) aRunnableS380S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        InterfaceC21462718sI interfaceC21462718sI = this$0.a;
        if (interfaceC21462718sI != null && ((C21461518s6) interfaceC21462718sI).LIZ.isShowing) {
            C21458518rc.LIZ.onReceiveEvent(new AbstractC21459318rk() { // from class: X.14VP
                @Override // X.AbstractC21459318rk
                public final JSONObject LIZ() {
                    return new JSONObject();
                }
            });
        }
    }

    public static final void run$92(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        final HashMap map = (HashMap) aRunnableS380S0100000_44.l0;
        C18WD.LIZ().getClass();
        new C18WK(map) { // from class: X.18WE
            @Override // X.C18WK, com.ss.android.ad.splash.core.network.AbsSplashRequest
            public final boolean LIZIZ() {
                if (C18WZ.LIZLLL().LJJIJIIJIL && Intrinsics.areEqual(((LinkedHashMap) this.LJII).get("downgrade_mode"), ProfileManager.VERSION)) {
                    return super.LIZIZ();
                }
                return true;
            }

            {
                if (map != null) {
                    this.LJII.putAll(map);
                }
            }
        }.LIZ();
    }

    public static final void run$93(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        LinearLayout linearLayout = ((C18ZD) aRunnableS380S0100000_44.l0).k;
        Intrinsics.checkNotNullParameter(linearLayout, "<this>");
        TimonTransmit.android_view_View_post(linearLayout, new ARunnableS380S0100000_44(linearLayout, 19));
    }

    public static final void run$94(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        SettingsManager this$0 = (SettingsManager) aRunnableS380S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        SettingsManager.LJIIIZ.execute(new ARunnableS380S0100000_44(this$0, 97));
    }

    public static final void run$95(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        SettingsManager this$0 = (SettingsManager) aRunnableS380S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!this$0.LIZLLL.get()) {
            this$0.LIZLLL.set(true);
            this$0.LIZJ();
        }
    }

    public static final void run$97(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        SettingsManager this$0 = (SettingsManager) aRunnableS380S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!this$0.LIZLLL.get()) {
            this$0.LIZLLL.set(true);
            this$0.LIZJ();
        }
    }

    public static final void run$16(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ObjectAnimator objectAnimatorOfFloat;
        final SplashAdFlipCardView this$0 = (SplashAdFlipCardView) aRunnableS380S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FrameLayout frameLayout = this$0.q;
        if (frameLayout != null) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(frameLayout, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(360L);
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.18d4
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    SplashAdFlipCardView splashAdFlipCardView = this$0;
                    splashAdFlipCardView.v = null;
                    if (splashAdFlipCardView.r == 1) {
                        if (!((ArrayList) splashAdFlipCardView.j).isEmpty()) {
                            List<Animatable> list = splashAdFlipCardView.j;
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                            Iterator it = ((ArrayList) list).iterator();
                            while (it.hasNext()) {
                                ((Animatable) it.next()).start();
                                arrayList.add(Unit.INSTANCE);
                            }
                            return;
                        }
                        return;
                    }
                    splashAdFlipCardView.LJIILIIL();
                    splashAdFlipCardView.LJIIL();
                }
            });
            objectAnimatorOfFloat.start();
        } else {
            objectAnimatorOfFloat = null;
        }
        this$0.v = objectAnimatorOfFloat;
    }

    public static final void run$17(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        SplashParallaxStyleView this$0 = (SplashParallaxStyleView) aRunnableS380S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            MediaPlayer mediaPlayerCreate = MediaPlayer.create(this$0.getContext(), R.raw.shake_music);
            mediaPlayerCreate.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: X.18a8
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer) {
                    if (mediaPlayer != null) {
                        mediaPlayer.release();
                    }
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(mediaPlayerCreate);
            this$0.e = mediaPlayerCreate;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ad.spl.parallax.SplashParallaxStyleView", "playShakeSound$lambda$24", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static final void run$38(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ButtonAdBottomLabelView buttonAdBottomLabelView = (ButtonAdBottomLabelView) aRunnableS380S0100000_44.l0;
        buttonAdBottomLabelView.getClass();
        C21426618mT.LIZIZ("NativeButton", "执行延时算色逻辑");
        Lazy lazy = ComponentTraceHelper.LIZ;
        ComponentTraceHelper.LJFF(buttonAdBottomLabelView.r, AdFeedComponentEnum.NATIVE_BUTTON, 4, null);
        if (!buttonAdBottomLabelView.LJIILJJIL()) {
            buttonAdBottomLabelView.LJIJI(1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(CommonAdDataBaseUtils.LJIIJ(buttonAdBottomLabelView.r)), 300);
            buttonAdBottomLabelView.b = true;
            InteractivePlayableServiceImpl.LJI().LIZIZ(buttonAdBottomLabelView.r, true);
        }
    }

    public static final void run$4(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        C21381818fF c21381818fF = (C21381818fF) aRunnableS380S0100000_44.l0;
        c21381818fF.getClass();
        if (!SplashAdBlockMaskDurationExperiment.LIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(c21381818fF.LIZ.getViewTreeObserver(), c21381818fF.LJII);
        }
        if (!((Boolean) LiteBidHotAddLogoSettings.LIZ.getValue()).booleanValue()) {
            c21381818fF.LIZIZ = null;
        }
    }

    public static final void run$40(ARunnableS380S0100000_44 aRunnableS380S0100000_44) throws Resources.NotFoundException {
        ButtonAdBottomLabelView buttonAdBottomLabelView = (ButtonAdBottomLabelView) aRunnableS380S0100000_44.l0;
        int dimensionPixelOffset = buttonAdBottomLabelView.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f070306);
        if (!LargeFontModeService.LIZ().isLargeFontMode()) {
            dimensionPixelOffset -= (int) (UIUtils.dip2Px(buttonAdBottomLabelView.getContext(), 5.0f) + 0.5d);
        }
        AdShowUtilsServiceImpl.LJI().LIZJ(buttonAdBottomLabelView.a, dimensionPixelOffset, 300, false);
        buttonAdBottomLabelView.C = false;
    }

    public static final void run$41(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        AnonymousClass1955 anonymousClass1955 = (AnonymousClass1955) aRunnableS380S0100000_44.l0;
        C195J c195j = anonymousClass1955.LJJIJL;
        if (c195j != null) {
            c195j.a.setValue(new C192F(false, AnonymousClass1938.LJIIZILJ(anonymousClass1955.LIZLLL)));
        }
        anonymousClass1955.LJIILLIIL();
        anonymousClass1955.LJFF.setNeedAdjustPositionX(false);
        AdHalfWebPageContainer adHalfWebPageContainer = anonymousClass1955.LJFF;
        adHalfWebPageContainer.k = false;
        adHalfWebPageContainer.g = 0.0f;
        adHalfWebPageContainer.h = 0.0f;
        adHalfWebPageContainer.j = 0.0f;
        adHalfWebPageContainer.i = 0.0f;
    }

    public static final void run$43(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        boolean z;
        boolean z2;
        C195J c195j;
        AnonymousClass1955 anonymousClass1955 = (AnonymousClass1955) aRunnableS380S0100000_44.l0;
        if (!anonymousClass1955.LJJIFFI) {
            anonymousClass1955.LJIJJLI = -1L;
            anonymousClass1955.LJIJJ = -1L;
            C195Y c195y = anonymousClass1955.LJIIJJI;
            if (c195y != null && c195y.isExpanded()) {
                z = true;
            } else {
                z = false;
            }
            AnonymousClass1957 anonymousClass1957 = anonymousClass1955.LJIILLIIL;
            if (anonymousClass1957 != null && anonymousClass1957.g) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z && !z2) {
                AdHalfWebPageContainer adHalfWebPageContainer = anonymousClass1955.LJFF;
                adHalfWebPageContainer.getClass();
                if (ViewUtils.LJII(adHalfWebPageContainer) && (c195j = anonymousClass1955.LJJIJL) != null) {
                    c195j.c.postValue(null);
                }
            }
        }
    }

    public static final void run$48(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        C21607219aV c21607219aV = (C21607219aV) aRunnableS380S0100000_44.l0;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c21607219aV.c, R.id.share_container);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setScaleX(1.0f);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setScaleY(1.0f);
        if (TextUtils.equals(c21607219aV.g.LJJ().getVideoShareHightLight(), "im_channel")) {
            c21607219aV.LJJLIIIJLLLLLLLZ(2);
        }
        if (c21607219aV.LJJJJLI()) {
            TimonTransmit.android_view_View_postDelayed(c21607219aV.c, new ARunnableS380S0100000_44(c21607219aV, 59), 200L);
        }
    }

    public static final void run$59(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ShareVideoTaskManager shareVideoTaskManagerLJLJJI;
        C21607219aV c21607219aV = (C21607219aV) aRunnableS380S0100000_44.l0;
        if (c21607219aV.R && (shareVideoTaskManagerLJLJJI = IMProxy.get().getShareService().LJLJJI()) != null) {
            shareVideoTaskManagerLJLJJI.LJFF(c21607219aV.b.LJIIJ(R.id.share_container).LJJIJL());
        }
    }

    public static final void run$64(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        C21586219Td c21586219Td = (C21586219Td) aRunnableS380S0100000_44.l0;
        if (c21586219Td.z != null && c21586219Td.B != null && !c21586219Td.s.getText().equals(c21586219Td.i.getString(R.string.__res_0x7f112c77))) {
            c21586219Td.LJIL(c21586219Td.B, false);
        }
    }

    public static final void run$68(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        C19Z9 c19z9 = (C19Z9) aRunnableS380S0100000_44.l0;
        c19z9.d.u.animate().scaleX(0.95f).scaleY(0.95f).setDuration(150L).withEndAction(new ARunnableS380S0100000_44(c19z9, 71)).start();
    }

    public static final void run$80(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        AbstractViewOnClickListenerC2252161Cyh abstractViewOnClickListenerC2252161Cyh = (AbstractViewOnClickListenerC2252161Cyh) aRunnableS380S0100000_44.l0;
        abstractViewOnClickListenerC2252161Cyh.getClass();
        if (((Boolean) PrivacyPolicyEnterOnSlideConfig.LIZ.getValue()).booleanValue() && "navigation_personal_old".equals(abstractViewOnClickListenerC2252161Cyh.getIntent().getStringExtra("previous_page"))) {
            abstractViewOnClickListenerC2252161Cyh.q.setVisibility(8);
        }
    }

    public static final void run$90(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        AbstractC21459318rk event = (AbstractC21459318rk) aRunnableS380S0100000_44.l0;
        Intrinsics.checkNotNullParameter(event, "$event");
        if (event.LIZIZ()) {
            C21458518rc.LIZLLL.put(event.getClass(), event);
        }
        Iterator<InterfaceC21459818rp> it = C21458518rc.LIZJ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(event);
        }
    }

    public static final void run$14(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        final C21348518Zs this$0 = (C21348518Zs) aRunnableS380S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        com.ss.android.ad.splash.utils.SplashAdLogger.SHOW.aLogI("BDASplashShakeView", "响一响", 0L);
        try {
            MediaPlayer mediaPlayerCreate = MediaPlayer.create(this$0.getContext(), R.raw.shake_music);
            this$0.d = mediaPlayerCreate;
            if (mediaPlayerCreate != null) {
                mediaPlayerCreate.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: X.18Zv
                    @Override // android.media.MediaPlayer.OnCompletionListener
                    public final void onCompletion(MediaPlayer mediaPlayer) {
                        C21348518Zs this$02 = this$0;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        if (mediaPlayer != null) {
                            mediaPlayer.release();
                        }
                        this$02.d = null;
                    }
                });
            }
            MediaPlayer mediaPlayer = this$0.d;
            if (mediaPlayer != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(mediaPlayer);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ad.spl.co.sha16.BDASplashShakeView", "playShakeSound$lambda$1", "java/lang/Throwable", ProfileManager.VERSION);
            com.ss.android.ad.splash.utils.SplashAdLogger.SHOW.aLogI("BDASplashShakeView", "播放摇一摇音效出现问题", 0L);
        }
    }

    public static final void run$20(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ExcitingVideoActivity excitingVideoActivity = (ExcitingVideoActivity) aRunnableS380S0100000_44.l0;
        excitingVideoActivity.getClass();
        BDARSettingsManager bDARSettingsManager = BDARSettingsManager.INSTANCE;
        if (bDARSettingsManager.getSettings() != null && bDARSettingsManager.getSettings().LJ()) {
            if (BDASdkServiceManager.LIZ(IAppLogDepend.class) != null) {
                ((IAppLogDepend) BDASdkServiceManager.LIZ(IAppLogDepend.class)).onResume(excitingVideoActivity);
                return;
            } else {
                MobClickCombiner.onResume(excitingVideoActivity);
                return;
            }
        }
        if (BDAServiceManager.getService(InterfaceC21467218t1.class) == null) {
            return;
        }
        ((InterfaceC21467218t1) BDAServiceManager.getService(InterfaceC21467218t1.class)).onResume();
    }

    public static final void run$21(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        ExcitingVideoActivity excitingVideoActivity = (ExcitingVideoActivity) aRunnableS380S0100000_44.l0;
        excitingVideoActivity.getClass();
        BDARSettingsManager bDARSettingsManager = BDARSettingsManager.INSTANCE;
        if (bDARSettingsManager.getSettings() != null && bDARSettingsManager.getSettings().LJ()) {
            if (BDASdkServiceManager.LIZ(IAppLogDepend.class) != null) {
                ((IAppLogDepend) BDASdkServiceManager.LIZ(IAppLogDepend.class)).onPause(excitingVideoActivity);
                return;
            } else {
                MobClickCombiner.onPause(excitingVideoActivity);
                return;
            }
        }
        if (BDAServiceManager.getService(InterfaceC21467218t1.class) == null) {
            return;
        }
        ((InterfaceC21467218t1) BDAServiceManager.getService(InterfaceC21467218t1.class)).onPause();
    }

    public static final void run$61(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        C21607219aV c21607219aV = (C21607219aV) aRunnableS380S0100000_44.l0;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c21607219aV.c, R.id.share_container);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.animate().cancel();
        Animation animation = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getAnimation();
        if (animation != null) {
            animation.cancel();
        }
        if (c21607219aV.E) {
            Aweme aweme = c21607219aV.h;
            if (aweme != null) {
                aweme.isAd();
            }
            if (C192240102p.LIZ(c21607219aV.h)) {
                c21607219aV.b.LJIIJ(R.id.x37).LJIILIIL(R.drawable.__res_0x7f081426);
            } else {
                c21607219aV.b.LJIIJ(R.id.x37).LJIILIIL(R.drawable.__res_0x7f08424b);
            }
            if (PadLongPressSpeedExperiment.LIZ().LJIIIZ() == 1) {
                c21607219aV.b.LJIIJ(R.id.x37).LJIILIIL(R.drawable.__res_0x7f084220);
            }
            c21607219aV.LJJLIIIJJI();
        } else {
            c21607219aV.LJJLIIIJILLIZJL();
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setScaleX(1.0f);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setScaleY(1.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void run$101(Y.ARunnableS380S0100000_44 r9) {
        /*
            java.lang.Object r6 = r9.l0
            X.18v4 r6 = (X.C21479918v4) r6
            java.lang.String r0 = "this$0"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            android.widget.FrameLayout r0 = r6.LIZ
            int r5 = r0.getWidth()
            android.widget.FrameLayout r0 = r6.LIZ
            int r4 = r0.getHeight()
            android.view.View r3 = r6.LIZIZ
            if (r3 == 0) goto L79
            com.bytedance.android.ad.sdk.api.video.AdVideoDisplayMode r9 = r6.LJFF
            int r1 = r6.LIZJ
            int r0 = r6.LIZLLL
            r2 = 0
            if (r1 <= 0) goto L79
            if (r0 <= 0) goto L79
            float r7 = (float) r1
            float r0 = (float) r0
            float r7 = r7 / r0
            int r0 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r0 <= 0) goto L79
            float r1 = r6.LJ
            int r0 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r0 <= 0) goto L32
            float r7 = r7 * r1
        L32:
            int r0 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r0 <= 0) goto L79
            float r6 = (float) r5
            float r2 = (float) r4
            float r8 = r6 / r2
            int[] r1 = X.C21431418nF.LIZ
            int r0 = r9.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L57
            r0 = 2
            if (r1 == r0) goto L7e
            r0 = 3
            if (r1 == r0) goto L55
            r0 = 4
            if (r1 == r0) goto L7a
            r0 = 5
            if (r1 != r0) goto L79
            int r0 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r0 < 0) goto L7e
        L55:
            float r2 = r2 * r7
            int r5 = (int) r2
        L57:
            android.view.ViewGroup$LayoutParams r2 = r3.getLayoutParams()
            java.lang.String r0 = "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            android.widget.FrameLayout$LayoutParams r2 = (android.widget.FrameLayout.LayoutParams) r2
            int r0 = r2.height
            r1 = 17
            if (r0 != r4) goto L70
            int r0 = r2.width
            if (r0 != r5) goto L70
            int r0 = r2.gravity
            if (r0 == r1) goto L79
        L70:
            r2.gravity = r1
            r2.width = r5
            r2.height = r4
            r3.requestLayout()
        L79:
            return
        L7a:
            int r0 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r0 < 0) goto L55
        L7e:
            float r6 = r6 / r7
            int r4 = (int) r6
            goto L57
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ARunnableS380S0100000_44.run$101(Y.ARunnableS380S0100000_44):void");
    }

    public static final void run$102(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        C21313918Mk c21313918Mk = (C21313918Mk) aRunnableS380S0100000_44.l0;
        if (c21313918Mk.LIZLLL.compareAndSet(false, true)) {
            Set<Map.Entry<String, ?>> setEntrySet = c21313918Mk.LIZIZ.getAll().entrySet();
            int i = (int) (c21313918Mk.LIZJ * 0.25d);
            PriorityQueue priorityQueue = new PriorityQueue(i, new AComparatorS63S0000000_9(21));
            C21290218Dh c21290218Dh = new C21290218Dh();
            Iterator<Map.Entry<String, ?>> it = setEntrySet.iterator();
            while (it.hasNext()) {
                c21290218Dh.a = it.next();
                if (priorityQueue.size() < i) {
                    priorityQueue.offer(c21290218Dh);
                } else {
                    Map.Entry entry = (Map.Entry) priorityQueue.peek();
                    if (entry != null && ((Long) entry.getValue()).longValue() > c21290218Dh.getValue().longValue()) {
                        priorityQueue.poll();
                        priorityQueue.offer(c21290218Dh);
                    }
                }
            }
            Iterator it2 = priorityQueue.iterator();
            while (it2.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it2.next();
                c21313918Mk.LIZ.erase((String) entry2.getKey());
                c21313918Mk.LIZIZ.erase((String) entry2.getKey());
            }
            c21313918Mk.LIZLLL.set(false);
        }
    }

    public static final void run$11(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        C18YD c18ydLIZIZ;
        AtomicInteger atomicInteger = (AtomicInteger) aRunnableS380S0100000_44.l0;
        if (!Intrinsics.areEqual(atomicInteger, SplashAdRealtimeManager.LJ)) {
            C21340918Wu.LIZ("onTimeOutStart超时返回后状态机被重置");
            return;
        }
        int value = SplashRealtimeState.PREPARE.getValue();
        SplashRealtimeState splashRealtimeState = SplashRealtimeState.ACTION;
        boolean z = false;
        if (!atomicInteger.compareAndSet(value, splashRealtimeState.getValue()) && !atomicInteger.compareAndSet(SplashRealtimeState.REQUEST.getValue(), splashRealtimeState.getValue())) {
            if (!atomicInteger.compareAndSet(SplashRealtimeState.PENDING.getValue(), splashRealtimeState.getValue())) {
                return;
            }
            if (SplashAdRealtimeManager.LIZLLL) {
                c18ydLIZIZ = SplashAdRealtimeManager.LIZIZ(SplashAdRealtimeManager.LIZJ);
                C21339218Wd c21339218WdLIZ = C21341018Wv.LIZ();
                if (c21339218WdLIZ != null) {
                    c21339218WdLIZ.LJIIL = 4;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("实时结束场景四：在挑选后，N毫秒时，实时切换线程中，广告是否为空");
                if (c18ydLIZIZ == null) {
                    z = true;
                }
                sb.append(z);
                C21340918Wu.LIZ(StringBuilderCache.release(sb));
            } else {
                c18ydLIZIZ = SplashAdRealtimeManager.LJFF;
            }
            SplashAdRealtimeManager.LJI(c18ydLIZIZ);
            return;
        }
        C21340918Wu.LIZ("onTimeOutStart：超时(handlePostTimeout&!notAcceptAsyncResponse)");
        C21339218Wd c21339218WdLIZ2 = C21341018Wv.LIZ();
        if (c21339218WdLIZ2 != null) {
            c21339218WdLIZ2.LIZJ = true;
        }
        C21339218Wd c21339218WdLIZ3 = C21341018Wv.LIZ();
        if (c21339218WdLIZ3 != null) {
            c21339218WdLIZ3.LJIJI = 0;
        }
        C21339218Wd c21339218WdLIZ4 = C21341018Wv.LIZ();
        if (c21339218WdLIZ4 != null) {
            c21339218WdLIZ4.LJIIL = 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("实时结束场景二：超时，走预加载兜底，广告是否为空");
        if (SplashAdRealtimeManager.LJFF == null) {
            z = true;
        }
        sb2.append(z);
        C21340918Wu.LIZ(StringBuilderCache.release(sb2));
        SplashAdRealtimeManager.LJI(SplashAdRealtimeManager.LJFF);
    }

    public static final void run$15(ARunnableS380S0100000_44 aRunnableS380S0100000_44) {
        C21348518Zs this$0 = (C21348518Zs) aRunnableS380S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.e) {
            C2198208cb.LJFF(this$0.f, 8);
            return;
        }
        this$0.f4466m = new AnimatorSet();
        RelativeLayout relativeLayout = this$0.f;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this$0.f, (Property<RelativeLayout, Float>) View.Y, relativeLayout.getY(), relativeLayout.getY() - C2198208cb.LIZIZ(relativeLayout.getContext(), 20.0f));
            objectAnimatorOfFloat.setDuration(400L);
            objectAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.0f, 0.0f, 0.2f, 1.0f));
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this$0.f, (Property<RelativeLayout, Float>) View.ALPHA, 0.0f, 1.0f);
            objectAnimatorOfFloat2.setDuration(100L);
            objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
            AnimatorSet animatorSet = this$0.f4466m;
            if (animatorSet != null) {
                animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            }
        }
        AnimatorSet animatorSet2 = this$0.f4466m;
        if (animatorSet2 == null) {
            return;
        }
        animatorSet2.start();
    }

    public static final void run$42(ARunnableS380S0100000_44 aRunnableS380S0100000_44) throws JSONException {
        boolean z;
        String cardUrl;
        String cardUrl2;
        C195K c195k;
        int showDuration;
        AnonymousClass1955 anonymousClass1955 = (AnonymousClass1955) aRunnableS380S0100000_44.l0;
        if (!anonymousClass1955.LJJIFFI) {
            AdHalfWebPageContainer adHalfWebPageContainer = anonymousClass1955.LJFF;
            if (!AnonymousClass1938.LJIIZILJ(anonymousClass1955.LIZLLL) && anonymousClass1955.LJ != 2) {
                z = false;
            } else {
                z = true;
            }
            adHalfWebPageContainer.LJIIIZ(z);
            CardStruct cardStructLJIJJ = CommonAdDataBaseUtils.LJIJJ(anonymousClass1955.LIZLLL);
            Aweme aweme = anonymousClass1955.LIZLLL;
            if (cardStructLJIJJ != null) {
                cardUrl = cardStructLJIJJ.getCardUrl();
            } else {
                cardUrl = "";
            }
            C192H.LIZIZ(aweme, "card_web", cardUrl);
            CardStruct cardStructLIZIZ = AnonymousClass1938.LIZIZ(anonymousClass1955.LIZLLL);
            int cardType = -1;
            if (cardStructLIZIZ != null && (showDuration = cardStructLIZIZ.getShowDuration()) > 0) {
                anonymousClass1955.LJIJI = new ARunnableS380S0100000_44(anonymousClass1955, 43);
                anonymousClass1955.LJIJJLI = System.currentTimeMillis();
                long j = showDuration * 1000;
                anonymousClass1955.LJIJJ = j;
                anonymousClass1955.LJIJ.postDelayed(anonymousClass1955.LJIJI, j);
            }
            C195K c195k2 = anonymousClass1955.LJIIJ;
            if (c195k2 != null) {
                c195k2.sendJsEvent("feedCardStartUnfold", null);
                JSONObject jSONObject = C929230aBC.LIZ;
                if (jSONObject != null && (c195k = anonymousClass1955.LJIIJ) != null) {
                    c195k.sendJsEvent("changePaidLiveStatusAndSeconds", jSONObject);
                }
            }
            anonymousClass1955.LJJIII = true;
            AnonymousClass1938.LJIIIZ(anonymousClass1955.LIZLLL);
            C195J c195j = anonymousClass1955.LJJIJL;
            if (c195j != null) {
                C195Y c195y = anonymousClass1955.LJIIJJI;
                if (c195y != null) {
                    c195j.j.setValue(Integer.valueOf(c195y.hashCode()));
                } else {
                    c195j.j.setValue(null);
                }
            }
            if (!AdDisableUnusedTraceExp.LIZ()) {
                Aweme aweme2 = anonymousClass1955.LIZLLL;
                Boolean bool = Boolean.TRUE;
                if (aweme2 != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        CardStruct cardStructLIZIZ2 = AnonymousClass1938.LIZIZ(aweme2);
                        if (cardStructLIZIZ2 != null) {
                            cardType = cardStructLIZIZ2.getCardType();
                        }
                        jSONObject2.put("card_type", cardType);
                        CardStruct cardStructLIZIZ3 = AnonymousClass1938.LIZIZ(aweme2);
                        if (cardStructLIZIZ3 != null) {
                            cardUrl2 = cardStructLIZIZ3.getCardUrl();
                        } else {
                            cardUrl2 = null;
                        }
                        jSONObject2.put("url", cardUrl2);
                        if (Intrinsics.areEqual(bool, bool)) {
                            jSONObject2.put("card_opt_version", ProfileManager.VERSION);
                        }
                        if (aweme2.isAd()) {
                            jSONObject2.put("creative_id", C1986107jU.LIZ(aweme2));
                        }
                        if (aweme2.isLive()) {
                            jSONObject2.put("sub_type", "feed_live");
                        }
                        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
                        if (awemeRawAdLIZIZ != null) {
                            jSONObject2.put("log_extra", awemeRawAdLIZIZ.getLogExtra());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.adh", "mocarssu", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    TerminalMonitor.monitorStatusRate("aweme_ad_card_show_error_rate", 0, jSONObject2);
                    TerminalMonitor.monitorStatusRate("aweme_ad_card_show_error_rate_v2", 0, jSONObject2);
                }
                AdCardTraceLogger.LIZ.LJI(anonymousClass1955.LIZLLL, new C215237195c(0, null, null));
            }
        }
    }

    public static final void run$82(ARunnableS380S0100000_44 aRunnableS380S0100000_44) throws JSONException {
        int iLJJJ;
        int i;
        C21339218Wd tracker = (C21339218Wd) aRunnableS380S0100000_44.l0;
        Intrinsics.checkNotNullParameter(tracker, "$tracker");
        tracker.getClass();
        HashMap map = new HashMap();
        map.put("in_realtime_ad", Integer.valueOf(tracker.LIZIZ ? 1 : 0));
        map.put("in_preload_ad", Integer.valueOf(tracker.LIZJ ? 1 : 0));
        map.put("has_ad", Integer.valueOf(tracker.LIZLLL ? 1 : 0));
        C18YD c18yd = tracker.LIZ;
        if (c18yd != null) {
            if (c18yd.L == 0) {
                i = 1;
            } else {
                i = 0;
            }
            map.put("is_normal", Integer.valueOf(i));
        }
        map.put("request_success", Integer.valueOf(tracker.LJFF ? 1 : 0));
        map.put("launch_to_first_view_duration", Long.valueOf(tracker.LJI));
        map.put("launch_to_feed_duration", Long.valueOf(tracker.LJII));
        map.put("launch_to_realtime_request_duration", Long.valueOf(tracker.LJIIIIZZ));
        map.put("launch_to_realtime_response_duration", Long.valueOf(tracker.LJIIIZ));
        map.put("launch_to_realtime_result_duration", Long.valueOf(tracker.LJIIJ));
        map.put("launch_to_preload_pick_duration", Long.valueOf(tracker.LJIIJJI));
        map.put("pre_request_duration", Long.valueOf(tracker.LJIILIIL));
        map.put("render_duration", Long.valueOf(tracker.LJIILJJIL));
        map.put("upload_data_size", Integer.valueOf(tracker.LJIJ));
        C18YD c18yd2 = tracker.LIZ;
        if (c18yd2 != null) {
            if (!c18yd2.LJJJJI() && !c18yd2.LJJJJL()) {
                iLJJJ = c18yd2.LJJJ();
            } else {
                iLJJJ = 2;
            }
        } else {
            iLJJJ = 0;
        }
        map.put("resource_type", Integer.valueOf(iLJJJ));
        map.put("time_out", Long.valueOf(tracker.LJIILL));
        map.put("is_hot_launch", Integer.valueOf(tracker.LJ ? 1 : 0));
        map.put("android_end_type", Integer.valueOf(tracker.LJIIL));
        map.put("in_preload_reason", Integer.valueOf(tracker.LJIJI));
        map.put("realtime_scene", Integer.valueOf(tracker.LJIJJ));
        map.put("realtime_send_scene", Integer.valueOf(tracker.LJIJJLI));
        map.put("realtime_match_scene", Integer.valueOf(tracker.LJIL));
        map.putAll(tracker.LJJ);
        Lazy<SplashMonitorEventManager> lazy = SplashMonitorEventManager.LJ;
        C21331618Tf.LIZ().getClass();
        SplashMonitorEventManager.LIZ("bdas_aweme_realtime_over", map);
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("time_out", Long.valueOf(tracker.LJIILL));
        jSONObject.putOpt("is_hot_launch", Integer.valueOf(tracker.LJ ? 1 : 0));
        jSONObject.putOpt("in_realtime_ad", Integer.valueOf(tracker.LIZIZ ? 1 : 0));
        C18YD c18yd3 = tracker.LIZ;
        if (c18yd3 != null) {
            jSONObject.putOpt("cid", String.valueOf(c18yd3.k));
        }
        C18YD c18yd4 = tracker.LIZ;
        if (c18yd4 != null) {
            jSONObject.putOpt("adid", c18yd4.N);
        }
        Object obj = tracker.LJJ.get("req_id");
        if (obj != null) {
            jSONObject.putOpt("req_id", obj);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.putOpt("ad_extra_data", jSONObject);
        jSONObject2.putOpt("log_extra", C18W1.LIZIZ().LIZJ());
        C18XO.LIZ().onEvent(0L, "splash_ad", "splash_realtime_over", jSONObject2);
        C21341018Wv.LIZIZ = false;
        C21341018Wv.LIZ = null;
    }

    public ARunnableS380S0100000_44(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public ARunnableS380S0100000_44(IAdImageDownloadListener iAdImageDownloadListener, Bitmap bitmap, int i) {
        this.$t = i;
        this.l0 = iAdImageDownloadListener;
    }
}
