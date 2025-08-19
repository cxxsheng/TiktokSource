package X;

import com.bytedance.bdp.app.miniapp.business.apipermission.contextservice.ApiPermissionManager;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.business.block.contextservice.BlockPageManager;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchTaskOptimizer;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.bdp.app.miniapp.business.lifecycle.contextservice.LifeCycleManager;
import com.bytedance.bdp.app.miniapp.business.net.contextservice.CpDownloadServiceImpl;
import com.bytedance.bdp.app.miniapp.business.net.contextservice.CpRequestServiceImpl;
import com.bytedance.bdp.app.miniapp.business.net.contextservice.CpUploadServiceImpl;
import com.bytedance.bdp.app.miniapp.business.net.impl.NetRequestServiceImpl;
import com.bytedance.bdp.app.miniapp.business.screen.UserScreenServiceImpl;
import com.bytedance.bdp.app.miniapp.business.security.SecurityCheckRequestAdapter;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.base.MiniAppPkgSourcesImpl;
import com.bytedance.bdp.app.miniapp.render.renderer.webview.TTWebViewService;
import com.bytedance.bdp.app.miniapp.sandbox.service.MiniAppSandboxService;
import com.bytedance.bdp.app.miniapp.temp.MiniAppReverseDepsContextServiceImpl;
import com.bytedance.bdp.app.miniapp.temp.ReverseDepsContextService;
import com.bytedance.bdp.appbase.adsite.contextservice.AdSiteService;
import com.bytedance.bdp.appbase.approute.contextservice.AppRouterService;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.base.log.diagnose.RuntimeContextLogService;
import com.bytedance.bdp.appbase.change.BreakingChangeService;
import com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher;
import com.bytedance.bdp.appbase.event.CoreEventService;
import com.bytedance.bdp.appbase.launchoption.contextservice.LaunchInfoService;
import com.bytedance.bdp.appbase.lifecycle.contextservice.LifecycleService;
import com.bytedance.bdp.appbase.location.contextservice.LocationService;
import com.bytedance.bdp.appbase.mock.MockService;
import com.bytedance.bdp.appbase.request.contextservice.CpDownloadService;
import com.bytedance.bdp.appbase.request.contextservice.CpRequestService;
import com.bytedance.bdp.appbase.request.contextservice.CpUploadService;
import com.bytedance.bdp.appbase.route.contextservice.RouterService;
import com.bytedance.bdp.appbase.screen.UserScreenService;
import com.bytedance.bdp.appbase.service.protocol.ad.AdApiService;
import com.bytedance.bdp.appbase.service.protocol.api.CpApiStateService;
import com.bytedance.bdp.appbase.service.protocol.app.MiniProgramAppService;
import com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService;
import com.bytedance.bdp.appbase.service.protocol.autotest.AutoTestService;
import com.bytedance.bdp.appbase.service.protocol.canvas.CanvasServiceCn;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceInfoService;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceServiceCn;
import com.bytedance.bdp.appbase.service.protocol.domains.DomainService;
import com.bytedance.bdp.appbase.service.protocol.event.EventReportService;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.bdp.appbase.service.protocol.external.LaunchExternalAppService;
import com.bytedance.bdp.appbase.service.protocol.file.DocumentService;
import com.bytedance.bdp.appbase.service.protocol.file.FileService;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodCtxService;
import com.bytedance.bdp.appbase.service.protocol.identifier.IdentifierService;
import com.bytedance.bdp.appbase.service.protocol.im.ImService;
import com.bytedance.bdp.appbase.service.protocol.ime.ImeService;
import com.bytedance.bdp.appbase.service.protocol.inner.InnerService;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchAppService;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchTaskOptService;
import com.bytedance.bdp.appbase.service.protocol.locate.LocateReporterService;
import com.bytedance.bdp.appbase.service.protocol.log.AppLogService;
import com.bytedance.bdp.appbase.service.protocol.media.AudioService;
import com.bytedance.bdp.appbase.service.protocol.media.BackgroundAudioService;
import com.bytedance.bdp.appbase.service.protocol.media.ImageService;
import com.bytedance.bdp.appbase.service.protocol.media.MediaService;
import com.bytedance.bdp.appbase.service.protocol.media.RecorderService;
import com.bytedance.bdp.appbase.service.protocol.media.StreamAudioService;
import com.bytedance.bdp.appbase.service.protocol.media.VideoService;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.appbase.service.protocol.performance.MiniProgramPerformanceService;
import com.bytedance.bdp.appbase.service.protocol.permission.PermissionService;
import com.bytedance.bdp.appbase.service.protocol.permission.SafeCheckService;
import com.bytedance.bdp.appbase.service.protocol.preference.PreferenceService;
import com.bytedance.bdp.appbase.service.protocol.report.MonitorReportService;
import com.bytedance.bdp.appbase.service.protocol.request.NetRequestService;
import com.bytedance.bdp.appbase.service.protocol.route.RouteService;
import com.bytedance.bdp.appbase.service.protocol.setting.SettingService;
import com.bytedance.bdp.appbase.service.protocol.skeleton.SkeletonService;
import com.bytedance.bdp.appbase.service.protocol.storage.StorageService;
import com.bytedance.bdp.appbase.service.protocol.ui.CanvasService;
import com.bytedance.bdp.appbase.service.protocol.ui.PullDownRefreshService;
import com.bytedance.bdp.appbase.service.protocol.ui.TabBarService;
import com.bytedance.bdp.appbase.service.protocol.ui.TitleBarService;
import com.bytedance.bdp.appbase.service.protocol.ui.component.InputComponentService;
import com.bytedance.bdp.appbase.ui.AlertBeforeUnloadConfigService;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.appbase.ui.toast.BdpToastService;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.ad.AdApiServiceImpl;
import com.tt.miniapp.ad.MiniAppAdManagerService;
import com.tt.miniapp.ad.context.AdContextService;
import com.tt.miniapp.annie.AnnieMessengingService;
import com.tt.miniapp.base.activity.ActivityServiceImpl;
import com.tt.miniapp.base.activity.ActivityServiceInterface;
import com.tt.miniapp.base.app.MiniProgramAppServiceImpl;
import com.tt.miniapp.base.file.FileServiceImpl;
import com.tt.miniapp.base.file.document.DocumentServiceImpl;
import com.tt.miniapp.base.forebackground.ForeBackgroundServiceImpl;
import com.tt.miniapp.base.identifier.IdentifierServiceImpl;
import com.tt.miniapp.base.im.ImServiceImpl;
import com.tt.miniapp.base.launchoption.MiniAppLaunchInfoServiceImpl;
import com.tt.miniapp.base.lifecycle.LifeCycleServiceImpl;
import com.tt.miniapp.base.log.AppLogServiceImpl;
import com.tt.miniapp.base.path.PathServiceImpl;
import com.tt.miniapp.base.performance.MiniProgramPerformanceServiceImpl;
import com.tt.miniapp.base.report.MonitorReportServiceImpl;
import com.tt.miniapp.base.route.RouteServiceImpl;
import com.tt.miniapp.base.storage.StorageServiceImpl;
import com.tt.miniapp.broadcast.AppbrandBroadcastService;
import com.tt.miniapp.broadcast.AppbrandBroadcastServiceImpl;
import com.tt.miniapp.business.ad.site.AdSiteServiceImpl;
import com.tt.miniapp.business.api.CpApiStateServiceImpl;
import com.tt.miniapp.business.app.SandboxAppServiceImpl;
import com.tt.miniapp.business.component.video.MediaServiceImpl;
import com.tt.miniapp.business.device.TmaDeviceInfoServiceImpl;
import com.tt.miniapp.business.extra.launchapp.LaunchExternalAppServiceImpl;
import com.tt.miniapp.business.host.HostInfoServiceImpl;
import com.tt.miniapp.business.host.MiniAppHostMethodServiceImpl;
import com.tt.miniapp.business.ime.ImeServiceImpl;
import com.tt.miniapp.business.launch.LaunchAppServiceImpl;
import com.tt.miniapp.business.media.AudioServiceImpl;
import com.tt.miniapp.business.media.BackgroundAudioServiceImpl;
import com.tt.miniapp.business.media.ImageServiceImpl;
import com.tt.miniapp.business.media.RecorderServiceImpl;
import com.tt.miniapp.business.media.StreamAudioServiceImpl;
import com.tt.miniapp.business.media.VideoServiceImpl;
import com.tt.miniapp.business.permission.PermissionServiceImpl;
import com.tt.miniapp.business.permission.SafeCheckServiceImpl;
import com.tt.miniapp.business.preference.PreferenceServiceImpl;
import com.tt.miniapp.business.route.MiniAppAppRouterServiceImpl;
import com.tt.miniapp.business.route.MiniAppRouterServiceImpl;
import com.tt.miniapp.business.setting.SettingServiceImpl;
import com.tt.miniapp.business.skeleton.SkeletonServiceImpl;
import com.tt.miniapp.business.ui.BdpTitleBarService;
import com.tt.miniapp.business.ui.BdpToastServiceImpl;
import com.tt.miniapp.business.ui.CanvasServiceCnImpl;
import com.tt.miniapp.business.ui.CanvasServiceImpl;
import com.tt.miniapp.business.ui.InnerConfigNaviToolStatusUiService;
import com.tt.miniapp.business.ui.InnerConfigNaviToolStatusUiServiceImpl;
import com.tt.miniapp.business.ui.MiniAppBasicUiService;
import com.tt.miniapp.business.ui.PullDownRefreshServiceImpl;
import com.tt.miniapp.business.ui.TabBarServiceImpl;
import com.tt.miniapp.business.ui.TitleBarServiceImpl;
import com.tt.miniapp.business.ui.compoment.InputComponentServiceImpl;
import com.tt.miniapp.card.MiniAppCardService;
import com.tt.miniapp.change.BreakingChangeServiceImpl;
import com.tt.miniapp.cloud.CallContainerService;
import com.tt.miniapp.component.nativeview.AdContainerService;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.bgplay.BackgroundPlayService;
import com.tt.miniapp.component.nativeview.canvas.CanvasRendererService;
import com.tt.miniapp.component.webcomponent.WebComponentService;
import com.tt.miniapp.debug.MiniAppPushDebugService;
import com.tt.miniapp.debug.PerformanceService;
import com.tt.miniapp.debug.autotest.AutoTestServiceImpl;
import com.tt.miniapp.debug.console.ConsoleService;
import com.tt.miniapp.debug.remote.MiniAppRemoteDebugManager;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.device.DeviceServiceCnImpl;
import com.tt.miniapp.domain.MiniAppDomainServiceImpl;
import com.tt.miniapp.event.MiniAppCoreEventService;
import com.tt.miniapp.event.crossprocess.EventReportServiceImpl;
import com.tt.miniapp.exit.AppBrandExitManager;
import com.tt.miniapp.extraWeb.control.DebugWebViewControl;
import com.tt.miniapp.extraWeb.control.ModalWebViewControl;
import com.tt.miniapp.guide.ReenterGuideHelper;
import com.tt.miniapp.guide.RevisitGuideService;
import com.tt.miniapp.guide.sidebar.RewardVideoAdSidebarRevisitService;
import com.tt.miniapp.inner.InnerServiceImpl;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.jsbridge.JscCoreService;
import com.tt.miniapp.jsbridge.MiniAppJsRuntimeService;
import com.tt.miniapp.keyboarddetect.KeyBoardHeightService;
import com.tt.miniapp.lineup.LineUpService;
import com.tt.miniapp.livecast.MiniAppLiveCastService;
import com.tt.miniapp.liveplayer.liveaudit.LiveAuditManager;
import com.tt.miniapp.locate.LocateReporterImpl;
import com.tt.miniapp.manager.basebundle.prettrequest.PrefetchService;
import com.tt.miniapp.map.LocationServiceImpl;
import com.tt.miniapp.mock.MockServiceImpl;
import com.tt.miniapp.monitor.performance.MiniAppPerformanceDialog;
import com.tt.miniapp.page.AlertBeforeUnloadConfigServiceImpl;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.pagecontainer.PageContainerService;
import com.tt.miniapp.permission.contextservice.MiniAppAuthServiceImpl;
import com.tt.miniapp.popup.BdpPopupService;
import com.tt.miniapp.preload.PreloadManager;
import com.tt.miniapp.report.analysis.RuntimeContextLogServiceImpl;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.report.pagetimeline.PerfCollector;
import com.tt.miniapp.report.timeline.MpTimeLineReporterImpl;
import com.tt.miniapp.report.usability.UsabilityReportService;
import com.tt.miniapp.rtc.MiniAppRtcService;
import com.tt.miniapp.secrecy.ui.MiniAppSecrecyUIHelper;
import com.tt.miniapp.secrecy.ui.SecrecyUIHelper;
import com.tt.miniapp.service.audiocross.AudioCrossServiceImpl;
import com.tt.miniapp.service.suffixmeta.SuffixMetaServiceInterface;
import com.tt.miniapp.share.MiniAppShareContextService;
import com.tt.miniapp.signature.SignatureContextService;
import com.tt.miniapp.stoploss.StopLossService;
import com.tt.miniapp.streamloader.FileAccessLogger;
import com.tt.miniapp.suffixmeta.SuffixMetaService;
import com.tt.miniapp.titlemenu.MenuService;
import com.tt.miniapp.trade.TradeEvaluationContextService;
import com.tt.miniapp.userecord.UsedRecordContextService;
import com.tt.miniapp.util.PictureService;
import com.tt.miniapp.util.WebviewSchemaUtil;
import com.tt.miniapp.video.feature.VideoFeatureCenter;
import java.util.HashMap;

/* renamed from: X.0JHE, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JHE extends AbsContextServiceFetcher {
    public static final /* synthetic */ int LIZ = 0;

    @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
    public final HashMap getContextServiceImplClassMap() {
        HashMap map = new HashMap();
        map.put(BlockPageManager.class, BlockPageManager.class);
        map.put(LaunchTaskOptService.class, LaunchTaskOptimizer.class);
        map.put(CpDownloadService.class, CpDownloadServiceImpl.class);
        map.put(CpRequestService.class, CpRequestServiceImpl.class);
        map.put(CpUploadService.class, CpUploadServiceImpl.class);
        map.put(UserScreenService.class, UserScreenServiceImpl.class);
        map.put(SecurityCheckRequestAdapter.class, SecurityCheckRequestAdapter.class);
        map.put(AbsPkgSource.class, MiniAppPkgSourcesImpl.class);
        map.put(TTWebViewService.class, TTWebViewService.class);
        map.put(MiniAppSandboxService.class, MiniAppSandboxService.class);
        map.put(ReverseDepsContextService.class, MiniAppReverseDepsContextServiceImpl.class);
        map.put(AnnieMessengingService.class, AnnieMessengingService.class);
        map.put(MiniProgramAppService.class, MiniProgramAppServiceImpl.class);
        map.put(FileService.class, FileServiceImpl.class);
        map.put(DocumentService.class, DocumentServiceImpl.class);
        map.put(ForeBackgroundService.class, ForeBackgroundServiceImpl.class);
        map.put(IdentifierService.class, IdentifierServiceImpl.class);
        map.put(ImService.class, ImServiceImpl.class);
        map.put(LaunchInfoService.class, MiniAppLaunchInfoServiceImpl.class);
        map.put(LifecycleService.class, LifeCycleServiceImpl.class);
        map.put(AppLogService.class, AppLogServiceImpl.class);
        map.put(PathService.class, PathServiceImpl.class);
        map.put(MiniProgramPerformanceService.class, MiniProgramPerformanceServiceImpl.class);
        map.put(MonitorReportService.class, MonitorReportServiceImpl.class);
        map.put(RouteService.class, RouteServiceImpl.class);
        map.put(StorageService.class, StorageServiceImpl.class);
        map.put(AdSiteService.class, AdSiteServiceImpl.class);
        map.put(CpApiStateService.class, CpApiStateServiceImpl.class);
        map.put(SandboxAppService.class, SandboxAppServiceImpl.class);
        map.put(DeviceInfoService.class, TmaDeviceInfoServiceImpl.class);
        map.put(LaunchExternalAppService.class, LaunchExternalAppServiceImpl.class);
        map.put(HostInfoService.class, HostInfoServiceImpl.class);
        map.put(HostMethodCtxService.class, MiniAppHostMethodServiceImpl.class);
        map.put(ImeService.class, ImeServiceImpl.class);
        map.put(LaunchAppService.class, LaunchAppServiceImpl.class);
        map.put(AudioService.class, AudioServiceImpl.class);
        map.put(BackgroundAudioService.class, BackgroundAudioServiceImpl.class);
        map.put(ImageService.class, ImageServiceImpl.class);
        map.put(RecorderService.class, RecorderServiceImpl.class);
        map.put(StreamAudioService.class, StreamAudioServiceImpl.class);
        map.put(VideoService.class, VideoServiceImpl.class);
        map.put(PermissionService.class, PermissionServiceImpl.class);
        map.put(SafeCheckService.class, SafeCheckServiceImpl.class);
        map.put(PreferenceService.class, PreferenceServiceImpl.class);
        map.put(AppRouterService.class, MiniAppAppRouterServiceImpl.class);
        map.put(RouterService.class, MiniAppRouterServiceImpl.class);
        map.put(SettingService.class, SettingServiceImpl.class);
        map.put(SkeletonService.class, SkeletonServiceImpl.class);
        map.put(BdpTitleBarService.class, BdpTitleBarService.class);
        map.put(CanvasServiceCn.class, CanvasServiceCnImpl.class);
        map.put(CanvasService.class, CanvasServiceImpl.class);
        map.put(InnerConfigNaviToolStatusUiService.class, InnerConfigNaviToolStatusUiServiceImpl.class);
        map.put(BasicUiService.class, MiniAppBasicUiService.class);
        map.put(MiniAppCardService.class, MiniAppCardService.class);
        map.put(BreakingChangeService.class, BreakingChangeServiceImpl.class);
        map.put(CallContainerService.class, CallContainerService.class);
        map.put(NativeComponentService.class, NativeComponentService.class);
        map.put(BackgroundPlayService.class, BackgroundPlayService.class);
        map.put(CanvasRendererService.class, CanvasRendererService.class);
        map.put(WebComponentService.class, WebComponentService.class);
        map.put(MiniAppPushDebugService.class, MiniAppPushDebugService.class);
        map.put(AutoTestService.class, AutoTestServiceImpl.class);
        map.put(ConsoleService.class, ConsoleService.class);
        map.put(RemoteDebugManager.class, MiniAppRemoteDebugManager.class);
        map.put(DeviceServiceCn.class, DeviceServiceCnImpl.class);
        map.put(DomainService.class, MiniAppDomainServiceImpl.class);
        map.put(CoreEventService.class, MiniAppCoreEventService.class);
        map.put(EventReportService.class, EventReportServiceImpl.class);
        map.put(DebugWebViewControl.class, DebugWebViewControl.class);
        map.put(RevisitGuideService.class, RevisitGuideService.class);
        map.put(RewardVideoAdSidebarRevisitService.class, RewardVideoAdSidebarRevisitService.class);
        map.put(InnerService.class, InnerServiceImpl.class);
        map.put(JscCoreService.class, JscCoreService.class);
        map.put(JsRuntimeService.class, MiniAppJsRuntimeService.class);
        map.put(KeyBoardHeightService.class, KeyBoardHeightService.class);
        map.put(LineUpService.class, LineUpService.class);
        map.put(MiniAppLiveCastService.class, MiniAppLiveCastService.class);
        map.put(LiveAuditManager.class, LiveAuditManager.class);
        map.put(PrefetchService.class, PrefetchService.class);
        map.put(LocationService.class, LocationServiceImpl.class);
        map.put(MockService.class, MockServiceImpl.class);
        map.put(AlertBeforeUnloadConfigService.class, AlertBeforeUnloadConfigServiceImpl.class);
        map.put(MiniAppViewService.class, MiniAppViewService.class);
        map.put(PageContainerService.class, PageContainerService.class);
        map.put(AuthorizationService.class, MiniAppAuthServiceImpl.class);
        map.put(BdpPopupService.class, BdpPopupService.class);
        map.put(RuntimeContextLogService.class, RuntimeContextLogServiceImpl.class);
        map.put(PageTimeline.class, PageTimeline.class);
        map.put(PerfCollector.class, PerfCollector.class);
        map.put(MpTimeLineReporterService.class, MpTimeLineReporterImpl.class);
        map.put(UsabilityReportService.class, UsabilityReportService.class);
        map.put(MiniAppRtcService.class, MiniAppRtcService.class);
        map.put(SecrecyUIHelper.class, MiniAppSecrecyUIHelper.class);
        map.put(MiniAppShareContextService.class, MiniAppShareContextService.class);
        map.put(SignatureContextService.class, SignatureContextService.class);
        map.put(StopLossService.class, StopLossService.class);
        map.put(TradeEvaluationContextService.class, TradeEvaluationContextService.class);
        map.put(UsedRecordContextService.class, UsedRecordContextService.class);
        map.put(PictureService.class, PictureService.class);
        map.put(VideoFeatureCenter.class, VideoFeatureCenter.class);
        map.put(LocateReporterService.class, LocateReporterImpl.class);
        map.put(AppbrandBroadcastService.class, AppbrandBroadcastServiceImpl.class);
        map.put(FileAccessLogger.class, FileAccessLogger.class);
        map.put(AdApiService.class, AdApiServiceImpl.class);
        map.put(AdContextService.class, AdContextService.class);
        map.put(MiniAppAdManagerService.class, MiniAppAdManagerService.class);
        map.put(MenuService.class, MenuService.class);
        map.put(PerformanceService.class, PerformanceService.class);
        map.put(WebviewSchemaUtil.class, WebviewSchemaUtil.class);
        map.put(WebViewManager.class, WebViewManager.class);
        map.put(ReenterGuideHelper.class, ReenterGuideHelper.class);
        map.put(AudioCrossServiceImpl.class, AudioCrossServiceImpl.class);
        map.put(ActivityServiceInterface.class, ActivityServiceImpl.class);
        map.put(MediaService.class, MediaServiceImpl.class);
        map.put(BdpToastService.class, BdpToastServiceImpl.class);
        map.put(TitleBarService.class, TitleBarServiceImpl.class);
        map.put(TabBarService.class, TabBarServiceImpl.class);
        map.put(PullDownRefreshService.class, PullDownRefreshServiceImpl.class);
        map.put(InputComponentService.class, InputComponentServiceImpl.class);
        map.put(AppBrandExitManager.class, AppBrandExitManager.class);
        map.put(ModalWebViewControl.class, ModalWebViewControl.class);
        map.put(MiniAppPerformanceDialog.class, MiniAppPerformanceDialog.class);
        map.put(AdContainerService.class, AdContainerService.class);
        map.put(PreloadManager.class, PreloadManager.class);
        map.put(SuffixMetaServiceInterface.class, SuffixMetaService.class);
        map.put(LoadStateManager.class, LoadStateManager.class);
        map.put(LaunchScheduler.class, LaunchScheduler.class);
        map.put(LifeCycleManager.class, LifeCycleManager.class);
        map.put(NetRequestService.class, NetRequestServiceImpl.class);
        map.put(ApiPermissionManager.class, ApiPermissionManager.class);
        map.put(MiniAppStatusService.class, MiniAppStatusService.class);
        return map;
    }

    @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
    public final Class getContextServiceImplClass(String str) {
        str.getClass();
        switch (str.hashCode()) {
            case -2132729425:
                if (!str.equals("com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource")) {
                    return null;
                }
                return MiniAppPkgSourcesImpl.class;
            case -2101441142:
                if (!str.equals("com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService")) {
                    return null;
                }
                return MiniAppAuthServiceImpl.class;
            case -2025910420:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.api.CpApiStateService")) {
                    return null;
                }
                return CpApiStateServiceImpl.class;
            case -1989394138:
                if (!str.equals("com.tt.miniapp.debug.MiniAppPushDebugService")) {
                    return null;
                }
                return MiniAppPushDebugService.class;
            case -1930139556:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.media.RecorderService")) {
                    return null;
                }
                return RecorderServiceImpl.class;
            case -1786627738:
                if (!str.equals("com.bytedance.bdp.appbase.launchoption.contextservice.LaunchInfoService")) {
                    return null;
                }
                return MiniAppLaunchInfoServiceImpl.class;
            case -1772198793:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.log.AppLogService")) {
                    return null;
                }
                return AppLogServiceImpl.class;
            case -1716902395:
                if (!str.equals("com.tt.miniapp.service.audiocross.AudioCrossServiceImpl")) {
                    return null;
                }
                return AudioCrossServiceImpl.class;
            case -1700703931:
                if (!str.equals("com.bytedance.bdp.appbase.location.contextservice.LocationService")) {
                    return null;
                }
                return LocationServiceImpl.class;
            case -1697620517:
                if (!str.equals("com.tt.miniapp.secrecy.ui.SecrecyUIHelper")) {
                    return null;
                }
                return MiniAppSecrecyUIHelper.class;
            case -1675630521:
                if (!str.equals("com.bytedance.bdp.appbase.ui.toast.BdpToastService")) {
                    return null;
                }
                return BdpToastServiceImpl.class;
            case -1674052005:
                if (!str.equals("com.tt.miniapp.extraWeb.control.ModalWebViewControl")) {
                    return null;
                }
                return ModalWebViewControl.class;
            case -1664464616:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.skeleton.SkeletonService")) {
                    return null;
                }
                return SkeletonServiceImpl.class;
            case -1637424235:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.media.VideoService")) {
                    return null;
                }
                return VideoServiceImpl.class;
            case -1579888232:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.preference.PreferenceService")) {
                    return null;
                }
                return PreferenceServiceImpl.class;
            case -1514887111:
                if (!str.equals("com.bytedance.bdp.appbase.approute.contextservice.AppRouterService")) {
                    return null;
                }
                return MiniAppAppRouterServiceImpl.class;
            case -1493167657:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.locate.LocateReporterService")) {
                    return null;
                }
                return LocateReporterImpl.class;
            case -1470722036:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.media.MediaService")) {
                    return null;
                }
                return MediaServiceImpl.class;
            case -1452597800:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService")) {
                    return null;
                }
                return ForeBackgroundServiceImpl.class;
            case -1418458832:
                if (!str.equals("com.tt.miniapp.cloud.CallContainerService")) {
                    return null;
                }
                return CallContainerService.class;
            case -1365235709:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.device.DeviceServiceCn")) {
                    return null;
                }
                return DeviceServiceCnImpl.class;
            case -1355690605:
                if (!str.equals("com.tt.miniapp.jsbridge.JscCoreService")) {
                    return null;
                }
                return JscCoreService.class;
            case -1228188505:
                if (!str.equals("com.bytedance.bdp.app.miniapp.business.security.SecurityCheckRequestAdapter")) {
                    return null;
                }
                return SecurityCheckRequestAdapter.class;
            case -1200615116:
                if (!str.equals("com.tt.miniapp.service.suffixmeta.SuffixMetaServiceInterface")) {
                    return null;
                }
                return SuffixMetaService.class;
            case -1163157934:
                if (!str.equals("com.tt.miniapp.annie.AnnieMessengingService")) {
                    return null;
                }
                return AnnieMessengingService.class;
            case -1113168963:
                if (!str.equals("com.tt.miniapp.jsbridge.JsRuntimeService")) {
                    return null;
                }
                return MiniAppJsRuntimeService.class;
            case -1029046310:
                if (!str.equals("com.bytedance.bdp.appbase.event.CoreEventService")) {
                    return null;
                }
                return MiniAppCoreEventService.class;
            case -997204893:
                if (!str.equals("com.tt.miniapp.signature.SignatureContextService")) {
                    return null;
                }
                return SignatureContextService.class;
            case -949971822:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.ime.ImeService")) {
                    return null;
                }
                return ImeServiceImpl.class;
            case -925750988:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.setting.SettingService")) {
                    return null;
                }
                return SettingServiceImpl.class;
            case -892005707:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.media.ImageService")) {
                    return null;
                }
                return ImageServiceImpl.class;
            case -838284173:
                if (!str.equals("com.tt.miniapp.guide.sidebar.RewardVideoAdSidebarRevisitService")) {
                    return null;
                }
                return RewardVideoAdSidebarRevisitService.class;
            case -808514776:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.ui.component.InputComponentService")) {
                    return null;
                }
                return InputComponentServiceImpl.class;
            case -756426373:
                if (!str.equals("com.bytedance.bdp.appbase.adsite.contextservice.AdSiteService")) {
                    return null;
                }
                return AdSiteServiceImpl.class;
            case -717191331:
                if (!str.equals("com.tt.miniapp.component.webcomponent.WebComponentService")) {
                    return null;
                }
                return WebComponentService.class;
            case -693465638:
                if (!str.equals("com.tt.miniapp.component.nativeview.bgplay.BackgroundPlayService")) {
                    return null;
                }
                return BackgroundPlayService.class;
            case -677052122:
                if (!str.equals("com.tt.miniapp.streamloader.FileAccessLogger")) {
                    return null;
                }
                return FileAccessLogger.class;
            case -675968539:
                if (!str.equals("com.bytedance.bdp.app.miniapp.render.renderer.webview.TTWebViewService")) {
                    return null;
                }
                return TTWebViewService.class;
            case -637207284:
                if (!str.equals("com.tt.miniapp.lineup.LineUpService")) {
                    return null;
                }
                return LineUpService.class;
            case -566475143:
                if (!str.equals("com.tt.miniapp.WebViewManager")) {
                    return null;
                }
                return WebViewManager.class;
            case -554843624:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.permission.PermissionService")) {
                    return null;
                }
                return PermissionServiceImpl.class;
            case -503125492:
                if (!str.equals("com.tt.miniapp.broadcast.AppbrandBroadcastService")) {
                    return null;
                }
                return AppbrandBroadcastServiceImpl.class;
            case -378965757:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.performance.MiniProgramPerformanceService")) {
                    return null;
                }
                return MiniProgramPerformanceServiceImpl.class;
            case -363016820:
                if (!str.equals("com.tt.miniapp.stoploss.StopLossService")) {
                    return null;
                }
                return StopLossService.class;
            case -315006840:
                if (!str.equals("com.tt.miniapp.keyboarddetect.KeyBoardHeightService")) {
                    return null;
                }
                return KeyBoardHeightService.class;
            case -297011848:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.ad.AdApiService")) {
                    return null;
                }
                return AdApiServiceImpl.class;
            case -263176319:
                if (!str.equals("com.tt.miniapp.extraWeb.control.DebugWebViewControl")) {
                    return null;
                }
                return DebugWebViewControl.class;
            case -221358155:
                if (!str.equals("com.bytedance.bdp.appbase.route.contextservice.RouterService")) {
                    return null;
                }
                return MiniAppRouterServiceImpl.class;
            case -153897457:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodCtxService")) {
                    return null;
                }
                return MiniAppHostMethodServiceImpl.class;
            case -147353116:
                if (!str.equals("com.tt.miniapp.pagecontainer.PageContainerService")) {
                    return null;
                }
                return PageContainerService.class;
            case -123086992:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.report.MonitorReportService")) {
                    return null;
                }
                return MonitorReportServiceImpl.class;
            case -85084310:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.device.DeviceInfoService")) {
                    return null;
                }
                return TmaDeviceInfoServiceImpl.class;
            case -63624912:
                if (!str.equals("com.bytedance.bdp.appbase.change.BreakingChangeService")) {
                    return null;
                }
                return BreakingChangeServiceImpl.class;
            case -50106776:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.media.BackgroundAudioService")) {
                    return null;
                }
                return BackgroundAudioServiceImpl.class;
            case -46171496:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.path.PathService")) {
                    return null;
                }
                return PathServiceImpl.class;
            case 5158283:
                if (!str.equals("com.bytedance.bdp.app.miniapp.business.block.contextservice.BlockPageManager")) {
                    return null;
                }
                return BlockPageManager.class;
            case 22134746:
                if (!str.equals("com.tt.miniapp.titlemenu.MenuService")) {
                    return null;
                }
                return MenuService.class;
            case 57494265:
                if (!str.equals("com.tt.miniapp.report.pagetimeline.PageTimeline")) {
                    return null;
                }
                return PageTimeline.class;
            case 69420773:
                if (!str.equals("com.tt.miniapp.monitor.performance.MiniAppPerformanceDialog")) {
                    return null;
                }
                return MiniAppPerformanceDialog.class;
            case 93030672:
                if (!str.equals("com.bytedance.bdp.appbase.request.contextservice.CpRequestService")) {
                    return null;
                }
                return CpRequestServiceImpl.class;
            case 285972520:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.inner.InnerService")) {
                    return null;
                }
                return InnerServiceImpl.class;
            case 428232760:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.file.FileService")) {
                    return null;
                }
                return FileServiceImpl.class;
            case 441797706:
                if (!str.equals("com.bytedance.bdp.appbase.request.contextservice.CpUploadService")) {
                    return null;
                }
                return CpUploadServiceImpl.class;
            case 495110412:
                if (!str.equals("com.tt.miniapp.report.usability.UsabilityReportService")) {
                    return null;
                }
                return UsabilityReportService.class;
            case 587758948:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.external.LaunchExternalAppService")) {
                    return null;
                }
                return LaunchExternalAppServiceImpl.class;
            case 589114385:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.ui.TitleBarService")) {
                    return null;
                }
                return TitleBarServiceImpl.class;
            case 652317843:
                if (!str.equals("com.bytedance.bdp.app.miniapp.temp.ReverseDepsContextService")) {
                    return null;
                }
                return MiniAppReverseDepsContextServiceImpl.class;
            case 676026013:
                if (!str.equals("com.bytedance.bdp.appbase.base.log.diagnose.RuntimeContextLogService")) {
                    return null;
                }
                return RuntimeContextLogServiceImpl.class;
            case 686168648:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.permission.SafeCheckService")) {
                    return null;
                }
                return SafeCheckServiceImpl.class;
            case 691208366:
                if (!str.equals("com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler")) {
                    return null;
                }
                return LaunchScheduler.class;
            case 733932074:
                if (!str.equals("com.tt.miniapp.business.ui.InnerConfigNaviToolStatusUiService")) {
                    return null;
                }
                return InnerConfigNaviToolStatusUiServiceImpl.class;
            case 763681806:
                if (!str.equals("com.tt.miniapp.preload.PreloadManager")) {
                    return null;
                }
                return PreloadManager.class;
            case 789065553:
                if (!str.equals("com.tt.miniapp.manager.basebundle.prettrequest.PrefetchService")) {
                    return null;
                }
                return PrefetchService.class;
            case 811736044:
                if (!str.equals("com.tt.miniapp.rtc.MiniAppRtcService")) {
                    return null;
                }
                return MiniAppRtcService.class;
            case 815347562:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.ui.PullDownRefreshService")) {
                    return null;
                }
                return PullDownRefreshServiceImpl.class;
            case 822395336:
                if (!str.equals("com.tt.miniapp.debug.remote.RemoteDebugManager")) {
                    return null;
                }
                return MiniAppRemoteDebugManager.class;
            case 858016706:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.route.RouteService")) {
                    return null;
                }
                return RouteServiceImpl.class;
            case 858322520:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.identifier.IdentifierService")) {
                    return null;
                }
                return IdentifierServiceImpl.class;
            case 891538586:
                if (!str.equals("com.bytedance.bdp.app.miniapp.business.lifecycle.contextservice.LifeCycleManager")) {
                    return null;
                }
                return LifeCycleManager.class;
            case 922858270:
                if (!str.equals("com.tt.miniapp.livecast.MiniAppLiveCastService")) {
                    return null;
                }
                return MiniAppLiveCastService.class;
            case 932304355:
                if (!str.equals("com.bytedance.bdp.appbase.lifecycle.contextservice.LifecycleService")) {
                    return null;
                }
                return LifeCycleServiceImpl.class;
            case 990207268:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.launch.LaunchTaskOptService")) {
                    return null;
                }
                return LaunchTaskOptimizer.class;
            case 1003353877:
                if (!str.equals("com.tt.miniapp.util.WebviewSchemaUtil")) {
                    return null;
                }
                return WebviewSchemaUtil.class;
            case 1066782137:
                if (!str.equals("com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService")) {
                    return null;
                }
                return MiniAppStatusService.class;
            case 1082097835:
                if (!str.equals("com.tt.miniapp.component.nativeview.NativeComponentService")) {
                    return null;
                }
                return NativeComponentService.class;
            case 1092140065:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.domains.DomainService")) {
                    return null;
                }
                return MiniAppDomainServiceImpl.class;
            case 1109744239:
                if (!str.equals("com.tt.miniapp.share.MiniAppShareContextService")) {
                    return null;
                }
                return MiniAppShareContextService.class;
            case 1136980515:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.app.MiniProgramAppService")) {
                    return null;
                }
                return MiniProgramAppServiceImpl.class;
            case 1185221643:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService")) {
                    return null;
                }
                return MpTimeLineReporterImpl.class;
            case 1214108366:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.ui.TabBarService")) {
                    return null;
                }
                return TabBarServiceImpl.class;
            case 1218342874:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.media.AudioService")) {
                    return null;
                }
                return AudioServiceImpl.class;
            case 1242541600:
                if (!str.equals("com.tt.miniapp.component.nativeview.canvas.CanvasRendererService")) {
                    return null;
                }
                return CanvasRendererService.class;
            case 1248506169:
                if (!str.equals("com.tt.miniapp.liveplayer.liveaudit.LiveAuditManager")) {
                    return null;
                }
                return LiveAuditManager.class;
            case 1249810013:
                if (!str.equals("com.tt.miniapp.business.ui.BdpTitleBarService")) {
                    return null;
                }
                return BdpTitleBarService.class;
            case 1263183427:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.canvas.CanvasServiceCn")) {
                    return null;
                }
                return CanvasServiceCnImpl.class;
            case 1294966371:
                if (!str.equals("com.bytedance.bdp.appbase.request.contextservice.CpDownloadService")) {
                    return null;
                }
                return CpDownloadServiceImpl.class;
            case 1350689211:
                if (!str.equals("com.tt.miniapp.report.pagetimeline.PerfCollector")) {
                    return null;
                }
                return PerfCollector.class;
            case 1361435095:
                if (!str.equals("com.bytedance.bdp.app.miniapp.sandbox.service.MiniAppSandboxService")) {
                    return null;
                }
                return MiniAppSandboxService.class;
            case 1471304685:
                if (!str.equals("com.bytedance.bdp.appbase.ui.contextservice.BasicUiService")) {
                    return null;
                }
                return MiniAppBasicUiService.class;
            case 1485097150:
                if (!str.equals("com.tt.miniapp.exit.AppBrandExitManager")) {
                    return null;
                }
                return AppBrandExitManager.class;
            case 1486378063:
                if (!str.equals("com.tt.miniapp.ad.MiniAppAdManagerService")) {
                    return null;
                }
                return MiniAppAdManagerService.class;
            case 1557452467:
                if (!str.equals("com.tt.miniapp.component.nativeview.AdContainerService")) {
                    return null;
                }
                return AdContainerService.class;
            case 1592640314:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.media.StreamAudioService")) {
                    return null;
                }
                return StreamAudioServiceImpl.class;
            case 1626377925:
                if (!str.equals("com.tt.miniapp.debug.PerformanceService")) {
                    return null;
                }
                return PerformanceService.class;
            case 1696742195:
                if (!str.equals("com.bytedance.bdp.appbase.mock.MockService")) {
                    return null;
                }
                return MockServiceImpl.class;
            case 1726874362:
                if (!str.equals("com.bytedance.bdp.app.miniapp.business.apipermission.contextservice.ApiPermissionManager")) {
                    return null;
                }
                return ApiPermissionManager.class;
            case 1772861984:
                if (!str.equals("com.tt.miniapp.page.MiniAppViewService")) {
                    return null;
                }
                return MiniAppViewService.class;
            case 1788225844:
                if (!str.equals("com.tt.miniapp.card.MiniAppCardService")) {
                    return null;
                }
                return MiniAppCardService.class;
            case 1790571832:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.im.ImService")) {
                    return null;
                }
                return ImServiceImpl.class;
            case 1797190522:
                if (!str.equals("com.tt.miniapp.base.activity.ActivityServiceInterface")) {
                    return null;
                }
                return ActivityServiceImpl.class;
            case 1815704416:
                if (!str.equals("com.tt.miniapp.video.feature.VideoFeatureCenter")) {
                    return null;
                }
                return VideoFeatureCenter.class;
            case 1826332280:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.autotest.AutoTestService")) {
                    return null;
                }
                return AutoTestServiceImpl.class;
            case 1841574248:
                if (!str.equals("com.bytedance.bdp.appbase.screen.UserScreenService")) {
                    return null;
                }
                return UserScreenServiceImpl.class;
            case 1865675025:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.launch.LaunchAppService")) {
                    return null;
                }
                return LaunchAppServiceImpl.class;
            case 1876156755:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.request.NetRequestService")) {
                    return null;
                }
                return NetRequestServiceImpl.class;
            case 1895267824:
                if (!str.equals("com.tt.miniapp.popup.BdpPopupService")) {
                    return null;
                }
                return BdpPopupService.class;
            case 1895733053:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService")) {
                    return null;
                }
                return SandboxAppServiceImpl.class;
            case 1903267614:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.storage.StorageService")) {
                    return null;
                }
                return StorageServiceImpl.class;
            case 1915306044:
                if (!str.equals("com.bytedance.bdp.app.miniapp.business.launch.contextservice.LoadStateManager")) {
                    return null;
                }
                return LoadStateManager.class;
            case 1932455028:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.ui.CanvasService")) {
                    return null;
                }
                return CanvasServiceImpl.class;
            case 1963905550:
                if (!str.equals("com.tt.miniapp.ad.context.AdContextService")) {
                    return null;
                }
                return AdContextService.class;
            case 1995014906:
                if (!str.equals("com.tt.miniapp.guide.RevisitGuideService")) {
                    return null;
                }
                return RevisitGuideService.class;
            case 2000465623:
                if (!str.equals("com.tt.miniapp.trade.TradeEvaluationContextService")) {
                    return null;
                }
                return TradeEvaluationContextService.class;
            case 2011401273:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.file.DocumentService")) {
                    return null;
                }
                return DocumentServiceImpl.class;
            case 2011537066:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.host.HostInfoService")) {
                    return null;
                }
                return HostInfoServiceImpl.class;
            case 2018073767:
                if (!str.equals("com.bytedance.bdp.appbase.ui.AlertBeforeUnloadConfigService")) {
                    return null;
                }
                return AlertBeforeUnloadConfigServiceImpl.class;
            case 2023554383:
                if (!str.equals("com.tt.miniapp.userecord.UsedRecordContextService")) {
                    return null;
                }
                return UsedRecordContextService.class;
            case 2078634366:
                if (!str.equals("com.tt.miniapp.util.PictureService")) {
                    return null;
                }
                return PictureService.class;
            case 2104978828:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.event.EventReportService")) {
                    return null;
                }
                return EventReportServiceImpl.class;
            case 2105602844:
                if (!str.equals("com.tt.miniapp.guide.ReenterGuideHelper")) {
                    return null;
                }
                return ReenterGuideHelper.class;
            case 2116999477:
                if (!str.equals("com.tt.miniapp.debug.console.ConsoleService")) {
                    return null;
                }
                return ConsoleService.class;
            default:
                return null;
        }
    }
}
