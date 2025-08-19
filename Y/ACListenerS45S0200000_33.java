package Y;

import X.AbstractC1672280tVf;
import X.AbstractC1691150u06;
import X.AbstractC922680a0d;
import X.C03O8;
import X.C0ME3;
import X.C0XNL;
import X.C1102804Cx;
import X.C14CP;
import X.C1668970tQK;
import X.C1672260tVd;
import X.C1676200tbz;
import X.C1676310tcA;
import X.C1676550tcY;
import X.C1679840thr;
import X.C1679860tht;
import X.C1681220tk5;
import X.C1684210tou;
import X.C1685460tqv;
import X.C1686390tsQ;
import X.C1686790tt4;
import X.C1687660tuT;
import X.C1689430txK;
import X.C1690090tyO;
import X.C1690800tzX;
import X.C1691090u00;
import X.C1691350u0Q;
import X.C1691380u0T;
import X.C1691750u14;
import X.C1692470u2E;
import X.C1692950u30;
import X.C1693080u3D;
import X.C1694440u5P;
import X.C1694470u5S;
import X.C1695020u6L;
import X.C1697090u9g;
import X.C1699020uCn;
import X.C1699570uDg;
import X.C1699630uDm;
import X.C16EO;
import X.C1972707hK;
import X.C1AS2;
import X.C20273214Ed;
import X.C2384211IEu;
import X.C556810Lls;
import X.C620150ODy;
import X.C923160a1P;
import X.C927110a7m;
import X.InterfaceC1659530tB6;
import X.InterfaceC1681210tk4;
import X.InterfaceC1684120tol;
import X.InterfaceC1684230tow;
import X.InterfaceC1685090tqK;
import X.InterfaceC1690590tzC;
import X.InterpolatorC1218690hi4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnUnitType;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.double_column.activity.DoubleColumnActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.component.PadPIPComponent;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.experiment.PIPFirstFrameRenderErrorExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.helper.PadPIPHelper;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.button.FeedTabGuideBtnPresenter;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.longervideo.LandscapeClickPaymentReturnFeedData;
import com.ss.android.ugc.aweme.longervideo.LandscapeNavigator;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.lvideoIaa.LandscapeLVideoAdsPaymentBlockPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.lvideoIaa.LandscapeLVideoAdsPaymentTipPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.split.presenter.AbsSplitMixBottomPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardInfo;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplayinner.FeedDirectPlayInnerBottomNavigationComponent;
import com.ss.android.ugc.aweme.mix.MixEventExportExtensionKt;
import com.ss.android.ugc.aweme.mix.model.MixListDialogParam;
import com.ss.android.ugc.aweme.mix.recommend_mix2btn.MixListDialogHolder;
import com.ss.android.ugc.aweme.mix.recommend_mix2btn.view.RecommendMixListViewHolder;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.danmaku.PlayableCardDanmakuModuleKt;
import com.ss.android.ugc.aweme.ml.video.channel.extensions.MLVideoCommonMobExtentionsKt;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.playcontrol.danmaku.DanmakuSwitchPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.playcontrol.landscape.LandscapePresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.playcontrol.mute.MuteSwitchUiPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.event.RouteType;
import com.ss.android.ugc.aweme.ml.video.channel.utils.MLChannelKevaHelper;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesIaaWithStandByBottomActionDelegate;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.TicketEntrance;
import com.ss.android.ugc.aweme.payment.qpresenter.ads.FeedAdsPaymentCardPresenterV2;
import com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.FeedLVideoAdsPaymentCardPresenter;
import com.ss.android.ugc.aweme.payment.repurchase.bottom.IAPRePurchaseBtnPresenter;
import com.ss.android.ugc.aweme.payment.trackevent.AdsPaymentCardStatus;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonClickType;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonName;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonStatus;
import com.ss.android.ugc.aweme.payment.trackevent.CePaidEntrance;
import com.ss.android.ugc.aweme.payment.trackevent.CeWatchStatus;
import com.ss.android.ugc.aweme.payment.trackevent.FeedPaymentTrackUtil;
import com.ss.android.ugc.aweme.payment.util.PaymentTeaPerformance;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import com.ss.android.ugc.aweme.playlet.playfailed.SeriesRefreshVM;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.ShareService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.EntButtonInfo;
import com.ss.ugc.aweme.EntertainmentButtonInfo;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS609S0200000_33;
import kotlin.jvm.internal.ALambdaS970S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public class ACListenerS45S0200000_33 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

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
        }
    }

    public static final void onClick$0(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS45S0200000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0200000_33.class.getName());
            LIZ$0(aCListenerS45S0200000_33, view);
        }
    }

    public static final void onClick$1(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS45S0200000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0200000_33.class.getName());
            LIZ$1(aCListenerS45S0200000_33, view);
        }
    }

    public static final void onClick$10(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS45S0200000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0200000_33.class.getName());
            LIZ$10(aCListenerS45S0200000_33, view);
        }
    }

    public static final void onClick$11(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS45S0200000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0200000_33.class.getName());
            LIZ$11(aCListenerS45S0200000_33, view);
        }
    }

    public static final void onClick$12(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS45S0200000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0200000_33.class.getName());
            LIZ$12(aCListenerS45S0200000_33, view);
        }
    }

    public static final void onClick$13(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS45S0200000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0200000_33.class.getName());
            LIZ$13(aCListenerS45S0200000_33, view);
        }
    }

    public static final void onClick$14(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS45S0200000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0200000_33.class.getName());
            LIZ$14(aCListenerS45S0200000_33, view);
        }
    }

    public static final void onClick$15(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS45S0200000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0200000_33.class.getName());
            LIZ$15(aCListenerS45S0200000_33, view);
        }
    }

    public static final void onClick$16(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS45S0200000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0200000_33.class.getName());
            LIZ$16(aCListenerS45S0200000_33, view);
        }
    }

    public static final void onClick$17(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS45S0200000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0200000_33.class.getName());
            LIZ$17(aCListenerS45S0200000_33, view);
        }
    }

    public static final void onClick$18(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS45S0200000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0200000_33.class.getName());
            LIZ$18(aCListenerS45S0200000_33, view);
        }
    }

    public static final void onClick$19(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS45S0200000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0200000_33.class.getName());
            LIZ$19(aCListenerS45S0200000_33, view);
        }
    }

    public static final void onClick$2(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS45S0200000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0200000_33.class.getName());
            LIZ$2(aCListenerS45S0200000_33, view);
        }
    }

    public static final void onClick$20(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS45S0200000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0200000_33.class.getName());
            LIZ$20(aCListenerS45S0200000_33, view);
        }
    }

    public static final void onClick$21(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS45S0200000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0200000_33.class.getName());
            LIZ$21(aCListenerS45S0200000_33, view);
        }
    }

    public static final void onClick$22(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS45S0200000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0200000_33.class.getName());
            LIZ$22(aCListenerS45S0200000_33, view);
        }
    }

    public static final void onClick$23(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS45S0200000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0200000_33.class.getName());
            LIZ$23(aCListenerS45S0200000_33, view);
        }
    }

    public static final void onClick$24(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS45S0200000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0200000_33.class.getName());
            LIZ$24(aCListenerS45S0200000_33, view);
        }
    }

    public static final void onClick$25(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS45S0200000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0200000_33.class.getName());
            LIZ$25(aCListenerS45S0200000_33, view);
        }
    }

    public static final void onClick$26(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS45S0200000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0200000_33.class.getName());
            LIZ$26(aCListenerS45S0200000_33, view);
        }
    }

    public static final void onClick$27(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$27(aCListenerS45S0200000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0200000_33.class.getName());
            LIZ$27(aCListenerS45S0200000_33, view);
        }
    }

    public static final void onClick$3(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS45S0200000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0200000_33.class.getName());
            LIZ$3(aCListenerS45S0200000_33, view);
        }
    }

    public static final void onClick$4(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS45S0200000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0200000_33.class.getName());
            LIZ$4(aCListenerS45S0200000_33, view);
        }
    }

    public static final void onClick$5(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS45S0200000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0200000_33.class.getName());
            LIZ$5(aCListenerS45S0200000_33, view);
        }
    }

    public static final void onClick$6(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS45S0200000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0200000_33.class.getName());
            LIZ$6(aCListenerS45S0200000_33, view);
        }
    }

    public static final void onClick$7(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS45S0200000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0200000_33.class.getName());
            LIZ$7(aCListenerS45S0200000_33, view);
        }
    }

    public static final void onClick$8(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS45S0200000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0200000_33.class.getName());
            LIZ$8(aCListenerS45S0200000_33, view);
        }
    }

    public static final void onClick$9(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS45S0200000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0200000_33.class.getName());
            LIZ$9(aCListenerS45S0200000_33, view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$0(Y.ACListenerS45S0200000_33 r4, android.view.View r5) {
        /*
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.ACTActionModule r0 = (com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.ACTActionModule) r0
            X.0taV r0 = r0.b
            com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory r0 = r0.LIZIZ
            if (r0 == 0) goto L2e
            X.0tag r0 = r0.LJIIIZ()
            if (r0 == 0) goto L2e
            X.0tah r0 = r0.LIZLLL
            if (r0 == 0) goto L2e
            kotlin.jvm.functions.Function2<com.ss.android.ugc.aweme.feed.model.VideoItemParams, com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.view.AlienCardTemplateInteractionView, java.lang.Boolean> r2 = r0.LJ
            if (r2 == 0) goto L2e
            java.lang.Object r0 = r4.l1
            com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.ACTActionModule$presenter$1 r0 = (com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.ACTActionModule.AnonymousClass1) r0
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r1 = r0.a
            com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.view.AlienCardTemplateInteractionView r0 = r0.c
            java.lang.Object r0 = r2.invoke(r1, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r1 = r0.booleanValue()
            r0 = 1
            if (r1 != r0) goto L2e
            goto L53
        L2e:
            java.lang.Object r0 = r4.l1
            com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.ACTActionModule$presenter$1 r0 = (com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.ACTActionModule.AnonymousClass1) r0
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.a
            if (r0 == 0) goto L53
            X.0tB6 r0 = r0.mFeedContext
            if (r0 == 0) goto L53
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.getFeedParamP()
            if (r0 == 0) goto L53
            java.lang.String r3 = r0.getEventType()
            if (r3 == 0) goto L53
            java.lang.Object r0 = r4.l1
            com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.ACTActionModule$presenter$1 r0 = (com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.ACTActionModule.AnonymousClass1) r0
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r0.b
            java.lang.String r1 = "btn"
            com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardClickEventType r0 = com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardClickEventType.COMMON_ENTER_BUTTON
            X.C1675200taN.LIZIZ(r2, r3, r1, r0)
        L53:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> La2
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> La2
            if (r0 == 0) goto Lae
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> La2
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> La2
            if (r0 == 0) goto Lae
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> La2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> La2
            r2.<init>()     // Catch: java.lang.Exception -> La2
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> La2
            r2.append(r0)     // Catch: java.lang.Exception -> La2
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> La2
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Exception -> La2
            r2.append(r0)     // Catch: java.lang.Exception -> La2
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> La2
            if (r5 == 0) goto L85
            goto L87
        L85:
            r0 = 0
            goto L8f
        L87:
            java.lang.Class r0 = r5.getClass()     // Catch: java.lang.Exception -> La2
            java.lang.String r0 = r0.getSimpleName()     // Catch: java.lang.Exception -> La2
        L8f:
            r2.append(r0)     // Catch: java.lang.Exception -> La2
            r2.append(r1)     // Catch: java.lang.Exception -> La2
            r2.append(r3)     // Catch: java.lang.Exception -> La2
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> La2
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> La2
            r0.LIZ(r1)     // Catch: java.lang.Exception -> La2
            return
        La2:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.f.ali.tem.typ.nat16.q.ACTActionModule$presenter$1$clickListener$2$1"
            java.lang.String r2 = "com_ss_android_ugc_aweme_feed_alien_card_template_type_natives_quick_ACTActionModule$presenter$1$clickListener$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Lae:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS45S0200000_33.LIZ$0(Y.ACListenerS45S0200000_33, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$1(Y.ACListenerS45S0200000_33 r4, android.view.View r5) {
        /*
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.ACTDislikeModule r0 = (com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.ACTDislikeModule) r0
            X.0taV r0 = r0.b
            com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory r0 = r0.LIZIZ
            if (r0 == 0) goto L2e
            X.0tag r0 = r0.LJIIIZ()
            if (r0 == 0) goto L2e
            X.0tai r0 = r0.LIZJ
            if (r0 == 0) goto L2e
            kotlin.jvm.functions.Function2<com.ss.android.ugc.aweme.feed.model.VideoItemParams, com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.view.AlienCardTemplateInteractionView, java.lang.Boolean> r2 = r0.LJ
            if (r2 == 0) goto L2e
            java.lang.Object r0 = r4.l1
            com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.ACTDislikeModule$presenter$1 r0 = (com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.ACTDislikeModule.AnonymousClass1) r0
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r1 = r0.a
            com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.view.AlienCardTemplateInteractionView r0 = r0.c
            java.lang.Object r0 = r2.invoke(r1, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r1 = r0.booleanValue()
            r0 = 1
            if (r1 != r0) goto L2e
            goto L3f
        L2e:
            java.lang.Object r2 = r4.l1
            com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.ACTDislikeModule$presenter$1 r2 = (com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.ACTDislikeModule.AnonymousClass1) r2
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r2.a
            if (r0 == 0) goto L3f
            X.0tB6 r1 = r0.mFeedContext
            if (r1 == 0) goto L3f
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.b
            X.C1675200taN.LIZJ(r0, r1)
        L3f:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L8e
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L8e
            if (r0 == 0) goto L9a
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L8e
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L8e
            if (r0 == 0) goto L9a
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> L8e
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L8e
            r2.<init>()     // Catch: java.lang.Exception -> L8e
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L8e
            r2.append(r0)     // Catch: java.lang.Exception -> L8e
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> L8e
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Exception -> L8e
            r2.append(r0)     // Catch: java.lang.Exception -> L8e
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> L8e
            if (r5 == 0) goto L71
            goto L73
        L71:
            r0 = 0
            goto L7b
        L73:
            java.lang.Class r0 = r5.getClass()     // Catch: java.lang.Exception -> L8e
            java.lang.String r0 = r0.getSimpleName()     // Catch: java.lang.Exception -> L8e
        L7b:
            r2.append(r0)     // Catch: java.lang.Exception -> L8e
            r2.append(r1)     // Catch: java.lang.Exception -> L8e
            r2.append(r3)     // Catch: java.lang.Exception -> L8e
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L8e
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> L8e
            r0.LIZ(r1)     // Catch: java.lang.Exception -> L8e
            return
        L8e:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.f.ali.tem.typ.nat16.q.ACTDislikeModule$presenter$1$clickListener$2$1"
            java.lang.String r2 = "com_ss_android_ugc_aweme_feed_alien_card_template_type_natives_quick_ACTDislikeModule$presenter$1$clickListener$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L9a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS45S0200000_33.LIZ$1(Y.ACListenerS45S0200000_33, android.view.View):void");
    }

    public static void LIZ$10(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        FeedDirectPlayCardInfo feedDirectPlayCardInfo;
        String schema;
        aCListenerS45S0200000_33.getClass();
        C1676200tbz c1676200tbzLJIILL = C1676310tcA.LJIILL(((FeedDirectPlayInnerBottomNavigationComponent) aCListenerS45S0200000_33.l0).c);
        String str = ((C1676550tcY) aCListenerS45S0200000_33.l1).LIZ;
        if (c1676200tbzLJIILL != null) {
            feedDirectPlayCardInfo = c1676200tbzLJIILL.LIZJ;
        } else {
            feedDirectPlayCardInfo = null;
        }
        SchemaInfo.Builder builderLJIILIIL = C1676310tcA.LJIILIIL(str, feedDirectPlayCardInfo);
        builderLJIILIIL.bdpLogLaunchFrom("test_env");
        String TEST_ENV = MicroConstants.Scene.TEST_ENV;
        Intrinsics.checkNotNullExpressionValue(TEST_ENV, "TEST_ENV");
        builderLJIILIIL.scene(TEST_ENV);
        IMiniAppService service = MiniAppServiceProxy.inst().getService();
        Context context = view.getContext();
        SchemaInfo schemaInfoBuild = builderLJIILIIL.build();
        if (schemaInfoBuild == null || (schema = schemaInfoBuild.toSchema()) == null) {
            schema = ((C1676550tcY) aCListenerS45S0200000_33.l1).LIZ;
        }
        service.openMiniApp(context, schema, new ExtraParams());
        FeedDirectPlayInnerBottomNavigationComponent.LJJ("mp_click", ((FeedDirectPlayInnerBottomNavigationComponent) aCListenerS45S0200000_33.l0).c);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS45S0200000_33.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.f.directplayinner.FeedDirectPlayInnerBottomNavigationComponent$updateView$1", "com_ss_android_ugc_aweme_minigame_impl_merge_feed_directplayinner_FeedDirectPlayInnerBottomNavigationComponent$updateView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        MixStruct mixStructLIZ;
        List<Aweme> listEmptyList;
        String aid;
        String authorUid;
        String aid2;
        C1699630uDm c1699630uDmFl1;
        ((MixListDialogHolder) aCListenerS45S0200000_33.l0).LIZ().e.setValue(Boolean.TRUE);
        ((MixListDialogHolder) aCListenerS45S0200000_33.l0).LIZLLL.dismiss("click_share");
        MixListDialogHolder mixListDialogHolder = (MixListDialogHolder) aCListenerS45S0200000_33.l0;
        FragmentActivity fragmentActivity = mixListDialogHolder.LIZ;
        C556810Lls c556810Lls = mixListDialogHolder.LIZ().a;
        if (c556810Lls == null || (c1699630uDmFl1 = c556810Lls.Fl1()) == null || (mixStructLIZ = c1699630uDmFl1.LIZ()) == null) {
            mixStructLIZ = ((MixListDialogHolder) aCListenerS45S0200000_33.l0).LIZJ.LIZJ;
        }
        C556810Lls c556810Lls2 = ((MixListDialogHolder) aCListenerS45S0200000_33.l0).LIZ().a;
        if (c556810Lls2 == null || (listEmptyList = c556810Lls2.nl1()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        MixListDialogParam mixListDialogParam = ((MixListDialogHolder) aCListenerS45S0200000_33.l0).LIZJ;
        String str = mixListDialogParam.LIZ;
        String str2 = mixListDialogParam.LIZIZ;
        Aweme aweme = mixListDialogParam.LIZLLL;
        String simpleName = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Aweme aweme2 = ((MixListDialogHolder) aCListenerS45S0200000_33.l0).LIZJ.LIZLLL;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        Aweme aweme3 = ((MixListDialogHolder) aCListenerS45S0200000_33.l0).LIZJ.LJ;
        if (aweme3 != null) {
            aid2 = aweme3.getAid();
        } else {
            aid2 = null;
        }
        C1699020uCn.LIZ(fragmentActivity, mixStructLIZ, listEmptyList, str, str2, aid, authorUid, aid2, ((MixListDialogHolder) aCListenerS45S0200000_33.l0).LIZIZ, null, null, (HashMap) aCListenerS45S0200000_33.l1, 1536);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0200000_33.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mix1.recommend_mix2btn.MixListDialogHolder$initShare$2$1", "com_ss_android_ugc_aweme_mix_recommend_mix2btn_MixListDialogHolder$initShare$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        View renderView;
        InterfaceC1684230tow interfaceC1684230towLJ;
        InterfaceC1684120tol interfaceC1684120tolLIZJ;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS45S0200000_33.l0)) {
            LandscapePresenter landscapePresenter = (LandscapePresenter) aCListenerS45S0200000_33.l1;
            final Aweme aweme = landscapePresenter.getAweme();
            QUIManager qUIManager = (QUIManager) ((LandscapePresenter) aCListenerS45S0200000_33.l1).getCardContext().LJII(QUIManager.class);
            if (qUIManager != null && (interfaceC1684230towLJ = C1684210tou.LJ(qUIManager)) != null && (interfaceC1684120tolLIZJ = interfaceC1684230towLJ.LIZJ()) != null) {
                renderView = interfaceC1684120tolLIZJ.getRenderView();
            } else {
                renderView = null;
            }
            FragmentActivity activity = landscapePresenter.getPageContext().getFragment().getActivity();
            if (activity != null) {
                LandscapeNavigator landscapeNavigator = new LandscapeNavigator(activity, "homepage_mediumvideo");
                landscapeNavigator.LIZLLL = new ALambdaS970S0100000_33(landscapePresenter, 52);
                landscapeNavigator.LJFF = new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.playcontrol.landscape.LandscapePresenter$gotoLandscapePageInner$1$navigator$2
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                        Map<String, String> mapLJII;
                        EventMapBuilder builder = eventMapBuilder;
                        Intrinsics.checkNotNullParameter(builder, "builder");
                        for (Map.Entry entry : ((LinkedHashMap) MLVideoCommonMobExtentionsKt.LJFF(aweme, "homepage_mediumvideo")).entrySet()) {
                            if (!Intrinsics.areEqual(entry.getKey(), "item_duration")) {
                                builder.appendParam((String) entry.getKey(), (String) entry.getValue());
                            }
                        }
                        builder.appendParam("enter_method", "click");
                        Aweme aweme2 = aweme;
                        if (aweme2 != null && C1697090u9g.LJIIJJI(aweme2) && (mapLJII = C1697090u9g.LJII("homepage_mediumvideo", "click_landscape", null, aweme, null, Boolean.FALSE)) != null) {
                            builder.appendParam(mapLJII);
                        }
                        return Unit.INSTANCE;
                    }
                };
                landscapeNavigator.LJ = new ALambdaS609S0200000_33(aweme, landscapePresenter, 10);
                C0ME3 pageContext = landscapePresenter.getPageContext();
                RouteType routeType = RouteType.landscape;
                landscapePresenter.getCardContext().LJFF();
                pageContext.M70(new C1687660tuT(routeType, aweme), IDispatcher.EventType.NONE);
                C2384211IEu c2384211IEu = C2384211IEu.LIZIZ;
                LandscapeNavigator.LIZIZ(landscapeNavigator, aweme, false, renderView, null, !c2384211IEu.LJIIIZ(), 8);
                if (c2384211IEu.LJIIIZ()) {
                    C1689430txK.LIZIZ();
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0200000_33.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.new9.car.pla41.top5.playcontrol.lan.LandscapePresenter$onCardViewCreated$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_ml_video_channel_newarch_card_playablevideo_top_playcontrol_landscape_LandscapePresenter$onCardViewCreated$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        String simpleName;
        String str;
        if (!NoDoubleClickUtils.LIZ((View) aCListenerS45S0200000_33.l0, 300L)) {
            ((MuteSwitchUiPresenter) aCListenerS45S0200000_33.l1).getClass();
            boolean z = !C1686790tt4.LIZ;
            MuteSwitchUiPresenter muteSwitchUiPresenter = (MuteSwitchUiPresenter) aCListenerS45S0200000_33.l1;
            muteSwitchUiPresenter.getClass();
            C1686790tt4.LIZ = z;
            MLChannelKevaHelper.LIZ().storeBoolean("last_playable_card_mute_state", z);
            muteSwitchUiPresenter.getCardContext().M70(new C1685460tqv(z), IDispatcher.EventType.NONE);
            muteSwitchUiPresenter.LIZ();
            MuteSwitchUiPresenter muteSwitchUiPresenter2 = (MuteSwitchUiPresenter) aCListenerS45S0200000_33.l1;
            muteSwitchUiPresenter2.getClass();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Aweme aweme = muteSwitchUiPresenter2.getAweme();
            if (aweme != null) {
                eventMapBuilderNewBuilder.appendParam("is_medium_video_page", (String) ((LinkedHashMap) MLVideoCommonMobExtentionsKt.LJFF(aweme, "homepage_mediumvideo")).get("is_medium_video_page"));
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_mediumvideo");
            eventMapBuilderNewBuilder.appendParam("content_type", UGCMonitor.TYPE_VIDEO);
            if (z) {
                str = "off";
            } else {
                str = "on";
            }
            eventMapBuilderNewBuilder.appendParam("to_status", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("silence_mode_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.playcontrol.mute.MuteSwitchUiPresenter", "com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.playcontrol.mute.MuteSwitchUiPresenter", "silenceMobClick", "(Z)V", "0");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0200000_33.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.new9.car.pla41.top5.playcontrol.mut.MuteSwitchUiPresenter$onCardViewCreated$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_ml_video_channel_newarch_card_playablevideo_top_playcontrol_mute_MuteSwitchUiPresenter$onCardViewCreated$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        String aid;
        ((PadPIPComponent) aCListenerS45S0200000_33.l0).LJLJJLL();
        Aweme currentAweme = ((PadPIPComponent) aCListenerS45S0200000_33.l0).getCurrentAweme();
        PadPIPHelper.LIZ.getClass();
        C1668970tQK.LJIIIZ(currentAweme, "small_window_click_next", PadPIPHelper.LJIILL.getValue());
        C1668970tQK.LJIIJ(true);
        String simpleName = null;
        if (!((PadPIPComponent) aCListenerS45S0200000_33.l0).I && ((Boolean) PIPFirstFrameRenderErrorExperiment.LIZ.getValue()).booleanValue()) {
            InterfaceC1690590tzC interfaceC1690590tzCFeedMobContext = ((InterfaceC1659530tB6) aCListenerS45S0200000_33.l1).feedMobContext();
            Aweme currentAweme2 = ((PadPIPComponent) aCListenerS45S0200000_33.l0).getCurrentAweme();
            if (currentAweme2 != null) {
                aid = currentAweme2.getAid();
            } else {
                aid = null;
            }
            interfaceC1690590tzCFeedMobContext.LJII(aid);
        }
        ((PadPIPComponent) aCListenerS45S0200000_33.l0).LLILIL(false);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0200000_33.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.pip.com3.PadPIPComponent$moveToNextAction$1", "com_ss_android_ugc_aweme_feed_plato_business_contentconsumption_pip_component_PadPIPComponent$moveToNextAction$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$21(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        String simpleName;
        CePaidEntrance cePaidEntrance;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS45S0200000_33.l0)) {
            ((FeedLVideoAdsPaymentCardPresenter) aCListenerS45S0200000_33.l1).LJJJJLI("GoToPayBtn click");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("is_double_list", "0");
            linkedHashMap.put("ce_button_status", CeButtonStatus.EMPHASIZE.getValue());
            if (((FeedLVideoAdsPaymentCardPresenter) aCListenerS45S0200000_33.l1).M == 2) {
                cePaidEntrance = CePaidEntrance.AGAIN_BLOCK;
            } else {
                cePaidEntrance = CePaidEntrance.BLOCK_BUTTON;
            }
            linkedHashMap.put("ce_paid_entrance", cePaidEntrance.getValue());
            FeedLVideoAdsPaymentCardPresenter feedLVideoAdsPaymentCardPresenter = (FeedLVideoAdsPaymentCardPresenter) aCListenerS45S0200000_33.l1;
            InterfaceC1685090tqK interfaceC1685090tqKLJJJJZ = feedLVideoAdsPaymentCardPresenter.LJJJJZ();
            if (interfaceC1685090tqKLJJJJZ != null) {
                String mEventType = feedLVideoAdsPaymentCardPresenter.i;
                Intrinsics.checkNotNullExpressionValue(mEventType, "mEventType");
                interfaceC1685090tqKLJJJJZ.LJIJ(mEventType, "ce_iaacontent_button_click", linkedHashMap);
            }
            InterfaceC1685090tqK interfaceC1685090tqKLJJJJZ2 = ((FeedLVideoAdsPaymentCardPresenter) aCListenerS45S0200000_33.l1).LJJJJZ();
            if (interfaceC1685090tqKLJJJJZ2 != null) {
                interfaceC1685090tqKLJJJJZ2.LJJIII(linkedHashMap, Boolean.TRUE, false, AFLambdaS391S0000000_33.get$arr$(216));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0200000_33.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.qp.lvi4.FeedLVideoAdsPaymentCardPresenter$setGoToPayBtn$lambda$34$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_payment_qpresenter_lVideoAds_FeedLVideoAdsPaymentCardPresenter$setGoToPayBtn$lambda$34$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$23(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS45S0200000_33.l0)) {
            Map<String, String> mapLJJJLL = ((FeedLVideoAdsPaymentCardPresenter) aCListenerS45S0200000_33.l1).LJJJLL();
            mapLJJJLL.put("click_type", "click");
            InterfaceC1685090tqK interfaceC1685090tqKLJJJJZ = ((FeedLVideoAdsPaymentCardPresenter) aCListenerS45S0200000_33.l1).LJJJJZ();
            if (interfaceC1685090tqKLJJJJZ != null) {
                interfaceC1685090tqKLJJJJZ.LJJIII(mapLJJJLL, Boolean.TRUE, false, AFLambdaS391S0000000_33.get$arr$(216));
            }
            FeedLVideoAdsPaymentCardPresenter feedLVideoAdsPaymentCardPresenter = (FeedLVideoAdsPaymentCardPresenter) aCListenerS45S0200000_33.l1;
            InterfaceC1685090tqK interfaceC1685090tqKLJJJJZ2 = feedLVideoAdsPaymentCardPresenter.LJJJJZ();
            if (interfaceC1685090tqKLJJJJZ2 != null) {
                String mEventType = feedLVideoAdsPaymentCardPresenter.i;
                Intrinsics.checkNotNullExpressionValue(mEventType, "mEventType");
                interfaceC1685090tqKLJJJJZ2.LJIJ(mEventType, "ce_iaacontent_button_click", mapLJJJLL);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0200000_33.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.qp.lvi4.FeedLVideoAdsPaymentCardPresenter$setViewsState$lambda$22$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_payment_qpresenter_lVideoAds_FeedLVideoAdsPaymentCardPresenter$setViewsState$lambda$22$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$26(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        String simpleName;
        String str;
        C1695020u6L c1695020u6L = (C1695020u6L) aCListenerS45S0200000_33.l0;
        EntButtonInfo entButtonInfo = c1695020u6L.l;
        if (entButtonInfo != null && (str = entButtonInfo.schema) != null) {
            String eventType = c1695020u6L.getFeedParam().getEventType();
            if (eventType == null) {
                eventType = "";
            }
            String strLJJIFFI = C1697090u9g.LJJIFFI(str, eventType, ((C1695020u6L) aCListenerS45S0200000_33.l0).i, (HashMap) aCListenerS45S0200000_33.l1, 28);
            if (strLJJIFFI != null) {
                C1695020u6L c1695020u6L2 = (C1695020u6L) aCListenerS45S0200000_33.l0;
                C1694470u5S.LIZIZ.LIZ(QPresenterKt.getActivity(c1695020u6L2), strLJJIFFI, null, new HashMap<>(), c1695020u6L2.i, null, null);
                ((SeriesRefreshVM) ViewModelProviders.of(QPresenterKt.getActivity(c1695020u6L2)).get(SeriesRefreshVM.class)).f.setValue(c1695020u6L2.i);
                c1695020u6L2.V("ce_vmembercontent_button_click");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0200000_33.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.uim.pre.PlayletInnerRightBottomSkipAdPresenter$showSkipAdEntrance$1", "com_ss_android_ugc_aweme_playlet_uimodule_presenter_PlayletInnerRightBottomSkipAdPresenter$showSkipAdEntrance$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        FeedTabGuideBtnPresenter feedTabGuideBtnPresenter = (FeedTabGuideBtnPresenter) aCListenerS45S0200000_33.l0;
        Map<String, String> mapLJJLI = feedTabGuideBtnPresenter.LJJLI();
        feedTabGuideBtnPresenter.LJJIJLIJ();
        String str = feedTabGuideBtnPresenter.C;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(C1681220tk5.LIZIZ);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            InterfaceC1681210tk4 interfaceC1681210tk4 = (InterfaceC1681210tk4) it.next();
            String strLIZ = interfaceC1681210tk4.LIZ();
            if (strLIZ != null && strLIZ.length() != 0 && Intrinsics.areEqual(interfaceC1681210tk4.LIZ(), str)) {
                linkedHashMap.putAll(interfaceC1681210tk4.LIZJ());
            }
        }
        mapLJJLI.putAll(linkedHashMap);
        C1AS2 c1as2 = C1AS2.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("provideClickTrackParams params ");
        sb.append(mapLJJLI);
        c1as2.LIZLLL("TabLandGuidePresenter", StringBuilderCache.release(sb));
        FeedTabGuideBtnPresenter feedTabGuideBtnPresenter2 = (FeedTabGuideBtnPresenter) aCListenerS45S0200000_33.l0;
        Intrinsics.checkNotNull(view);
        feedTabGuideBtnPresenter2.LJJJLL(view, BtnUnitType.CUSTOM, (C20273214Ed) aCListenerS45S0200000_33.l1, mapLJJLI);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS45S0200000_33.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.mai1.fee177.but.FeedTabGuideBtnPresenter$initView$1$2", "com_ss_android_ugc_aweme_feed_plato_business_mainarchitecture_feedtabguide_button_FeedTabGuideBtnPresenter$initView$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        String aid;
        String mixId;
        String authorUid;
        String string;
        String aid2;
        String string2;
        Object objValueOf;
        String authorUid2;
        Aweme fromAweme;
        String aid3;
        Aweme fromAweme2;
        MixStruct mixInfo;
        MixStruct mixInfo2;
        MixStatisStruct mixStatisStruct;
        MixStruct mixInfo3;
        MixStatisStruct mixStatisStruct2;
        aCListenerS45S0200000_33.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view) && ((RecommendMixListViewHolder) aCListenerS45S0200000_33.l0).b.isAdded()) {
            ((C1699570uDg) ViewModelProviders.of(((RecommendMixListViewHolder) aCListenerS45S0200000_33.l0).b).get(C1699570uDg.class)).b.setValue((Aweme) aCListenerS45S0200000_33.l1);
            RecommendMixListViewHolder recommendMixListViewHolder = (RecommendMixListViewHolder) aCListenerS45S0200000_33.l0;
            recommendMixListViewHolder.c.onClick(recommendMixListViewHolder.a, (Aweme) aCListenerS45S0200000_33.l1, null);
            MixListDialogParam mixListDialogParam = ((RecommendMixListViewHolder) aCListenerS45S0200000_33.l0).d;
            String enterFrom = mixListDialogParam.LIZ;
            Aweme aweme = mixListDialogParam.LJ;
            Aweme aweme2 = (Aweme) aCListenerS45S0200000_33.l1;
            String str = mixListDialogParam.LJI;
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            Pair[] pairArr = new Pair[9];
            pairArr[0] = TuplesKt.to("enter_from", enterFrom);
            String str2 = "";
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            pairArr[1] = TuplesKt.to("group_id", aid);
            if (aweme == null || (mixId = aweme.getMixId()) == null) {
                mixId = "";
            }
            pairArr[2] = TuplesKt.to("compilation_id", mixId);
            if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
                authorUid = "";
            }
            pairArr[3] = TuplesKt.to("author_id", authorUid);
            if (str == null) {
                str = "";
            }
            pairArr[4] = TuplesKt.to("enter_method", str);
            if (aweme == null || (mixInfo3 = aweme.getMixInfo()) == null || (mixStatisStruct2 = mixInfo3.statis) == null || (string = Long.valueOf(mixStatisStruct2.currentEpisode).toString()) == null) {
                string = "";
            }
            pairArr[5] = TuplesKt.to("compilation_order", string);
            if (aweme2 == null || (aid2 = aweme2.getAid()) == null) {
                aid2 = "";
            }
            pairArr[6] = TuplesKt.to("select_group_id", aid2);
            if (aweme2 == null || (mixInfo2 = aweme2.getMixInfo()) == null || (mixStatisStruct = mixInfo2.statis) == null || (string2 = Long.valueOf(mixStatisStruct.currentEpisode).toString()) == null) {
                string2 = "";
            }
            pairArr[7] = TuplesKt.to("select_compilation_order", string2);
            if (aweme2 != null && (mixInfo = aweme2.getMixInfo()) != null) {
                objValueOf = Integer.valueOf(mixInfo.mixType);
            } else {
                objValueOf = -1L;
            }
            pairArr[8] = TuplesKt.to("mix_type", objValueOf.toString());
            HashMap<? extends String, ? extends String> mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
            if (aweme != null && aweme.getFromAweme() != null) {
                mapHashMapOf.put("compilation_play_scene", "compilation_play_out");
                if (aweme == null || (((fromAweme2 = aweme.getFromAweme()) == null || (authorUid2 = fromAweme2.getAuthorUid()) == null) && (authorUid2 = aweme.getAuthorUid()) == null)) {
                    authorUid2 = "";
                }
                mapHashMapOf.put("feed_author_id", authorUid2);
                if (aweme != null && (((fromAweme = aweme.getFromAweme()) != null && (aid3 = fromAweme.getAid()) != null) || (aid3 = aweme.getAid()) != null)) {
                    str2 = aid3;
                }
                mapHashMapOf.put("feed_group_id", str2);
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam(mapHashMapOf);
            MixEventExportExtensionKt.LIZ(eventMapBuilderNewBuilder, aweme, null, 2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("compilation_select_video_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.mix2btn.Mix2BtnMob", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.mix2btn.Mix2BtnMob", "mobCompilationSelectVideoClick", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam(mapHashMapOf);
            MixEventExportExtensionKt.LIZ(eventMapBuilderNewBuilder2, aweme, null, 2);
            C1697090u9g.LJIILJJIL(enterFrom, "selection_video_click", eventMapBuilderNewBuilder2.builder(), aweme, null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0200000_33.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mix1.recommend_mix2btn.v.RecommendMixListViewHolder$bind$1", "com_ss_android_ugc_aweme_mix_recommend_mix2btn_view_RecommendMixListViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        Aweme aweme;
        String aid;
        String str;
        QArchLiveData<Boolean> qArchLiveData;
        Boolean value;
        String str2;
        QArchLiveData<Boolean> qArchLiveData2;
        String simpleName = null;
        if (!NoDoubleClickUtils.LIZ((View) aCListenerS45S0200000_33.l0, 300L) && (aweme = ((DanmakuSwitchPresenter) aCListenerS45S0200000_33.l1).getAweme()) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            DanmakuSwitchPresenter danmakuSwitchPresenter = (DanmakuSwitchPresenter) aCListenerS45S0200000_33.l1;
            Map<String, String> mapLJFF = MLVideoCommonMobExtentionsKt.LJFF(danmakuSwitchPresenter.getAweme(), "homepage_mediumvideo");
            C1686390tsQ c1686390tsQ = (C1686390tsQ) danmakuSwitchPresenter.a.getValue();
            if (c1686390tsQ != null && (qArchLiveData = c1686390tsQ.c) != null && Intrinsics.areEqual(qArchLiveData.getValue(), Boolean.TRUE)) {
                C1686390tsQ c1686390tsQ2 = (C1686390tsQ) danmakuSwitchPresenter.a.getValue();
                if (c1686390tsQ2 != null && (qArchLiveData2 = c1686390tsQ2.d) != null) {
                    value = qArchLiveData2.getValue();
                } else {
                    value = null;
                }
                if (Intrinsics.areEqual(value, Boolean.TRUE)) {
                    str2 = "auto_switch_to_page";
                } else {
                    str2 = "switch_to_page";
                }
                linkedHashMap.put("small_window_enter_method", str2);
            }
            Object obj = ((LinkedHashMap) mapLJFF).get("is_medium_video_page");
            if (obj == null) {
                obj = "";
            }
            linkedHashMap.put("is_medium_video_page", obj);
            IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
            Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
            String strLIZIZ = PlayableCardDanmakuModuleKt.LIZIZ();
            Aweme aweme2 = ((DanmakuSwitchPresenter) aCListenerS45S0200000_33.l1).getAweme();
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            boolean zT = iDanmakuServiceLIZ.T(strLIZIZ, aid);
            IDanmakuService iDanmakuServiceLIZ2 = DanmakuService.LIZ();
            Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ2, "getService(...)");
            iDanmakuServiceLIZ2.X(aweme, PlayableCardDanmakuModuleKt.LIZIZ(), "homepage_mediumvideo", "mediumvideo_card", linkedHashMap, !zT, true);
            DanmakuSwitchPresenter danmakuSwitchPresenter2 = (DanmakuSwitchPresenter) aCListenerS45S0200000_33.l1;
            danmakuSwitchPresenter2.getClass();
            if (zT) {
                str = "弹幕已关闭";
            } else {
                str = "弹幕已开启";
            }
            Context context = danmakuSwitchPresenter2.getPageContext().getContext();
            if (context != null) {
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, str, null, null, 0, false, null, false, 252, null);
            }
            View rootView = danmakuSwitchPresenter2.getRootView();
            if (rootView != null) {
                rootView.setContentDescription(null);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0200000_33.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.new9.car.pla41.top5.playcontrol.dan.DanmakuSwitchPresenter$bindDanmakuSwitch$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_ml_video_channel_newarch_card_playablevideo_top_playcontrol_danmaku_DanmakuSwitchPresenter$bindDanmakuSwitch$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        String str;
        FeedParam feedParamLJJ;
        FragmentActivity fragmentActivityActivity;
        String eventType;
        FragmentActivity fragmentActivityActivity2;
        FeedParam feedParamLJJ2;
        String eventType2;
        FeedParam feedParamLJJ3;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS45S0200000_33.l0)) {
            EntertainmentButtonInfo entertainmentButtonInfoLJIIL = ((SeriesIaaWithStandByBottomActionDelegate) aCListenerS45S0200000_33.l1).LJIIL();
            if (entertainmentButtonInfoLJIIL == null || (str = entertainmentButtonInfoLJIIL.schema) == null) {
                str = "";
            }
            AbstractC1691150u06 abstractC1691150u06 = (AbstractC1691150u06) ((SeriesIaaWithStandByBottomActionDelegate) aCListenerS45S0200000_33.l1).LJIIL.getValue();
            TicketEntrance ticketEntrance = TicketEntrance.PAIDIAA_CONTENT_IAPBUTTON_CLICK;
            abstractC1691150u06.getClass();
            Intrinsics.checkNotNullParameter(ticketEntrance, "ticketEntrance");
            Lazy lazy = PaymentTeaPerformance.LIZ;
            Aweme aweme = abstractC1691150u06.b;
            VideoItemParams videoItemParams = abstractC1691150u06.c;
            if (videoItemParams != null) {
                feedParamLJJ = videoItemParams.LJJ();
            } else {
                feedParamLJJ = null;
            }
            String strLJI = PaymentTeaPerformance.LJI(ticketEntrance, aweme, feedParamLJJ, "ent_bill", null);
            QContext qContext = abstractC1691150u06.d;
            if (qContext != null) {
                fragmentActivityActivity = qContext.activity();
            } else {
                fragmentActivityActivity = null;
            }
            VideoItemParams videoItemParams2 = abstractC1691150u06.c;
            if (videoItemParams2 != null) {
                eventType = videoItemParams2.getEventType();
            } else {
                eventType = null;
            }
            String strLJIILJJIL = FeedPaymentTrackUtil.Companion.LJIILJJIL(fragmentActivityActivity, eventType, str, abstractC1691150u06.b, abstractC1691150u06.c, ticketEntrance, strLJI);
            QContext qContext2 = abstractC1691150u06.d;
            if (qContext2 != null) {
                fragmentActivityActivity2 = qContext2.activity();
            } else {
                fragmentActivityActivity2 = null;
            }
            C1694440u5P.LIZJ(fragmentActivityActivity2, strLJIILJJIL, null, new HashMap(), abstractC1691150u06.b, null, strLJI);
            AbstractC1691150u06 abstractC1691150u062 = (AbstractC1691150u06) ((SeriesIaaWithStandByBottomActionDelegate) aCListenerS45S0200000_33.l1).LJIIL.getValue();
            abstractC1691150u062.getClass();
            Aweme aweme2 = abstractC1691150u062.b;
            VideoItemParams videoItemParams3 = abstractC1691150u062.c;
            if (videoItemParams3 != null) {
                feedParamLJJ2 = videoItemParams3.LJJ();
            } else {
                feedParamLJJ2 = null;
            }
            C03O8 c03o8LJ = C1691380u0T.LJ(aweme2, feedParamLJJ2, ticketEntrance, "IAPBottomActionAbility");
            VideoItemParams videoItemParams4 = abstractC1691150u062.c;
            if (videoItemParams4 != null && (feedParamLJJ3 = videoItemParams4.LJJ()) != null) {
                eventType2 = feedParamLJJ3.getEventType();
            } else {
                eventType2 = null;
            }
            C1697090u9g.LJIILJJIL(eventType2, "ce_iapcontent_button_click", c03o8LJ.LIZIZ(), abstractC1691150u062.b, null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0200000_33.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.adc.bot23.newdelegate.SeriesIaaWithStandByBottomActionDelegate$onInitDoubleButton$lambda$14$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_payment_adcharge_bottomaction_newdelegate_SeriesIaaWithStandByBottomActionDelegate$onInitDoubleButton$lambda$14$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        String eventType;
        Object fromGroupId;
        FeedParam feedParamLJJ;
        String eventType2;
        String eventType3;
        String aid;
        MutableLiveData<String> mutableLiveData;
        String aid2;
        String eventType4;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS45S0200000_33.l0)) {
            C1691090u00 c1691090u00 = (C1691090u00) aCListenerS45S0200000_33.l1;
            Aweme aweme = c1691090u00.LIZLLL;
            if (aweme != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                VideoItemParams videoItemParams = c1691090u00.LJ;
                if (videoItemParams != null) {
                    eventType4 = videoItemParams.getEventType();
                } else {
                    eventType4 = null;
                }
                Map<String, String> mapLJII = C1697090u9g.LJII(eventType4, "lv_member_btn_show", null, c1691090u00.LIZLLL, null, Boolean.FALSE);
                if (mapLJII != null) {
                    linkedHashMap.putAll(mapLJII);
                }
                linkedHashMap.put("ce_paid_entrance", CePaidEntrance.TRY_BUTTON.getValue());
                QContext qContext = c1691090u00.LJFF;
                if (qContext != null) {
                    ILongVideoPlusService.LIZ.getClass();
                    ILongVideoPlusService.Companion.LIZ().LJJJIL(aweme, linkedHashMap, qContext, c1691090u00.LJ, Boolean.FALSE);
                }
            }
            C1691750u14 c1691750u14 = c1691090u00.LJIIJ;
            if (c1691750u14 != null && (mutableLiveData = c1691750u14.e) != null) {
                Aweme aweme2 = c1691090u00.LIZLLL;
                if (aweme2 != null) {
                    aid2 = aweme2.getAid();
                } else {
                    aid2 = null;
                }
                mutableLiveData.postValue(aid2);
            }
            MobTracker mobTracker = MobTracker.INSTANCE;
            VideoItemParams videoItemParams2 = c1691090u00.LJ;
            if (videoItemParams2 != null) {
                eventType = videoItemParams2.getEventType();
            } else {
                eventType = null;
            }
            Aweme aweme3 = c1691090u00.LIZLLL;
            mobTracker.getClass();
            Map mapLJII2 = MobTracker.LJII(aweme3, eventType, false);
            if (mapLJII2 == null || (fromGroupId = mapLJII2.get("from_group_id")) == null) {
                VideoItemParams videoItemParams3 = c1691090u00.LJ;
                if (videoItemParams3 != null && (feedParamLJJ = videoItemParams3.LJJ()) != null) {
                    fromGroupId = feedParamLJJ.getFromGroupId();
                } else {
                    fromGroupId = null;
                }
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("ce_button_name", CeButtonName.CHOOSE.getValue());
            String str = "";
            if (fromGroupId == null) {
                fromGroupId = "";
            }
            linkedHashMap2.put("from_group_id", fromGroupId);
            VideoItemParams videoItemParams4 = c1691090u00.LJ;
            if (videoItemParams4 != null) {
                eventType2 = videoItemParams4.getEventType();
            } else {
                eventType2 = null;
            }
            C1697090u9g.LJIILJJIL(eventType2, "ce_iaacontent_leftbutton_click", linkedHashMap2, c1691090u00.LIZLLL, null);
            Pair[] pairArr = new Pair[1];
            Aweme aweme4 = c1691090u00.LIZLLL;
            if (aweme4 != null && (aid = aweme4.getAid()) != null) {
                str = aid;
            }
            pairArr[0] = TuplesKt.to("ce_item_id", str);
            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            VideoItemParams videoItemParams5 = c1691090u00.LJ;
            if (videoItemParams5 != null) {
                eventType3 = videoItemParams5.getEventType();
            } else {
                eventType3 = null;
            }
            Map<? extends String, ? extends String> mapLJII3 = C1697090u9g.LJII(eventType3, "ce_iaacontent_leftbutton_click", null, c1691090u00.LIZLLL, null, Boolean.FALSE);
            if (mapLJII3 == null) {
                mapLJII3 = new LinkedHashMap<>();
            }
            mapMutableMapOf.putAll(mapLJII3);
            c1691090u00.LIZIZ.LIZJ(false, BtnUnitType.LEFT_OF_DOUBLE, mapMutableMapOf);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0200000_33.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.adc.bot23.newdelegate.LVideoVipBottomActionDelegate$onInitDoubleButton$lambda$8$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_payment_adcharge_bottomaction_newdelegate_LVideoVipBottomActionDelegate$onInitDoubleButton$lambda$8$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$18(Y.ACListenerS45S0200000_33 r14, android.view.View r15) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS45S0200000_33.LIZ$18(Y.ACListenerS45S0200000_33, android.view.View):void");
    }

    public static void LIZ$19(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        FeedParam feedParamLJJ;
        MutableLiveData<AdsPaymentCardStatus> mutableLiveData;
        String previousPage;
        String fromGroupId;
        String value;
        FeedParam feedParamLJJ2;
        FeedParam feedParamLJJ3;
        FeedParam feedParamLJJ4;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS45S0200000_33.l0)) {
            ALog.i("FeedAdsPaymentCardPresenterV2", "点击关闭，隐藏付费卡片");
            FeedAdsPaymentCardPresenterV2 feedAdsPaymentCardPresenterV2 = (FeedAdsPaymentCardPresenterV2) aCListenerS45S0200000_33.l1;
            boolean z = true;
            feedAdsPaymentCardPresenterV2.f11535Y = true;
            if (C1693080u3D.LJIILJJIL(feedAdsPaymentCardPresenterV2.h)) {
                Aweme aweme = feedAdsPaymentCardPresenterV2.h;
                VideoItemParams videoItemParams = feedAdsPaymentCardPresenterV2.g;
                if (videoItemParams != null) {
                    feedParamLJJ4 = videoItemParams.LJJ();
                } else {
                    feedParamLJJ4 = null;
                }
                CeButtonStatus ceButtonStatus = CeButtonStatus.EMPHASIZE;
                CeWatchStatus ceWatchStatusLJJLIIIJJI = feedAdsPaymentCardPresenterV2.LJJLIIIJJI();
                List<EntertainmentButtonInfo> listLJJL = feedAdsPaymentCardPresenterV2.LJJL();
                if (listLJJL == null || listLJJL.size() != 2) {
                    z = false;
                }
                C1697090u9g.LJIILJJIL(feedAdsPaymentCardPresenterV2.i, "ce_playahead_button_close", C1691380u0T.LJIIIIZZ(aweme, feedParamLJJ4, false, new C1691350u0Q(ceButtonStatus, ceWatchStatusLJJLIIIJJI, CePaidEntrance.BLOCK_BUTTON, z), "FeedAdsPaymentCardPresenterV2", null, 32).LIZIZ(), feedAdsPaymentCardPresenterV2.h, null);
            } else {
                Aweme aweme2 = feedAdsPaymentCardPresenterV2.h;
                VideoItemParams videoItemParams2 = feedAdsPaymentCardPresenterV2.g;
                if (videoItemParams2 != null) {
                    feedParamLJJ = videoItemParams2.LJJ();
                } else {
                    feedParamLJJ = null;
                }
                CeButtonStatus ceButtonStatus2 = CeButtonStatus.EMPHASIZE;
                CeWatchStatus ceWatchStatusLJJLIIIJJI2 = feedAdsPaymentCardPresenterV2.LJJLIIIJJI();
                List<EntertainmentButtonInfo> listLJJL2 = feedAdsPaymentCardPresenterV2.LJJL();
                if (listLJJL2 == null || listLJJL2.size() != 2) {
                    z = false;
                }
                C1697090u9g.LJIILJJIL(feedAdsPaymentCardPresenterV2.g.getEventType(), "ce_iaacontent_button_close", C1691380u0T.LIZLLL(aweme2, feedParamLJJ, false, new C1691350u0Q(ceButtonStatus2, ceWatchStatusLJJLIIIJJI2, CePaidEntrance.BLOCK_BUTTON, z), "FeedAdsPaymentCardPresenterV2", null, 32).LIZIZ(), feedAdsPaymentCardPresenterV2.h, null);
            }
            FeedAdsPaymentCardPresenterV2 feedAdsPaymentCardPresenterV22 = (FeedAdsPaymentCardPresenterV2) aCListenerS45S0200000_33.l1;
            if (feedAdsPaymentCardPresenterV22.V0) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam(C1692950u30.LIZ(feedAdsPaymentCardPresenterV22.h, null));
                eventMapBuilderNewBuilder.appendParam("area", "lock_card");
                eventMapBuilderNewBuilder.appendParam("enter_from", feedAdsPaymentCardPresenterV22.i);
                VideoItemParams videoItemParams3 = feedAdsPaymentCardPresenterV22.g;
                if (videoItemParams3 != null && (feedParamLJJ3 = videoItemParams3.LJJ()) != null) {
                    previousPage = feedParamLJJ3.getPreviousPage();
                } else {
                    previousPage = null;
                }
                eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
                VideoItemParams videoItemParams4 = feedAdsPaymentCardPresenterV22.g;
                if (videoItemParams4 != null && (feedParamLJJ2 = videoItemParams4.LJJ()) != null) {
                    fromGroupId = feedParamLJJ2.getFromGroupId();
                } else {
                    fromGroupId = null;
                }
                eventMapBuilderNewBuilder.appendParam("from_group_id", fromGroupId);
                if (!C1692470u2E.LJI(feedAdsPaymentCardPresenterV22.h) && !C1690800tzX.LIZJ(feedAdsPaymentCardPresenterV22.h)) {
                    if (feedAdsPaymentCardPresenterV22.Z) {
                        value = CeWatchStatus.TRY.getValue();
                    } else {
                        value = CeWatchStatus.TRY_END.getValue();
                    }
                } else {
                    value = CeWatchStatus.NO_TRY.getValue();
                }
                eventMapBuilderNewBuilder.appendParam("ce_watch_status", value);
                eventMapBuilderNewBuilder.appendParam("ce_button_status", CeButtonStatus.EMPHASIZE.getValue());
                eventMapBuilderNewBuilder.appendParam("is_landscape_status", "0");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("inc_playlet_video_close", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.payment.qpresenter.ads.FeedAdsPaymentCardPresenterV2", "com.ss.android.ugc.aweme.payment.qpresenter.ads.FeedAdsPaymentCardPresenterV2", "mobCardCloseGoldTaskEvent", "()V", "0");
            }
            FeedAdsPaymentCardPresenterV2 feedAdsPaymentCardPresenterV23 = (FeedAdsPaymentCardPresenterV2) aCListenerS45S0200000_33.l1;
            feedAdsPaymentCardPresenterV23.H0 = false;
            feedAdsPaymentCardPresenterV23.LJJLI();
            C1691750u14 c1691750u14LJJLIIIJ = ((FeedAdsPaymentCardPresenterV2) aCListenerS45S0200000_33.l1).LJJLIIIJ();
            if (c1691750u14LJJLIIIJ != null && (mutableLiveData = c1691750u14LJJLIIIJ.a) != null) {
                mutableLiveData.postValue(AdsPaymentCardStatus.CLOSE);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0200000_33.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.qp.ads8.FeedAdsPaymentCardPresenterV2$setViewsState$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_payment_qpresenter_ads_FeedAdsPaymentCardPresenterV2$setViewsState$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        FeedParam feedParamLJJ;
        FeedParam feedParamLJJ2;
        String str;
        String str2;
        EntertainmentButtonInfo entertainmentButtonInfo;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS45S0200000_33.l0)) {
            FeedAdsPaymentCardPresenterV2 feedAdsPaymentCardPresenterV2 = (FeedAdsPaymentCardPresenterV2) aCListenerS45S0200000_33.l1;
            Aweme aweme = feedAdsPaymentCardPresenterV2.h;
            boolean z = false;
            if (aweme != null) {
                VideoItemParams videoItemParams = feedAdsPaymentCardPresenterV2.g;
                if (videoItemParams != null) {
                    feedParamLJJ2 = videoItemParams.LJJ();
                } else {
                    feedParamLJJ2 = null;
                }
                Map<String, String> mapLIZIZ = C1691380u0T.LIZ(aweme, feedParamLJJ2, CeButtonClickType.CLICK, new C1691350u0Q(CeButtonStatus.EMPHASIZE, feedAdsPaymentCardPresenterV2.LJJLIIIJJI(), CePaidEntrance.BLOCK_BUTTON, false), "FeedAdsPaymentCardPresenterV2").LIZIZ();
                List<EntertainmentButtonInfo> listLJJL = feedAdsPaymentCardPresenterV2.LJJL();
                if (listLJJL != null && (entertainmentButtonInfo = (EntertainmentButtonInfo) CollectionsKt___CollectionsKt.firstOrNull((List) listLJJL)) != null) {
                    str = entertainmentButtonInfo.richText;
                } else {
                    str = null;
                }
                if (!TextUtils.isEmpty(str) && TextUtils.equals(feedAdsPaymentCardPresenterV2.i, "playlet") && !C1690090tyO.LIZ) {
                    str2 = "series_aweme_block_button";
                } else {
                    str2 = "";
                }
                mapLIZIZ.put("from_entry", str2);
                InterfaceC1685090tqK interfaceC1685090tqKLJJJZ = feedAdsPaymentCardPresenterV2.LJJJZ();
                if (interfaceC1685090tqKLJJJZ != null) {
                    interfaceC1685090tqKLJJJZ.LJJIII(mapLIZIZ, Boolean.TRUE, false, AFLambdaS391S0000000_33.get$arr$(215));
                }
            }
            FeedAdsPaymentCardPresenterV2 feedAdsPaymentCardPresenterV22 = (FeedAdsPaymentCardPresenterV2) aCListenerS45S0200000_33.l1;
            if (!feedAdsPaymentCardPresenterV22.LJLILLLLZI()) {
                Aweme aweme2 = feedAdsPaymentCardPresenterV22.h;
                VideoItemParams videoItemParams2 = feedAdsPaymentCardPresenterV22.g;
                if (videoItemParams2 != null) {
                    feedParamLJJ = videoItemParams2.LJJ();
                } else {
                    feedParamLJJ = null;
                }
                CeButtonClickType ceButtonClickType = CeButtonClickType.CLICK;
                CeButtonStatus ceButtonStatus = CeButtonStatus.EMPHASIZE;
                CeWatchStatus ceWatchStatusLJJLIIIJJI = feedAdsPaymentCardPresenterV22.LJJLIIIJJI();
                List<EntertainmentButtonInfo> listLJJL2 = feedAdsPaymentCardPresenterV22.LJJL();
                if (listLJJL2 != null && listLJJL2.size() == 2) {
                    z = true;
                }
                C1697090u9g.LJIILJJIL(feedAdsPaymentCardPresenterV22.i, "ce_iaacontent_button_click", C1691380u0T.LIZIZ(64, aweme2, feedParamLJJ, ceButtonClickType, new C1691350u0Q(ceButtonStatus, ceWatchStatusLJJLIIIJJI, CePaidEntrance.BLOCK_BUTTON, z), null, "FeedAdsPaymentCardPresenterV2", false).LIZIZ(), feedAdsPaymentCardPresenterV22.h, null);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0200000_33.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.qp.ads8.FeedAdsPaymentCardPresenterV2$setViewsState$lambda$23$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_payment_qpresenter_ads_FeedAdsPaymentCardPresenterV2$setViewsState$lambda$23$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        String simpleName;
        MutableLiveData<AdsPaymentCardStatus> mutableLiveData;
        Float fValueOf;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS45S0200000_33.l0)) {
            ((FeedLVideoAdsPaymentCardPresenter) aCListenerS45S0200000_33.l1).LJJJJLI("点击关闭，隐藏付费卡片");
            FeedLVideoAdsPaymentCardPresenter feedLVideoAdsPaymentCardPresenter = (FeedLVideoAdsPaymentCardPresenter) aCListenerS45S0200000_33.l1;
            feedLVideoAdsPaymentCardPresenter.L = true;
            Map<String, String> mapLJJJLL = feedLVideoAdsPaymentCardPresenter.LJJJLL();
            InterfaceC1685090tqK interfaceC1685090tqKLJJJJZ = feedLVideoAdsPaymentCardPresenter.LJJJJZ();
            if (interfaceC1685090tqKLJJJJZ != null) {
                String mEventType = feedLVideoAdsPaymentCardPresenter.i;
                Intrinsics.checkNotNullExpressionValue(mEventType, "mEventType");
                interfaceC1685090tqKLJJJJZ.LJIJ(mEventType, "ce_iaacontent_button_close", mapLJJJLL);
            }
            final FeedLVideoAdsPaymentCardPresenter feedLVideoAdsPaymentCardPresenter2 = (FeedLVideoAdsPaymentCardPresenter) aCListenerS45S0200000_33.l1;
            if (feedLVideoAdsPaymentCardPresenter2.F != null && feedLVideoAdsPaymentCardPresenter2.E != null && feedLVideoAdsPaymentCardPresenter2.G != null) {
                feedLVideoAdsPaymentCardPresenter2.f11542O = false;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("doHideAnimation-> leftRootView.translationY=");
                sb.append(feedLVideoAdsPaymentCardPresenter2.E.getTranslationY());
                sb.append(", rootView.translationY=");
                View view2 = feedLVideoAdsPaymentCardPresenter2.G;
                if (view2 != null) {
                    fValueOf = Float.valueOf(view2.getTranslationY());
                } else {
                    fValueOf = null;
                }
                sb.append(fValueOf);
                sb.append(", paymentTagView.translationY=");
                sb.append(feedLVideoAdsPaymentCardPresenter2.F.getTranslationY());
                feedLVideoAdsPaymentCardPresenter2.LJJJJLI(StringBuilderCache.release(sb));
                InterpolatorC1218690hi4 interpolatorC1218690hi4 = new InterpolatorC1218690hi4(0.46f, 0.0f, 0.18f, 1.0f);
                View view3 = feedLVideoAdsPaymentCardPresenter2.F;
                Intrinsics.checkNotNull(view3);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view3, "translationY", C1102804Cx.LIZIZ(feedLVideoAdsPaymentCardPresenter2.getView().getContext(), 20), 0.0f);
                objectAnimatorOfFloat.setDuration(300L);
                objectAnimatorOfFloat.setInterpolator(interpolatorC1218690hi4);
                View view4 = feedLVideoAdsPaymentCardPresenter2.F;
                Intrinsics.checkNotNull(view4);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view4, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat2.setDuration(300L);
                objectAnimatorOfFloat2.setInterpolator(interpolatorC1218690hi4);
                View view5 = feedLVideoAdsPaymentCardPresenter2.E;
                Intrinsics.checkNotNull(view5);
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view5, "translationY", C1102804Cx.LIZIZ(feedLVideoAdsPaymentCardPresenter2.getView().getContext(), 20), 0.0f);
                objectAnimatorOfFloat3.setDuration(300L);
                objectAnimatorOfFloat3.setInterpolator(interpolatorC1218690hi4);
                View view6 = feedLVideoAdsPaymentCardPresenter2.E;
                Intrinsics.checkNotNull(view6);
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view6, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat4.setDuration(300L);
                objectAnimatorOfFloat4.setInterpolator(interpolatorC1218690hi4);
                View view7 = feedLVideoAdsPaymentCardPresenter2.G;
                Intrinsics.checkNotNull(view7);
                ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view7, "translationY", 0.0f, C1102804Cx.LIZIZ(feedLVideoAdsPaymentCardPresenter2.getView().getContext(), 30));
                objectAnimatorOfFloat5.setDuration(300L);
                objectAnimatorOfFloat5.setInterpolator(interpolatorC1218690hi4);
                View view8 = feedLVideoAdsPaymentCardPresenter2.G;
                Intrinsics.checkNotNull(view8);
                ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view8, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat6.setDuration(300L);
                objectAnimatorOfFloat6.setInterpolator(interpolatorC1218690hi4);
                final AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4);
                TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0ty8
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        final FeedLVideoAdsPaymentCardPresenter feedLVideoAdsPaymentCardPresenter3 = feedLVideoAdsPaymentCardPresenter2;
                        new AnimatorListenerAdapter() { // from class: X.0ty5
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Float fValueOf2;
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                super.onAnimationEnd(animation);
                                FeedLVideoAdsPaymentCardPresenter feedLVideoAdsPaymentCardPresenter4 = feedLVideoAdsPaymentCardPresenter3;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("doHideAnimation onAnimationEnd1-> leftRootView.translationY=");
                                sb2.append(feedLVideoAdsPaymentCardPresenter3.E.getTranslationY());
                                sb2.append(", rootView.translationY=");
                                View view9 = feedLVideoAdsPaymentCardPresenter3.G;
                                Float fValueOf3 = null;
                                if (view9 != null) {
                                    fValueOf2 = Float.valueOf(view9.getTranslationY());
                                } else {
                                    fValueOf2 = null;
                                }
                                sb2.append(fValueOf2);
                                sb2.append(", paymentTagView.translationY=");
                                sb2.append(feedLVideoAdsPaymentCardPresenter3.F.getTranslationY());
                                feedLVideoAdsPaymentCardPresenter4.LJJJJLI(StringBuilderCache.release(sb2));
                                feedLVideoAdsPaymentCardPresenter3.LJJL();
                                feedLVideoAdsPaymentCardPresenter3.LJJJZ();
                                FeedLVideoAdsPaymentCardPresenter feedLVideoAdsPaymentCardPresenter5 = feedLVideoAdsPaymentCardPresenter3;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("doHideAnimation onAnimationEnd2-> leftRootView.translationY=");
                                sb3.append(feedLVideoAdsPaymentCardPresenter3.E.getTranslationY());
                                sb3.append(", rootView.translationY=");
                                View view10 = feedLVideoAdsPaymentCardPresenter3.G;
                                if (view10 != null) {
                                    fValueOf3 = Float.valueOf(view10.getTranslationY());
                                }
                                sb3.append(fValueOf3);
                                sb3.append(", paymentTagView.translationY=");
                                sb3.append(feedLVideoAdsPaymentCardPresenter3.F.getTranslationY());
                                feedLVideoAdsPaymentCardPresenter5.LJJJJLI(StringBuilderCache.release(sb3));
                            }
                        };
                    }
                });
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.play(objectAnimatorOfFloat5).with(objectAnimatorOfFloat6);
                TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.0ty6
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationEnd(animation);
                        View view9 = feedLVideoAdsPaymentCardPresenter2.G;
                        if (view9 != null) {
                            ViewExtensionsKt.makeGone(view9);
                        }
                        ViewExtensionsKt.LJIIIIZZ(feedLVideoAdsPaymentCardPresenter2.E);
                        feedLVideoAdsPaymentCardPresenter2.E.setTranslationY(C1102804Cx.LIZIZ(r0.getView().getContext(), 20));
                        ViewExtensionsKt.LJIIIIZZ(feedLVideoAdsPaymentCardPresenter2.F);
                        feedLVideoAdsPaymentCardPresenter2.F.setTranslationY(-C1102804Cx.LIZIZ(r0.getView().getContext(), 20));
                        animatorSet.start();
                    }
                });
                animatorSet2.start();
            }
            C1691750u14 c1691750u14 = (C1691750u14) ((FeedLVideoAdsPaymentCardPresenter) aCListenerS45S0200000_33.l1).N.getValue();
            if (c1691750u14 != null && (mutableLiveData = c1691750u14.a) != null) {
                mutableLiveData.postValue(AdsPaymentCardStatus.CLOSE);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS45S0200000_33.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.qp.lvi4.FeedLVideoAdsPaymentCardPresenter$setViewsState$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_payment_qpresenter_lVideoAds_FeedLVideoAdsPaymentCardPresenter$setViewsState$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$25(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        String simpleName;
        EntertainmentProductStruct entertainmentProductStruct;
        String str;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS45S0200000_33.l0)) {
            String strLJJLIIIJ = ((IAPRePurchaseBtnPresenter) aCListenerS45S0200000_33.l1).LJJLIIIJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("repurchasePaymentMore onClick ,statue = ");
            sb.append(((IAPRePurchaseBtnPresenter) aCListenerS45S0200000_33.l1).x.name());
            ALog.i(strLJJLIIIJ, StringBuilderCache.release(sb));
            IAPRePurchaseBtnPresenter iAPRePurchaseBtnPresenter = (IAPRePurchaseBtnPresenter) aCListenerS45S0200000_33.l1;
            Aweme awemeLJJIJLIJ = iAPRePurchaseBtnPresenter.LJJIJLIJ();
            if (awemeLJJIJLIJ != null && (entertainmentProductStruct = awemeLJJIJLIJ.entertainmentProductInfo) != null && (str = entertainmentProductStruct.buySchema) != null) {
                ALog.i(iAPRePurchaseBtnPresenter.LJJLIIIJ(), "doOnPaymentMoreClick btn");
                Lazy lazy = PaymentTeaPerformance.LIZ;
                TicketEntrance ticketEntrance = TicketEntrance.TRYEND_CHOOSEBLOCK;
                C1694440u5P.LIZJ(iAPRePurchaseBtnPresenter.getQContext().activity(), str, iAPRePurchaseBtnPresenter.LJJJLIIL(ticketEntrance, false), iAPRePurchaseBtnPresenter.LJJJJZ(), iAPRePurchaseBtnPresenter.LJJIJLIJ(), null, PaymentTeaPerformance.LJI(ticketEntrance, iAPRePurchaseBtnPresenter.LJJIJLIJ(), iAPRePurchaseBtnPresenter.LJJIZ().LJJ(), "ent_bill", null));
            }
            IAPRePurchaseBtnPresenter iAPRePurchaseBtnPresenter2 = (IAPRePurchaseBtnPresenter) aCListenerS45S0200000_33.l1;
            String str2 = iAPRePurchaseBtnPresenter2.h;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
            iAPRePurchaseBtnPresenter2.LJJJJLI(eventMapBuilderNewBuilder);
            eventMapBuilderNewBuilder.appendParam("button_type", iAPRePurchaseBtnPresenter2.D);
            eventMapBuilderNewBuilder.appendParam("ce_button_name", "other_choice");
            eventMapBuilderNewBuilder.appendParam("is_balance_sufficient", 0);
            C1697090u9g.LJIILJJIL(str2, "buy_complete_content_click", eventMapBuilderNewBuilder.builder(), iAPRePurchaseBtnPresenter2.LJJIJLIJ(), null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS45S0200000_33.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.rep17.bot.IAPRePurchaseBtnPresenter$setViewsState$1$invoke$lambda$3$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_payment_repurchase_bottom_IAPRePurchaseBtnPresenter$setViewsState$1$invoke$lambda$3$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$27(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        DoubleColumnActivity doubleColumnActivity;
        String str;
        DoubleColumnActivity doubleColumnActivity2;
        C1679840thr c1679840thr = ((C14CP) aCListenerS45S0200000_33.l0).g;
        if (c1679840thr != null) {
            LottieAnimationView lottieAnimationView = c1679840thr.i;
            if (lottieAnimationView != null) {
                lottieAnimationView.cancelAnimation();
            }
            View view2 = c1679840thr.h;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        }
        Aweme aweme = (Aweme) aCListenerS45S0200000_33.l1;
        C1679860tht.LIZJ = aweme;
        ((C14CP) aCListenerS45S0200000_33.l0).LLLLJI(aweme);
        AbstractC1672280tVf abstractC1672280tVfLIZ = C1672260tVd.LIZ(((C14CP) aCListenerS45S0200000_33.l0).c.LIZLLL);
        if (abstractC1672280tVfLIZ != null) {
            abstractC1672280tVfLIZ.LIZIZ();
        }
        Aweme aweme2 = (Aweme) aCListenerS45S0200000_33.l1;
        String simpleName = null;
        if (aweme2 != null) {
            C14CP c14cp = (C14CP) aCListenerS45S0200000_33.l0;
            Room roomLIZ = AwemeUtilsKt.LIZ(aweme2);
            if (roomLIZ != null) {
                Bundle bundle = new Bundle();
                C927110a7m.LIZ(aweme2, roomLIZ, bundle, !Intrinsics.areEqual(c14cp.c.LIZLLL, "homepage_hot") ? 1 : 0);
                C923160a1P c923160a1P = new C923160a1P(UGFileUtilsKt.getContext(), aweme2);
                Activity activity = c14cp.c.LIZ;
                if ((activity instanceof DoubleColumnActivity) && (doubleColumnActivity2 = (DoubleColumnActivity) activity) != null) {
                    str = doubleColumnActivity2.c;
                } else {
                    str = null;
                }
                AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
                abstractC922680a0d.LJ = str;
                abstractC922680a0d.LJFF = "live_cover_global";
                abstractC922680a0d.LJII = bundle;
                LiveOuterService.LLLLLLIL().LJJLIL();
                C620150ODy.LIZ.LIZJ(c923160a1P);
            }
        }
        C14CP c14cp2 = (C14CP) aCListenerS45S0200000_33.l0;
        Activity activity2 = c14cp2.c.LIZ;
        if ((activity2 instanceof DoubleColumnActivity) && (doubleColumnActivity = (DoubleColumnActivity) activity2) != null) {
            c14cp2.LLLLL((Aweme) aCListenerS45S0200000_33.l1);
            doubleColumnActivity.Y3(5);
            doubleColumnActivity.finish();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0200000_33.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.double_column.ada.BaseDoubleColumnAdapter$onBindLiveCard$2", "com_ss_android_ugc_aweme_feed_double_column_adapter_BaseDoubleColumnAdapter$onBindLiveCard$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        String aid;
        InterfaceC1685090tqK interfaceC1685090tqK;
        String eventType;
        Aweme aweme;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS45S0200000_33.l0)) {
            LandscapeActivityVM landscapeActivityVMLLJZ = ((LandscapeLVideoAdsPaymentBlockPresenter) aCListenerS45S0200000_33.l1).LLJZ();
            LandscapeFeedItem landscapeFeedItem = ((LandscapeLVideoAdsPaymentBlockPresenter) aCListenerS45S0200000_33.l1).w;
            if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            landscapeActivityVMLLJZ.I = aid;
            Map<String, String> mapLLLIILIL = ((LandscapeLVideoAdsPaymentBlockPresenter) aCListenerS45S0200000_33.l1).LLLIILIL();
            mapLLLIILIL.put("click_type", "click");
            mapLLLIILIL.put("is_landscape_status", ProfileManager.VERSION);
            ((LandscapeLVideoAdsPaymentBlockPresenter) aCListenerS45S0200000_33.l1).LLJZ().f11114J = new HashMap<>(mapLLLIILIL);
            LandscapeActivityVM landscapeActivityVMLLLIL = ((LandscapeLVideoAdsPaymentBlockPresenter) aCListenerS45S0200000_33.l1).LLLIL();
            LandscapeClickPaymentReturnFeedData landscapeClickPaymentReturnFeedData = new LandscapeClickPaymentReturnFeedData();
            landscapeClickPaymentReturnFeedData.setLandscapeClickLVideoAdsUnlockReturnFeed(true);
            landscapeClickPaymentReturnFeedData.setLandscapeEnterFrom(((LandscapeLVideoAdsPaymentBlockPresenter) aCListenerS45S0200000_33.l1).LLLIL().g1);
            landscapeClickPaymentReturnFeedData.setLandscapePreviousPage(((LandscapeLVideoAdsPaymentBlockPresenter) aCListenerS45S0200000_33.l1).LLLIL().p1);
            landscapeClickPaymentReturnFeedData.setLandscapeFromGroupId(((LandscapeLVideoAdsPaymentBlockPresenter) aCListenerS45S0200000_33.l1).LLLIL().L);
            landscapeClickPaymentReturnFeedData.setMobMap(mapLLLIILIL);
            landscapeActivityVMLLLIL.K = landscapeClickPaymentReturnFeedData;
            LandscapeLVideoAdsPaymentBlockPresenter landscapeLVideoAdsPaymentBlockPresenter = (LandscapeLVideoAdsPaymentBlockPresenter) aCListenerS45S0200000_33.l1;
            LandscapeFeedItem landscapeFeedItem2 = landscapeLVideoAdsPaymentBlockPresenter.w;
            if (landscapeFeedItem2 != null && landscapeFeedItem2.getAweme() != null && (interfaceC1685090tqK = landscapeLVideoAdsPaymentBlockPresenter.B) != null) {
                LandscapeFeedItem landscapeFeedItem3 = landscapeLVideoAdsPaymentBlockPresenter.w;
                if (landscapeFeedItem3 == null || (eventType = landscapeFeedItem3.getEventType()) == null) {
                    eventType = "";
                }
                interfaceC1685090tqK.LJIJ(eventType, "ce_iaacontent_button_click", mapLLLIILIL);
            }
            FragmentActivity activity = ((LandscapeLVideoAdsPaymentBlockPresenter) aCListenerS45S0200000_33.l1).getFragment().getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0200000_33.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.hom.pre.fra.lvideoIaa.LandscapeLVideoAdsPaymentBlockPresenter$init$lambda$4$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_longervideo_landscape_home_presenter_fragment_lvideoIaa_LandscapeLVideoAdsPaymentBlockPresenter$init$lambda$4$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        String aid;
        CePaidEntrance cePaidEntrance;
        String eventType;
        Aweme aweme;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS45S0200000_33.l0)) {
            LandscapeActivityVM landscapeActivityVMLLJZ = ((LandscapeLVideoAdsPaymentTipPresenter) aCListenerS45S0200000_33.l1).LLJZ();
            LandscapeFeedItem landscapeFeedItem = ((LandscapeLVideoAdsPaymentTipPresenter) aCListenerS45S0200000_33.l1).u;
            if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            landscapeActivityVMLLJZ.I = aid;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("is_double_list", "0");
            linkedHashMap.put("click_type", "click");
            linkedHashMap.put("ce_button_status", CeButtonStatus.NONE.getValue());
            if (((LandscapeLVideoAdsPaymentTipPresenter) aCListenerS45S0200000_33.l1).A) {
                cePaidEntrance = CePaidEntrance.AGAIN_TEXT_ENTRAY;
            } else {
                cePaidEntrance = CePaidEntrance.TEXT_ENTRAY;
            }
            linkedHashMap.put("ce_paid_entrance", cePaidEntrance.getValue());
            linkedHashMap.put("is_landscape_status", ProfileManager.VERSION);
            ((LandscapeLVideoAdsPaymentTipPresenter) aCListenerS45S0200000_33.l1).LLJZ().f11114J = new HashMap<>(linkedHashMap);
            LandscapeActivityVM landscapeActivityVM = (LandscapeActivityVM) ((LandscapeLVideoAdsPaymentTipPresenter) aCListenerS45S0200000_33.l1).y.getValue();
            LandscapeClickPaymentReturnFeedData landscapeClickPaymentReturnFeedData = new LandscapeClickPaymentReturnFeedData();
            landscapeClickPaymentReturnFeedData.setLandscapeClickLVideoAdsUnlockReturnFeed(true);
            landscapeClickPaymentReturnFeedData.setLandscapeEnterFrom(((LandscapeActivityVM) ((LandscapeLVideoAdsPaymentTipPresenter) aCListenerS45S0200000_33.l1).y.getValue()).g1);
            landscapeClickPaymentReturnFeedData.setLandscapePreviousPage(((LandscapeActivityVM) ((LandscapeLVideoAdsPaymentTipPresenter) aCListenerS45S0200000_33.l1).y.getValue()).p1);
            landscapeClickPaymentReturnFeedData.setLandscapeFromGroupId(((LandscapeActivityVM) ((LandscapeLVideoAdsPaymentTipPresenter) aCListenerS45S0200000_33.l1).y.getValue()).L);
            landscapeClickPaymentReturnFeedData.setMobMap(linkedHashMap);
            landscapeActivityVM.K = landscapeClickPaymentReturnFeedData;
            LandscapeLVideoAdsPaymentTipPresenter landscapeLVideoAdsPaymentTipPresenter = (LandscapeLVideoAdsPaymentTipPresenter) aCListenerS45S0200000_33.l1;
            InterfaceC1685090tqK interfaceC1685090tqK = landscapeLVideoAdsPaymentTipPresenter.B;
            if (interfaceC1685090tqK != null) {
                LandscapeFeedItem landscapeFeedItem2 = landscapeLVideoAdsPaymentTipPresenter.u;
                if (landscapeFeedItem2 == null || (eventType = landscapeFeedItem2.getEventType()) == null) {
                    eventType = "";
                }
                interfaceC1685090tqK.LJIJ(eventType, "ce_iaacontent_button_click", linkedHashMap);
            }
            FragmentActivity activity = ((LandscapeLVideoAdsPaymentTipPresenter) aCListenerS45S0200000_33.l1).getFragment().getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0200000_33.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.hom.pre.fra.lvideoIaa.LandscapeLVideoAdsPaymentTipPresenter$initView$lambda$6$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_longervideo_landscape_home_presenter_fragment_lvideoIaa_LandscapeLVideoAdsPaymentTipPresenter$initView$lambda$6$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS45S0200000_33 aCListenerS45S0200000_33, View view) {
        MixStruct mixInfo;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS45S0200000_33.l0)) {
            Aweme aweme = ((AbsSplitMixBottomPresenter) aCListenerS45S0200000_33.l1).W().getAweme();
            if (aweme != null) {
                mixInfo = aweme.getMixInfo();
            } else {
                mixInfo = null;
            }
            MixStruct value = ((AbsSplitMixBottomPresenter) aCListenerS45S0200000_33.l1).V().g.getValue();
            if (value == null) {
                if (mixInfo != null) {
                }
            } else {
                mixInfo = value;
            }
            AbsSplitMixBottomPresenter absSplitMixBottomPresenter = (AbsSplitMixBottomPresenter) aCListenerS45S0200000_33.l1;
            List<LandscapeFeedItem> data = absSplitMixBottomPresenter.V().getData().getData();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = data.iterator();
            while (it.hasNext()) {
                Aweme aweme2 = ((LandscapeFeedItem) it.next()).getAweme();
                if (aweme2 != null) {
                    arrayList.add(aweme2);
                }
            }
            ShareService shareService = ShareProxyService.shareService();
            FragmentActivity fragmentActivityActivity = absSplitMixBottomPresenter.getQContext().activity();
            String str = absSplitMixBottomPresenter.U().g1;
            Bundle bundle = new Bundle();
            bundle.putString("previous_page", absSplitMixBottomPresenter.U().p1);
            bundle.putString("feed_group_id", absSplitMixBottomPresenter.U().P3);
            bundle.putString("feed_author_id", absSplitMixBottomPresenter.U().V3);
            bundle.putString("group_id", absSplitMixBottomPresenter.U().P3);
            bundle.putString("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(absSplitMixBottomPresenter.W().getAweme())));
            bundle.putString("mix_type", String.valueOf(mixInfo.mixType));
            bundle.putString("is_landscape_status", ProfileManager.VERSION);
            bundle.putInt("screen_orientation", 1);
            bundle.putBoolean("use_new_style_landscape_share_panel", true);
            if (absSplitMixBottomPresenter.U().b4 != null) {
                bundle.putString("compilation_play_scene", absSplitMixBottomPresenter.U().b4);
            }
            shareService.shareMix(fragmentActivityActivity, mixInfo, arrayList, str, bundle);
            ((AbsSplitMixBottomPresenter) aCListenerS45S0200000_33.l1).V().f.setValue(mixInfo);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0200000_33.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.spl15.pre.AbsSplitMixBottomPresenter$initShare$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_longervideo_landscape_split_presenter_AbsSplitMixBottomPresenter$initShare$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x025f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$24(Y.ACListenerS45S0200000_33 r28, android.view.View r29) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 711
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS45S0200000_33.LIZ$24(Y.ACListenerS45S0200000_33, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$5(Y.ACListenerS45S0200000_33 r8, android.view.View r9) {
        /*
            Method dump skipped, instructions count: 628
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS45S0200000_33.LIZ$5(Y.ACListenerS45S0200000_33, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$8(Y.ACListenerS45S0200000_33 r8, android.view.View r9) {
        /*
            Method dump skipped, instructions count: 605
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS45S0200000_33.LIZ$8(Y.ACListenerS45S0200000_33, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$4(Y.ACListenerS45S0200000_33 r19, android.view.View r20) {
        /*
            Method dump skipped, instructions count: 1054
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS45S0200000_33.LIZ$4(Y.ACListenerS45S0200000_33, android.view.View):void");
    }

    public ACListenerS45S0200000_33(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
