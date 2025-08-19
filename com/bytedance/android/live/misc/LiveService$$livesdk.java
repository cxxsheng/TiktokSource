package com.bytedance.android.live.misc;

import X.C18CT;
import Y.ACallableS223S0000000_30;
import com.bytedance.android.live.i18n.I18nService;
import com.bytedance.android.live.lottie.ILottieService;
import com.bytedance.android.live.room.IExternalFunctionInjector;
import com.bytedance.android.live.room.IHighlightAnnouncementService;
import com.bytedance.android.live.room.ILiveSDKService;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.room.IRoomUserInfoService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveAdService;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService;
import com.bytedance.android.livehostapi.business.depend.locallife.ILiveLocalLifeService;
import com.bytedance.android.livesdk.announcement.AnnouncementServiceImpl;
import com.bytedance.android.livesdk.browse.LiveBrowserService;
import com.bytedance.android.livesdk.chatroom.helper.LiveUserInterfaceTracer;
import com.bytedance.android.livesdk.chatroom.paidlive.PaidOuterService;
import com.bytedance.android.livesdk.dislike.LiveLongPressPanelService;
import com.bytedance.android.livesdk.explore.LiveExploreService;
import com.bytedance.android.livesdk.feedback.LiveFeedbackService;
import com.bytedance.android.livesdk.floatview.VideoFloatWindowOuterService;
import com.bytedance.android.livesdk.floatview.inner.InnerLiveFloatWindowOuterService;
import com.bytedance.android.livesdk.gamecp.GamecpDependService;
import com.bytedance.android.livesdk.jsbridge.JsMethodsProvideServiceImpl;
import com.bytedance.android.livesdk.lifecycle.LifeCycleService;
import com.bytedance.android.livesdk.livead.LiveAdServiceImpl;
import com.bytedance.android.livesdk.livead.LiveMiniAppService;
import com.bytedance.android.livesdk.locallife.LiveLocalLifeServiceImpl;
import com.bytedance.android.livesdk.lottie.LottieService;
import com.bytedance.android.livesdk.microom.MicRoomService;
import com.bytedance.android.livesdk.module.HighlightAnnouncementService;
import com.bytedance.android.livesdk.module.I18nServices;
import com.bytedance.android.livesdk.module.LiveSDKService;
import com.bytedance.android.livesdk.module.RoomService;
import com.bytedance.android.livesdk.module.UserService;
import com.bytedance.android.livesdk.network.predict.LiveNetworkPredict;
import com.bytedance.android.livesdk.performance.LiveCleanScreenManager;
import com.bytedance.android.livesdk.performance.LiveFloatWindowDegradeManager;
import com.bytedance.android.livesdk.performance.LiveHotRoomManager;
import com.bytedance.android.livesdk.performance.LivePerformanceManager;
import com.bytedance.android.livesdk.performance.LivePreviewPerformanceManager;
import com.bytedance.android.livesdk.player.LiveCellularService;
import com.bytedance.android.livesdk.provideservices.RoomUserInfoService;
import com.bytedance.android.livesdk.room.service.ExternalFunctionInjectorService;
import com.bytedance.android.livesdk.schema.LiveActionHandlerImpl;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.service.LiveMiscService;
import com.bytedance.android.livesdk.vscore_api.paidlive.IPaidOuterService;
import com.bytedance.android.livesdkapi.ILiveLongPressPanelService;
import com.bytedance.android.livesdkapi.ILiveMiscService;
import com.bytedance.android.livesdkapi.announcement.IAnnouncementService;
import com.bytedance.android.livesdkapi.browse.ILiveBrowserService;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.explore.ILiveExploreService;
import com.bytedance.android.livesdkapi.feedback.ILiveFeedbackService;
import com.bytedance.android.livesdkapi.init.LiveInitAssistant;
import com.bytedance.android.livesdkapi.jsb.IJsMethodsProvideService;
import com.bytedance.android.livesdkapi.lifecycle.ILiveLifecycle;
import com.bytedance.android.livesdkapi.service.ICleanScreenManager;
import com.bytedance.android.livesdkapi.service.IFloatWindowDegradeManager;
import com.bytedance.android.livesdkapi.service.IHotRoomManager;
import com.bytedance.android.livesdkapi.service.IInnerLiveFloatWindowService;
import com.bytedance.android.livesdkapi.service.ILiveCellularService;
import com.bytedance.android.livesdkapi.service.ILiveNetworkPredict;
import com.bytedance.android.livesdkapi.service.ILiveUxTracer;
import com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService;
import com.bytedance.android.livesdkapi.service.IPerformanceEventKitService;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.livesdkapi.service.IPreviewPerformanceManager;
import com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService;

/* loaded from: classes25.dex */
public class LiveService$$livesdk {
    public static /* synthetic */ LiveActionHandlerImpl lambda$semisugar$$init$$0() {
        return new LiveActionHandlerImpl();
    }

    public static /* synthetic */ LiveBrowserService lambda$semisugar$$init$$1() {
        return new LiveBrowserService();
    }

    public static void registerP2Service() {
        ServiceManager.registerService(I18nService.class, new I18nServices());
    }

    public static void registerService() {
        internalRegisterService();
        LiveInitAssistant.INSTANCE.getClass();
        if (!LiveInitAssistant.LJII.LIZIZ) {
            LiveTask$$livesdk.registerTask();
        }
    }

    public static void registerP1Service() {
        ServiceManager.registerService(IRoomUserInfoService.class, new RoomUserInfoService());
        ServiceManager.registerService(ILiveLocalLifeService.class, new LiveLocalLifeServiceImpl());
        ServiceManager.registerService(ILiveMiniAppService.class, new LiveMiniAppService());
        ServiceManager.registerService(IMicRoomService.class, new MicRoomService());
        ServiceManager.registerService(ILottieService.class, new LottieService());
        ServiceManager.registerService(ILiveBrowserService.class, new LiveBrowserService());
        ServiceManager.registerService(IHighlightAnnouncementService.class, new HighlightAnnouncementService());
    }

    public static void internalRegisterService() {
        LiveInitAssistant liveInitAssistant = LiveInitAssistant.INSTANCE;
        liveInitAssistant.markTimeStart("livesdk_service_init_duration");
        ServiceManager.registerService(IRoomUserInfoService.class, new RoomUserInfoService());
        ServiceManager.registerService(IExternalFunctionInjector.class, new ExternalFunctionInjectorService());
        ServiceManager.registerService(IUserService.class, new UserService());
        ServiceManager.registerService(ILiveLifecycle.class, new LifeCycleService());
        ServiceManager.registerService(ILiveUxTracer.class, new LiveUserInterfaceTracer());
        ServiceManager.registerService(ILiveVideoFloatWindowService.class, new VideoFloatWindowOuterService());
        ServiceManager.registerService(IInnerLiveFloatWindowService.class, new InnerLiveFloatWindowOuterService());
        ServiceManager.registerService(ILiveMiscService.class, new LiveMiscService());
        ServiceManager.registerService(IAnnouncementService.class, new AnnouncementServiceImpl());
        ServiceManager.registerService(ILiveAdService.class, new LiveAdServiceImpl());
        ServiceManager.registerService(ILiveLocalLifeService.class, new LiveLocalLifeServiceImpl());
        ServiceManager.registerService(ILiveMiniAppService.class, new LiveMiniAppService());
        RoomService roomService = new RoomService();
        ServiceManager.registerService(IRoomService.class, roomService);
        ServiceManager.registerService(ILiveRoomService.class, roomService);
        ServiceManager.registerService(ILiveSDKService.class, new LiveSDKService());
        ServiceManager.registerService(I18nService.class, new I18nServices());
        ServiceManager.registerService(IMicRoomService.class, new MicRoomService());
        ServiceManager.registerService(IPaidOuterService.class, new PaidOuterService());
        liveInitAssistant.getClass();
        if (LiveInitAssistant.LJFF.LIZ()) {
            ServiceManager.LJIIIIZZ(ILiveActionHandler.class, new ACallableS223S0000000_30(0));
        } else {
            ServiceManager.registerService(ILiveActionHandler.class, new LiveActionHandlerImpl());
        }
        ServiceManager.registerService(ILottieService.class, new LottieService());
        ServiceManager.registerService(IPerformanceManager.class, new LivePerformanceManager());
        ServiceManager.registerService(ICleanScreenManager.class, new LiveCleanScreenManager());
        ServiceManager.registerService(IFloatWindowDegradeManager.class, new LiveFloatWindowDegradeManager());
        ServiceManager.registerService(IPreviewPerformanceManager.class, new LivePreviewPerformanceManager());
        ServiceManager.registerService(IHotRoomManager.class, new LiveHotRoomManager());
        ServiceManager.registerService(IJsMethodsProvideService.class, new JsMethodsProvideServiceImpl());
        ServiceManager.registerService(ILiveExploreService.class, new LiveExploreService());
        ServiceManager.registerService(ILiveFeedbackService.class, new LiveFeedbackService());
        ServiceManager.registerService(ILiveLongPressPanelService.class, new LiveLongPressPanelService());
        ServiceManager.registerService(IHighlightAnnouncementService.class, new HighlightAnnouncementService());
        ServiceManager.registerService(IGamecpDependService.class, new GamecpDependService());
        ServiceManager.registerService(ILiveCellularService.class, new LiveCellularService());
        ServiceManager.registerService(ILiveNetworkPredict.class, new LiveNetworkPredict());
        ServiceManager.registerService(IPerformanceEventKitService.class, new C18CT());
        if (liveInitAssistant.optimizeConfig().getLiveRegisterServiceOpt()) {
            ServiceManager.LJIIIIZZ(ILiveBrowserService.class, new ACallableS223S0000000_30(1));
        } else {
            ServiceManager.registerService(ILiveBrowserService.class, new LiveBrowserService());
        }
        liveInitAssistant.markTimeEnd("livesdk_service_init_duration");
    }

    public static void registerP0Service() {
        ServiceManager.registerService(IExternalFunctionInjector.class, new ExternalFunctionInjectorService());
        ServiceManager.registerService(IUserService.class, new UserService());
        ServiceManager.registerService(ILiveLifecycle.class, new LifeCycleService());
        ServiceManager.registerService(ILiveUxTracer.class, new LiveUserInterfaceTracer());
        ServiceManager.registerService(ILiveVideoFloatWindowService.class, new VideoFloatWindowOuterService());
        ServiceManager.registerService(IInnerLiveFloatWindowService.class, new InnerLiveFloatWindowOuterService());
        ServiceManager.registerService(ILiveMiscService.class, new LiveMiscService());
        ServiceManager.registerService(IAnnouncementService.class, new AnnouncementServiceImpl());
        ServiceManager.registerService(ILiveAdService.class, new LiveAdServiceImpl());
        RoomService roomService = new RoomService();
        ServiceManager.registerService(IRoomService.class, roomService);
        ServiceManager.registerService(ILiveRoomService.class, roomService);
        ServiceManager.registerService(ILiveSDKService.class, new LiveSDKService());
        ServiceManager.registerService(ILiveActionHandler.class, new LiveActionHandlerImpl());
        ServiceManager.registerService(IPerformanceManager.class, new LivePerformanceManager());
        ServiceManager.registerService(ICleanScreenManager.class, new LiveCleanScreenManager());
        ServiceManager.registerService(IFloatWindowDegradeManager.class, new LiveFloatWindowDegradeManager());
        ServiceManager.registerService(IPreviewPerformanceManager.class, new LivePreviewPerformanceManager());
        ServiceManager.registerService(IHotRoomManager.class, new LiveHotRoomManager());
        ServiceManager.registerService(IJsMethodsProvideService.class, new JsMethodsProvideServiceImpl());
        ServiceManager.registerService(ILiveExploreService.class, new LiveExploreService());
        ServiceManager.registerService(ILiveFeedbackService.class, new LiveFeedbackService());
        ServiceManager.registerService(ILiveLongPressPanelService.class, new LiveLongPressPanelService());
        ServiceManager.registerService(IGamecpDependService.class, new GamecpDependService());
        ServiceManager.registerService(ILiveCellularService.class, new LiveCellularService());
        ServiceManager.registerService(ILiveNetworkPredict.class, new LiveNetworkPredict());
        LiveInitAssistant.INSTANCE.getClass();
        if (!LiveInitAssistant.LJII.LIZIZ) {
            LiveTask$$livesdk.registerTask();
        }
    }
}
