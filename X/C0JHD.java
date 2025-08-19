package X;

import com.GlobalProxyLancet;
import com.byted.mgl.merge.base.service.protocol.media.ImageService;
import com.byted.mgl.minigame.merge.interaction.service.InteractionSdkContextServiceImpl;
import com.byted.mgl.minigame.merge.service.impl.MinigameContextServiceImpl;
import com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService;
import com.bytedance.bdp.app.miniapp.temp.ReverseDepsContextService;
import com.bytedance.bdp.appbase.adsite.contextservice.AdSiteService;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService;
import com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher;
import com.bytedance.bdp.appbase.cpapi.contextservice.CpApiService;
import com.bytedance.bdp.appbase.event.CoreEventService;
import com.bytedance.bdp.appbase.lifecycle.contextservice.LifecycleService;
import com.bytedance.bdp.appbase.request.contextservice.CpDownloadService;
import com.bytedance.bdp.appbase.request.contextservice.CpRequestService;
import com.bytedance.bdp.appbase.request.contextservice.CpUploadService;
import com.bytedance.bdp.appbase.service.protocol.account.AccountService;
import com.bytedance.bdp.appbase.service.protocol.app.MiniProgramAppService;
import com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceInfoService;
import com.bytedance.bdp.appbase.service.protocol.domains.DomainService;
import com.bytedance.bdp.appbase.service.protocol.event.EventReportService;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodCtxService;
import com.bytedance.bdp.appbase.service.protocol.identifier.IdentifierService;
import com.bytedance.bdp.appbase.service.protocol.ime.ImeService;
import com.bytedance.bdp.appbase.service.protocol.inner.InnerService;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchAppService;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchTaskOptService;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.appbase.service.protocol.preference.PreferenceService;
import com.bytedance.bdp.appbase.service.protocol.request.NetRequestService;
import com.bytedance.bdp.appbase.service.protocol.setting.SettingService;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.appbase.ui.toast.BdpToastService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.app.miniapp.business.apipermission.contextservice.ApiPermissionManager;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.app.miniapp.business.autotest.contextservice.AutoTestManager;
import com.bytedance.minigame.merge.app.miniapp.business.block.contextservice.BlockPageManager;
import com.bytedance.minigame.merge.app.miniapp.business.debug.contextservice.SwitchManager;
import com.bytedance.minigame.merge.app.miniapp.business.favoriteguide.contextservice.FavoriteGuideWidget;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchTaskOptimizer;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.minigame.merge.app.miniapp.business.lifecycle.contextservice.LifeCycleManager;
import com.bytedance.minigame.merge.app.miniapp.business.screen.UserScreenServiceImpl;
import com.bytedance.minigame.merge.app.miniapp.temp.MiniGameReverseDepsContextServiceImpl;
import com.bytedance.minigame.merge.app.minigame.basic.interrupt.GameInterruptService;
import com.bytedance.minigame.merge.app.minigame.basic.volume.VolumeControlService;
import com.bytedance.minigame.merge.app.minigame.business.novel.NovelFMService;
import com.bytedance.minigame.merge.app.minigame.business.social.center.festival.FestivalGuideService;
import com.bytedance.minigame.merge.app.minigame.business.social.rank.RankService;
import com.bytedance.minigame.merge.app.minigame.business.social.share.record.GameRecordManager;
import com.bytedance.minigame.merge.app.minigame.business.social.share.record.MarkHelper;
import com.bytedance.minigame.merge.app.minigame.business.social.share.record.PreEditManager;
import com.bytedance.minigame.merge.app.minigame.business.social.share.record.RecordService;
import com.bytedance.minigame.merge.appbase.address.conetextservice.AddressService;
import com.bytedance.minigame.merge.appbase.approute.contextservice.AppRouterService;
import com.bytedance.minigame.merge.appbase.aweme.contextservice.AwemeAbilityService;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.BridgeShareContextService;
import com.bytedance.minigame.merge.appbase.cpapi.impl.CpApiServiceImpl;
import com.bytedance.minigame.merge.appbase.cpapi.impl.intercept.BridgeShareContextServiceImpl;
import com.bytedance.minigame.merge.appbase.launchoption.contextservice.LaunchInfoService;
import com.bytedance.minigame.merge.appbase.location.contextservice.LocationService;
import com.bytedance.minigame.merge.appbase.pay.contextservice.PayService;
import com.bytedance.minigame.merge.appbase.route.contextservice.RouterService;
import com.bytedance.minigame.merge.appbase.screen.UserScreenService;
import com.bytedance.minigame.merge.appbase.service.AbsAppInfoFinderCtxService;
import com.bytedance.minigame.merge.appbase.service.MicroDownloadConfirmServiceImpl;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.AdApiService;
import com.bytedance.minigame.merge.appbase.service.protocol.announcement.AnnouncementService;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeService;
import com.bytedance.minigame.merge.appbase.service.protocol.calendar.CalendarServiceImpl;
import com.bytedance.minigame.merge.appbase.service.protocol.cloud.LiteCloudService;
import com.bytedance.minigame.merge.appbase.service.protocol.cloudgame.CloudMiniGameApiService;
import com.bytedance.minigame.merge.appbase.service.protocol.cloudgame.CloudMiniGameUIService;
import com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceService;
import com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceServiceCn;
import com.bytedance.minigame.merge.appbase.service.protocol.external.LaunchExternalAppService;
import com.bytedance.minigame.merge.appbase.service.protocol.fansgroup.FansGroupService;
import com.bytedance.minigame.merge.appbase.service.protocol.feedwidget.AwemeFeedWidgetService;
import com.bytedance.minigame.merge.appbase.service.protocol.file.FileService;
import com.bytedance.minigame.merge.appbase.service.protocol.game.AbsMinigameContextService;
import com.bytedance.minigame.merge.appbase.service.protocol.gameclub.GameClubService;
import com.bytedance.minigame.merge.appbase.service.protocol.gamegift.GameGiftService;
import com.bytedance.minigame.merge.appbase.service.protocol.goldcoin.GoldCoinService;
import com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.AwemeFollowService;
import com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.FollowService;
import com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedService;
import com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedServiceCn;
import com.bytedance.minigame.merge.appbase.service.protocol.im.ImService;
import com.bytedance.minigame.merge.appbase.service.protocol.interactgame.phonenumber.PhoneNumberService;
import com.bytedance.minigame.merge.appbase.service.protocol.interaction.InteractionSdkService;
import com.bytedance.minigame.merge.appbase.service.protocol.log.AppLogService;
import com.bytedance.minigame.merge.appbase.service.protocol.log.CpLogService;
import com.bytedance.minigame.merge.appbase.service.protocol.media.AudioService;
import com.bytedance.minigame.merge.appbase.service.protocol.media.DocumentService;
import com.bytedance.minigame.merge.appbase.service.protocol.media.RecorderService;
import com.bytedance.minigame.merge.appbase.service.protocol.media.VideoService;
import com.bytedance.minigame.merge.appbase.service.protocol.menutoast.MiniGameMenuToastService;
import com.bytedance.minigame.merge.appbase.service.protocol.opendatacn.OpenDataService;
import com.bytedance.minigame.merge.appbase.service.protocol.performance.MiniProgramPerformanceService;
import com.bytedance.minigame.merge.appbase.service.protocol.permission.PermissionService;
import com.bytedance.minigame.merge.appbase.service.protocol.platform.PlatformService;
import com.bytedance.minigame.merge.appbase.service.protocol.rank.RankListService;
import com.bytedance.minigame.merge.appbase.service.protocol.render.RenderService;
import com.bytedance.minigame.merge.appbase.service.protocol.report.MonitorReportService;
import com.bytedance.minigame.merge.appbase.service.protocol.revisit.RevisitService;
import com.bytedance.minigame.merge.appbase.service.protocol.rtc.RtcCtxService;
import com.bytedance.minigame.merge.appbase.service.protocol.share.ShareService;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.ShortcutService;
import com.bytedance.minigame.merge.appbase.service.protocol.storage.StorageService;
import com.bytedance.minigame.merge.appbase.service.protocol.subscribe.MiniAppSubscribeMessageService;
import com.bytedance.minigame.merge.appbase.service.protocol.subscribe.feed.SubscribeFeedService;
import com.bytedance.minigame.merge.appbase.service.protocol.udpsocket.UdpSocketService;
import com.bytedance.minigame.merge.appbase.service.protocol.ui.ActivityEnterViewService;
import com.bytedance.minigame.merge.appbase.service.protocol.ui.CanvasService;
import com.bytedance.minigame.merge.appbase.service.protocol.ui.EProjectViewService;
import com.bytedance.minigame.merge.appbase.service.protocol.ui.TitleBarService;
import com.bytedance.minigame.merge.appbase.service.protocol.verify.FacialVerifyService;
import com.bytedance.minigame.merge.appbase.service.shortcut.MicroDownloadConfirmService;
import com.bytedance.minigame.merge.appbase.service.shortcut.ShortcutServiceImpl;
import com.bytedance.minigame.merge.appbase.ui.contextservice.MiniGameBasicUiService;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.DeviceOrientationService;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.ScreenOrientationService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.interactgame.business.account.AccountServiceImpl;
import com.minigame.merge.interactgame.business.ad.AdSiteServiceImpl;
import com.minigame.merge.interactgame.business.phonenumber.PhoneNumberServiceImpl;
import com.minigame.merge.launch.ui.MiniGameLaunchViewService;
import com.minigame.merge.launch.ui.MiniGameLaunchViewServiceImpl;
import com.minigame.merge.miniapp.GameRecordVideoService;
import com.minigame.merge.miniapp.HeartBeatPoint;
import com.minigame.merge.miniapp.WebViewManager;
import com.minigame.merge.miniapp.about.AppInfoFinderCtxServiceImpl;
import com.minigame.merge.miniapp.ad.AdApiServiceImpl;
import com.minigame.merge.miniapp.ad.GameAdManagerService;
import com.minigame.merge.miniapp.base.activity.ActivityServiceImpl;
import com.minigame.merge.miniapp.base.activity.ActivityServiceInterface;
import com.minigame.merge.miniapp.base.app.MiniProgramAppServiceImpl;
import com.minigame.merge.miniapp.base.file.FileServiceImpl;
import com.minigame.merge.miniapp.base.forebackground.ForeBackgroundServiceImpl;
import com.minigame.merge.miniapp.base.identifier.IdentifierServiceImpl;
import com.minigame.merge.miniapp.base.im.ImServiceImpl;
import com.minigame.merge.miniapp.base.launchoption.MiniAppLaunchInfoServiceImpl;
import com.minigame.merge.miniapp.base.lifecycle.LifeCycleServiceImpl;
import com.minigame.merge.miniapp.base.log.AppLogServiceImpl;
import com.minigame.merge.miniapp.base.path.MiniGamePathServiceImpl;
import com.minigame.merge.miniapp.base.performance.MiniProgramPerformanceServiceImpl;
import com.minigame.merge.miniapp.base.report.MonitorReportServiceImpl;
import com.minigame.merge.miniapp.base.storage.StorageServiceImpl;
import com.minigame.merge.miniapp.broadcast.AppbrandBroadcastServiceImpl;
import com.minigame.merge.miniapp.business.account.MiniAppPlatformServiceImpl;
import com.minigame.merge.miniapp.business.ad.InspireVideoAdBackupService;
import com.minigame.merge.miniapp.business.ad.InspireVideoAdBackupServiceImpl;
import com.minigame.merge.miniapp.business.ad.VideoAdInterceptor;
import com.minigame.merge.miniapp.business.app.SandboxAppServiceImpl;
import com.minigame.merge.miniapp.business.aweme.AwemeAbilityServiceImpl;
import com.minigame.merge.miniapp.business.aweme.AwemeServiceImpl;
import com.minigame.merge.miniapp.business.aweme.EProjectViewServiceImpl;
import com.minigame.merge.miniapp.business.cloud.LiteCloudServiceImpl;
import com.minigame.merge.miniapp.business.cloudgame.CloudMiniGameApiServiceImpl;
import com.minigame.merge.miniapp.business.cloudgame.CloudMiniGameUIServiceImpl;
import com.minigame.merge.miniapp.business.device.DeviceServiceCnImpl;
import com.minigame.merge.miniapp.business.device.DeviceServiceImpl;
import com.minigame.merge.miniapp.business.device.TmgDeviceInfoServiceImpl;
import com.minigame.merge.miniapp.business.extra.launchapp.LaunchExternalAppServiceImpl;
import com.minigame.merge.miniapp.business.favorite.FavoriteServiceImpl;
import com.minigame.merge.miniapp.business.gameclub.GameClubServiceImpl;
import com.minigame.merge.miniapp.business.gamegift.GameGiftNewServiceImpl;
import com.minigame.merge.miniapp.business.goldcoin.GoldCoinServiceImpl;
import com.minigame.merge.miniapp.business.host.HostInfoServiceImpl;
import com.minigame.merge.miniapp.business.host.HostRelatedServiceImpl;
import com.minigame.merge.miniapp.business.host.HostServiceImpl;
import com.minigame.merge.miniapp.business.host.MiniGameHostMethodServiceImpl;
import com.minigame.merge.miniapp.business.ime.ImeServiceImpl;
import com.minigame.merge.miniapp.business.launch.LaunchAppServiceImpl;
import com.minigame.merge.miniapp.business.media.AudioServiceImpl;
import com.minigame.merge.miniapp.business.media.ImageServiceImpl;
import com.minigame.merge.miniapp.business.media.RecorderServiceImpl;
import com.minigame.merge.miniapp.business.media.VideoServiceImpl;
import com.minigame.merge.miniapp.business.opendata.OpenDataServiceImpl;
import com.minigame.merge.miniapp.business.pay.PayServiceImpl;
import com.minigame.merge.miniapp.business.permission.JointAuthorizeServiceImpl;
import com.minigame.merge.miniapp.business.permission.PermissionServiceImpl;
import com.minigame.merge.miniapp.business.permission.UserPrivacyAgreementServiceImpl;
import com.minigame.merge.miniapp.business.preference.PreferenceServiceImpl;
import com.minigame.merge.miniapp.business.rank.RankServiceImpl;
import com.minigame.merge.miniapp.business.render.RenderServiceImpl;
import com.minigame.merge.miniapp.business.revisit.RevisitServiceImpl;
import com.minigame.merge.miniapp.business.route.AbsRecommendMiniGameService;
import com.minigame.merge.miniapp.business.route.AbsSidebarRevisitService;
import com.minigame.merge.miniapp.business.route.MiniAppAppRouterServiceImpl;
import com.minigame.merge.miniapp.business.route.MiniAppRouterServiceImpl;
import com.minigame.merge.miniapp.business.route.RecommendMiniGameServiceImpl;
import com.minigame.merge.miniapp.business.route.SidebarRevisitServiceImpl;
import com.minigame.merge.miniapp.business.setting.SettingServiceImpl;
import com.minigame.merge.miniapp.business.share.ShareServiceImpl;
import com.minigame.merge.miniapp.business.subscribe.MiniAppSubscribeServiceImpl;
import com.minigame.merge.miniapp.business.subscribe.feed.SubscribeFeedServiceImpl;
import com.minigame.merge.miniapp.business.system.SystemInfoService;
import com.minigame.merge.miniapp.business.udpsocket.UdpSocketServiceImpl;
import com.minigame.merge.miniapp.business.ui.ActivityEnterViewServiceImpl;
import com.minigame.merge.miniapp.business.ui.BdpTitleBarService;
import com.minigame.merge.miniapp.business.ui.BdpToastServiceImpl;
import com.minigame.merge.miniapp.business.ui.CanvasServiceImpl;
import com.minigame.merge.miniapp.business.ui.TitleBarServiceImpl;
import com.minigame.merge.miniapp.component.game.GameBannerManager;
import com.minigame.merge.miniapp.component.game.GameButtonManager;
import com.minigame.merge.miniapp.component.nativeview.NativeComponentService;
import com.minigame.merge.miniapp.customer.service.CustomerServiceManager;
import com.minigame.merge.miniapp.debug.DebugManager;
import com.minigame.merge.miniapp.debug.PerformanceService;
import com.minigame.merge.miniapp.debugv2.remote.MiniGameRemoteDebugManager;
import com.minigame.merge.miniapp.document.DocumentServiceImpl;
import com.minigame.merge.miniapp.domain.MiniAppDomainServiceImpl;
import com.minigame.merge.miniapp.event.MiniGameCoreEventService;
import com.minigame.merge.miniapp.event.crossprocess.EventReportServiceImpl;
import com.minigame.merge.miniapp.exit.AppBrandExitManager;
import com.minigame.merge.miniapp.exit.MiniapkExitService;
import com.minigame.merge.miniapp.exit.popup.ExitPopupCtxService;
import com.minigame.merge.miniapp.extraWeb.control.DebugWebViewControl;
import com.minigame.merge.miniapp.extraWeb.control.ModalWebViewControl;
import com.minigame.merge.miniapp.facialverify.FacialVerifyServiceImpl;
import com.minigame.merge.miniapp.fansgroup.FansGroupServiceImpl;
import com.minigame.merge.miniapp.favorite.FavoriteUtils;
import com.minigame.merge.miniapp.feedback.FeedbackLogHandler;
import com.minigame.merge.miniapp.feedback.FeedbackUploadHandler;
import com.minigame.merge.miniapp.feedback.msg.FeedBackRedDotTipsHelper;
import com.minigame.merge.miniapp.feedwidget.AwemeFeedWidgetServiceImpl;
import com.minigame.merge.miniapp.follow.FollowServiceImpl;
import com.minigame.merge.miniapp.game.PlayableMiniGameService;
import com.minigame.merge.miniapp.game.announcement.AncServiceImpl;
import com.minigame.merge.miniapp.game.directplay.ExternalAccessService;
import com.minigame.merge.miniapp.game.directplay.FeedDirectPlayCardService;
import com.minigame.merge.miniapp.game.directplay.FeedMiniGameEngineService;
import com.minigame.merge.miniapp.game.directplay.MiniGameViewService;
import com.minigame.merge.miniapp.game.follow.AwemeFollowServiceImpl;
import com.minigame.merge.miniapp.game.gift.PaidGiftService;
import com.minigame.merge.miniapp.game.health.AntiAddictionMgr;
import com.minigame.merge.miniapp.game.health.GameHealthService;
import com.minigame.merge.miniapp.game.health.util.HealthUtil;
import com.minigame.merge.miniapp.game.live.AbsGameLiveService;
import com.minigame.merge.miniapp.game.live.GameLiveServiceV2Impl;
import com.minigame.merge.miniapp.game.live.IGameLiveService;
import com.minigame.merge.miniapp.game.live.IGameLiveServiceV2;
import com.minigame.merge.miniapp.game.more.MoreGameManager;
import com.minigame.merge.miniapp.game.more.common.MGDataManager;
import com.minigame.merge.miniapp.game.more.common.MGUtil;
import com.minigame.merge.miniapp.game.social.room.InvitePanelService;
import com.minigame.merge.miniapp.game.social.room.InvitePanelServiceImpl;
import com.minigame.merge.miniapp.guide.ReenterGuideHelper;
import com.minigame.merge.miniapp.host.HostRelatedServiceCnImpl;
import com.minigame.merge.miniapp.inner.InnerServiceImpl;
import com.minigame.merge.miniapp.jsbridge.JscCoreService;
import com.minigame.merge.miniapp.jsbridge.MiniGameJsRuntimeService;
import com.minigame.merge.miniapp.keyboarddetect.KeyBoardHeightService;
import com.minigame.merge.miniapp.launch.LaunchScreenService;
import com.minigame.merge.miniapp.launchschedule.UrgentUITaskExecutor;
import com.minigame.merge.miniapp.livecast.MiniGameLiveCastService;
import com.minigame.merge.miniapp.log.CpLogServiceImpl;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.minigame.merge.miniapp.map.LocationServiceImpl;
import com.minigame.merge.miniapp.mix.MixEngineService;
import com.minigame.merge.miniapp.mix.UnityPluginLoadingService;
import com.minigame.merge.miniapp.monitor.MiniAppPerformanceDialog;
import com.minigame.merge.miniapp.monitor.MiniGameIdleManager;
import com.minigame.merge.miniapp.monitor.report.MonitorDataCollectService;
import com.minigame.merge.miniapp.monitor.timeline.GamePerfCollector;
import com.minigame.merge.miniapp.net.contextservice.CpDownloadServiceImpl;
import com.minigame.merge.miniapp.net.contextservice.CpRequestServiceImpl;
import com.minigame.merge.miniapp.net.contextservice.CpUploadServiceImpl;
import com.minigame.merge.miniapp.net.contextservice.GameAppDownloadService;
import com.minigame.merge.miniapp.net.impl.NetRequestServiceImpl;
import com.minigame.merge.miniapp.permission.contextservice.MiniGameAuthServiceImpl;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.minigame.merge.miniapp.popup.BdpPopupService;
import com.minigame.merge.miniapp.preload.PreloadManager;
import com.minigame.merge.miniapp.report.TimeLogger;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.minigame.merge.miniapp.report.timeline.MpTimeLineReporterImpl;
import com.minigame.merge.miniapp.report.usability.UsabilityReportService;
import com.minigame.merge.miniapp.scservice.AbsScCommonService;
import com.minigame.merge.miniapp.scservice.impl.ScCommonServiceStub;
import com.minigame.merge.miniapp.secrecy.MiniAppSecrecyService;
import com.minigame.merge.miniapp.secrecy.ui.SecrecyUIHelper;
import com.minigame.merge.miniapp.service.autojump.MiniGameAutoJumpService;
import com.minigame.merge.miniapp.service.suffixmeta.SuffixMetaServiceInterface;
import com.minigame.merge.miniapp.streamloader.FileAccessLogger;
import com.minigame.merge.miniapp.subscribe.SubscribeMsgService;
import com.minigame.merge.miniapp.subscribe.util.SubscribeMsgShowRecordUtil;
import com.minigame.merge.miniapp.suffixmeta.SuffixMetaService;
import com.minigame.merge.miniapp.titlemenu.MenuDialogService;
import com.minigame.merge.miniapp.titlemenu.MoreMenuHelperService;
import com.minigame.merge.miniapp.userrecord.AbsUserRecordContextService;
import com.minigame.merge.miniapp.userrecord.UserRecordContextService;
import com.minigame.merge.miniapp.util.UserIdRequester;
import com.minigame.merge.miniapp.util.WebviewSchemaUtil;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.SCAdFree;
import com.tt.miniapp.broadcast.AppbrandBroadcastService;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.permission.jointauth.JointAuthorizeService;
import java.util.HashMap;

/* renamed from: X.0JHD, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JHD extends AbsContextServiceFetcher {
    @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
    public final Class getContextServiceImplClass(String str) {
        str.getClass();
        switch (str.hashCode()) {
            case -2137956217:
                if (str.equals("com.minigame.merge.miniapp.feedback.msg.FeedBackRedDotTipsHelper")) {
                    return FeedBackRedDotTipsHelper.class;
                }
                return null;
            case -2101441142:
                if (str.equals("com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService")) {
                    return MiniGameAuthServiceImpl.class;
                }
                return null;
            case -2095763352:
                if (str.equals("com.minigame.merge.miniapp.extraWeb.control.ModalWebViewControl")) {
                    return ModalWebViewControl.class;
                }
                return null;
            case -2055093599:
                if (str.equals("com.minigame.merge.miniapp.business.route.AbsRecommendMiniGameService")) {
                    return RecommendMiniGameServiceImpl.class;
                }
                return null;
            case -1966129924:
                if (str.equals("com.minigame.merge.miniapp.exit.popup.ExitPopupCtxService")) {
                    return ExitPopupCtxService.class;
                }
                return null;
            case -1952412041:
                if (str.equals("com.minigame.merge.miniapp.game.more.MoreGameManager")) {
                    return MoreGameManager.class;
                }
                return null;
            case -1949372931:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceService")) {
                    return DeviceServiceImpl.class;
                }
                return null;
            case -1941773966:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.menutoast.MiniGameMenuToastService")) {
                    return MiniGameMenuToastService.class;
                }
                return null;
            case -1887317728:
                if (str.equals("com.minigame.merge.miniapp.business.ad.InspireVideoAdBackupService")) {
                    return InspireVideoAdBackupServiceImpl.class;
                }
                return null;
            case -1881107371:
                if (str.equals("com.minigame.merge.miniapp.favorite.FavoriteUtils")) {
                    return FavoriteUtils.class;
                }
                return null;
            case -1843981380:
                if (str.equals("com.bytedance.minigame.merge.app.minigame.business.social.share.record.GameRecordManager")) {
                    return GameRecordManager.class;
                }
                return null;
            case -1785183130:
                if (str.equals("com.minigame.merge.miniapp.report.gametimeline.GameTimeline")) {
                    return GameTimeline.class;
                }
                return null;
            case -1768107421:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.storage.StorageService")) {
                    return StorageServiceImpl.class;
                }
                return null;
            case -1756827488:
                if (str.equals("com.minigame.merge.miniapp.pkg.PkgSources")) {
                    return PkgSources.class;
                }
                return null;
            case -1743857194:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.ui.TitleBarService")) {
                    return TitleBarServiceImpl.class;
                }
                return null;
            case -1741335042:
                if (str.equals("com.minigame.merge.miniapp.component.nativeview.NativeComponentService")) {
                    return NativeComponentService.class;
                }
                return null;
            case -1732137403:
                if (str.equals("com.bytedance.minigame.merge.app.minigame.business.novel.NovelFMService")) {
                    return NovelFMService.class;
                }
                return null;
            case -1732083642:
                if (str.equals("com.minigame.merge.miniapp.WebViewManager")) {
                    return WebViewManager.class;
                }
                return null;
            case -1682088624:
                if (str.equals("com.bytedance.minigame.merge.appbase.route.contextservice.RouterService")) {
                    return MiniAppRouterServiceImpl.class;
                }
                return null;
            case -1676563109:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.share.ShareService")) {
                    return ShareServiceImpl.class;
                }
                return null;
            case -1675630521:
                if (str.equals("com.bytedance.bdp.appbase.ui.toast.BdpToastService")) {
                    return BdpToastServiceImpl.class;
                }
                return null;
            case -1667973123:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.cloud.LiteCloudService")) {
                    return LiteCloudServiceImpl.class;
                }
                return null;
            case -1653248829:
                if (str.equals("com.bytedance.minigame.merge.appbase.screen.UserScreenService")) {
                    return UserScreenServiceImpl.class;
                }
                return null;
            case -1640936070:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.media.DocumentService")) {
                    return DocumentServiceImpl.class;
                }
                return null;
            case -1628331851:
                if (str.equals("com.minigame.merge.miniapp.business.system.SystemInfoService")) {
                    return SystemInfoService.class;
                }
                return null;
            case -1579888232:
                if (str.equals("com.bytedance.bdp.appbase.service.protocol.preference.PreferenceService")) {
                    return PreferenceServiceImpl.class;
                }
                return null;
            case -1562621655:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.revisit.RevisitService")) {
                    return RevisitServiceImpl.class;
                }
                return null;
            case -1552312790:
                if (str.equals("com.minigame.merge.miniapp.business.ui.BdpTitleBarService")) {
                    return BdpTitleBarService.class;
                }
                return null;
            case -1535778412:
                if (str.equals("com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService")) {
                    return HostServiceImpl.class;
                }
                return null;
            case -1501566878:
                if (str.equals("com.minigame.merge.miniapp.feedback.FeedbackLogHandler")) {
                    return FeedbackLogHandler.class;
                }
                return null;
            case -1452597800:
                if (str.equals("com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService")) {
                    return ForeBackgroundServiceImpl.class;
                }
                return null;
            case -1450633936:
                if (str.equals("com.minigame.merge.miniapp.livecast.MiniGameLiveCastService")) {
                    return MiniGameLiveCastService.class;
                }
                return null;
            case -1428251971:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.im.ImService")) {
                    return ImServiceImpl.class;
                }
                return null;
            case -1421935944:
                if (str.equals("com.bytedance.minigame.merge.appbase.aweme.contextservice.AwemeAbilityService")) {
                    return AwemeAbilityServiceImpl.class;
                }
                return null;
            case -1405754493:
                if (str.equals("com.minigame.merge.miniapp.net.contextservice.GameAppDownloadService")) {
                    return GameAppDownloadService.class;
                }
                return null;
            case -1376061771:
                if (str.equals("com.bytedance.minigame.merge.app.miniapp.business.lifecycle.contextservice.LifeCycleManager")) {
                    return LifeCycleManager.class;
                }
                return null;
            case -1360339687:
                if (str.equals("com.bytedance.minigame.merge.app.minigame.basic.volume.VolumeControlService")) {
                    return VolumeControlService.class;
                }
                return null;
            case -1319149805:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedService")) {
                    return HostRelatedServiceImpl.class;
                }
                return null;
            case -1299665437:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.FollowService")) {
                    return FollowServiceImpl.class;
                }
                return null;
            case -1221584035:
                if (str.equals("com.minigame.merge.miniapp.subscribe.util.SubscribeMsgShowRecordUtil")) {
                    return SubscribeMsgShowRecordUtil.class;
                }
                return null;
            case -1171381411:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.gamegift.GameGiftService")) {
                    return GameGiftNewServiceImpl.class;
                }
                return null;
            case -1154158252:
                if (str.equals("com.minigame.merge.miniapp.userrecord.AbsUserRecordContextService")) {
                    return UserRecordContextService.class;
                }
                return null;
            case -1153103951:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.verify.FacialVerifyService")) {
                    return FacialVerifyServiceImpl.class;
                }
                return null;
            case -1150763619:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.permission.PermissionService")) {
                    return PermissionServiceImpl.class;
                }
                return null;
            case -1125341350:
                if (str.equals("com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService")) {
                    return UserPrivacyAgreementServiceImpl.class;
                }
                return null;
            case -1114628705:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.media.AudioService")) {
                    return AudioServiceImpl.class;
                }
                return null;
            case -1113168963:
                if (str.equals("com.tt.miniapp.jsbridge.JsRuntimeService")) {
                    return MiniGameJsRuntimeService.class;
                }
                return null;
            case -1102682516:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.rtc.RtcCtxService")) {
                    return RtcCtxService.class;
                }
                return null;
            case -1077111670:
                if (str.equals("com.bytedance.minigame.merge.appbase.location.contextservice.LocationService")) {
                    return LocationServiceImpl.class;
                }
                return null;
            case -1067361015:
                if (str.equals("com.minigame.merge.miniapp.service.autojump.MiniGameAutoJumpService")) {
                    return MiniGameAutoJumpService.class;
                }
                return null;
            case -1036743040:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.cloudgame.CloudMiniGameUIService")) {
                    return CloudMiniGameUIServiceImpl.class;
                }
                return null;
            case -1029046310:
                if (str.equals("com.bytedance.bdp.appbase.event.CoreEventService")) {
                    return MiniGameCoreEventService.class;
                }
                return null;
            case -1025981439:
                if (str.equals("com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager")) {
                    return LoadStateManager.class;
                }
                return null;
            case -1004360899:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.file.FileService")) {
                    return FileServiceImpl.class;
                }
                return null;
            case -968592812:
                if (str.equals("com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService")) {
                    return MiniAppStatusService.class;
                }
                return null;
            case -955022280:
                if (str.equals("com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService")) {
                    return FavoriteServiceImpl.class;
                }
                return null;
            case -949971822:
                if (str.equals("com.bytedance.bdp.appbase.service.protocol.ime.ImeService")) {
                    return ImeServiceImpl.class;
                }
                return null;
            case -928414084:
                if (str.equals("com.bytedance.minigame.merge.app.minigame.basic.interrupt.GameInterruptService")) {
                    return GameInterruptService.class;
                }
                return null;
            case -925750988:
                if (str.equals("com.bytedance.bdp.appbase.service.protocol.setting.SettingService")) {
                    return SettingServiceImpl.class;
                }
                return null;
            case -894335097:
                if (str.equals("com.minigame.merge.miniapp.debug.DebugManager")) {
                    return DebugManager.class;
                }
                return null;
            case -891979578:
                if (str.equals("com.minigame.merge.miniapp.HeartBeatPoint")) {
                    return HeartBeatPoint.class;
                }
                return null;
            case -861815635:
                if (str.equals("com.minigame.merge.miniapp.launch.LaunchScreenService")) {
                    return LaunchScreenService.class;
                }
                return null;
            case -803273327:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.udpsocket.UdpSocketService")) {
                    return UdpSocketServiceImpl.class;
                }
                return null;
            case -799426506:
                if (str.equals("com.minigame.merge.miniapp.business.ad.VideoAdInterceptor")) {
                    return VideoAdInterceptor.class;
                }
                return null;
            case -776410967:
                if (str.equals("com.bytedance.minigame.merge.app.minigame.business.social.share.record.MarkHelper")) {
                    return MarkHelper.class;
                }
                return null;
            case -761815199:
                if (str.equals("com.minigame.merge.miniapp.manager.UserInfoManager")) {
                    return UserInfoManager.class;
                }
                return null;
            case -761162233:
                if (str.equals("com.minigame.merge.launch.ui.MiniGameLaunchViewService")) {
                    return MiniGameLaunchViewServiceImpl.class;
                }
                return null;
            case -756426373:
                if (str.equals("com.bytedance.bdp.appbase.adsite.contextservice.AdSiteService")) {
                    return AdSiteServiceImpl.class;
                }
                return null;
            case -751128416:
                if (str.equals("com.minigame.merge.miniapp.game.directplay.MiniGameViewService")) {
                    return MiniGameViewService.class;
                }
                return null;
            case -744862575:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.AbsAppInfoFinderCtxService")) {
                    return AppInfoFinderCtxServiceImpl.class;
                }
                return null;
            case -741643448:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceServiceCn")) {
                    return DeviceServiceCnImpl.class;
                }
                return null;
            case -736718187:
                if (str.equals("com.minigame.merge.miniapp.keyboarddetect.KeyBoardHeightService")) {
                    return KeyBoardHeightService.class;
                }
                return null;
            case -687608098:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedServiceCn")) {
                    return HostRelatedServiceCnImpl.class;
                }
                return null;
            case -684887666:
                if (str.equals("com.minigame.merge.miniapp.extraWeb.control.DebugWebViewControl")) {
                    return DebugWebViewControl.class;
                }
                return null;
            case -656404894:
                if (str.equals("com.minigame.merge.miniapp.game.health.util.HealthUtil")) {
                    return HealthUtil.class;
                }
                return null;
            case -543287811:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.render.RenderService")) {
                    return RenderServiceImpl.class;
                }
                return null;
            case -543204419:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.calendar.CalendarServiceImpl")) {
                    return CalendarServiceImpl.class;
                }
                return null;
            case -506919733:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.ui.ActivityEnterViewService")) {
                    return ActivityEnterViewServiceImpl.class;
                }
                return null;
            case -503125492:
                if (str.equals("com.tt.miniapp.broadcast.AppbrandBroadcastService")) {
                    return AppbrandBroadcastServiceImpl.class;
                }
                return null;
            case -493797829:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.fansgroup.FansGroupService")) {
                    return FansGroupServiceImpl.class;
                }
                return null;
            case -489205917:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.subscribe.feed.SubscribeFeedService")) {
                    return SubscribeFeedServiceImpl.class;
                }
                return null;
            case -469063760:
                if (str.equals("com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.BridgeShareContextService")) {
                    return BridgeShareContextServiceImpl.class;
                }
                return null;
            case -461384787:
                if (str.equals("com.minigame.merge.miniapp.customer.service.CustomerServiceManager")) {
                    return CustomerServiceManager.class;
                }
                return null;
            case -427618814:
                if (str.equals("com.minigame.merge.miniapp.game.live.IGameLiveServiceV2")) {
                    return GameLiveServiceV2Impl.class;
                }
                return null;
            case -407548888:
                if (str.equals("com.minigame.merge.miniapp.secrecy.ui.SecrecyUIHelper")) {
                    return SecrecyUIHelper.class;
                }
                return null;
            case -399105974:
                if (str.equals("com.minigame.merge.miniapp.monitor.MiniGameIdleManager")) {
                    return MiniGameIdleManager.class;
                }
                return null;
            case -383934200:
                if (str.equals("com.minigame.merge.miniapp.subscribe.SubscribeMsgService")) {
                    return SubscribeMsgService.class;
                }
                return null;
            case -375975075:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.announcement.AnnouncementService")) {
                    return AncServiceImpl.class;
                }
                return null;
            case -359682435:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.goldcoin.GoldCoinService")) {
                    return GoldCoinServiceImpl.class;
                }
                return null;
            case -354559965:
                if (str.equals("com.bytedance.bdp.appbase.cpapi.contextservice.CpApiService")) {
                    return CpApiServiceImpl.class;
                }
                return null;
            case -351861729:
                if (str.equals("com.minigame.merge.miniapp.game.health.GameHealthService")) {
                    return AntiAddictionMgr.class;
                }
                return null;
            case -312539899:
                if (str.equals("com.minigame.merge.miniapp.titlemenu.MenuDialogService")) {
                    return MenuDialogService.class;
                }
                return null;
            case -262733319:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.shortcut.MicroDownloadConfirmService")) {
                    return MicroDownloadConfirmServiceImpl.class;
                }
                return null;
            case -225742885:
                if (str.equals("com.minigame.merge.miniapp.mix.MixEngineService")) {
                    return MixEngineService.class;
                }
                return null;
            case -164437483:
                if (str.equals("com.bytedance.minigame.merge.app.miniapp.business.apipermission.contextservice.ApiPermissionManager")) {
                    return ApiPermissionManager.class;
                }
                return null;
            case -153897457:
                if (str.equals("com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodCtxService")) {
                    return MiniGameHostMethodServiceImpl.class;
                }
                return null;
            case -145578366:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.feedwidget.AwemeFeedWidgetService")) {
                    return AwemeFeedWidgetServiceImpl.class;
                }
                return null;
            case -108070693:
                if (str.equals("com.minigame.merge.miniapp.preload.PreloadManager")) {
                    return PreloadManager.class;
                }
                return null;
            case -100278841:
                if (str.equals("com.minigame.merge.miniapp.service.suffixmeta.SuffixMetaServiceInterface")) {
                    return SuffixMetaService.class;
                }
                return null;
            case -87967040:
                if (str.equals("com.tt.miniapp.permission.jointauth.JointAuthorizeService")) {
                    return JointAuthorizeServiceImpl.class;
                }
                return null;
            case -85084310:
                if (str.equals("com.bytedance.bdp.appbase.service.protocol.device.DeviceInfoService")) {
                    return TmgDeviceInfoServiceImpl.class;
                }
                return null;
            case -46171496:
                if (str.equals("com.bytedance.bdp.appbase.service.protocol.path.PathService")) {
                    return MiniGamePathServiceImpl.class;
                }
                return null;
            case -42069571:
                if (str.equals("com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.SCAdFree")) {
                    return SCAdFree.class;
                }
                return null;
            case 13293616:
                if (str.equals("com.minigame.merge.miniapp.game.more.common.MGUtil")) {
                    return MGUtil.class;
                }
                return null;
            case 32706347:
                if (str.equals("com.minigame.merge.miniapp.monitor.timeline.GamePerfCollector")) {
                    return GamePerfCollector.class;
                }
                return null;
            case 71712735:
                if (str.equals("com.minigame.merge.miniapp.report.usability.UsabilityReportService")) {
                    return UsabilityReportService.class;
                }
                return null;
            case 93030672:
                if (str.equals("com.bytedance.bdp.appbase.request.contextservice.CpRequestService")) {
                    return CpRequestServiceImpl.class;
                }
                return null;
            case 120706693:
                if (str.equals("com.minigame.merge.miniapp.game.gift.PaidGiftService")) {
                    return PaidGiftService.class;
                }
                return null;
            case 131601378:
                if (str.equals("com.minigame.merge.miniapp.util.WebviewSchemaUtil")) {
                    return WebviewSchemaUtil.class;
                }
                return null;
            case 141727854:
                if (str.equals("com.bytedance.minigame.merge.app.minigame.business.social.share.record.PreEditManager")) {
                    return PreEditManager.class;
                }
                return null;
            case 153983093:
                if (str.equals("com.byted.mgl.merge.base.service.protocol.media.ImageService")) {
                    return ImageServiceImpl.class;
                }
                return null;
            case 169387238:
                if (str.equals("com.minigame.merge.miniapp.game.live.IGameLiveService")) {
                    return AbsGameLiveService.Stub.class;
                }
                return null;
            case 258193722:
                if (str.equals("com.bytedance.bdp.appbase.service.protocol.account.AccountService")) {
                    return AccountServiceImpl.class;
                }
                return null;
            case 259511879:
                if (str.equals("com.minigame.merge.miniapp.base.activity.ActivityServiceInterface")) {
                    return ActivityServiceImpl.class;
                }
                return null;
            case 285972520:
                if (str.equals("com.bytedance.bdp.appbase.service.protocol.inner.InnerService")) {
                    return InnerServiceImpl.class;
                }
                return null;
            case 324571482:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.media.VideoService")) {
                    return VideoServiceImpl.class;
                }
                return null;
            case 325920038:
                if (str.equals("com.bytedance.minigame.merge.app.miniapp.business.block.contextservice.BlockPageManager")) {
                    return BlockPageManager.class;
                }
                return null;
            case 408940316:
                if (str.equals("com.minigame.merge.miniapp.util.UserIdRequester")) {
                    return UserIdRequester.class;
                }
                return null;
            case 432335470:
                if (str.equals("com.bytedance.minigame.merge.app.minigame.business.social.center.festival.FestivalGuideService")) {
                    return FestivalGuideService.class;
                }
                return null;
            case 441797706:
                if (str.equals("com.bytedance.bdp.appbase.request.contextservice.CpUploadService")) {
                    return CpUploadServiceImpl.class;
                }
                return null;
            case 448296184:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.ui.EProjectViewService")) {
                    return EProjectViewServiceImpl.class;
                }
                return null;
            case 452339901:
                if (str.equals("com.minigame.merge.miniapp.mix.UnityPluginLoadingService")) {
                    return UnityPluginLoadingService.class;
                }
                return null;
            case 466534544:
                if (str.equals("com.minigame.merge.miniapp.component.game.GameButtonManager")) {
                    return GameButtonManager.class;
                }
                return null;
            case 479482809:
                if (str.equals("com.minigame.merge.miniapp.streamloader.FileAccessLogger")) {
                    return FileAccessLogger.class;
                }
                return null;
            case 483469556:
                if (str.equals("com.minigame.merge.miniapp.monitor.MiniAppPerformanceDialog")) {
                    return MiniAppPerformanceDialog.class;
                }
                return null;
            case 499861369:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.ui.CanvasService")) {
                    return CanvasServiceImpl.class;
                }
                return null;
            case 524164456:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.subscribe.MiniAppSubscribeMessageService")) {
                    return MiniAppSubscribeServiceImpl.class;
                }
                return null;
            case 531716950:
                if (str.equals("com.minigame.merge.miniapp.component.game.GameBannerManager")) {
                    return GameBannerManager.class;
                }
                return null;
            case 542554207:
                if (str.equals("com.minigame.merge.miniapp.launchschedule.UrgentUITaskExecutor")) {
                    return UrgentUITaskExecutor.class;
                }
                return null;
            case 550426443:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.report.MonitorReportService")) {
                    return MonitorReportServiceImpl.class;
                }
                return null;
            case 563571805:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.platform.PlatformService")) {
                    return MiniAppPlatformServiceImpl.class;
                }
                return null;
            case 585694238:
                if (str.equals("com.bytedance.minigame.merge.app.miniapp.business.debug.contextservice.SwitchManager")) {
                    return SwitchManager.class;
                }
                return null;
            case 598382164:
                if (str.equals("com.minigame.merge.miniapp.game.PlayableMiniGameService")) {
                    return PlayableMiniGameService.class;
                }
                return null;
            case 601204284:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.cloudgame.CloudMiniGameApiService")) {
                    return CloudMiniGameApiServiceImpl.class;
                }
                return null;
            case 636603796:
                if (str.equals("com.bytedance.minigame.merge.appbase.approute.contextservice.AppRouterService")) {
                    return MiniAppAppRouterServiceImpl.class;
                }
                return null;
            case 652317843:
                if (str.equals("com.bytedance.bdp.app.miniapp.temp.ReverseDepsContextService")) {
                    return MiniGameReverseDepsContextServiceImpl.class;
                }
                return null;
            case 678157691:
                if (str.equals("com.minigame.merge.miniapp.monitor.report.MonitorDataCollectService")) {
                    return MonitorDataCollectService.class;
                }
                return null;
            case 696548067:
                if (str.equals("com.bytedance.minigame.merge.cpapi.impl.handler.device.ScreenOrientationService")) {
                    return ScreenOrientationService.class;
                }
                return null;
            case 720533142:
                if (str.equals("com.bytedance.minigame.merge.app.minigame.business.social.share.record.RecordService")) {
                    return RecordService.class;
                }
                return null;
            case 751782282:
                if (str.equals("com.minigame.merge.miniapp.titlemenu.MoreMenuHelperService")) {
                    return MoreMenuHelperService.class;
                }
                return null;
            case 822395336:
                if (str.equals("com.tt.miniapp.debug.remote.RemoteDebugManager")) {
                    return MiniGameRemoteDebugManager.class;
                }
                return null;
            case 858322520:
                if (str.equals("com.bytedance.bdp.appbase.service.protocol.identifier.IdentifierService")) {
                    return IdentifierServiceImpl.class;
                }
                return null;
            case 881785983:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.account.AccountService")) {
                    return com.minigame.merge.miniapp.business.account.AccountServiceImpl.class;
                }
                return null;
            case 908520703:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.external.LaunchExternalAppService")) {
                    return LaunchExternalAppServiceImpl.class;
                }
                return null;
            case 908932133:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.interactgame.phonenumber.PhoneNumberService")) {
                    return PhoneNumberServiceImpl.class;
                }
                return null;
            case 912580551:
                if (str.equals("com.bytedance.minigame.merge.app.minigame.business.social.rank.RankService")) {
                    return RankService.class;
                }
                return null;
            case 914761643:
                if (str.equals("com.bytedance.minigame.merge.appbase.address.conetextservice.AddressService")) {
                    return AddressService.class;
                }
                return null;
            case 932304355:
                if (str.equals("com.bytedance.bdp.appbase.lifecycle.contextservice.LifecycleService")) {
                    return LifeCycleServiceImpl.class;
                }
                return null;
            case 977565413:
                if (str.equals("com.minigame.merge.miniapp.game.directplay.FeedMiniGameEngineService")) {
                    return FeedMiniGameEngineService.class;
                }
                return null;
            case 990207268:
                if (str.equals("com.bytedance.bdp.appbase.service.protocol.launch.LaunchTaskOptService")) {
                    return LaunchTaskOptimizer.class;
                }
                return null;
            case 1006706629:
                if (str.equals("com.minigame.merge.miniapp.report.TimeLogger")) {
                    return TimeLogger.class;
                }
                return null;
            case 1007284813:
                if (str.equals("com.bytedance.minigame.merge.cpapi.impl.handler.device.DeviceOrientationService")) {
                    return DeviceOrientationService.class;
                }
                return null;
            case 1011970121:
                if (str.equals("com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler")) {
                    return LaunchScheduler.class;
                }
                return null;
            case 1050001859:
                if (str.equals("com.minigame.merge.miniapp.game.directplay.FeedDirectPlayCardService")) {
                    return FeedDirectPlayCardService.class;
                }
                return null;
            case 1062038034:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.log.AppLogService")) {
                    return AppLogServiceImpl.class;
                }
                return null;
            case 1092140065:
                if (str.equals("com.bytedance.bdp.appbase.service.protocol.domains.DomainService")) {
                    return MiniAppDomainServiceImpl.class;
                }
                return null;
            case 1126662920:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.opendatacn.OpenDataService")) {
                    return OpenDataServiceImpl.class;
                }
                return null;
            case 1136980515:
                if (str.equals("com.bytedance.bdp.appbase.service.protocol.app.MiniProgramAppService")) {
                    return MiniProgramAppServiceImpl.class;
                }
                return null;
            case 1174410115:
                if (str.equals("com.minigame.merge.miniapp.popup.BdpPopupService")) {
                    return BdpPopupService.class;
                }
                return null;
            case 1185221643:
                if (str.equals("com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService")) {
                    return MpTimeLineReporterImpl.class;
                }
                return null;
            case 1213137790:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.AwemeFollowService")) {
                    return AwemeFollowServiceImpl.class;
                }
                return null;
            case 1219982493:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.gameclub.GameClubService")) {
                    return GameClubServiceImpl.class;
                }
                return null;
            case 1246857174:
                if (str.equals("com.minigame.merge.miniapp.ad.GameAdManagerService")) {
                    return GameAdManagerService.class;
                }
                return null;
            case 1249568331:
                if (str.equals("com.minigame.merge.miniapp.exit.AppBrandExitManager")) {
                    return AppBrandExitManager.class;
                }
                return null;
            case 1279381616:
                if (str.equals("com.minigame.merge.miniapp.exit.MiniapkExitService")) {
                    return MiniapkExitService.class;
                }
                return null;
            case 1294966371:
                if (str.equals("com.bytedance.bdp.appbase.request.contextservice.CpDownloadService")) {
                    return CpDownloadServiceImpl.class;
                }
                return null;
            case 1328946719:
                if (str.equals("com.minigame.merge.miniapp.secrecy.MiniAppSecrecyService")) {
                    return MiniAppSecrecyService.class;
                }
                return null;
            case 1372275675:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.game.AbsMinigameContextService")) {
                    return MinigameContextServiceImpl.class;
                }
                return null;
            case 1390849106:
                if (str.equals("com.minigame.merge.miniapp.debug.PerformanceService")) {
                    return PerformanceService.class;
                }
                return null;
            case 1457890771:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.ad.AdApiService")) {
                    return AdApiServiceImpl.class;
                }
                return null;
            case 1471304685:
                if (str.equals("com.bytedance.bdp.appbase.ui.contextservice.BasicUiService")) {
                    return MiniGameBasicUiService.class;
                }
                return null;
            case 1487719605:
                if (str.equals("com.minigame.merge.miniapp.game.more.common.MGDataManager")) {
                    return MGDataManager.class;
                }
                return null;
            case 1511215807:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.rank.RankListService")) {
                    return RankServiceImpl.class;
                }
                return null;
            case 1535090172:
                if (str.equals("com.bytedance.minigame.merge.app.miniapp.business.favoriteguide.contextservice.FavoriteGuideWidget")) {
                    return FavoriteGuideWidget.class;
                }
                return null;
            case 1584581517:
                if (str.equals("com.minigame.merge.miniapp.feedback.FeedbackUploadHandler")) {
                    return FeedbackUploadHandler.class;
                }
                return null;
            case 1668128575:
                if (str.equals("com.bytedance.minigame.merge.app.miniapp.business.autotest.contextservice.AutoTestManager")) {
                    return AutoTestManager.class;
                }
                return null;
            case 1668980619:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeService")) {
                    return AwemeServiceImpl.class;
                }
                return null;
            case 1684752998:
                if (str.equals("com.minigame.merge.miniapp.jsbridge.JscCoreService")) {
                    return JscCoreService.class;
                }
                return null;
            case 1745121334:
                if (str.equals("com.minigame.merge.miniapp.game.social.room.InvitePanelService")) {
                    return InvitePanelServiceImpl.class;
                }
                return null;
            case 1761664347:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.interaction.InteractionSdkService")) {
                    return InteractionSdkContextServiceImpl.class;
                }
                return null;
            case 1796792616:
                if (str.equals("com.bytedance.minigame.merge.appbase.pay.contextservice.PayService")) {
                    return PayServiceImpl.class;
                }
                return null;
            case 1865675025:
                if (str.equals("com.bytedance.bdp.appbase.service.protocol.launch.LaunchAppService")) {
                    return LaunchAppServiceImpl.class;
                }
                return null;
            case 1870074025:
                if (str.equals("com.minigame.merge.miniapp.guide.ReenterGuideHelper")) {
                    return ReenterGuideHelper.class;
                }
                return null;
            case 1876156755:
                if (str.equals("com.bytedance.bdp.appbase.service.protocol.request.NetRequestService")) {
                    return NetRequestServiceImpl.class;
                }
                return null;
            case 1880626590:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.performance.MiniProgramPerformanceService")) {
                    return MiniProgramPerformanceServiceImpl.class;
                }
                return null;
            case 1888272606:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.log.CpLogService")) {
                    return CpLogServiceImpl.class;
                }
                return null;
            case 1895733053:
                if (str.equals("com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService")) {
                    return SandboxAppServiceImpl.class;
                }
                return null;
            case 1897486687:
                if (str.equals("com.minigame.merge.miniapp.game.directplay.ExternalAccessService")) {
                    return ExternalAccessService.class;
                }
                return null;
            case 1911287087:
                if (str.equals("com.minigame.merge.miniapp.GameRecordVideoService")) {
                    return GameRecordVideoService.class;
                }
                return null;
            case 1912419563:
                if (str.equals("com.bytedance.minigame.merge.appbase.launchoption.contextservice.LaunchInfoService")) {
                    return MiniAppLaunchInfoServiceImpl.class;
                }
                return null;
            case 1969301623:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.media.RecorderService")) {
                    return RecorderServiceImpl.class;
                }
                return null;
            case 1987861667:
                if (str.equals("com.minigame.merge.miniapp.scservice.AbsScCommonService")) {
                    return ScCommonServiceStub.class;
                }
                return null;
            case 1989820232:
                if (str.equals("com.minigame.merge.miniapp.business.route.AbsSidebarRevisitService")) {
                    return SidebarRevisitServiceImpl.class;
                }
                return null;
            case 2011537066:
                if (str.equals("com.bytedance.bdp.appbase.service.protocol.host.HostInfoService")) {
                    return HostInfoServiceImpl.class;
                }
                return null;
            case 2104978828:
                if (str.equals("com.bytedance.bdp.appbase.service.protocol.event.EventReportService")) {
                    return EventReportServiceImpl.class;
                }
                return null;
            case 2132017917:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.shortcut.ShortcutService")) {
                    return ShortcutServiceImpl.class;
                }
                return null;
            default:
                return null;
        }
    }

    public static void preloadClass() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(InteractionSdkContextServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MinigameContextServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AutoTestManager.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(LaunchTaskOptimizer.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(UserScreenServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MiniGameReverseDepsContextServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GameInterruptService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(VolumeControlService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(NovelFMService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(FestivalGuideService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AddressService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CpApiServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(BridgeShareContextServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MicroDownloadConfirmServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CalendarServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MiniGameMenuToastService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(RtcCtxService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ShortcutServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MiniGameBasicUiService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(DeviceOrientationService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ScreenOrientationService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AccountServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AdSiteServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(PhoneNumberServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MiniGameLaunchViewServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MiniProgramAppServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(FileServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ForeBackgroundServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(IdentifierServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ImServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MiniAppLaunchInfoServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(LifeCycleServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AppLogServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MiniGamePathServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MiniProgramPerformanceServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MonitorReportServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(StorageServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(com.minigame.merge.miniapp.business.account.AccountServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MiniAppPlatformServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(InspireVideoAdBackupServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(VideoAdInterceptor.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SandboxAppServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AwemeAbilityServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AwemeServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(EProjectViewServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(LiteCloudServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CloudMiniGameApiServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CloudMiniGameUIServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(DeviceServiceCnImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(DeviceServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(TmgDeviceInfoServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(LaunchExternalAppServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(FavoriteServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GameClubServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GameGiftNewServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GoldCoinServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(HostInfoServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(HostRelatedServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(HostServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MiniGameHostMethodServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(LaunchAppServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AudioServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ImageServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(RecorderServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(VideoServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OpenDataServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(JointAuthorizeServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(PermissionServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(UserPrivacyAgreementServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(PreferenceServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(RankServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(RenderServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(RevisitServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MiniAppAppRouterServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MiniAppRouterServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(RecommendMiniGameServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SidebarRevisitServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SettingServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ShareServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MiniAppSubscribeServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SubscribeFeedServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SystemInfoService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(UdpSocketServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ActivityEnterViewServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(BdpTitleBarService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CanvasServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(NativeComponentService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MiniGameRemoteDebugManager.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(DocumentServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MiniAppDomainServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MiniGameCoreEventService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(EventReportServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MiniapkExitService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ExitPopupCtxService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(FacialVerifyServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(FansGroupServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(FeedBackRedDotTipsHelper.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AwemeFeedWidgetServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(FollowServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(PlayableMiniGameService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AncServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ExternalAccessService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(FeedDirectPlayCardService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(FeedMiniGameEngineService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MiniGameViewService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AwemeFollowServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(PaidGiftService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AbsGameLiveService.Stub.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GameLiveServiceV2Impl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MGDataManager.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(InvitePanelServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(HostRelatedServiceCnImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(JscCoreService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MiniGameJsRuntimeService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(KeyBoardHeightService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(LaunchScreenService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(UrgentUITaskExecutor.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MiniGameLiveCastService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CpLogServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(UserInfoManager.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(LocationServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MixEngineService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(UnityPluginLoadingService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MiniGameIdleManager.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MonitorDataCollectService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GamePerfCollector.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CpDownloadServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CpRequestServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CpUploadServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GameAppDownloadService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MiniGameAuthServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(PkgSources.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(BdpPopupService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GameTimeline.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MpTimeLineReporterImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(UsabilityReportService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MiniAppSecrecyService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MiniGameAutoJumpService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MoreMenuHelperService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(UserRecordContextService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(UserIdRequester.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SCAdFree.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ReenterGuideHelper.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GameRecordVideoService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MiniAppPerformanceDialog.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(NetRequestServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GameAdManagerService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AdApiServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(InnerServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(WebviewSchemaUtil.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ScCommonServiceStub.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(HeartBeatPoint.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(TitleBarServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(BdpToastServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ImeServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(PayServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ModalWebViewControl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(DebugWebViewControl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GameBannerManager.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GameButtonManager.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(FavoriteUtils.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AppInfoFinderCtxServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(HealthUtil.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AntiAddictionMgr.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MGUtil.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MoreGameManager.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SecrecyUIHelper.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(FeedbackUploadHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(FeedbackLogHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SubscribeMsgService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SubscribeMsgShowRecordUtil.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(WebViewManager.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SuffixMetaService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AppBrandExitManager.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(TimeLogger.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MenuDialogService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(PreloadManager.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(FileAccessLogger.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AppbrandBroadcastServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ActivityServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CustomerServiceManager.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(DebugManager.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(PerformanceService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(RankService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(RecordService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GameRecordManager.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MarkHelper.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(PreEditManager.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(FavoriteGuideWidget.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(LaunchScheduler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(LoadStateManager.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(LifeCycleManager.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiPermissionManager.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MiniAppStatusService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(BlockPageManager.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SwitchManager.class.getName());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.app.con5.se.apt.min60.fet.min118", "precla", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
    public final HashMap getContextServiceImplClassMap() {
        HashMap map = new HashMap();
        map.put(InteractionSdkService.class, InteractionSdkContextServiceImpl.class);
        map.put(AbsMinigameContextService.class, MinigameContextServiceImpl.class);
        map.put(AutoTestManager.class, AutoTestManager.class);
        map.put(LaunchTaskOptService.class, LaunchTaskOptimizer.class);
        map.put(UserScreenService.class, UserScreenServiceImpl.class);
        map.put(ReverseDepsContextService.class, MiniGameReverseDepsContextServiceImpl.class);
        map.put(GameInterruptService.class, GameInterruptService.class);
        map.put(VolumeControlService.class, VolumeControlService.class);
        map.put(NovelFMService.class, NovelFMService.class);
        map.put(FestivalGuideService.class, FestivalGuideService.class);
        map.put(AddressService.class, AddressService.class);
        map.put(CpApiService.class, CpApiServiceImpl.class);
        map.put(BridgeShareContextService.class, BridgeShareContextServiceImpl.class);
        map.put(MicroDownloadConfirmService.class, MicroDownloadConfirmServiceImpl.class);
        map.put(CalendarServiceImpl.class, CalendarServiceImpl.class);
        map.put(MiniGameMenuToastService.class, MiniGameMenuToastService.class);
        map.put(RtcCtxService.class, RtcCtxService.class);
        map.put(ShortcutService.class, ShortcutServiceImpl.class);
        map.put(BasicUiService.class, MiniGameBasicUiService.class);
        map.put(DeviceOrientationService.class, DeviceOrientationService.class);
        map.put(ScreenOrientationService.class, ScreenOrientationService.class);
        map.put(AccountService.class, AccountServiceImpl.class);
        map.put(AdSiteService.class, AdSiteServiceImpl.class);
        map.put(PhoneNumberService.class, PhoneNumberServiceImpl.class);
        map.put(MiniGameLaunchViewService.class, MiniGameLaunchViewServiceImpl.class);
        map.put(MiniProgramAppService.class, MiniProgramAppServiceImpl.class);
        map.put(FileService.class, FileServiceImpl.class);
        map.put(ForeBackgroundService.class, ForeBackgroundServiceImpl.class);
        map.put(IdentifierService.class, IdentifierServiceImpl.class);
        map.put(ImService.class, ImServiceImpl.class);
        map.put(LaunchInfoService.class, MiniAppLaunchInfoServiceImpl.class);
        map.put(LifecycleService.class, LifeCycleServiceImpl.class);
        map.put(AppLogService.class, AppLogServiceImpl.class);
        map.put(PathService.class, MiniGamePathServiceImpl.class);
        map.put(MiniProgramPerformanceService.class, MiniProgramPerformanceServiceImpl.class);
        map.put(MonitorReportService.class, MonitorReportServiceImpl.class);
        map.put(StorageService.class, StorageServiceImpl.class);
        map.put(com.bytedance.minigame.merge.appbase.service.protocol.account.AccountService.class, com.minigame.merge.miniapp.business.account.AccountServiceImpl.class);
        map.put(PlatformService.class, MiniAppPlatformServiceImpl.class);
        map.put(InspireVideoAdBackupService.class, InspireVideoAdBackupServiceImpl.class);
        map.put(VideoAdInterceptor.class, VideoAdInterceptor.class);
        map.put(SandboxAppService.class, SandboxAppServiceImpl.class);
        map.put(AwemeAbilityService.class, AwemeAbilityServiceImpl.class);
        map.put(AwemeService.class, AwemeServiceImpl.class);
        map.put(EProjectViewService.class, EProjectViewServiceImpl.class);
        map.put(LiteCloudService.class, LiteCloudServiceImpl.class);
        map.put(CloudMiniGameApiService.class, CloudMiniGameApiServiceImpl.class);
        map.put(CloudMiniGameUIService.class, CloudMiniGameUIServiceImpl.class);
        map.put(DeviceServiceCn.class, DeviceServiceCnImpl.class);
        map.put(DeviceService.class, DeviceServiceImpl.class);
        map.put(DeviceInfoService.class, TmgDeviceInfoServiceImpl.class);
        map.put(LaunchExternalAppService.class, LaunchExternalAppServiceImpl.class);
        map.put(FavoriteService.class, FavoriteServiceImpl.class);
        map.put(GameClubService.class, GameClubServiceImpl.class);
        map.put(GameGiftService.class, GameGiftNewServiceImpl.class);
        map.put(GoldCoinService.class, GoldCoinServiceImpl.class);
        map.put(HostInfoService.class, HostInfoServiceImpl.class);
        map.put(HostRelatedService.class, HostRelatedServiceImpl.class);
        map.put(HostService.class, HostServiceImpl.class);
        map.put(HostMethodCtxService.class, MiniGameHostMethodServiceImpl.class);
        map.put(LaunchAppService.class, LaunchAppServiceImpl.class);
        map.put(AudioService.class, AudioServiceImpl.class);
        map.put(ImageService.class, ImageServiceImpl.class);
        map.put(RecorderService.class, RecorderServiceImpl.class);
        map.put(VideoService.class, VideoServiceImpl.class);
        map.put(OpenDataService.class, OpenDataServiceImpl.class);
        map.put(JointAuthorizeService.class, JointAuthorizeServiceImpl.class);
        map.put(PermissionService.class, PermissionServiceImpl.class);
        map.put(UserPrivacyAgreementService.class, UserPrivacyAgreementServiceImpl.class);
        map.put(PreferenceService.class, PreferenceServiceImpl.class);
        map.put(RankListService.class, RankServiceImpl.class);
        map.put(RenderService.class, RenderServiceImpl.class);
        map.put(RevisitService.class, RevisitServiceImpl.class);
        map.put(AppRouterService.class, MiniAppAppRouterServiceImpl.class);
        map.put(RouterService.class, MiniAppRouterServiceImpl.class);
        map.put(AbsRecommendMiniGameService.class, RecommendMiniGameServiceImpl.class);
        map.put(AbsSidebarRevisitService.class, SidebarRevisitServiceImpl.class);
        map.put(SettingService.class, SettingServiceImpl.class);
        map.put(ShareService.class, ShareServiceImpl.class);
        map.put(MiniAppSubscribeMessageService.class, MiniAppSubscribeServiceImpl.class);
        map.put(SubscribeFeedService.class, SubscribeFeedServiceImpl.class);
        map.put(SystemInfoService.class, SystemInfoService.class);
        map.put(UdpSocketService.class, UdpSocketServiceImpl.class);
        map.put(ActivityEnterViewService.class, ActivityEnterViewServiceImpl.class);
        map.put(BdpTitleBarService.class, BdpTitleBarService.class);
        map.put(CanvasService.class, CanvasServiceImpl.class);
        map.put(NativeComponentService.class, NativeComponentService.class);
        map.put(RemoteDebugManager.class, MiniGameRemoteDebugManager.class);
        map.put(DocumentService.class, DocumentServiceImpl.class);
        map.put(DomainService.class, MiniAppDomainServiceImpl.class);
        map.put(CoreEventService.class, MiniGameCoreEventService.class);
        map.put(EventReportService.class, EventReportServiceImpl.class);
        map.put(MiniapkExitService.class, MiniapkExitService.class);
        map.put(ExitPopupCtxService.class, ExitPopupCtxService.class);
        map.put(FacialVerifyService.class, FacialVerifyServiceImpl.class);
        map.put(FansGroupService.class, FansGroupServiceImpl.class);
        map.put(FeedBackRedDotTipsHelper.class, FeedBackRedDotTipsHelper.class);
        map.put(AwemeFeedWidgetService.class, AwemeFeedWidgetServiceImpl.class);
        map.put(FollowService.class, FollowServiceImpl.class);
        map.put(PlayableMiniGameService.class, PlayableMiniGameService.class);
        map.put(AnnouncementService.class, AncServiceImpl.class);
        map.put(ExternalAccessService.class, ExternalAccessService.class);
        map.put(FeedDirectPlayCardService.class, FeedDirectPlayCardService.class);
        map.put(FeedMiniGameEngineService.class, FeedMiniGameEngineService.class);
        map.put(MiniGameViewService.class, MiniGameViewService.class);
        map.put(AwemeFollowService.class, AwemeFollowServiceImpl.class);
        map.put(PaidGiftService.class, PaidGiftService.class);
        map.put(IGameLiveService.class, AbsGameLiveService.Stub.class);
        map.put(IGameLiveServiceV2.class, GameLiveServiceV2Impl.class);
        map.put(MGDataManager.class, MGDataManager.class);
        map.put(InvitePanelService.class, InvitePanelServiceImpl.class);
        map.put(HostRelatedServiceCn.class, HostRelatedServiceCnImpl.class);
        map.put(JscCoreService.class, JscCoreService.class);
        map.put(JsRuntimeService.class, MiniGameJsRuntimeService.class);
        map.put(KeyBoardHeightService.class, KeyBoardHeightService.class);
        map.put(LaunchScreenService.class, LaunchScreenService.class);
        map.put(UrgentUITaskExecutor.class, UrgentUITaskExecutor.class);
        map.put(MiniGameLiveCastService.class, MiniGameLiveCastService.class);
        map.put(CpLogService.class, CpLogServiceImpl.class);
        map.put(UserInfoManager.class, UserInfoManager.class);
        map.put(LocationService.class, LocationServiceImpl.class);
        map.put(MixEngineService.class, MixEngineService.class);
        map.put(UnityPluginLoadingService.class, UnityPluginLoadingService.class);
        map.put(MiniGameIdleManager.class, MiniGameIdleManager.class);
        map.put(MonitorDataCollectService.class, MonitorDataCollectService.class);
        map.put(GamePerfCollector.class, GamePerfCollector.class);
        map.put(CpDownloadService.class, CpDownloadServiceImpl.class);
        map.put(CpRequestService.class, CpRequestServiceImpl.class);
        map.put(CpUploadService.class, CpUploadServiceImpl.class);
        map.put(GameAppDownloadService.class, GameAppDownloadService.class);
        map.put(AuthorizationService.class, MiniGameAuthServiceImpl.class);
        map.put(PkgSources.class, PkgSources.class);
        map.put(BdpPopupService.class, BdpPopupService.class);
        map.put(GameTimeline.class, GameTimeline.class);
        map.put(MpTimeLineReporterService.class, MpTimeLineReporterImpl.class);
        map.put(UsabilityReportService.class, UsabilityReportService.class);
        map.put(MiniAppSecrecyService.class, MiniAppSecrecyService.class);
        map.put(MiniGameAutoJumpService.class, MiniGameAutoJumpService.class);
        map.put(MoreMenuHelperService.class, MoreMenuHelperService.class);
        map.put(AbsUserRecordContextService.class, UserRecordContextService.class);
        map.put(UserIdRequester.class, UserIdRequester.class);
        map.put(SCAdFree.class, SCAdFree.class);
        map.put(ReenterGuideHelper.class, ReenterGuideHelper.class);
        map.put(GameRecordVideoService.class, GameRecordVideoService.class);
        map.put(MiniAppPerformanceDialog.class, MiniAppPerformanceDialog.class);
        map.put(NetRequestService.class, NetRequestServiceImpl.class);
        map.put(GameAdManagerService.class, GameAdManagerService.class);
        map.put(AdApiService.class, AdApiServiceImpl.class);
        map.put(InnerService.class, InnerServiceImpl.class);
        map.put(WebviewSchemaUtil.class, WebviewSchemaUtil.class);
        map.put(AbsScCommonService.class, ScCommonServiceStub.class);
        map.put(HeartBeatPoint.class, HeartBeatPoint.class);
        map.put(TitleBarService.class, TitleBarServiceImpl.class);
        map.put(BdpToastService.class, BdpToastServiceImpl.class);
        map.put(ImeService.class, ImeServiceImpl.class);
        map.put(PayService.class, PayServiceImpl.class);
        map.put(ModalWebViewControl.class, ModalWebViewControl.class);
        map.put(DebugWebViewControl.class, DebugWebViewControl.class);
        map.put(GameBannerManager.class, GameBannerManager.class);
        map.put(GameButtonManager.class, GameButtonManager.class);
        map.put(FavoriteUtils.class, FavoriteUtils.class);
        map.put(AbsAppInfoFinderCtxService.class, AppInfoFinderCtxServiceImpl.class);
        map.put(HealthUtil.class, HealthUtil.class);
        map.put(GameHealthService.class, AntiAddictionMgr.class);
        map.put(MGUtil.class, MGUtil.class);
        map.put(MoreGameManager.class, MoreGameManager.class);
        map.put(SecrecyUIHelper.class, SecrecyUIHelper.class);
        map.put(FeedbackUploadHandler.class, FeedbackUploadHandler.class);
        map.put(FeedbackLogHandler.class, FeedbackLogHandler.class);
        map.put(SubscribeMsgService.class, SubscribeMsgService.class);
        map.put(SubscribeMsgShowRecordUtil.class, SubscribeMsgShowRecordUtil.class);
        map.put(WebViewManager.class, WebViewManager.class);
        map.put(SuffixMetaServiceInterface.class, SuffixMetaService.class);
        map.put(AppBrandExitManager.class, AppBrandExitManager.class);
        map.put(TimeLogger.class, TimeLogger.class);
        map.put(MenuDialogService.class, MenuDialogService.class);
        map.put(PreloadManager.class, PreloadManager.class);
        map.put(FileAccessLogger.class, FileAccessLogger.class);
        map.put(AppbrandBroadcastService.class, AppbrandBroadcastServiceImpl.class);
        map.put(ActivityServiceInterface.class, ActivityServiceImpl.class);
        map.put(CustomerServiceManager.class, CustomerServiceManager.class);
        map.put(DebugManager.class, DebugManager.class);
        map.put(PerformanceService.class, PerformanceService.class);
        map.put(RankService.class, RankService.class);
        map.put(RecordService.class, RecordService.class);
        map.put(GameRecordManager.class, GameRecordManager.class);
        map.put(MarkHelper.class, MarkHelper.class);
        map.put(PreEditManager.class, PreEditManager.class);
        map.put(FavoriteGuideWidget.class, FavoriteGuideWidget.class);
        map.put(LaunchScheduler.class, LaunchScheduler.class);
        map.put(LoadStateManager.class, LoadStateManager.class);
        map.put(LifeCycleManager.class, LifeCycleManager.class);
        map.put(ApiPermissionManager.class, ApiPermissionManager.class);
        map.put(MiniAppStatusService.class, MiniAppStatusService.class);
        map.put(BlockPageManager.class, BlockPageManager.class);
        map.put(SwitchManager.class, SwitchManager.class);
        return map;
    }
}
