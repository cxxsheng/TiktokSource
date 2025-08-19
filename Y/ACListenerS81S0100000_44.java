package Y;

import X.AbstractC21360818br;
import X.AbstractC21471018td;
import X.C0XNL;
import X.C10W6;
import X.C11AY;
import X.C18ZC;
import X.C18ZT;
import X.C19C0;
import X.C19I4;
import X.C19I5;
import X.C19IA;
import X.C19IM;
import X.C21347818Zl;
import X.C21348518Zs;
import X.C21362118c4;
import X.C21436418o3;
import X.C21473018tx;
import X.C21473118ty;
import X.C21474018u7;
import X.C21493618xH;
import X.C21494318xO;
import X.C21507518zW;
import X.C21586219Td;
import X.C21604219a1;
import X.C21606319aM;
import X.C21606419aN;
import X.C21606619aP;
import X.C21625019dN;
import X.C840490WrM;
import X.InterfaceC21348918Zw;
import X.InterfaceC525700Kcn;
import X.ViewOnClickListenerC21412218k9;
import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.PointF;
import android.os.Bundle;
import android.os.Vibrator;
import android.view.View;
import android.widget.ImageView;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.reward.feedback.FeedbackDialog;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.bytedance.android.format.service.IFormatSDKService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.storage.utils.INativeStorage;
import com.bytedance.sdk.xbridge.cn.storage.utils.NativeProviderFactory;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ad.splash.core.ui.interact.SplashAdInteractView;
import com.ss.android.ad.splash.creative.SplashCreativeContainerView;
import com.ss.android.ad.splash.parallax.SplashParallaxStyleView;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import com.ss.android.excitingvideo.BannerAdView;
import com.ss.android.excitingvideo.FeedBannerAdView;
import com.ss.android.excitingvideo.IDownloadListener;
import com.ss.android.excitingvideo.interstitial.CloseType;
import com.ss.android.excitingvideo.log.AdLog;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.ExcitingDownloadAdEventModel;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.sdk.ExcitingVideoNativeFragmentV2;
import com.ss.android.excitingvideo.sdk.RewardAdVideoNativeEvent;
import com.ss.android.excitingvideo.track.TrackerManager;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import com.ss.android.excitingvideo.utils.RouterUtils;
import com.ss.android.excitingvideo.video.VideoController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.feed.feedback.AdHintPersonalRecommendService;
import com.ss.android.ugc.aweme.ad.feed.feedback.IAdHintPersonalRecommendService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dislike.presenter.FeedDislikePresenter;
import com.ss.android.ugc.aweme.dislike.ui.DislikeLottieAnimationView;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.hardad.LongPressPanelHardAdFeedbackModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.hardad.feedback.reasonlist.HardAdFeedbackMobHelper;
import com.ss.android.ugc.aweme.feed.model.AdFeedbackTag;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.miniapp.card.MicroAppVideoCardView;
import com.ss.android.ugc.aweme.playable.feed.view.PlayableMaskView;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.format.FormatMyProfileAvatarStatus;
import com.ss.android.ugc.aweme.profile.model.FormatData;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.HeaderDetailActivity;
import com.ss.android.ugc.aweme.sandbox.activity.BaseScanAuthActivity;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.command.BaseLayerCommand;
import com.ss.android.videoshop.layer.stub.BaseVideoLayer;
import com.ss.ttm.player.PlaybackParams;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS517S0200000_44;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class ACListenerS81S0100000_44 implements View.OnClickListener {
    public final int $t;
    public Object l0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
            case 5:
                onClick$5(this, view);
                break;
            case 6:
                onClick$6(this, view);
                break;
            case 7:
                onClick$7(this, view);
                break;
            case 8:
                onClick$8(this, view);
                break;
            case 9:
                onClick$9(this, view);
                break;
            case 10:
                onClick$10(this, view);
                break;
            case 11:
                onClick$11(this, view);
                break;
            case 12:
                onClick$12(this, view);
                break;
            case 13:
                onClick$13(this, view);
                break;
            case 14:
                onClick$14(this, view);
                break;
            case 15:
                onClick$15(this, view);
                break;
            case 16:
                onClick$16(this, view);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onClick$17(this, view);
                break;
            case 18:
                onClick$18(this, view);
                break;
            case 19:
                onClick$19(this, view);
                break;
            case 20:
                onClick$20(this, view);
                break;
            case 21:
                onClick$21(this, view);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onClick$22(this, view);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onClick$23(this, view);
                break;
            case 24:
                onClick$24(this, view);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onClick$25(this, view);
                break;
            case 26:
                onClick$26(this, view);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onClick$27(this, view);
                break;
            case 28:
                onClick$28(this, view);
                break;
            case 29:
                onClick$29(this, view);
                break;
            case 30:
                onClick$30(this, view);
                break;
            case 31:
                onClick$31(this, view);
                break;
            case 32:
                onClick$32(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onClick$33(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                onClick$34(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                onClick$35(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                onClick$36(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                onClick$37(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                onClick$38(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                onClick$39(this, view);
                break;
        }
    }

    public static final void onClick$23(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        ((C21604219a1) aCListenerS81S0100000_44.l0).onClick(view);
    }

    public static final void onClick$34(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        ((BaseScanAuthActivity) aCListenerS81S0100000_44.l0).finish();
    }

    public ACListenerS81S0100000_44(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$28(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        MicroAppVideoCardView.OnClickCloseListener onClickCloseListener = ((MicroAppVideoCardView) aCListenerS81S0100000_44.l0).j;
        if (onClickCloseListener != null) {
            onClickCloseListener.onClickClose();
        }
    }

    public static final void onClick$3(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        SplashCreativeContainerView this$0 = (SplashCreativeContainerView) aCListenerS81S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.LJIILJJIL("ad_balloon_icon", null);
    }

    public static final void onClick$4(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        SplashCreativeContainerView this$0 = (SplashCreativeContainerView) aCListenerS81S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.LJIILJJIL("ad_balloon_icon", null);
    }

    public static final void onClick$0(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        C21348518Zs this$0 = (C21348518Zs) aCListenerS81S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        InterfaceC21348918Zw interfaceC21348918Zw = this$0.n;
        if (interfaceC21348918Zw != null) {
            interfaceC21348918Zw.LIZLLL(view.getX(), view.getY());
        }
    }

    public static final void onClick$1(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        C21348518Zs this$0 = (C21348518Zs) aCListenerS81S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        InterfaceC21348918Zw interfaceC21348918Zw = this$0.n;
        if (interfaceC21348918Zw != null) {
            interfaceC21348918Zw.LIZ();
        }
    }

    public static final void onClick$10(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        ExcitingVideoNativeFragmentV2 this$0 = (ExcitingVideoNativeFragmentV2) aCListenerS81S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        VideoAd videoAd = this$0.r;
        if (videoAd != null) {
            this$0.FV(videoAd, RewardAdVideoNativeEvent.CLICK_OTHER);
        }
    }

    public static final void onClick$12(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        ExcitingVideoNativeFragmentV2 this$0 = (ExcitingVideoNativeFragmentV2) aCListenerS81S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        VideoAd videoAd = this$0.r;
        if (videoAd != null) {
            this$0.FV(videoAd, RewardAdVideoNativeEvent.CLICK_SOURCE);
        }
    }

    public static final void onClick$13(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        ExcitingVideoNativeFragmentV2 this$0 = (ExcitingVideoNativeFragmentV2) aCListenerS81S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        VideoAd videoAd = this$0.r;
        if (videoAd != null) {
            this$0.FV(videoAd, RewardAdVideoNativeEvent.CLICK_TITLE);
        }
    }

    public static final void onClick$14(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        ExcitingVideoNativeFragmentV2 this$0 = (ExcitingVideoNativeFragmentV2) aCListenerS81S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        VideoAd videoAd = this$0.r;
        if (videoAd != null) {
            this$0.FV(videoAd, RewardAdVideoNativeEvent.CLICK_AVATAR);
        }
    }

    public static final void onClick$18(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        ExcitingVideoNativeFragmentV2 this$0 = (ExcitingVideoNativeFragmentV2) aCListenerS81S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        AlertDialog alertDialog = this$0.k;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        this$0.wV();
        this$0.GV(RewardAdVideoNativeEvent.DIALOG_CLOSE);
    }

    public static final void onClick$20(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS81S0100000_44, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS81S0100000_44.class.getName());
            LIZ$4(aCListenerS81S0100000_44, view);
        }
    }

    public static final void onClick$21(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS81S0100000_44, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS81S0100000_44.class.getName());
            LIZ$5(aCListenerS81S0100000_44, view);
        }
    }

    public static final void onClick$22(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS81S0100000_44, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS81S0100000_44.class.getName());
            LIZ$6(aCListenerS81S0100000_44, view);
        }
    }

    public static final void onClick$24(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS81S0100000_44, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS81S0100000_44.class.getName());
            LIZ$7(aCListenerS81S0100000_44, view);
        }
    }

    public static final void onClick$25(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS81S0100000_44, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS81S0100000_44.class.getName());
            LIZ$8(aCListenerS81S0100000_44, view);
        }
    }

    public static final void onClick$29(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS81S0100000_44, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS81S0100000_44.class.getName());
            LIZ$9(aCListenerS81S0100000_44, view);
        }
    }

    public static final void onClick$30(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS81S0100000_44, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS81S0100000_44.class.getName());
            LIZ$10(aCListenerS81S0100000_44, view);
        }
    }

    public static final void onClick$31(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS81S0100000_44, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS81S0100000_44.class.getName());
            LIZ$11(aCListenerS81S0100000_44, view);
        }
    }

    public static final void onClick$32(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS81S0100000_44, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS81S0100000_44.class.getName());
            LIZ$12(aCListenerS81S0100000_44, view);
        }
    }

    public static final void onClick$35(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS81S0100000_44, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS81S0100000_44.class.getName());
            LIZ$13(aCListenerS81S0100000_44, view);
        }
    }

    public static final void onClick$36(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        C21347818Zl this$0 = (C21347818Zl) aCListenerS81S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        AbstractC21360818br mEventCallBack = this$0.getMEventCallBack();
        if (mEventCallBack != null) {
            mEventCallBack.LJI(null, new PointF(0.0f, 0.0f), null, null, 0);
        }
    }

    public static final void onClick$37(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        C21362118c4 this$0 = (C21362118c4) aCListenerS81S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        AbstractC21360818br mEventCallBack = this$0.getMEventCallBack();
        if (mEventCallBack != null) {
            mEventCallBack.LJI(null, new PointF(0.0f, 0.0f), null, null, 0);
        }
    }

    public static final void onClick$38(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        C21436418o3 this$0 = (C21436418o3) aCListenerS81S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FeedbackDialog feedbackDialog = this$0.LIZIZ;
        if (feedbackDialog != null) {
            feedbackDialog.dismiss();
        }
    }

    public static final void onClick$39(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        C21474018u7 this$0 = (C21474018u7) aCListenerS81S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.LJII = CloseType.CLOSE_BUTTON;
        this$0.LJI.dismiss();
    }

    public static final void onClick$5(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        SplashParallaxStyleView this$0 = (SplashParallaxStyleView) aCListenerS81S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        SplashAdLogger.SHOW.aLogI("BDASplashParallaxStrategy", "jump to landing page by click", 0L);
        this$0.LJIIJJI(false);
    }

    public static final void onClick$6(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS81S0100000_44, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS81S0100000_44.class.getName());
            LIZ$0(aCListenerS81S0100000_44, view);
        }
    }

    public static final void onClick$7(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS81S0100000_44, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS81S0100000_44.class.getName());
            LIZ$1(aCListenerS81S0100000_44, view);
        }
    }

    public static final void onClick$8(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS81S0100000_44, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS81S0100000_44.class.getName());
            LIZ$2(aCListenerS81S0100000_44, view);
        }
    }

    public static final void onClick$9(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS81S0100000_44, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS81S0100000_44.class.getName());
            LIZ$3(aCListenerS81S0100000_44, view);
        }
    }

    public static final void onClick$11(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        ExcitingVideoNativeFragmentV2 this$0 = (ExcitingVideoNativeFragmentV2) aCListenerS81S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        AlertDialog alertDialog = this$0.k;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        VideoController videoController = this$0.F;
        if (videoController != null) {
            videoController.resume();
        }
        AbstractC21471018td abstractC21471018td = this$0.E;
        if (abstractC21471018td != null) {
            abstractC21471018td.LIZLLL();
        }
        this$0.GV(RewardAdVideoNativeEvent.DIALOG_CONTINUE);
    }

    public static final void onClick$15(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        AbstractC21471018td abstractC21471018td;
        ExcitingVideoNativeFragmentV2 this$0 = (ExcitingVideoNativeFragmentV2) aCListenerS81S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        VideoAd videoAd = this$0.r;
        if (videoAd != null) {
            boolean z = false;
            if (this$0.x && ((abstractC21471018td = this$0.E) == null || abstractC21471018td.LIZIZ() <= 0)) {
                z = true;
            }
            if (!this$0.w && !z && !videoAd.isDisableShowAlertDialog()) {
                this$0.HV();
            } else {
                this$0.wV();
            }
            this$0.GV(RewardAdVideoNativeEvent.CLOSE);
        }
    }

    public static final void onClick$19(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        C21507518zW this$0 = (C21507518zW) aCListenerS81S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        C21493618xH c21493618xH = new C21493618xH();
        c21493618xH.LIZ(this$0.LIZ.LJIILL.LIZIZ);
        c21493618xH.LIZLLL("1271", new JSONObject(), new C21494318xO());
    }

    public static final void onClick$2(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        C18ZT c18zt;
        SplashAdInteractView this$0 = (SplashAdInteractView) aCListenerS81S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        C18ZC c18zc = this$0.a.LIZ;
        if (c18zc == null) {
            c18zt = new C18ZT(0, true);
        } else {
            c18zt = new C18ZT(c18zc.LJIIJ, true);
        }
        this$0.LIZLLL(c18zt);
    }

    public static final void onClick$26(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        C21586219Td c21586219Td = (C21586219Td) aCListenerS81S0100000_44.l0;
        if (c21586219Td.z != null && c21586219Td.B != null) {
            boolean zEquals = c21586219Td.s.getText().equals(c21586219Td.i.getString(R.string.__res_0x7f112c77));
            if (zEquals) {
                c21586219Td.LJIL(c21586219Td.z, zEquals);
            } else {
                c21586219Td.LJIL(c21586219Td.B, zEquals);
            }
        }
    }

    public static final void onClick$27(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        int i;
        C21586219Td c21586219Td = (C21586219Td) aCListenerS81S0100000_44.l0;
        if (!c21586219Td.LIZJ() && c21586219Td.y != null && c21586219Td.v != null) {
            if (CommonAdDataBaseUtils.LJJJJJL(c21586219Td.e)) {
                i = 34;
            } else {
                i = 1;
            }
            AdOpenUtilsService.LIZ().LIZLLL(c21586219Td.i, c21586219Td.d, c21586219Td.v, i, c21586219Td.y);
        }
    }

    public static final void onClick$16(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        ExcitingVideoNativeFragmentV2 this$0 = (ExcitingVideoNativeFragmentV2) aCListenerS81S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.A) {
            ImageView imageView = (ImageView) this$0._$_findCachedViewById(R.id.v8b);
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f081cd8);
            }
            this$0.A = false;
            this$0.GV(RewardAdVideoNativeEvent.OPEN_VOICE);
        } else {
            ImageView imageView2 = (ImageView) this$0._$_findCachedViewById(R.id.v8b);
            if (imageView2 != null) {
                imageView2.setImageResource(R.drawable.__res_0x7f081cc9);
            }
            this$0.A = true;
            this$0.GV(RewardAdVideoNativeEvent.CLOSE_VOICE);
        }
        VideoController videoController = this$0.F;
        if (videoController != null) {
            videoController.setMute(this$0.A);
        }
    }

    public static void LIZ$0(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        String simpleName;
        BaseAd baseAd = ((FeedBannerAdView) aCListenerS81S0100000_44.l0).mBannerAd;
        if (baseAd != null) {
            if (!baseAd.isDownload() && !((FeedBannerAdView) aCListenerS81S0100000_44.l0).mBannerAd.getClickTrackUrl().isEmpty()) {
                BaseAd baseAd2 = ((FeedBannerAdView) aCListenerS81S0100000_44.l0).mBannerAd;
                TrackerManager.sendClick(baseAd2, baseAd2.getClickTrackUrl());
            }
            if (((FeedBannerAdView) aCListenerS81S0100000_44.l0).mBannerAd.isWeb()) {
                FeedBannerAdView feedBannerAdView = (FeedBannerAdView) aCListenerS81S0100000_44.l0;
                RouterUtils.open(feedBannerAdView.mActivity, feedBannerAdView.mBannerAd);
                AdLog.Log log = AdLog.get(((FeedBannerAdView) aCListenerS81S0100000_44.l0).mBannerAd);
                log.tag("game_ad");
                log.label("click");
                log.refer("button");
                log.sendV1(((FeedBannerAdView) aCListenerS81S0100000_44.l0).mActivity);
            } else if (((FeedBannerAdView) aCListenerS81S0100000_44.l0).mBannerAd.isDownload() && BDAServiceManager.getService(IDownloadListener.class) != null) {
                ((FeedBannerAdView) aCListenerS81S0100000_44.l0).constructEventModel();
                IDownloadListener iDownloadListener = (IDownloadListener) BDAServiceManager.getService(IDownloadListener.class);
                FeedBannerAdView feedBannerAdView2 = (FeedBannerAdView) aCListenerS81S0100000_44.l0;
                iDownloadListener.download(feedBannerAdView2.mActivity, feedBannerAdView2.mBannerAd.getDownloadUrl(), ((FeedBannerAdView) aCListenerS81S0100000_44.l0).mBannerAd);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS81S0100000_44.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.FeedBannerAdView$2", "com_ss_android_excitingvideo_FeedBannerAdView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        String simpleName;
        ((C21473018tx) aCListenerS81S0100000_44.l0).LIZLLL.closeBannerAd();
        AdLog.Log log = AdLog.get(((C21473018tx) aCListenerS81S0100000_44.l0).LIZLLL.mBannerAd);
        log.tag("game_ad");
        log.label("close");
        log.refer("banner");
        log.sendV1(((C21473018tx) aCListenerS81S0100000_44.l0).LIZLLL.mActivity);
        ((C21473018tx) aCListenerS81S0100000_44.l0).LIZLLL.reportShowOverEvent();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS81S0100000_44.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.BannerAdView$2$1", "com_ss_android_excitingvideo_BannerAdView$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        boolean z;
        C19I5 c19i5LIZJ;
        String simpleName;
        AwemeRawAd awemeRawAd = ((PlayableMaskView) aCListenerS81S0100000_44.l0).P0;
        if (awemeRawAd != null && awemeRawAd.isFeedPlayable()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            boolean z2 = C19IA.LIZ;
            C19IA.LJIILIIL = UGCMonitor.TYPE_PHOTO;
            C19I4.LIZ.LIZJ("otherclick");
        } else {
            AwemeRawAd awemeRawAd2 = ((PlayableMaskView) aCListenerS81S0100000_44.l0).P0;
            if (awemeRawAd2 != null && awemeRawAd2.isInteractiveVideo() && (c19i5LIZJ = C19IM.LIZJ(((PlayableMaskView) aCListenerS81S0100000_44.l0).P0)) != null) {
                c19i5LIZJ.LJIILIIL = UGCMonitor.TYPE_PHOTO;
                c19i5LIZJ.LJII("otherclick");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS81S0100000_44.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.f.v.PlayableMaskView$setAppIconView$1", "com_ss_android_ugc_aweme_playable_feed_view_PlayableMaskView$setAppIconView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        boolean z;
        C19I5 c19i5LIZJ;
        String simpleName;
        AwemeRawAd awemeRawAd = ((PlayableMaskView) aCListenerS81S0100000_44.l0).P0;
        if (awemeRawAd != null && awemeRawAd.isFeedPlayable()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            boolean z2 = C19IA.LIZ;
            C19IA.LJIILIIL = "name";
            C19I4.LIZ.LIZJ("otherclick");
        } else {
            AwemeRawAd awemeRawAd2 = ((PlayableMaskView) aCListenerS81S0100000_44.l0).P0;
            if (awemeRawAd2 != null && awemeRawAd2.isInteractiveVideo() && (c19i5LIZJ = C19IM.LIZJ(((PlayableMaskView) aCListenerS81S0100000_44.l0).P0)) != null) {
                c19i5LIZJ.LJIILIIL = "name";
                c19i5LIZJ.LJII("otherclick");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS81S0100000_44.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.f.v.PlayableMaskView$setAppNameTextView$1", "com_ss_android_ugc_aweme_playable_feed_view_PlayableMaskView$setAppNameTextView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        boolean z;
        C19I5 c19i5LIZJ;
        String simpleName;
        AwemeRawAd awemeRawAd = ((PlayableMaskView) aCListenerS81S0100000_44.l0).P0;
        if (awemeRawAd != null && awemeRawAd.isFeedPlayable()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            boolean z2 = C19IA.LIZ;
            C19IA.LJIILIIL = "bubble";
            C19I4.LIZ.LIZJ("otherclick");
        } else {
            AwemeRawAd awemeRawAd2 = ((PlayableMaskView) aCListenerS81S0100000_44.l0).P0;
            if (awemeRawAd2 != null && awemeRawAd2.isInteractiveVideo() && (c19i5LIZJ = C19IM.LIZJ(((PlayableMaskView) aCListenerS81S0100000_44.l0).P0)) != null) {
                c19i5LIZJ.LJIILIIL = "bubble";
                c19i5LIZJ.LJII("otherclick");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS81S0100000_44.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.f.v.PlayableMaskView$initFeatureLayout$2$1", "com_ss_android_ugc_aweme_playable_feed_view_PlayableMaskView$initFeatureLayout$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        int speed;
        PlaybackParams playbackParams;
        aCListenerS81S0100000_44.getClass();
        Object tag = view.getTag();
        if (tag instanceof Integer) {
            int iIntValue = ((Integer) tag).intValue();
            ((ViewOnClickListenerC21412218k9) aCListenerS81S0100000_44.l0).LIZIZ();
            Object obj = ((ViewOnClickListenerC21412218k9) aCListenerS81S0100000_44.l0).e;
            if (obj != null) {
                VideoStateInquirer videoStateInquirer = ((BaseVideoLayer) obj).getVideoStateInquirer();
                if (videoStateInquirer != null && (playbackParams = videoStateInquirer.getPlaybackParams()) != null) {
                    speed = (int) (playbackParams.getSpeed() * 100.0f);
                } else {
                    speed = 100;
                }
                if (iIntValue != speed) {
                    BaseVideoLayer baseVideoLayer = (BaseVideoLayer) ((ViewOnClickListenerC21412218k9) aCListenerS81S0100000_44.l0).e;
                    baseVideoLayer.getClass();
                    baseVideoLayer.execCommand(new BaseLayerCommand(217, Float.valueOf(iIntValue / 100.0f)));
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS81S0100000_44.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.videoshop.lay1.playspeed.PlaySpeedLayerView$2", "com_ss_android_videoshop_layer_playspeed_PlaySpeedLayerView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        String simpleName;
        ((C21473118ty) aCListenerS81S0100000_44.l0).LIZJ.closeBannerAd();
        AdLog.Log log = AdLog.get(((C21473118ty) aCListenerS81S0100000_44.l0).LIZJ.mBannerAd);
        log.tag("game_ad");
        log.label("close");
        log.refer("banner");
        log.sendV1(((C21473118ty) aCListenerS81S0100000_44.l0).LIZJ.mActivity);
        ((C21473118ty) aCListenerS81S0100000_44.l0).LIZJ.reportShowOverEvent();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS81S0100000_44.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.FeedBannerAdView$3$1", "com_ss_android_excitingvideo_FeedBannerAdView$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        String simpleName;
        LongPressPanelHardAdFeedbackModule longPressPanelHardAdFeedbackModule = (LongPressPanelHardAdFeedbackModule) aCListenerS81S0100000_44.l0;
        View view2 = longPressPanelHardAdFeedbackModule.q;
        if (view2 != null && !view2.isSelected()) {
            View view3 = longPressPanelHardAdFeedbackModule.o;
            if (view3 != null) {
                view3.setSelected(false);
            }
            View view4 = longPressPanelHardAdFeedbackModule.q;
            if (view4 != null) {
                view4.setSelected(true);
            }
            Iterator it = ((ArrayList) longPressPanelHardAdFeedbackModule.f9900t).iterator();
            while (it.hasNext()) {
                ((AdFeedbackTag) it.next()).setSelect(false);
            }
            longPressPanelHardAdFeedbackModule.LJJJJI(new C19C0(longPressPanelHardAdFeedbackModule.f9900t, new ALambdaS928S0100000_44(longPressPanelHardAdFeedbackModule, 115), new ALambdaS875S0100000_44(longPressPanelHardAdFeedbackModule, 311), new ALambdaS928S0100000_44(longPressPanelHardAdFeedbackModule, 116), null, 0, 195));
        }
        HardAdFeedbackMobHelper.LIZJ(true, longPressPanelHardAdFeedbackModule.LJIL(), longPressPanelHardAdFeedbackModule.h, longPressPanelHardAdFeedbackModule.LJJIZ());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS81S0100000_44.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.lon1.mod1.bu.har3.LongPressPanelHardAdFeedbackModule$initView$2$1", "com_ss_android_ugc_aweme_feed_long_press_panel_modules_business_hardad_LongPressPanelHardAdFeedbackModule$initView$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        boolean z;
        C19I5 c19i5LIZJ;
        String simpleName;
        AwemeRawAd awemeRawAd = ((PlayableMaskView) aCListenerS81S0100000_44.l0).P0;
        if (awemeRawAd != null && awemeRawAd.isFeedPlayable()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            boolean z2 = C19IA.LIZ;
            C19IA.LJIILIIL = MiPushMessage.KEY_TITLE;
            C19I4.LIZ.LIZJ("otherclick");
        } else {
            AwemeRawAd awemeRawAd2 = ((PlayableMaskView) aCListenerS81S0100000_44.l0).P0;
            if (awemeRawAd2 != null && awemeRawAd2.isInteractiveVideo() && (c19i5LIZJ = C19IM.LIZJ(((PlayableMaskView) aCListenerS81S0100000_44.l0).P0)) != null) {
                c19i5LIZJ.LJIILIIL = MiPushMessage.KEY_TITLE;
                c19i5LIZJ.LJII("otherclick");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS81S0100000_44.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.f.v.PlayableMaskView$setAppDescriptionTextView$1", "com_ss_android_ugc_aweme_playable_feed_view_PlayableMaskView$setAppDescriptionTextView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$17(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) throws JSONException {
        ExcitingVideoNativeFragmentV2 this$0 = (ExcitingVideoNativeFragmentV2) aCListenerS81S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        VideoAd videoAd = this$0.r;
        if (videoAd != null) {
            if (videoAd.isDownload()) {
                List<String> clickTrackUrl = videoAd.getClickTrackUrl();
                Intrinsics.checkNotNullExpressionValue(clickTrackUrl, "clickTrackUrl");
                if (!clickTrackUrl.isEmpty()) {
                    TrackerManager.sendClick(videoAd, videoAd.getClickTrackUrl());
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    if (this$0.z) {
                        jSONObject.put("style_type", "background");
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.exc.sd.ExcitingVideoNativeFragmentV2", "dow", "org/json/JSONException", ProfileManager.VERSION);
                    RewardLogUtils.debug("generateDownloadEventModel JSONException e: " + e);
                }
                ExcitingDownloadAdEventModel.Builder builder = new ExcitingDownloadAdEventModel.Builder();
                builder.setClickButtonTag("detail_ad");
                builder.setClickItemTag("detail_ad");
                builder.setClickLabel("click");
                builder.setClickRefer("download_button");
                builder.setIsEnableClickEvent(true);
                builder.setIsEnableCompletedEvent(true);
                builder.setIsEnableV3Event(false);
                builder.setIsClickButton(true);
                builder.setExtraEventObject(jSONObject);
                builder.setExtraJson(jSONObject);
                videoAd.setDownloadEvent(builder.build());
                IDownloadListener iDownloadListener = (IDownloadListener) this$0.c.getValue();
                if (iDownloadListener != null) {
                    iDownloadListener.download(this$0.getActivity(), videoAd.getDownloadUrl(), videoAd);
                    return;
                }
                return;
            }
            if (videoAd.isWeb()) {
                this$0.FV(videoAd, RewardAdVideoNativeEvent.CLICK_BUTTON);
                return;
            }
            if (videoAd.isCounsel()) {
                this$0.FV(videoAd, RewardAdVideoNativeEvent.CLICK_COUNSEL);
            } else if (videoAd.isAction()) {
                this$0.EV(videoAd);
            } else {
                if (!videoAd.isForm()) {
                    return;
                }
                this$0.EV(videoAd);
            }
        }
    }

    public static void LIZ$2(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        String simpleName;
        BaseAd baseAd = ((C21473018tx) aCListenerS81S0100000_44.l0).LIZLLL.mBannerAd;
        if (baseAd != null) {
            if (!baseAd.isDownload() && !((C21473018tx) aCListenerS81S0100000_44.l0).LIZLLL.mBannerAd.getClickTrackUrl().isEmpty()) {
                BaseAd baseAd2 = ((C21473018tx) aCListenerS81S0100000_44.l0).LIZLLL.mBannerAd;
                TrackerManager.sendClick(baseAd2, baseAd2.getClickTrackUrl());
            }
            if (((C21473018tx) aCListenerS81S0100000_44.l0).LIZLLL.mBannerAd.isWeb()) {
                BannerAdView bannerAdView = ((C21473018tx) aCListenerS81S0100000_44.l0).LIZLLL;
                RouterUtils.open(bannerAdView.mActivity, bannerAdView.mBannerAd);
                BannerAdView bannerAdView2 = ((C21473018tx) aCListenerS81S0100000_44.l0).LIZLLL;
                if (!bannerAdView2.mIsDyStyle) {
                    AdLog.Log log = AdLog.get(bannerAdView2.mBannerAd);
                    log.tag("game_ad");
                    log.label("click");
                    log.refer("banner");
                    log.sendV1(((C21473018tx) aCListenerS81S0100000_44.l0).LIZLLL.mActivity);
                }
            } else if (((C21473018tx) aCListenerS81S0100000_44.l0).LIZLLL.mBannerAd.isDownload() && BDAServiceManager.getService(IDownloadListener.class) != null) {
                IDownloadListener iDownloadListener = (IDownloadListener) BDAServiceManager.getService(IDownloadListener.class);
                BannerAdView bannerAdView3 = ((C21473018tx) aCListenerS81S0100000_44.l0).LIZLLL;
                Activity activity = bannerAdView3.mActivity;
                long id = bannerAdView3.mBannerAd.getId();
                String downloadUrl = ((C21473018tx) aCListenerS81S0100000_44.l0).LIZLLL.mBannerAd.getDownloadUrl();
                BannerAdView bannerAdView4 = ((C21473018tx) aCListenerS81S0100000_44.l0).LIZLLL;
                iDownloadListener.bind(activity, id, downloadUrl, bannerAdView4.mDownloadStatus, bannerAdView4.mBannerAd);
                IDownloadListener iDownloadListener2 = (IDownloadListener) BDAServiceManager.getService(IDownloadListener.class);
                BannerAdView bannerAdView5 = ((C21473018tx) aCListenerS81S0100000_44.l0).LIZLLL;
                iDownloadListener2.download(bannerAdView5.mActivity, bannerAdView5.mBannerAd.getDownloadUrl(), ((C21473018tx) aCListenerS81S0100000_44.l0).LIZLLL.mBannerAd);
            }
            BannerAdView bannerAdView6 = ((C21473018tx) aCListenerS81S0100000_44.l0).LIZLLL;
            if (bannerAdView6.mIsDyStyle) {
                AdLog.Log log2 = AdLog.get(bannerAdView6.mBannerAd);
                log2.tag("game_ad");
                log2.label("click");
                log2.refer("banner");
                log2.sendV1(((C21473018tx) aCListenerS81S0100000_44.l0).LIZLLL.mActivity);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS81S0100000_44.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.BannerAdView$2$2", "com_ss_android_excitingvideo_BannerAdView$2$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        String aid;
        int iHashCode;
        String aid2;
        QLiveData<Boolean> qLiveData;
        Boolean boolValueOf;
        boolean hasDislike;
        String str;
        String aid3;
        Boolean boolValueOf2;
        final FeedDislikePresenter feedDislikePresenter = (FeedDislikePresenter) aCListenerS81S0100000_44.l0;
        DislikeLottieAnimationView dislikeLottieAnimationViewLJJL = feedDislikePresenter.LJJL();
        String simpleName = null;
        if (dislikeLottieAnimationViewLJJL != null) {
            Aweme awemeLJJIJLIJ = feedDislikePresenter.LJJIJLIJ();
            if (awemeLJJIJLIJ != null) {
                boolValueOf2 = Boolean.valueOf(awemeLJJIJLIJ.getHasDislike());
            } else {
                boolValueOf2 = null;
            }
            dislikeLottieAnimationViewLJJL.LJ(boolValueOf2, "dislike_click");
        }
        Aweme awemeLJJIJLIJ2 = feedDislikePresenter.LJJIJLIJ();
        boolean hasDislike2 = false;
        if (awemeLJJIJLIJ2 != null && awemeLJJIJLIJ2.getHasDislike()) {
            feedDislikePresenter.LJJLI("dislike_cancel_click", feedDislikePresenter.x);
            Aweme awemeLJJJJI = feedDislikePresenter.LJJIZ().LJJJJI();
            if (awemeLJJJJI != null) {
                aid3 = awemeLJJJJI.getAid();
            } else {
                aid3 = null;
            }
            C840490WrM.LIZLLL(aid3);
        } else {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "FeedDislikePresenter_autoSlide");
            transmitHandler.postDelayed(new Runnable() { // from class: X.19dM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    feedDislikePresenter.LJJIZ().mFeedContext.feedViewPagerContext().moveViewPagerToNext(true);
                }
            }, 450L);
            DuxToast.showText(feedDislikePresenter.getQContext().context(), "反馈成功，将减少相关推荐");
            feedDislikePresenter.LJJJLIIL(AFLambdaS365S0000000_12.get$arr$(237));
        }
        Aweme awemeLJJIJLIJ3 = feedDislikePresenter.LJJIJLIJ();
        String str2 = "";
        if (awemeLJJIJLIJ3 != null) {
            Aweme awemeLJJIJLIJ4 = feedDislikePresenter.LJJIJLIJ();
            if (awemeLJJIJLIJ4 == null || !awemeLJJIJLIJ4.getHasDislike()) {
                str = "";
            } else {
                str = "dislike_button";
            }
            awemeLJJIJLIJ3.setDislikeType(str);
        }
        Aweme awemeLJJIJLIJ5 = feedDislikePresenter.LJJIJLIJ();
        if (awemeLJJIJLIJ5 != null) {
            Aweme awemeLJJIJLIJ6 = feedDislikePresenter.LJJIJLIJ();
            if (awemeLJJIJLIJ6 != null) {
                hasDislike = awemeLJJIJLIJ6.getHasDislike();
            } else {
                hasDislike = false;
            }
            awemeLJJIJLIJ5.setHasDislike(true ^ hasDislike);
        }
        Aweme awemeLJJIJLIJ7 = feedDislikePresenter.LJJIJLIJ();
        if (awemeLJJIJLIJ7 != null) {
            awemeLJJIJLIJ7.update(feedDislikePresenter.LJJIJLIJ());
        }
        FeedItemFragmentVM feedItemFragmentVM = feedDislikePresenter.w;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.B4) != null) {
            Aweme awemeLJJIJLIJ8 = feedDislikePresenter.LJJIJLIJ();
            if (awemeLJJIJLIJ8 != null) {
                boolValueOf = Boolean.valueOf(awemeLJJIJLIJ8.getHasDislike());
            } else {
                boolValueOf = null;
            }
            qLiveData.postValue(boolValueOf);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("交互区dislike点击, aweme ");
        Aweme awemeLJJIJLIJ9 = feedDislikePresenter.LJJIJLIJ();
        if (awemeLJJIJLIJ9 != null) {
            aid = awemeLJJIJLIJ9.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", VM ");
        FeedItemFragmentVM feedItemFragmentVM2 = feedDislikePresenter.w;
        if (feedItemFragmentVM2 != null) {
            iHashCode = feedItemFragmentVM2.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        StringBuilderCache.release(sb);
        Aweme awemeLJJIJLIJ10 = feedDislikePresenter.LJJIJLIJ();
        if (awemeLJJIJLIJ10 != null && (aid2 = awemeLJJIJLIJ10.getAid()) != null) {
            str2 = aid2;
        }
        Aweme awemeLJJIJLIJ11 = feedDislikePresenter.LJJIJLIJ();
        if (awemeLJJIJLIJ11 != null) {
            hasDislike2 = awemeLJJIJLIJ11.getHasDislike();
        }
        EventBusWrapper.post(new C21625019dN(str2, hasDislike2));
        Object systemService = ApplicationUtil.INSTANCE.getApplication().getSystemService("vibrator");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        ((Vibrator) systemService).vibrate(30L);
        DislikeLottieAnimationView dislikeLottieAnimationViewLJJL2 = feedDislikePresenter.LJJL();
        if (dislikeLottieAnimationViewLJJL2 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("DislikeLottie(");
            sb2.append(dislikeLottieAnimationViewLJJL2.hashCode());
            sb2.append(")|playAnim");
            CrashlyticsWrapper.log(4, "DislikeLottieAnimationView", StringBuilderCache.release(sb2));
            dislikeLottieAnimationViewLJJL2.playAnimation();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(System.currentTimeMillis());
                sb3.append(",2,");
                sb3.append(aCListenerS81S0100000_44.toString());
                sb3.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb3.append(simpleName);
                sb3.append(',');
                sb3.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb3.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dis1.pre.FeedDislikePresenter$onAsyncBind$1$1", "com_ss_android_ugc_aweme_dislike_presenter_FeedDislikePresenter$onAsyncBind$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, com.ss.android.ugc.aweme.feed.model.Aweme] */
    /* JADX WARN: Type inference failed for: r0v35, types: [T, com.ss.android.ugc.aweme.feed.model.Aweme] */
    public static void LIZ$5(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        String creativeIdStr;
        LongPressPanelHardAdFeedbackModule longPressPanelHardAdFeedbackModule = (LongPressPanelHardAdFeedbackModule) aCListenerS81S0100000_44.l0;
        longPressPanelHardAdFeedbackModule.getClass();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        AwemeRawAd awemeRawAd = longPressPanelHardAdFeedbackModule.h;
        String simpleName = null;
        if (awemeRawAd != null) {
            creativeIdStr = awemeRawAd.getCreativeIdStr();
        } else {
            creativeIdStr = null;
        }
        ?? LJIIJJI = iAwemeServiceLJIJI.LJIIJJI(creativeIdStr);
        objectRef.element = LJIIJJI;
        if (LJIIJJI == 0) {
            objectRef.element = longPressPanelHardAdFeedbackModule.LJIL().getAweme();
        }
        IAdHintPersonalRecommendService iAdHintPersonalRecommendServiceLJ = AdHintPersonalRecommendService.LJ();
        if (iAdHintPersonalRecommendServiceLJ.LIZIZ((Aweme) objectRef.element)) {
            Intrinsics.checkNotNull(iAdHintPersonalRecommendServiceLJ);
            longPressPanelHardAdFeedbackModule.LJJII();
            iAdHintPersonalRecommendServiceLJ.LIZLLL(longPressPanelHardAdFeedbackModule.getAweme(), new ALambdaS910S0100000_26(longPressPanelHardAdFeedbackModule, 169));
        } else {
            View view2 = longPressPanelHardAdFeedbackModule.o;
            if (view2 != null && !view2.isSelected()) {
                View view3 = longPressPanelHardAdFeedbackModule.o;
                if (view3 != null) {
                    view3.setSelected(true);
                }
                View view4 = longPressPanelHardAdFeedbackModule.q;
                if (view4 != null) {
                    view4.setSelected(false);
                }
                Iterator it = ((ArrayList) longPressPanelHardAdFeedbackModule.u).iterator();
                while (it.hasNext()) {
                    ((AdFeedbackTag) it.next()).setSelect(false);
                }
                longPressPanelHardAdFeedbackModule.LJJJJI(new C19C0(longPressPanelHardAdFeedbackModule.u, new ALambdaS928S0100000_44(longPressPanelHardAdFeedbackModule, 114), new ALambdaS875S0100000_44(longPressPanelHardAdFeedbackModule, 310), new ALambdaS517S0200000_44(longPressPanelHardAdFeedbackModule, (LongPressPanelHardAdFeedbackModule) objectRef, (Ref.ObjectRef<Aweme>) 25), longPressPanelHardAdFeedbackModule.LJIJJLI().LIZIZ.LIZIZ(), longPressPanelHardAdFeedbackModule.x % 2, 3));
            }
        }
        HardAdFeedbackMobHelper.LIZJ(false, longPressPanelHardAdFeedbackModule.LJIL(), longPressPanelHardAdFeedbackModule.h, longPressPanelHardAdFeedbackModule.LJJIZ());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS81S0100000_44.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.lon1.mod1.bu.har3.LongPressPanelHardAdFeedbackModule$initView$1$1", "com_ss_android_ugc_aweme_feed_long_press_panel_modules_business_hardad_LongPressPanelHardAdFeedbackModule$initView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$7(Y.ACListenerS81S0100000_44 r7, android.view.View r8) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS81S0100000_44.LIZ$7(Y.ACListenerS81S0100000_44, android.view.View):void");
    }

    public static final void onClick$33(ACListenerS81S0100000_44 aCListenerS81S0100000_44, View view) {
        boolean z;
        String str;
        IFormatSDKService formatSDKService;
        Object storageItem;
        FormatData nowFormatData;
        HeaderDetailActivity headerDetailActivity = (HeaderDetailActivity) aCListenerS81S0100000_44.l0;
        User user = headerDetailActivity.w;
        FormatMyProfileAvatarStatus formatStatus = FormatMyProfileAvatarStatus.fromCode(headerDetailActivity.M);
        Intrinsics.checkNotNullParameter(formatStatus, "formatStatus");
        if (user != null) {
            FormatData nowFormatData2 = user.getNowFormatData();
            if (nowFormatData2 != null && nowFormatData2.getTeamType() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z || formatStatus != FormatMyProfileAvatarStatus.ACTIVE) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage_headpage");
                eventMapBuilderNewBuilder.appendParam("enter_method", "personal_homepage_headpage");
                String uid = user.getUid();
                if (uid == null) {
                    uid = "0L";
                }
                eventMapBuilderNewBuilder.appendParam("format_owner_id", uid);
                eventMapBuilderNewBuilder.appendParam("avatar_activate_status", C21606619aP.LIZ(formatStatus));
                FormatData nowFormatData3 = user.getNowFormatData();
                if (nowFormatData3 != null && nowFormatData3.isShow()) {
                    str = "open";
                } else {
                    str = "private";
                }
                eventMapBuilderNewBuilder.appendParam("avatar_status", str);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("format_detail_entrance_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.format.ProfileFormatUtils", "com.ss.android.ugc.aweme.profile.format.ProfileFormatUtils", "logMyFormatEntranceClick", "(Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/profile/format/FormatMyProfileAvatarStatus;)V", "0");
            }
            ILive live = LiveOuterService.LLLLLLIL().getLive();
            if (live != null && (formatSDKService = live.getFormatSDKService()) != null) {
                HashMap map = new HashMap();
                map.put("enter_from", "personal_homepage_headpage");
                map.put("enter_method", "personal_homepage_headpage");
                int i = C21606419aN.LIZ[formatStatus.ordinal()];
                if (i != 1 && i != 2) {
                    if (i != 3) {
                        if (i == 4 && (nowFormatData = user.getNowFormatData()) != null) {
                            if (nowFormatData.getTeamType() == 0) {
                                formatSDKService.openMyManagerPage(headerDetailActivity, map);
                                return;
                            }
                            Bundle bundle = new Bundle();
                            bundle.putLong("format_owner_id", nowFormatData.getOwnerUid());
                            Bundle bundle2 = new Bundle();
                            bundle2.putString("enter_from", "personal_homepage_headpage");
                            bundle2.putString("enter_method", "personal_homepage_headpage");
                            C21606319aM.LIZ(headerDetailActivity, nowFormatData.getFormatId(), nowFormatData.getBotId(), bundle, bundle2);
                            return;
                        }
                        return;
                    }
                    map.put("avatar_status", ProfileManager.VERSION);
                    formatSDKService.openMyManagerPage(headerDetailActivity, map);
                    return;
                }
                if (!Intrinsics.areEqual(C11AY.LIZ, C10W6.LIZJ().getUid())) {
                    C11AY.LJFF = false;
                    C11AY.LIZ = C10W6.LIZJ().getUid();
                }
                if (!C11AY.LJFF) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("activate_entrance_");
                    sb.append(C10W6.LIZJ().getUid());
                    String strRelease = StringBuilderCache.release(sb);
                    INativeStorage iNativeStorageProviderNativeStorage = NativeProviderFactory.providerNativeStorage(AppContextManager.INSTANCE.getApplicationContext());
                    Object obj = null;
                    if (iNativeStorageProviderNativeStorage instanceof InterfaceC525700Kcn) {
                        storageItem = ((InterfaceC525700Kcn) iNativeStorageProviderNativeStorage).LIZ(C11AY.LIZIZ, strRelease, "x.getStorageItem", null);
                    } else {
                        storageItem = iNativeStorageProviderNativeStorage.getStorageItem(strRelease, "x.getStorageItem", null);
                    }
                    if (storageItem instanceof String) {
                        obj = storageItem;
                    }
                    if (Intrinsics.areEqual(obj, "true")) {
                        C11AY.LJFF = true;
                    }
                }
                if (C11AY.LJFF) {
                    formatSDKService.openMyManagerPage(headerDetailActivity, map);
                } else {
                    formatSDKService.openMyActivatePage(headerDetailActivity, map);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x01cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$8(final Y.ACListenerS81S0100000_44 r12, final android.view.View r13) {
        /*
            Method dump skipped, instructions count: 1053
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS81S0100000_44.LIZ$8(Y.ACListenerS81S0100000_44, android.view.View):void");
    }
}
