package Y;

import O.O;
import X.AbstractC803710VXy;
import X.C02R3;
import X.C0UNG;
import X.C0UZQ;
import X.C0UZR;
import X.C0UZS;
import X.C0V32;
import X.C0V34;
import X.C0VNG;
import X.C0VNK;
import X.C0VNL;
import X.C0VVV;
import X.C1027220cjF;
import X.C10W6;
import X.C1108620eqX;
import X.C1280830jKI;
import X.C1295080jhH;
import X.C1746720vRj;
import X.C19512111Fk;
import X.C1B9W;
import X.C2194908c4;
import X.C2361411HPc;
import X.C2397761Imx;
import X.C463930I1c;
import X.C5641021s;
import X.C793650Uy0;
import X.C803120VVr;
import X.C809130Vhs;
import X.C809930VjA;
import X.C812260Vmv;
import X.C812270Vmw;
import X.C815090VrU;
import X.C815100VrV;
import X.C818920Vxf;
import X.C821200W3f;
import X.C858660XfZ;
import X.RunnableC780560Uct;
import Y.ACallableS406S0100000_19;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.widget.TextView;
import androidx.collection.RenamedSimpleArrayMap;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.JsonUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.ies.ugc.statisticlogger.Irrelevant;
import com.bytedance.keva.Keva;
import com.bytedance.livesdk.impl.liveentrance.LiveEntranceConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.login.loginguide.induce.AwemeLoginGuideServiceImpl;
import com.ss.android.ugc.aweme.account.business.popview.forcelogin.ForceLoginTask;
import com.ss.android.ugc.aweme.account.business.subaccount.ChooseAccountActivity;
import com.ss.android.ugc.aweme.account.business.twostep.TwoStepAuthActivity;
import com.ss.android.ugc.aweme.account.business.twostep.TwoStepAuthListActivity;
import com.ss.android.ugc.aweme.account.business.twostep.fragments.TwoStepAuthFragment;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginConsumeSettings;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginSuccessThreadPart2Experiment;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.ui.theme.FetchThemeConfigTask;
import com.ss.android.ugc.aweme.account.utils.DeviceIdUtils$runAfterDeviceIdReady$1$dispose$1;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.app.tea.launch_log.SchemaEventReport$LHFT$runAfterDeviceIdReady$1$dispose$1;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.basic.experiment.PreDecodeConfig;
import com.ss.android.ugc.aweme.c2recommend.helper.C2HeaderSearchUtils;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorListService;
import com.ss.android.ugc.aweme.commercialize.utils.FollowModelHelper;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.config.TokenEnum;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageEERefactorExp;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenModeSpHelper;
import com.ss.android.ugc.aweme.contact.api.UploadContactsApi;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.StoryStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.utils.LeftBottomBarHelper;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomArticleAnchorPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeFlowMemberServiceImpl;
import com.ss.android.ugc.aweme.goldbooster.client_ai.DylitePendantOhrComponent;
import com.ss.android.ugc.aweme.hotspot.xtab.skylight.optimize.SkyLightCacheManager;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.ImStreamProcessor;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.StreamRepository;
import com.ss.android.ugc.aweme.im.sdk.chat.PlogMsgUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.lancet.ssretrofitchain.LogoutNode;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.login.depenimpl.LoginUtilsKt;
import com.ss.android.ugc.aweme.net.CommonApi;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.sdk.IWalletService;
import com.ss.android.ugc.aweme.sdk.WalletService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.setting.SettingManager;
import com.ss.android.ugc.aweme.setting.model.AwemeSettings;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.share.service.IShareUtilService;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.specact.legacy.FestivalRequestImpl;
import com.ss.android.ugc.aweme.specact.legacy.IFestivalRequest;
import com.ss.android.ugc.aweme.story.api.IStoryService;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.tt.miniapphost.AppbrandHostConstants;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class ACallableS406S0100000_19 implements Callable {
    public final int $t;
    public Object l0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            case 10:
                return call$10(this);
            case 11:
                return call$11(this);
            case 12:
                return call$12(this);
            case 13:
                return call$13(this);
            case 14:
                return call$14(this);
            case 15:
                return call$15(this);
            case 16:
                return call$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return call$17(this);
            case 18:
                return call$18(this);
            case 19:
                return call$19(this);
            case 20:
                return call$20(this);
            case 21:
                return call$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return call$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return call$23(this);
            case 24:
                return call$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return call$25(this);
            case 26:
                return call$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return call$27(this);
            case 28:
                return call$28(this);
            case 29:
                return call$29(this);
            case 30:
                return call$30(this);
            case 31:
                return call$31(this);
            case 32:
                return call$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return call$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return call$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return call$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return call$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return call$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return call$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return call$39(this);
            case 40:
                return call$40(this);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return call$41(this);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return call$42(this);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return call$43(this);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return call$44(this);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return call$45(this);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return call$46(this);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return call$47(this);
            case 48:
                return call$48(this);
            case 49:
                return call$49(this);
            case 50:
                return call$50(this);
            case 51:
                return call$51(this);
            case 52:
                return call$52(this);
            case 53:
                return call$53(this);
            case 54:
                return call$54(this);
            case 55:
                return call$55(this);
            case 56:
                return call$56(this);
            case 57:
                return call$57(this);
            case 58:
                return call$58(this);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return call$59(this);
            case 60:
                return call$60(this);
            default:
                return null;
        }
    }

    public static final Object call$14(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        return (StoryStruct) aCallableS406S0100000_19.l0;
    }

    public static final Object call$15(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        return (StoryStruct) aCallableS406S0100000_19.l0;
    }

    public static final Object call$12(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        ((AbstractC803710VXy) aCallableS406S0100000_19.l0).onekeyLoginService();
        return null;
    }

    public static final Object call$18(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        ((Runnable) aCallableS406S0100000_19.l0).run();
        return Unit.INSTANCE;
    }

    public static final Object call$19(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        ((Runnable) aCallableS406S0100000_19.l0).run();
        return Unit.INSTANCE;
    }

    public static final Object call$21(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        IKitViewService.DefaultImpls.destroy$default((IKitViewService) aCallableS406S0100000_19.l0, false, 1, null);
        return 0;
    }

    public static final Object call$22(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        IKitViewService.DefaultImpls.destroy$default((IKitViewService) aCallableS406S0100000_19.l0, false, 1, null);
        return 0;
    }

    public static final Object call$23(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        IKitViewService.DefaultImpls.destroy$default((IKitViewService) aCallableS406S0100000_19.l0, false, 1, null);
        return 0;
    }

    public static final Object call$25(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        ((Runnable) aCallableS406S0100000_19.l0).run();
        return Unit.INSTANCE;
    }

    public static final Object call$27(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        UploadContactsApi.UploadContactsService uploadContactsService = UploadContactsApi.LIZ;
        return UploadContactsApi.LIZ((C821200W3f) aCallableS406S0100000_19.l0);
    }

    public static final Object call$28(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        super/*X.0XvB*/.C3();
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        ((Runnable) aCallableS406S0100000_19.l0).run();
        return Unit.INSTANCE;
    }

    public static final Object call$35(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        ((Runnable) aCallableS406S0100000_19.l0).run();
        return Unit.INSTANCE;
    }

    public static final Object call$36(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        ((Runnable) aCallableS406S0100000_19.l0).run();
        return Unit.INSTANCE;
    }

    public static final Object call$41(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        ((Runnable) aCallableS406S0100000_19.l0).run();
        return Unit.INSTANCE;
    }

    public static final Object call$45(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        ((Runnable) aCallableS406S0100000_19.l0).run();
        return Unit.INSTANCE;
    }

    public static final Object call$46(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        ((Runnable) aCallableS406S0100000_19.l0).run();
        return Unit.INSTANCE;
    }

    public static final Object call$51(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        ((Runnable) aCallableS406S0100000_19.l0).run();
        return null;
    }

    public static final Object call$52(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        ((Runnable) aCallableS406S0100000_19.l0).run();
        return Unit.INSTANCE;
    }

    public static final Object call$53(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        Runnable runnable = (Runnable) aCallableS406S0100000_19.l0;
        if (runnable != null) {
            runnable.run();
            return null;
        }
        return null;
    }

    public static final Object call$54(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        Runnable runnable = (Runnable) aCallableS406S0100000_19.l0;
        if (runnable != null) {
            runnable.run();
            return null;
        }
        return null;
    }

    public static final Object call$58(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        FrescoHelper.LJIJJ(((LiveEntranceConfig) aCallableS406S0100000_19.l0).getLiveIconUrl(), null);
        return Unit.INSTANCE;
    }

    public static final Object call$59(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        Runnable runnable = ((RunnableC780560Uct) aCallableS406S0100000_19.l0).b;
        if (runnable != null) {
            runnable.run();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$60(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        ((Runnable) aCallableS406S0100000_19.l0).run();
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("first_feed_show_time_v3", (JSONObject) aCallableS406S0100000_19.l0, "com.ss.android.ugc.aweme.logger.ColdBootLogger", "com.ss.android.ugc.aweme.logger.ColdBootLogger", "lambda$report$1", "(Lorg/json/JSONObject;)Ljava/lang/Object;", ProfileManager.VERSION);
        return null;
    }

    public static final Object call$1(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        Handler handlerMain = QExecutor.INSTANCE.main();
        final C815090VrU c815090VrU = (C815090VrU) aCallableS406S0100000_19.l0;
        handlerMain.post(new Runnable() { // from class: X.0V3q
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view;
                InterfaceC818090VwK interfaceC818090VwK = c815090VrU.a;
                if (interfaceC818090VwK != null && (view = interfaceC818090VwK.getView()) != null && view.getVisibility() == 0) {
                    Handler handlerLIZIZ = QExecutor.INSTANCE.LIZIZ();
                    final C815090VrU c815090VrU2 = c815090VrU;
                    handlerLIZIZ.post(new Runnable() { // from class: X.0V3r
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Aweme aweme;
                            VideoItemParams videoItemParamsLIZ = C791350UuI.LIZ(c815090VrU2.c);
                            String eventType = null;
                            if (videoItemParamsLIZ != null) {
                                aweme = videoItemParamsLIZ.getAweme();
                            } else {
                                aweme = null;
                            }
                            VideoItemParams videoItemParamsLIZ2 = C791350UuI.LIZ(c815090VrU2.c);
                            if (videoItemParamsLIZ2 != null) {
                                eventType = videoItemParamsLIZ2.getEventType();
                            }
                            C815180Vrd.LIZIZ(aweme, eventType);
                        }
                    });
                }
            }
        });
        return null;
    }

    public static final Object call$16(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        CommonApi commonApi = C809130Vhs.LIZIZ;
        String str = C809130Vhs.LIZ;
        Api.LIZ(commonApi.doGet(str, (Map<String, String>) null, (List<Header>) aCallableS406S0100000_19.l0).execute().body(), str);
        return null;
    }

    public static final Object call$29(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        Handler handlerMain = QExecutor.INSTANCE.main();
        final FeedBottomArticleAnchorPresenter feedBottomArticleAnchorPresenter = (FeedBottomArticleAnchorPresenter) aCallableS406S0100000_19.l0;
        handlerMain.post(new Runnable() { // from class: X.0V3x
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View viewLJJIJIL = feedBottomArticleAnchorPresenter.getQuery().LJJIJIL();
                if (viewLJJIJIL != null && viewLJJIJIL.getVisibility() == 0) {
                    Handler handlerLIZIZ = QExecutor.INSTANCE.LIZIZ();
                    final FeedBottomArticleAnchorPresenter feedBottomArticleAnchorPresenter2 = feedBottomArticleAnchorPresenter;
                    handlerLIZIZ.post(new Runnable() { // from class: X.0V3w
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            FeedBottomArticleAnchorPresenter feedBottomArticleAnchorPresenter3 = feedBottomArticleAnchorPresenter2;
                            feedBottomArticleAnchorPresenter3.getClass();
                            Task.call(new ACallableS406S0100000_19(feedBottomArticleAnchorPresenter3, 33), MobClickHelper.getExecutorService());
                        }
                    });
                }
            }
        });
        return null;
    }

    public static final Object call$30(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        Handler handlerMain = QExecutor.INSTANCE.main();
        final FeedBottomBasePresenter feedBottomBasePresenter = (FeedBottomBasePresenter) aCallableS406S0100000_19.l0;
        handlerMain.post(new Runnable() { // from class: X.0Vrr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View viewLJJIJIL = feedBottomBasePresenter.getQuery().LJJIJIL();
                feedBottomBasePresenter.getClass();
                if (viewLJJIJIL != null) {
                    ViewGroup viewGroupLIZ = C2146908Mm.LIZ(viewLJJIJIL);
                    if (viewLJJIJIL != null && viewLJJIJIL.getVisibility() == 0) {
                        if (viewGroupLIZ == null || viewGroupLIZ.getVisibility() == 0) {
                            Handler handlerLIZIZ = QExecutor.INSTANCE.LIZIZ();
                            final FeedBottomBasePresenter feedBottomBasePresenter2 = feedBottomBasePresenter;
                            handlerLIZIZ.post(new Runnable() { // from class: X.0Vrs
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    feedBottomBasePresenter2.LJJL();
                                    feedBottomBasePresenter2.LJJLIIIJILLIZJL();
                                }
                            });
                        }
                    }
                }
            }
        });
        return null;
    }

    public static final Object call$31(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        Handler handlerMain = QExecutor.INSTANCE.main();
        final C2194908c4 c2194908c4 = (C2194908c4) aCallableS406S0100000_19.l0;
        handlerMain.post(new Runnable() { // from class: X.0V3u
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View viewLJJIJIL = c2194908c4.getQuery().LJJIJIL();
                if (viewLJJIJIL != null && viewLJJIJIL.getVisibility() == 0) {
                    Handler handlerLIZIZ = QExecutor.INSTANCE.LIZIZ();
                    final C2194908c4 c2194908c42 = c2194908c4;
                    handlerLIZIZ.post(new Runnable() { // from class: X.08Ri
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C2194908c4 c2194908c43 = c2194908c42;
                            c2194908c43.getClass();
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("enter_from", c2194908c43.LJJIZ().getEventType());
                            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                            C1002310c54.LIZJ("add_poi_guide_show", mapBuilder);
                        }
                    });
                }
            }
        });
        return null;
    }

    public static final Object call$32(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        Handler handlerMain = QExecutor.INSTANCE.main();
        final C815100VrV c815100VrV = (C815100VrV) aCallableS406S0100000_19.l0;
        handlerMain.post(new Runnable() { // from class: X.0Vfj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View viewViewNullable = c815100VrV.getQuery().find(R.id.ijz).viewNullable();
                if (viewViewNullable != null && viewViewNullable.getVisibility() == 0) {
                    Handler handlerLIZIZ = QExecutor.INSTANCE.LIZIZ();
                    final C815100VrV c815100VrV2 = c815100VrV;
                    handlerLIZIZ.post(new Runnable() { // from class: X.0V3t
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Aweme aweme;
                            VideoItemParams videoItemParams = c815100VrV2.videoItemParams;
                            String eventType = null;
                            if (videoItemParams != null) {
                                aweme = videoItemParams.getAweme();
                            } else {
                                aweme = null;
                            }
                            VideoItemParams videoItemParams2 = c815100VrV2.videoItemParams;
                            if (videoItemParams2 != null) {
                                eventType = videoItemParams2.getEventType();
                            }
                            C815180Vrd.LIZIZ(aweme, eventType);
                        }
                    });
                }
            }
        });
        return null;
    }

    public static final Object call$33(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        Handler handlerMain = QExecutor.INSTANCE.main();
        final FeedBottomArticleAnchorPresenter feedBottomArticleAnchorPresenter = (FeedBottomArticleAnchorPresenter) aCallableS406S0100000_19.l0;
        handlerMain.post(new Runnable() { // from class: X.0V3v
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View viewLJJIJIL = feedBottomArticleAnchorPresenter.getQuery().LJJIJIL();
                if (viewLJJIJIL != null && viewLJJIJIL.getVisibility() == 0) {
                    Handler handlerLIZIZ = QExecutor.INSTANCE.LIZIZ();
                    final FeedBottomArticleAnchorPresenter feedBottomArticleAnchorPresenter2 = feedBottomArticleAnchorPresenter;
                    handlerLIZIZ.post(new Runnable() { // from class: X.0aR7
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String aid;
                            Long l;
                            feedBottomArticleAnchorPresenter2.LJJLIIIJLJLI();
                            FeedBottomArticleAnchorPresenter feedBottomArticleAnchorPresenter3 = feedBottomArticleAnchorPresenter2;
                            if (!TextUtils.isEmpty(feedBottomArticleAnchorPresenter3.D)) {
                                String strLIZLLL = LeftBottomBarHelper.LIZLLL((TextView) feedBottomArticleAnchorPresenter3.getQuery().LJIIJ(R.id.z0q).LJJIJIL());
                                String strLJJIIZ = C16EO.LJJIIZ(feedBottomArticleAnchorPresenter3.i, feedBottomArticleAnchorPresenter3.LJJIJLIJ());
                                String str = "";
                                if (strLJJIIZ == null) {
                                    strLJJIIZ = "";
                                }
                                String str2 = feedBottomArticleAnchorPresenter3.h;
                                if (str2 != null) {
                                    str = str2;
                                }
                                String str3 = feedBottomArticleAnchorPresenter3.D;
                                Aweme awemeLJJIJLIJ = feedBottomArticleAnchorPresenter3.LJJIJLIJ();
                                if (awemeLJJIJLIJ == null || (aid = awemeLJJIJLIJ.getAid()) == null) {
                                    aid = GeckoXAdapter.INVALID_BUCKET_ID;
                                }
                                Aweme awemeLJJIJLIJ2 = feedBottomArticleAnchorPresenter3.LJJIJLIJ();
                                if (awemeLJJIJLIJ2 != null) {
                                    l = awemeLJJIJLIJ2.authorUserId;
                                } else {
                                    l = null;
                                }
                                C1320800kMl.LJ(str, str3, aid, String.valueOf(l), strLIZLLL, strLJJIIZ, null, new ALambdaS917S0100000_33(feedBottomArticleAnchorPresenter3, 291));
                            }
                        }
                    });
                } else {
                    Handler handlerLIZIZ2 = QExecutor.INSTANCE.LIZIZ();
                    final FeedBottomArticleAnchorPresenter feedBottomArticleAnchorPresenter3 = feedBottomArticleAnchorPresenter;
                    handlerLIZIZ2.post(new Runnable() { // from class: X.0Uvh
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Context context;
                            FeedBottomArticleAnchorPresenter feedBottomArticleAnchorPresenter4 = feedBottomArticleAnchorPresenter3;
                            Aweme awemeLJJIJLIJ = feedBottomArticleAnchorPresenter4.LJJIJLIJ();
                            if (awemeLJJIJLIJ != null && (context = feedBottomArticleAnchorPresenter4.getQContext().context()) != null && (context instanceof FragmentActivity)) {
                                C951703h2 c951703h2 = (C951703h2) ViewModelProviders.of((FragmentActivity) context).get(C951703h2.class);
                                Map<Aweme, String> value = c951703h2.a.getValue();
                                if (value != null) {
                                    value.remove(awemeLJJIJLIJ);
                                    c951703h2.a.postValue(value);
                                }
                            }
                        }
                    });
                }
            }
        });
        return null;
    }

    public static final Object call$37(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        ImStreamProcessor imStreamProcessor = (ImStreamProcessor) aCallableS406S0100000_19.l0;
        String str = imStreamProcessor.LJIIJ;
        List<String> list = StreamRepository.LIZLLL;
        return StreamRepository.LJFF(str, false, imStreamProcessor.LJI, null);
    }

    public static final Object call$38(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        List<String> list = StreamRepository.LIZLLL;
        String string = ((ImStreamProcessor) aCallableS406S0100000_19.l0).LJFF.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StreamRepository.LJFF(string, true, ((ImStreamProcessor) aCallableS406S0100000_19.l0).LJI, null);
    }

    public static final Object call$4(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        new C803120VVr().LIZ(new ALambdaS850S0100000_19((ForceLoginTask) aCallableS406S0100000_19.l0, 304));
        return Unit.INSTANCE;
    }

    public static final Object call$40(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        C1746720vRj c1746720vRj = (C1746720vRj) aCallableS406S0100000_19.l0;
        List<PlogElement> list = c1746720vRj.LJFF;
        c1746720vRj.LJIIJJI = list;
        List<String> list2 = StreamRepository.LIZLLL;
        return StreamRepository.LJFF("", true, c1746720vRj.LJII, list);
    }

    public static final Object call$49(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        TrackerAttributionWrapper.LJII("enter_message_setting", (Map) aCallableS406S0100000_19.l0, null, "com.ss.android.ugc.aweme.setting.serverpush.ui.IMPushSettingActivity", "com.ss.android.ugc.aweme.setting.serverpush.ui.IMPushSettingActivity$mob$1", "call", "()Ljava/lang/Void;", "0");
        return null;
    }

    public static final Object call$50(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        try {
            return ((C1295080jhH) aCallableS406S0100000_19.l0).a.queryRawSetting().get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.ShareSettingManager$1", "cal", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw ModelChecker.getCompatibleException(e);
        }
    }

    public static final Object call$11(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        JSONObject jSONObject;
        String string;
        JSONObject jSONObject2 = ((C0VNL) aCallableS406S0100000_19.l0).f;
        if (jSONObject2 != null) {
            jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "data");
        } else {
            jSONObject = null;
        }
        C0VNL c0vnl = (C0VNL) aCallableS406S0100000_19.l0;
        if (jSONObject != null && jSONObject.has("verify_ticket")) {
            string = JSONObjectProtectorUtils.getString(jSONObject, "verify_ticket");
            Intrinsics.checkNotNull(string);
        } else {
            string = "";
        }
        c0vnl.p = string;
        ((C0VNL) aCallableS406S0100000_19.l0).LJIIIIZZ();
        return Unit.INSTANCE;
    }

    public static final Object call$20(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        for (String str : ((PreDecodeConfig) aCallableS406S0100000_19.l0).getSchemas()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preloadAndPreDecodeDiamondTemplate: ");
            sb.append(str);
            Log.d("sxhLog", StringBuilderCache.release(sb));
            PoiServiceImpl.LLJJJJLIIL().LLF(str, false, true);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$24(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        Lazy lazy = C2HeaderSearchUtils.LIZ;
        Word word = (Word) aCallableS406S0100000_19.l0;
        Intrinsics.checkNotNullParameter(word, "word");
        Keva keva = (Keva) C2HeaderSearchUtils.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(keva, "<get-keva>(...)");
        String str = C2HeaderSearchUtils.LIZIZ;
        try {
            keva.storeString(str, GsonUtil.toJson(word));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2r.h.C2HeaderSearchUtils", "storeSearchWord", "java/lang/Exception", ProfileManager.VERSION);
            ALog.w("CommonKevaUtils", O.C("can storeGsonObject Word, key=", str), e);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$26(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        for (Aweme aweme : (List) aCallableS406S0100000_19.l0) {
            if (aweme != null) {
                String strLIZ = FollowModelHelper.LIZ(aweme);
                if (!TextUtils.isEmpty(strLIZ)) {
                    ((RenamedSimpleArrayMap) FollowModelHelper.LIZ.getValue()).put(strLIZ, 0);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$34(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        String str;
        ((DylitePendantOhrComponent) aCallableS406S0100000_19.l0).getClass();
        boolean zLLIIJLIL = DylitePendantOhrComponent.LLIIJLIL();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (zLLIIJLIL) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("show_side", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("luckycat_widget_launch_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.client_ai.PendantClientAiMobHelper", "com.ss.android.ugc.aweme.goldbooster.client_ai.PendantClientAiMobHelper", "mobLuckycatWidgetLaunchShowEvent", "(Z)V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$39(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        List<PlogElement> list;
        if (((ArrayList) ((C1746720vRj) aCallableS406S0100000_19.l0).LJIIJJI).isEmpty()) {
            list = (List) PlogMsgUtils.LIZ.getValue();
        } else {
            list = ((C1746720vRj) aCallableS406S0100000_19.l0).LJIIJJI;
        }
        List<String> list2 = StreamRepository.LIZLLL;
        return StreamRepository.LJFF("", false, ((C1746720vRj) aCallableS406S0100000_19.l0).LJII, list);
    }

    public static final Object call$47(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("card_type", ((C1B9W) aCallableS406S0100000_19.l0).LJIIZILJ());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("aweme_card_added", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AwemeCard", "com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AwemeCard$onCardAdded$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$48(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        ToolsLogUtil.LIZ("EnablePreUploadByUser onSuccess");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("enable_pre_upload", Integer.valueOf(((PushSettings) aCallableS406S0100000_19.l0).LLIIJI()));
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).configService().avsettingsConfig().updateUserSettings(jsonObject);
        return Unit.INSTANCE;
    }

    public static final Object call$5(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        String str;
        Context context = (Context) aCallableS406S0100000_19.l0;
        Intent intent = new Intent((Context) aCallableS406S0100000_19.l0, (Class<?>) ChooseAccountActivity.class);
        C0V34 c0v34 = C0V32.LIZ;
        if (c0v34 == null || (str = c0v34.LIZIZ) == null) {
            str = "";
        }
        intent.putExtra("key_response", str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        return Unit.INSTANCE;
    }

    public static final Object call$55(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        HashMap map = (HashMap) aCallableS406S0100000_19.l0;
        if (!map.containsKey("sc_first_video_show_total")) {
            map.put("sc_first_video_show_total", -1);
        }
        if (!map.containsKey("sc_cover_status")) {
            map.put("sc_cover_status", -1);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("first_sc_video_show", new JSONObject(map), "com.ss.android.ugc.aweme.feed.detail_page_panel.reporter.SCBootLogger", "com.ss.android.ugc.aweme.feed.detail_page_panel.reporter.SCBootLogger", "lambda$report$1", "(Ljava/util/HashMap;)Ljava/lang/Object;", ProfileManager.VERSION);
        return null;
    }

    public static final Object call$56(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        Object objCreateFailure;
        SkyLightCacheManager skyLightCacheManager = SkyLightCacheManager.LIZ;
        JSONObject jSONObject = (JSONObject) aCallableS406S0100000_19.l0;
        try {
            skyLightCacheManager.getClass();
            ((Keva) SkyLightCacheManager.LIZIZ.getValue()).storeString("hotspot_skylight_cache_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hot.xt.sky.opt.SkyLightCacheManager$saveCache$1", "call-xLWZpok", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        return Result.m1865boximpl(objCreateFailure);
    }

    public static final Object call$8(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        JSONObject jSONObject;
        boolean z;
        try {
            jSONObject = new JSONObject(((TwoStepAuthFragment) aCallableS406S0100000_19.l0).S);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.tw.fra15.TwoStepAuthFragment$setupViews$2", "cal", "org/json/JSONException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
            jSONObject = null;
        }
        if (jSONObject != null) {
            C0VNG c0vng = ((TwoStepAuthFragment) aCallableS406S0100000_19.l0).Q;
            if (c0vng != null) {
                c0vng.f = jSONObject;
            }
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static final Object call$10(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = ((C0VNK) aCallableS406S0100000_19.l0).f;
        if (jSONObject2 != null) {
            jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "data");
        } else {
            jSONObject = null;
        }
        ((C0VNK) aCallableS406S0100000_19.l0).r = JsonUtils.queryString(jSONObject, "sms_content", "");
        ((C0VNK) aCallableS406S0100000_19.l0).s = JsonUtils.queryString(jSONObject, "channel_mobile", "");
        ((C0VNK) aCallableS406S0100000_19.l0).q = JsonUtils.queryString(jSONObject, "verify_ticket", "");
        return Boolean.valueOf((!TextUtils.isEmpty(((C0VNK) aCallableS406S0100000_19.l0).r)) & (!TextUtils.isEmpty(((C0VNK) aCallableS406S0100000_19.l0).s)) & (!TextUtils.isEmpty(((C0VNK) aCallableS406S0100000_19.l0).q)));
    }

    public static final Object call$13(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
        DeviceidManager deviceidManager = DeviceidManager.INSTANCE;
        if (loaderUtil.isNotNullOrEmpty(deviceidManager.tryGetDeviceId())) {
            ((Function0) aCallableS406S0100000_19.l0).invoke();
        } else {
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            Observable<Irrelevant> remoteRegisterInfoChangedOb = deviceidManager.getRemoteRegisterInfoChangedOb();
            final DeviceIdUtils$runAfterDeviceIdReady$1$dispose$1 deviceIdUtils$runAfterDeviceIdReady$1$dispose$1 = (DeviceIdUtils$runAfterDeviceIdReady$1$dispose$1) new Function1<Irrelevant, Boolean>() { // from class: com.ss.android.ugc.aweme.account.utils.DeviceIdUtils$runAfterDeviceIdReady$1$dispose$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Irrelevant irrelevant) {
                    Irrelevant it = irrelevant;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.valueOf(!TextUtils.isEmpty(DeviceidManager.INSTANCE.tryGetDeviceId()));
                }
            };
            Disposable disposableSubscribe = remoteRegisterInfoChangedOb.filter(new Predicate(deviceIdUtils$runAfterDeviceIdReady$1$dispose$1) { // from class: X.0VVT
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(deviceIdUtils$runAfterDeviceIdReady$1$dispose$1, "function");
                    this.a = deviceIdUtils$runAfterDeviceIdReady$1$dispose$1;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS492S0200000_19(atomicBoolean, (AtomicBoolean) aCallableS406S0100000_19.l0, (Function0<Unit>) 73), 109));
            Task.delay(PageSessionHandleDelay.DEFAULT);
            Function0 function0 = (Function0) aCallableS406S0100000_19.l0;
            if (loaderUtil.isNotNullOrEmpty(deviceidManager.tryGetDeviceId()) && !atomicBoolean.getAndSet(true)) {
                function0.invoke();
                disposableSubscribe.dispose();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$17(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        ILiveSplitEnterRoomUtils.Utils utils = ILiveSplitEnterRoomUtils.Utils.INSTANCE;
        DeviceidManager deviceidManager = DeviceidManager.INSTANCE;
        if (utils.isNotNullOrEmpty(deviceidManager.tryGetDeviceId())) {
            ((Function0) aCallableS406S0100000_19.l0).invoke();
        } else {
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            Disposable disposableSubscribe = deviceidManager.getRemoteRegisterInfoChangedOb().filter(new C0VVV((SchemaEventReport$LHFT$runAfterDeviceIdReady$1$dispose$1) new Function1<Irrelevant, Boolean>() { // from class: com.ss.android.ugc.aweme.app.tea.launch_log.SchemaEventReport$LHFT$runAfterDeviceIdReady$1$dispose$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Irrelevant irrelevant) {
                    Irrelevant it = irrelevant;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.valueOf(!TextUtils.isEmpty(DeviceidManager.INSTANCE.tryGetDeviceId()));
                }
            })).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS492S0200000_19(atomicBoolean, (AtomicBoolean) aCallableS406S0100000_19.l0, (Function0<Unit>) 74), 111));
            Task.delay(PageSessionHandleDelay.DEFAULT);
            Function0 function0 = (Function0) aCallableS406S0100000_19.l0;
            if (utils.isNotNullOrEmpty(deviceidManager.tryGetDeviceId()) && !atomicBoolean.getAndSet(true)) {
                function0.invoke();
                disposableSubscribe.dispose();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$57(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        Object objCreateFailure;
        PoiServiceImpl.LLJJJJLIIL().LLF(((C5641021s) aCallableS406S0100000_19.l0).LIZ(), true, false);
        boolean z = C0UNG.LIZ;
        C5641021s c5641021s = (C5641021s) aCallableS406S0100000_19.l0;
        try {
            PoiServiceImpl.LLJJJJLIIL().LJIJ(Uri.parse(c5641021s.LIZ()), PoiServiceImpl.LLJJJJLIIL().LJLJJL(c5641021s.LIZ()));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.dia.ca.ta.GrouponLandingPagePreload$preloadOrderCenter$1$2", "call-xLWZpok", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        return Result.m1865boximpl(objCreateFailure);
    }

    public static final Object call$9(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        JSONObject jSONObject;
        boolean z;
        String str;
        try {
            str = ((TwoStepAuthActivity) aCallableS406S0100000_19.l0).i;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.tw.TwoStepAuthActivity$setupViews$2", "cal", "org/json/JSONException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
        }
        if (str != null) {
            jSONObject = new JSONObject(str);
        } else {
            jSONObject = null;
        }
        if (jSONObject != null) {
            C0VNG c0vng = ((TwoStepAuthActivity) aCallableS406S0100000_19.l0).e;
            if (c0vng != null) {
                c0vng.f = jSONObject;
            }
            ((TwoStepAuthActivity) aCallableS406S0100000_19.l0).j = JSONObjectProtectorUtils.getJSONObject(jSONObject, "data").optString("profile_key");
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static final Object call$2(ACallableS406S0100000_19 aCallableS406S0100000_19) throws Exception {
        C2361411HPc c2361411HPc = (C2361411HPc) aCallableS406S0100000_19.l0;
        c2361411HPc.getClass();
        C0UZS c0uzs = C2361411HPc.LJIIIZ.get("locale");
        if (c0uzs != null) {
            if (TextUtils.equals(c2361411HPc.LIZ, c0uzs.LIZIZ)) {
                C0UZQ c0uzq = new C0UZQ();
                C0UZS c0uzs2 = C2361411HPc.LJIIIZ.get("version");
                if (c0uzs2 != null) {
                    c0uzq.LIZ = Long.valueOf(c0uzs2.LIZIZ).longValue();
                    List<C0UZR> all = C2361411HPc.LJIIIIZZ.getAll();
                    if (all != null && !all.isEmpty()) {
                        HashMap map = new HashMap();
                        for (C0UZR c0uzr : all) {
                            if (!TextUtils.isEmpty(c0uzr.LIZ) && !TextUtils.isEmpty(c0uzr.LIZIZ)) {
                                map.put(c0uzr.LIZ, c0uzr.LIZIZ);
                            }
                        }
                        c0uzq.LIZIZ = map;
                        return c0uzq;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("translations not found for locale: ");
                    sb.append(c2361411HPc.LIZ);
                    throw new Exception(StringBuilderCache.release(sb));
                }
                throw new Exception("version info not found in db");
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("locale in db is ");
            sb2.append(c0uzs.LIZIZ);
            sb2.append(", but you are request for ");
            sb2.append(c2361411HPc.LIZ);
            throw new Exception(StringBuilderCache.release(sb2));
        }
        throw new Exception("locale info not found in db");
    }

    public static final Object call$42(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        Bundle bundle = (Bundle) aCallableS406S0100000_19.l0;
        if (AccountLoginSuccessThreadPart2Experiment.LIZIZ()) {
            LoginUtilsKt.LIZIZ(bundle);
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            NoticeManager.LIZJ().clearNoticeCountMessage();
            C809930VjA.LJIIIIZZ();
            SettingManager.inst().addListener(new SettingManager.SetSettingCallback() { // from class: X.0Vmt
                @Override // com.ss.android.ugc.aweme.setting.SettingManager.SetSettingCallback
                public final void setServerSetting(AwemeSettings awemeSettings) {
                    C2270671DnS.LIZ(AppContextManager.INSTANCE.getApplicationContext());
                    if (LiveOuterService.LLLLLLIL().LLJJJJ() != null) {
                        awemeSettings.getClass();
                        if (SettingsManager.getInstance().getBooleanValue("can_be_live_podcast", false)) {
                            C2322291FoW.LIZ.getClass();
                            C2322291FoW.LIZIZ = true;
                        }
                    }
                }
            });
            C809930VjA.LIZ("after_login");
            AccountProxyService.userService().checkIn();
            FestivalRequestImpl.LIZJ().LIZIZ("", "", "", "", "", "", true, bundle.getBoolean("is_from_coin_pendant", false), true);
            IMProxy.get().refreshLoginState();
            SharePrefCache.inst().getTodayVideoPlayTime().LIZLLL(0L, false);
            if (SharePrefCache.inst().getIsFirstLaunch().getCache().booleanValue()) {
                SharePrefCache.inst().getIsFirstLaunch().LIZLLL(Boolean.FALSE, false);
            }
            LiveOuterService.LLLLLLIL().getLive().refreshLoginState();
            AnchorListService.LJIIIIZZ().LJI(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.login.LoginUtils$1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 1;
                }
            });
            C809930VjA.LJII();
            C809930VjA.LJI();
            C10W6.LIZ = null;
            C463930I1c.LIZIZ();
            C19512111Fk.LIZIZ.getAccountService().LIZ(bundle);
            C1108620eqX c1108620eqX = C1108620eqX.LIZ;
            C1108620eqX.LIZIZ(bundle);
            C809930VjA.LIZIZ();
            if (AccountLoginConsumeSettings.LJFF()) {
                AccountLoginConsumeSettings.LIZ.LIZJ(System.currentTimeMillis() - jCurrentTimeMillis, "login_utils_login");
                return bundle;
            }
        }
        return bundle;
    }

    public static final Object call$6(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        String str;
        String str2;
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, ((TwoStepAuthListActivity) aCallableS406S0100000_19.l0).t4());
        c793650Uy0.LJFF("params_for_special", "uc_login");
        c793650Uy0.LJFF("platform", (String) ((TwoStepAuthListActivity) aCallableS406S0100000_19.l0).l.getValue());
        if (!((Boolean) ((TwoStepAuthListActivity) aCallableS406S0100000_19.l0).k.getValue()).booleanValue()) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        c793650Uy0.LJFF("is_optional_verify", str);
        for (Map.Entry entry : ((Map) ((TwoStepAuthListActivity) aCallableS406S0100000_19.l0).f8445m.getValue()).entrySet()) {
            Object key = entry.getKey();
            String str3 = (String) entry.getValue();
            if (!((HashMap) ((TwoStepAuthListActivity) aCallableS406S0100000_19.l0).i).containsKey(key)) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            c793650Uy0.LIZLLL(str3, str2);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("verify_account_notify", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.twostep.TwoStepAuthListActivity", "com.ss.android.ugc.aweme.account.business.twostep.TwoStepAuthListActivity$onCreate$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$43(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        Bundle bundle = (Bundle) aCallableS406S0100000_19.l0;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C809930VjA.LJIIIIZZ();
        bundle.putBoolean("is_start_by_switch_account", true);
        SharePrefCache.inst().clearCache();
        NoticeManager.LIZJ().clearNoticeCountMessage();
        FreeFlowMemberServiceImpl.LJIJI().LJIJ();
        C2397761Imx.LIZIZ.getPushSettingsManager().LIZLLL(null, false, false, "after_account_login");
        ComplianceServiceProvider.settingsService().LIZJ("LoginUtils afterSwitchAccount");
        ComplianceServiceProvider.settingsService().LIZLLL(new C858660XfZ(TokenEnum.REGET_SETTINGS_AFTER_SWITCH_ACCOUNT).LIZJ(), new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.login.LoginUtils$3
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        });
        SettingManager.inst().addListener(new SettingManager.SetSettingCallback() { // from class: X.0Vmq
            @Override // com.ss.android.ugc.aweme.setting.SettingManager.SetSettingCallback
            public final void setServerSetting(AwemeSettings awemeSettings) {
                C2270671DnS.LIZ(AppContextManager.INSTANCE.getApplicationContext());
            }
        });
        C809930VjA.LIZ("switch_account");
        ISearchService.Companion companion = ISearchService.LIZ;
        companion.getClass();
        ISearchService.Companion.LIZ(companion).LIZ();
        AccountProxyService.userService().checkIn();
        bundle.putString("switch_account_success_toast_text", AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11bbd5, AccountProxyService.userService().getCurUser().getNickname()));
        IMProxy.get().resetLoginState();
        IWalletService iWalletServiceCreateIWalletServicebyMonsterPlugin = WalletService.createIWalletServicebyMonsterPlugin(false);
        if (iWalletServiceCreateIWalletServicebyMonsterPlugin != null) {
            iWalletServiceCreateIWalletServicebyMonsterPlugin.clearWallet();
        }
        C1027220cjF.LIZIZ().businessGoodsDraftInfoClearCache();
        bundle.putBoolean("need_restart", true);
        LiveOuterService.LLLLLLIL().getLive().refreshLoginState();
        AnchorListService.LJIIIIZZ().LJI(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.login.LoginUtils$4
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        });
        C809930VjA.LJII();
        C809930VjA.LJI();
        C10W6.LIZ = null;
        LogoutNode.Companion.resetFlag();
        FestivalRequestImpl.LIZJ().LIZIZ("", "", "", "", "", "", true, false, true);
        C463930I1c.LIZIZ();
        C19512111Fk.LIZIZ.getAccountService().LIZLLL(bundle);
        C809930VjA.LIZIZ();
        if (AccountLoginConsumeSettings.LJFF()) {
            AccountLoginConsumeSettings.LIZ.LIZJ(System.currentTimeMillis() - jCurrentTimeMillis, "login_utils_change");
        }
        return bundle;
    }

    public static final Object call$44(ACallableS406S0100000_19 aCallableS406S0100000_19) {
        Bundle bundle = (Bundle) aCallableS406S0100000_19.l0;
        try {
            try {
                CookieManager cookieManagerLIZJ = C1280830jKI.LIZJ();
                if (cookieManagerLIZJ != null) {
                    cookieManagerLIZJ.removeAllCookies(null);
                }
                FetchThemeConfigTask.a.getClass();
                FetchThemeConfigTask.LIZ();
                C809930VjA.LJFF(Boolean.FALSE);
                SharePrefCache.inst().clearCache();
                NoticeManager.LIZJ().clearNoticeCountMessage();
                FreeFlowMemberServiceImpl.LJIJI().LJIJ();
                C812270Vmw c812270Vmw = C812270Vmw.LIZIZ;
                c812270Vmw.getClass();
                C812260Vmv c812260Vmv = c812270Vmw.LIZ;
                if (c812260Vmv != null) {
                    c812260Vmv.LIZ = 0L;
                }
                RelationService.INSTANCE.recUserLegacyService().LIZ();
                C818920Vxf.LIZ.LIZIZ();
                C809930VjA.LIZ("after_logout");
                ISearchService.Companion companion = ISearchService.LIZ;
                companion.getClass();
                ISearchService.Companion.LIZ(companion).LIZ();
                IWalletService iWalletServiceCreateIWalletServicebyMonsterPlugin = WalletService.createIWalletServicebyMonsterPlugin(false);
                if (iWalletServiceCreateIWalletServicebyMonsterPlugin != null) {
                    iWalletServiceCreateIWalletServicebyMonsterPlugin.clearWallet();
                }
                ComplianceServiceProvider.teenModeService().removeTeenageModeState();
                C02R3.LIZ(0);
                C02R3.LIZ(1);
                C1027220cjF.LIZIZ().businessGoodsDraftInfoClearCache();
                bundle.putBoolean("restart_from_logout", true);
                if (!ComplianceServiceProvider.teenModeService().isDeleteDidUpdate()) {
                    if (TeenageEERefactorExp.LIZIZ()) {
                        TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
                        TeenageModeManagerNew.LJIILL();
                        ComplianceServiceProvider.teenModeService().didUploadAfterGetComplianceSetting(new C858660XfZ(TokenEnum.REGET_SETTINGS_WITH_DID_UPDATE_AFTER_LOGOUT).LIZJ());
                    } else {
                        ComplianceServiceProvider.settingsService().LIZJ("LoginUtils afterLogOut with didUpdate");
                        ComplianceServiceProvider.teenModeService().setTeenModeStatus(0);
                        ComplianceServiceProvider.teenModeService().didUploadAfterGetComplianceSetting(new C858660XfZ(TokenEnum.REGET_SETTINGS_WITH_DID_UPDATE_AFTER_LOGOUT).LIZJ());
                    }
                } else if (TeenageEERefactorExp.LIZIZ()) {
                    TeenageModeManagerNew teenageModeManagerNew2 = TeenageModeManagerNew.LIZ;
                    TeenageModeManagerNew.LJIILL();
                    TeenModeSpHelper.LIZIZ(3);
                } else {
                    TeenModeSpHelper.LIZIZ(3);
                    ComplianceServiceProvider.teenModeService().setFromLogOut(true);
                    ComplianceServiceProvider.teenModeService().setTeenModeStatus(0);
                    ComplianceServiceProvider.settingsService().LIZJ("LoginUtils afterLogOut without didUpdate");
                    ComplianceServiceProvider.settingsService().LIZLLL(new C858660XfZ(TokenEnum.REGET_SETTINGS_AFTER_LOGOUT).LIZJ(), new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.login.LoginUtils$5
                        @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                        public final int triggerType() {
                            return 0;
                        }
                    });
                }
                C809930VjA.LJII();
                C809930VjA.LJI();
                IMProxy.get().refreshLoginState();
                IExternalService.Companion.getOrDefault().configService().userAction(2);
                IShareUtilService iShareUtilServiceLJJJLIIL = ShareUtilImpl.LJJJLIIL();
                if (iShareUtilServiceLJJJLIIL != null) {
                    iShareUtilServiceLJJJLIIL.LJJIIJZLJL();
                }
                ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                if (iLiveOuterServiceLLLLLLIL != null) {
                    iLiveOuterServiceLLLLLLIL.getLive().refreshLoginState();
                }
                IStoryService iStoryService = (IStoryService) ServiceManager.get().getService(IStoryService.class);
                if (iStoryService != null) {
                    iStoryService.onLogout();
                }
                C10W6.LIZ = null;
                C19512111Fk.LIZIZ.getAccountService().LJIILIIL(bundle);
                LogoutNode.Companion.resetFlag();
                AccountLog.LIZJ("LoginUtils", "resetLoginGuide");
                AwemeLoginGuideServiceImpl.LJ().LIZJ();
                IFestivalRequest iFestivalRequestLIZJ = FestivalRequestImpl.LIZJ();
                if (iFestivalRequestLIZJ != null) {
                    iFestivalRequestLIZJ.LIZIZ("", "", "", "", "", "", true, false, true);
                }
                C463930I1c.LIZIZ();
                C809930VjA.LIZIZ();
                return bundle;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.log4.log20", "lambda$afterLogOut$7", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "LoginUtils#afterLogOut");
                throw e;
            }
        } finally {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "LoginUtils_lambda$afterLogOut$7");
            transmitHandler.post(new ARunnableS355S0100000_19(bundle, 19));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003e A[LOOP:0: B:12:0x0035->B:14:0x003e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0044 A[EDGE_INSN: B:59:0x0044->B:17:0x0044 BREAK  A[LOOP:0: B:12:0x0035->B:14:0x003e], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$7(Y.ACallableS406S0100000_19 r6) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS406S0100000_19.call$7(Y.ACallableS406S0100000_19):java.lang.Object");
    }

    public ACallableS406S0100000_19(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public ACallableS406S0100000_19(JSONObject jSONObject, int i) {
        this.$t = i;
        if (i != 0) {
            this.l0 = jSONObject;
        } else {
            this.l0 = jSONObject;
        }
    }

    public ACallableS406S0100000_19(Runnable runnable, String str, int i) {
        this.$t = i;
        this.l0 = runnable;
    }
}
