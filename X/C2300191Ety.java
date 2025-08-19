package X;

import android.app.Activity;
import android.app.Application;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService;
import com.bytedance.bdp.app.miniapp.base.helper.MiniAppVersionHelper;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.business.block.contextservice.BlockPageManager;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.app.miniapp.pkg.config.PathConfig;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.auth.contextservice.entity.PermissionFilterResult;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.log.diagnose.RuntimeContextLogService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsTwinApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.CallbackDataHelper;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.callback.ExtendOperateListenerWrapper;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.callback.SimpleDataFetchListenerWrapper;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.callback.SimpleOperateListenerWrapper;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.history.BdpAppHistoryService;
import com.bytedance.bdp.appbase.history.BdpGetAppHistoryCallback;
import com.bytedance.bdp.appbase.location.contextservice.LocationService;
import com.bytedance.bdp.appbase.mock.MockService;
import com.bytedance.bdp.appbase.request.contextservice.CpDownloadService;
import com.bytedance.bdp.appbase.request.contextservice.CpRequestService;
import com.bytedance.bdp.appbase.request.contextservice.CpUploadService;
import com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestTask;
import com.bytedance.bdp.appbase.screen.UserScreenService;
import com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.bdp.appbase.service.protocol.app.MiniProgramAppService;
import com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService;
import com.bytedance.bdp.appbase.service.protocol.autotest.AutoTestService;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceInfoService;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceService;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceServiceCn;
import com.bytedance.bdp.appbase.service.protocol.device.RealtimeDeviceInfo;
import com.bytedance.bdp.appbase.service.protocol.device.RegularDeviceInfo;
import com.bytedance.bdp.appbase.service.protocol.device.manager.INetworkManagerCn;
import com.bytedance.bdp.appbase.service.protocol.device.manager.IScreenManager;
import com.bytedance.bdp.appbase.service.protocol.device.manager.ISensorManager;
import com.bytedance.bdp.appbase.service.protocol.device.manager.IVibrateManager;
import com.bytedance.bdp.appbase.service.protocol.event.EventReportService;
import com.bytedance.bdp.appbase.service.protocol.external.LaunchExternalAppService;
import com.bytedance.bdp.appbase.service.protocol.external.entity.LaunchAppConstant$ActionWhenNotInstall;
import com.bytedance.bdp.appbase.service.protocol.external.entity.LaunchAppError;
import com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService;
import com.bytedance.bdp.appbase.service.protocol.file.DocumentService;
import com.bytedance.bdp.appbase.service.protocol.file.FileService;
import com.bytedance.bdp.appbase.service.protocol.file.entity.AccessFileEntity$Request;
import com.bytedance.bdp.appbase.service.protocol.file.entity.BaseResult;
import com.bytedance.bdp.appbase.service.protocol.file.entity.CopyFileEntity$Request;
import com.bytedance.bdp.appbase.service.protocol.file.entity.DeleteDirEntity$Request;
import com.bytedance.bdp.appbase.service.protocol.file.entity.DeleteFileEntity$Request;
import com.bytedance.bdp.appbase.service.protocol.file.entity.GetFileInfoEntity$FileInfo;
import com.bytedance.bdp.appbase.service.protocol.file.entity.GetFileInfoEntity$FileType;
import com.bytedance.bdp.appbase.service.protocol.file.entity.GetFileInfoEntity$Request;
import com.bytedance.bdp.appbase.service.protocol.file.entity.GetFileInfoEntity$Result;
import com.bytedance.bdp.appbase.service.protocol.file.entity.MkDirEntity$Request;
import com.bytedance.bdp.appbase.service.protocol.file.entity.ProtocolToAbsPathEntity$Request;
import com.bytedance.bdp.appbase.service.protocol.file.entity.ProtocolToAbsPathEntity$Result;
import com.bytedance.bdp.appbase.service.protocol.file.entity.ReadDirEntity$Request;
import com.bytedance.bdp.appbase.service.protocol.file.entity.ReadDirEntity$Result;
import com.bytedance.bdp.appbase.service.protocol.file.entity.RenameFileEntity$Request;
import com.bytedance.bdp.appbase.service.protocol.file.entity.SaveFileEntity;
import com.bytedance.bdp.appbase.service.protocol.file.entity.StatFileEntity$Request;
import com.bytedance.bdp.appbase.service.protocol.file.entity.StatFileEntity$Result;
import com.bytedance.bdp.appbase.service.protocol.file.entity.TruncateEntity$Request;
import com.bytedance.bdp.appbase.service.protocol.file.entity.UnzipEntity$Request;
import com.bytedance.bdp.appbase.service.protocol.file.entity.WriteFileEntity$Request;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.bdp.appbase.service.protocol.host.RegularHostAppInfo;
import com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodCtxService;
import com.bytedance.bdp.appbase.service.protocol.host.method.IHostEventCallback;
import com.bytedance.bdp.appbase.service.protocol.ime.ImeService;
import com.bytedance.bdp.appbase.service.protocol.inner.InnerService;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchAppService;
import com.bytedance.bdp.appbase.service.protocol.log.AppLogService;
import com.bytedance.bdp.appbase.service.protocol.media.AudioService;
import com.bytedance.bdp.appbase.service.protocol.media.BackgroundAudioService;
import com.bytedance.bdp.appbase.service.protocol.media.ImageService;
import com.bytedance.bdp.appbase.service.protocol.media.StreamAudioService;
import com.bytedance.bdp.appbase.service.protocol.media.VideoService;
import com.bytedance.bdp.appbase.service.protocol.media.entity.BdpAudioResult;
import com.bytedance.bdp.appbase.service.protocol.media.entity.BdpBackgroundAudioState;
import com.bytedance.bdp.appbase.service.protocol.media.entity.ImageInfo;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.appbase.service.protocol.performance.MiniProgramPerformanceService;
import com.bytedance.bdp.appbase.service.protocol.permission.PermissionService;
import com.bytedance.bdp.appbase.service.protocol.permission.entity.UrlPermissionError;
import com.bytedance.bdp.appbase.service.protocol.preference.PreferenceService;
import com.bytedance.bdp.appbase.service.protocol.report.MonitorReportService;
import com.bytedance.bdp.appbase.service.protocol.request.NetRequestService;
import com.bytedance.bdp.appbase.service.protocol.request.entity.SocketRequest;
import com.bytedance.bdp.appbase.service.protocol.route.RouteService;
import com.bytedance.bdp.appbase.service.protocol.shortcut.ShortcutService;
import com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ShortcutRequest;
import com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ShortcutResultCallback;
import com.bytedance.bdp.appbase.service.protocol.skeleton.SkeletonService;
import com.bytedance.bdp.appbase.service.protocol.storage.StorageService;
import com.bytedance.bdp.appbase.service.protocol.ui.CanvasService;
import com.bytedance.bdp.appbase.service.protocol.ui.PullDownRefreshService;
import com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback;
import com.bytedance.bdp.appbase.service.protocol.ui.TabBarService;
import com.bytedance.bdp.appbase.service.protocol.ui.TitleBarService;
import com.bytedance.bdp.appbase.service.protocol.ui.component.InputComponentService;
import com.bytedance.bdp.appbase.strategy.sensitive.NetInfoCollector;
import com.bytedance.bdp.bdpbase.core.BdpLocalAB;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.bdp.bdpbase.util.SafetyUtil;
import com.bytedance.bdp.bdpbase.util.StackUtil;
import com.bytedance.bdp.bdpbase.util.TTCode;
import com.bytedance.bdp.bdpbase.util.TTCodeHolder;
import com.bytedance.bdp.cpapi.impl.handler.favorite.AddToFavoritesApiHandler;
import com.bytedance.bdp.cpapi.impl.handler.favorite.AddToUserFavoritesApiHandler;
import com.bytedance.bdp.cpapi.impl.handler.favorite.GetFavoritesListApiHandler;
import com.bytedance.bdp.cpapi.impl.handler.favorite.RemoveFromFavoritesApiHandler;
import com.bytedance.bdp.cpapi.impl.handler.favorite.ShowFavoriteGuideApiHandler;
import com.bytedance.bdp.cpapi.impl.handler.favorite.SortFavoritesApiHandler;
import com.bytedance.bdp.cpapi.impl.handler.innerability.PreloadGameEnvAB;
import com.bytedance.bdp.cpapi.impl.handler.innerability.SentryReportApiHandler;
import com.bytedance.bdp.cpapi.impl.handler.innerability.guidewindow.UpdateExitGuideWindowInfoApiHandler;
import com.bytedance.bdp.cpapi.impl.handler.location.ChooseLocationApiHandler;
import com.bytedance.bdp.cpapi.impl.handler.location.GetLocationApiHandler;
import com.bytedance.bdp.cpapi.impl.handler.location.StartLocationUpdateApiHandler;
import com.bytedance.bdp.cpapi.impl.handler.media.video.CanIUseVideoFormatApiHandler;
import com.bytedance.bdp.cpapi.impl.handler.media.video.CreatePreloadVideoTaskApiHandler;
import com.bytedance.bdp.cpapi.impl.handler.media.video.OperatePreloadVideoTaskApiHandler;
import com.bytedance.bdp.cpapi.impl.handler.net.CreateDownloadTaskApiHandler;
import com.bytedance.bdp.cpapi.impl.handler.net.CreateRequestTaskApiHandler;
import com.bytedance.bdp.cpapi.impl.handler.net.CreateUploadTaskApiHandler;
import com.bytedance.bdp.cpapi.impl.handler.net.sse.CreateEventSourceTaskApiHandler;
import com.bytedance.bdp.cpapi.impl.handler.shortcut.ApiAddShortcutHandler;
import com.bytedance.bdp.cpapi.impl.helper.ArrayBufferUtil;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodResult;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.bytedance.unisus.uniservice.base_bundle.IBaseBundleVersionInfo;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.ad.context.AdContextService;
import com.tt.miniapp.annie.AnnieMessengingService;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.base.path.PathUtil;
import com.tt.miniapp.base.route.PageRouteParams;
import com.tt.miniapp.business.ui.InnerConfigNaviToolStatusUiService;
import com.tt.miniapp.caniuse.ApiCanIUseHandler;
import com.tt.miniapp.change.DdlTimeType;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.api.GetRenderEnvSyncApiHandler;
import com.tt.miniapp.component.nativeview.api.InsertWebViewApiHandler;
import com.tt.miniapp.component.nativeview.api.RemoveWebViewApiHandler;
import com.tt.miniapp.component.nativeview.api.UpdateWebViewApiHandler;
import com.tt.miniapp.component.nativeview.liveplayer.apihandler.InsertLivePlayerApiHandler;
import com.tt.miniapp.component.nativeview.liveplayer.apihandler.OperateLivePlayerContextApiHandler;
import com.tt.miniapp.component.nativeview.liveplayer.apihandler.RemoveLivePlayerApiHandler;
import com.tt.miniapp.component.nativeview.liveplayer.apihandler.SetLivePlayerWaterMarkApiHandler;
import com.tt.miniapp.component.nativeview.liveplayer.apihandler.UpdateLivePlayerApiHandler;
import com.tt.miniapp.component.nativeview.livepreview.apihandler.DestroyLivePreviewApiHandler;
import com.tt.miniapp.component.nativeview.livepreview.apihandler.ShowLivePreviewApiHandler;
import com.tt.miniapp.component.nativeview.rtc.apihandler.InsertRtcRoomApiHandler;
import com.tt.miniapp.component.nativeview.rtc.apihandler.RemoveRtcRoomApiHandler;
import com.tt.miniapp.component.nativeview.rtc.apihandler.UpdateRtcRoomApiHandler;
import com.tt.miniapp.component.nativeview.video.GetMediaVolumeApiHandler;
import com.tt.miniapp.component.nativeview.video.InsertVideoPlayerApiHandler;
import com.tt.miniapp.component.nativeview.video.OperateVideoContextApiHandler;
import com.tt.miniapp.component.nativeview.video.RemoveVideoPlayerApiHandler;
import com.tt.miniapp.component.nativeview.video.SetMediaVolumeApiHandler;
import com.tt.miniapp.component.nativeview.video.SetVideoWaterMarkApiHandler;
import com.tt.miniapp.component.nativeview.video.UpdateVideoPlayerApiHandler;
import com.tt.miniapp.component.nativeview.video.VideoEventApiHandler;
import com.tt.miniapp.component.webcomponent.webVideo.liveplayer.OperateWebLivePlayerApiHandler;
import com.tt.miniapp.component.webcomponent.webVideo.video.OperateWebVideoApiHandler;
import com.tt.miniapp.component.webcomponent.webVideo.video.PauseOtherPlayerApiHandler;
import com.tt.miniapp.deviceinfo.DeviceInfoApiHandler;
import com.tt.miniapp.encrypt.GetUserCryptoKeyApiHandler;
import com.tt.miniapp.guard.JsbInvocationGuardApiHandler;
import com.tt.miniapp.guide.RevisitGuideService;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.jsworker.preload.WebImageCachePool;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.lineup.ExceptionalLineUpApiHandler;
import com.tt.miniapp.lineup.LineUpEndApiHandler;
import com.tt.miniapp.modal.ShowActionSheetApiHandler;
import com.tt.miniapp.modal.ShowModalApiHandler;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.pagecontainer.PageContainerService;
import com.tt.miniapp.pageextract.GetPageTextAndImageApiHandler;
import com.tt.miniapp.permission.PermissionRequester;
import com.tt.miniapp.process.bdpipc.BdpHostSupportService;
import com.tt.miniapp.process.bridge.InnerHostProcessBridge;
import com.tt.miniapp.random.RandomValuesApiHandler;
import com.tt.miniapp.report.usability.communication.api.ReportDiagnosePointsApiHandler;
import com.tt.miniapp.rtc.apihandler.CreateRtcRoomContextApiHandler;
import com.tt.miniapp.rtc.apihandler.OperateRtcRoomContextApiHandler;
import com.tt.miniapp.sensor.StartGyroscopeApiHandler;
import com.tt.miniapp.sensor.StopGyroscopeApiHandler;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.signature.SignatureContextService;
import com.tt.miniapp.stability.IndicatorsManager;
import com.tt.miniapp.trust.handler.GetStrategosResponseApiHandler;
import com.tt.miniapp.util.PageUtil;
import com.tt.miniapp.webbridge.sync.SetInputKeyboardConfigApiHandler;
import com.tt.miniapp.webbridge.sync.ad.PreloadFlowAdApiHandler;
import com.tt.miniapp.webbridge.sync.camera.StartCameraRecordApiHandler;
import com.tt.miniapp.webbridge.sync.camera.StopCameraRecordApiHandler;
import com.tt.miniapp.webbridge.sync.map.AddGroundOverlayHandler;
import com.tt.miniapp.webbridge.sync.map.MapToScreenHandler;
import com.tt.miniapp.webbridge.sync.map.MoveAlongHandler;
import com.tt.miniapp.webbridge.sync.map.OpenMapApiHandler;
import com.tt.miniapp.webbridge.sync.map.RemoveGroundOverlayHandler;
import com.tt.miniapp.webbridge.sync.map.ScreenToMapHandler;
import com.tt.miniapp.webbridge.sync.map.SetCenterOffsetHandler;
import com.tt.miniapp.webbridge.sync.map.SetLocMarkerIconHandler;
import com.tt.miniapp.webbridge.sync.map.TranslateMarkerHandler;
import com.tt.miniapp.webbridge.sync.map.UpdateGroundOverlayHandler;
import com.tt.miniapp.webbridge.sync.reader.DeleteNovelDataApiHandler;
import com.tt.miniapp.webbridge.sync.reader.ReadNovelDataApiHandler;
import com.tt.miniapp.webbridge.sync.reader.WriteNovelDataApiHandler;
import com.tt.miniapphost.AppbrandHostConstants;
import com.tt.miniapphost.entity.AppLaunchInfo;
import com.tt.miniapphost.process.HostProcessBridge;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import javax.crypto.NoSuchPaddingException;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Ety, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2300191Ety implements IApiHandlerFetcher {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher
    public final AbsApiHandler fetchApiHandler(final IApiRuntime iApiRuntime, ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        apiName.getClass();
        switch (apiName.hashCode()) {
            case -2139808842:
                if (!apiName.equals("appendFile")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity = C2300181Etx.z0;
                return new AbstractC2224381Buz(iApiRuntime, apiInfoEntity) { // from class: X.1Buy
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity) { // from class: X.1Buz
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                ApiCallbackData apiCallbackDataBuildInternalError;
                                C2224411Bv2 c2224411Bv2 = new C2224411Bv2(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2224411Bv2.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                String str = c2224411Bv2.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.filePath");
                                FileService fileService = (FileService) this.LIZ.getService(FileService.class);
                                Object dataFromArrayBuffer = c2224411Bv2.LIZLLL;
                                if (dataFromArrayBuffer == null) {
                                    JSONArray jSONArray = c2224411Bv2.LJ;
                                    if (jSONArray != null) {
                                        dataFromArrayBuffer = ArrayBufferUtil.getDataFromArrayBuffer(jSONArray);
                                    } else {
                                        dataFromArrayBuffer = null;
                                    }
                                }
                                String str2 = c2224411Bv2.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(str2, "paramParser.encoding");
                                BaseResult baseResultWriteFile = fileService.writeFile(new WriteFileEntity$Request(str, dataFromArrayBuffer, str2, true));
                                switch (C2224241Bul.LIZ[baseResultWriteFile.type.ordinal()]) {
                                    case 1:
                                        return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                                    case 2:
                                        ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), String.format("permission denied, %s%s", getApiName(), C400180Ffp.LIZ(str)), 21101, 1, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "{\n                buildW…(filePath))\n            }");
                                        return apiCallbackDataBuild;
                                    case 3:
                                        ApiCallbackData apiCallbackDataBuild2 = ApiCallbackData.Builder.createFail(getApiName(), String.format("no such file or directory, %s%s", getApiName(), C400180Ffp.LIZ(str)), 21102, 2, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild2, "{\n                buildN…(filePath))\n            }");
                                        return apiCallbackDataBuild2;
                                    case 4:
                                        ApiCallbackData apiCallbackDataBuild3 = ApiCallbackData.Builder.createFail(getApiName(), "user dir saved file size limit exceeded", 21103, 3, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild3, "{\n                buildOverSize()\n            }");
                                        return apiCallbackDataBuild3;
                                    case 5:
                                        ApiCallbackData apiCallbackDataBuild4 = ApiCallbackData.Builder.createFail(getApiName(), String.format("operation not permitted, %s%s", getApiName(), C400180Ffp.LIZ(c2224411Bv2.LIZIZ)), 21104, 4, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild4, "{\n                buildI….filePath))\n            }");
                                        return apiCallbackDataBuild4;
                                    case 6:
                                        return AbsApiHandler.Companion.buildParamInvalid(getApiName(), "data");
                                    default:
                                        Throwable throwable = baseResultWriteFile.getThrowable();
                                        if (throwable == null || (apiCallbackDataBuildInternalError = buildInternalError(StackUtil.getStackInfoFromThrowable(throwable, 1, 5))) == null) {
                                            return buildInternalError("operation fail");
                                        }
                                        return apiCallbackDataBuildInternalError;
                                }
                            }

                            {
                                super(iApiRuntime, apiInfoEntity);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                    }
                };
            case -2131726617:
                if (apiName.equals("writeNovelData")) {
                    return new WriteNovelDataApiHandler(iApiRuntime, C2300181Etx.LJJJJI);
                }
                return null;
            case -2129497844:
                if (!apiName.equals("startMock")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity2 = C2300181Etx.A;
                return new AbstractC478580Iiz(iApiRuntime, apiInfoEntity2) { // from class: X.0Ij1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity2) { // from class: X.0Iiz
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C478570Iiy c478570Iiy = new C478570Iiy(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c478570Iiy.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                if (DebugUtil.debug()) {
                                    MockService mockService = (MockService) this.LIZ.getService(MockService.class);
                                    String str = c478570Iiy.LIZIZ;
                                    Intrinsics.checkNotNullExpressionValue(str, "paramParser.mockType");
                                    JSONObject jSONObject = c478570Iiy.LIZJ;
                                    Intrinsics.checkNotNullExpressionValue(jSONObject, "paramParser.mockParam");
                                    JSONObject jSONObjectStartMock = mockService.startMock(str, jSONObject);
                                    C478590Ij0 c478590Ij0 = new C478590Ij0();
                                    c478590Ij0.LIZ.put("data", jSONObjectStartMock);
                                    callbackOk(c478590Ij0.LIZ);
                                    return;
                                }
                                callbackPlatformAuthDeny();
                            }

                            {
                                super(iApiRuntime, apiInfoEntity2);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity2, "apiInfoEntity");
                    }
                };
            case -2107296591:
                if (!apiName.equals("destroyAudioInstance")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity3 = C2300181Etx.LLJJJ;
                return new AbstractC1794870whO(iApiRuntime, apiInfoEntity3) { // from class: X.0whQ
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity3) { // from class: X.0whO
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C1794880whP c1794880whP = new C1794880whP(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1794880whP.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                final C1794890whQ c1794890whQ = (C1794890whQ) this;
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                AudioService audioService = (AudioService) c1794890whQ.LIZ.getService(AudioService.class);
                                Integer num = c1794880whP.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(num, "paramParser.audioId");
                                audioService.destroyAudioInstance(num.intValue(), new AudioService.ResultLessCallback() { // from class: X.0whN
                                    @Override // com.bytedance.bdp.appbase.service.protocol.media.AudioService.ResultLessCallback
                                    public final void onSucceed() {
                                        callbackOk();
                                    }

                                    @Override // com.bytedance.bdp.appbase.service.protocol.media.AudioService.ResultLessCallback
                                    public final void onFailed(int i, String extraMsg) {
                                        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                                        if (i == 3) {
                                            C1794890whQ c1794890whQ2 = c1794890whQ;
                                            c1794890whQ2.callbackData(ApiCallbackData.Builder.createFail(c1794890whQ2.getApiName(), "audio not exist", 21102, 1, "D").build());
                                        } else {
                                            callbackInternalError(extraMsg);
                                        }
                                    }
                                });
                            }

                            {
                                super(iApiRuntime, apiInfoEntity3);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity3, "apiInfoEntity");
                    }
                };
            case -2092377596:
                if (apiName.equals("videoEventReady")) {
                    return new VideoEventApiHandler(iApiRuntime, C2300181Etx.LJJI);
                }
                return null;
            case -2073025383:
                if (!apiName.equals("saveFile")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity4 = C2300181Etx.o0;
                return new AbstractC2224491BvA(iApiRuntime, apiInfoEntity4) { // from class: X.1Buk
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity4) { // from class: X.1BvA
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                ApiCallbackData apiCallbackDataBuildInternalError;
                                C2224501BvB c2224501BvB = new C2224501BvB(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2224501BvB.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                String str = c2224501BvB.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.tempFilePath");
                                FileService fileService = (FileService) this.LIZ.getService(FileService.class);
                                String str2 = c2224501BvB.LIZJ;
                                if (str2 == null) {
                                    str2 = "";
                                }
                                SaveFileEntity.Result resultSaveFile = fileService.saveFile(new SaveFileEntity.Request(str2, str));
                                switch (C2224171Bue.LIZ[resultSaveFile.type.ordinal()]) {
                                    case 1:
                                        String savedFilePath = resultSaveFile.getSavedFilePath();
                                        C2224511BvC c2224511BvC = new C2224511BvC();
                                        c2224511BvC.LIZ.put("savedFilePath", savedFilePath);
                                        SandboxJsonObject sandboxJsonObject = c2224511BvC.LIZ;
                                        Intrinsics.checkNotNullExpressionValue(sandboxJsonObject, "create().savedFilePath(saveFilePath).build()");
                                        return buildOkResult(sandboxJsonObject);
                                    case 2:
                                        ApiCallbackData apiCallbackDataBuildPermissionDenied = buildPermissionDenied(getApiName(), C400180Ffp.LIZ(str));
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildPermissionDenied, "{\n                buildP…pFilePath))\n            }");
                                        return apiCallbackDataBuildPermissionDenied;
                                    case 3:
                                        ApiCallbackData apiCallbackDataBuildPermissionDenied2 = buildPermissionDenied(getApiName(), C400180Ffp.LIZ(c2224501BvB.LIZJ));
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildPermissionDenied2, "{\n                buildP….filePath))\n            }");
                                        return apiCallbackDataBuildPermissionDenied2;
                                    case 4:
                                        ApiCallbackData apiCallbackDataBuildNoSuchFile = buildNoSuchFile(getApiName(), C400180Ffp.LIZ(str));
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildNoSuchFile, "{\n                buildN…pFilePath))\n            }");
                                        return apiCallbackDataBuildNoSuchFile;
                                    case 5:
                                        ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), String.format("operation not permitted, %s%s", getApiName(), C400180Ffp.LIZ(str)), 21105, 5, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "{\n                buildI…pFilePath))\n            }");
                                        return apiCallbackDataBuild;
                                    case 6:
                                        String apiName2 = getApiName();
                                        String errorPath = resultSaveFile.getErrorPath();
                                        if (errorPath == null) {
                                            errorPath = c2224501BvB.LIZJ;
                                        }
                                        ApiCallbackData apiCallbackDataBuildNoSuchFile2 = buildNoSuchFile(apiName2, C400180Ffp.LIZ(errorPath));
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildNoSuchFile2, "{\n                buildN….filePath))\n            }");
                                        return apiCallbackDataBuildNoSuchFile2;
                                    case 7:
                                        ApiCallbackData apiCallbackDataBuild2 = ApiCallbackData.Builder.createFail(getApiName(), "user dir saved file size limit exceeded", 21103, 3, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild2, "{\n                buildOverSize()\n            }");
                                        return apiCallbackDataBuild2;
                                    default:
                                        Throwable throwable = resultSaveFile.getThrowable();
                                        if (throwable == null || (apiCallbackDataBuildInternalError = buildInternalError(StackUtil.getStackInfoFromThrowable(throwable, 1, 5))) == null) {
                                            return buildInternalError("operation fail");
                                        }
                                        return apiCallbackDataBuildInternalError;
                                }
                            }

                            {
                                super(iApiRuntime, apiInfoEntity4);
                                this.LIZ = iApiRuntime.getAppContext();
                            }

                            public final ApiCallbackData buildNoSuchFile(String str, String str2) {
                                return ApiCallbackData.Builder.createFail(getApiName(), String.format("no such file or directory, %s%s", str, str2), 21102, 2, "D").build();
                            }

                            public final ApiCallbackData buildPermissionDenied(String str, String str2) {
                                return ApiCallbackData.Builder.createFail(getApiName(), String.format("permission denied, %s%s", str, str2), 21101, 1, "D").build();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity4, "apiInfoEntity");
                    }
                };
            case -2056786814:
                if (!apiName.equals("removeHostEventListener")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity5 = C2300181Etx.f4862m;
                return new AbstractC1807570x1s(iApiRuntime, apiInfoEntity5) { // from class: X.0x1u
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity5) { // from class: X.0x1s
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C1807580x1t c1807580x1t = new C1807580x1t(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1807580x1t.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                try {
                                    HostMethodCtxService hostMethodCtxService = (HostMethodCtxService) this.LIZ.getService(HostMethodCtxService.class);
                                    if (!Intrinsics.areEqual(c1807580x1t.LIZJ, "dynamicPlugin") && !Intrinsics.areEqual(c1807580x1t.LIZJ, "tmar")) {
                                        String str = c1807580x1t.LIZIZ;
                                        Intrinsics.checkNotNullExpressionValue(str, "paramParser.eventName");
                                        if (!hostMethodCtxService.canMonitorHostEvent(str)) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("Other call unauthorized: ");
                                            sb.append(c1807580x1t.LIZLLL);
                                            sb.append(", event: ");
                                            sb.append(c1807580x1t.LIZIZ);
                                            BdpLogger.e("RemoveHostEventListenerApiHandler", StringBuilderCache.release(sb));
                                            IApiRuntimeBase apiRuntime = apiInvokeInfo2.getApiRuntime();
                                            ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
                                            IApiRuntimeBase currentApiRuntime = getCurrentApiRuntime();
                                            String str2 = c1807580x1t.LIZIZ;
                                            Intrinsics.checkNotNullExpressionValue(str2, "paramParser.eventName");
                                            SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                                            sandboxJsonObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "unauthorized event");
                                            apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, str2, new BdpCpApiInvokeParam(sandboxJsonObject)).build());
                                            return;
                                        }
                                        if (DebugUtil.DEBUGLOG) {
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("Other call: ");
                                            sb2.append(c1807580x1t.LIZLLL);
                                            sb2.append(", event: ");
                                            sb2.append(c1807580x1t.LIZIZ);
                                            BdpLogger.d("RemoveHostEventListenerApiHandler", StringBuilderCache.release(sb2));
                                        }
                                    } else if (DebugUtil.DEBUGLOG) {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("Call from ");
                                        sb3.append(c1807580x1t.LIZJ);
                                        sb3.append(": ");
                                        sb3.append(c1807580x1t.LIZLLL);
                                        sb3.append(", event: ");
                                        sb3.append(c1807580x1t.LIZIZ);
                                        BdpLogger.d("RemoveHostEventListenerApiHandler", StringBuilderCache.release(sb3));
                                    }
                                    hostMethodCtxService.removeHostEventListener(c1807580x1t.LIZIZ);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.bd.cp.im.ha.hos.met.rem18", "hapi", "java/lang/Exception", ProfileManager.VERSION);
                                    IApiRuntimeBase apiRuntime2 = apiInvokeInfo2.getApiRuntime();
                                    ApiInvokeInfo.Builder.Companion companion2 = ApiInvokeInfo.Builder.Companion;
                                    IApiRuntimeBase currentApiRuntime2 = getCurrentApiRuntime();
                                    String str3 = c1807580x1t.LIZIZ;
                                    Intrinsics.checkNotNullExpressionValue(str3, "paramParser.eventName");
                                    SandboxJsonObject sandboxJsonObject2 = new SandboxJsonObject();
                                    sandboxJsonObject2.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, e.toString());
                                    apiRuntime2.handleApiInvoke(companion2.create(currentApiRuntime2, str3, new BdpCpApiInvokeParam(sandboxJsonObject2)).build());
                                }
                            }

                            {
                                super(iApiRuntime, apiInfoEntity5);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity5, "apiInfoEntity");
                    }
                };
            case -2029320615:
                if (apiName.equals("sortFavorites")) {
                    return new SortFavoritesApiHandler(iApiRuntime, C2300181Etx.LLIZLLLIL);
                }
                return null;
            case -1995982721:
                if (!apiName.equals("removeSavedFile")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity6 = C2300181Etx.N;
                return new AbstractC2223951BuI(iApiRuntime, apiInfoEntity6) { // from class: X.1BuJ
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity6) { // from class: X.1BuI
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C1796960wkl c1796960wkl = new C1796960wkl(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1796960wkl.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                FileService fileService = (FileService) this.LIZ.getService(FileService.class);
                                String str = c1796960wkl.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.filePath");
                                BaseResult baseResultDeleteFile = fileService.deleteFile(new DeleteFileEntity$Request(str));
                                int i = C2224011BuO.LIZ[baseResultDeleteFile.type.ordinal()];
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            if (i != 4) {
                                                Throwable throwable = baseResultDeleteFile.getThrowable();
                                                if (throwable != null) {
                                                    callbackInternalError(StackUtil.getStackInfoFromThrowable(throwable, 1, 5));
                                                    if (Unit.INSTANCE != null) {
                                                        return;
                                                    }
                                                }
                                                callbackInternalError("operation fail");
                                                return;
                                            }
                                            callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("operation not permitted, %s%s", getApiName(), C400180Ffp.LIZ(c1796960wkl.LIZIZ)), 21103, 3, "D").build());
                                            return;
                                        }
                                        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("no such file or directory, %s%s", getApiName(), C400180Ffp.LIZ(c1796960wkl.LIZIZ)), 21102, 2, "D").build());
                                        return;
                                    }
                                    callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("permission denied, %s%s", getApiName(), C400180Ffp.LIZ(c1796960wkl.LIZIZ)), 21101, 1, "D").build());
                                    return;
                                }
                                callbackOk();
                            }

                            {
                                super(iApiRuntime, apiInfoEntity6);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity6, "apiInfoEntity");
                    }
                };
            case -1990378411:
                if (apiName.equals("setLivePlayerWaterMark")) {
                    return new SetLivePlayerWaterMarkApiHandler(iApiRuntime, C2300181Etx.LJJIJLIJ);
                }
                return null;
            case -1987398428:
                if (!apiName.equals("innerClearStorage")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity7 = C2300181Etx.W;
                return new AbstractC1802280wtL(iApiRuntime, apiInfoEntity7) { // from class: X.0wtN
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity7) { // from class: X.0wtL
                            public final BdpAppContext LIZ;

                            /* JADX WARN: Removed duplicated region for block: B:22:0x0074  */
                            /* JADX WARN: Removed duplicated region for block: B:27:0x0085  */
                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData handleApi(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo r8) {
                                /*
                                    r7 = this;
                                    X.0wtM r5 = new X.0wtM
                                    r5.<init>(r8)
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r0 = r5.LIZ
                                    if (r0 == 0) goto La
                                    return r0
                                La:
                                    java.lang.String r0 = "apiInvokeInfo"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                                    java.lang.String r1 = r5.LIZIZ
                                    java.lang.String r0 = "paramParser.cacheType"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                    int r0 = r1.length()
                                    r6 = 0
                                    r3 = 1
                                    if (r0 != 0) goto L45
                                    r0 = 1
                                L1f:
                                    java.lang.String r4 = "F"
                                    if (r0 == 0) goto L47
                                    java.lang.String r5 = r7.getApiName()
                                    java.lang.Object[] r1 = new java.lang.Object[r3]
                                    java.lang.String r0 = "cacheType"
                                    r1[r6] = r0
                                    java.lang.String r0 = "%s is invalid"
                                    java.lang.String r2 = java.lang.String.format(r0, r1)
                                    r1 = 99
                                    r0 = 20000(0x4e20, float:2.8026E-41)
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData$Builder r0 = com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData.Builder.createFail(r5, r2, r0, r1, r4)
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r1 = r0.build()
                                    java.lang.String r0 = "buildMissingParam(\"cacheType\")"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                    return r1
                                L45:
                                    r0 = 0
                                    goto L1f
                                L47:
                                    java.lang.String r2 = r5.LIZIZ
                                    int r1 = r2.hashCode()
                                    r0 = -677662361(0xffffffffd79bb167, float:-3.42372479E14)
                                    if (r1 == r0) goto L7a
                                    r0 = 3599307(0x36ebcb, float:5.043703E-39)
                                    if (r1 != r0) goto L9b
                                    java.lang.String r0 = "user"
                                    boolean r0 = r2.equals(r0)
                                    if (r0 == 0) goto L9b
                                    com.bytedance.bdp.appbase.service.protocol.storage.StorageService$StorageType r2 = com.bytedance.bdp.appbase.service.protocol.storage.StorageService.StorageType.InnerUser
                                L62:
                                    com.bytedance.bdp.appbase.context.BdpAppContext r1 = r7.LIZ
                                    java.lang.Class<com.bytedance.bdp.appbase.service.protocol.storage.StorageService> r0 = com.bytedance.bdp.appbase.service.protocol.storage.StorageService.class
                                    com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
                                    com.bytedance.bdp.appbase.service.protocol.storage.StorageService r0 = (com.bytedance.bdp.appbase.service.protocol.storage.StorageService) r0
                                    X.0wtc r0 = r0.clearStorage(r2)
                                    boolean r0 = r0.LIZ
                                    if (r0 == 0) goto L85
                                    r0 = 0
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r1 = com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler.buildOkResult$default(r7, r0, r3, r0)
                                    return r1
                                L7a:
                                    java.lang.String r0 = "forever"
                                    boolean r0 = r2.equals(r0)
                                    if (r0 == 0) goto L9b
                                    com.bytedance.bdp.appbase.service.protocol.storage.StorageService$StorageType r2 = com.bytedance.bdp.appbase.service.protocol.storage.StorageService.StorageType.InnerPermanent
                                    goto L62
                                L85:
                                    java.lang.String r2 = r7.getApiName()
                                    java.lang.String r1 = "clear storage fail"
                                    r0 = 21101(0x526d, float:2.9569E-41)
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData$Builder r0 = com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData.Builder.createFail(r2, r1, r0, r3, r4)
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r1 = r0.build()
                                    java.lang.String r0 = "buildClearFail()"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                    return r1
                                L9b:
                                    java.lang.String r0 = r5.LIZIZ
                                    java.lang.String r5 = r7.getApiName()
                                    java.lang.Object[] r1 = new java.lang.Object[r3]
                                    r1[r6] = r0
                                    java.lang.String r0 = "cacheType is invalid,cacheType=%s"
                                    java.lang.String r2 = java.lang.String.format(r0, r1)
                                    r1 = 2
                                    r0 = 21102(0x526e, float:2.957E-41)
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData$Builder r0 = com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData.Builder.createFail(r5, r2, r0, r1, r4)
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r1 = r0.build()
                                    java.lang.String r0 = "buildInvalidParam(paramParser.cacheType)"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                    return r1
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1802280wtL.handleApi(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo):com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData");
                            }

                            {
                                super(iApiRuntime, apiInfoEntity7);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity7, "apiInfoEntity");
                    }
                };
            case -1986211431:
                if (apiName.equals("createEventSourceTaskSync")) {
                    return new CreateEventSourceTaskApiHandler(iApiRuntime, C2300181Etx.LLIFFJFJJ);
                }
                return null;
            case -1977595937:
                if (apiName.equals("getFavoritesList")) {
                    return new GetFavoritesListApiHandler(iApiRuntime, C2300181Etx.LLILZLL);
                }
                return null;
            case -1943956868:
                if (apiName.equals("jsbInvocationGuard")) {
                    return new JsbInvocationGuardApiHandler(iApiRuntime, C2300181Etx.LJII);
                }
                return null;
            case -1934403894:
                if (apiName.equals("setCenterOffset")) {
                    return new SetCenterOffsetHandler(iApiRuntime, C2300181Etx.LJJLIIIJILLIZJL);
                }
                return null;
            case -1920105040:
                if (apiName.equals("showModal")) {
                    return new ShowModalApiHandler(iApiRuntime, C2300181Etx.LIZIZ);
                }
                return null;
            case -1908087954:
                if (!apiName.equals("clearStorage")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity8 = C2300181Etx.LLLZL;
                return new AbstractC1802270wtK(iApiRuntime, apiInfoEntity8) { // from class: X.0wtJ
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        if (((StorageService) this.LIZ.getService(StorageService.class)).clearStorage(StorageService.StorageType.Developer).LIZ) {
                            return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                        }
                        ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), "clear storage fail", 21101, 1, "F").build();
                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "buildClearFail()");
                        return apiCallbackDataBuild;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity8);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity8, "apiInfoEntity");
                    }
                };
            case -1896655546:
                if (!apiName.equals("setNavigationBarColor")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity9 = C2300181Etx.LLLJ;
                return new AbstractC2223851Bu8(iApiRuntime, apiInfoEntity9) { // from class: X.1BuA
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity9) { // from class: X.1Bu8
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C2223861Bu9 c2223861Bu9 = new C2223861Bu9(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2223861Bu9.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                final C2223871BuA c2223871BuA = (C2223871BuA) this;
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                try {
                                    try {
                                        ((TitleBarService) c2223871BuA.LIZ.getService(TitleBarService.class)).setNavigationBarColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(c2223861Bu9.LIZIZ), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(c2223861Bu9.LIZJ), c2223861Bu9.LIZLLL, new ResultCallback() { // from class: X.1Bu7
                                            @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
                                            public final void onSucceed() {
                                                callbackOk();
                                            }

                                            @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
                                            public final void onFailed(int i, String extraMsg) {
                                                Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                                                if (i != 2) {
                                                    if (i != 3) {
                                                        callbackInternalError(extraMsg);
                                                        return;
                                                    } else {
                                                        C2223871BuA c2223871BuA2 = c2223871BuA;
                                                        c2223871BuA2.callbackData(ApiCallbackData.Builder.Companion.createFail(c2223871BuA2.getApiName(), extraMsg, 21201, 78, "D").build());
                                                        return;
                                                    }
                                                }
                                                C2223871BuA c2223871BuA3 = c2223871BuA;
                                                c2223871BuA3.callbackData(ApiCallbackData.Builder.createFail(c2223871BuA3.getApiName(), "frontColor should pass #ffffff or #000000 string", 20000, 99, "D").build());
                                            }
                                        });
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.bd.cp.im.ha.ui.tit.set14", "hapi", "java/lang/Throwable", ProfileManager.VERSION);
                                        c2223871BuA.callbackData(ApiCallbackData.Builder.createFail(c2223871BuA.getApiName(), "backgroundColor should pass valid color String", 20000, 99, "D").build());
                                    }
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.b.bd.cp.im.ha.ui.tit.set14", "hapi", "java/lang/Throwable", ProfileManager.VERSION);
                                    c2223871BuA.callbackData(ApiCallbackData.Builder.createFail(c2223871BuA.getApiName(), "frontColor should pass #ffffff or #000000 string", 20000, 99, "D").build());
                                }
                            }

                            {
                                super(iApiRuntime, apiInfoEntity9);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity9, "apiInfoEntity");
                    }
                };
            case -1881126853:
                if (!apiName.equals("setNavigationBarTitle")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity10 = C2300181Etx.LLLILZJ;
                return new AbstractC2223811Bu4(iApiRuntime, apiInfoEntity10) { // from class: X.1Bu6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity10) { // from class: X.1Bu4
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C2223821Bu5 c2223821Bu5 = new C2223821Bu5(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2223821Bu5.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                final C2223831Bu6 c2223831Bu6 = (C2223831Bu6) this;
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                TitleBarService titleBarService = (TitleBarService) c2223831Bu6.LIZ.getService(TitleBarService.class);
                                String str = c2223821Bu5.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.title");
                                titleBarService.setTitleBarTitle(str, new ResultCallback() { // from class: X.1Bu3
                                    @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
                                    public final void onSucceed() {
                                        callbackOk();
                                    }

                                    @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
                                    public final void onFailed(int i, String extraMsg) {
                                        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                                        if (i == 3) {
                                            C2223831Bu6 c2223831Bu62 = c2223831Bu6;
                                            c2223831Bu62.callbackData(ApiCallbackData.Builder.Companion.createFail(c2223831Bu62.getApiName(), extraMsg, 21201, 78, "D").build());
                                        } else {
                                            callbackInternalError(extraMsg);
                                        }
                                    }
                                });
                            }

                            {
                                super(iApiRuntime, apiInfoEntity10);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity10, "apiInfoEntity");
                    }
                };
            case -1851209669:
                if (!apiName.equals("getSavedFileInfo")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity11 = C2300181Etx.M;
                return new AbstractC2224291Buq(iApiRuntime, apiInfoEntity11) { // from class: X.1Buo
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity11) { // from class: X.1Buq
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                long j;
                                long j2;
                                GetFileInfoEntity$FileInfo getFileInfoEntity$FileInfo;
                                C2223571Btg c2223571Btg = new C2223571Btg(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2223571Btg.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                FileService fileService = (FileService) this.LIZ.getService(FileService.class);
                                String str = c2223571Btg.LIZIZ;
                                if (str == null) {
                                    str = "";
                                }
                                GetFileInfoEntity$Result fileInfo = fileService.getFileInfo(new GetFileInfoEntity$Request(str, GetFileInfoEntity$FileType.FILE, null));
                                int i = C2224261Bun.LIZ[fileInfo.type.ordinal()];
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            if (i != 4) {
                                                if (i != 5) {
                                                    callbackPermissionDenied(getApiName(), C400180Ffp.LIZ(c2223571Btg.LIZIZ));
                                                    return;
                                                } else {
                                                    callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("operation not permitted, %s%s", getApiName(), C400180Ffp.LIZ(c2223571Btg.LIZIZ)), 21102, 2, "D").build());
                                                    return;
                                                }
                                            }
                                            callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("no such file or directory, %s%s", getApiName(), C400180Ffp.LIZ(c2223571Btg.LIZIZ)), 21103, 3, "D").build());
                                            return;
                                        }
                                        callbackPermissionDenied(getApiName(), C400180Ffp.LIZ(c2223571Btg.LIZIZ));
                                        return;
                                    }
                                    callbackPermissionDenied(getApiName(), C400180Ffp.LIZ(c2223571Btg.LIZIZ));
                                    return;
                                }
                                List<GetFileInfoEntity$FileInfo> fileInfoList = fileInfo.getFileInfoList();
                                if (fileInfoList != null && (getFileInfoEntity$FileInfo = fileInfoList.get(0)) != null) {
                                    j = getFileInfoEntity$FileInfo.size;
                                    j2 = getFileInfoEntity$FileInfo.createTime;
                                } else {
                                    j = 0;
                                    j2 = 0;
                                }
                                C2224301Bur c2224301Bur = new C2224301Bur();
                                c2224301Bur.LIZ.put("size", Long.valueOf(j));
                                c2224301Bur.LIZ.put("createTime", Long.valueOf(j2));
                                SandboxJsonObject sandboxJsonObject = c2224301Bur.LIZ;
                                Intrinsics.checkNotNullExpressionValue(sandboxJsonObject, "create().size(size).createTime(createTime).build()");
                                callbackOk(sandboxJsonObject);
                            }

                            {
                                super(iApiRuntime, apiInfoEntity11);
                                this.LIZ = iApiRuntime.getAppContext();
                            }

                            public final void callbackPermissionDenied(String str, String str2) {
                                callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("permission denied, %s%s", str, str2), 21101, 1, "D").build());
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity11, "apiInfoEntity");
                    }
                };
            case -1851124693:
                if (!apiName.equals("getSavedFileList")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity12 = C2300181Etx.L;
                return new AbstractC2224351Buw(iApiRuntime, apiInfoEntity12) { // from class: X.1Buv
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) throws JSONException {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        GetFileInfoEntity$Result fileInfo = ((FileService) this.LIZ.getService(FileService.class)).getFileInfo(new GetFileInfoEntity$Request("ttfile://user", GetFileInfoEntity$FileType.DIR, null));
                        if (C2224101BuX.LIZ[fileInfo.type.ordinal()] == 1) {
                            JSONArray jSONArray = new JSONArray();
                            List<GetFileInfoEntity$FileInfo> fileInfoList = fileInfo.getFileInfoList();
                            if (fileInfoList != null) {
                                for (GetFileInfoEntity$FileInfo getFileInfoEntity$FileInfo : fileInfoList) {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("filePath", getFileInfoEntity$FileInfo.path);
                                    jSONObject.put("createTime", getFileInfoEntity$FileInfo.createTime);
                                    jSONObject.put("size", getFileInfoEntity$FileInfo.size);
                                    jSONArray.put(jSONObject);
                                }
                            }
                            C2224361Bux c2224361Bux = new C2224361Bux();
                            c2224361Bux.LIZ.put("fileList", jSONArray);
                            SandboxJsonObject sandboxJsonObject = c2224361Bux.LIZ;
                            Intrinsics.checkNotNullExpressionValue(sandboxJsonObject, "create().fileList(res).build()");
                            callbackOk(sandboxJsonObject);
                            return;
                        }
                        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "get saved file list fail", 21101, 1, "F").build());
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity12);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity12, "apiInfoEntity");
                    }
                };
            case -1845550614:
                if (!apiName.equals("innerSetStorageSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity13 = C2300181Etx.T;
                return new AbstractC1802420wtZ(iApiRuntime, apiInfoEntity13) { // from class: X.0wtb
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity13) { // from class: X.0wtZ
                            public final BdpAppContext LIZ;

                            public final ApiCallbackData buildMissingParam(String str) {
                                return ApiCallbackData.Builder.createFail(getApiName(), String.format("%s is invalid", str), 20000, 99, "F").build();
                            }

                            /* JADX WARN: Removed duplicated region for block: B:22:0x0083  */
                            /* JADX WARN: Removed duplicated region for block: B:27:0x0094  */
                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData handleApi(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo r13) {
                                /*
                                    Method dump skipped, instructions count: 255
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1802420wtZ.handleApi(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo):com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData");
                            }

                            {
                                super(iApiRuntime, apiInfoEntity13);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity13, "apiInfoEntity");
                    }
                };
            case -1824708111:
                if (apiName.equals("setLocMarkerIcon")) {
                    return new SetLocMarkerIconHandler(iApiRuntime, C2300181Etx.LJJLIIIJ);
                }
                return null;
            case -1818247384:
                if (apiName.equals("translateMarker")) {
                    return new TranslateMarkerHandler(iApiRuntime, C2300181Etx.LJJJZ);
                }
                return null;
            case -1813545045:
                if (!apiName.equals("measureText")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity14 = C2300181Etx.LJJZ;
                return new AbstractC1796630wkE(iApiRuntime, apiInfoEntity14) { // from class: X.0wkG
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsSyncApiHandler(iApiRuntime, apiInfoEntity14) { // from class: X.0wkE
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C1796640wkF c1796640wkF = new C1796640wkF(apiInvokeInfo2);
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                CanvasService canvasService = (CanvasService) this.LIZ.getService(CanvasService.class);
                                Integer num = c1796640wkF.LIZ;
                                Intrinsics.checkNotNullExpressionValue(num, "paramParser.fontSize");
                                int iIntValue = num.intValue();
                                JSONArray jSONArray = c1796640wkF.LIZIZ;
                                String str = c1796640wkF.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.text");
                                return buildOkResult(new SandboxJsonObject(canvasService.measureText(iIntValue, jSONArray, str)));
                            }

                            {
                                super(iApiRuntime, apiInfoEntity14);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity14, "apiInfoEntity");
                    }
                };
            case -1812996649:
                if (!apiName.equals("applyUpdate")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity15 = C2300181Etx.LJL;
                return new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity15) { // from class: X.0Ibw
                    public final IApiRuntime LIZ;

                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        ((LaunchAppService) this.LIZ.getAppContext().getService(LaunchAppService.class)).restartApp(true, "async update");
                        callbackOk();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity15);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity15, "apiInfoEntity");
                        this.LIZ = iApiRuntime;
                    }
                };
            case -1805455188:
                if (apiName.equals("lineUpEnd")) {
                    return new LineUpEndApiHandler(iApiRuntime, C2300181Etx.LJIILJJIL);
                }
                return null;
            case -1789590582:
                if (!apiName.equals("innerGetMetaDataSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity16 = C2300181Etx.LLLLZI;
                return new AbstractC495520JOp(iApiRuntime, apiInfoEntity16) { // from class: X.0JOs
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity16) { // from class: X.0JOp
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                boolean z;
                                Object string;
                                C495530JOq c495530JOq = new C495530JOq(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c495530JOq.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                String str = c495530JOq.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.key");
                                if (str.length() == 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), String.format("%s is invalid", "key"), 20000, 99, "F").build();
                                    Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "buildMissingParam(\"key\")");
                                    return apiCallbackDataBuild;
                                }
                                boolean zAreEqual = Intrinsics.areEqual(c495530JOq.LIZJ, Boolean.TRUE);
                                try {
                                    MiniAppMetaInfo miniAppMetaInfo = ((AbsPkgSource) this.LIZ.getService(AbsPkgSource.class)).loadMiniAppFileDao().getOrThrow().metaInfo;
                                    Object objOpt = miniAppMetaInfo.getOriginData().opt(c495530JOq.LIZIZ);
                                    if (objOpt == null) {
                                        ApiCallbackData apiCallbackDataBuild2 = ApiCallbackData.Builder.createFail(getApiName(), String.format("data not found, key=%s", c495530JOq.LIZIZ), 21101, 1, "F").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild2, "buildDataNotFound(paramParser.key)");
                                        return apiCallbackDataBuild2;
                                    }
                                    if (zAreEqual) {
                                        if (objOpt instanceof String) {
                                            string = SafetyUtil.AESEncrypt(miniAppMetaInfo.getEncryKey(), miniAppMetaInfo.getEncryIV(), (String) objOpt);
                                            if (string == null) {
                                                string = "";
                                            }
                                        } else {
                                            return buildInternalError("type error");
                                        }
                                    } else if ((objOpt instanceof Number) || (objOpt instanceof Boolean)) {
                                        string = (Serializable) objOpt;
                                    } else {
                                        string = objOpt.toString();
                                    }
                                    C495540JOr c495540JOr = new C495540JOr();
                                    c495540JOr.LIZ.put("data", string);
                                    return buildOkResult(c495540JOr.LIZ);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.bd.cp.im.ha.inn22.api22", "hapi", "java/lang/Throwable", ProfileManager.VERSION);
                                    String stackTraceString = Log.getStackTraceString(th);
                                    Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(t)");
                                    return buildInternalError(stackTraceString);
                                }
                            }

                            {
                                super(iApiRuntime, apiInfoEntity16);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity16, "apiInfoEntity");
                    }
                };
            case -1786198341:
                if (apiName.equals("addToFavorites")) {
                    return new AddToFavoritesApiHandler(iApiRuntime, C2300181Etx.LLILZ);
                }
                return null;
            case -1783702497:
                if (!apiName.equals("innerRecordAuthorizeResult")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity17 = C2300181Etx.LLILII;
                return new AbstractC479020Ijh(iApiRuntime, apiInfoEntity17) { // from class: X.0Ijj
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity17) { // from class: X.0Ijh
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                long j;
                                C479030Iji c479030Iji = new C479030Iji(apiInvokeInfo2);
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                SharedPreferences permissionSp = ((PreferenceService) this.LIZ.getService(PreferenceService.class)).getPermissionSp();
                                if (permissionSp == null) {
                                    callbackInternalError("sp is null");
                                    return;
                                }
                                JSONObject jSONObject = c479030Iji.LIZ;
                                if (jSONObject != null) {
                                    Iterator<String> itKeys = jSONObject.keys();
                                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys()");
                                    while (itKeys.hasNext()) {
                                        String next = itKeys.next();
                                        try {
                                            permissionSp.edit().putBoolean(next, JSONObjectProtectorUtils.getBoolean(jSONObject, next)).apply();
                                            if (next.equals("lifeService.address")) {
                                                BdpAppContext context = this.LIZ;
                                                Intrinsics.checkNotNullExpressionValue(context, "context");
                                                PermissionRequester permissionRequester = new PermissionRequester(context);
                                                if (JSONObjectProtectorUtils.getBoolean(jSONObject, next)) {
                                                    j = 1;
                                                } else {
                                                    j = 2;
                                                }
                                                permissionRequester.requestUpdateLiveAddressAuth(new C476770Ig4(new C476780Ig5(j))).start();
                                            }
                                        } catch (JSONException e) {
                                            CatcherTrace.reportThrowable(e, "c.b.bd.cp.im.ha.per.inn31", "hapi", "org/json/JSONException", ProfileManager.VERSION);
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("invalid value, scope:");
                                            sb.append(next);
                                            BdpLogger.e("InnerRecordAuthorizeResultApiHandler", StringBuilderCache.release(sb));
                                        }
                                    }
                                }
                                callbackOk();
                            }

                            {
                                super(iApiRuntime, apiInfoEntity17);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity17, "apiInfoEntity");
                    }
                };
            case -1756355064:
                if (!apiName.equals("getConnectedWifi")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity18 = C2300181Etx.LLLIIL;
                return new AbstractC1799130woG(iApiRuntime, apiInfoEntity18) { // from class: X.0woE
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        INetworkManagerCn networkManagerCn = ((DeviceServiceCn) this.LIZ.getService(DeviceServiceCn.class)).getNetworkManagerCn();
                        if (!networkManagerCn.isWifiEnable()) {
                            callbackData(ApiCallbackData.Builder.createFail(getApiName(), "wifi not turned on", 21300, 1, "U").build());
                            return;
                        }
                        BdpPermissionService bdpPermissionService = (BdpPermissionService) BdpManager.getInst().getService(BdpPermissionService.class);
                        if (!bdpPermissionService.hasPermission(this.LIZ.getApplicationContext(), "android.permission.ACCESS_COARSE_LOCATION") && !bdpPermissionService.hasPermission(this.LIZ.getApplicationContext(), "android.permission.ACCESS_FINE_LOCATION")) {
                            callbackData(ApiCallbackData.Builder.createFail(getApiName(), "have no location auth", 21101, 3, "U").build());
                            return;
                        }
                        INetworkManagerCn.WifiInfo connectWifiInfo = networkManagerCn.getConnectWifiInfo();
                        if (!connectWifiInfo.isValid()) {
                            callbackData(ApiCallbackData.Builder.createFail(getApiName(), "invalid SSID", 21100, 2, "U").build());
                            return;
                        }
                        C1799140woH c1799140woH = new C1799140woH();
                        c1799140woH.LIZ.put("SSID", connectWifiInfo.getSSID());
                        c1799140woH.LIZ.put("BSSID", connectWifiInfo.getBSSID());
                        c1799140woH.LIZ.put("secure", Boolean.valueOf(connectWifiInfo.getSecure()));
                        c1799140woH.LIZ.put("signalStrength", Integer.valueOf(connectWifiInfo.getSignalStrength()));
                        callbackOk(c1799140woH.LIZ);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity18);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity18, "apiInfoEntity");
                    }
                };
            case -1753281062:
                if (!apiName.equals("offGetWifiList")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity19 = C2300181Etx.LLLILZ;
                return new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity19) { // from class: X.0wnJ
                    public final IApiRuntime LIZ;

                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                    public final void handleApi(final ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        INetworkManagerCn networkManagerCn = ((DeviceServiceCn) this.LIZ.getAppContext().getService(DeviceServiceCn.class)).getNetworkManagerCn();
                        if (TextUtils.equals(getApiName(), "onGetWifiList")) {
                            ExtendDataFetchResult<PermissionFilterResult, AuthorizeError> extendDataFetchResultFilterRequestPermission = ((AuthorizationService) this.LIZ.getAppContext().getService(AuthorizationService.class)).getAuthorizeManager().filterRequestPermission(new AppPermissionRequest(CollectionsKt__CollectionsJVMKt.listOf(MiniAppPermissions.LOCATION), null));
                            if (extendDataFetchResultFilterRequestPermission.isAuthDenyError()) {
                                callbackAuthDeny();
                                return;
                            }
                            if (extendDataFetchResultFilterRequestPermission.isPrivacyScopeBeyondError()) {
                                callbackPrivacyScopeBeyond();
                                return;
                            }
                            if (extendDataFetchResultFilterRequestPermission.isCustomerBizError()) {
                                callbackAuthDeny();
                                return;
                            }
                            if (extendDataFetchResultFilterRequestPermission.isSuccess()) {
                                PermissionFilterResult data = extendDataFetchResultFilterRequestPermission.getData();
                                Intrinsics.checkNotNull(data);
                                PermissionFilterResult permissionFilterResult = data;
                                if (!permissionFilterResult.needAuthAppPermissions.isEmpty()) {
                                    callbackAuthDeny();
                                    return;
                                } else if (!permissionFilterResult.needAuthSystemPermissions.isEmpty()) {
                                    callbackSystemAuthDeny();
                                    return;
                                }
                            }
                            networkManagerCn.registerCpApiWifiListScanListener(new INetworkManagerCn.WifiListScanListener() { // from class: X.0woF
                                @Override // com.bytedance.bdp.appbase.service.protocol.device.manager.INetworkManagerCn.WifiListScanListener
                                public final void onReceiveWifiList(List<INetworkManagerCn.WifiInfo> wifiInfoList) {
                                    Intrinsics.checkNotNullParameter(wifiInfoList, "wifiInfoList");
                                    JSONArray jSONArray = new JSONArray();
                                    for (INetworkManagerCn.WifiInfo wifiInfo : wifiInfoList) {
                                        if (wifiInfo.isValid()) {
                                            SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                                            sandboxJsonObject.put("SSID", wifiInfo.getSSID());
                                            sandboxJsonObject.put("BSSID", wifiInfo.getBSSID());
                                            sandboxJsonObject.put("secure", Boolean.valueOf(wifiInfo.getSecure()));
                                            sandboxJsonObject.put("signalStrength", Integer.valueOf(wifiInfo.getSignalStrength()));
                                            jSONArray.put(sandboxJsonObject.toJson());
                                        }
                                    }
                                    IApiRuntimeBase apiRuntime = apiInvokeInfo2.getApiRuntime();
                                    ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
                                    IApiRuntimeBase currentApiRuntime = getCurrentApiRuntime();
                                    C1799150woI c1799150woI = new C1799150woI();
                                    c1799150woI.LIZ.put("wifiList", jSONArray);
                                    apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, "onGetWifiList", new BdpCpApiInvokeParam(c1799150woI.LIZ)).build());
                                }
                            });
                        } else {
                            networkManagerCn.unregisterCpApiWifiListScanListener();
                        }
                        callbackOk();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity19);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity19, "apiInfoEntity");
                        this.LIZ = iApiRuntime;
                    }
                };
            case -1711159612:
                if (!apiName.equals("launchAppDirectly")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity20 = C2300181Etx.o;
                return new AbstractC496240JRj(iApiRuntime, apiInfoEntity20) { // from class: X.0JRo
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity20);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity20, "apiInfoEntity");
                    }
                };
            case -1701611132:
                if (apiName.equals("chooseImage")) {
                    return new C496950JUc(iApiRuntime, C2300181Etx.LLJI);
                }
                return null;
            case -1698152435:
                if (apiName.equals("chooseMedia")) {
                    return new C0JUK(iApiRuntime, C2300181Etx.LLLFFI);
                }
                return null;
            case -1689721692:
                if (apiName.equals("chooseVideo")) {
                    return new C497060JUn(iApiRuntime, C2300181Etx.LLJZ);
                }
                return null;
            case -1685952733:
                if (apiName.equals("stopGyroscope")) {
                    return new StopGyroscopeApiHandler(iApiRuntime, C2300181Etx.LJIIJ);
                }
                return null;
            case -1641549650:
                if (!apiName.equals("getSystemInfoSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity21 = C2300181Etx.LJJLIL;
                return new AbstractC2228021C2b(iApiRuntime, apiInfoEntity21) { // from class: X.1C2a
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        IBaseBundleVersionInfo versionInfo;
                        boolean z;
                        float currentPageRatio;
                        String externalVersionStr;
                        String updateVersionStr;
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        double d = 1000000;
                        double dNanoTime = System.nanoTime() / d;
                        HostInfoService hostInfoService = (HostInfoService) this.LIZ.getService(HostInfoService.class);
                        DeviceInfoService deviceInfoService = (DeviceInfoService) this.LIZ.getService(DeviceInfoService.class);
                        BaseBundleModel baseBundle = ((JsRuntimeService) this.LIZ.getService(JsRuntimeService.class)).getBaseBundle();
                        if (baseBundle != null) {
                            versionInfo = baseBundle.getBaseBundleModel().getVersionInfo();
                        } else {
                            versionInfo = null;
                        }
                        RegularHostAppInfo regularHostAppInfo = hostInfoService.getRegularHostAppInfo();
                        RegularDeviceInfo regularDeviceInfo = deviceInfoService.getRegularDeviceInfo();
                        RealtimeDeviceInfo realtimeDeviceInfo = deviceInfoService.getRealtimeDeviceInfo();
                        String officialSystem = regularDeviceInfo.getOfficialSystem();
                        RealtimeDeviceInfo.ScreenInfo screenInfo = realtimeDeviceInfo.getScreenInfo();
                        RealtimeDeviceInfo.DeviceScore deviceScore = realtimeDeviceInfo.getDeviceScore();
                        RealtimeDeviceInfo.ViewSafeArea safeArea = screenInfo.getSafeArea();
                        SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                        sandboxJsonObject.put("cpu", Double.valueOf(deviceScore.getCpu()));
                        sandboxJsonObject.put("gpu", Double.valueOf(deviceScore.getGpu()));
                        sandboxJsonObject.put("memory", Double.valueOf(deviceScore.getMemory()));
                        sandboxJsonObject.put("overall", Double.valueOf(deviceScore.getOverall()));
                        if (deviceScore.getCpu() == 0.0d) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            sandboxJsonObject.put("cpu", -1);
                        }
                        if (deviceScore.getGpu() == 0.0d) {
                            sandboxJsonObject.put("gpu", -1);
                        }
                        if (deviceScore.getMemory() == 0.0d) {
                            sandboxJsonObject.put("memory", -1);
                        }
                        if (deviceScore.getOverall() == 0.0d) {
                            sandboxJsonObject.put("overall", -1);
                        }
                        SandboxJsonObject sandboxJsonObject2 = new SandboxJsonObject();
                        sandboxJsonObject2.put("left", Integer.valueOf(safeArea.getLeft()));
                        sandboxJsonObject2.put("right", Integer.valueOf(safeArea.getRight()));
                        sandboxJsonObject2.put("top", Integer.valueOf(safeArea.getTop()));
                        sandboxJsonObject2.put("bottom", Integer.valueOf(safeArea.getBottom()));
                        sandboxJsonObject2.put("width", Integer.valueOf(safeArea.getWidth()));
                        sandboxJsonObject2.put("height", Integer.valueOf(safeArea.getHeight()));
                        JSONObject json = sandboxJsonObject2.toJson();
                        BdpAppContext bdpAppContext = this.LIZ;
                        if (bdpAppContext instanceof MiniAppContext) {
                            currentPageRatio = ((MiniAppViewService) bdpAppContext.getService(MiniAppViewService.class)).getCurrentPageRatio();
                        } else {
                            currentPageRatio = 0.0f;
                        }
                        SandboxJsonObject sandboxJsonObject3 = new SandboxJsonObject();
                        sandboxJsonObject3.put("receiveJSInvoke", Double.valueOf(dNanoTime));
                        sandboxJsonObject3.put("invokeCallback", Double.valueOf(System.nanoTime() / d));
                        C2228031C2c c2228031C2c = new C2228031C2c();
                        c2228031C2c.LIZ.put("system", officialSystem);
                        c2228031C2c.LIZ.put("platform", regularDeviceInfo.getOsName());
                        c2228031C2c.LIZ.put(Constants.PHONE_BRAND, regularDeviceInfo.getBrand());
                        c2228031C2c.LIZ.put("model", regularDeviceInfo.getModel());
                        c2228031C2c.LIZ.put("version", regularHostAppInfo.getOfficialAppVersion());
                        c2228031C2c.LIZ.put("appName", regularHostAppInfo.getAppName());
                        c2228031C2c.LIZ.put("nativeSDKVersion", MiniAppVersionHelper.INSTANCE.getMiniAppSdkVersion());
                        String str = "";
                        if (versionInfo == null || (externalVersionStr = versionInfo.getExternalVersionStr()) == null) {
                            externalVersionStr = "";
                        }
                        c2228031C2c.LIZ.put("SDKVersion", externalVersionStr);
                        if (versionInfo != null && (updateVersionStr = versionInfo.getUpdateVersionStr()) != null) {
                            str = updateVersionStr;
                        }
                        c2228031C2c.LIZ.put("SDKUpdateVersion", str);
                        c2228031C2c.LIZ.put("screenWidth", Integer.valueOf(screenInfo.getScreenWidth()));
                        c2228031C2c.LIZ.put("screenHeight", Integer.valueOf(screenInfo.getScreenHeight()));
                        c2228031C2c.LIZ.put("windowWidth", Integer.valueOf(screenInfo.getWindowWidth()));
                        c2228031C2c.LIZ.put("windowHeight", Integer.valueOf(screenInfo.getWindowHeight()));
                        c2228031C2c.LIZ.put("fullScreenWindowHeight", Integer.valueOf(screenInfo.getFullScreenWindowHeight()));
                        c2228031C2c.LIZ.put("orientation", DevicesUtil.getScreenOrientation(this.LIZ.getCurrentActivity()));
                        c2228031C2c.LIZ.put("statusBarHeight", Integer.valueOf(screenInfo.getStatusBarHeight()));
                        c2228031C2c.LIZ.put("safeArea", json);
                        c2228031C2c.LIZ.put("pixelRatio", Float.valueOf(screenInfo.getPixelRatio()));
                        c2228031C2c.LIZ.put("fontSizeSetting", Float.valueOf(screenInfo.getFontSizeSetting()));
                        c2228031C2c.LIZ.put("battery", Integer.valueOf(realtimeDeviceInfo.getBattery()));
                        c2228031C2c.LIZ.put("wifiSignal", Integer.valueOf(realtimeDeviceInfo.getWifiSignal()));
                        c2228031C2c.LIZ.put("language", realtimeDeviceInfo.getLanguage());
                        c2228031C2c.LIZ.put("lang", realtimeDeviceInfo.getLanguage());
                        c2228031C2c.LIZ.put("deviceScore", sandboxJsonObject.toJson());
                        c2228031C2c.LIZ.put("__timing", sandboxJsonObject3.toJson());
                        if (this.LIZ instanceof MiniAppContext) {
                            c2228031C2c.LIZ.put("screenRatio", Float.valueOf(currentPageRatio));
                        }
                        return buildOkResult(c2228031C2c.LIZ);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity21);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity21, "apiInfoEntity");
                    }
                };
            case -1595667102:
                if (!apiName.equals("createVideoAd")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity22 = C2300181Etx.LLLZLZ;
                return new AbstractC1805460wyT(iApiRuntime, apiInfoEntity22) { // from class: X.0wyc
                };
            case -1588307528:
                if (apiName.equals("removeRtcRoom")) {
                    return new RemoveRtcRoomApiHandler(iApiRuntime, C2300181Etx.LJJJIL);
                }
                return null;
            case -1574561970:
                if (!apiName.equals("unlinkSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity23 = C2300181Etx.t0;
                return new AbstractC2223971BuK(iApiRuntime, apiInfoEntity23) { // from class: X.1BuL
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity23) { // from class: X.1BuK
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                ApiCallbackData apiCallbackDataBuildInternalError;
                                C1796970wkm c1796970wkm = new C1796970wkm(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1796970wkm.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                String str = c1796970wkm.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.filePath");
                                BaseResult baseResultDeleteFile = ((FileService) this.LIZ.getService(FileService.class)).deleteFile(new DeleteFileEntity$Request(str));
                                int i = C2224031BuQ.LIZ[baseResultDeleteFile.type.ordinal()];
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            if (i != 4) {
                                                Throwable throwable = baseResultDeleteFile.getThrowable();
                                                if (throwable == null || (apiCallbackDataBuildInternalError = buildInternalError(StackUtil.getStackInfoFromThrowable(throwable, 1, 5))) == null) {
                                                    return buildInternalError("operation fail");
                                                }
                                                return apiCallbackDataBuildInternalError;
                                            }
                                            ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), String.format("operation not permitted, %s%s", getApiName(), C400180Ffp.LIZ(str)), 21103, 3, "D").build();
                                            Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "buildNotFile(apiName, Fi…StringNotEmpty(filePath))");
                                            return apiCallbackDataBuild;
                                        }
                                        ApiCallbackData apiCallbackDataBuild2 = ApiCallbackData.Builder.createFail(getApiName(), String.format("no such file or directory, %s%s", getApiName(), C400180Ffp.LIZ(str)), 21102, 2, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild2, "buildNoSuchFile(apiName,…StringNotEmpty(filePath))");
                                        return apiCallbackDataBuild2;
                                    }
                                    ApiCallbackData apiCallbackDataBuild3 = ApiCallbackData.Builder.createFail(getApiName(), String.format("permission denied, %s%s", getApiName(), C400180Ffp.LIZ(str)), 21101, 1, "D").build();
                                    Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild3, "buildWritePermissionDeni…StringNotEmpty(filePath))");
                                    return apiCallbackDataBuild3;
                                }
                                return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                            }

                            {
                                super(iApiRuntime, apiInfoEntity23);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity23, "apiInfoEntity");
                    }
                };
            case -1545063902:
                if (apiName.equals("writeNovelDataSync")) {
                    return new WriteNovelDataApiHandler(iApiRuntime, C2300181Etx.LJJJJIZL);
                }
                return null;
            case -1538744698:
                if (!apiName.equals("setPluginStorage")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity24 = C2300181Etx.Q0;
                return new AbstractC1802460wtd(iApiRuntime, apiInfoEntity24) { // from class: X.0wth
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity24) { // from class: X.0wtd
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                ApiCallbackData apiCallbackDataBuild;
                                C1802480wtf c1802480wtf = new C1802480wtf(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1802480wtf.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                StorageService storageService = (StorageService) this.LIZ.getService(StorageService.class);
                                StorageService.StorageType storageType = StorageService.StorageType.Plugin;
                                String str = c1802480wtf.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.pluginId");
                                String str2 = c1802480wtf.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(str2, "paramParser.key");
                                String str3 = c1802480wtf.LIZLLL;
                                Intrinsics.checkNotNullExpressionValue(str3, "paramParser.data");
                                String str4 = c1802480wtf.LJ;
                                Intrinsics.checkNotNullExpressionValue(str4, "paramParser.dataType");
                                C1802450wtc storageNS = storageService.setStorageNS(storageType, str, str2, str3, str4);
                                if (storageNS.LIZ) {
                                    return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                                }
                                int i = storageNS.LIZIZ;
                                if (i != 2) {
                                    if (i != 3) {
                                        apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), "set storage fail", 21103, 3, "F").build();
                                    } else {
                                        String str5 = storageNS.LIZJ;
                                        if (str5 == null) {
                                            str5 = "";
                                        }
                                        apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), String.format("exceed storage max size %sMb", str5), 21102, 2, "D").build();
                                    }
                                } else {
                                    apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), "exceed storage item max length", 21101, 1, "D").build();
                                }
                                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "{\n                when (…          }\n            }");
                                return apiCallbackDataBuild;
                            }

                            {
                                super(iApiRuntime, apiInfoEntity24);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity24, "apiInfoEntity");
                    }
                };
            case -1528590803:
                if (!apiName.equals("rmdirSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity25 = C2300181Etx.n0;
                return new AbstractC2224621BvN(iApiRuntime, apiInfoEntity25) { // from class: X.1BvQ
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity25) { // from class: X.1BvN
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                ApiCallbackData apiCallbackDataBuildInternalError;
                                C2224631BvO c2224631BvO = new C2224631BvO(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2224631BvO.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                String str = c2224631BvO.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.dirPath");
                                FileService fileService = (FileService) this.LIZ.getService(FileService.class);
                                Boolean bool = c2224631BvO.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(bool, "paramParser.recursive");
                                BaseResult baseResultDeleteDir = fileService.deleteDir(new DeleteDirEntity$Request(str, bool.booleanValue()));
                                int i = C2224641BvP.LIZ[baseResultDeleteDir.type.ordinal()];
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            if (i != 4) {
                                                if (i != 5) {
                                                    Throwable throwable = baseResultDeleteDir.getThrowable();
                                                    if (throwable == null || (apiCallbackDataBuildInternalError = buildInternalError(StackUtil.getStackInfoFromThrowable(throwable, 1, 5))) == null) {
                                                        return buildInternalError("operation fail");
                                                    }
                                                    return apiCallbackDataBuildInternalError;
                                                }
                                                ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), String.format("operation not permitted, %s%s", getApiName(), C400180Ffp.LIZ(str)), 21105, 5, "D").build();
                                                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "buildInvalidPathType(api…fStringNotEmpty(dirPath))");
                                                return apiCallbackDataBuild;
                                            }
                                            ApiCallbackData apiCallbackDataBuild2 = ApiCallbackData.Builder.createFail(getApiName(), "directory not empty", 21103, 3, "D").build();
                                            Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild2, "buildDirNotEmpty()");
                                            return apiCallbackDataBuild2;
                                        }
                                        ApiCallbackData apiCallbackDataBuild3 = ApiCallbackData.Builder.createFail(getApiName(), String.format("no such file or directory, %s%s", getApiName(), C400180Ffp.LIZ(str)), 21102, 2, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild3, "buildNoSuchFile(apiName,…fStringNotEmpty(dirPath))");
                                        return apiCallbackDataBuild3;
                                    }
                                    ApiCallbackData apiCallbackDataBuild4 = ApiCallbackData.Builder.createFail(getApiName(), String.format("permission denied, %s%s", getApiName(), C400180Ffp.LIZ(str)), 21101, 1, "D").build();
                                    Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild4, "buildWritePermissionDeni…fStringNotEmpty(dirPath))");
                                    return apiCallbackDataBuild4;
                                }
                                return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                            }

                            {
                                super(iApiRuntime, apiInfoEntity25);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity25, "apiInfoEntity");
                    }
                };
            case -1501016395:
                if (!apiName.equals("createStreamAudioContext")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity26 = C2300181Etx.LLJJJJLIIL;
                return new AbstractC1795290wi4(iApiRuntime, apiInfoEntity26) { // from class: X.0wi2
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        ((StreamAudioService) this.LIZ.getService(StreamAudioService.class)).createAudioInstance(new InterfaceC1795150whq<Integer>() { // from class: X.0wi3
                            @Override // X.InterfaceC1795150whq
                            public final void onSucceed(Integer num) {
                                int iIntValue = num.intValue();
                                C1795270wi2 c1795270wi2 = this.LIZ;
                                C1795300wi5 c1795300wi5 = new C1795300wi5();
                                c1795300wi5.LIZ.put("audioId", Integer.valueOf(iIntValue));
                                c1795270wi2.callbackOk(c1795300wi5.LIZ);
                            }
                        });
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity26);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity26, "apiInfoEntity");
                    }
                };
            case -1470534714:
                if (!apiName.equals("reLaunch")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity27 = C2300181Etx.LLIIJI;
                return new C0JWD(iApiRuntime, apiInfoEntity27) { // from class: X.0JWF
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity27);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity27, "apiInfoEntity");
                    }

                    @Override // X.C0JWD
                    public final void LIZJ(final C0JWE paramParser, ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        RouteService routeService = (RouteService) this.LIZ.getService(RouteService.class);
                        String str = paramParser.LIZIZ;
                        Intrinsics.checkNotNullExpressionValue(str, "paramParser.url");
                        routeService.reLaunch(str, new InterfaceC473120IaB() { // from class: X.0JWG
                            @Override // X.InterfaceC473120IaB
                            public final void onSucceed() {
                                callbackOk();
                            }

                            @Override // X.InterfaceC473120IaB
                            public final void onFailed(C483960Irf error) {
                                Intrinsics.checkNotNullParameter(error, "error");
                                switch (error.LIZ) {
                                    case 1006:
                                        LIZ();
                                        break;
                                    case 1007:
                                        C0JWF c0jwf = this.LIZ;
                                        c0jwf.callbackData(ApiCallbackData.Builder.createFail(c0jwf.getApiName(), "The plugin page not found", 21104, 4, "D").build());
                                        break;
                                    case 1008:
                                        LIZIZ(paramParser.LIZIZ);
                                        break;
                                    case 1009:
                                    default:
                                        C0JWF c0jwf2 = this.LIZ;
                                        c0jwf2.callbackData(ApiCallbackData.Builder.createFail(c0jwf2.getApiName(), "top view is null", 21301, 1, "D").build());
                                        break;
                                    case 1010:
                                        C0JWF c0jwf3 = this.LIZ;
                                        c0jwf3.callbackData(ApiCallbackData.Builder.createFail(c0jwf3.getApiName(), "The plugin not existed", 21000, 6, "D").build());
                                        break;
                                }
                            }
                        });
                    }
                };
            case -1451584739:
                if (!apiName.equals("preloadLynxComponent")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity28 = C2300181Etx.h;
                return new AbstractC472920IZr(iApiRuntime, apiInfoEntity28) { // from class: X.0IZu
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity28) { // from class: X.0IZr
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                IBaseBundleVersionInfo versionInfo;
                                C472930IZs c472930IZs = new C472930IZs(apiInvokeInfo2);
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("invoke: ");
                                sb.append(c472930IZs.LIZ);
                                BdpLogger.i("preloadLynxComponent", StringBuilderCache.release(sb));
                                String str = c472930IZs.LIZ;
                                if (str == null) {
                                    callbackData(ApiCallbackData.Builder.createFail(getApiName(), "pageUrl is empty", 20000, 99, "D").build());
                                    return;
                                }
                                String pagePath = AppConfigParser.getPagePath(str);
                                Boolean bool = c472930IZs.LIZIZ;
                                if (bool == null) {
                                    bool = Boolean.FALSE;
                                }
                                boolean zBooleanValue = bool.booleanValue();
                                AppConfig appConfigCache = ((AbsPkgSource) this.LIZ.getService(AbsPkgSource.class)).getAppConfigCache(pagePath);
                                if (appConfigCache == null) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("config is null: ");
                                    sb2.append(pagePath);
                                    BdpLogger.e("preloadLynxComponent", StringBuilderCache.release(sb2));
                                } else {
                                    PathConfig pathConfig = appConfigCache.getPathConfig(pagePath);
                                    if (pathConfig != null) {
                                        BdpAnnieContainerService bdpAnnieContainerService = (BdpAnnieContainerService) BdpManager.getInst().getService(BdpAnnieContainerService.class);
                                        BaseBundleModel baseBundle = ((JsRuntimeService) this.LIZ.getService(JsRuntimeService.class)).getBaseBundle();
                                        if (baseBundle != null) {
                                            versionInfo = baseBundle.getBaseBundleModel().getVersionInfo();
                                        } else {
                                            versionInfo = null;
                                        }
                                        String appId = this.LIZ.getAppInfo().getAppId();
                                        if (appId == null) {
                                            appId = "";
                                        }
                                        Map map = (Map) pathConfig.LJIILLIIL.getValue();
                                        if (map != null) {
                                            Iterator it = map.entrySet().iterator();
                                            while (it.hasNext()) {
                                                bdpAnnieContainerService.preloadLynxPage(AppConfigParser.LIZ((String) ((Map.Entry) it.next()).getValue(), appId, versionInfo), zBooleanValue);
                                            }
                                        }
                                        callbackOk();
                                        return;
                                    }
                                }
                                callbackData(ApiCallbackData.Builder.createFail(getApiName(), "pageUrl invalid", 20000, 99, "D").build());
                            }

                            {
                                super(iApiRuntime, apiInfoEntity28);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity28, "apiInfoEntity");
                    }
                };
            case -1446694497:
                if (!apiName.equals("innerClearStorageSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity29 = C2300181Etx.f4860X;
                return new AbstractC1802280wtL(iApiRuntime, apiInfoEntity29) { // from class: X.0wtN
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity29) { // from class: X.0wtL
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo v) {
                                /*
                                    this = this;
                                    X.0wtM r5 = new X.0wtM
                                    r5.<init>(r8)
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r0 = r5.LIZ
                                    if (r0 == 0) goto La
                                    return r0
                                La:
                                    java.lang.String r0 = "apiInvokeInfo"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                                    java.lang.String r1 = r5.LIZIZ
                                    java.lang.String r0 = "paramParser.cacheType"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                    int r0 = r1.length()
                                    r6 = 0
                                    r3 = 1
                                    if (r0 != 0) goto L45
                                    r0 = 1
                                L1f:
                                    java.lang.String r4 = "F"
                                    if (r0 == 0) goto L47
                                    java.lang.String r5 = r7.getApiName()
                                    java.lang.Object[] r1 = new java.lang.Object[r3]
                                    java.lang.String r0 = "cacheType"
                                    r1[r6] = r0
                                    java.lang.String r0 = "%s is invalid"
                                    java.lang.String r2 = java.lang.String.format(r0, r1)
                                    r1 = 99
                                    r0 = 20000(0x4e20, float:2.8026E-41)
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData$Builder r0 = com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData.Builder.createFail(r5, r2, r0, r1, r4)
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r1 = r0.build()
                                    java.lang.String r0 = "buildMissingParam(\"cacheType\")"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                    return r1
                                L45:
                                    r0 = 0
                                    goto L1f
                                L47:
                                    java.lang.String r2 = r5.LIZIZ
                                    int r1 = r2.hashCode()
                                    r0 = -677662361(0xffffffffd79bb167, float:-3.42372479E14)
                                    if (r1 == r0) goto L7a
                                    r0 = 3599307(0x36ebcb, float:5.043703E-39)
                                    if (r1 != r0) goto L9b
                                    java.lang.String r0 = "user"
                                    boolean r0 = r2.equals(r0)
                                    if (r0 == 0) goto L9b
                                    com.bytedance.bdp.appbase.service.protocol.storage.StorageService$StorageType r2 = com.bytedance.bdp.appbase.service.protocol.storage.StorageService.StorageType.InnerUser
                                L62:
                                    com.bytedance.bdp.appbase.context.BdpAppContext r1 = r7.LIZ
                                    java.lang.Class<com.bytedance.bdp.appbase.service.protocol.storage.StorageService> r0 = com.bytedance.bdp.appbase.service.protocol.storage.StorageService.class
                                    com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
                                    com.bytedance.bdp.appbase.service.protocol.storage.StorageService r0 = (com.bytedance.bdp.appbase.service.protocol.storage.StorageService) r0
                                    X.0wtc r0 = r0.clearStorage(r2)
                                    boolean r0 = r0.LIZ
                                    if (r0 == 0) goto L85
                                    r0 = 0
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r1 = com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler.buildOkResult$default(r7, r0, r3, r0)
                                    return r1
                                L7a:
                                    java.lang.String r0 = "forever"
                                    boolean r0 = r2.equals(r0)
                                    if (r0 == 0) goto L9b
                                    com.bytedance.bdp.appbase.service.protocol.storage.StorageService$StorageType r2 = com.bytedance.bdp.appbase.service.protocol.storage.StorageService.StorageType.InnerPermanent
                                    goto L62
                                L85:
                                    java.lang.String r2 = r7.getApiName()
                                    java.lang.String r1 = "clear storage fail"
                                    r0 = 21101(0x526d, float:2.9569E-41)
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData$Builder r0 = com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData.Builder.createFail(r2, r1, r0, r3, r4)
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r1 = r0.build()
                                    java.lang.String r0 = "buildClearFail()"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                    return r1
                                L9b:
                                    java.lang.String r0 = r5.LIZIZ
                                    java.lang.String r5 = r7.getApiName()
                                    java.lang.Object[] r1 = new java.lang.Object[r3]
                                    r1[r6] = r0
                                    java.lang.String r0 = "cacheType is invalid,cacheType=%s"
                                    java.lang.String r2 = java.lang.String.format(r0, r1)
                                    r1 = 2
                                    r0 = 21102(0x526e, float:2.957E-41)
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData$Builder r0 = com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData.Builder.createFail(r5, r2, r0, r1, r4)
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r1 = r0.build()
                                    java.lang.String r0 = "buildInvalidParam(paramParser.cacheType)"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                    return r1
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1802280wtL.handleApi(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo):com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData");
                            }

                            {
                                super(iApiRuntime, apiInfoEntity29);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity29, "apiInfoEntity");
                    }
                };
            case -1423461020:
                if (!apiName.equals("access")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity30 = C2300181Etx.c0;
                return new AbstractC2223931BuG(iApiRuntime, apiInfoEntity30) { // from class: X.1BuH
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity30) { // from class: X.1BuG
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                ApiCallbackData apiCallbackDataBuildInternalError;
                                C1796950wkk c1796950wkk = new C1796950wkk(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1796950wkk.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                String str = c1796950wkk.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.path");
                                BaseResult baseResultAccessFile = ((FileService) this.LIZ.getService(FileService.class)).accessFile(new AccessFileEntity$Request(str));
                                int i = C2224001BuN.LIZ[baseResultAccessFile.type.ordinal()];
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            Throwable throwable = baseResultAccessFile.getThrowable();
                                            if (throwable == null || (apiCallbackDataBuildInternalError = buildInternalError(StackUtil.getStackInfoFromThrowable(throwable, 1, 5))) == null) {
                                                return buildInternalError("operation fail");
                                            }
                                            return apiCallbackDataBuildInternalError;
                                        }
                                        ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), String.format("no such file or directory, %s%s", getApiName(), C400180Ffp.LIZ(str)), 21102, 2, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "buildNoSuchFile(apiName,…nkIfStringNotEmpty(path))");
                                        return apiCallbackDataBuild;
                                    }
                                    ApiCallbackData apiCallbackDataBuild2 = ApiCallbackData.Builder.createFail(getApiName(), String.format("permission denied, %s%s", getApiName(), C400180Ffp.LIZ(str)), 21101, 1, "D").build();
                                    Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild2, "buildPermissionDenied(ap…nkIfStringNotEmpty(path))");
                                    return apiCallbackDataBuild2;
                                }
                                return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                            }

                            {
                                super(iApiRuntime, apiInfoEntity30);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity30, "apiInfoEntity");
                    }
                };
            case -1406748165:
                if (!apiName.equals("writeFile")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity31 = C2300181Etx.w0;
                return new AbstractC2224391Bv0(iApiRuntime, apiInfoEntity31) { // from class: X.1Bv1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity31) { // from class: X.1Bv0
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                ApiCallbackData apiCallbackDataBuildInternalError;
                                C2224421Bv3 c2224421Bv3 = new C2224421Bv3(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2224421Bv3.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                String str = c2224421Bv3.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.filePath");
                                FileService fileService = (FileService) this.LIZ.getService(FileService.class);
                                Object dataFromArrayBuffer = c2224421Bv3.LIZLLL;
                                if (dataFromArrayBuffer == null) {
                                    JSONArray jSONArray = c2224421Bv3.LJ;
                                    if (jSONArray != null) {
                                        dataFromArrayBuffer = ArrayBufferUtil.getDataFromArrayBuffer(jSONArray);
                                    } else {
                                        dataFromArrayBuffer = null;
                                    }
                                }
                                String str2 = c2224421Bv3.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(str2, "paramParser.encoding");
                                BaseResult baseResultWriteFile = fileService.writeFile(new WriteFileEntity$Request(str, dataFromArrayBuffer, str2, false));
                                switch (C2224251Bum.LIZ[baseResultWriteFile.type.ordinal()]) {
                                    case 1:
                                        return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                                    case 2:
                                        ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), String.format("permission denied, %s%s", getApiName(), C400180Ffp.LIZ(str)), 21101, 1, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "{\n                buildW…(filePath))\n            }");
                                        return apiCallbackDataBuild;
                                    case 3:
                                        ApiCallbackData apiCallbackDataBuild2 = ApiCallbackData.Builder.createFail(getApiName(), String.format("no such file or directory, %s%s", getApiName(), C400180Ffp.LIZ(str)), 21102, 2, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild2, "{\n                buildN…(filePath))\n            }");
                                        return apiCallbackDataBuild2;
                                    case 4:
                                        ApiCallbackData apiCallbackDataBuild3 = ApiCallbackData.Builder.createFail(getApiName(), "user dir saved file size limit exceeded", 21103, 3, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild3, "{\n                buildOverSize()\n            }");
                                        return apiCallbackDataBuild3;
                                    case 5:
                                        ApiCallbackData apiCallbackDataBuild4 = ApiCallbackData.Builder.createFail(getApiName(), String.format("operation not permitted, %s%s", getApiName(), C400180Ffp.LIZ(c2224421Bv3.LIZIZ)), 21104, 4, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild4, "{\n                buildI….filePath))\n            }");
                                        return apiCallbackDataBuild4;
                                    case 6:
                                        return AbsApiHandler.Companion.buildParamInvalid(getApiName(), "data");
                                    default:
                                        Throwable throwable = baseResultWriteFile.getThrowable();
                                        if (throwable == null || (apiCallbackDataBuildInternalError = buildInternalError(StackUtil.getStackInfoFromThrowable(throwable, 1, 5))) == null) {
                                            return buildInternalError("operation fail");
                                        }
                                        return apiCallbackDataBuildInternalError;
                                }
                            }

                            {
                                super(iApiRuntime, apiInfoEntity31);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity31, "apiInfoEntity");
                    }
                };
            case -1390505261:
                if (apiName.equals("getCanIUseSync")) {
                    return new ApiCanIUseHandler(iApiRuntime, C2300181Etx.LJIIL);
                }
                return null;
            case -1383206285:
                if (!apiName.equals("previewImage")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity32 = C2300181Etx.LLJILJIL;
                return new C0JJM(iApiRuntime, apiInfoEntity32) { // from class: X.0JJO
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity32) { // from class: X.0JJM
                            public final BdpAppContext LIZ;

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C0JJN c0jjn = new C0JJN(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c0jjn.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                final C0JJO c0jjo = (C0JJO) this;
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                ArrayList arrayList = new ArrayList(c0jjn.LIZJ.length());
                                if (c0jjn.LIZJ.length() == 0) {
                                    c0jjo.callbackData(ApiCallbackData.Builder.createFail(c0jjo.getApiName(), String.format("params %s is required", "urls"), 20000, 99, "D").build());
                                    return;
                                }
                                int length = c0jjn.LIZJ.length();
                                for (int i = 0; i < length; i++) {
                                    String strOptString = c0jjn.LIZJ.optString(i);
                                    Intrinsics.checkNotNullExpressionValue(strOptString, "paramParser.urls.optString(i)");
                                    if (!TextUtils.isEmpty(strOptString)) {
                                        arrayList.add(strOptString);
                                    }
                                }
                                if (arrayList.isEmpty()) {
                                    c0jjo.callbackData(ApiCallbackData.Builder.createFail(c0jjo.getApiName(), "urls have no valid files", 21101, 1, "D").build());
                                    return;
                                }
                                ImageService imageService = (ImageService) c0jjo.LIZ.getService(ImageService.class);
                                String string = apiInvokeInfo2.getJsonParams().toString();
                                String str = c0jjn.LIZIZ;
                                Boolean bool = c0jjn.LIZLLL;
                                if (bool == null) {
                                    bool = Boolean.FALSE;
                                }
                                imageService.previewImage(string, arrayList, null, str, bool.booleanValue(), new ImageService.ResultCallback<List<? extends Integer>>() { // from class: X.0JJL
                                    @Override // com.bytedance.bdp.appbase.service.protocol.media.ImageService.ResultCallback
                                    public final void onSucceed(List<? extends Integer> list) throws JSONException {
                                        List<? extends Integer> result = list;
                                        Intrinsics.checkNotNullParameter(result, "result");
                                        if (!result.isEmpty()) {
                                            JSONObject jSONObject = new JSONObject();
                                            jSONObject.put("invalidId", new JSONArray((Collection) result));
                                            callbackOk(new SandboxJsonObject(jSONObject));
                                            return;
                                        }
                                        callbackOk();
                                    }

                                    @Override // com.bytedance.bdp.appbase.service.protocol.media.ImageService.ResultCallback
                                    public final void onFailed(int i2, String extraMsg) {
                                        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                                        if (i2 != 3) {
                                            if (i2 != 5) {
                                                C0JJO c0jjo2 = c0jjo;
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("cause: ");
                                                sb.append(i2);
                                                sb.append(", errMsg: ");
                                                sb.append(extraMsg);
                                                c0jjo2.callbackInternalError(StringBuilderCache.release(sb));
                                                return;
                                            }
                                            C0JJO c0jjo3 = c0jjo;
                                            c0jjo3.callbackData(ApiCallbackData.Builder.createFail(c0jjo3.getApiName(), "urls have no valid files", 21101, 1, "D").build());
                                            return;
                                        }
                                        callbackInternalError(extraMsg);
                                    }
                                });
                            }

                            {
                                super(iApiRuntime, apiInfoEntity32);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity32, "apiInfoEntity");
                    }
                };
            case -1360764789:
                if (!apiName.equals("vibrateLong")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity33 = C2300181Etx.a;
                return new AbstractC1804270wwY(iApiRuntime, apiInfoEntity33) { // from class: X.0wwX
                    public final long LIZIZ;
                    public final long LIZJ;

                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        long j;
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        IVibrateManager vibrateManager = ((DeviceService) this.LIZ.getService(DeviceService.class)).getVibrateManager();
                        if (!vibrateManager.isVibratorEnable()) {
                            callbackData(ApiCallbackData.Builder.createFail(getApiName(), "vibrator disable", 21300, 1, "U").build());
                            return;
                        }
                        if (TextUtils.equals(getApiName(), "vibrateLong")) {
                            j = this.LIZIZ;
                        } else {
                            j = this.LIZJ;
                        }
                        vibrateManager.vibrate(j);
                        callbackOk();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity33);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity33, "apiInfoEntity");
                        this.LIZIZ = 400L;
                        this.LIZJ = 30L;
                    }
                };
            case -1350947233:
                if (!apiName.equals("setScreenBrightness")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity34 = C2300181Etx.LLZLI;
                return new AbstractC1804170wwO(iApiRuntime, apiInfoEntity34) { // from class: X.0wwQ
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity34) { // from class: X.0wwO
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C1804180wwP c1804180wwP = new C1804180wwP(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1804180wwP.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                final C1804190wwQ c1804190wwQ = (C1804190wwQ) this;
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                double dFloatValue = c1804180wwP.LIZIZ.floatValue();
                                if (0.0d <= dFloatValue && dFloatValue <= 1.0d) {
                                    DeviceService deviceService = (DeviceService) c1804190wwQ.LIZ.getService(DeviceService.class);
                                    Float f = c1804180wwP.LIZIZ;
                                    Intrinsics.checkNotNullExpressionValue(f, "paramParser.value");
                                    deviceService.setScreenBrightness(f.floatValue(), new com.bytedance.bdp.appbase.service.protocol.device.ResultCallback() { // from class: X.0wwN
                                        @Override // com.bytedance.bdp.appbase.service.protocol.device.ResultCallback
                                        public final void onSucceed() {
                                            callbackOk();
                                        }

                                        @Override // com.bytedance.bdp.appbase.service.protocol.device.ResultCallback
                                        public final void onFailed(String extraMsg) {
                                            Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                                            callbackAppInBackground();
                                        }
                                    });
                                    return;
                                }
                                c1804190wwQ.callbackParamOutOfRange("value", 0, 1);
                            }

                            {
                                super(iApiRuntime, apiInfoEntity34);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity34, "apiInfoEntity");
                    }
                };
            case -1334556682:
                if (!apiName.equals("openModalWebview")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity35 = C2300181Etx.x;
                return new AbstractC491200J7z(iApiRuntime, apiInfoEntity35) { // from class: X.0J82
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity35);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity35, "apiInfoEntity");
                    }
                };
            case -1333141828:
                if (apiName.equals("hideShareMenu")) {
                    return new C0JD4(iApiRuntime, C2300181Etx.LLLLLZL);
                }
                return null;
            case -1330493515:
                if (!apiName.equals("saveImageToPhotosAlbum")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity36 = C2300181Etx.LLJIJIL;
                return new AbstractC1798960wnz(iApiRuntime, apiInfoEntity36) { // from class: X.0wo1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity36) { // from class: X.0wnz
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(final ApiInvokeInfo apiInvokeInfo2) {
                                final C1798970wo0 c1798970wo0 = new C1798970wo0(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1798970wo0.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                final C1798980wo1 c1798980wo1 = (C1798980wo1) this;
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                String str = c1798970wo0.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.filePath");
                                if (C0JVT.LIZ(str)) {
                                    c1798980wo1.callbackData(AbsApiHandler.Companion.buildParamInvalid(c1798980wo1.getApiName(), "filePath"));
                                    return;
                                }
                                ImageService imageService = (ImageService) c1798980wo1.LIZ.getService(ImageService.class);
                                String str2 = c1798970wo0.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str2, "paramParser.filePath");
                                imageService.saveImageToAlbum(str2, new ImageService.ResultLessCallback() { // from class: X.0wny
                                    @Override // com.bytedance.bdp.appbase.service.protocol.media.ImageService.ResultLessCallback
                                    public final void onSucceed() {
                                        callbackOk();
                                    }

                                    @Override // com.bytedance.bdp.appbase.service.protocol.media.ImageService.ResultLessCallback
                                    public final void onFailed(int i, String extraMsg, ResultType resultType) {
                                        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                                        if (resultType != null) {
                                            callbackData(CallbackDataHelper.buildCommonErrorResult(apiInvokeInfo2.getApiName(), BaseOperateResult.Companion.createSpecifyCommonError(resultType, null)));
                                        }
                                        if (i != 1) {
                                            if (i != 2) {
                                                if (i != 6) {
                                                    callbackUnknownError("saveImageToAlbum");
                                                    return;
                                                } else {
                                                    C1798980wo1 c1798980wo12 = c1798980wo1;
                                                    c1798980wo12.callbackData(ApiCallbackData.Builder.createFail(c1798980wo12.getApiName(), "can't support this image format", 21102, 2, "D").build());
                                                    return;
                                                }
                                            }
                                            C1798980wo1 c1798980wo13 = c1798980wo1;
                                            c1798980wo13.callbackData(ApiCallbackData.Builder.createFail(c1798980wo13.getApiName(), String.format("permission denied, %s %s", "read", c1798970wo0.LIZIZ), 21103, 3, "D").build());
                                            return;
                                        }
                                        C1798980wo1 c1798980wo14 = c1798980wo1;
                                        c1798980wo14.callbackData(ApiCallbackData.Builder.createFail(c1798980wo14.getApiName(), String.format("no such file or directory %s", c1798970wo0.LIZIZ), 21101, 1, "D").build());
                                    }
                                });
                            }

                            {
                                super(iApiRuntime, apiInfoEntity36);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity36, "apiInfoEntity");
                    }
                };
            case -1325329299:
                if (apiName.equals("operateBgAudio")) {
                    return new C1793930wfs(iApiRuntime, C2300181Etx.LLJLL);
                }
                return null;
            case -1321203688:
                if (apiName.equals("removeVideoPlayer")) {
                    return new RemoveVideoPlayerApiHandler(iApiRuntime, C2300181Etx.LJJ);
                }
                return null;
            case -1316780025:
                if (apiName.equals("addShortcut")) {
                    return new ApiAddShortcutHandler(iApiRuntime, C2300181Etx.LLILL);
                }
                return null;
            case -1306457281:
                if (!apiName.equals("hideNavigationBarLoading")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity37 = C2300181Etx.LLLJL;
                return new C0JW4(iApiRuntime, apiInfoEntity37) { // from class: X.0JW3
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        ((TitleBarService) this.LIZ.getService(TitleBarService.class)).setNavigationBarLoadingVisibility(false, new ResultCallback() { // from class: X.0JW2
                            @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
                            public final void onSucceed() {
                                callbackOk();
                            }

                            @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
                            public final void onFailed(int i, String extraMsg) {
                                Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                                if (i != 2) {
                                    if (i != 3) {
                                        callbackInternalError(extraMsg);
                                        return;
                                    } else {
                                        C0JW3 c0jw3 = this.LIZ;
                                        c0jw3.callbackData(ApiCallbackData.Builder.Companion.createFail(c0jw3.getApiName(), extraMsg, 21201, 78, "D").build());
                                        return;
                                    }
                                }
                                C0JW3 c0jw32 = this.LIZ;
                                c0jw32.callbackData(ApiCallbackData.Builder.createFail(c0jw32.getApiName(), "Can't use with custom navigation bar.", 21100, 1, "D").build());
                            }
                        });
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity37);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity37, "apiInfoEntity");
                    }
                };
            case -1274627634:
                if (!apiName.equals("getStorageInfoSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity38 = C2300181Etx.LLLLZLLLI;
                return new AbstractC1802560wtn(iApiRuntime, apiInfoEntity38) { // from class: X.0wtl
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        C1802520wtj storageInfo = ((StorageService) this.LIZ.getService(StorageService.class)).getStorageInfo(StorageService.StorageType.Developer);
                        long j = storageInfo.LIZLLL;
                        long j2 = storageInfo.LJ;
                        JSONArray jSONArray = storageInfo.LJFF;
                        C1802570wto c1802570wto = new C1802570wto();
                        c1802570wto.LIZ.put("currentSize", Long.valueOf(j));
                        c1802570wto.LIZ.put("limitSize", Long.valueOf(j2));
                        c1802570wto.LIZ.put("keys", jSONArray);
                        SandboxJsonObject sandboxJsonObject = c1802570wto.LIZ;
                        Intrinsics.checkNotNullExpressionValue(sandboxJsonObject, "create().currentSize(cur…tSize).keys(keys).build()");
                        return buildOkResult(sandboxJsonObject);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity38);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity38, "apiInfoEntity");
                    }
                };
            case -1274080896:
                if (!apiName.equals("stopLocationUpdate")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity39 = C2300181Etx.G0;
                return new AbstractC1801380wrt(iApiRuntime, apiInfoEntity39) { // from class: X.0wrs
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        LocationService locationService = (LocationService) this.LIZ.getService(LocationService.class);
                        if (!locationService.hasStartedLocation()) {
                            callbackData(ApiCallbackData.Builder.createFail(getApiName(), "locationUpdate has not started", 21100, 1, "D").build());
                        } else {
                            locationService.stopLocation();
                            callbackOk();
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity39);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity39, "apiInfoEntity");
                    }
                };
            case -1272570990:
                if (!apiName.equals("startPullDownRefresh")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity40 = C2300181Etx.LLLLIILLL;
                return new AbstractC2223631Btm(iApiRuntime, apiInfoEntity40) { // from class: X.1Btn
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        ((PullDownRefreshService) this.LIZ.getService(PullDownRefreshService.class)).startPullDownRefresh(new ResultCallback() { // from class: X.1Btz
                            @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
                            public final void onSucceed() {
                                callbackOk();
                            }

                            @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
                            public final void onFailed(int i, String extraMsg) {
                                Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                                if (i == 3) {
                                    C2223641Btn c2223641Btn = this.LIZ;
                                    c2223641Btn.callbackData(ApiCallbackData.Builder.Companion.createFail(c2223641Btn.getApiName(), extraMsg, 21201, 78, "D").build());
                                } else {
                                    callbackInternalError(extraMsg);
                                }
                            }
                        });
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity40);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity40, "apiInfoEntity");
                    }
                };
            case -1272165862:
                if (!apiName.equals("getSetting")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity41 = C2300181Etx.LLILLIZIL;
                return new AbstractC2300431EuM(iApiRuntime, apiInfoEntity41) { // from class: X.1Eu3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity41) { // from class: X.1EuM
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C2300451EuO c2300451EuO = new C2300451EuO(apiInvokeInfo2);
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                PreferenceService preferenceService = (PreferenceService) this.LIZ.getService(PreferenceService.class);
                                C2300471EuQ c2300471EuQ = new C2300471EuQ();
                                Boolean bool = c2300451EuO.LIZ;
                                Intrinsics.checkNotNullExpressionValue(bool, "paramParser.withNormalPermission");
                                if (bool.booleanValue()) {
                                    c2300471EuQ.LIZ.put("authSetting", preferenceService.getAuthSetting());
                                }
                                Boolean bool2 = c2300451EuO.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(bool2, "paramParser.withSubscriptions");
                                if (bool2.booleanValue()) {
                                    c2300471EuQ.LIZ.put("subscriptionsSetting", preferenceService.getSubscriptionsSetting());
                                }
                                Boolean bool3 = c2300451EuO.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(bool3, "paramParser.withLifeServiceInfo");
                                if (bool3.booleanValue()) {
                                    c2300471EuQ.LIZ.put("lifeServiceSetting", preferenceService.getLifeServiceSetting());
                                }
                                callbackOk(c2300471EuQ.LIZ);
                            }

                            {
                                super(iApiRuntime, apiInfoEntity41);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity41, "apiInfoEntity");
                    }
                };
            case -1266638902:
                if (!apiName.equals("operateUploadTask")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity42 = C2300181Etx.LLFF;
                return new AbstractC2229281C6x(iApiRuntime, apiInfoEntity42) { // from class: X.1C6y
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity42) { // from class: X.1C6x
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C2229271C6w c2229271C6w = new C2229271C6w(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2229271C6w.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                CpUploadService cpUploadService = (CpUploadService) this.LIZ.getService(CpUploadService.class);
                                Integer num = c2229271C6w.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(num, "paramParser.uploadTaskId");
                                int iIntValue = num.intValue();
                                String str = c2229271C6w.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.operationType");
                                cpUploadService.operateTask(iIntValue, str);
                                callbackOk();
                            }

                            {
                                super(iApiRuntime, apiInfoEntity42);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity42, "apiInfoEntity");
                    }
                };
            case -1251412231:
                if (!apiName.equals("renameSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity43 = C2300181Etx.l0;
                return new AbstractC2224521BvD(iApiRuntime, apiInfoEntity43) { // from class: X.1BvG
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity43) { // from class: X.1BvD
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                ApiCallbackData apiCallbackDataBuildInternalError;
                                C2224541BvF c2224541BvF = new C2224541BvF(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2224541BvF.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                String str = c2224541BvF.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.oldPath");
                                String str2 = c2224541BvF.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(str2, "paramParser.newPath");
                                BaseResult baseResultRenameFile = ((FileService) this.LIZ.getService(FileService.class)).renameFile(new RenameFileEntity$Request(str, str2));
                                switch (C2224531BvE.LIZ[baseResultRenameFile.type.ordinal()]) {
                                    case 1:
                                        return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                                    case 2:
                                        ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), "user dir saved file size limit exceeded", 21104, 4, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "buildOversize()");
                                        return apiCallbackDataBuild;
                                    case 3:
                                        ApiCallbackData apiCallbackDataBuild2 = ApiCallbackData.Builder.createFail(getApiName(), String.format("permission denied, %s %s ->%s", getApiName(), str, C400180Ffp.LIZ(str2)), 21101, 1, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild2, "buildPermissionDenied(ap…fStringNotEmpty(newPath))");
                                        return apiCallbackDataBuild2;
                                    case 4:
                                        ApiCallbackData apiCallbackDataBuild3 = ApiCallbackData.Builder.createFail(getApiName(), String.format("no such file or directory, %s %s ->%s", getApiName(), str, C400180Ffp.LIZ(str2)), 21102, 2, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild3, "buildNoSuchFile(apiName,…fStringNotEmpty(newPath))");
                                        return apiCallbackDataBuild3;
                                    case 5:
                                        ApiCallbackData apiCallbackDataBuildInvalidPathType = buildInvalidPathType(getApiName(), C400180Ffp.LIZ(str2));
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildInvalidPathType, "buildInvalidPathType(api…fStringNotEmpty(newPath))");
                                        return apiCallbackDataBuildInvalidPathType;
                                    case 6:
                                        ApiCallbackData apiCallbackDataBuildInvalidPathType2 = buildInvalidPathType(getApiName(), C400180Ffp.LIZ(str2));
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildInvalidPathType2, "buildInvalidPathType(api…fStringNotEmpty(newPath))");
                                        return apiCallbackDataBuildInvalidPathType2;
                                    default:
                                        Throwable throwable = baseResultRenameFile.getThrowable();
                                        if (throwable == null || (apiCallbackDataBuildInternalError = buildInternalError(StackUtil.getStackInfoFromThrowable(throwable, 1, 5))) == null) {
                                            return buildInternalError("operation fail");
                                        }
                                        return apiCallbackDataBuildInternalError;
                                }
                            }

                            {
                                super(iApiRuntime, apiInfoEntity43);
                                this.LIZ = iApiRuntime.getAppContext();
                            }

                            public final ApiCallbackData buildInvalidPathType(String str, String str2) {
                                return ApiCallbackData.Builder.createFail(getApiName(), String.format("operation not permitted, %s%s", str, str2), 21103, 3, "D").build();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity43, "apiInfoEntity");
                    }
                };
            case -1225644142:
                if (!apiName.equals("setKeepScreenOn")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity44 = C2300181Etx.LLZLLIL;
                return new AbstractC1800790wqw(iApiRuntime, apiInfoEntity44) { // from class: X.0wqy
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity44) { // from class: X.0wqw
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C1800800wqx c1800800wqx = new C1800800wqx(apiInvokeInfo2);
                                C1800810wqy c1800810wqy = (C1800810wqy) this;
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                IScreenManager screenManager = ((DeviceService) c1800810wqy.LIZ.getService(DeviceService.class)).getScreenManager();
                                Boolean bool = c1800800wqx.LIZ;
                                Intrinsics.checkNotNullExpressionValue(bool, "paramParser.keepScreenOn");
                                screenManager.setKeepScreenOnState(bool.booleanValue(), new SimpleOperateListenerWrapper() { // from class: X.0wqv
                                    @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleOperateListener
                                    public final void onSuccess() {
                                        callbackOk();
                                    }

                                    {
                                        super(this.LIZIZ);
                                    }
                                });
                            }

                            {
                                super(iApiRuntime, apiInfoEntity44);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity44, "apiInfoEntity");
                    }
                };
            case -1193916087:
                if (apiName.equals("createDownloadTask")) {
                    return new CreateDownloadTaskApiHandler(iApiRuntime, C2300181Etx.LJZI);
                }
                return null;
            case -1166168941:
                if (!apiName.equals("getStorageInfo")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity45 = C2300181Etx.LLLLZLLIL;
                return new AbstractC1802560wtn(iApiRuntime, apiInfoEntity45) { // from class: X.0wtl
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        C1802520wtj storageInfo = ((StorageService) this.LIZ.getService(StorageService.class)).getStorageInfo(StorageService.StorageType.Developer);
                        long j = storageInfo.LIZLLL;
                        long j2 = storageInfo.LJ;
                        JSONArray jSONArray = storageInfo.LJFF;
                        C1802570wto c1802570wto = new C1802570wto();
                        c1802570wto.LIZ.put("currentSize", Long.valueOf(j));
                        c1802570wto.LIZ.put("limitSize", Long.valueOf(j2));
                        c1802570wto.LIZ.put("keys", jSONArray);
                        SandboxJsonObject sandboxJsonObject = c1802570wto.LIZ;
                        Intrinsics.checkNotNullExpressionValue(sandboxJsonObject, "create().currentSize(cur…tSize).keys(keys).build()");
                        return buildOkResult(sandboxJsonObject);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity45);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity45, "apiInfoEntity");
                    }
                };
            case -1165860224:
                if (!apiName.equals("getStorageSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity46 = C2300181Etx.LLLLZLL;
                return new AbstractC1802080wt1(iApiRuntime, apiInfoEntity46) { // from class: X.0wt4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity46) { // from class: X.0wt1
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C1802090wt2 c1802090wt2 = new C1802090wt2(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1802090wt2.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                StorageService storageService = (StorageService) this.LIZ.getService(StorageService.class);
                                StorageService.StorageType storageType = StorageService.StorageType.Developer;
                                String str = c1802090wt2.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.key");
                                C1802120wt5 storage = storageService.getStorage(storageType, str);
                                if (storage.LIZ) {
                                    C1802100wt3 c1802100wt3 = new C1802100wt3();
                                    c1802100wt3.LIZ.put("data", storage.LIZLLL);
                                    c1802100wt3.LIZ.put("dataType", storage.LJ);
                                    return buildOkResult(c1802100wt3.LIZ);
                                }
                                String str2 = c1802090wt2.LIZIZ;
                                C1802100wt3 c1802100wt32 = new C1802100wt3();
                                c1802100wt32.LIZ.put("data", storage.LIZLLL);
                                c1802100wt32.LIZ.put("dataType", storage.LJ);
                                SandboxJsonObject sandboxJsonObject = c1802100wt32.LIZ;
                                ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(getApiName(), String.format("data not found, key == %s", str2), 21101, 1, "D");
                                builderCreateFail.responseData(sandboxJsonObject);
                                ApiCallbackData apiCallbackDataBuild = builderCreateFail.build();
                                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "{\n                buildD…e).build())\n            }");
                                return apiCallbackDataBuild;
                            }

                            {
                                super(iApiRuntime, apiInfoEntity46);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity46, "apiInfoEntity");
                    }
                };
            case -1142033889:
                if (!apiName.equals("accessSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity47 = C2300181Etx.d0;
                return new AbstractC2223931BuG(iApiRuntime, apiInfoEntity47) { // from class: X.1BuH
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity47) { // from class: X.1BuG
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                ApiCallbackData apiCallbackDataBuildInternalError;
                                C1796950wkk c1796950wkk = new C1796950wkk(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1796950wkk.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                String str = c1796950wkk.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.path");
                                BaseResult baseResultAccessFile = ((FileService) this.LIZ.getService(FileService.class)).accessFile(new AccessFileEntity$Request(str));
                                int i = C2224001BuN.LIZ[baseResultAccessFile.type.ordinal()];
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            Throwable throwable = baseResultAccessFile.getThrowable();
                                            if (throwable == null || (apiCallbackDataBuildInternalError = buildInternalError(StackUtil.getStackInfoFromThrowable(throwable, 1, 5))) == null) {
                                                return buildInternalError("operation fail");
                                            }
                                            return apiCallbackDataBuildInternalError;
                                        }
                                        ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), String.format("no such file or directory, %s%s", getApiName(), C400180Ffp.LIZ(str)), 21102, 2, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "buildNoSuchFile(apiName,…nkIfStringNotEmpty(path))");
                                        return apiCallbackDataBuild;
                                    }
                                    ApiCallbackData apiCallbackDataBuild2 = ApiCallbackData.Builder.createFail(getApiName(), String.format("permission denied, %s%s", getApiName(), C400180Ffp.LIZ(str)), 21101, 1, "D").build();
                                    Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild2, "buildPermissionDenied(ap…nkIfStringNotEmpty(path))");
                                    return apiCallbackDataBuild2;
                                }
                                return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                            }

                            {
                                super(iApiRuntime, apiInfoEntity47);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity47, "apiInfoEntity");
                    }
                };
            case -1129777333:
                if (apiName.equals("setVideoWaterMark")) {
                    return new SetVideoWaterMarkApiHandler(iApiRuntime, C2300181Etx.LJJIFFI);
                }
                return null;
            case -1122086302:
                if (apiName.equals("operateRecorder")) {
                    return new C1793240wel(iApiRuntime, C2300181Etx.LLJJIJI);
                }
                return null;
            case -1108226090:
                if (apiName.equals("deleteNovelDataSync")) {
                    return new DeleteNovelDataApiHandler(iApiRuntime, C2300181Etx.LJJJJLI);
                }
                return null;
            case -1093043208:
                if (!apiName.equals("operateInnerUploadTask")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity48 = C2300181Etx.LLFII;
                return new AbstractC2229281C6x(iApiRuntime, apiInfoEntity48) { // from class: X.1C6y
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity48) { // from class: X.1C6x
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C2229271C6w c2229271C6w = new C2229271C6w(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2229271C6w.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                CpUploadService cpUploadService = (CpUploadService) this.LIZ.getService(CpUploadService.class);
                                Integer num = c2229271C6w.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(num, "paramParser.uploadTaskId");
                                int iIntValue = num.intValue();
                                String str = c2229271C6w.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.operationType");
                                cpUploadService.operateTask(iIntValue, str);
                                callbackOk();
                            }

                            {
                                super(iApiRuntime, apiInfoEntity48);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity48, "apiInfoEntity");
                    }
                };
            case -1086481308:
                if (!apiName.equals("preloadMiniProgram")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity49 = C2300181Etx.w;
                return new AbstractC487890Iy0(iApiRuntime, apiInfoEntity49) { // from class: X.0Iy3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity49) { // from class: X.0Iy0
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                JSONArray jSONArrayOptJSONArray;
                                C487910Iy2 c487910Iy2 = new C487910Iy2(apiInvokeInfo2);
                                final C487920Iy3 c487920Iy3 = (C487920Iy3) this;
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                String appId = c487920Iy3.LIZ.getAppInfo().getAppId();
                                if (appId == null) {
                                    appId = "";
                                }
                                Lazy lazy = PreloadGameEnvAB.LIZ;
                                boolean z = true;
                                JSONObject settings = MiniAppSettingsHelper.getSettings((Enum<?>[]) new Enum[]{Settings.BDP_PRELOAD_OPEN_API_CONFIG});
                                if (settings != null) {
                                    jSONArrayOptJSONArray = settings.optJSONArray(Settings.PreloadOpenApiConfig.PRELOAD_GAME_ENV_APP_LIST.toString());
                                } else {
                                    jSONArrayOptJSONArray = null;
                                }
                                if (appId.length() != 0 && jSONArrayOptJSONArray != null) {
                                    int length = jSONArrayOptJSONArray.length();
                                    for (int i = 0; i < length; i++) {
                                        if (Intrinsics.areEqual(appId, jSONArrayOptJSONArray.optString(i))) {
                                            HostProcessBridge.preloadGameEnv();
                                            break;
                                        }
                                    }
                                    z = false;
                                } else {
                                    z = false;
                                }
                                JSONArray jSONArray = c487910Iy2.LIZ;
                                if (jSONArray != null && jSONArray.length() != 0) {
                                    ((InnerService) c487920Iy3.LIZ.getService(InnerService.class)).preloadMiniProgram(apiInvokeInfo2.getJsonParams().toString(), new InnerService.ICallbackResult() { // from class: X.0Iy1
                                        @Override // com.bytedance.bdp.appbase.service.protocol.inner.InnerService.ICallbackResult
                                        public final void onSuccess(JSONObject jSONObject) {
                                            callbackOk();
                                        }

                                        @Override // com.bytedance.bdp.appbase.service.protocol.inner.InnerService.ICallbackResult
                                        public final void onFail(Integer num, String str) {
                                            if (Intrinsics.areEqual(str, "Empty app list")) {
                                                C487920Iy3 c487920Iy32 = c487920Iy3;
                                                c487920Iy32.callbackData(ApiCallbackData.Builder.createFail(c487920Iy32.getApiName(), "Empty app list", 20000, 99, "D").build());
                                            } else if (Intrinsics.areEqual(str, "No valid appid")) {
                                                C487920Iy3 c487920Iy33 = c487920Iy3;
                                                c487920Iy33.callbackData(ApiCallbackData.Builder.createFail(c487920Iy33.getApiName(), "No valid appid", 21100, 1, "D").build());
                                            } else {
                                                C487920Iy3 c487920Iy34 = c487920Iy3;
                                                if (str == null) {
                                                    str = "unknown";
                                                }
                                                c487920Iy34.callbackInternalError(str);
                                            }
                                        }
                                    });
                                } else if (z) {
                                    c487920Iy3.callbackOk();
                                } else {
                                    c487920Iy3.callbackData(ApiCallbackData.Builder.createFail(c487920Iy3.getApiName(), "Empty app list", 20000, 99, "D").build());
                                }
                            }

                            {
                                super(iApiRuntime, apiInfoEntity49);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity49, "apiInfoEntity");
                    }
                };
            case -1073014076:
                if (!apiName.equals("innerGetStorageInfoSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity50 = C2300181Etx.Z;
                return new AbstractC1802380wtV(iApiRuntime, apiInfoEntity50) { // from class: X.0wtY
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity50) { // from class: X.0wtV
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                StorageService.StorageType storageType;
                                C1802390wtW c1802390wtW = new C1802390wtW(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1802390wtW.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                String str = c1802390wtW.LIZIZ;
                                int iHashCode = str.hashCode();
                                if (iHashCode != -677662361) {
                                    if (iHashCode == 3599307 && str.equals("user")) {
                                        storageType = StorageService.StorageType.InnerUser;
                                        JSONArray jSONArray = ((StorageService) this.LIZ.getService(StorageService.class)).getStorageInfo(storageType).LJFF;
                                        C1802400wtX c1802400wtX = new C1802400wtX();
                                        c1802400wtX.LIZ.put("keys", jSONArray);
                                        SandboxJsonObject sandboxJsonObject = c1802400wtX.LIZ;
                                        Intrinsics.checkNotNullExpressionValue(sandboxJsonObject, "create().keys(keys).build()");
                                        return buildOkResult(sandboxJsonObject);
                                    }
                                    ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), String.format("cacheType is invalid,cacheType=%s", c1802390wtW.LIZIZ), 21102, 2, "F").build();
                                    Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "buildInvalidParam(paramParser.cacheType)");
                                    return apiCallbackDataBuild;
                                }
                                if (str.equals("forever")) {
                                    storageType = StorageService.StorageType.InnerPermanent;
                                    JSONArray jSONArray2 = ((StorageService) this.LIZ.getService(StorageService.class)).getStorageInfo(storageType).LJFF;
                                    C1802400wtX c1802400wtX2 = new C1802400wtX();
                                    c1802400wtX2.LIZ.put("keys", jSONArray2);
                                    SandboxJsonObject sandboxJsonObject2 = c1802400wtX2.LIZ;
                                    Intrinsics.checkNotNullExpressionValue(sandboxJsonObject2, "create().keys(keys).build()");
                                    return buildOkResult(sandboxJsonObject2);
                                }
                                ApiCallbackData apiCallbackDataBuild2 = ApiCallbackData.Builder.createFail(getApiName(), String.format("cacheType is invalid,cacheType=%s", c1802390wtW.LIZIZ), 21102, 2, "F").build();
                                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild2, "buildInvalidParam(paramParser.cacheType)");
                                return apiCallbackDataBuild2;
                            }

                            {
                                super(iApiRuntime, apiInfoEntity50);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity50, "apiInfoEntity");
                    }
                };
            case -1072939728:
                if (apiName.equals("addToUserFavorites")) {
                    return new AddToUserFavoritesApiHandler(iApiRuntime, C2300181Etx.LLILZIL);
                }
                return null;
            case -1049954517:
                if (apiName.equals("operateWebVideo")) {
                    return new OperateWebVideoApiHandler(iApiRuntime, C2300181Etx.LJIIZILJ);
                }
                return null;
            case -996417679:
                if (!apiName.equals("appendFileSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity51 = C2300181Etx.A0;
                return new AbstractC2224381Buz(iApiRuntime, apiInfoEntity51) { // from class: X.1Buy
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity51) { // from class: X.1Buz
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                ApiCallbackData apiCallbackDataBuildInternalError;
                                C2224411Bv2 c2224411Bv2 = new C2224411Bv2(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2224411Bv2.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                String str = c2224411Bv2.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.filePath");
                                FileService fileService = (FileService) this.LIZ.getService(FileService.class);
                                Object dataFromArrayBuffer = c2224411Bv2.LIZLLL;
                                if (dataFromArrayBuffer == null) {
                                    JSONArray jSONArray = c2224411Bv2.LJ;
                                    if (jSONArray != null) {
                                        dataFromArrayBuffer = ArrayBufferUtil.getDataFromArrayBuffer(jSONArray);
                                    } else {
                                        dataFromArrayBuffer = null;
                                    }
                                }
                                String str2 = c2224411Bv2.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(str2, "paramParser.encoding");
                                BaseResult baseResultWriteFile = fileService.writeFile(new WriteFileEntity$Request(str, dataFromArrayBuffer, str2, true));
                                switch (C2224241Bul.LIZ[baseResultWriteFile.type.ordinal()]) {
                                    case 1:
                                        return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                                    case 2:
                                        ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), String.format("permission denied, %s%s", getApiName(), C400180Ffp.LIZ(str)), 21101, 1, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "{\n                buildW…(filePath))\n            }");
                                        return apiCallbackDataBuild;
                                    case 3:
                                        ApiCallbackData apiCallbackDataBuild2 = ApiCallbackData.Builder.createFail(getApiName(), String.format("no such file or directory, %s%s", getApiName(), C400180Ffp.LIZ(str)), 21102, 2, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild2, "{\n                buildN…(filePath))\n            }");
                                        return apiCallbackDataBuild2;
                                    case 4:
                                        ApiCallbackData apiCallbackDataBuild3 = ApiCallbackData.Builder.createFail(getApiName(), "user dir saved file size limit exceeded", 21103, 3, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild3, "{\n                buildOverSize()\n            }");
                                        return apiCallbackDataBuild3;
                                    case 5:
                                        ApiCallbackData apiCallbackDataBuild4 = ApiCallbackData.Builder.createFail(getApiName(), String.format("operation not permitted, %s%s", getApiName(), C400180Ffp.LIZ(c2224411Bv2.LIZIZ)), 21104, 4, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild4, "{\n                buildI….filePath))\n            }");
                                        return apiCallbackDataBuild4;
                                    case 6:
                                        return AbsApiHandler.Companion.buildParamInvalid(getApiName(), "data");
                                    default:
                                        Throwable throwable = baseResultWriteFile.getThrowable();
                                        if (throwable == null || (apiCallbackDataBuildInternalError = buildInternalError(StackUtil.getStackInfoFromThrowable(throwable, 1, 5))) == null) {
                                            return buildInternalError("operation fail");
                                        }
                                        return apiCallbackDataBuildInternalError;
                                }
                            }

                            {
                                super(iApiRuntime, apiInfoEntity51);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity51, "apiInfoEntity");
                    }
                };
            case -992303044:
                if (!apiName.equals("operateSocketTask")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity52 = C2300181Etx.LLI;
                return new C1C6V(iApiRuntime, apiInfoEntity52) { // from class: X.1C6b
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity52) { // from class: X.1C6V
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                byte[] dataFromArrayBuffer;
                                C1C6Y c1c6y = new C1C6Y(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1c6y.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                final C2229061C6b c2229061C6b = (C2229061C6b) this;
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                NetRequestService netRequestService = (NetRequestService) c2229061C6b.LIZ.getService(NetRequestService.class);
                                String str = c1c6y.LIZJ;
                                int iHashCode = str.hashCode();
                                if (iHashCode != 3526536) {
                                    if (iHashCode == 94756344 && str.equals("close")) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("socketTaskId:");
                                        sb.append(c1c6y.LIZIZ.intValue());
                                        sb.append(", code:");
                                        sb.append(c1c6y.LJFF);
                                        sb.append(", reason:");
                                        sb.append(c1c6y.LJI);
                                        BdpLogger.i("OperateSocketTaskApiHandler", StringBuilderCache.release(sb));
                                        Integer num = c1c6y.LIZIZ;
                                        Intrinsics.checkNotNullExpressionValue(num, "paramParser.socketTaskId");
                                        netRequestService.closeSocket(num.intValue(), new SocketRequest.OperateTask.Close(c1c6y.LJFF, c1c6y.LJI), new SocketRequest.OperateTask.Callback() { // from class: X.1C6W
                                            @Override // com.bytedance.bdp.appbase.service.protocol.request.entity.SocketRequest.OperateTask.Callback
                                            public final void onOperateSuccess() {
                                                callbackOk();
                                            }

                                            @Override // com.bytedance.bdp.appbase.service.protocol.request.entity.SocketRequest.OperateTask.Callback
                                            public final void onOperateFail(SocketRequest.OperateTask.OperationFailType operationFailType) {
                                                SocketRequest.OperateTask.Callback.DefaultImpls.onOperateFail(this, operationFailType);
                                            }

                                            @Override // com.bytedance.bdp.appbase.service.protocol.request.entity.SocketRequest.OperateTask.Callback
                                            public final void onOperateFail(SocketRequest.OperateTask.OperationFailType failType, String str2) {
                                                Intrinsics.checkNotNullParameter(failType, "failType");
                                                int i = C1C6Z.LIZ[failType.ordinal()];
                                                if (i != 1) {
                                                    if (i != 2) {
                                                        C2229061C6b c2229061C6b2 = c2229061C6b;
                                                        if (str2 == null || !(!StringsKt__StringsKt.isBlank(str2))) {
                                                            str2 = "operation fail";
                                                        }
                                                        c2229061C6b2.callbackData(ApiCallbackData.Builder.createFail(c2229061C6b2.getApiName(), String.format("close fail:%s", str2), 21101, 4, "F").build());
                                                        return;
                                                    }
                                                    BdpLogger.i("OperateSocketTaskApiHandler", str2);
                                                    callbackOk();
                                                    return;
                                                }
                                                C2229061C6b c2229061C6b3 = c2229061C6b;
                                                c2229061C6b3.callbackData(ApiCallbackData.Builder.createFail(c2229061C6b3.getApiName(), "socket does not exist", 21301, 7, "D").build());
                                            }
                                        });
                                        return;
                                    }
                                } else if (str.equals("send")) {
                                    JSONArray jSONArray = c1c6y.LJ;
                                    String strRelease = null;
                                    if (jSONArray != null) {
                                        dataFromArrayBuffer = ArrayBufferUtil.getDataFromArrayBuffer(jSONArray);
                                    } else {
                                        dataFromArrayBuffer = null;
                                    }
                                    Object[] objArr = new Object[1];
                                    StringBuilder sb2 = new StringBuilder("socketTaskId:");
                                    sb2.append(c1c6y.LIZIZ.intValue());
                                    sb2.append(", operationType:");
                                    sb2.append(c1c6y.LIZJ);
                                    sb2.append(", ");
                                    String str2 = c1c6y.LIZLLL;
                                    if (str2 != null) {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append(", data:");
                                        sb3.append(str2);
                                        strRelease = StringBuilderCache.release(sb3);
                                    }
                                    String str3 = "";
                                    if (strRelease == null) {
                                        strRelease = "";
                                    }
                                    sb2.append(strRelease);
                                    if (dataFromArrayBuffer != null) {
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append(", buffer:");
                                        sb4.append(dataFromArrayBuffer);
                                        String strRelease2 = StringBuilderCache.release(sb4);
                                        if (strRelease2 != null) {
                                            str3 = strRelease2;
                                        }
                                    }
                                    sb2.append(str3);
                                    objArr[0] = sb2.toString();
                                    BdpLogger.i("OperateSocketTaskApiHandler", objArr);
                                    if (TextUtils.isEmpty(c1c6y.LIZLLL) && dataFromArrayBuffer == null) {
                                        c2229061C6b.callbackData(ApiCallbackData.Builder.createFail(c2229061C6b.getApiName(), "params data is required", 20000, 99, "D").build());
                                        return;
                                    }
                                    Integer num2 = c1c6y.LIZIZ;
                                    Intrinsics.checkNotNullExpressionValue(num2, "paramParser.socketTaskId");
                                    netRequestService.sendSocketData(num2.intValue(), new SocketRequest.OperateTask.Send(c1c6y.LIZLLL, dataFromArrayBuffer), new SocketRequest.OperateTask.Callback() { // from class: X.1C6X
                                        @Override // com.bytedance.bdp.appbase.service.protocol.request.entity.SocketRequest.OperateTask.Callback
                                        public final void onOperateSuccess() {
                                            callbackOk();
                                        }

                                        @Override // com.bytedance.bdp.appbase.service.protocol.request.entity.SocketRequest.OperateTask.Callback
                                        public final void onOperateFail(SocketRequest.OperateTask.OperationFailType operationFailType) {
                                            SocketRequest.OperateTask.Callback.DefaultImpls.onOperateFail(this, operationFailType);
                                        }

                                        @Override // com.bytedance.bdp.appbase.service.protocol.request.entity.SocketRequest.OperateTask.Callback
                                        public final void onOperateFail(SocketRequest.OperateTask.OperationFailType failType, String str4) {
                                            Intrinsics.checkNotNullParameter(failType, "failType");
                                            int i = C1C6U.LIZ[failType.ordinal()];
                                            if (i != 1) {
                                                if (i != 2) {
                                                    C2229061C6b c2229061C6b2 = c2229061C6b;
                                                    if (str4 == null || !(!StringsKt__StringsKt.isBlank(str4))) {
                                                        str4 = "operation fail";
                                                    }
                                                    c2229061C6b2.callbackData(ApiCallbackData.Builder.createFail(c2229061C6b2.getApiName(), String.format("send fail:%s", str4), 21100, 3, "F").build());
                                                    return;
                                                }
                                                C2229061C6b c2229061C6b3 = c2229061C6b;
                                                c2229061C6b3.callbackData(ApiCallbackData.Builder.createFail(c2229061C6b3.getApiName(), "socket does not exist", 21301, 7, "D").build());
                                                return;
                                            }
                                            C2229061C6b c2229061C6b4 = c2229061C6b;
                                            c2229061C6b4.callbackData(ApiCallbackData.Builder.createFail(c2229061C6b4.getApiName(), "socket is not open", 21300, 6, "D").build());
                                        }
                                    });
                                    return;
                                }
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("unknown operationType: ");
                                sb5.append(c1c6y.LIZJ);
                                c2229061C6b.callbackInternalError(StringBuilderCache.release(sb5));
                            }

                            {
                                super(iApiRuntime, apiInfoEntity52);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity52, "apiInfoEntity");
                    }
                };
            case -983638536:
                if (!apiName.equals("navigateBack")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity53 = C2300181Etx.LLIIIL;
                return new C0JWS(iApiRuntime, apiInfoEntity53) { // from class: X.0JWU
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity53) { // from class: X.0JWS
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C0JWT c0jwt = new C0JWT(apiInvokeInfo2);
                                final C0JWU c0jwu = (C0JWU) this;
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                RouteService routeService = (RouteService) c0jwu.LIZ.getService(RouteService.class);
                                Integer num = c0jwt.LIZ;
                                Intrinsics.checkNotNullExpressionValue(num, "paramParser.delta");
                                routeService.navigateBack(num.intValue(), new InterfaceC473120IaB() { // from class: X.0JWR
                                    @Override // X.InterfaceC473120IaB
                                    public final void onSucceed() {
                                        callbackOk();
                                    }

                                    @Override // X.InterfaceC473120IaB
                                    public final void onFailed(C483960Irf error) {
                                        Intrinsics.checkNotNullParameter(error, "error");
                                        int i = error.LIZ;
                                        if (i != 1002) {
                                            if (i != 1010) {
                                                if (i != 1012) {
                                                    if (i != 1005) {
                                                        if (i != 1006) {
                                                            C0JWU c0jwu2 = c0jwu;
                                                            c0jwu2.callbackData(ApiCallbackData.Builder.createFail(c0jwu2.getApiName(), "cannot navigate back at first page", 21102, 2, "D").build());
                                                            return;
                                                        } else {
                                                            C0JWU c0jwu3 = c0jwu;
                                                            c0jwu3.callbackData(ApiCallbackData.Builder.createFail(c0jwu3.getApiName(), "The app launch page error", 21105, 10, "D").build());
                                                            return;
                                                        }
                                                    }
                                                    C0JWU c0jwu4 = c0jwu;
                                                    c0jwu4.callbackData(ApiCallbackData.Builder.createFail(c0jwu4.getApiName(), "Full screen player exists", 21200, 3, "D").build());
                                                    return;
                                                }
                                                C0JWU c0jwu5 = c0jwu;
                                                c0jwu5.callbackData(ApiCallbackData.Builder.createFail(c0jwu5.getApiName(), "navigateBack intercepted", 21106, 1, "I").build());
                                                return;
                                            }
                                            C0JWU c0jwu6 = c0jwu;
                                            c0jwu6.callbackData(ApiCallbackData.Builder.createFail(c0jwu6.getApiName(), "The plugin not existed", 21000, 6, "D").build());
                                            return;
                                        }
                                        C0JWU c0jwu7 = c0jwu;
                                        c0jwu7.callbackData(ApiCallbackData.Builder.createFail(c0jwu7.getApiName(), "top view is null", 21301, 1, "D").build());
                                    }
                                });
                            }

                            {
                                super(iApiRuntime, apiInfoEntity53);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity53, "apiInfoEntity");
                    }
                };
            case -949275885:
                if (!apiName.equals("operateInterstitialAd")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity54 = C2300181Etx.LLLZZIL;
                return new AbstractC1805480wyV(iApiRuntime, apiInfoEntity54) { // from class: X.0wyd
                };
            case -944934523:
                if (!apiName.equals("openDocument")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity55 = C2300181Etx.f4859O;
                return new AbstractC2224951Bvu(iApiRuntime, apiInfoEntity55) { // from class: X.1Bvv
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity55) { // from class: X.1Bvu
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                final C2224971Bvw c2224971Bvw = new C2224971Bvw(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2224971Bvw.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                final C2224961Bvv c2224961Bvv = (C2224961Bvv) this;
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                DocumentService documentService = (DocumentService) c2224961Bvv.LIZ.getService(DocumentService.class);
                                String str = c2224971Bvw.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.filePath");
                                documentService.openDocument(str, c2224971Bvw.LIZJ, c2224971Bvw.LIZLLL, new DocumentService.ResultLessCallback() { // from class: X.1Bvt
                                    @Override // com.bytedance.bdp.appbase.service.protocol.file.DocumentService.ResultLessCallback
                                    public final void onSucceed() {
                                        callbackOk();
                                    }

                                    @Override // com.bytedance.bdp.appbase.service.protocol.file.DocumentService.ResultLessCallback
                                    public final void onFailed(int i, String extraMsg) {
                                        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                                        if (i != 1) {
                                            if (i != 2) {
                                                if (i != 3) {
                                                    if (i != 4) {
                                                        callbackInternalError("operation fail");
                                                        return;
                                                    }
                                                    C2224961Bvv c2224961Bvv2 = c2224961Bvv;
                                                    c2224961Bvv2.callbackData(ApiCallbackData.Builder.createFail(c2224961Bvv2.getApiName(), String.format("operation not permitted, %s%s", c2224961Bvv2.getApiName(), C400180Ffp.LIZ(c2224971Bvw.LIZIZ)), 21103, 3, "D").build());
                                                    return;
                                                }
                                                callbackInternalError(extraMsg);
                                                return;
                                            }
                                            C2224961Bvv c2224961Bvv3 = c2224961Bvv;
                                            c2224961Bvv3.callbackData(ApiCallbackData.Builder.createFail(c2224961Bvv3.getApiName(), String.format("permission denied, %s%s", c2224961Bvv3.getApiName(), C400180Ffp.LIZ(c2224971Bvw.LIZIZ)), 21102, 1, "D").build());
                                            return;
                                        }
                                        C2224961Bvv c2224961Bvv4 = c2224961Bvv;
                                        c2224961Bvv4.callbackData(ApiCallbackData.Builder.createFail(c2224961Bvv4.getApiName(), String.format("no such file or directory %s", c2224971Bvw.LIZIZ), 21101, 2, "D").build());
                                    }
                                });
                            }

                            {
                                super(iApiRuntime, apiInfoEntity55);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity55, "apiInfoEntity");
                    }
                };
            case -934594754:
                if (!apiName.equals("rename")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity56 = C2300181Etx.k0;
                return new AbstractC2224521BvD(iApiRuntime, apiInfoEntity56) { // from class: X.1BvG
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity56) { // from class: X.1BvD
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                ApiCallbackData apiCallbackDataBuildInternalError;
                                C2224541BvF c2224541BvF = new C2224541BvF(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2224541BvF.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                String str = c2224541BvF.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.oldPath");
                                String str2 = c2224541BvF.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(str2, "paramParser.newPath");
                                BaseResult baseResultRenameFile = ((FileService) this.LIZ.getService(FileService.class)).renameFile(new RenameFileEntity$Request(str, str2));
                                switch (C2224531BvE.LIZ[baseResultRenameFile.type.ordinal()]) {
                                    case 1:
                                        return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                                    case 2:
                                        ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), "user dir saved file size limit exceeded", 21104, 4, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "buildOversize()");
                                        return apiCallbackDataBuild;
                                    case 3:
                                        ApiCallbackData apiCallbackDataBuild2 = ApiCallbackData.Builder.createFail(getApiName(), String.format("permission denied, %s %s ->%s", getApiName(), str, C400180Ffp.LIZ(str2)), 21101, 1, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild2, "buildPermissionDenied(ap…fStringNotEmpty(newPath))");
                                        return apiCallbackDataBuild2;
                                    case 4:
                                        ApiCallbackData apiCallbackDataBuild3 = ApiCallbackData.Builder.createFail(getApiName(), String.format("no such file or directory, %s %s ->%s", getApiName(), str, C400180Ffp.LIZ(str2)), 21102, 2, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild3, "buildNoSuchFile(apiName,…fStringNotEmpty(newPath))");
                                        return apiCallbackDataBuild3;
                                    case 5:
                                        ApiCallbackData apiCallbackDataBuildInvalidPathType = buildInvalidPathType(getApiName(), C400180Ffp.LIZ(str2));
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildInvalidPathType, "buildInvalidPathType(api…fStringNotEmpty(newPath))");
                                        return apiCallbackDataBuildInvalidPathType;
                                    case 6:
                                        ApiCallbackData apiCallbackDataBuildInvalidPathType2 = buildInvalidPathType(getApiName(), C400180Ffp.LIZ(str2));
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildInvalidPathType2, "buildInvalidPathType(api…fStringNotEmpty(newPath))");
                                        return apiCallbackDataBuildInvalidPathType2;
                                    default:
                                        Throwable throwable = baseResultRenameFile.getThrowable();
                                        if (throwable == null || (apiCallbackDataBuildInternalError = buildInternalError(StackUtil.getStackInfoFromThrowable(throwable, 1, 5))) == null) {
                                            return buildInternalError("operation fail");
                                        }
                                        return apiCallbackDataBuildInternalError;
                                }
                            }

                            {
                                super(iApiRuntime, apiInfoEntity56);
                                this.LIZ = iApiRuntime.getAppContext();
                            }

                            public final ApiCallbackData buildInvalidPathType(String str, String str2) {
                                return ApiCallbackData.Builder.createFail(getApiName(), String.format("operation not permitted, %s%s", str, str2), 21103, 3, "D").build();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity56, "apiInfoEntity");
                    }
                };
            case -899078916:
                if (!apiName.equals("publishPageEvent")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity57 = C2300181Etx.E;
                return new AbstractC473140IaD(iApiRuntime, apiInfoEntity57) { // from class: X.0IaF
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsSyncApiHandler(iApiRuntime, apiInfoEntity57) { // from class: X.0IaD
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C473150IaE c473150IaE = new C473150IaE(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c473150IaE.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                String str = c473150IaE.LIZIZ;
                                if (str == null) {
                                    str = "";
                                }
                                JSONObject jSONObject = c473150IaE.LIZJ;
                                if (!(jSONObject instanceof JSONObject) || jSONObject == null) {
                                    jSONObject = new JSONObject();
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("eventName=");
                                sb.append(str);
                                sb.append(";params=");
                                sb.append(jSONObject);
                                BdpLogger.d("PublishPageEventApiHandler", StringBuilderCache.release(sb));
                                ((AnnieMessengingService) this.LIZ.getService(AnnieMessengingService.class)).publishPageEvent(str, jSONObject);
                                return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                            }

                            {
                                super(iApiRuntime, apiInfoEntity57);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity57, "apiInfoEntity");
                    }
                };
            case -896332056:
                if (apiName.equals("getMediaVolume")) {
                    return new GetMediaVolumeApiHandler(iApiRuntime, C2300181Etx.LJJIII);
                }
                return null;
            case -891002358:
                if (!apiName.equals("scanCode")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity58 = C2300181Etx.LLZL;
                return new AbstractC1805160wxz(iApiRuntime, apiInfoEntity58) { // from class: X.0wxx
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        ((DeviceService) this.LIZ.getService(DeviceService.class)).scanCode(new DeviceService.ScanCodeResultListener() { // from class: X.0wxy
                            @Override // com.bytedance.bdp.appbase.service.protocol.device.DeviceService.ScanCodeResultListener
                            public final void onNotSupport() {
                                callbackFeatureNotSupport();
                            }

                            @Override // com.bytedance.bdp.appbase.service.protocol.device.DeviceService.ScanCodeResultListener
                            public final void onScanCancel() {
                                callbackFailCancel();
                            }

                            @Override // com.bytedance.bdp.appbase.service.protocol.device.DeviceService.ScanCodeResultListener
                            public final void onScanSuccess(String str, String str2) {
                                C1805140wxx c1805140wxx = this.LIZ;
                                C1805170wy0 c1805170wy0 = new C1805170wy0();
                                c1805170wy0.LIZ.put("result", str);
                                c1805170wy0.LIZ.put("scanType", str2);
                                c1805140wxx.callbackOk(c1805170wy0.LIZ);
                            }
                        });
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity58);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity58, "apiInfoEntity");
                    }
                };
            case -888091149:
                if (!apiName.equals("getImageInfo")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity59 = C2300181Etx.LLJJ;
                return new C0JVL(iApiRuntime, apiInfoEntity59) { // from class: X.0JVO
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity59) { // from class: X.0JVL
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                final C0JVM c0jvm = new C0JVM(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c0jvm.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                final C0JVO c0jvo = (C0JVO) this;
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                ImageService imageService = (ImageService) c0jvo.LIZ.getService(ImageService.class);
                                String str = c0jvm.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.src");
                                imageService.getImageInfoAsync(str, new ImageService.ResultCallback<ImageInfo>() { // from class: X.0JVK
                                    @Override // com.bytedance.bdp.appbase.service.protocol.media.ImageService.ResultCallback
                                    public final void onSucceed(ImageInfo imageInfo) {
                                        ImageInfo result = imageInfo;
                                        Intrinsics.checkNotNullParameter(result, "result");
                                        C0JVO c0jvo2 = c0jvo;
                                        C0JVN c0jvn = new C0JVN();
                                        c0jvn.LIZ.put("width", Integer.valueOf(result.getWidth()));
                                        c0jvn.LIZ.put("height", Integer.valueOf(result.getHeight()));
                                        c0jvn.LIZ.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, result.getPath());
                                        c0jvn.LIZ.put("type", result.getType());
                                        c0jvn.LIZ.put("orientation", result.getOrientation());
                                        c0jvo2.callbackOk(c0jvn.LIZ);
                                    }

                                    @Override // com.bytedance.bdp.appbase.service.protocol.media.ImageService.ResultCallback
                                    public final void onFailed(int i, String extraMsg) {
                                        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                                        if (i != 1) {
                                            if (i != 2) {
                                                if (i != 3) {
                                                    if (i != 4) {
                                                        C0JVO c0jvo2 = c0jvo;
                                                        StringBuilder sb = StringBuilderCache.get();
                                                        sb.append("cause: ");
                                                        sb.append(i);
                                                        sb.append(", errMsg: ");
                                                        sb.append(extraMsg);
                                                        c0jvo2.callbackInternalError(StringBuilderCache.release(sb));
                                                        return;
                                                    }
                                                    C0JVO c0jvo3 = c0jvo;
                                                    c0jvo3.callbackData(ApiCallbackData.Builder.createFail(c0jvo3.getApiName(), "decode image fail", 21102, 2, "D").build());
                                                    return;
                                                }
                                                callbackInternalError(extraMsg);
                                                return;
                                            }
                                            C0JVO c0jvo4 = c0jvo;
                                            c0jvo4.callbackData(ApiCallbackData.Builder.createFail(c0jvo4.getApiName(), String.format("permission denied, %s %s", "read", c0jvm.LIZIZ), 21103, 3, "D").build());
                                            return;
                                        }
                                        C0JVO c0jvo5 = c0jvo;
                                        c0jvo5.callbackData(ApiCallbackData.Builder.createFail(c0jvo5.getApiName(), String.format("no such file or directory %s", c0jvm.LIZIZ), 21101, 1, "D").build());
                                    }
                                });
                            }

                            {
                                super(iApiRuntime, apiInfoEntity59);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity59, "apiInfoEntity");
                    }
                };
            case -886619478:
                if (!apiName.equals("getClipboardData")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity60 = C2300181Etx.LLLIIIL;
                return new AbstractC1798620wnR(iApiRuntime, apiInfoEntity60) { // from class: X.0wnS
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        if (((ForeBackgroundService) this.LIZ.getService(ForeBackgroundService.class)).isBackground()) {
                            callbackAppInBackground();
                        } else {
                            ((DeviceServiceCn) this.LIZ.getService(DeviceServiceCn.class)).getClipboardManager().getClipboardData(new SimpleDataFetchListenerWrapper<String>() { // from class: X.0wnP
                                {
                                    super(this.LIZ);
                                }

                                @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener
                                public final void onSuccess(Object obj) {
                                    C1798630wnS c1798630wnS = this.LIZ;
                                    C1798610wnQ c1798610wnQ = new C1798610wnQ();
                                    c1798610wnQ.LIZ.put("data", obj);
                                    c1798630wnS.callbackOk(c1798610wnQ.LIZ);
                                }
                            });
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity60);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity60, "apiInfoEntity");
                    }
                };
            case -885048637:
                if (apiName.equals("insertVideoPlayer")) {
                    return new InsertVideoPlayerApiHandler(iApiRuntime, C2300181Etx.LJIJJ);
                }
                return null;
            case -867956686:
                if (apiName.equals("readFile")) {
                    return new C2224451Bv6(iApiRuntime, C2300181Etx.u0);
                }
                return null;
            case -858157574:
                if (apiName.equals("callBusinessMethodSync")) {
                    return new C2229801C8x(iApiRuntime, C2300181Etx.G);
                }
                return null;
            case -857925820:
                if (!apiName.equals("reportPageTimeline")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity61 = C2300181Etx.LJJJLIIL;
                return new AbstractC2227681C0t(iApiRuntime, apiInfoEntity61) { // from class: X.1C0v
                };
            case -855847359:
                if (!apiName.equals("operateModalWebviewState")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity62 = C2300181Etx.z;
                return new C0J9I(iApiRuntime, apiInfoEntity62) { // from class: X.0J9K
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity62) { // from class: X.0J9I
                            public final BdpAppContext LIZ;

                            /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void handleApi(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo r9) throws java.lang.NumberFormatException {
                                /*
                                    r8 = this;
                                    X.0J9J r7 = new X.0J9J
                                    r7.<init>(r9)
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r0 = r7.LIZ
                                    if (r0 == 0) goto Ld
                                    r8.callbackData(r0)
                                    return
                                Ld:
                                    r5 = r8
                                    X.0J9K r5 = (X.C0J9K) r5
                                    java.lang.String r0 = "apiInvokeInfo"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                                    int r6 = com.bytedance.bdp.appbase.service.protocol.inner.InnerService.INVALID_WEB_VIEW_ID
                                    java.lang.String r1 = r7.LIZIZ     // Catch: java.lang.NumberFormatException -> L23
                                    java.lang.String r0 = "paramParser.id"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.NumberFormatException -> L23
                                    int r6 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.NumberFormatException -> L23
                                    goto L2f
                                L23:
                                    r4 = move-exception
                                    java.lang.String r3 = "java/lang/NumberFormatException"
                                    java.lang.String r2 = "1"
                                    java.lang.String r1 = "c.b.bd.cp.im.ha.inn3.mod11.ope90"
                                    java.lang.String r0 = "hapi"
                                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                                L2f:
                                    java.lang.Integer r0 = r7.LIZJ
                                    if (r0 == 0) goto L51
                                    int r0 = r0.intValue()
                                    r3 = 1
                                    if (r0 != r3) goto L51
                                L3a:
                                    com.bytedance.bdp.appbase.context.BdpAppContext r1 = r5.LIZ
                                    java.lang.Class<com.bytedance.bdp.appbase.service.protocol.inner.InnerService> r0 = com.bytedance.bdp.appbase.service.protocol.inner.InnerService.class
                                    com.bytedance.bdp.appbase.context.service.ContextService r2 = r1.getService(r0)
                                    com.bytedance.bdp.appbase.service.protocol.inner.InnerService r2 = (com.bytedance.bdp.appbase.service.protocol.inner.InnerService) r2
                                    java.lang.Integer r1 = java.lang.Integer.valueOf(r6)
                                    X.0J9H r0 = new X.0J9H
                                    r0.<init>()
                                    r2.operateModalWebViewShowState(r1, r3, r0)
                                    return
                                L51:
                                    r3 = 0
                                    goto L3a
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C0J9I.handleApi(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo):void");
                            }

                            {
                                super(iApiRuntime, apiInfoEntity62);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity62, "apiInfoEntity");
                    }
                };
            case -847413691:
                if (!apiName.equals("getStorage")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity63 = C2300181Etx.LLLLZIL;
                return new AbstractC1802080wt1(iApiRuntime, apiInfoEntity63) { // from class: X.0wt4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity63) { // from class: X.0wt1
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C1802090wt2 c1802090wt2 = new C1802090wt2(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1802090wt2.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                StorageService storageService = (StorageService) this.LIZ.getService(StorageService.class);
                                StorageService.StorageType storageType = StorageService.StorageType.Developer;
                                String str = c1802090wt2.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.key");
                                C1802120wt5 storage = storageService.getStorage(storageType, str);
                                if (storage.LIZ) {
                                    C1802100wt3 c1802100wt3 = new C1802100wt3();
                                    c1802100wt3.LIZ.put("data", storage.LIZLLL);
                                    c1802100wt3.LIZ.put("dataType", storage.LJ);
                                    return buildOkResult(c1802100wt3.LIZ);
                                }
                                String str2 = c1802090wt2.LIZIZ;
                                C1802100wt3 c1802100wt32 = new C1802100wt3();
                                c1802100wt32.LIZ.put("data", storage.LIZLLL);
                                c1802100wt32.LIZ.put("dataType", storage.LJ);
                                SandboxJsonObject sandboxJsonObject = c1802100wt32.LIZ;
                                ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(getApiName(), String.format("data not found, key == %s", str2), 21101, 1, "D");
                                builderCreateFail.responseData(sandboxJsonObject);
                                ApiCallbackData apiCallbackDataBuild = builderCreateFail.build();
                                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "{\n                buildD…e).build())\n            }");
                                return apiCallbackDataBuild;
                            }

                            {
                                super(iApiRuntime, apiInfoEntity63);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity63, "apiInfoEntity");
                    }
                };
            case -841811261:
                if (apiName.equals("showFavoriteGuide")) {
                    return new ShowFavoriteGuideApiHandler(iApiRuntime, C2300181Etx.LLJ);
                }
                return null;
            case -840447469:
                if (!apiName.equals("unlink")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity64 = C2300181Etx.s0;
                return new AbstractC2223971BuK(iApiRuntime, apiInfoEntity64) { // from class: X.1BuL
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity64) { // from class: X.1BuK
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                ApiCallbackData apiCallbackDataBuildInternalError;
                                C1796970wkm c1796970wkm = new C1796970wkm(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1796970wkm.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                String str = c1796970wkm.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.filePath");
                                BaseResult baseResultDeleteFile = ((FileService) this.LIZ.getService(FileService.class)).deleteFile(new DeleteFileEntity$Request(str));
                                int i = C2224031BuQ.LIZ[baseResultDeleteFile.type.ordinal()];
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            if (i != 4) {
                                                Throwable throwable = baseResultDeleteFile.getThrowable();
                                                if (throwable == null || (apiCallbackDataBuildInternalError = buildInternalError(StackUtil.getStackInfoFromThrowable(throwable, 1, 5))) == null) {
                                                    return buildInternalError("operation fail");
                                                }
                                                return apiCallbackDataBuildInternalError;
                                            }
                                            ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), String.format("operation not permitted, %s%s", getApiName(), C400180Ffp.LIZ(str)), 21103, 3, "D").build();
                                            Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "buildNotFile(apiName, Fi…StringNotEmpty(filePath))");
                                            return apiCallbackDataBuild;
                                        }
                                        ApiCallbackData apiCallbackDataBuild2 = ApiCallbackData.Builder.createFail(getApiName(), String.format("no such file or directory, %s%s", getApiName(), C400180Ffp.LIZ(str)), 21102, 2, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild2, "buildNoSuchFile(apiName,…StringNotEmpty(filePath))");
                                        return apiCallbackDataBuild2;
                                    }
                                    ApiCallbackData apiCallbackDataBuild3 = ApiCallbackData.Builder.createFail(getApiName(), String.format("permission denied, %s%s", getApiName(), C400180Ffp.LIZ(str)), 21101, 1, "D").build();
                                    Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild3, "buildWritePermissionDeni…StringNotEmpty(filePath))");
                                    return apiCallbackDataBuild3;
                                }
                                return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                            }

                            {
                                super(iApiRuntime, apiInfoEntity64);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity64, "apiInfoEntity");
                    }
                };
            case -826291661:
                if (!apiName.equals("destroyStreamAudioContext")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity65 = C2300181Etx.LLJJLIIIJLLLLLLLZ;
                return new AbstractC1794970whY(iApiRuntime, apiInfoEntity65) { // from class: X.0wha
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity65) { // from class: X.0whY
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C1794980whZ c1794980whZ = new C1794980whZ(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1794980whZ.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                final C1794990wha c1794990wha = (C1794990wha) this;
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                StreamAudioService streamAudioService = (StreamAudioService) c1794990wha.LIZ.getService(StreamAudioService.class);
                                Integer num = c1794980whZ.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(num, "paramParser.audioId");
                                streamAudioService.destroyAudioInstance(num.intValue(), new InterfaceC1795250wi0() { // from class: X.0whX
                                    @Override // X.InterfaceC1795250wi0
                                    public final void onSucceed() {
                                        callbackOk();
                                    }

                                    @Override // X.InterfaceC1795250wi0
                                    public final void onFailed(int i, String extraMsg) {
                                        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                                        if (i == 3) {
                                            C1794990wha c1794990wha2 = c1794990wha;
                                            c1794990wha2.callbackData(ApiCallbackData.Builder.createFail(c1794990wha2.getApiName(), "audio not exist", 21102, 1, "D").build());
                                        } else {
                                            callbackInternalError(extraMsg);
                                        }
                                    }
                                });
                            }

                            {
                                super(iApiRuntime, apiInfoEntity65);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity65, "apiInfoEntity");
                    }
                };
            case -822886285:
                if (!apiName.equals("showTabBarRedDot")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity66 = C2300181Etx.LLLLLLLLLL;
                return new AbstractC2225471Bwk(iApiRuntime, apiInfoEntity66) { // from class: X.1Bwm
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity66) { // from class: X.1Bwk
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C2225481Bwl c2225481Bwl = new C2225481Bwl(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2225481Bwl.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                final C2225491Bwm c2225491Bwm = (C2225491Bwm) this;
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                TabBarService tabBarService = (TabBarService) c2225491Bwm.LIZ.getService(TabBarService.class);
                                Integer num = c2225481Bwl.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(num, "paramParser.index");
                                tabBarService.setTabBarRedDotVisibility(num.intValue(), true, new ResultCallback() { // from class: X.1Bwj
                                    @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
                                    public final void onSucceed() {
                                        callbackOk();
                                    }

                                    @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
                                    public final void onFailed(int i, String extraMsg) {
                                        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                                        if (i == 2) {
                                            if (Intrinsics.areEqual(extraMsg, "tabbar item not found")) {
                                                C2225491Bwm c2225491Bwm2 = c2225491Bwm;
                                                c2225491Bwm2.callbackData(ApiCallbackData.Builder.createFail(c2225491Bwm2.getApiName(), "Tab item index out of bounds", 21101, 2, "D").build());
                                                return;
                                            } else if (Intrinsics.areEqual(extraMsg, "The current app does not contain a tabbar")) {
                                                C2225491Bwm c2225491Bwm3 = c2225491Bwm;
                                                c2225491Bwm3.callbackData(ApiCallbackData.Builder.createFail(c2225491Bwm3.getApiName(), "The current app does not contain a tabbar", 21100, 1, "D").build());
                                                return;
                                            } else {
                                                callbackInternalError(extraMsg);
                                                return;
                                            }
                                        }
                                        callbackInternalError(extraMsg);
                                    }
                                });
                            }

                            {
                                super(iApiRuntime, apiInfoEntity66);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity66, "apiInfoEntity");
                    }
                };
            case -805738695:
                if (!apiName.equals("canLaunchAppSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity67 = C2300181Etx.q;
                return new AbstractC2300521EuV(iApiRuntime, apiInfoEntity67) { // from class: X.1EuU
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        LaunchExternalAppService launchExternalAppService = (LaunchExternalAppService) this.LIZ.getService(LaunchExternalAppService.class);
                        C2300531EuW c2300531EuW = new C2300531EuW();
                        c2300531EuW.LIZ.put("canLaunch", Boolean.valueOf(launchExternalAppService.canLaunchApp()));
                        return buildOkResult(c2300531EuW.LIZ);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity67);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity67, "apiInfoEntity");
                    }
                };
            case -803670803:
                if (!apiName.equals("innerLaunchExternalApp")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity68 = C2300181Etx.p;
                return new AbstractC496310JRq(iApiRuntime, apiInfoEntity68) { // from class: X.0JRs
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity68) { // from class: X.0JRq
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C496320JRr c496320JRr = new C496320JRr(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c496320JRr.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                C496330JRs c496330JRs = (C496330JRs) this;
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                LaunchExternalAppService launchExternalAppService = (LaunchExternalAppService) c496330JRs.LIZ.getService(LaunchExternalAppService.class);
                                String packageName = c496320JRr.LIZJ;
                                String schema = c496320JRr.LIZIZ;
                                LaunchAppConstant$ActionWhenNotInstall launchAppConstant$ActionWhenNotInstall = LaunchAppConstant$ActionWhenNotInstall.JUMP_MARKET;
                                Boolean showModal = c496320JRr.LJFF;
                                String str = c496320JRr.LIZLLL;
                                if (str == null) {
                                    str = "";
                                }
                                String str2 = c496320JRr.LJ;
                                Boolean bool = c496320JRr.LJI;
                                Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
                                Intrinsics.checkNotNullExpressionValue(schema, "schema");
                                Intrinsics.checkNotNullExpressionValue(showModal, "showModal");
                                launchExternalAppService.launchExternalApp(new C1809170x4S(packageName, str, schema, launchAppConstant$ActionWhenNotInstall, null, showModal.booleanValue(), str2, bool, 16), new ExtendOperateListenerWrapper<LaunchAppError>(c496320JRr) { // from class: X.0JRm
                                    public final /* synthetic */ C496320JRr LIZIZ;

                                    @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                                    public final void onSuccess() {
                                        callbackOk();
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(this.LIZ);
                                        this.LIZIZ = c496320JRr;
                                    }

                                    @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                                    public final void onBusinessError(Enum r7, ExtendOperateResult operateResult) {
                                        LaunchAppError failType = (LaunchAppError) r7;
                                        Intrinsics.checkNotNullParameter(failType, "failType");
                                        Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                                        if (C496260JRl.LIZ[failType.ordinal()] == 1) {
                                            callbackFailCancel();
                                            return;
                                        }
                                        C496330JRs c496330JRs2 = this.LIZ;
                                        c496330JRs2.callbackData(ApiCallbackData.Builder.createFail(c496330JRs2.getApiName(), String.format("launch app fail: launchFailed schema== %s", this.LIZIZ.LIZIZ), 21100, 1, "F").build());
                                    }
                                });
                            }

                            {
                                super(iApiRuntime, apiInfoEntity68);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity68, "apiInfoEntity");
                    }
                };
            case -801459998:
                if (!apiName.equals("callHostMethodSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity69 = C2300181Etx.j;
                return new AbstractC2225611Bwy(iApiRuntime, apiInfoEntity69) { // from class: X.1Bx0
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsSyncApiHandler(iApiRuntime, apiInfoEntity69) { // from class: X.1Bwy
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C2225621Bwz c2225621Bwz = new C2225621Bwz(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2225621Bwz.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                HostMethodCtxService hostMethodCtxService = (HostMethodCtxService) this.LIZ.getService(HostMethodCtxService.class);
                                String str = c2225621Bwz.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.method");
                                if (!hostMethodCtxService.canInvokeHostMethod(str)) {
                                    return buildPlatformAuthDeny();
                                }
                                Activity currentActivity = hostMethodCtxService.getCurrentActivity();
                                if (currentActivity == null) {
                                    return buildInternalError("activity is null");
                                }
                                String str2 = c2225621Bwz.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str2, "paramParser.method");
                                JSONObject jSONObject = c2225621Bwz.LIZJ;
                                if (jSONObject == null) {
                                    jSONObject = new JSONObject();
                                }
                                BdpHostMethodResult bdpHostMethodResultCallHostMethodSync = hostMethodCtxService.callHostMethodSync(currentActivity, str2, jSONObject);
                                if (bdpHostMethodResultCallHostMethodSync == null) {
                                    return buildInternalError("noDataResponse");
                                }
                                SandboxJsonObject sandboxJsonObject = new SandboxJsonObject(bdpHostMethodResultCallHostMethodSync.responseData);
                                if (bdpHostMethodResultCallHostMethodSync.status == 0) {
                                    return buildOkResult(sandboxJsonObject);
                                }
                                String str3 = bdpHostMethodResultCallHostMethodSync.extraInfo;
                                if (str3 == null) {
                                    str3 = "";
                                }
                                ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(getApiName(), String.format("%s", str3), 21100, 1, "F");
                                builderCreateFail.responseData(sandboxJsonObject);
                                ApiCallbackData apiCallbackDataBuild = builderCreateFail.build();
                                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "{\n                buildM…sponseData)\n            }");
                                return apiCallbackDataBuild;
                            }

                            {
                                super(iApiRuntime, apiInfoEntity69);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity69, "apiInfoEntity");
                    }
                };
            case -799949100:
                if (!apiName.equals("saveFileSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity70 = C2300181Etx.p0;
                return new AbstractC2224491BvA(iApiRuntime, apiInfoEntity70) { // from class: X.1Buk
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity70) { // from class: X.1BvA
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                ApiCallbackData apiCallbackDataBuildInternalError;
                                C2224501BvB c2224501BvB = new C2224501BvB(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2224501BvB.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                String str = c2224501BvB.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.tempFilePath");
                                FileService fileService = (FileService) this.LIZ.getService(FileService.class);
                                String str2 = c2224501BvB.LIZJ;
                                if (str2 == null) {
                                    str2 = "";
                                }
                                SaveFileEntity.Result resultSaveFile = fileService.saveFile(new SaveFileEntity.Request(str2, str));
                                switch (C2224171Bue.LIZ[resultSaveFile.type.ordinal()]) {
                                    case 1:
                                        String savedFilePath = resultSaveFile.getSavedFilePath();
                                        C2224511BvC c2224511BvC = new C2224511BvC();
                                        c2224511BvC.LIZ.put("savedFilePath", savedFilePath);
                                        SandboxJsonObject sandboxJsonObject = c2224511BvC.LIZ;
                                        Intrinsics.checkNotNullExpressionValue(sandboxJsonObject, "create().savedFilePath(saveFilePath).build()");
                                        return buildOkResult(sandboxJsonObject);
                                    case 2:
                                        ApiCallbackData apiCallbackDataBuildPermissionDenied = buildPermissionDenied(getApiName(), C400180Ffp.LIZ(str));
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildPermissionDenied, "{\n                buildP…pFilePath))\n            }");
                                        return apiCallbackDataBuildPermissionDenied;
                                    case 3:
                                        ApiCallbackData apiCallbackDataBuildPermissionDenied2 = buildPermissionDenied(getApiName(), C400180Ffp.LIZ(c2224501BvB.LIZJ));
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildPermissionDenied2, "{\n                buildP….filePath))\n            }");
                                        return apiCallbackDataBuildPermissionDenied2;
                                    case 4:
                                        ApiCallbackData apiCallbackDataBuildNoSuchFile = buildNoSuchFile(getApiName(), C400180Ffp.LIZ(str));
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildNoSuchFile, "{\n                buildN…pFilePath))\n            }");
                                        return apiCallbackDataBuildNoSuchFile;
                                    case 5:
                                        ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), String.format("operation not permitted, %s%s", getApiName(), C400180Ffp.LIZ(str)), 21105, 5, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "{\n                buildI…pFilePath))\n            }");
                                        return apiCallbackDataBuild;
                                    case 6:
                                        String apiName2 = getApiName();
                                        String errorPath = resultSaveFile.getErrorPath();
                                        if (errorPath == null) {
                                            errorPath = c2224501BvB.LIZJ;
                                        }
                                        ApiCallbackData apiCallbackDataBuildNoSuchFile2 = buildNoSuchFile(apiName2, C400180Ffp.LIZ(errorPath));
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildNoSuchFile2, "{\n                buildN….filePath))\n            }");
                                        return apiCallbackDataBuildNoSuchFile2;
                                    case 7:
                                        ApiCallbackData apiCallbackDataBuild2 = ApiCallbackData.Builder.createFail(getApiName(), "user dir saved file size limit exceeded", 21103, 3, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild2, "{\n                buildOverSize()\n            }");
                                        return apiCallbackDataBuild2;
                                    default:
                                        Throwable throwable = resultSaveFile.getThrowable();
                                        if (throwable == null || (apiCallbackDataBuildInternalError = buildInternalError(StackUtil.getStackInfoFromThrowable(throwable, 1, 5))) == null) {
                                            return buildInternalError("operation fail");
                                        }
                                        return apiCallbackDataBuildInternalError;
                                }
                            }

                            {
                                super(iApiRuntime, apiInfoEntity70);
                                this.LIZ = iApiRuntime.getAppContext();
                            }

                            public final ApiCallbackData buildNoSuchFile(String str, String str2) {
                                return ApiCallbackData.Builder.createFail(getApiName(), String.format("no such file or directory, %s%s", str, str2), 21102, 2, "D").build();
                            }

                            public final ApiCallbackData buildPermissionDenied(String str, String str2) {
                                return ApiCallbackData.Builder.createFail(getApiName(), String.format("permission denied, %s%s", str, str2), 21101, 1, "D").build();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity70, "apiInfoEntity");
                    }
                };
            case -765941624:
                if (!apiName.equals("setKeyboardValue")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity71 = C2300181Etx.LLLLJI;
                return new AbstractC2227491C0a(iApiRuntime, apiInfoEntity71) { // from class: X.1C0d
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity71) { // from class: X.1C0a
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C2227501C0b c2227501C0b = new C2227501C0b(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2227501C0b.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                final C2227521C0d c2227521C0d = (C2227521C0d) this;
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                if (DebugUtil.DEBUGLOG) {
                                    BdpLogger.d("SetInputValueApiHandler", c2227501C0b);
                                }
                                String str = c2227501C0b.LIZIZ;
                                if (str == null && (str = c2227501C0b.LIZJ) == null) {
                                    c2227521C0d.callbackInternalError("invalid id null");
                                    return;
                                }
                                InputComponentService inputComponentService = (InputComponentService) c2227521C0d.LIZ.getService(InputComponentService.class);
                                Integer num = c2227501C0b.LIZLLL;
                                Intrinsics.checkNotNullExpressionValue(num, "paramParser.cursor");
                                int iIntValue = num.intValue();
                                String str2 = c2227501C0b.LJ;
                                Intrinsics.checkNotNullExpressionValue(str2, "paramParser.value");
                                inputComponentService.setInputValue(str, iIntValue, str2, new ResultCallback() { // from class: X.1C0c
                                    @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
                                    public final void onSucceed() {
                                        callbackOk();
                                    }

                                    @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
                                    public final void onFailed(int i, String extraMsg) {
                                        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                                        callbackInternalError(extraMsg);
                                    }
                                });
                            }

                            {
                                super(iApiRuntime, apiInfoEntity71);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity71, "apiInfoEntity");
                    }
                };
            case -750513812:
                if (!apiName.equals("getCustomButtonBoundingClientRect")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity72 = C2300181Etx.LLLLIIIILLL;
                return new AbstractC1796780wkT(iApiRuntime, apiInfoEntity72) { // from class: X.0wkS
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) throws JSONException {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        ArrayList<Rect> customButtonLayout = ((TitleBarService) this.LIZ.getService(TitleBarService.class)).getCustomButtonLayout();
                        if (customButtonLayout == null) {
                            ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), "Can't use with default navigation bar", 21100, 1, "D").build();
                            Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "buildNotSupport()");
                            return apiCallbackDataBuild;
                        }
                        C1796790wkU c1796790wkU = new C1796790wkU();
                        if (customButtonLayout.size() >= 1 && customButtonLayout.get(0) != null) {
                            JSONObject jSONObject = new JSONObject();
                            Rect rect = customButtonLayout.get(0);
                            Intrinsics.checkNotNull(rect);
                            JSONObject jSONObjectPut = jSONObject.put("left", rect.left);
                            Rect rect2 = customButtonLayout.get(0);
                            Intrinsics.checkNotNull(rect2);
                            JSONObject jSONObjectPut2 = jSONObjectPut.put("top", rect2.top);
                            Rect rect3 = customButtonLayout.get(0);
                            Intrinsics.checkNotNull(rect3);
                            JSONObject jSONObjectPut3 = jSONObjectPut2.put("right", rect3.right);
                            Rect rect4 = customButtonLayout.get(0);
                            Intrinsics.checkNotNull(rect4);
                            JSONObject jSONObjectPut4 = jSONObjectPut3.put("bottom", rect4.bottom);
                            Rect rect5 = customButtonLayout.get(0);
                            Intrinsics.checkNotNull(rect5);
                            int i = rect5.right;
                            Rect rect6 = customButtonLayout.get(0);
                            Intrinsics.checkNotNull(rect6);
                            JSONObject jSONObjectPut5 = jSONObjectPut4.put("width", i - rect6.left);
                            Rect rect7 = customButtonLayout.get(0);
                            Intrinsics.checkNotNull(rect7);
                            int i2 = rect7.bottom;
                            Rect rect8 = customButtonLayout.get(0);
                            Intrinsics.checkNotNull(rect8);
                            c1796790wkU.LIZ.put("leftIcon", jSONObjectPut5.put("height", i2 - rect8.top));
                        }
                        if (customButtonLayout.size() >= 2 && customButtonLayout.get(1) != null) {
                            JSONObject jSONObject2 = new JSONObject();
                            Rect rect9 = customButtonLayout.get(1);
                            Intrinsics.checkNotNull(rect9);
                            JSONObject jSONObjectPut6 = jSONObject2.put("left", rect9.left);
                            Rect rect10 = customButtonLayout.get(1);
                            Intrinsics.checkNotNull(rect10);
                            JSONObject jSONObjectPut7 = jSONObjectPut6.put("top", rect10.top);
                            Rect rect11 = customButtonLayout.get(1);
                            Intrinsics.checkNotNull(rect11);
                            JSONObject jSONObjectPut8 = jSONObjectPut7.put("right", rect11.right);
                            Rect rect12 = customButtonLayout.get(1);
                            Intrinsics.checkNotNull(rect12);
                            JSONObject jSONObjectPut9 = jSONObjectPut8.put("bottom", rect12.bottom);
                            Rect rect13 = customButtonLayout.get(1);
                            Intrinsics.checkNotNull(rect13);
                            int i3 = rect13.right;
                            Rect rect14 = customButtonLayout.get(1);
                            Intrinsics.checkNotNull(rect14);
                            JSONObject jSONObjectPut10 = jSONObjectPut9.put("width", i3 - rect14.left);
                            Rect rect15 = customButtonLayout.get(1);
                            Intrinsics.checkNotNull(rect15);
                            int i4 = rect15.bottom;
                            Rect rect16 = customButtonLayout.get(1);
                            Intrinsics.checkNotNull(rect16);
                            c1796790wkU.LIZ.put("capsule", jSONObjectPut10.put("height", i4 - rect16.top));
                        }
                        return buildOkResult(c1796790wkU.LIZ);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity72);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity72, "apiInfoEntity");
                    }
                };
            case -746243005:
                if (!apiName.equals("setTabBarBadge")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity73 = C2300181Etx.LLLLLLL;
                return new AbstractC2225431Bwg(iApiRuntime, apiInfoEntity73) { // from class: X.1Bwi
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity73) { // from class: X.1Bwg
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C2225441Bwh c2225441Bwh = new C2225441Bwh(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2225441Bwh.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                final C2225451Bwi c2225451Bwi = (C2225451Bwi) this;
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                TabBarService tabBarService = (TabBarService) c2225451Bwi.LIZ.getService(TabBarService.class);
                                Integer num = c2225441Bwh.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(num, "paramParser.index");
                                int iIntValue = num.intValue();
                                String str = c2225441Bwh.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.text");
                                tabBarService.setTabBarBadge(true, iIntValue, str, new ResultCallback() { // from class: X.1Bwf
                                    @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
                                    public final void onSucceed() {
                                        callbackOk();
                                    }

                                    @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
                                    public final void onFailed(int i, String extraMsg) {
                                        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                                        if (i == 2) {
                                            if (Intrinsics.areEqual(extraMsg, "tabbar item not found")) {
                                                C2225451Bwi c2225451Bwi2 = c2225451Bwi;
                                                c2225451Bwi2.callbackData(ApiCallbackData.Builder.createFail(c2225451Bwi2.getApiName(), "Tab item index out of bounds", 21101, 2, "D").build());
                                                return;
                                            } else if (Intrinsics.areEqual(extraMsg, "The current app does not contain a tabbar")) {
                                                C2225451Bwi c2225451Bwi3 = c2225451Bwi;
                                                c2225451Bwi3.callbackData(ApiCallbackData.Builder.createFail(c2225451Bwi3.getApiName(), "The current app does not contain a tabbar", 21100, 1, "D").build());
                                                return;
                                            } else {
                                                callbackInternalError(extraMsg);
                                                return;
                                            }
                                        }
                                        callbackInternalError(extraMsg);
                                    }
                                });
                            }

                            {
                                super(iApiRuntime, apiInfoEntity73);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity73, "apiInfoEntity");
                    }
                };
            case -734079374:
                if (!apiName.equals("readdirSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity74 = C2300181Etx.j0;
                return new AbstractC2224581BvJ(iApiRuntime, apiInfoEntity74) { // from class: X.1BvL
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity74) { // from class: X.1BvJ
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                SandboxJsonObject sandboxJsonObject;
                                ApiCallbackData apiCallbackDataBuildInternalError;
                                C2224591BvK c2224591BvK = new C2224591BvK(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2224591BvK.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                String str = c2224591BvK.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.dirPath");
                                ReadDirEntity$Result dir = ((FileService) this.LIZ.getService(FileService.class)).readDir(new ReadDirEntity$Request(str));
                                int i = C2224571BvI.LIZ[dir.type.ordinal()];
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            if (i != 4) {
                                                Throwable throwable = dir.getThrowable();
                                                if (throwable == null || (apiCallbackDataBuildInternalError = buildInternalError(StackUtil.getStackInfoFromThrowable(throwable, 1, 5))) == null) {
                                                    return buildInternalError("operation fail");
                                                }
                                                return apiCallbackDataBuildInternalError;
                                            }
                                            ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), String.format("no such file or directory, %s%s", getApiName(), C400180Ffp.LIZ(str)), 21103, 3, "D").build();
                                            Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "buildNoSuchFile(apiName,…fStringNotEmpty(dirPath))");
                                            return apiCallbackDataBuild;
                                        }
                                        ApiCallbackData apiCallbackDataBuild2 = ApiCallbackData.Builder.createFail(getApiName(), String.format("operation not permitted, %s%s", getApiName(), C400180Ffp.LIZ(str)), 21102, 2, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild2, "buildNotDirectory(apiNam…fStringNotEmpty(dirPath))");
                                        return apiCallbackDataBuild2;
                                    }
                                    ApiCallbackData apiCallbackDataBuild3 = ApiCallbackData.Builder.createFail(getApiName(), String.format("permission denied, %s%s", getApiName(), C400180Ffp.LIZ(str)), 21101, 1, "D").build();
                                    Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild3, "buildReadPermissionDenie…fStringNotEmpty(dirPath))");
                                    return apiCallbackDataBuild3;
                                }
                                List<String> fileList = dir.getFileList();
                                if (fileList == null) {
                                    sandboxJsonObject = new SandboxJsonObject();
                                    sandboxJsonObject.put("files", new JSONArray());
                                } else {
                                    JSONArray jSONArray = new JSONArray();
                                    Iterator<T> it = fileList.iterator();
                                    while (it.hasNext()) {
                                        jSONArray.put(it.next());
                                    }
                                    sandboxJsonObject = new SandboxJsonObject();
                                    sandboxJsonObject.put("files", jSONArray);
                                }
                                return buildOkResult(sandboxJsonObject);
                            }

                            {
                                super(iApiRuntime, apiInfoEntity74);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity74, "apiInfoEntity");
                    }
                };
            case -732466452:
                if (apiName.equals("chooseLocation")) {
                    return new ChooseLocationApiHandler(iApiRuntime, C2300181Etx.H0);
                }
                return null;
            case -729956783:
                if (!apiName.equals("setTabBarStyle")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity75 = C2300181Etx.LLLLLLIL;
                return new AbstractC2225251BwO(iApiRuntime, apiInfoEntity75) { // from class: X.1BwQ
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity75) { // from class: X.1BwO
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C2225261BwP c2225261BwP = new C2225261BwP(apiInvokeInfo2);
                                final C2225271BwQ c2225271BwQ = (C2225271BwQ) this;
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                ((TabBarService) c2225271BwQ.LIZ.getService(TabBarService.class)).setTabBarStyle(c2225261BwP.LIZ, c2225261BwP.LIZIZ, c2225261BwP.LIZJ, c2225261BwP.LIZLLL, new ResultCallback() { // from class: X.1BwG
                                    @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
                                    public final void onSucceed() {
                                        callbackOk();
                                    }

                                    @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
                                    public final void onFailed(int i, String extraMsg) {
                                        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                                        if (i == 2) {
                                            if (Intrinsics.areEqual(extraMsg, "The current app does not contain a tabbar")) {
                                                C2225271BwQ c2225271BwQ2 = c2225271BwQ;
                                                c2225271BwQ2.callbackData(ApiCallbackData.Builder.createFail(c2225271BwQ2.getApiName(), "The current app does not contain a tabbar", 21100, 1, "D").build());
                                                return;
                                            } else {
                                                callbackInternalError(extraMsg);
                                                return;
                                            }
                                        }
                                        callbackInternalError(extraMsg);
                                    }
                                });
                            }

                            {
                                super(iApiRuntime, apiInfoEntity75);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity75, "apiInfoEntity");
                    }
                };
            case -724652650:
                if (!apiName.equals("showGameKeyboard")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity76 = C2300181Etx.LLLLLIL;
                return new AbstractC2300711Euo(iApiRuntime, apiInfoEntity76) { // from class: X.1Etz
                };
            case -714195620:
                if (!apiName.equals("getScreenshot")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity77 = C2300181Etx.LLZIL;
                return new AbstractC2300351EuE(iApiRuntime, apiInfoEntity77) { // from class: X.1EuD
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        ((AutoTestService) this.LIZ.getService(AutoTestService.class)).asyncGetScreenshot(new C0JWX<String>() { // from class: X.1EuF
                            @Override // X.C0JWX
                            public final void onFailed() {
                                C2300341EuD c2300341EuD = this.LIZ;
                                c2300341EuD.callbackData(ApiCallbackData.Builder.createFail(c2300341EuD.getApiName(), "get screenshot fail", 0, 91, "F").build());
                            }

                            @Override // X.C0JWX
                            public final void onSucceed(String result) {
                                Intrinsics.checkNotNullParameter(result, "result");
                                C2300341EuD c2300341EuD = this.LIZ;
                                C2300371EuG c2300371EuG = new C2300371EuG();
                                c2300371EuG.LIZ.put("data", result);
                                c2300341EuD.callbackOk(c2300371EuG.LIZ);
                            }
                        });
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity77);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity77, "apiInfoEntity");
                    }
                };
            case -688781993:
                if (!apiName.equals("removeStorage")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity78 = C2300181Etx.LLLZ;
                return new AbstractC1802170wtA(iApiRuntime, apiInfoEntity78) { // from class: X.0wtC
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity78) { // from class: X.0wtA
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C1802180wtB c1802180wtB = new C1802180wtB(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1802180wtB.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                StorageService storageService = (StorageService) this.LIZ.getService(StorageService.class);
                                StorageService.StorageType storageType = StorageService.StorageType.Developer;
                                String str = c1802180wtB.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.key");
                                if (storageService.removeStorage(storageType, str).LIZ) {
                                    return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                                }
                                ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), String.format("remove storage fail,key == %s", c1802180wtB.LIZIZ), 21101, 1, "D").build();
                                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "buildRemoveFail(paramParser.key)");
                                return apiCallbackDataBuild;
                            }

                            {
                                super(iApiRuntime, apiInfoEntity78);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity78, "apiInfoEntity");
                    }
                };
            case -675127954:
                if (apiName.equals("launchApp")) {
                    return new C496190JRe(iApiRuntime, C2300181Etx.LLIIZ);
                }
                return null;
            case -673614145:
                if (apiName.equals("callBusinessMethod")) {
                    return new C2229811C8y(iApiRuntime, C2300181Etx.F);
                }
                return null;
            case -670571049:
                if (apiName.equals("operateRtcRoomContext")) {
                    return new OperateRtcRoomContextApiHandler(iApiRuntime, C2300181Etx.LJ);
                }
                return null;
            case -666010662:
                if (!apiName.equals("operateVideoAd")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity79 = C2300181Etx.LLLZZ;
                return new AbstractC1805500wyX(iApiRuntime, apiInfoEntity79) { // from class: X.0wye
                };
            case -658872540:
                if (apiName.equals("canIUseVideoFormat")) {
                    return new CanIUseVideoFormatApiHandler(iApiRuntime, C2300181Etx.LLLFF);
                }
                return null;
            case -654639147:
                if (apiName.equals("getStrategosResponse")) {
                    return new GetStrategosResponseApiHandler(iApiRuntime, C2300181Etx.LJI);
                }
                return null;
            case -648214429:
                if (!apiName.equals("sendLynxViewMessage")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity80 = C2300181Etx.g;
                return new AbstractC495660JPd(iApiRuntime, apiInfoEntity80) { // from class: X.0JPf
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity80) { // from class: X.0JPd
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) throws JSONException {
                                C495670JPe c495670JPe = new C495670JPe(apiInvokeInfo2);
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                JSONObject jSONObject = c495670JPe.LIZIZ;
                                if (jSONObject == null) {
                                    callbackData(ApiCallbackData.Builder.createFail(getApiName(), "param is null", 20000, 99, "D").build());
                                    return;
                                }
                                String str = c495670JPe.LIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.containerId");
                                BdpAnnieContainerService bdpAnnieContainerService = (BdpAnnieContainerService) BdpManager.getInst().getService(BdpAnnieContainerService.class);
                                BdpAppContext context = this.LIZ;
                                Intrinsics.checkNotNullExpressionValue(context, "context");
                                String strFindEmbedIdByContainer = bdpAnnieContainerService.findEmbedIdByContainer(context, str);
                                if (strFindEmbedIdByContainer == null) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("cannot find component Id from ");
                                    sb.append(str);
                                    BdpLogger.e("sendLynxMessageHandler", StringBuilderCache.release(sb));
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("cannot find embedId from: ");
                                    sb2.append(str);
                                    callbackInternalError(StringBuilderCache.release(sb2));
                                    return;
                                }
                                BaseAppComponent componentV1 = ((NativeComponentService) this.LIZ.getService(NativeComponentService.class)).getComponentV1(strFindEmbedIdByContainer);
                                if (componentV1 == null) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("cannot find component from ");
                                    sb3.append(strFindEmbedIdByContainer);
                                    BdpLogger.e("sendLynxMessageHandler", StringBuilderCache.release(sb3));
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("cannot find component: ");
                                    sb4.append(strFindEmbedIdByContainer);
                                    callbackInternalError(StringBuilderCache.release(sb4));
                                    return;
                                }
                                JSONObject jSONObjectPut = new JSONObject().put("embedId", strFindEmbedIdByContainer).put("eventName", "message").put("params", jSONObject);
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("container: ");
                                sb5.append(str);
                                sb5.append(" embedId: ");
                                sb5.append(strFindEmbedIdByContainer);
                                sb5.append(' ');
                                sb5.append(componentV1.getComponentName());
                                sb5.append(' ');
                                sb5.append(jSONObjectPut);
                                BdpLogger.i("sendLynxMessageHandler", StringBuilderCache.release(sb5));
                                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut);
                                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "data.toString()");
                                componentV1.publishEventToWebView("onLynxViewEvent", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                callbackOk();
                            }

                            {
                                super(iApiRuntime, apiInfoEntity80);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity80, "apiInfoEntity");
                    }
                };
            case -619058524:
                if (!apiName.equals("closeModalWebview")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity81 = C2300181Etx.y;
                return new C0JW8(iApiRuntime, apiInfoEntity81) { // from class: X.0JWA
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity81) { // from class: X.0JW8
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) throws NumberFormatException {
                                C0JW9 c0jw9 = new C0JW9(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c0jw9.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                int i = InnerService.INVALID_WEB_VIEW_ID;
                                try {
                                    String str = c0jw9.LIZIZ;
                                    Intrinsics.checkNotNullExpressionValue(str, "paramParser.id");
                                    i = Integer.parseInt(str);
                                } catch (NumberFormatException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.bd.cp.im.ha.inn3.mod11.clo81", "hapi", "java/lang/NumberFormatException", ProfileManager.VERSION);
                                }
                                ((InnerService) this.LIZ.getService(InnerService.class)).closeModalWebView(i);
                                callbackOk();
                            }

                            {
                                super(iApiRuntime, apiInfoEntity81);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity81, "apiInfoEntity");
                    }
                };
            case -605453161:
                if (!apiName.equals("checkHostPluginInstalled")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity82 = C2300181Etx.v;
                return new AbstractC2227601C0l(iApiRuntime, apiInfoEntity82) { // from class: X.1C0p
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity82) { // from class: X.1C0l
                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C2227621C0n c2227621C0n = new C2227621C0n(apiInvokeInfo2);
                                final C2227641C0p c2227641C0p = (C2227641C0p) this;
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                String str = c2227621C0n.LIZ;
                                Boolean bool = c2227621C0n.LIZIZ;
                                if (bool == null) {
                                    bool = Boolean.FALSE;
                                }
                                boolean zBooleanValue = bool.booleanValue();
                                if (DebugUtil.DEBUG) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("pluginName: ");
                                    sb.append(str);
                                    sb.append(" needInstall:");
                                    sb.append(zBooleanValue);
                                    BdpLogger.i("CheckHostPluginInstalledApiHandler", StringBuilderCache.release(sb));
                                }
                                if (!Intrinsics.areEqual(str, "map")) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("disallowed plugin: ");
                                    sb2.append(str);
                                    AbsAsyncApiHandler.callbackFail$default(c2227641C0p, StringBuilderCache.release(sb2), 0, 2, null);
                                    return;
                                }
                                BdpHostSupportService bdpHostSupportService = (BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class);
                                Pair<String, Boolean> pairCheckHostPluginInstalled = bdpHostSupportService.checkHostPluginInstalled(str);
                                Object obj = pairCheckHostPluginInstalled.first;
                                Intrinsics.checkNotNullExpressionValue(obj, "checkResult.first");
                                if (((CharSequence) obj).length() > 0) {
                                    Object obj2 = pairCheckHostPluginInstalled.first;
                                    Intrinsics.checkNotNullExpressionValue(obj2, "checkResult.first");
                                    AbsAsyncApiHandler.callbackFail$default(c2227641C0p, (String) obj2, 0, 2, null);
                                    return;
                                }
                                if (zBooleanValue) {
                                    Object obj3 = pairCheckHostPluginInstalled.second;
                                    Intrinsics.checkNotNullExpressionValue(obj3, "checkResult.second");
                                    if (!((Boolean) obj3).booleanValue()) {
                                        bdpHostSupportService.tryInstallHostPlugin(str, new BdpHostSupportService.PluginCallback() { // from class: X.1C0m
                                            @Override // com.tt.miniapp.process.bdpipc.BdpHostSupportService.PluginCallback
                                            public final void onResult(String str2, boolean z) {
                                                if (!TextUtils.isEmpty(str2)) {
                                                    C2227641C0p c2227641C0p2 = c2227641C0p;
                                                    if (str2 == null) {
                                                        str2 = "";
                                                    }
                                                    c2227641C0p2.callbackFail(str2, -100);
                                                    return;
                                                }
                                                C2227641C0p c2227641C0p3 = c2227641C0p;
                                                C2227631C0o c2227631C0o = new C2227631C0o();
                                                c2227631C0o.LIZ.put("isInstall", Boolean.valueOf(z));
                                                c2227641C0p3.callbackOk(c2227631C0o.LIZ);
                                            }
                                        });
                                        return;
                                    }
                                }
                                C2227631C0o c2227631C0o = new C2227631C0o();
                                c2227631C0o.LIZ.put("isInstall", pairCheckHostPluginInstalled.second);
                                c2227641C0p.callbackOk(c2227631C0o.LIZ);
                            }

                            {
                                super(iApiRuntime, apiInfoEntity82);
                                iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity82, "apiInfoEntity");
                    }
                };
            case -604604703:
                if (!apiName.equals("removeTabBarBadge")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity83 = C2300181Etx.LLLLLLLLL;
                return new AbstractC2225391Bwc(iApiRuntime, apiInfoEntity83) { // from class: X.1Bwe
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity83) { // from class: X.1Bwc
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C2225401Bwd c2225401Bwd = new C2225401Bwd(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2225401Bwd.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                final C2225411Bwe c2225411Bwe = (C2225411Bwe) this;
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                TabBarService tabBarService = (TabBarService) c2225411Bwe.LIZ.getService(TabBarService.class);
                                Integer num = c2225401Bwd.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(num, "paramParser.index");
                                tabBarService.setTabBarBadge(false, num.intValue(), "", new ResultCallback() { // from class: X.1Bwb
                                    @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
                                    public final void onSucceed() {
                                        callbackOk();
                                    }

                                    @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
                                    public final void onFailed(int i, String extraMsg) {
                                        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                                        if (i == 2) {
                                            if (Intrinsics.areEqual(extraMsg, "tabbar item not found")) {
                                                C2225411Bwe c2225411Bwe2 = c2225411Bwe;
                                                c2225411Bwe2.callbackData(ApiCallbackData.Builder.createFail(c2225411Bwe2.getApiName(), "Tab item index out of bounds", 21101, 2, "D").build());
                                                return;
                                            } else if (Intrinsics.areEqual(extraMsg, "The current app does not contain a tabbar")) {
                                                C2225411Bwe c2225411Bwe3 = c2225411Bwe;
                                                c2225411Bwe3.callbackData(ApiCallbackData.Builder.createFail(c2225411Bwe3.getApiName(), "The current app does not contain a tabbar", 21100, 1, "D").build());
                                                return;
                                            } else {
                                                callbackInternalError(extraMsg);
                                                return;
                                            }
                                        }
                                        callbackInternalError(extraMsg);
                                    }
                                });
                            }

                            {
                                super(iApiRuntime, apiInfoEntity83);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity83, "apiInfoEntity");
                    }
                };
            case -589272362:
                if (apiName.equals("getLatestUserCryptoKey")) {
                    return new GetUserCryptoKeyApiHandler(iApiRuntime, C2300181Etx.LJFF);
                }
                return null;
            case -550543988:
                if (apiName.equals("showActionSheet")) {
                    return new ShowActionSheetApiHandler(iApiRuntime, C2300181Etx.LIZJ);
                }
                return null;
            case -516489038:
                if (!apiName.equals("reportAnalytics")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity84 = C2300181Etx.LJLJI;
                return new AbstractC1800420wqL(iApiRuntime, apiInfoEntity84) { // from class: X.0wqM
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsSyncApiHandler(iApiRuntime, apiInfoEntity84) { // from class: X.0wqL
                            public final BdpAppContext LIZ;

                            /* JADX WARN: Removed duplicated region for block: B:32:0x00a1  */
                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData handleApi(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo r10) throws org.json.JSONException {
                                /*
                                    r9 = this;
                                    X.0wkH r6 = new X.0wkH
                                    r6.<init>(r10)
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r0 = r6.LIZ
                                    if (r0 == 0) goto La
                                    return r0
                                La:
                                    java.lang.String r0 = "apiInvokeInfo"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                                    java.lang.String r2 = r6.LIZIZ
                                    java.lang.String r0 = "paramParser.event"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
                                    int r0 = r2.length()
                                    r1 = 110(0x6e, float:1.54E-43)
                                    if (r0 <= r1) goto L25
                                    java.lang.String r0 = "event"
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r0 = r9.buildParamExceedLengthLimit(r0, r1)
                                    return r0
                                L25:
                                    org.json.JSONObject r7 = r6.LIZJ
                                    java.lang.String r0 = "paramParser.value"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)
                                    java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r7)
                                    java.lang.String r0 = "value.toString()"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                    int r0 = r1.length()
                                    r1 = 294912(0x48000, float:4.1326E-40)
                                    if (r0 < r1) goto L47
                                    java.lang.String r0 = "value"
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r0 = r9.buildParamExceedLengthLimit(r0, r1)
                                    return r0
                                L47:
                                    com.bytedance.bdp.appbase.context.BdpAppContext r1 = r9.LIZ
                                    java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.bdp.appbase.context.BdpAppContext"
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                                    com.bytedance.bdp.appbase.core.IAppInfo r8 = r1.getAppInfo()
                                    com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo r0 = r8.getMetaInfo()
                                    if (r0 == 0) goto L5c
                                    java.lang.String r1 = r0.version
                                    if (r1 != 0) goto L5e
                                L5c:
                                    java.lang.String r1 = ""
                                L5e:
                                    java.lang.String r0 = "mp_version"
                                    r7.put(r0, r1)
                                    com.bytedance.bdp.appbase.context.BdpAppContext r1 = r9.LIZ
                                    java.lang.Class<com.bytedance.bdp.appbase.service.protocol.event.EventReportService> r0 = com.bytedance.bdp.appbase.service.protocol.event.EventReportService.class
                                    com.bytedance.bdp.appbase.context.service.ContextService r4 = r1.getService(r0)
                                    com.bytedance.bdp.appbase.service.protocol.event.EventReportService r4 = (com.bytedance.bdp.appbase.service.protocol.event.EventReportService) r4
                                    boolean r0 = r8.isInnerApp()
                                    r5 = 0
                                    r3 = 1
                                    if (r0 == 0) goto La1
                                    java.lang.Integer r0 = r6.LIZLLL
                                    if (r0 == 0) goto L8d
                                    int r0 = r0.intValue()
                                    if (r0 != r3) goto L8d
                                    com.bytedance.bdp.appbase.service.protocol.event.EventReportService$ReportEvent r0 = new com.bytedance.bdp.appbase.service.protocol.event.EventReportService$ReportEvent
                                    r0.<init>(r2, r7, r3)
                                    r4.logEvent(r0, r5)
                                L87:
                                    r0 = 0
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r0 = com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler.buildOkResult$default(r9, r0, r3, r0)
                                    return r0
                                L8d:
                                    java.lang.Integer r0 = r6.LIZLLL
                                    if (r0 == 0) goto La1
                                    int r1 = r0.intValue()
                                    r0 = 2
                                    if (r1 != r0) goto La1
                                    com.bytedance.bdp.appbase.service.protocol.event.EventReportService$ReportEvent r0 = new com.bytedance.bdp.appbase.service.protocol.event.EventReportService$ReportEvent
                                    r0.<init>(r2, r7, r3)
                                    r4.logEvent(r0, r3)
                                    goto L87
                                La1:
                                    com.bytedance.bdp.appbase.base.entity.SandboxJsonObject r6 = new com.bytedance.bdp.appbase.base.entity.SandboxJsonObject
                                    r6.<init>(r7)
                                    java.lang.String r1 = "mp_id"
                                    java.lang.String r0 = r8.getAppId()
                                    r6.put(r1, r0)
                                    java.lang.String r1 = "mp_name"
                                    java.lang.String r0 = r8.getAppName()
                                    r6.put(r1, r0)
                                    java.lang.String r1 = "_param_for_special"
                                    java.lang.String r0 = "micro_app"
                                    r6.put(r1, r0)
                                    java.lang.String r0 = com.bytedance.bdp.appbase.service.protocol.event.EventReportService.CP_EVENT_KEY_NAME
                                    r6.put(r0, r2)
                                    com.bytedance.bdp.appbase.service.protocol.event.EventReportService$ReportEvent r2 = new com.bytedance.bdp.appbase.service.protocol.event.EventReportService$ReportEvent
                                    java.lang.String r1 = com.bytedance.bdp.appbase.service.protocol.event.EventReportService.EVENT_MP_CP_EVENT_LOG
                                    org.json.JSONObject r0 = r6.toJson()
                                    r2.<init>(r1, r0, r3)
                                    r4.logEvent(r2, r5)
                                    goto L87
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1800420wqL.handleApi(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo):com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData");
                            }

                            {
                                super(iApiRuntime, apiInfoEntity84);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity84, "apiInfoEntity");
                    }
                };
            case -515309424:
                if (!apiName.equals("operateRequestTask")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity85 = C2300181Etx.LJLLLL;
                return new AbstractC2228271C3a(iApiRuntime, apiInfoEntity85) { // from class: X.1C3b
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity85) { // from class: X.1C3a
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C1C3Z c1c3z = new C1C3Z(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1c3z.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                CpRequestService cpRequestService = (CpRequestService) this.LIZ.getService(CpRequestService.class);
                                Integer num = c1c3z.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(num, "paramParser.requestTaskId");
                                int iIntValue = num.intValue();
                                String str = c1c3z.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.operationType");
                                cpRequestService.operateRequest(iIntValue, str);
                                callbackOk();
                            }

                            {
                                super(iApiRuntime, apiInfoEntity85);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity85, "apiInfoEntity");
                    }
                };
            case -506641258:
                if (apiName.equals("updateLivePlayer")) {
                    return new UpdateLivePlayerApiHandler(iApiRuntime, C2300181Etx.LJJIJIIJIL);
                }
                return null;
            case -506374511:
                if (!apiName.equals("copyFile")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity86 = C2300181Etx.e0;
                return new AbstractC2224211Bui(iApiRuntime, apiInfoEntity86) { // from class: X.1Buh
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity86) { // from class: X.1Bui
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                ApiCallbackData apiCallbackDataBuildInternalError;
                                C2224221Buj c2224221Buj = new C2224221Buj(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2224221Buj.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                String str = c2224221Buj.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.srcPath");
                                String str2 = c2224221Buj.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(str2, "paramParser.destPath");
                                BaseResult baseResultCopyFile = ((FileService) this.LIZ.getService(FileService.class)).copyFile(new CopyFileEntity$Request(str, str2));
                                switch (C2224181Buf.LIZ[baseResultCopyFile.type.ordinal()]) {
                                    case 1:
                                        return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                                    case 2:
                                        ApiCallbackData apiCallbackDataBuildPermissionDenied = buildPermissionDenied(getApiName(), str, C400180Ffp.LIZ(str2));
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildPermissionDenied, "{\n                buildP…(destPath))\n            }");
                                        return apiCallbackDataBuildPermissionDenied;
                                    case 3:
                                        ApiCallbackData apiCallbackDataBuildPermissionDenied2 = buildPermissionDenied(getApiName(), str, C400180Ffp.LIZ(str2));
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildPermissionDenied2, "{\n                buildP…         ))\n            }");
                                        return apiCallbackDataBuildPermissionDenied2;
                                    case 4:
                                        ApiCallbackData apiCallbackDataBuildNoSuchFile = buildNoSuchFile(getApiName(), str, C400180Ffp.LIZ(str2));
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildNoSuchFile, "{\n                buildN…         ))\n            }");
                                        return apiCallbackDataBuildNoSuchFile;
                                    case 5:
                                        ApiCallbackData apiCallbackDataBuildNoSuchFile2 = buildNoSuchFile(getApiName(), str, C400180Ffp.LIZ(str2));
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildNoSuchFile2, "{\n                buildN…         ))\n            }");
                                        return apiCallbackDataBuildNoSuchFile2;
                                    case 6:
                                        ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), "user dir saved file size limit exceeded", 21104, 4, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "{\n                buildO…SizeLimit()\n            }");
                                        return apiCallbackDataBuild;
                                    case 7:
                                        ApiCallbackData apiCallbackDataBuild2 = ApiCallbackData.Builder.createFail(getApiName(), String.format("operation not permitted, %s%s", getApiName(), C400180Ffp.LIZ(str)), 21102, 2, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild2, "{\n                buildI…y(srcPath))\n            }");
                                        return apiCallbackDataBuild2;
                                    default:
                                        Throwable throwable = baseResultCopyFile.getThrowable();
                                        if (throwable == null || (apiCallbackDataBuildInternalError = buildInternalError(StackUtil.getStackInfoFromThrowable(throwable, 1, 5))) == null) {
                                            return buildInternalError("operation fail");
                                        }
                                        return apiCallbackDataBuildInternalError;
                                }
                            }

                            {
                                super(iApiRuntime, apiInfoEntity86);
                                this.LIZ = iApiRuntime.getAppContext();
                            }

                            public final ApiCallbackData buildNoSuchFile(String str, String str2, String str3) {
                                return ApiCallbackData.Builder.createFail(getApiName(), String.format("no such file or directory, %s %s ->%s", str, str2, str3), 21103, 3, "D").build();
                            }

                            public final ApiCallbackData buildPermissionDenied(String str, String str2, String str3) {
                                return ApiCallbackData.Builder.createFail(getApiName(), String.format("permission denied, %s %s ->%s", str, str2, str3), 21101, 1, "D").build();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity86, "apiInfoEntity");
                    }
                };
            case -479918196:
                if (!apiName.equals("enableAccelerometer")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity87 = C2300181Etx.LLLI;
                return new AbstractC1800230wq2(iApiRuntime, apiInfoEntity87) { // from class: X.0wq7
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity87) { // from class: X.0wq2
                            public final BdpAppContext LIZ;

                            /* JADX WARN: Removed duplicated region for block: B:22:0x0067  */
                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void handleApi(final com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo r7) {
                                /*
                                    r6 = this;
                                    X.0wq3 r2 = new X.0wq3
                                    r2.<init>(r7)
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r0 = r2.LIZ
                                    if (r0 == 0) goto Ld
                                    r6.callbackData(r0)
                                    return
                                Ld:
                                    r5 = r6
                                    X.0wq7 r5 = (X.C1800280wq7) r5
                                    java.lang.String r0 = "apiInvokeInfo"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                                    com.bytedance.bdp.appbase.context.BdpAppContext r1 = r5.LIZ
                                    java.lang.Class<com.bytedance.bdp.appbase.service.protocol.device.DeviceServiceCn> r0 = com.bytedance.bdp.appbase.service.protocol.device.DeviceServiceCn.class
                                    com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
                                    com.bytedance.bdp.appbase.service.protocol.device.DeviceServiceCn r0 = (com.bytedance.bdp.appbase.service.protocol.device.DeviceServiceCn) r0
                                    com.bytedance.bdp.appbase.service.protocol.device.manager.ISensorManager r3 = r0.getSensorManager()
                                    java.lang.Boolean r1 = r2.LIZJ
                                    java.lang.String r0 = "paramParser.enable"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                    boolean r0 = r1.booleanValue()
                                    if (r0 == 0) goto L81
                                    java.lang.String r2 = r2.LIZIZ
                                    int r1 = r2.hashCode()
                                    r0 = 3732(0xe94, float:5.23E-42)
                                    if (r1 == r0) goto L5b
                                    r0 = 3165170(0x304bf2, float:4.435348E-39)
                                    if (r1 != r0) goto L67
                                    java.lang.String r0 = "game"
                                    boolean r0 = r2.equals(r0)
                                    if (r0 == 0) goto L67
                                    r0 = 20
                                L49:
                                    r3.setAccelerometerInterval(r0)
                                    X.0wq1 r0 = new X.0wq1
                                    r0.<init>()
                                    boolean r0 = r3.registerCpApiAccelerometerListener(r0)
                                    if (r0 == 0) goto L6a
                                    r5.callbackOk()
                                    return
                                L5b:
                                    java.lang.String r0 = "ui"
                                    boolean r0 = r2.equals(r0)
                                    if (r0 == 0) goto L67
                                    r0 = 60
                                    goto L49
                                L67:
                                    r0 = 200(0xc8, float:2.8E-43)
                                    goto L49
                                L6a:
                                    java.lang.String r4 = r5.getApiName()
                                    java.lang.String r3 = "sensor disable"
                                    r2 = 21300(0x5334, float:2.9848E-41)
                                    r1 = 1
                                    java.lang.String r0 = "U"
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData$Builder r0 = com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData.Builder.createFail(r4, r3, r2, r1, r0)
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r0 = r0.build()
                                    r5.callbackData(r0)
                                    return
                                L81:
                                    r3.unregisterCpApiAccelerometerListener()
                                    r5.callbackOk()
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1800230wq2.handleApi(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo):void");
                            }

                            {
                                super(iApiRuntime, apiInfoEntity87);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity87, "apiInfoEntity");
                    }
                };
            case -456707117:
                if (!apiName.equals("hideHomeButton")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity88 = C2300181Etx.LLLL;
                return new AbstractC2223681Btr(iApiRuntime, apiInfoEntity88) { // from class: X.1Bts
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        ((TitleBarService) this.LIZ.getService(TitleBarService.class)).hideHomeButton(new ResultCallback() { // from class: X.1Bu1
                            @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
                            public final void onSucceed() {
                                callbackOk();
                            }

                            @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
                            public final void onFailed(int i, String extraMsg) {
                                Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                                if (i == 3) {
                                    C2223691Bts c2223691Bts = this.LIZ;
                                    c2223691Bts.callbackData(ApiCallbackData.Builder.Companion.createFail(c2223691Bts.getApiName(), extraMsg, 21201, 78, "D").build());
                                } else {
                                    callbackInternalError(extraMsg);
                                }
                            }
                        });
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity88);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity88, "apiInfoEntity");
                    }
                };
            case -453970459:
                if (!apiName.equals("onBeforeCloseReturnSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity89 = C2300181Etx.LJLI;
                return new AbstractC2229311C7a(iApiRuntime, apiInfoEntity89) { // from class: X.1C7c
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsSyncApiHandler(iApiRuntime, apiInfoEntity89) { // from class: X.1C7a
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C2229321C7b c2229321C7b = new C2229321C7b(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2229321C7b.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                MiniProgramAppService miniProgramAppService = (MiniProgramAppService) this.LIZ.getService(MiniProgramAppService.class);
                                Boolean bool = c2229321C7b.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(bool, "paramParser.isClosed");
                                miniProgramAppService.onBeforeExitReturn(bool.booleanValue());
                                return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                            }

                            {
                                super(iApiRuntime, apiInfoEntity89);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity89, "apiInfoEntity");
                    }
                };
            case -443878629:
                if (apiName.equals("createInnerEventSourceTaskSync")) {
                    return new CreateEventSourceTaskApiHandler(iApiRuntime, C2300181Etx.LLII);
                }
                return null;
            case -437701706:
                if (!apiName.equals("clearPluginStorageSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity90 = C2300181Etx.T0;
                return new AbstractC1802230wtG(iApiRuntime, apiInfoEntity90) { // from class: X.0wtI
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity90) { // from class: X.0wtG
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C1802240wtH c1802240wtH = new C1802240wtH(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1802240wtH.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                StorageService storageService = (StorageService) this.LIZ.getService(StorageService.class);
                                StorageService.StorageType storageType = StorageService.StorageType.Plugin;
                                String str = c1802240wtH.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.pluginId");
                                if (storageService.clearStorageNS(storageType, str).LIZ) {
                                    return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                                }
                                ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), "clear storage fail", 21101, 1, "F").build();
                                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "buildClearFail()");
                                return apiCallbackDataBuild;
                            }

                            {
                                super(iApiRuntime, apiInfoEntity90);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity90, "apiInfoEntity");
                    }
                };
            case -430902094:
                if (apiName.equals("operateAudio")) {
                    return new C1795130who(iApiRuntime, C2300181Etx.LLJJIJIL);
                }
                return null;
            case -428374571:
                if (apiName.equals("getDeviceInfoSync")) {
                    return new DeviceInfoApiHandler(iApiRuntime, C2300181Etx.LJIIJJI);
                }
                return null;
            case -427762310:
                if (!apiName.equals("showNavigationBarLoading")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity91 = C2300181Etx.LLLJIL;
                return new C0JW7(iApiRuntime, apiInfoEntity91) { // from class: X.0JW6
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        ((TitleBarService) this.LIZ.getService(TitleBarService.class)).setNavigationBarLoadingVisibility(true, new ResultCallback() { // from class: X.0JW5
                            @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
                            public final void onSucceed() {
                                callbackOk();
                            }

                            @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
                            public final void onFailed(int i, String extraMsg) {
                                Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                                if (i != 2) {
                                    if (i != 3) {
                                        callbackInternalError(extraMsg);
                                        return;
                                    } else {
                                        C0JW6 c0jw6 = this.LIZ;
                                        c0jw6.callbackData(ApiCallbackData.Builder.Companion.createFail(c0jw6.getApiName(), extraMsg, 21201, 78, "D").build());
                                        return;
                                    }
                                }
                                C0JW6 c0jw62 = this.LIZ;
                                c0jw62.callbackData(ApiCallbackData.Builder.createFail(c0jw62.getApiName(), "Can't use with custom navigation bar.", 21100, 1, "D").build());
                            }
                        });
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity91);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity91, "apiInfoEntity");
                    }
                };
            case -417988553:
                if (apiName.equals("sendUmengEventV1")) {
                    return new C1C0V(iApiRuntime, C2300181Etx.i);
                }
                return null;
            case -407042381:
                if (!apiName.equals("loadPOIAppServiceSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity92 = C2300181Etx.LJJJJZ;
                return new AbstractC1794740whB(iApiRuntime, apiInfoEntity92) { // from class: X.0whC
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        return buildOkResult(null);
                    }
                };
            case -396349851:
                if (!apiName.equals("enableLynxPageLeftSliderListener")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity93 = C2300181Etx.LJJJLZIJ;
                return new AbstractC1808780x3p(iApiRuntime, apiInfoEntity93) { // from class: X.0x3r
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsSyncApiHandler(iApiRuntime, apiInfoEntity93) { // from class: X.0x3p
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C1808790x3q c1808790x3q = new C1808790x3q(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1808790x3q.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) this.LIZ.getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
                                Intrinsics.checkNotNull(topNormalViewWindow, "null cannot be cast to non-null type com.tt.miniapp.base.ui.viewwindow.ViewWindow<*, *>");
                                Boolean bool = c1808790x3q.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(bool, "paramParser.enable");
                                topNormalViewWindow.setIsInterceptSlide(bool.booleanValue());
                                return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                            }

                            {
                                super(iApiRuntime, apiInfoEntity93);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity93, "apiInfoEntity");
                    }
                };
            case -348232188:
                if (!apiName.equals("showKeyboard")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity94 = C2300181Etx.LLLLILI;
                return new AbstractC2300751Eus(iApiRuntime, apiInfoEntity94) { // from class: X.1Eu0
                };
            case -345497027:
                if (apiName.equals("operateWebLivePlayer")) {
                    return new OperateWebLivePlayerApiHandler(iApiRuntime, C2300181Etx.LJIJI);
                }
                return null;
            case -340613664:
                if (apiName.equals("startLocationUpdate")) {
                    return new StartLocationUpdateApiHandler(iApiRuntime, C2300181Etx.F0);
                }
                return null;
            case -334289232:
                if (!apiName.equals("stopCompass")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity95 = C2300181Etx.LLLIIII;
                return new AbstractC1800270wq6(iApiRuntime, apiInfoEntity95) { // from class: X.0wq4
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                    public final void handleApi(final ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        ISensorManager sensorManager = ((DeviceServiceCn) this.LIZ.getService(DeviceServiceCn.class)).getSensorManager();
                        if (TextUtils.equals(getApiName(), "startCompass")) {
                            if (sensorManager.registerCpApiCompassListener(new ISensorManager.CompassListener() { // from class: X.0wq5
                                @Override // com.bytedance.bdp.appbase.service.protocol.device.manager.ISensorManager.CompassListener
                                public final void onCompassDataChange(float f) {
                                    IApiRuntimeBase apiRuntime = apiInvokeInfo2.getApiRuntime();
                                    ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
                                    IApiRuntimeBase currentApiRuntime = getCurrentApiRuntime();
                                    C1800300wq9 c1800300wq9 = new C1800300wq9();
                                    c1800300wq9.LIZ.put("direction", Float.valueOf(f));
                                    apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, "onCompassChange", new BdpCpApiInvokeParam(c1800300wq9.LIZ)).build());
                                }
                            })) {
                                callbackOk();
                                return;
                            } else {
                                callbackData(ApiCallbackData.Builder.createFail(getApiName(), "sensor disable", 21300, 1, "U").build());
                                return;
                            }
                        }
                        sensorManager.unregisterCpApiCompassListener();
                        callbackOk();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity95);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity95, "apiInfoEntity");
                    }
                };
            case -316023509:
                if (apiName.equals("getLocation")) {
                    return new GetLocationApiHandler(iApiRuntime, C2300181Etx.E0);
                }
                return null;
            case -312559262:
                if (!apiName.equals("updateGameKeyboard")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity96 = C2300181Etx.LLLLLILLIL;
                return new C1C1A(iApiRuntime, apiInfoEntity96) { // from class: X.1C1D
                };
            case -311904710:
                if (!apiName.equals("showErrorPage")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity97 = C2300181Etx.f4863t;
                return new AbstractC481490Ing(iApiRuntime, apiInfoEntity97) { // from class: X.0Ini
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity97) { // from class: X.0Ing
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                boolean z;
                                C481500Inh c481500Inh = new C481500Inh(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c481500Inh.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                if (Intrinsics.areEqual(c481500Inh.LIZIZ, "appblock") && ((BlockPageManager) this.LIZ.getService(BlockPageManager.class)).getSettings$miniapp_basic_release().LIZLLL) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                InnerService innerService = (InnerService) this.LIZ.getService(InnerService.class);
                                String str = c481500Inh.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.type");
                                Boolean bool = c481500Inh.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(bool, "paramParser.closeApp");
                                innerService.showErrorPage(str, bool.booleanValue(), z);
                                callbackOk();
                            }

                            {
                                super(iApiRuntime, apiInfoEntity97);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity97, "apiInfoEntity");
                    }
                };
            case -309598258:
                if (!apiName.equals("getRecentAppList")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity98 = C2300181Etx.r;
                return new C1C4S(iApiRuntime, apiInfoEntity98) { // from class: X.1C4R
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        ((BdpAppHistoryService) BdpManager.getInst().getService(BdpAppHistoryService.class)).getRecentAppList(this.LIZ, new BdpGetAppHistoryCallback() { // from class: X.1C4U
                            @Override // com.bytedance.bdp.appbase.history.BdpGetAppHistoryCallback
                            public final void result(List<AppLaunchInfo> list, boolean z) throws JSONException {
                                C1C4R c1c4r = this.LIZ;
                                c1c4r.getClass();
                                JSONObject jSONObject = new JSONObject();
                                if (list != null) {
                                    try {
                                        if (list.size() > 0) {
                                            JSONArray jSONArray = new JSONArray();
                                            for (AppLaunchInfo appLaunchInfo : list) {
                                                JSONObject jSONObject2 = new JSONObject();
                                                jSONObject2.put(Constants.APP_ID, appLaunchInfo.appId);
                                                jSONObject2.put("icon", appLaunchInfo.icon);
                                                jSONObject2.put("min_jssdk", appLaunchInfo.minJssdk);
                                                jSONObject2.put("name", appLaunchInfo.appName);
                                                jSONObject2.put("orientation", appLaunchInfo.orientation);
                                                jSONObject2.put("schema", appLaunchInfo.schema);
                                                jSONObject2.put("state", appLaunchInfo.state);
                                                jSONObject2.put("summary", appLaunchInfo.summary);
                                                jSONObject2.put("ttid", appLaunchInfo.ttid);
                                                jSONObject2.put("type", appLaunchInfo.type);
                                                jSONArray.put(jSONObject2);
                                            }
                                            jSONObject.put("apps", jSONArray);
                                        }
                                    } catch (JSONException e) {
                                        CatcherTrace.reportThrowable(e, "c.b.bd.cp.im.ha.inn3.get119", "deadli", "org/json/JSONException", ProfileManager.VERSION);
                                        BdpLogger.e(c1c4r.getApiName(), e);
                                        c1c4r.callbackNativeException(e);
                                        return;
                                    }
                                }
                                C1C4T c1c4t = new C1C4T();
                                c1c4t.LIZ.put("data", jSONObject);
                                c1c4r.callbackOk(c1c4t.LIZ);
                            }
                        });
                    }
                };
            case -295926431:
                if (!apiName.equals("setAnalyticsConfigSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity99 = C2300181Etx.LJLJJI;
                return new C1C96(iApiRuntime, apiInfoEntity99) { // from class: X.1C98
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsSyncApiHandler(iApiRuntime, apiInfoEntity99) { // from class: X.1C96
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C1C97 c1c97 = new C1C97(apiInvokeInfo2);
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                if (c1c97.LIZ != null) {
                                    EventReportService eventReportService = (EventReportService) this.LIZ.getService(EventReportService.class);
                                    String str = c1c97.LIZ;
                                    Intrinsics.checkNotNullExpressionValue(str, "paramParser.mp_user_id");
                                    eventReportService.addDeveloperReportCommonParams("mp_user_id", str);
                                }
                                return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                            }

                            {
                                super(iApiRuntime, apiInfoEntity99);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity99, "apiInfoEntity");
                    }
                };
            case -271906454:
                if (!apiName.equals("mkdirSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity100 = C2300181Etx.h0;
                return new AbstractC2224671BvS(iApiRuntime, apiInfoEntity100) { // from class: X.1BvV
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity100) { // from class: X.1BvS
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                ApiCallbackData apiCallbackDataBuildInternalError;
                                C2224681BvT c2224681BvT = new C2224681BvT(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2224681BvT.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                String str = c2224681BvT.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.dirPath");
                                FileService fileService = (FileService) this.LIZ.getService(FileService.class);
                                Boolean bool = c2224681BvT.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(bool, "paramParser.recursive");
                                BaseResult baseResultMakeDir = fileService.makeDir(new MkDirEntity$Request(str, bool.booleanValue()));
                                int i = C2224691BvU.LIZ[baseResultMakeDir.type.ordinal()];
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            if (i != 4) {
                                                Throwable throwable = baseResultMakeDir.getThrowable();
                                                if (throwable == null || (apiCallbackDataBuildInternalError = buildInternalError(StackUtil.getStackInfoFromThrowable(throwable, 1, 5))) == null) {
                                                    return buildInternalError("operation fail");
                                                }
                                                return apiCallbackDataBuildInternalError;
                                            }
                                            ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), String.format("no such file or directory, %s%s", getApiName(), C400180Ffp.LIZ(c2224681BvT.LIZIZ)), 21103, 3, "D").build();
                                            Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "buildNoSuchFile(apiName,…pty(paramParser.dirPath))");
                                            return apiCallbackDataBuild;
                                        }
                                        ApiCallbackData apiCallbackDataBuild2 = ApiCallbackData.Builder.createFail(getApiName(), String.format("file already exists, %s%s", getApiName(), C400180Ffp.LIZ(c2224681BvT.LIZIZ)), 21102, 2, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild2, "buildAlreadyExists(apiNa…pty(paramParser.dirPath))");
                                        return apiCallbackDataBuild2;
                                    }
                                    ApiCallbackData apiCallbackDataBuild3 = ApiCallbackData.Builder.createFail(getApiName(), String.format("permission denied, %s%s", getApiName(), C400180Ffp.LIZ(c2224681BvT.LIZIZ)), 21101, 1, "D").build();
                                    Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild3, "buildWritePermissionDeni…pty(paramParser.dirPath))");
                                    return apiCallbackDataBuild3;
                                }
                                return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                            }

                            {
                                super(iApiRuntime, apiInfoEntity100);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity100, "apiInfoEntity");
                    }
                };
            case -240013090:
                if (apiName.equals("operateLivePlayerContext")) {
                    return new OperateLivePlayerContextApiHandler(iApiRuntime, C2300181Etx.LJJIJIL);
                }
                return null;
            case -238006873:
                if (apiName.equals("callHostMethod")) {
                    return new C2225661Bx3(iApiRuntime, C2300181Etx.k);
                }
                return null;
            case -218677460:
                if (!apiName.equals("removeSkeletonSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity101 = C2300181Etx.LJJZZIII;
                return new AbstractC473080Ia7(iApiRuntime, apiInfoEntity101) { // from class: X.0Ia6
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        ((SkeletonService) this.LIZ.getService(SkeletonService.class)).removeSkeleton();
                        return buildOkResult(null);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity101);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity101, "apiInfoEntity");
                    }
                };
            case -218147173:
                if (!apiName.equals("getPluginStorageInfoSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity102 = C2300181Etx.N0;
                return new AbstractC1802530wtk(iApiRuntime, apiInfoEntity102) { // from class: X.0wtq
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity102) { // from class: X.0wtk
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C1802550wtm c1802550wtm = new C1802550wtm(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1802550wtm.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                StorageService storageService = (StorageService) this.LIZ.getService(StorageService.class);
                                StorageService.StorageType storageType = StorageService.StorageType.Plugin;
                                String str = c1802550wtm.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.pluginId");
                                C1802520wtj storageInfoNS = storageService.getStorageInfoNS(storageType, str);
                                long j = storageInfoNS.LIZLLL;
                                long j2 = storageInfoNS.LJ;
                                JSONArray jSONArray = storageInfoNS.LJFF;
                                C1802580wtp c1802580wtp = new C1802580wtp();
                                c1802580wtp.LIZ.put("currentSize", Long.valueOf(j));
                                c1802580wtp.LIZ.put("limitSize", Long.valueOf(j2));
                                c1802580wtp.LIZ.put("keys", jSONArray);
                                SandboxJsonObject sandboxJsonObject = c1802580wtp.LIZ;
                                Intrinsics.checkNotNullExpressionValue(sandboxJsonObject, "create().currentSize(cur…tSize).keys(keys).build()");
                                return buildOkResult(sandboxJsonObject);
                            }

                            {
                                super(iApiRuntime, apiInfoEntity102);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity102, "apiInfoEntity");
                    }
                };
            case -190555469:
                if (apiName.equals("updateVideoPlayer")) {
                    return new UpdateVideoPlayerApiHandler(iApiRuntime, C2300181Etx.LJIJJLI);
                }
                return null;
            case -174193941:
                if (!apiName.equals("enableUserScreenRecord")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity103 = C2300181Etx.LLZLLLL;
                return new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity103) { // from class: X.0J1V
                    public final IApiRuntime LIZ;

                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        boolean zAreEqual = Intrinsics.areEqual(getApiName(), "enableUserScreenRecord");
                        if (BdpLocalAB.ForceRecord.getValue()) {
                            zAreEqual = true;
                        }
                        ((UserScreenService) this.LIZ.getAppContext().getService(UserScreenService.class)).operateUserScreenAbility(zAreEqual, true);
                        callbackOk();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity103);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity103, "apiInfoEntity");
                        this.LIZ = iApiRuntime;
                    }
                };
            case -163184296:
                if (apiName.equals("startCameraRecord")) {
                    return new StartCameraRecordApiHandler(iApiRuntime, C2300181Etx.LJJIL);
                }
                return null;
            case -145284110:
                if (!apiName.equals("stopPullDownRefresh")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity104 = C2300181Etx.LLLLIL;
                return new AbstractC2223721Btv(iApiRuntime, apiInfoEntity104) { // from class: X.1Btw
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        ((PullDownRefreshService) this.LIZ.getService(PullDownRefreshService.class)).stopPullDownRefresh(new ResultCallback() { // from class: X.1Bu0
                            @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
                            public final void onSucceed() {
                                callbackOk();
                            }

                            @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
                            public final void onFailed(int i, String extraMsg) {
                                Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                                if (i == 3) {
                                    C2223731Btw c2223731Btw = this.LIZ;
                                    c2223731Btw.callbackData(ApiCallbackData.Builder.Companion.createFail(c2223731Btw.getApiName(), extraMsg, 21201, 78, "D").build());
                                } else {
                                    callbackInternalError(extraMsg);
                                }
                            }
                        });
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity104);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity104, "apiInfoEntity");
                    }
                };
            case -130256719:
                if (apiName.equals("setInputKeyboardConfig")) {
                    return new SetInputKeyboardConfigApiHandler(iApiRuntime, C2300181Etx.LJIILLIIL);
                }
                return null;
            case -129445612:
                if (apiName.equals("createCanvasEnvSync")) {
                    return new C2300571Eua(iApiRuntime, C2300181Etx.a0);
                }
                return null;
            case -121795425:
                if (!apiName.equals("getPerformanceTimingSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity105 = C2300181Etx.J0;
                return new AbstractC2300491EuS(iApiRuntime, apiInfoEntity105) { // from class: X.1EuR
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        C2300501EuT c2300501EuT = new C2300501EuT();
                        c2300501EuT.LIZ.put("timings", ((MiniProgramPerformanceService) this.LIZ.getService(MiniProgramPerformanceService.class)).getPerformanceTimingArray());
                        return buildOkResult(c2300501EuT.LIZ);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity105);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity105, "apiInfoEntity");
                    }
                };
            case -108542369:
                if (!apiName.equals("removePluginStorageSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity106 = C2300181Etx.P0;
                return new AbstractC1802200wtD(iApiRuntime, apiInfoEntity106) { // from class: X.0wtF
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity106) { // from class: X.0wtD
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C1802210wtE c1802210wtE = new C1802210wtE(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1802210wtE.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                StorageService storageService = (StorageService) this.LIZ.getService(StorageService.class);
                                StorageService.StorageType storageType = StorageService.StorageType.Plugin;
                                String str = c1802210wtE.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.pluginId");
                                String str2 = c1802210wtE.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(str2, "paramParser.key");
                                if (storageService.removeStorageNS(storageType, str, str2).LIZ) {
                                    return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                                }
                                ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), String.format("remove storage fail,key == %s", c1802210wtE.LIZJ), 21101, 1, "D").build();
                                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "buildRemoveFail(paramParser.key)");
                                return apiCallbackDataBuild;
                            }

                            {
                                super(iApiRuntime, apiInfoEntity106);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity106, "apiInfoEntity");
                    }
                };
            case -95323583:
                if (!apiName.equals("setPluginStorageSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity107 = C2300181Etx.R0;
                return new AbstractC1802460wtd(iApiRuntime, apiInfoEntity107) { // from class: X.0wth
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity107) { // from class: X.0wtd
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                ApiCallbackData apiCallbackDataBuild;
                                C1802480wtf c1802480wtf = new C1802480wtf(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1802480wtf.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                StorageService storageService = (StorageService) this.LIZ.getService(StorageService.class);
                                StorageService.StorageType storageType = StorageService.StorageType.Plugin;
                                String str = c1802480wtf.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.pluginId");
                                String str2 = c1802480wtf.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(str2, "paramParser.key");
                                String str3 = c1802480wtf.LIZLLL;
                                Intrinsics.checkNotNullExpressionValue(str3, "paramParser.data");
                                String str4 = c1802480wtf.LJ;
                                Intrinsics.checkNotNullExpressionValue(str4, "paramParser.dataType");
                                C1802450wtc storageNS = storageService.setStorageNS(storageType, str, str2, str3, str4);
                                if (storageNS.LIZ) {
                                    return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                                }
                                int i = storageNS.LIZIZ;
                                if (i != 2) {
                                    if (i != 3) {
                                        apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), "set storage fail", 21103, 3, "F").build();
                                    } else {
                                        String str5 = storageNS.LIZJ;
                                        if (str5 == null) {
                                            str5 = "";
                                        }
                                        apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), String.format("exceed storage max size %sMb", str5), 21102, 2, "D").build();
                                    }
                                } else {
                                    apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), "exceed storage item max length", 21101, 1, "D").build();
                                }
                                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "{\n                when (…          }\n            }");
                                return apiCallbackDataBuild;
                            }

                            {
                                super(iApiRuntime, apiInfoEntity107);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity107, "apiInfoEntity");
                    }
                };
            case -74123127:
                if (!apiName.equals("innerGetStorageInfo")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity108 = C2300181Etx.f4861Y;
                return new AbstractC1802380wtV(iApiRuntime, apiInfoEntity108) { // from class: X.0wtY
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity108) { // from class: X.0wtV
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                StorageService.StorageType storageType;
                                C1802390wtW c1802390wtW = new C1802390wtW(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1802390wtW.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                String str = c1802390wtW.LIZIZ;
                                int iHashCode = str.hashCode();
                                if (iHashCode != -677662361) {
                                    if (iHashCode == 3599307 && str.equals("user")) {
                                        storageType = StorageService.StorageType.InnerUser;
                                        JSONArray jSONArray2 = ((StorageService) this.LIZ.getService(StorageService.class)).getStorageInfo(storageType).LJFF;
                                        C1802400wtX c1802400wtX2 = new C1802400wtX();
                                        c1802400wtX2.LIZ.put("keys", jSONArray2);
                                        SandboxJsonObject sandboxJsonObject2 = c1802400wtX2.LIZ;
                                        Intrinsics.checkNotNullExpressionValue(sandboxJsonObject2, "create().keys(keys).build()");
                                        return buildOkResult(sandboxJsonObject2);
                                    }
                                    ApiCallbackData apiCallbackDataBuild2 = ApiCallbackData.Builder.createFail(getApiName(), String.format("cacheType is invalid,cacheType=%s", c1802390wtW.LIZIZ), 21102, 2, "F").build();
                                    Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild2, "buildInvalidParam(paramParser.cacheType)");
                                    return apiCallbackDataBuild2;
                                }
                                if (str.equals("forever")) {
                                    storageType = StorageService.StorageType.InnerPermanent;
                                    JSONArray jSONArray22 = ((StorageService) this.LIZ.getService(StorageService.class)).getStorageInfo(storageType).LJFF;
                                    C1802400wtX c1802400wtX22 = new C1802400wtX();
                                    c1802400wtX22.LIZ.put("keys", jSONArray22);
                                    SandboxJsonObject sandboxJsonObject22 = c1802400wtX22.LIZ;
                                    Intrinsics.checkNotNullExpressionValue(sandboxJsonObject22, "create().keys(keys).build()");
                                    return buildOkResult(sandboxJsonObject22);
                                }
                                ApiCallbackData apiCallbackDataBuild22 = ApiCallbackData.Builder.createFail(getApiName(), String.format("cacheType is invalid,cacheType=%s", c1802390wtW.LIZIZ), 21102, 2, "F").build();
                                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild22, "buildInvalidParam(paramParser.cacheType)");
                                return apiCallbackDataBuild22;
                            }

                            {
                                super(iApiRuntime, apiInfoEntity108);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity108, "apiInfoEntity");
                    }
                };
            case -73814410:
                if (!apiName.equals("innerGetStorageSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity109 = C2300181Etx.R;
                return new AbstractC1802340wtR(iApiRuntime, apiInfoEntity109) { // from class: X.0wtU
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity109) { // from class: X.0wtR
                            public final BdpAppContext LIZ;

                            /* JADX WARN: Removed duplicated region for block: B:22:0x0079  */
                            /* JADX WARN: Removed duplicated region for block: B:27:0x0099  */
                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData handleApi(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo r10) {
                                /*
                                    r9 = this;
                                    X.0wtS r2 = new X.0wtS
                                    r2.<init>(r10)
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r0 = r2.LIZ
                                    if (r0 == 0) goto La
                                    return r0
                                La:
                                    java.lang.String r0 = "apiInvokeInfo"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                                    com.bytedance.bdp.appbase.context.BdpAppContext r1 = r9.LIZ
                                    java.lang.Class<com.bytedance.bdp.appbase.service.protocol.storage.StorageService> r0 = com.bytedance.bdp.appbase.service.protocol.storage.StorageService.class
                                    com.bytedance.bdp.appbase.context.service.ContextService r7 = r1.getService(r0)
                                    com.bytedance.bdp.appbase.service.protocol.storage.StorageService r7 = (com.bytedance.bdp.appbase.service.protocol.storage.StorageService) r7
                                    java.lang.String r0 = r2.LIZIZ
                                    java.lang.String r6 = "paramParser.key"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r6)
                                    int r0 = r0.length()
                                    r4 = 1
                                    r8 = 0
                                    if (r0 != 0) goto L4f
                                    r0 = 1
                                L29:
                                    java.lang.String r5 = "F"
                                    if (r0 == 0) goto L51
                                    java.lang.String r3 = r9.getApiName()
                                    java.lang.Object[] r1 = new java.lang.Object[r4]
                                    java.lang.String r0 = "key"
                                    r1[r8] = r0
                                    java.lang.String r0 = "%s is invalid"
                                    java.lang.String r2 = java.lang.String.format(r0, r1)
                                    r1 = 99
                                    r0 = 20000(0x4e20, float:2.8026E-41)
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData$Builder r0 = com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData.Builder.createFail(r3, r2, r0, r1, r5)
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r1 = r0.build()
                                    java.lang.String r0 = "buildMissingParam(\"key\")"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                    return r1
                                L4f:
                                    r0 = 0
                                    goto L29
                                L51:
                                    java.lang.String r3 = r2.LIZJ
                                    int r1 = r3.hashCode()
                                    r0 = -677662361(0xffffffffd79bb167, float:-3.42372479E14)
                                    if (r1 == r0) goto L8e
                                    r0 = 3599307(0x36ebcb, float:5.043703E-39)
                                    if (r1 != r0) goto Lbc
                                    java.lang.String r0 = "user"
                                    boolean r0 = r3.equals(r0)
                                    if (r0 == 0) goto Lbc
                                    com.bytedance.bdp.appbase.service.protocol.storage.StorageService$StorageType r1 = com.bytedance.bdp.appbase.service.protocol.storage.StorageService.StorageType.InnerUser
                                L6c:
                                    java.lang.String r0 = r2.LIZIZ
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r6)
                                    X.0wt5 r1 = r7.getStorage(r1, r0)
                                    boolean r0 = r1.LIZ
                                    if (r0 == 0) goto L99
                                    X.0wtT r3 = new X.0wtT
                                    r3.<init>()
                                    java.lang.String r2 = r1.LIZLLL
                                    com.bytedance.bdp.appbase.base.entity.SandboxJsonObject r1 = r3.LIZ
                                    java.lang.String r0 = "data"
                                    r1.put(r0, r2)
                                    com.bytedance.bdp.appbase.base.entity.SandboxJsonObject r0 = r3.LIZ
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r1 = r9.buildOkResult(r0)
                                    return r1
                                L8e:
                                    java.lang.String r0 = "forever"
                                    boolean r0 = r3.equals(r0)
                                    if (r0 == 0) goto Lbc
                                    com.bytedance.bdp.appbase.service.protocol.storage.StorageService$StorageType r1 = com.bytedance.bdp.appbase.service.protocol.storage.StorageService.StorageType.InnerPermanent
                                    goto L6c
                                L99:
                                    java.lang.String r0 = r2.LIZIZ
                                    java.lang.String r3 = r9.getApiName()
                                    java.lang.Object[] r1 = new java.lang.Object[r4]
                                    r1[r8] = r0
                                    java.lang.String r0 = "data not found,key=%s"
                                    java.lang.String r2 = java.lang.String.format(r0, r1)
                                    r1 = 21101(0x526d, float:2.9569E-41)
                                    java.lang.String r0 = "I"
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData$Builder r0 = com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData.Builder.createFail(r3, r2, r1, r4, r0)
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r1 = r0.build()
                                    java.lang.String r0 = "{\n                buildD…Parser.key)\n            }"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                    return r1
                                Lbc:
                                    java.lang.String r0 = r2.LIZJ
                                    java.lang.String r3 = r9.getApiName()
                                    java.lang.Object[] r1 = new java.lang.Object[r4]
                                    r1[r8] = r0
                                    java.lang.String r0 = "cacheType is invalid,cacheType=%s"
                                    java.lang.String r2 = java.lang.String.format(r0, r1)
                                    r1 = 2
                                    r0 = 21102(0x526e, float:2.957E-41)
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData$Builder r0 = com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData.Builder.createFail(r3, r2, r0, r1, r5)
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r1 = r0.build()
                                    java.lang.String r0 = "buildInvalidParam(paramParser.cacheType)"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                    return r1
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1802340wtR.handleApi(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo):com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData");
                            }

                            {
                                super(iApiRuntime, apiInfoEntity109);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity109, "apiInfoEntity");
                    }
                };
            case -69807294:
                if (!apiName.equals("setSwipeBackMode")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity110 = C2300181Etx.LJJJLL;
                return new AbstractC1808810x3s(iApiRuntime, apiInfoEntity110) { // from class: X.0x3u
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsSyncApiHandler(iApiRuntime, apiInfoEntity110) { // from class: X.0x3s
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C1808820x3t c1808820x3t = new C1808820x3t(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1808820x3t.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) this.LIZ.getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
                                Intrinsics.checkNotNull(topNormalViewWindow, "null cannot be cast to non-null type com.tt.miniapp.base.ui.viewwindow.ViewWindow<*, *>");
                                Integer num = c1808820x3t.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(num, "paramParser.mode");
                                topNormalViewWindow.setSwipeBackMode(num.intValue());
                                return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                            }

                            {
                                super(iApiRuntime, apiInfoEntity110);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity110, "apiInfoEntity");
                    }
                };
            case -65581038:
                if (apiName.equals("operateStreamAudio")) {
                    return new C1795000whb(iApiRuntime, C2300181Etx.LLJJL);
                }
                return null;
            case -53412907:
                if (apiName.equals("screenToMap")) {
                    return new ScreenToMapHandler(iApiRuntime, C2300181Etx.LJJLIIIIJ);
                }
                return null;
            case -36928712:
                if (!apiName.equals("hideTabBarRedDot")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity111 = C2300181Etx.LLLLLLLZIL;
                return new AbstractC2225351BwY(iApiRuntime, apiInfoEntity111) { // from class: X.1Bwa
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity111) { // from class: X.1BwY
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C2225361BwZ c2225361BwZ = new C2225361BwZ(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2225361BwZ.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                final C2225371Bwa c2225371Bwa = (C2225371Bwa) this;
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                TabBarService tabBarService = (TabBarService) c2225371Bwa.LIZ.getService(TabBarService.class);
                                Integer num = c2225361BwZ.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(num, "paramParser.index");
                                tabBarService.setTabBarRedDotVisibility(num.intValue(), false, new ResultCallback() { // from class: X.1BwX
                                    @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
                                    public final void onSucceed() {
                                        callbackOk();
                                    }

                                    @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
                                    public final void onFailed(int i, String extraMsg) {
                                        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                                        if (i == 2) {
                                            if (Intrinsics.areEqual(extraMsg, "tabbar item not found")) {
                                                C2225371Bwa c2225371Bwa2 = c2225371Bwa;
                                                c2225371Bwa2.callbackData(ApiCallbackData.Builder.createFail(c2225371Bwa2.getApiName(), "Tab item index out of bounds", 21101, 2, "D").build());
                                                return;
                                            } else if (Intrinsics.areEqual(extraMsg, "The current app does not contain a tabbar")) {
                                                C2225371Bwa c2225371Bwa3 = c2225371Bwa;
                                                c2225371Bwa3.callbackData(ApiCallbackData.Builder.createFail(c2225371Bwa3.getApiName(), "The current app does not contain a tabbar", 21100, 1, "D").build());
                                                return;
                                            } else {
                                                callbackInternalError(extraMsg);
                                                return;
                                            }
                                        }
                                        callbackInternalError(extraMsg);
                                    }
                                });
                            }

                            {
                                super(iApiRuntime, apiInfoEntity111);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity111, "apiInfoEntity");
                    }
                };
            case -33179525:
                if (!apiName.equals("reLaunchApp")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity112 = C2300181Etx.LLIIL;
                return new C0JWD(iApiRuntime, apiInfoEntity112) { // from class: X.0JWC
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity112);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity112, "apiInfoEntity");
                    }

                    @Override // X.C0JWD
                    public final void LIZJ(C0JWE paramParser, ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        SchemaInfo schemeInfo = this.LIZ.getAppInfo().getSchemeInfo();
                        String appId = this.LIZ.getAppInfo().getAppId();
                        AppConfig appConfigCache = ((AbsPkgSource) this.LIZ.getService(AbsPkgSource.class)).getAppConfigCache();
                        if (schemeInfo != null && appId != null && appId.length() != 0 && appConfigCache != null) {
                            String str = paramParser.LIZIZ;
                            Intrinsics.checkNotNullExpressionValue(str, "paramParser.url");
                            if (str.length() != 0 && PageUtil.isPageValidate(appConfigCache, paramParser.LIZIZ)) {
                                SchemaInfo.Builder builder = new SchemaInfo.Builder(schemeInfo);
                                String str2 = paramParser.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str2, "paramParser.url");
                                builder.startPage(str2);
                                builder.customField("bdp_launch_type", "relaunch_app");
                                SchemaInfo schemaInfoBuild = builder.build();
                                if (schemaInfoBuild != null && schemaInfoBuild.toSchema().length() != 0) {
                                    InnerHostProcessBridge.reLaunchApp(this.LIZ.getApplicationContext(), appId, schemaInfoBuild.toSchema());
                                    callbackOk();
                                    return;
                                } else {
                                    LIZ();
                                    return;
                                }
                            }
                            LIZIZ(paramParser.LIZIZ);
                            return;
                        }
                        LIZ();
                    }
                };
            case -28600637:
                if (apiName.equals("startGyroscope")) {
                    return new StartGyroscopeApiHandler(iApiRuntime, C2300181Etx.LJIIIZ);
                }
                return null;
            case -2804421:
                if (!apiName.equals("innerGetStorage")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity113 = C2300181Etx.Q;
                return new AbstractC1802340wtR(iApiRuntime, apiInfoEntity113) { // from class: X.0wtU
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity113) { // from class: X.0wtR
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo v) {
                                /*
                                    this = this;
                                    X.0wtS r2 = new X.0wtS
                                    r2.<init>(r10)
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r0 = r2.LIZ
                                    if (r0 == 0) goto La
                                    return r0
                                La:
                                    java.lang.String r0 = "apiInvokeInfo"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                                    com.bytedance.bdp.appbase.context.BdpAppContext r1 = r9.LIZ
                                    java.lang.Class<com.bytedance.bdp.appbase.service.protocol.storage.StorageService> r0 = com.bytedance.bdp.appbase.service.protocol.storage.StorageService.class
                                    com.bytedance.bdp.appbase.context.service.ContextService r7 = r1.getService(r0)
                                    com.bytedance.bdp.appbase.service.protocol.storage.StorageService r7 = (com.bytedance.bdp.appbase.service.protocol.storage.StorageService) r7
                                    java.lang.String r0 = r2.LIZIZ
                                    java.lang.String r6 = "paramParser.key"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r6)
                                    int r0 = r0.length()
                                    r4 = 1
                                    r8 = 0
                                    if (r0 != 0) goto L4f
                                    r0 = 1
                                L29:
                                    java.lang.String r5 = "F"
                                    if (r0 == 0) goto L51
                                    java.lang.String r3 = r9.getApiName()
                                    java.lang.Object[] r1 = new java.lang.Object[r4]
                                    java.lang.String r0 = "key"
                                    r1[r8] = r0
                                    java.lang.String r0 = "%s is invalid"
                                    java.lang.String r2 = java.lang.String.format(r0, r1)
                                    r1 = 99
                                    r0 = 20000(0x4e20, float:2.8026E-41)
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData$Builder r0 = com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData.Builder.createFail(r3, r2, r0, r1, r5)
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r1 = r0.build()
                                    java.lang.String r0 = "buildMissingParam(\"key\")"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                    return r1
                                L4f:
                                    r0 = 0
                                    goto L29
                                L51:
                                    java.lang.String r3 = r2.LIZJ
                                    int r1 = r3.hashCode()
                                    r0 = -677662361(0xffffffffd79bb167, float:-3.42372479E14)
                                    if (r1 == r0) goto L8e
                                    r0 = 3599307(0x36ebcb, float:5.043703E-39)
                                    if (r1 != r0) goto Lbc
                                    java.lang.String r0 = "user"
                                    boolean r0 = r3.equals(r0)
                                    if (r0 == 0) goto Lbc
                                    com.bytedance.bdp.appbase.service.protocol.storage.StorageService$StorageType r1 = com.bytedance.bdp.appbase.service.protocol.storage.StorageService.StorageType.InnerUser
                                L6c:
                                    java.lang.String r0 = r2.LIZIZ
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r6)
                                    X.0wt5 r1 = r7.getStorage(r1, r0)
                                    boolean r0 = r1.LIZ
                                    if (r0 == 0) goto L99
                                    X.0wtT r3 = new X.0wtT
                                    r3.<init>()
                                    java.lang.String r2 = r1.LIZLLL
                                    com.bytedance.bdp.appbase.base.entity.SandboxJsonObject r1 = r3.LIZ
                                    java.lang.String r0 = "data"
                                    r1.put(r0, r2)
                                    com.bytedance.bdp.appbase.base.entity.SandboxJsonObject r0 = r3.LIZ
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r1 = r9.buildOkResult(r0)
                                    return r1
                                L8e:
                                    java.lang.String r0 = "forever"
                                    boolean r0 = r3.equals(r0)
                                    if (r0 == 0) goto Lbc
                                    com.bytedance.bdp.appbase.service.protocol.storage.StorageService$StorageType r1 = com.bytedance.bdp.appbase.service.protocol.storage.StorageService.StorageType.InnerPermanent
                                    goto L6c
                                L99:
                                    java.lang.String r0 = r2.LIZIZ
                                    java.lang.String r3 = r9.getApiName()
                                    java.lang.Object[] r1 = new java.lang.Object[r4]
                                    r1[r8] = r0
                                    java.lang.String r0 = "data not found,key=%s"
                                    java.lang.String r2 = java.lang.String.format(r0, r1)
                                    r1 = 21101(0x526d, float:2.9569E-41)
                                    java.lang.String r0 = "I"
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData$Builder r0 = com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData.Builder.createFail(r3, r2, r1, r4, r0)
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r1 = r0.build()
                                    java.lang.String r0 = "{\n                buildD…Parser.key)\n            }"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                    return r1
                                Lbc:
                                    java.lang.String r0 = r2.LIZJ
                                    java.lang.String r3 = r9.getApiName()
                                    java.lang.Object[] r1 = new java.lang.Object[r4]
                                    r1[r8] = r0
                                    java.lang.String r0 = "cacheType is invalid,cacheType=%s"
                                    java.lang.String r2 = java.lang.String.format(r0, r1)
                                    r1 = 2
                                    r0 = 21102(0x526e, float:2.957E-41)
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData$Builder r0 = com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData.Builder.createFail(r3, r2, r0, r1, r5)
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r1 = r0.build()
                                    java.lang.String r0 = "buildInvalidParam(paramParser.cacheType)"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                    return r1
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1802340wtR.handleApi(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo):com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData");
                            }

                            {
                                super(iApiRuntime, apiInfoEntity113);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity113, "apiInfoEntity");
                    }
                };
            case -1055902:
                if (!apiName.equals("checkAppInstall")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity114 = C2300181Etx.n;
                return new AbstractC2300621Euf(iApiRuntime, apiInfoEntity114) { // from class: X.1Eu5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity114) { // from class: X.1Euf
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C2300631Eug c2300631Eug = new C2300631Eug(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2300631Eug.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                if (TextUtils.isEmpty(c2300631Eug.LIZIZ)) {
                                    callbackData(AbsApiHandler.Companion.buildParamsIsRequired(getApiName(), "packageName"));
                                    return;
                                }
                                LaunchExternalAppService launchExternalAppService = (LaunchExternalAppService) this.LIZ.getService(LaunchExternalAppService.class);
                                Application applicationContext = this.LIZ.getApplicationContext();
                                String str = c2300631Eug.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.packageName");
                                C0JRZ externalAppInfo = launchExternalAppService.getExternalAppInfo(applicationContext, str);
                                C2300641Euh c2300641Euh = new C2300641Euh();
                                c2300641Euh.LIZ.put("installed", Boolean.valueOf(externalAppInfo.LIZ));
                                Boolean bool = c2300631Eug.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(bool, "paramParser.withMetaData");
                                if (bool.booleanValue()) {
                                    c2300641Euh.LIZ.put("metaDataInfo", externalAppInfo.LIZIZ);
                                }
                                callbackOk(c2300641Euh.LIZ);
                            }

                            {
                                super(iApiRuntime, apiInfoEntity114);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity114, "apiInfoEntity");
                    }
                };
            case 3540564:
                if (!apiName.equals("stat")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity115 = C2300181Etx.q0;
                return new AbstractC2224141Bub(iApiRuntime, apiInfoEntity115) { // from class: X.1Bua
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity115) { // from class: X.1Bub
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                SandboxJsonObject sandboxJsonObject;
                                ApiCallbackData apiCallbackDataBuildInternalError;
                                C2224151Buc c2224151Buc = new C2224151Buc(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2224151Buc.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                String str = c2224151Buc.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.path");
                                FileService fileService = (FileService) this.LIZ.getService(FileService.class);
                                Boolean bool = c2224151Buc.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(bool, "paramParser.recursive");
                                StatFileEntity$Result statFileEntity$ResultStatFile = fileService.statFile(new StatFileEntity$Request(str, bool.booleanValue()));
                                int i = C2224111BuY.LIZ[statFileEntity$ResultStatFile.type.ordinal()];
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            Throwable throwable = statFileEntity$ResultStatFile.getThrowable();
                                            if (throwable == null || (apiCallbackDataBuildInternalError = buildInternalError(StackUtil.getStackInfoFromThrowable(throwable, 1, 5))) == null) {
                                                return buildInternalError("operation fail");
                                            }
                                            return apiCallbackDataBuildInternalError;
                                        }
                                        ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), String.format("no such file or directory, %s%s", getApiName(), C400180Ffp.LIZ(str)), 21102, 2, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "buildNoSuchFile(apiName,…nkIfStringNotEmpty(path))");
                                        return apiCallbackDataBuild;
                                    }
                                    ApiCallbackData apiCallbackDataBuild2 = ApiCallbackData.Builder.createFail(getApiName(), String.format("permission denied, %s%s", getApiName(), C400180Ffp.LIZ(str)), 21101, 1, "D").build();
                                    Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild2, "buildReadPermissionDenie…nkIfStringNotEmpty(path))");
                                    return apiCallbackDataBuild2;
                                }
                                if (statFileEntity$ResultStatFile.isSingleStat()) {
                                    C2224161Bud c2224161Bud = new C2224161Bud();
                                    c2224161Bud.LIZ.put("stat", statFileEntity$ResultStatFile.getStat());
                                    sandboxJsonObject = c2224161Bud.LIZ;
                                    Intrinsics.checkNotNullExpressionValue(sandboxJsonObject, "{\n            CallbackPa…t.stat).build()\n        }");
                                } else {
                                    C2224161Bud c2224161Bud2 = new C2224161Bud();
                                    c2224161Bud2.LIZ.put("stats", statFileEntity$ResultStatFile.getStats());
                                    sandboxJsonObject = c2224161Bud2.LIZ;
                                    Intrinsics.checkNotNullExpressionValue(sandboxJsonObject, "{\n            CallbackPa…stats).build()\n\n        }");
                                }
                                return buildOkResult(sandboxJsonObject);
                            }

                            {
                                super(iApiRuntime, apiInfoEntity115);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity115, "apiInfoEntity");
                    }
                };
            case 5509544:
                if (apiName.equals("addGroundOverlay")) {
                    return new AddGroundOverlayHandler(iApiRuntime, C2300181Etx.LJJLIIIJJIZ);
                }
                return null;
            case 15217107:
                if (apiName.equals("updateRtcRoom")) {
                    return new UpdateRtcRoomApiHandler(iApiRuntime, C2300181Etx.LJJJI);
                }
                return null;
            case 16044672:
                if (apiName.equals("updateGroundOverlay")) {
                    return new UpdateGroundOverlayHandler(iApiRuntime, C2300181Etx.LJJLIIIJL);
                }
                return null;
            case 38556058:
                if (apiName.equals("createInnerRequestTask")) {
                    return new CreateRequestTaskApiHandler(iApiRuntime, C2300181Etx.LJLLLLLL);
                }
                return null;
            case 53806747:
                if (apiName.equals("deleteNovelData")) {
                    return new DeleteNovelDataApiHandler(iApiRuntime, C2300181Etx.LJJJJL);
                }
                return null;
            case 58331922:
                if (!apiName.equals("getHostLaunchQuerySync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity116 = C2300181Etx.LJLIIL;
                return new AbstractC2228151C2o(iApiRuntime, apiInfoEntity116) { // from class: X.1C2p
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        String bdpLaunchQuery = ((SandboxAppService) this.LIZ.getService(SandboxAppService.class)).getBdpLaunchQuery();
                        C2228171C2q c2228171C2q = new C2228171C2q();
                        c2228171C2q.LIZ.put("launchQuery", bdpLaunchQuery);
                        return buildOkResult(c2228171C2q.LIZ);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity116);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity116, "apiInfoEntity");
                    }
                };
            case 61304923:
                if (!apiName.equals("hideGameKeyboard")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity117 = C2300181Etx.LLLLLJIL;
                return new AbstractC2223651Bto(iApiRuntime, apiInfoEntity117) { // from class: X.1Btp
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        ((ImeService) this.LIZ.getService(ImeService.class)).hideGameIme(new com.bytedance.bdp.appbase.service.protocol.ime.ResultCallback() { // from class: X.1Btq
                            @Override // com.bytedance.bdp.appbase.service.protocol.ime.ResultCallback
                            public final void onSucceed() {
                                callbackOk();
                            }

                            @Override // com.bytedance.bdp.appbase.service.protocol.ime.ResultCallback
                            public final void onFailed(String str) {
                                callbackInternalError(str);
                            }
                        });
                    }
                };
            case 67666159:
                if (!apiName.equals("reportMetrics")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity118 = C2300181Etx.LJLL;
                return new C0JHH(iApiRuntime, apiInfoEntity118) { // from class: X.0JHL
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity118) { // from class: X.0JHH
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                String strCutHtmlSuffix;
                                C0JHI c0jhi = new C0JHI(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c0jhi.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                MonitorReportService monitorReportService = (MonitorReportService) this.LIZ.getService(MonitorReportService.class);
                                JSONObject jSONObject = new JSONObject();
                                String currentPagePath = ((MiniAppViewService) this.LIZ.getService(MiniAppViewService.class)).getViewWindowRoot().getCurrentPagePath();
                                JsonUtils.Companion companion = JsonUtils.Companion;
                                if (currentPagePath == null || (strCutHtmlSuffix = AppConfigParser.cutHtmlSuffix(currentPagePath)) == null) {
                                    strCutHtmlSuffix = "";
                                }
                                companion.safePutObj(jSONObject, "page_path", strCutHtmlSuffix);
                                companion.safePutObj(jSONObject, "metric_data", c0jhi.LIZIZ);
                                monitorReportService.reportStatusRate("mp_metrics", 0, jSONObject);
                                callbackOk();
                            }

                            {
                                super(iApiRuntime, apiInfoEntity118);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity118, "apiInfoEntity");
                    }
                };
            case 84278199:
                if (!apiName.equals("reportAppLog")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity119 = C2300181Etx.LJLLI;
                return new AbstractC478220IiP(iApiRuntime, apiInfoEntity119) { // from class: X.0IiR
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsSyncApiHandler(iApiRuntime, apiInfoEntity119) { // from class: X.0IiP
                            public final BdpAppContext LIZ;

                            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
                            java.lang.NullPointerException
                             */
                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                String str;
                                C478230IiQ c478230IiQ = new C478230IiQ(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c478230IiQ.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                AppLogService appLogService = (AppLogService) this.LIZ.getService(AppLogService.class);
                                SandboxAppService sandboxAppService = (SandboxAppService) this.LIZ.getService(SandboxAppService.class);
                                MiniProgramAppService miniProgramAppService = (MiniProgramAppService) this.LIZ.getService(MiniProgramAppService.class);
                                StringBuilder sb = StringBuilderCache.get();
                                if (miniProgramAppService.isGame()) {
                                    str = "MicroGame_";
                                } else {
                                    str = "MicroApp_";
                                }
                                sb.append(str);
                                sb.append(sandboxAppService.getAppId());
                                String strRelease = StringBuilderCache.release(sb);
                                String str2 = c478230IiQ.LIZIZ;
                                switch (str2.hashCode()) {
                                    case 3237038:
                                        if (str2.equals("info")) {
                                            appLogService.logI(strRelease, c478230IiQ.LIZJ);
                                            break;
                                        }
                                        break;
                                    case 3641990:
                                        if (str2.equals("warn")) {
                                            appLogService.logW(strRelease, c478230IiQ.LIZJ);
                                            break;
                                        }
                                        break;
                                    case 95458899:
                                        if (str2.equals("debug")) {
                                            appLogService.logD(strRelease, c478230IiQ.LIZJ);
                                            break;
                                        }
                                        break;
                                    case 96784904:
                                        if (str2.equals("error")) {
                                            appLogService.logE(strRelease, c478230IiQ.LIZJ);
                                            break;
                                        }
                                        break;
                                }
                                return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                            }

                            {
                                super(iApiRuntime, apiInfoEntity119);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity119, "apiInfoEntity");
                    }
                };
            case 89832101:
                if (apiName.equals("removeGroundOverlay")) {
                    return new RemoveGroundOverlayHandler(iApiRuntime, C2300181Etx.LJJLIIIJLJLI);
                }
                return null;
            case 103950895:
                if (!apiName.equals("mkdir")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity120 = C2300181Etx.g0;
                return new AbstractC2224671BvS(iApiRuntime, apiInfoEntity120) { // from class: X.1BvV
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity120) { // from class: X.1BvS
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                ApiCallbackData apiCallbackDataBuildInternalError;
                                C2224681BvT c2224681BvT = new C2224681BvT(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2224681BvT.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                String str = c2224681BvT.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.dirPath");
                                FileService fileService = (FileService) this.LIZ.getService(FileService.class);
                                Boolean bool = c2224681BvT.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(bool, "paramParser.recursive");
                                BaseResult baseResultMakeDir = fileService.makeDir(new MkDirEntity$Request(str, bool.booleanValue()));
                                int i = C2224691BvU.LIZ[baseResultMakeDir.type.ordinal()];
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            if (i != 4) {
                                                Throwable throwable = baseResultMakeDir.getThrowable();
                                                if (throwable == null || (apiCallbackDataBuildInternalError = buildInternalError(StackUtil.getStackInfoFromThrowable(throwable, 1, 5))) == null) {
                                                    return buildInternalError("operation fail");
                                                }
                                                return apiCallbackDataBuildInternalError;
                                            }
                                            ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), String.format("no such file or directory, %s%s", getApiName(), C400180Ffp.LIZ(c2224681BvT.LIZIZ)), 21103, 3, "D").build();
                                            Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "buildNoSuchFile(apiName,…pty(paramParser.dirPath))");
                                            return apiCallbackDataBuild;
                                        }
                                        ApiCallbackData apiCallbackDataBuild2 = ApiCallbackData.Builder.createFail(getApiName(), String.format("file already exists, %s%s", getApiName(), C400180Ffp.LIZ(c2224681BvT.LIZIZ)), 21102, 2, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild2, "buildAlreadyExists(apiNa…pty(paramParser.dirPath))");
                                        return apiCallbackDataBuild2;
                                    }
                                    ApiCallbackData apiCallbackDataBuild3 = ApiCallbackData.Builder.createFail(getApiName(), String.format("permission denied, %s%s", getApiName(), C400180Ffp.LIZ(c2224681BvT.LIZIZ)), 21101, 1, "D").build();
                                    Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild3, "buildWritePermissionDeni…pty(paramParser.dirPath))");
                                    return apiCallbackDataBuild3;
                                }
                                return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                            }

                            {
                                super(iApiRuntime, apiInfoEntity120);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity120, "apiInfoEntity");
                    }
                };
            case 108628082:
                if (!apiName.equals("rmdir")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity121 = C2300181Etx.m0;
                return new AbstractC2224621BvN(iApiRuntime, apiInfoEntity121) { // from class: X.1BvQ
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity121) { // from class: X.1BvN
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                ApiCallbackData apiCallbackDataBuildInternalError;
                                C2224631BvO c2224631BvO = new C2224631BvO(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2224631BvO.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                String str = c2224631BvO.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.dirPath");
                                FileService fileService = (FileService) this.LIZ.getService(FileService.class);
                                Boolean bool = c2224631BvO.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(bool, "paramParser.recursive");
                                BaseResult baseResultDeleteDir = fileService.deleteDir(new DeleteDirEntity$Request(str, bool.booleanValue()));
                                int i = C2224641BvP.LIZ[baseResultDeleteDir.type.ordinal()];
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            if (i != 4) {
                                                if (i != 5) {
                                                    Throwable throwable = baseResultDeleteDir.getThrowable();
                                                    if (throwable == null || (apiCallbackDataBuildInternalError = buildInternalError(StackUtil.getStackInfoFromThrowable(throwable, 1, 5))) == null) {
                                                        return buildInternalError("operation fail");
                                                    }
                                                    return apiCallbackDataBuildInternalError;
                                                }
                                                ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), String.format("operation not permitted, %s%s", getApiName(), C400180Ffp.LIZ(str)), 21105, 5, "D").build();
                                                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "buildInvalidPathType(api…fStringNotEmpty(dirPath))");
                                                return apiCallbackDataBuild;
                                            }
                                            ApiCallbackData apiCallbackDataBuild2 = ApiCallbackData.Builder.createFail(getApiName(), "directory not empty", 21103, 3, "D").build();
                                            Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild2, "buildDirNotEmpty()");
                                            return apiCallbackDataBuild2;
                                        }
                                        ApiCallbackData apiCallbackDataBuild3 = ApiCallbackData.Builder.createFail(getApiName(), String.format("no such file or directory, %s%s", getApiName(), C400180Ffp.LIZ(str)), 21102, 2, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild3, "buildNoSuchFile(apiName,…fStringNotEmpty(dirPath))");
                                        return apiCallbackDataBuild3;
                                    }
                                    ApiCallbackData apiCallbackDataBuild4 = ApiCallbackData.Builder.createFail(getApiName(), String.format("permission denied, %s%s", getApiName(), C400180Ffp.LIZ(str)), 21101, 1, "D").build();
                                    Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild4, "buildWritePermissionDeni…fStringNotEmpty(dirPath))");
                                    return apiCallbackDataBuild4;
                                }
                                return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                            }

                            {
                                super(iApiRuntime, apiInfoEntity121);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity121, "apiInfoEntity");
                    }
                };
            case 111449576:
                if (!apiName.equals("unzip")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity122 = C2300181Etx.y0;
                return new AbstractC2224061BuT(iApiRuntime, apiInfoEntity122) { // from class: X.1BuS
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity122) { // from class: X.1BuT
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C2224071BuU c2224071BuU = new C2224071BuU(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2224071BuU.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                String str = c2224071BuU.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.zipFilePath");
                                String str2 = c2224071BuU.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(str2, "paramParser.targetPath");
                                BaseResult baseResultUnzipFile = ((FileService) this.LIZ.getService(FileService.class)).unzipFile(new UnzipEntity$Request(str, str2));
                                switch (C2224041BuR.LIZ[baseResultUnzipFile.type.ordinal()]) {
                                    case 1:
                                        callbackOk();
                                        break;
                                    case 2:
                                        callbackPermissionDenied(getApiName(), C400180Ffp.LIZ(str));
                                        break;
                                    case 3:
                                        callbackPermissionDenied(getApiName(), C400180Ffp.LIZ(str2));
                                        break;
                                    case 4:
                                        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("no such file or directory, %s %s ->%s", getApiName(), c2224071BuU.LIZIZ, C400180Ffp.LIZ(str2)), 21103, 3, "D").build());
                                        break;
                                    case 5:
                                        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "user dir saved file size limit exceeded", 21104, 4, "D").build());
                                        break;
                                    case 6:
                                        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("operation not permitted, %s%s", getApiName(), C400180Ffp.LIZ(c2224071BuU.LIZIZ)), 21102, 2, "D").build());
                                        break;
                                    default:
                                        Throwable throwable = baseResultUnzipFile.getThrowable();
                                        if (throwable != null) {
                                            callbackInternalError(StackUtil.getStackInfoFromThrowable(throwable, 1, 5));
                                            if (Unit.INSTANCE != null) {
                                            }
                                        }
                                        callbackInternalError("operation fail");
                                        break;
                                }
                            }

                            {
                                super(iApiRuntime, apiInfoEntity122);
                                this.LIZ = iApiRuntime.getAppContext();
                            }

                            public final void callbackPermissionDenied(String str, String str2) {
                                callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("permission denied, %s%s", str, str2), 21101, 1, "D").build());
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity122, "apiInfoEntity");
                    }
                };
            case 145875379:
                if (apiName.equals("createPreloadVideoTask")) {
                    return new CreatePreloadVideoTaskApiHandler(iApiRuntime, C2300181Etx.LLL);
                }
                return null;
            case 159171087:
                if (apiName.equals("openMapApp")) {
                    return new OpenMapApiHandler(iApiRuntime, C2300181Etx.LJJLIIIJJI);
                }
                return null;
            case 192780627:
                if (!apiName.equals("getScreenBrightness")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity123 = C2300181Etx.LLZLL;
                return new AbstractC1805120wxv(iApiRuntime, apiInfoEntity123) { // from class: X.0wxu
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        Float screenBrightness = ((DeviceService) this.LIZ.getService(DeviceService.class)).getScreenBrightness();
                        if (screenBrightness != null) {
                            float fFloatValue = screenBrightness.floatValue();
                            C1805130wxw c1805130wxw = new C1805130wxw();
                            c1805130wxw.LIZ.put("value", Float.valueOf(fFloatValue));
                            ApiCallbackData apiCallbackDataBuildOkResult = buildOkResult(c1805130wxw.LIZ);
                            if (apiCallbackDataBuildOkResult != null) {
                                return apiCallbackDataBuildOkResult;
                            }
                        }
                        return buildAppInBackground();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity123);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity123, "apiInfoEntity");
                    }
                };
            case 226088694:
                if (!apiName.equals("getBgAudioState")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity124 = C2300181Etx.LLJLLL;
                return new AbstractC1793260wen(iApiRuntime, apiInfoEntity124) { // from class: X.0wem
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        BdpBackgroundAudioState backgroundAudioState = ((BackgroundAudioService) this.LIZ.getService(BackgroundAudioService.class)).getBackgroundAudioState();
                        if (backgroundAudioState != null) {
                            C1793270weo c1793270weo = new C1793270weo();
                            c1793270weo.LIZ.put("paused", Boolean.valueOf(backgroundAudioState.getPaused()));
                            c1793270weo.LIZ.put("currentTime", Integer.valueOf(backgroundAudioState.getCurrentTime()));
                            c1793270weo.LIZ.put("duration", Integer.valueOf(backgroundAudioState.getDuration()));
                            c1793270weo.LIZ.put("buffered", Long.valueOf(backgroundAudioState.getBuffered()));
                            c1793270weo.LIZ.put("volume", Integer.valueOf(backgroundAudioState.getVolume()));
                            callbackOk(c1793270weo.LIZ);
                            return;
                        }
                        callbackOk();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity124);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity124, "apiInfoEntity");
                    }
                };
            case 238253184:
                if (apiName.equals("getGeneralInfo")) {
                    return new C1798790wni(iApiRuntime, C2300181Etx.LJJLIIIJLLLLLLLZ);
                }
                return null;
            case 244868847:
                if (!apiName.equals("createAudioInstance")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity125 = C2300181Etx.LLJJIJIIJIL;
                return new AbstractC1795630wic(iApiRuntime, apiInfoEntity125) { // from class: X.0wif
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity125) { // from class: X.0wic
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C1795640wid c1795640wid = new C1795640wid(apiInvokeInfo2);
                                final C1795660wif c1795660wif = (C1795660wif) this;
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                ((AudioService) c1795660wif.LIZ.getService(AudioService.class)).createAudioInstance(c1795640wid.LIZ, new AudioService.ResultCallback<Integer>() { // from class: X.0wib
                                    @Override // com.bytedance.bdp.appbase.service.protocol.media.AudioService.ResultCallback
                                    public final void onSucceed(Integer num) {
                                        int iIntValue = num.intValue();
                                        C1795660wif c1795660wif2 = c1795660wif;
                                        C1795650wie c1795650wie = new C1795650wie();
                                        c1795650wie.LIZ.put("audioId", Integer.valueOf(iIntValue));
                                        c1795660wif2.callbackOk(c1795650wie.LIZ);
                                    }

                                    @Override // com.bytedance.bdp.appbase.service.protocol.media.AudioService.ResultCallback
                                    public final void onFailed(int i, String extraMsg) {
                                        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                                        callbackInternalError(extraMsg);
                                    }
                                });
                            }

                            {
                                super(iApiRuntime, apiInfoEntity125);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity125, "apiInfoEntity");
                    }
                };
            case 253249139:
                if (!apiName.equals("setTabBarItem")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity126 = C2300181Etx.LLLLLLJ;
                return new AbstractC2225511Bwo(iApiRuntime, apiInfoEntity126) { // from class: X.1Bwq
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity126) { // from class: X.1Bwo
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                final C2225521Bwp c2225521Bwp = new C2225521Bwp(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2225521Bwp.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                final C2225531Bwq c2225531Bwq = (C2225531Bwq) this;
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                TabBarService tabBarService = (TabBarService) c2225531Bwq.LIZ.getService(TabBarService.class);
                                Integer num = c2225521Bwp.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(num, "paramParser.index");
                                tabBarService.setTabBarItem(num.intValue(), c2225521Bwp.LIZJ, c2225521Bwp.LIZLLL, c2225521Bwp.LJ, new ResultCallback() { // from class: X.1Bwn
                                    @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
                                    public final void onSucceed() {
                                        callbackOk();
                                    }

                                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
                                    java.lang.NullPointerException
                                     */
                                    @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
                                    public final void onFailed(int i, String extraMsg) {
                                        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                                        if (i == 2) {
                                            switch (extraMsg.hashCode()) {
                                                case -1470018925:
                                                    if (extraMsg.equals("iconPath not found")) {
                                                        C2225531Bwq c2225531Bwq2 = c2225531Bwq;
                                                        c2225531Bwq2.callbackData(ApiCallbackData.Builder.createFail(c2225531Bwq2.getApiName(), String.format("iconPath not found: \"%s\"", c2225521Bwp.LIZLLL), 21102, 3, "D").build());
                                                        return;
                                                    }
                                                    break;
                                                case 477866126:
                                                    if (extraMsg.equals("selectedIconPath not found")) {
                                                        C2225531Bwq c2225531Bwq3 = c2225531Bwq;
                                                        c2225531Bwq3.callbackData(ApiCallbackData.Builder.createFail(c2225531Bwq3.getApiName(), String.format("selectedIconPath not found: \"%s\"", c2225521Bwp.LJ), 21102, 4, "D").build());
                                                        return;
                                                    }
                                                    break;
                                                case 1463252778:
                                                    if (extraMsg.equals("tabbar item not found")) {
                                                        C2225531Bwq c2225531Bwq4 = c2225531Bwq;
                                                        c2225531Bwq4.callbackData(ApiCallbackData.Builder.createFail(c2225531Bwq4.getApiName(), "Tab item index out of bounds", 21101, 2, "D").build());
                                                        return;
                                                    }
                                                    break;
                                                case 1748425096:
                                                    if (extraMsg.equals("The current app does not contain a tabbar")) {
                                                        C2225531Bwq c2225531Bwq5 = c2225531Bwq;
                                                        c2225531Bwq5.callbackData(ApiCallbackData.Builder.createFail(c2225531Bwq5.getApiName(), "The current app does not contain a tabbar", 21100, 1, "D").build());
                                                        return;
                                                    }
                                                    break;
                                            }
                                            callbackInternalError(extraMsg);
                                            return;
                                        }
                                        callbackInternalError(extraMsg);
                                    }
                                });
                            }

                            {
                                super(iApiRuntime, apiInfoEntity126);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity126, "apiInfoEntity");
                    }
                };
            case 258586844:
                if (!apiName.equals("innerRemoveStorageSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity127 = C2300181Etx.V;
                return new AbstractC1802310wtO(iApiRuntime, apiInfoEntity127) { // from class: X.0wtQ
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity127) { // from class: X.0wtO
                            public final BdpAppContext LIZ;

                            public final ApiCallbackData buildMissingParam(String str) {
                                return ApiCallbackData.Builder.createFail(getApiName(), String.format("%s is invalid", str), 20000, 99, "F").build();
                            }

                            /* JADX WARN: Removed duplicated region for block: B:22:0x0075  */
                            /* JADX WARN: Removed duplicated region for block: B:27:0x0086  */
                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData handleApi(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo r8) {
                                /*
                                    r7 = this;
                                    X.0wtP r3 = new X.0wtP
                                    r3.<init>(r8)
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r0 = r3.LIZ
                                    if (r0 == 0) goto La
                                    return r0
                                La:
                                    java.lang.String r0 = "apiInvokeInfo"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                                    java.lang.String r0 = r3.LIZIZ
                                    java.lang.String r5 = "paramParser.key"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
                                    int r0 = r0.length()
                                    r6 = 0
                                    r4 = 1
                                    if (r0 != 0) goto L2a
                                    java.lang.String r0 = "key"
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r1 = r7.buildMissingParam(r0)
                                    java.lang.String r0 = "buildMissingParam(\"key\")"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                    return r1
                                L2a:
                                    java.lang.String r1 = r3.LIZJ
                                    java.lang.String r0 = "paramParser.cacheType"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                    int r0 = r1.length()
                                    if (r0 != 0) goto L43
                                    java.lang.String r0 = "cacheType"
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r1 = r7.buildMissingParam(r0)
                                    java.lang.String r0 = "buildMissingParam(\"cacheType\")"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                    return r1
                                L43:
                                    java.lang.String r2 = r3.LIZJ
                                    int r1 = r2.hashCode()
                                    r0 = -677662361(0xffffffffd79bb167, float:-3.42372479E14)
                                    if (r1 == r0) goto L7b
                                    r0 = 3599307(0x36ebcb, float:5.043703E-39)
                                    if (r1 != r0) goto La8
                                    java.lang.String r0 = "user"
                                    boolean r0 = r2.equals(r0)
                                    if (r0 == 0) goto La8
                                    com.bytedance.bdp.appbase.service.protocol.storage.StorageService$StorageType r2 = com.bytedance.bdp.appbase.service.protocol.storage.StorageService.StorageType.InnerUser
                                L5e:
                                    com.bytedance.bdp.appbase.context.BdpAppContext r1 = r7.LIZ
                                    java.lang.Class<com.bytedance.bdp.appbase.service.protocol.storage.StorageService> r0 = com.bytedance.bdp.appbase.service.protocol.storage.StorageService.class
                                    com.bytedance.bdp.appbase.context.service.ContextService r1 = r1.getService(r0)
                                    com.bytedance.bdp.appbase.service.protocol.storage.StorageService r1 = (com.bytedance.bdp.appbase.service.protocol.storage.StorageService) r1
                                    java.lang.String r0 = r3.LIZIZ
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
                                    X.0wtc r0 = r1.removeStorage(r2, r0)
                                    boolean r0 = r0.LIZ
                                    if (r0 == 0) goto L86
                                    r0 = 0
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r1 = com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler.buildOkResult$default(r7, r0, r4, r0)
                                    return r1
                                L7b:
                                    java.lang.String r0 = "forever"
                                    boolean r0 = r2.equals(r0)
                                    if (r0 == 0) goto La8
                                    com.bytedance.bdp.appbase.service.protocol.storage.StorageService$StorageType r2 = com.bytedance.bdp.appbase.service.protocol.storage.StorageService.StorageType.InnerPermanent
                                    goto L5e
                                L86:
                                    java.lang.String r0 = r3.LIZIZ
                                    java.lang.String r3 = r7.getApiName()
                                    java.lang.Object[] r1 = new java.lang.Object[r4]
                                    r1[r6] = r0
                                    java.lang.String r0 = "remove storage fail,key=%s"
                                    java.lang.String r2 = java.lang.String.format(r0, r1)
                                    r1 = 21101(0x526d, float:2.9569E-41)
                                    java.lang.String r0 = "D"
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData$Builder r0 = com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData.Builder.createFail(r3, r2, r1, r4, r0)
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r1 = r0.build()
                                    java.lang.String r0 = "buildRemoveFail(paramParser.key)"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                    return r1
                                La8:
                                    java.lang.String r0 = r3.LIZJ
                                    java.lang.String r5 = r7.getApiName()
                                    java.lang.Object[] r1 = new java.lang.Object[r4]
                                    r1[r6] = r0
                                    java.lang.String r0 = "cacheType is invalid,cacheType=%s"
                                    java.lang.String r3 = java.lang.String.format(r0, r1)
                                    r2 = 2
                                    java.lang.String r1 = "F"
                                    r0 = 21102(0x526e, float:2.957E-41)
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData$Builder r0 = com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData.Builder.createFail(r5, r3, r0, r2, r1)
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r1 = r0.build()
                                    java.lang.String r0 = "buildInvalidParam(paramParser.cacheType)"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                    return r1
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1802310wtO.handleApi(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo):com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData");
                            }

                            {
                                super(iApiRuntime, apiInfoEntity127);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity127, "apiInfoEntity");
                    }
                };
            case 285565044:
                if (!apiName.equals("getAppInfoSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity128 = C2300181Etx.I0;
                return new AbstractC480360Ilr(iApiRuntime, apiInfoEntity128) { // from class: X.0Ilu
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsSyncApiHandler(iApiRuntime, apiInfoEntity128) { // from class: X.0Ilr
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                String platformSession;
                                String str;
                                JSONArray jSONArray;
                                JSONArray jSONArray2;
                                JSONArray jSONArray3;
                                boolean z;
                                long j;
                                String curPage;
                                Integer numValueOf;
                                long j2;
                                String[] strArr;
                                String strTrailBlock;
                                C480370Ils c480370Ils = new C480370Ils(apiInvokeInfo2);
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                SandboxAppService sandboxAppService = (SandboxAppService) this.LIZ.getService(SandboxAppService.class);
                                String appId = sandboxAppService.getAppId();
                                boolean z2 = true;
                                if (appId == null) {
                                    ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), "no valid appInfo", 21100, 1, "D").build();
                                    Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "buildNoValidAppInfo()");
                                    return apiCallbackDataBuild;
                                }
                                Boolean bool = c480370Ils.LIZ;
                                Intrinsics.checkNotNullExpressionValue(bool, "paramParser.needSession");
                                JSONArray jSONArray4 = null;
                                if (bool.booleanValue()) {
                                    platformSession = sandboxAppService.getPlatformSession();
                                } else {
                                    platformSession = null;
                                }
                                String strAppendSignatureParamsToSchema = ((SignatureContextService) this.LIZ.getService(SignatureContextService.class)).appendSignatureParamsToSchema(sandboxAppService.getSchema());
                                MetaInfo metaInfo = this.LIZ.getAppInfo().getMetaInfo();
                                C480380Ilt c480380Ilt = new C480380Ilt();
                                c480380Ilt.LIZ.put("schema", strAppendSignatureParamsToSchema);
                                c480380Ilt.LIZ.put("appId", appId);
                                if (metaInfo != null) {
                                    str = metaInfo.appName;
                                } else {
                                    str = null;
                                }
                                c480380Ilt.LIZ.put("mpName", str);
                                c480380Ilt.LIZ.put("session", platformSession);
                                Set<String> apiWhiteList = sandboxAppService.getApiWhiteList();
                                if (apiWhiteList != null) {
                                    jSONArray = new JSONArray((Collection) apiWhiteList);
                                } else {
                                    jSONArray = null;
                                }
                                c480380Ilt.LIZ.put("whiteList", jSONArray);
                                Set<String> apiBlockList = sandboxAppService.getApiBlockList();
                                if (apiBlockList != null) {
                                    jSONArray2 = new JSONArray((Collection) apiBlockList);
                                } else {
                                    jSONArray2 = null;
                                }
                                c480380Ilt.LIZ.put("blackList", jSONArray2);
                                if (metaInfo != null && (strTrailBlock = metaInfo.trailBlock()) != null) {
                                    if (TextUtils.isEmpty(strTrailBlock)) {
                                        jSONArray3 = new JSONArray();
                                    } else {
                                        jSONArray3 = new JSONArray(strTrailBlock);
                                    }
                                } else {
                                    jSONArray3 = null;
                                }
                                c480380Ilt.LIZ.put("trialBlockList", jSONArray3);
                                if (metaInfo != null && metaInfo.isTrial) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c480380Ilt.LIZ.put("isTrial", Boolean.valueOf(z));
                                if (metaInfo == null || !metaInfo.isTrialAvailable) {
                                    z2 = false;
                                }
                                c480380Ilt.LIZ.put("isTrialAvailable", Boolean.valueOf(z2));
                                c480380Ilt.LIZ.put("pkgType", Integer.valueOf(sandboxAppService.getPkgType()));
                                c480380Ilt.LIZ.put("mpVersion", sandboxAppService.getAppVersion());
                                c480380Ilt.LIZ.put("techType", Integer.valueOf(sandboxAppService.getAppTechType()));
                                c480380Ilt.LIZ.put("defaultStartPage", ((MiniProgramAppService) this.LIZ.getService(MiniProgramAppService.class)).getDefaultStartPage());
                                long j3 = 0;
                                if (metaInfo != null) {
                                    j = metaInfo.versionCode;
                                } else {
                                    j = 0;
                                }
                                c480380Ilt.LIZ.put(DdlTimeType.versionCode, Long.valueOf(j));
                                if (Intrinsics.areEqual(c480370Ils.LIZIZ, "bullet")) {
                                    curPage = ((MiniAppStatusService) this.LIZ.getService(MiniAppStatusService.class)).getCurPage();
                                } else {
                                    curPage = null;
                                }
                                c480380Ilt.LIZ.put("currentPageUrl", curPage);
                                if (Intrinsics.areEqual(c480370Ils.LIZIZ, "bullet")) {
                                    numValueOf = Integer.valueOf(((MiniAppStatusService) this.LIZ.getService(MiniAppStatusService.class)).getCurrentWebViewId());
                                } else {
                                    numValueOf = null;
                                }
                                c480380Ilt.LIZ.put("webviewId", numValueOf);
                                if (metaInfo != null && (strArr = metaInfo.isAnalysisAccessCode) != null) {
                                    jSONArray4 = new JSONArray(strArr);
                                }
                                c480380Ilt.LIZ.put("isAnalysisAccessCode", jSONArray4);
                                if (metaInfo != null) {
                                    j2 = metaInfo.currentTimeStamp;
                                } else {
                                    j2 = 0;
                                }
                                c480380Ilt.LIZ.put("currentTimeStamp", Long.valueOf(j2));
                                if (metaInfo != null) {
                                    j3 = metaInfo.registerTimeStamp;
                                }
                                c480380Ilt.LIZ.put("registerTimeStamp", Long.valueOf(j3));
                                return buildOkResult(c480380Ilt.LIZ);
                            }

                            {
                                super(iApiRuntime, apiInfoEntity128);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity128, "apiInfoEntity");
                    }
                };
            case 292698130:
                if (!apiName.equals("getPluginStorage")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity129 = C2300181Etx.K0;
                return new AbstractC1802130wt6(iApiRuntime, apiInfoEntity129) { // from class: X.0wt9
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity129) { // from class: X.0wt6
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C1802140wt7 c1802140wt7 = new C1802140wt7(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1802140wt7.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                StorageService storageService = (StorageService) this.LIZ.getService(StorageService.class);
                                StorageService.StorageType storageType = StorageService.StorageType.Plugin;
                                String str = c1802140wt7.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.pluginId");
                                String str2 = c1802140wt7.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(str2, "paramParser.key");
                                C1802120wt5 storageNS = storageService.getStorageNS(storageType, str, str2);
                                if (storageNS.LIZ) {
                                    C1802150wt8 c1802150wt8 = new C1802150wt8();
                                    c1802150wt8.LIZ.put("data", storageNS.LIZLLL);
                                    c1802150wt8.LIZ.put("dataType", storageNS.LJ);
                                    return buildOkResult(c1802150wt8.LIZ);
                                }
                                String str3 = c1802140wt7.LIZJ;
                                C1802150wt8 c1802150wt82 = new C1802150wt8();
                                c1802150wt82.LIZ.put("data", storageNS.LIZLLL);
                                c1802150wt82.LIZ.put("dataType", storageNS.LJ);
                                SandboxJsonObject sandboxJsonObject = c1802150wt82.LIZ;
                                ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(getApiName(), String.format("data not found, key == %s", str3), 21101, 1, "D");
                                builderCreateFail.responseData(sandboxJsonObject);
                                ApiCallbackData apiCallbackDataBuild = builderCreateFail.build();
                                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "{\n                buildD…e).build())\n            }");
                                return apiCallbackDataBuild;
                            }

                            {
                                super(iApiRuntime, apiInfoEntity129);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity129, "apiInfoEntity");
                    }
                };
            case 303279837:
                if (!apiName.equals("operateDxppTask")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity130 = C2300181Etx.e;
                return new AbstractC1809370x4m(iApiRuntime, apiInfoEntity130) { // from class: X.0x4s
                };
            case 343518847:
                if (!apiName.equals("operateInnerDownloadTask")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity131 = C2300181Etx.LLD;
                return new AbstractC2229251C6u(iApiRuntime, apiInfoEntity131) { // from class: X.1C6v
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity131) { // from class: X.1C6u
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C2229241C6t c2229241C6t = new C2229241C6t(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2229241C6t.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                CpDownloadService cpDownloadService = (CpDownloadService) this.LIZ.getService(CpDownloadService.class);
                                Integer num = c2229241C6t.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(num, "paramParser.downloadTaskId");
                                int iIntValue = num.intValue();
                                String str = c2229241C6t.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.operationType");
                                cpDownloadService.operateTask(iIntValue, str);
                                callbackOk();
                            }

                            {
                                super(iApiRuntime, apiInfoEntity131);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity131, "apiInfoEntity");
                    }
                };
            case 344806259:
                if (!apiName.equals("getSystemInfo")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity132 = C2300181Etx.LJJLJ;
                return new AbstractC2228021C2b(iApiRuntime, apiInfoEntity132) { // from class: X.1C2a
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        IBaseBundleVersionInfo versionInfo;
                        boolean z;
                        float currentPageRatio;
                        String externalVersionStr;
                        String updateVersionStr;
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        double d = 1000000;
                        double dNanoTime = System.nanoTime() / d;
                        HostInfoService hostInfoService = (HostInfoService) this.LIZ.getService(HostInfoService.class);
                        DeviceInfoService deviceInfoService = (DeviceInfoService) this.LIZ.getService(DeviceInfoService.class);
                        BaseBundleModel baseBundle = ((JsRuntimeService) this.LIZ.getService(JsRuntimeService.class)).getBaseBundle();
                        if (baseBundle != null) {
                            versionInfo = baseBundle.getBaseBundleModel().getVersionInfo();
                        } else {
                            versionInfo = null;
                        }
                        RegularHostAppInfo regularHostAppInfo = hostInfoService.getRegularHostAppInfo();
                        RegularDeviceInfo regularDeviceInfo = deviceInfoService.getRegularDeviceInfo();
                        RealtimeDeviceInfo realtimeDeviceInfo = deviceInfoService.getRealtimeDeviceInfo();
                        String officialSystem = regularDeviceInfo.getOfficialSystem();
                        RealtimeDeviceInfo.ScreenInfo screenInfo = realtimeDeviceInfo.getScreenInfo();
                        RealtimeDeviceInfo.DeviceScore deviceScore = realtimeDeviceInfo.getDeviceScore();
                        RealtimeDeviceInfo.ViewSafeArea safeArea = screenInfo.getSafeArea();
                        SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                        sandboxJsonObject.put("cpu", Double.valueOf(deviceScore.getCpu()));
                        sandboxJsonObject.put("gpu", Double.valueOf(deviceScore.getGpu()));
                        sandboxJsonObject.put("memory", Double.valueOf(deviceScore.getMemory()));
                        sandboxJsonObject.put("overall", Double.valueOf(deviceScore.getOverall()));
                        if (deviceScore.getCpu() == 0.0d) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            sandboxJsonObject.put("cpu", -1);
                        }
                        if (deviceScore.getGpu() == 0.0d) {
                            sandboxJsonObject.put("gpu", -1);
                        }
                        if (deviceScore.getMemory() == 0.0d) {
                            sandboxJsonObject.put("memory", -1);
                        }
                        if (deviceScore.getOverall() == 0.0d) {
                            sandboxJsonObject.put("overall", -1);
                        }
                        SandboxJsonObject sandboxJsonObject2 = new SandboxJsonObject();
                        sandboxJsonObject2.put("left", Integer.valueOf(safeArea.getLeft()));
                        sandboxJsonObject2.put("right", Integer.valueOf(safeArea.getRight()));
                        sandboxJsonObject2.put("top", Integer.valueOf(safeArea.getTop()));
                        sandboxJsonObject2.put("bottom", Integer.valueOf(safeArea.getBottom()));
                        sandboxJsonObject2.put("width", Integer.valueOf(safeArea.getWidth()));
                        sandboxJsonObject2.put("height", Integer.valueOf(safeArea.getHeight()));
                        JSONObject json = sandboxJsonObject2.toJson();
                        BdpAppContext bdpAppContext = this.LIZ;
                        if (bdpAppContext instanceof MiniAppContext) {
                            currentPageRatio = ((MiniAppViewService) bdpAppContext.getService(MiniAppViewService.class)).getCurrentPageRatio();
                        } else {
                            currentPageRatio = 0.0f;
                        }
                        SandboxJsonObject sandboxJsonObject3 = new SandboxJsonObject();
                        sandboxJsonObject3.put("receiveJSInvoke", Double.valueOf(dNanoTime));
                        sandboxJsonObject3.put("invokeCallback", Double.valueOf(System.nanoTime() / d));
                        C2228031C2c c2228031C2c = new C2228031C2c();
                        c2228031C2c.LIZ.put("system", officialSystem);
                        c2228031C2c.LIZ.put("platform", regularDeviceInfo.getOsName());
                        c2228031C2c.LIZ.put(Constants.PHONE_BRAND, regularDeviceInfo.getBrand());
                        c2228031C2c.LIZ.put("model", regularDeviceInfo.getModel());
                        c2228031C2c.LIZ.put("version", regularHostAppInfo.getOfficialAppVersion());
                        c2228031C2c.LIZ.put("appName", regularHostAppInfo.getAppName());
                        c2228031C2c.LIZ.put("nativeSDKVersion", MiniAppVersionHelper.INSTANCE.getMiniAppSdkVersion());
                        String str = "";
                        if (versionInfo == null || (externalVersionStr = versionInfo.getExternalVersionStr()) == null) {
                            externalVersionStr = "";
                        }
                        c2228031C2c.LIZ.put("SDKVersion", externalVersionStr);
                        if (versionInfo != null && (updateVersionStr = versionInfo.getUpdateVersionStr()) != null) {
                            str = updateVersionStr;
                        }
                        c2228031C2c.LIZ.put("SDKUpdateVersion", str);
                        c2228031C2c.LIZ.put("screenWidth", Integer.valueOf(screenInfo.getScreenWidth()));
                        c2228031C2c.LIZ.put("screenHeight", Integer.valueOf(screenInfo.getScreenHeight()));
                        c2228031C2c.LIZ.put("windowWidth", Integer.valueOf(screenInfo.getWindowWidth()));
                        c2228031C2c.LIZ.put("windowHeight", Integer.valueOf(screenInfo.getWindowHeight()));
                        c2228031C2c.LIZ.put("fullScreenWindowHeight", Integer.valueOf(screenInfo.getFullScreenWindowHeight()));
                        c2228031C2c.LIZ.put("orientation", DevicesUtil.getScreenOrientation(this.LIZ.getCurrentActivity()));
                        c2228031C2c.LIZ.put("statusBarHeight", Integer.valueOf(screenInfo.getStatusBarHeight()));
                        c2228031C2c.LIZ.put("safeArea", json);
                        c2228031C2c.LIZ.put("pixelRatio", Float.valueOf(screenInfo.getPixelRatio()));
                        c2228031C2c.LIZ.put("fontSizeSetting", Float.valueOf(screenInfo.getFontSizeSetting()));
                        c2228031C2c.LIZ.put("battery", Integer.valueOf(realtimeDeviceInfo.getBattery()));
                        c2228031C2c.LIZ.put("wifiSignal", Integer.valueOf(realtimeDeviceInfo.getWifiSignal()));
                        c2228031C2c.LIZ.put("language", realtimeDeviceInfo.getLanguage());
                        c2228031C2c.LIZ.put("lang", realtimeDeviceInfo.getLanguage());
                        c2228031C2c.LIZ.put("deviceScore", sandboxJsonObject.toJson());
                        c2228031C2c.LIZ.put("__timing", sandboxJsonObject3.toJson());
                        if (this.LIZ instanceof MiniAppContext) {
                            c2228031C2c.LIZ.put("screenRatio", Float.valueOf(currentPageRatio));
                        }
                        return buildOkResult(c2228031C2c.LIZ);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity132);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity132, "apiInfoEntity");
                    }
                };
            case 347617535:
                if (!apiName.equals("base64ToTempFilePath")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity133 = C2300181Etx.LLJJI;
                return new AbstractC2227281Bzf(iApiRuntime, apiInfoEntity133) { // from class: X.1Bzh
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity133) { // from class: X.1Bzf
                            public final BdpAppContext LIZ;

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C2227291Bzg c2227291Bzg = new C2227291Bzg(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2227291Bzg.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                final C2227301Bzh c2227301Bzh = (C2227301Bzh) this;
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                ImageService imageService = (ImageService) c2227301Bzh.LIZ.getService(ImageService.class);
                                String str = c2227291Bzg.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.base64Data");
                                String str2 = c2227291Bzg.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(str2, "paramParser.fileType");
                                imageService.base64ToTempFilePath(str, str2, new ImageService.ResultCallback<String>() { // from class: X.1Bzd
                                    /* JADX WARN: Type inference failed for: r0v3, types: [T, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData] */
                                    @Override // com.bytedance.bdp.appbase.service.protocol.media.ImageService.ResultCallback
                                    public final void onSucceed(String result) {
                                        Intrinsics.checkNotNullParameter(result, "result");
                                        Ref.ObjectRef<ApiCallbackData> objectRef2 = objectRef;
                                        C2227301Bzh c2227301Bzh2 = c2227301Bzh;
                                        C2227271Bze c2227271Bze = new C2227271Bze();
                                        c2227271Bze.LIZ.put("tempFilePath", result);
                                        objectRef2.element = c2227301Bzh2.buildOkResult(c2227271Bze.LIZ);
                                    }

                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // com.bytedance.bdp.appbase.service.protocol.media.ImageService.ResultCallback
                                    public final void onFailed(int i, String extraMsg) {
                                        T tBuild;
                                        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                                        Ref.ObjectRef<ApiCallbackData> objectRef2 = objectRef;
                                        if (i != 4) {
                                            if (i != 5) {
                                                if (i != 8) {
                                                    C2227301Bzh c2227301Bzh2 = c2227301Bzh;
                                                    StringBuilder sb = StringBuilderCache.get();
                                                    sb.append("cause: ");
                                                    sb.append(i);
                                                    sb.append(", errMsg: ");
                                                    sb.append(extraMsg);
                                                    tBuild = c2227301Bzh2.buildInternalError(StringBuilderCache.release(sb));
                                                } else {
                                                    tBuild = ApiCallbackData.Builder.createFail(getApiName(), "save temp file fail", 21101, 1, "F").build();
                                                }
                                            } else {
                                                tBuild = ApiCallbackData.Builder.createFail(getApiName(), "base64 data error", 21102, 2, "D").build();
                                            }
                                        } else {
                                            tBuild = ApiCallbackData.Builder.createFail(getApiName(), "decode image fail", 21300, 3, "D").build();
                                        }
                                        objectRef2.element = tBuild;
                                    }
                                });
                                T t2 = objectRef.element;
                                if (t2 == 0) {
                                    return AbsApiHandler.buildUnknownError$default(c2227301Bzh, "base64ToTempFilePath", null, 2, null);
                                }
                                Intrinsics.checkNotNull(t2);
                                return (ApiCallbackData) t2;
                            }

                            {
                                super(iApiRuntime, apiInfoEntity133);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity133, "apiInfoEntity");
                    }
                };
            case 347867983:
                if (apiName.equals("createRtcRoomContext")) {
                    return new CreateRtcRoomContextApiHandler(iApiRuntime, C2300181Etx.LIZLLL);
                }
                return null;
            case 361623584:
                if (!apiName.equals("hideTabBar")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity134 = C2300181Etx.LLLLLL;
                return new AbstractC2225201BwJ(iApiRuntime, apiInfoEntity134) { // from class: X.1BwM
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity134) { // from class: X.1BwJ
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C2225221BwL c2225221BwL = new C2225221BwL(apiInvokeInfo2);
                                final C2225231BwM c2225231BwM = (C2225231BwM) this;
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                TabBarService tabBarService = (TabBarService) c2225231BwM.LIZ.getService(TabBarService.class);
                                Boolean bool = c2225221BwL.LIZ;
                                Intrinsics.checkNotNullExpressionValue(bool, "paramParser.animation");
                                tabBarService.setTabBarVisibility(false, bool.booleanValue(), new ResultCallback() { // from class: X.1BwF
                                    @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
                                    public final void onSucceed() {
                                        callbackOk();
                                    }

                                    @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
                                    public final void onFailed(int i, String extraMsg) {
                                        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                                        if (i == 2) {
                                            if (Intrinsics.areEqual(extraMsg, "The current app does not contain a tabbar")) {
                                                C2225231BwM c2225231BwM2 = c2225231BwM;
                                                c2225231BwM2.callbackData(ApiCallbackData.Builder.createFail(c2225231BwM2.getApiName(), "The current app does not contain a tabbar", 21100, 1, "D").build());
                                                return;
                                            } else {
                                                callbackInternalError(extraMsg);
                                                return;
                                            }
                                        }
                                        callbackInternalError(extraMsg);
                                    }
                                });
                            }

                            {
                                super(iApiRuntime, apiInfoEntity134);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity134, "apiInfoEntity");
                    }
                };
            case 369860521:
                if (apiName.equals("removeFromFavorites")) {
                    return new RemoveFromFavoritesApiHandler(iApiRuntime, C2300181Etx.LLIZ);
                }
                return null;
            case 413795712:
                if (apiName.equals("createInnerUploadTask")) {
                    return new CreateUploadTaskApiHandler(iApiRuntime, C2300181Etx.LLFFF);
                }
                return null;
            case 419722080:
                if (!apiName.equals("getBatteryInfoSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity135 = C2300181Etx.LLZZZIL;
                return new AbstractC2228071C2g(iApiRuntime, apiInfoEntity135) { // from class: X.1C2f
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        C2228081C2h c2228081C2h = new C2228081C2h();
                        c2228081C2h.LIZ.put("level", String.valueOf(((DeviceInfoService) this.LIZ.getService(DeviceInfoService.class)).getRealtimeDeviceInfo().getBattery()));
                        return buildOkResult(c2228081C2h.LIZ);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity135);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity135, "apiInfoEntity");
                    }
                };
            case 455154069:
                if (!apiName.equals("reportTimeline")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity136 = C2300181Etx.LJJJJZI;
                return new AbstractC482190Ioo(iApiRuntime, apiInfoEntity136) { // from class: X.0Ioq
                };
            case 470626362:
                if (!apiName.equals("base64ToTempFilePathSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity137 = C2300181Etx.LLJJIII;
                return new AbstractC2227281Bzf(iApiRuntime, apiInfoEntity137) { // from class: X.1Bzh
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity137) { // from class: X.1Bzf
                            public final BdpAppContext LIZ;

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C2227291Bzg c2227291Bzg = new C2227291Bzg(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2227291Bzg.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                final C2227301Bzh c2227301Bzh = (C2227301Bzh) this;
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                final Ref.ObjectRef<ApiCallbackData> objectRef = new Ref.ObjectRef();
                                ImageService imageService = (ImageService) c2227301Bzh.LIZ.getService(ImageService.class);
                                String str = c2227291Bzg.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.base64Data");
                                String str2 = c2227291Bzg.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(str2, "paramParser.fileType");
                                imageService.base64ToTempFilePath(str, str2, new ImageService.ResultCallback<String>() { // from class: X.1Bzd
                                    /* JADX WARN: Type inference failed for: r0v3, types: [T, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData] */
                                    @Override // com.bytedance.bdp.appbase.service.protocol.media.ImageService.ResultCallback
                                    public final void onSucceed(String result) {
                                        Intrinsics.checkNotNullParameter(result, "result");
                                        Ref.ObjectRef<ApiCallbackData> objectRef2 = objectRef;
                                        C2227301Bzh c2227301Bzh2 = c2227301Bzh;
                                        C2227271Bze c2227271Bze = new C2227271Bze();
                                        c2227271Bze.LIZ.put("tempFilePath", result);
                                        objectRef2.element = c2227301Bzh2.buildOkResult(c2227271Bze.LIZ);
                                    }

                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // com.bytedance.bdp.appbase.service.protocol.media.ImageService.ResultCallback
                                    public final void onFailed(int i, String extraMsg) {
                                        T tBuild;
                                        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                                        Ref.ObjectRef<ApiCallbackData> objectRef2 = objectRef;
                                        if (i != 4) {
                                            if (i != 5) {
                                                if (i != 8) {
                                                    C2227301Bzh c2227301Bzh2 = c2227301Bzh;
                                                    StringBuilder sb = StringBuilderCache.get();
                                                    sb.append("cause: ");
                                                    sb.append(i);
                                                    sb.append(", errMsg: ");
                                                    sb.append(extraMsg);
                                                    tBuild = c2227301Bzh2.buildInternalError(StringBuilderCache.release(sb));
                                                } else {
                                                    tBuild = ApiCallbackData.Builder.createFail(getApiName(), "save temp file fail", 21101, 1, "F").build();
                                                }
                                            } else {
                                                tBuild = ApiCallbackData.Builder.createFail(getApiName(), "base64 data error", 21102, 2, "D").build();
                                            }
                                        } else {
                                            tBuild = ApiCallbackData.Builder.createFail(getApiName(), "decode image fail", 21300, 3, "D").build();
                                        }
                                        objectRef2.element = tBuild;
                                    }
                                });
                                T t2 = objectRef.element;
                                if (t2 == 0) {
                                    return AbsApiHandler.buildUnknownError$default(c2227301Bzh, "base64ToTempFilePath", null, 2, null);
                                }
                                Intrinsics.checkNotNull(t2);
                                return (ApiCallbackData) t2;
                            }

                            {
                                super(iApiRuntime, apiInfoEntity137);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity137, "apiInfoEntity");
                    }
                };
            case 485213755:
                if (apiName.equals("pauseOtherPlayer")) {
                    return new PauseOtherPlayerApiHandler(iApiRuntime, C2300181Etx.LJIJ);
                }
                return null;
            case 497334710:
                if (apiName.equals("getPageTextAndImage")) {
                    return new GetPageTextAndImageApiHandler(iApiRuntime, C2300181Etx.LJIILIIL);
                }
                return null;
            case 512616247:
                if (!apiName.equals("reportPoints")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity138 = C2300181Etx.LJLJJLL;
                return new AbstractC1800470wqQ(iApiRuntime, apiInfoEntity138) { // from class: X.0wqS
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity138) { // from class: X.0wqQ
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C1800480wqR c1800480wqR = new C1800480wqR(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1800480wqR.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                BdpAppContext bdpAppContext = this.LIZ;
                                String str = c1800480wqR.LIZIZ;
                                JSONArray jSONArray = c1800480wqR.LIZJ;
                                if (DebugUtil.DEBUG) {
                                    BdpAppContextLogger log = bdpAppContext.getLog();
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("#reportPoints triggerEvent=");
                                    sb.append(str);
                                    sb.append(" dataLen=");
                                    sb.append(jSONArray.length());
                                    sb.append(" dataSize=");
                                    sb.append(IOUtils.fileSize(jSONArray.toString().length()));
                                    log.i("ReportPointsUtils", StringBuilderCache.release(sb));
                                }
                                LinkedList linkedList = new LinkedList();
                                for (int i = 0; i < jSONArray.length(); i++) {
                                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                                    if (jSONObjectOptJSONObject != null) {
                                        String strOptString = jSONObjectOptJSONObject.optString("name");
                                        if (TextUtils.isEmpty(strOptString)) {
                                            BdpAppContextLogger log2 = bdpAppContext.getLog();
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("#reportPoints ('name' empty) point=");
                                            sb2.append(jSONObjectOptJSONObject);
                                            log2.e("ReportPointsUtils", StringBuilderCache.release(sb2));
                                        } else {
                                            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("consumers");
                                            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                                                jSONArrayOptJSONArray = new JSONArray();
                                                jSONArrayOptJSONArray.put("tea");
                                            }
                                            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("params");
                                            if (jSONObjectOptJSONObject2 == null) {
                                                BdpAppContextLogger log3 = bdpAppContext.getLog();
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append("#reportPoints ('params' empty) point=");
                                                sb3.append(jSONObjectOptJSONObject);
                                                log3.i("ReportPointsUtils", StringBuilderCache.release(sb3));
                                                jSONObjectOptJSONObject2 = new JSONObject();
                                            }
                                            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                                                String strOptString2 = jSONArrayOptJSONArray.optString(i2);
                                                if ("tea".equals(strOptString2)) {
                                                    linkedList.add(Pair.create(strOptString, jSONObjectOptJSONObject2));
                                                } else if ("alog".equals(strOptString2)) {
                                                    BdpAppContextLogger log4 = bdpAppContext.getLog();
                                                    StringBuilder sb4 = StringBuilderCache.get();
                                                    sb4.append("#reportPoints (alog) name=");
                                                    sb4.append(strOptString);
                                                    sb4.append(" params=");
                                                    sb4.append(jSONObjectOptJSONObject2);
                                                    log4.i("ReportPointsUtils", StringBuilderCache.release(sb4));
                                                } else if (DebugUtil.DEBUG) {
                                                    BdpAppContextLogger log5 = bdpAppContext.getLog();
                                                    StringBuilder sb5 = StringBuilderCache.get();
                                                    sb5.append("#reportPoints (unknown type: ");
                                                    sb5.append(strOptString2);
                                                    sb5.append(") name=");
                                                    sb5.append(strOptString);
                                                    sb5.append(" params=");
                                                    sb5.append(jSONObjectOptJSONObject2);
                                                    log5.e("ReportPointsUtils", StringBuilderCache.release(sb5));
                                                }
                                            }
                                        }
                                    }
                                }
                                ((EventReportService) bdpAppContext.getService(EventReportService.class)).batchReportEvent(linkedList);
                                callbackOk();
                            }

                            {
                                super(iApiRuntime, apiInfoEntity138);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity138, "apiInfoEntity");
                    }
                };
            case 515291104:
                if (!apiName.equals("getPluginStorageInfo")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity139 = C2300181Etx.M0;
                return new AbstractC1802530wtk(iApiRuntime, apiInfoEntity139) { // from class: X.0wtq
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity139) { // from class: X.0wtk
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C1802550wtm c1802550wtm = new C1802550wtm(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1802550wtm.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                StorageService storageService = (StorageService) this.LIZ.getService(StorageService.class);
                                StorageService.StorageType storageType = StorageService.StorageType.Plugin;
                                String str = c1802550wtm.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.pluginId");
                                C1802520wtj storageInfoNS = storageService.getStorageInfoNS(storageType, str);
                                long j = storageInfoNS.LIZLLL;
                                long j2 = storageInfoNS.LJ;
                                JSONArray jSONArray = storageInfoNS.LJFF;
                                C1802580wtp c1802580wtp = new C1802580wtp();
                                c1802580wtp.LIZ.put("currentSize", Long.valueOf(j));
                                c1802580wtp.LIZ.put("limitSize", Long.valueOf(j2));
                                c1802580wtp.LIZ.put("keys", jSONArray);
                                SandboxJsonObject sandboxJsonObject = c1802580wtp.LIZ;
                                Intrinsics.checkNotNullExpressionValue(sandboxJsonObject, "create().currentSize(cur…tSize).keys(keys).build()");
                                return buildOkResult(sandboxJsonObject);
                            }

                            {
                                super(iApiRuntime, apiInfoEntity139);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity139, "apiInfoEntity");
                    }
                };
            case 515599821:
                if (!apiName.equals("getPluginStorageSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity140 = C2300181Etx.L0;
                return new AbstractC1802130wt6(iApiRuntime, apiInfoEntity140) { // from class: X.0wt9
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity140) { // from class: X.0wt6
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C1802140wt7 c1802140wt7 = new C1802140wt7(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1802140wt7.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                StorageService storageService = (StorageService) this.LIZ.getService(StorageService.class);
                                StorageService.StorageType storageType = StorageService.StorageType.Plugin;
                                String str = c1802140wt7.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.pluginId");
                                String str2 = c1802140wt7.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(str2, "paramParser.key");
                                C1802120wt5 storageNS = storageService.getStorageNS(storageType, str, str2);
                                if (storageNS.LIZ) {
                                    C1802150wt8 c1802150wt8 = new C1802150wt8();
                                    c1802150wt8.LIZ.put("data", storageNS.LIZLLL);
                                    c1802150wt8.LIZ.put("dataType", storageNS.LJ);
                                    return buildOkResult(c1802150wt8.LIZ);
                                }
                                String str3 = c1802140wt7.LIZJ;
                                C1802150wt8 c1802150wt82 = new C1802150wt8();
                                c1802150wt82.LIZ.put("data", storageNS.LIZLLL);
                                c1802150wt82.LIZ.put("dataType", storageNS.LJ);
                                SandboxJsonObject sandboxJsonObject = c1802150wt82.LIZ;
                                ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(getApiName(), String.format("data not found, key == %s", str3), 21101, 1, "D");
                                builderCreateFail.responseData(sandboxJsonObject);
                                ApiCallbackData apiCallbackDataBuild = builderCreateFail.build();
                                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "{\n                buildD…e).build())\n            }");
                                return apiCallbackDataBuild;
                            }

                            {
                                super(iApiRuntime, apiInfoEntity140);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity140, "apiInfoEntity");
                    }
                };
            case 535714639:
                if (!apiName.equals("prefetchImages")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity141 = C2300181Etx.LLJILJILJ;
                return new AbstractC1793320wet(iApiRuntime, apiInfoEntity141) { // from class: X.0wev
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity141) { // from class: X.0wet
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C1793330weu c1793330weu = new C1793330weu(apiInvokeInfo2);
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                JSONArray jSONArray = c1793330weu.LIZ;
                                if (jSONArray == null) {
                                    callbackData(ApiCallbackData.Builder.createFail(getApiName(), "argument images is null.", 20000, 99, "D").build());
                                    return;
                                }
                                int length = jSONArray.length();
                                for (int i = 0; i < length; i++) {
                                    String strOptString = jSONArray.optString(i);
                                    if (strOptString != null && strOptString.length() != 0) {
                                        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).prefetchImage(this.LIZ.getApplicationContext(), new BdpLoadImageOptions(strOptString));
                                    }
                                }
                                callbackOk();
                            }

                            {
                                super(iApiRuntime, apiInfoEntity141);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity141, "apiInfoEntity");
                    }
                };
            case 539375333:
                if (!apiName.equals("setMenuButtonVisibility")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity142 = C2300181Etx.LLLILZLLLI;
                return new AbstractC2230301CAv(iApiRuntime, apiInfoEntity142) { // from class: X.1CAx
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity142);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity142, "apiInfoEntity");
                    }
                };
            case 571189794:
                if (!apiName.equals("operateInnerRequestTask")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity143 = C2300181Etx.LJZ;
                return new AbstractC2228271C3a(iApiRuntime, apiInfoEntity143) { // from class: X.1C3b
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity143) { // from class: X.1C3a
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C1C3Z c1c3z = new C1C3Z(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1c3z.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                CpRequestService cpRequestService = (CpRequestService) this.LIZ.getService(CpRequestService.class);
                                Integer num = c1c3z.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(num, "paramParser.requestTaskId");
                                int iIntValue = num.intValue();
                                String str = c1c3z.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.operationType");
                                cpRequestService.operateRequest(iIntValue, str);
                                callbackOk();
                            }

                            {
                                super(iApiRuntime, apiInfoEntity143);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity143, "apiInfoEntity");
                    }
                };
            case 604521626:
                if (!apiName.equals("innerParseDecryptData")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity144 = C2300181Etx.I;
                return new AbstractC2223531Btc(iApiRuntime, apiInfoEntity144) { // from class: X.1Bte
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsSyncApiHandler(iApiRuntime, apiInfoEntity144) { // from class: X.1Btc
                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                JSONObject jSONObject;
                                C2223521Btb c2223521Btb = new C2223521Btb(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2223521Btb.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                String strAESDecrypt = SafetyUtil.AESDecrypt(c2223521Btb.LIZJ, c2223521Btb.LIZLLL, c2223521Btb.LIZIZ);
                                if (strAESDecrypt != null) {
                                    try {
                                        jSONObject = new JSONObject(strAESDecrypt);
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.bd.cp.im.ha.inn3.enc2.inn32", "hapi", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                } else {
                                    jSONObject = new JSONObject();
                                }
                                C2223541Btd c2223541Btd = new C2223541Btd();
                                c2223541Btd.LIZ.put("data", jSONObject);
                                return buildOkResult(c2223541Btd.LIZ);
                            }

                            {
                                super(iApiRuntime, apiInfoEntity144);
                                iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity144, "apiInfoEntity");
                    }
                };
            case 604558584:
                if (apiName.equals("stopCameraRecord")) {
                    return new StopCameraRecordApiHandler(iApiRuntime, C2300181Etx.LJJIZ);
                }
                return null;
            case 638061061:
                if (!apiName.equals("addHostEventListener")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity145 = C2300181Etx.l;
                return new AbstractC1807540x1p(iApiRuntime, apiInfoEntity145) { // from class: X.0x1r
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity145) { // from class: X.0x1p
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C1807550x1q c1807550x1q = new C1807550x1q(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1807550x1q.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                C1807560x1r c1807560x1r = (C1807560x1r) this;
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                try {
                                    HostMethodCtxService hostMethodCtxService = (HostMethodCtxService) c1807560x1r.LIZ.getService(HostMethodCtxService.class);
                                    if (!Intrinsics.areEqual(c1807550x1q.LIZJ, "dynamicPlugin") && !Intrinsics.areEqual(c1807550x1q.LIZJ, "tmar")) {
                                        String str = c1807550x1q.LIZIZ;
                                        Intrinsics.checkNotNullExpressionValue(str, "paramParser.eventName");
                                        if (!hostMethodCtxService.canMonitorHostEvent(str)) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("Other call unauthorized: ");
                                            sb.append(c1807550x1q.LIZLLL);
                                            sb.append(", event: ");
                                            sb.append(c1807550x1q.LIZIZ);
                                            BdpLogger.e("AddHostEventListenerApiHandler", StringBuilderCache.release(sb));
                                            IApiRuntimeBase apiRuntime = apiInvokeInfo2.getApiRuntime();
                                            ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
                                            IApiRuntimeBase currentApiRuntime = c1807560x1r.getCurrentApiRuntime();
                                            String str2 = c1807550x1q.LIZIZ;
                                            Intrinsics.checkNotNullExpressionValue(str2, "paramParser.eventName");
                                            SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                                            sandboxJsonObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "unauthorized event");
                                            apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, str2, new BdpCpApiInvokeParam(sandboxJsonObject)).build());
                                            return;
                                        }
                                        if (DebugUtil.DEBUGLOG) {
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("Other call: ");
                                            sb2.append(c1807550x1q.LIZLLL);
                                            sb2.append(", event: ");
                                            sb2.append(c1807550x1q.LIZIZ);
                                            BdpLogger.d("AddHostEventListenerApiHandler", StringBuilderCache.release(sb2));
                                        }
                                    } else if (DebugUtil.DEBUGLOG) {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("Call from ");
                                        sb3.append(c1807550x1q.LIZJ);
                                        sb3.append(": ");
                                        sb3.append(c1807550x1q.LIZLLL);
                                        sb3.append(", event: ");
                                        sb3.append(c1807550x1q.LIZIZ);
                                        BdpLogger.d("AddHostEventListenerApiHandler", StringBuilderCache.release(sb3));
                                    }
                                    String str3 = c1807550x1q.LIZIZ;
                                    Intrinsics.checkNotNullExpressionValue(str3, "paramParser.eventName");
                                    if (str3.length() == 0) {
                                        IApiRuntimeBase apiRuntime2 = apiInvokeInfo2.getApiRuntime();
                                        ApiInvokeInfo.Builder.Companion companion2 = ApiInvokeInfo.Builder.Companion;
                                        IApiRuntimeBase currentApiRuntime2 = c1807560x1r.getCurrentApiRuntime();
                                        String str4 = c1807550x1q.LIZIZ;
                                        Intrinsics.checkNotNullExpressionValue(str4, "paramParser.eventName");
                                        SandboxJsonObject sandboxJsonObject2 = new SandboxJsonObject();
                                        sandboxJsonObject2.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "empty event");
                                        apiRuntime2.handleApiInvoke(companion2.create(currentApiRuntime2, str4, new BdpCpApiInvokeParam(sandboxJsonObject2)).build());
                                        return;
                                    }
                                    String str5 = c1807550x1q.LIZIZ;
                                    Intrinsics.checkNotNullExpressionValue(str5, "paramParser.eventName");
                                    IHostEventCallback hostEventCallback = hostMethodCtxService.getHostEventCallback(str5);
                                    if (hostEventCallback == null) {
                                        hostEventCallback = new IHostEventCallback(c1807560x1r, c1807550x1q, c1807550x1q.LIZIZ) { // from class: X.0x1o
                                            public final /* synthetic */ C1807560x1r LIZIZ;
                                            public final /* synthetic */ C1807550x1q LIZJ;

                                            @Override // com.bytedance.bdp.appbase.service.protocol.host.method.IHostEventCallback
                                            public void onEventCallback(JSONObject jSONObject) {
                                                IApiRuntimeBase apiRuntime3 = this.LIZ.getApiRuntime();
                                                ApiInvokeInfo.Builder.Companion companion3 = ApiInvokeInfo.Builder.Companion;
                                                IApiRuntimeBase currentApiRuntime3 = getCurrentApiRuntime();
                                                String str6 = this.LIZJ.LIZIZ;
                                                Intrinsics.checkNotNullExpressionValue(str6, "paramParser.eventName");
                                                apiRuntime3.handleApiInvoke(companion3.create(currentApiRuntime3, str6, new BdpCpApiInvokeParam(new SandboxJsonObject(jSONObject))).build());
                                            }

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(eventName);
                                                Intrinsics.checkNotNullExpressionValue(eventName, "eventName");
                                            }
                                        };
                                    }
                                    hostMethodCtxService.addHostEventListener(hostEventCallback);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.bd.cp.im.ha.hos.met.add27", "hapi", "java/lang/Exception", ProfileManager.VERSION);
                                    IApiRuntimeBase apiRuntime3 = apiInvokeInfo2.getApiRuntime();
                                    ApiInvokeInfo.Builder.Companion companion3 = ApiInvokeInfo.Builder.Companion;
                                    IApiRuntimeBase currentApiRuntime3 = c1807560x1r.getCurrentApiRuntime();
                                    String str6 = c1807550x1q.LIZIZ;
                                    Intrinsics.checkNotNullExpressionValue(str6, "paramParser.eventName");
                                    SandboxJsonObject sandboxJsonObject3 = new SandboxJsonObject();
                                    sandboxJsonObject3.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, e.toString());
                                    apiRuntime3.handleApiInvoke(companion3.create(currentApiRuntime3, str6, new BdpCpApiInvokeParam(sandboxJsonObject3)).build());
                                }
                            }

                            {
                                super(iApiRuntime, apiInfoEntity145);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity145, "apiInfoEntity");
                    }
                };
            case 666248703:
                if (apiName.equals("showLivePreview")) {
                    return new ShowLivePreviewApiHandler(iApiRuntime, C2300181Etx.LJJIIZI);
                }
                return null;
            case 675854625:
                if (!apiName.equals("truncateSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity146 = C2300181Etx.C0;
                return new AbstractC2223911BuE(iApiRuntime, apiInfoEntity146) { // from class: X.1BuF
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity146) { // from class: X.1BuE
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                ApiCallbackData apiCallbackDataBuildInternalError;
                                C2223561Btf c2223561Btf = new C2223561Btf(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2223561Btf.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                String str = c2223561Btf.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.filePath");
                                FileService fileService = (FileService) this.LIZ.getService(FileService.class);
                                Long l = c2223561Btf.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(l, "paramParser.length");
                                BaseResult baseResultTruncate = fileService.truncate(new TruncateEntity$Request(str, l.longValue()));
                                int i = C2224021BuP.LIZ[baseResultTruncate.type.ordinal()];
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            if (i != 4) {
                                                if (i != 5) {
                                                    Throwable throwable = baseResultTruncate.getThrowable();
                                                    if (throwable == null || (apiCallbackDataBuildInternalError = buildInternalError(StackUtil.getStackInfoFromThrowable(throwable, 1, 5))) == null) {
                                                        return buildInternalError("operation fail");
                                                    }
                                                    return apiCallbackDataBuildInternalError;
                                                }
                                                ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), String.format("operation not permitted, %s%s", getApiName(), C400180Ffp.LIZ(c2223561Btf.LIZIZ)), 21104, 4, "D").build();
                                                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "{\n                buildI….filePath))\n            }");
                                                return apiCallbackDataBuild;
                                            }
                                            ApiCallbackData apiCallbackDataBuild2 = ApiCallbackData.Builder.createFail(getApiName(), "user dir saved file size limit exceeded", 21103, 3, "D").build();
                                            Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild2, "{\n                buildOverSize()\n            }");
                                            return apiCallbackDataBuild2;
                                        }
                                        ApiCallbackData apiCallbackDataBuild3 = ApiCallbackData.Builder.createFail(getApiName(), String.format("no such file or directory, %s%s", getApiName(), C400180Ffp.LIZ(str)), 21102, 2, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild3, "{\n                buildN…(filePath))\n            }");
                                        return apiCallbackDataBuild3;
                                    }
                                    ApiCallbackData apiCallbackDataBuild4 = ApiCallbackData.Builder.createFail(getApiName(), String.format("permission denied, %s%s", getApiName(), C400180Ffp.LIZ(str)), 21101, 1, "D").build();
                                    Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild4, "{\n                buildW…(filePath))\n            }");
                                    return apiCallbackDataBuild4;
                                }
                                return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                            }

                            {
                                super(iApiRuntime, apiInfoEntity146);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity146, "apiInfoEntity");
                    }
                };
            case 678360701:
                if (!apiName.equals("setStreamAudioState")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity147 = C2300181Etx.LLJL;
                return new AbstractC1794930whU(iApiRuntime, apiInfoEntity147) { // from class: X.0whW
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity147) { // from class: X.0whU
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                new Object(apiInvokeInfo2) { // from class: X.0whT
                                    {
                                        apiInvokeInfo2.getApiName();
                                        boolean z = apiInvokeInfo2.getParam("audioId", Integer.class) instanceof Integer;
                                        boolean z2 = apiInvokeInfo2.getParam("numOfChannels", Double.class) instanceof Double;
                                        boolean z3 = apiInvokeInfo2.getParam("sampleBit", Double.class) instanceof Double;
                                        boolean z4 = apiInvokeInfo2.getParam("sampleRate", Double.class) instanceof Double;
                                        boolean z5 = apiInvokeInfo2.getParam("autoplay", Boolean.class) instanceof Boolean;
                                        boolean z6 = apiInvokeInfo2.getParam("obeyMuteSwitch", Boolean.class) instanceof Boolean;
                                        boolean z7 = apiInvokeInfo2.getParam("volume", Double.class) instanceof Double;
                                        boolean z8 = apiInvokeInfo2.getParam("playbackRate", Double.class) instanceof Double;
                                    }
                                };
                                final C1794950whW c1794950whW = (C1794950whW) this;
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                ((StreamAudioService) c1794950whW.LIZ.getService(StreamAudioService.class)).setAudioState(apiInvokeInfo2.getJsonParams(), new InterfaceC1795250wi0() { // from class: X.0whV
                                    @Override // X.InterfaceC1795250wi0
                                    public final void onSucceed() {
                                        callbackOk();
                                    }

                                    @Override // X.InterfaceC1795250wi0
                                    public final void onFailed(int i, String extraMsg) {
                                        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                                        if (i != 2) {
                                            if (i != 4) {
                                                callbackInternalError(extraMsg);
                                                return;
                                            } else {
                                                C1794950whW c1794950whW2 = c1794950whW;
                                                c1794950whW2.callbackData(ApiCallbackData.Builder.createFail(c1794950whW2.getApiName(), "audio focus request fail", 21103, 4, "U").build());
                                                return;
                                            }
                                        }
                                        C1794950whW c1794950whW3 = c1794950whW;
                                        c1794950whW3.callbackData(ApiCallbackData.Builder.createFail(c1794950whW3.getApiName(), "audio not exist", 21102, 2, "D").build());
                                    }
                                });
                            }

                            {
                                super(iApiRuntime, apiInfoEntity147);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity147, "apiInfoEntity");
                    }
                };
            case 678509115:
                if (apiName.equals("operatePreloadVideoTask")) {
                    return new OperatePreloadVideoTaskApiHandler(iApiRuntime, C2300181Etx.LLLF);
                }
                return null;
            case 695408380:
                if (apiName.equals("getRenderEnvSync")) {
                    return new GetRenderEnvSyncApiHandler(iApiRuntime, C2300181Etx.LJJJJ);
                }
                return null;
            case 700222217:
                if (apiName.equals("exceptionalLineUp")) {
                    return new ExceptionalLineUpApiHandler(iApiRuntime, C2300181Etx.LJIILL);
                }
                return null;
            case 700257079:
                if (!apiName.equals("setJoinGroupButtonVisibility")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity148 = C2300181Etx.LLLLLLZ;
                return new C1CCX(iApiRuntime, apiInfoEntity148) { // from class: X.1CCZ
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity148) { // from class: X.1CCX
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C1CCY c1ccy = new C1CCY(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1ccy.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                TitleBarService titleBarService = (TitleBarService) this.LIZ.getService(TitleBarService.class);
                                String str = c1ccy.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.type");
                                Boolean bool = c1ccy.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(bool, "paramParser.visible");
                                titleBarService.setJoinGroupButtonVisibility(str, bool.booleanValue());
                                callbackOk();
                            }

                            {
                                super(iApiRuntime, apiInfoEntity148);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity148, "apiInfoEntity");
                    }
                };
            case 717095000:
                if (apiName.equals("operateVideoContext")) {
                    return new OperateVideoContextApiHandler(iApiRuntime, C2300181Etx.LJIL);
                }
                return null;
            case 737050313:
                if (!apiName.equals("getWifiList")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity149 = C2300181Etx.LLLIILIL;
                return new AbstractC1798560wnL(iApiRuntime, apiInfoEntity149) { // from class: X.0wnK
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        DeviceServiceCn deviceServiceCn = (DeviceServiceCn) this.LIZ.getService(DeviceServiceCn.class);
                        INetworkManagerCn networkManagerCn = deviceServiceCn.getNetworkManagerCn();
                        if (!networkManagerCn.isWifiEnable()) {
                            callbackData(ApiCallbackData.Builder.createFail(getApiName(), "wifi not turned on", 21300, 1, "U").build());
                            return;
                        }
                        if (!deviceServiceCn.getLocationManager().isGpsProviderEnable()) {
                            callbackData(ApiCallbackData.Builder.createFail(getApiName(), "gps not turned on", 21301, 2, "U").build());
                            return;
                        }
                        ExtendDataFetchResult<PermissionFilterResult, AuthorizeError> extendDataFetchResultFilterRequestPermission = ((AuthorizationService) this.LIZ.getService(AuthorizationService.class)).getAuthorizeManager().filterRequestPermission(new AppPermissionRequest(CollectionsKt__CollectionsJVMKt.listOf(MiniAppPermissions.LOCATION), null));
                        if (extendDataFetchResultFilterRequestPermission.isAuthDenyError()) {
                            callbackAuthDeny();
                            return;
                        }
                        if (extendDataFetchResultFilterRequestPermission.isPrivacyScopeBeyondError()) {
                            callbackPrivacyScopeBeyond();
                            return;
                        }
                        if (extendDataFetchResultFilterRequestPermission.isCustomerBizError()) {
                            callbackAuthDeny();
                            return;
                        }
                        if (extendDataFetchResultFilterRequestPermission.isSuccess()) {
                            PermissionFilterResult data = extendDataFetchResultFilterRequestPermission.getData();
                            Intrinsics.checkNotNull(data);
                            PermissionFilterResult permissionFilterResult = data;
                            if (!permissionFilterResult.needAuthAppPermissions.isEmpty()) {
                                callbackAuthDeny();
                                return;
                            } else if (!permissionFilterResult.needAuthSystemPermissions.isEmpty()) {
                                callbackData(ApiCallbackData.Builder.createFail(getApiName(), "have no location auth", 21303, 3, "U").build());
                                return;
                            }
                        }
                        if (networkManagerCn.triggerWifiScan()) {
                            callbackOk();
                        } else {
                            callbackData(ApiCallbackData.Builder.createFail(getApiName(), "invoke is too frequent", 21302, 86, "D").build());
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity149);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity149, "apiInfoEntity");
                    }
                };
            case 756805781:
                if (!apiName.equals("saveVideoToPhotosAlbum")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity150 = C2300181Etx.LLJZIJLIL;
                return new AbstractC1798920wnv(iApiRuntime, apiInfoEntity150) { // from class: X.0wnx
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity150) { // from class: X.0wnv
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(final ApiInvokeInfo apiInvokeInfo2) {
                                final C1798930wnw c1798930wnw = new C1798930wnw(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1798930wnw.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                final C1798940wnx c1798940wnx = (C1798940wnx) this;
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                String str = c1798930wnw.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.filePath");
                                if (C0JVT.LIZ(str)) {
                                    c1798940wnx.callbackData(AbsApiHandler.Companion.buildParamInvalid(c1798940wnx.getApiName(), "filePath"));
                                    return;
                                }
                                VideoService videoService = (VideoService) c1798940wnx.LIZ.getService(VideoService.class);
                                String str2 = c1798930wnw.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str2, "paramParser.filePath");
                                videoService.saveVideoToAlbum(str2, new VideoService.ResultLessCallback() { // from class: X.0wnu
                                    @Override // com.bytedance.bdp.appbase.service.protocol.media.VideoService.ResultLessCallback
                                    public final void onSucceed() {
                                        callbackOk();
                                    }

                                    @Override // com.bytedance.bdp.appbase.service.protocol.media.VideoService.ResultLessCallback
                                    public final void onFailed(int i, String extraMsg, ResultType resultType) {
                                        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                                        if (resultType != null) {
                                            callbackData(CallbackDataHelper.buildCommonErrorResult(apiInvokeInfo2.getApiName(), BaseOperateResult.Companion.createSpecifyCommonError(resultType, null)));
                                        }
                                        if (i != 1) {
                                            if (i != 2) {
                                                if (i != 6) {
                                                    callbackUnknownError("saveVideoToAlbum");
                                                    return;
                                                } else {
                                                    C1798940wnx c1798940wnx2 = c1798940wnx;
                                                    c1798940wnx2.callbackData(ApiCallbackData.Builder.createFail(c1798940wnx2.getApiName(), "can't support this video format", 21102, 2, "D").build());
                                                    return;
                                                }
                                            }
                                            C1798940wnx c1798940wnx3 = c1798940wnx;
                                            c1798940wnx3.callbackData(ApiCallbackData.Builder.createFail(c1798940wnx3.getApiName(), String.format("permission denied, %s %s", "read", c1798930wnw.LIZIZ), 21103, 3, "D").build());
                                            return;
                                        }
                                        C1798940wnx c1798940wnx4 = c1798940wnx;
                                        c1798940wnx4.callbackData(ApiCallbackData.Builder.createFail(c1798940wnx4.getApiName(), String.format("no such file or directory %s", c1798930wnw.LIZIZ), 21101, 1, "D").build());
                                    }
                                });
                            }

                            {
                                super(iApiRuntime, apiInfoEntity150);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity150, "apiInfoEntity");
                    }
                };
            case 765002617:
                if (!apiName.equals("innerEncryptData")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity151 = C2300181Etx.H;
                return new AbstractC1804060wwD(iApiRuntime, apiInfoEntity151) { // from class: X.0wwG
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsSyncApiHandler(iApiRuntime, apiInfoEntity151) { // from class: X.0wwD
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
                                C1804070wwE c1804070wwE = new C1804070wwE(apiInvokeInfo2);
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                TTCode code = TTCodeHolder.getCode(this.LIZ.getApplicationContext());
                                String str = code.i;
                                String str2 = code.v;
                                String strAESEncrypt = SafetyUtil.AESEncrypt(str, str2, String.valueOf(c1804070wwE.LIZ));
                                C1804080wwF c1804080wwF = new C1804080wwF();
                                c1804080wwF.LIZ.put("ttcode", code.code);
                                c1804080wwF.LIZ.put("aesKey", str);
                                c1804080wwF.LIZ.put("aesIV", str2);
                                c1804080wwF.LIZ.put("encrypedData", strAESEncrypt);
                                return buildOkResult(c1804080wwF.LIZ);
                            }

                            {
                                super(iApiRuntime, apiInfoEntity151);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity151, "apiInfoEntity");
                    }
                };
            case 772222029:
                if (!apiName.equals("vibrateShort")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity152 = C2300181Etx.b;
                return new AbstractC1804270wwY(iApiRuntime, apiInfoEntity152) { // from class: X.0wwX
                    public final long LIZIZ;
                    public final long LIZJ;

                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        long j;
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        IVibrateManager vibrateManager = ((DeviceService) this.LIZ.getService(DeviceService.class)).getVibrateManager();
                        if (!vibrateManager.isVibratorEnable()) {
                            callbackData(ApiCallbackData.Builder.createFail(getApiName(), "vibrator disable", 21300, 1, "U").build());
                            return;
                        }
                        if (TextUtils.equals(getApiName(), "vibrateLong")) {
                            j = this.LIZIZ;
                        } else {
                            j = this.LIZJ;
                        }
                        vibrateManager.vibrate(j);
                        callbackOk();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity152);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity152, "apiInfoEntity");
                        this.LIZIZ = 400L;
                        this.LIZJ = 30L;
                    }
                };
            case 776100052:
                if (!apiName.equals("reportInternalAppLog")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity153 = C2300181Etx.LJLLILLLL;
                return new AbstractC477290Igu(iApiRuntime, apiInfoEntity153) { // from class: X.0Igw
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsSyncApiHandler(iApiRuntime, apiInfoEntity153) { // from class: X.0Igu
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                AppbrandSinglePage page;
                                String pagePath;
                                String pagePath2;
                                C477300Igv c477300Igv = new C477300Igv(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c477300Igv.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                if (c477300Igv.LIZIZ != null) {
                                    ArrayList arrayList = new ArrayList();
                                    if (TextUtils.equals(apiInvokeInfo2.getApiRuntime().getType(), "WEB_BRIDGE")) {
                                        WebViewManager.IRender render = ((WebViewManager) this.LIZ.getService(WebViewManager.class)).getRender(apiInvokeInfo2.getApiRuntime().getRuntimeId());
                                        if (render != null) {
                                            page = render.getPage();
                                        } else {
                                            page = null;
                                        }
                                        arrayList.add(TuplesKt.to("env", "webview"));
                                        if (page == null || (pagePath = page.getPagePath()) == null) {
                                            pagePath = "";
                                        }
                                        arrayList.add(TuplesKt.to(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, pagePath));
                                        arrayList.add(TuplesKt.to("wid", String.valueOf(apiInvokeInfo2.getApiRuntime().getRuntimeId())));
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append(" ======》 wid = ");
                                        sb.append(apiInvokeInfo2.getApiRuntime().getRuntimeId());
                                        sb.append(" path = ");
                                        if (page != null) {
                                            pagePath2 = page.getPagePath();
                                        } else {
                                            pagePath2 = null;
                                        }
                                        sb.append(pagePath2);
                                        sb.append(' ');
                                        StringBuilderCache.release(sb);
                                    }
                                    Iterator<Integer> it = RangesKt___RangesKt.until(0, c477300Igv.LIZIZ.length()).iterator();
                                    while (it.hasNext()) {
                                        try {
                                            JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(c477300Igv.LIZIZ, ((IntIterator) it).nextInt());
                                            String type = jSONObject.optString("level");
                                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("value");
                                            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("tags");
                                            RuntimeContextLogService runtimeContextLogService = (RuntimeContextLogService) this.LIZ.getService(RuntimeContextLogService.class);
                                            Intrinsics.checkNotNullExpressionValue(type, "type");
                                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                                            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "value.toString()");
                                            runtimeContextLogService.customLogs(arrayList, type, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, jSONObjectOptJSONObject2, false);
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.b.bd.cp.im.ha.ana1.rep69", "hapi", "java/lang/Exception", ProfileManager.VERSION);
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("reportInternalAppLog:");
                                            sb2.append(e);
                                            BdpLogger.e(StringBuilderCache.release(sb2), new Object[0]);
                                        }
                                    }
                                }
                                return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                            }

                            {
                                super(iApiRuntime, apiInfoEntity153);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity153, "apiInfoEntity");
                    }
                };
            case 778171891:
                if (apiName.equals("sentryReport")) {
                    return new SentryReportApiHandler(iApiRuntime, C2300181Etx.LJLJLLL);
                }
                return null;
            case 792287867:
                if (!apiName.equals("clearPluginStorage")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity154 = C2300181Etx.S0;
                return new AbstractC1802230wtG(iApiRuntime, apiInfoEntity154) { // from class: X.0wtI
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity154) { // from class: X.0wtG
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C1802240wtH c1802240wtH = new C1802240wtH(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1802240wtH.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                StorageService storageService = (StorageService) this.LIZ.getService(StorageService.class);
                                StorageService.StorageType storageType = StorageService.StorageType.Plugin;
                                String str = c1802240wtH.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.pluginId");
                                if (storageService.clearStorageNS(storageType, str).LIZ) {
                                    return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                                }
                                ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), "clear storage fail", 21101, 1, "F").build();
                                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "buildClearFail()");
                                return apiCallbackDataBuild;
                            }

                            {
                                super(iApiRuntime, apiInfoEntity154);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity154, "apiInfoEntity");
                    }
                };
            case 793671067:
                if (!apiName.equals("showTabBar")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity155 = C2300181Etx.LLLLLJLJLL;
                return new AbstractC2225191BwI(iApiRuntime, apiInfoEntity155) { // from class: X.1BwN
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity155) { // from class: X.1BwI
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C2225211BwK c2225211BwK = new C2225211BwK(apiInvokeInfo2);
                                final C2225241BwN c2225241BwN = (C2225241BwN) this;
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                TabBarService tabBarService = (TabBarService) c2225241BwN.LIZ.getService(TabBarService.class);
                                Boolean bool = c2225211BwK.LIZ;
                                Intrinsics.checkNotNullExpressionValue(bool, "paramParser.animation");
                                tabBarService.setTabBarVisibility(true, bool.booleanValue(), new ResultCallback() { // from class: X.1BwH
                                    @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
                                    public final void onSucceed() {
                                        callbackOk();
                                    }

                                    @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
                                    public final void onFailed(int i, String extraMsg) {
                                        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                                        if (i == 2) {
                                            if (Intrinsics.areEqual(extraMsg, "The current app does not contain a tabbar")) {
                                                C2225241BwN c2225241BwN2 = c2225241BwN;
                                                c2225241BwN2.callbackData(ApiCallbackData.Builder.createFail(c2225241BwN2.getApiName(), "The current app does not contain a tabbar", 21100, 1, "D").build());
                                                return;
                                            } else {
                                                callbackInternalError(extraMsg);
                                                return;
                                            }
                                        }
                                        callbackInternalError(extraMsg);
                                    }
                                });
                            }

                            {
                                super(iApiRuntime, apiInfoEntity155);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity155, "apiInfoEntity");
                    }
                };
            case 816037456:
                if (!apiName.equals("startCompass")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity156 = C2300181Etx.LLLII;
                return new AbstractC1800270wq6(iApiRuntime, apiInfoEntity156) { // from class: X.0wq4
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                    public final void handleApi(final ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        ISensorManager sensorManager = ((DeviceServiceCn) this.LIZ.getService(DeviceServiceCn.class)).getSensorManager();
                        if (TextUtils.equals(getApiName(), "startCompass")) {
                            if (sensorManager.registerCpApiCompassListener(new ISensorManager.CompassListener() { // from class: X.0wq5
                                @Override // com.bytedance.bdp.appbase.service.protocol.device.manager.ISensorManager.CompassListener
                                public final void onCompassDataChange(float f) {
                                    IApiRuntimeBase apiRuntime = apiInvokeInfo2.getApiRuntime();
                                    ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
                                    IApiRuntimeBase currentApiRuntime = getCurrentApiRuntime();
                                    C1800300wq9 c1800300wq9 = new C1800300wq9();
                                    c1800300wq9.LIZ.put("direction", Float.valueOf(f));
                                    apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, "onCompassChange", new BdpCpApiInvokeParam(c1800300wq9.LIZ)).build());
                                }
                            })) {
                                callbackOk();
                                return;
                            } else {
                                callbackData(ApiCallbackData.Builder.createFail(getApiName(), "sensor disable", 21300, 1, "U").build());
                                return;
                            }
                        }
                        sensorManager.unregisterCpApiCompassListener();
                        callbackOk();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity156);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity156, "apiInfoEntity");
                    }
                };
            case 816443851:
                if (apiName.equals("readNovelDataSync")) {
                    return new ReadNovelDataApiHandler(iApiRuntime, C2300181Etx.LJJJJJL);
                }
                return null;
            case 825979510:
                if (!apiName.equals("setAppBackgroundColor")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity157 = C2300181Etx.LLLLIILL;
                return new AbstractC1793350wew(iApiRuntime, apiInfoEntity157) { // from class: X.0wey
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity157) { // from class: X.0wew
                            public final BdpAppContext LIZ;

                            /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
                            /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void handleApi(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo r6) {
                                /*
                                    r5 = this;
                                    X.0wex r1 = new X.0wex
                                    r1.<init>(r6)
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r0 = r1.LIZ
                                    if (r0 == 0) goto Ld
                                    r5.callbackData(r0)
                                    return
                                Ld:
                                    java.lang.String r0 = "apiInvokeInfo"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                                    java.lang.String r0 = r1.LIZIZ     // Catch: java.lang.Throwable -> L41
                                    int r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)     // Catch: java.lang.Throwable -> L41
                                    com.bytedance.bdp.appbase.context.BdpAppContext r0 = r5.LIZ
                                    android.app.Activity r1 = r0.getCurrentActivity()
                                    if (r1 == 0) goto L3b
                                    boolean r0 = r1 instanceof com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity
                                    if (r0 == 0) goto L32
                                    com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity r1 = (com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity) r1
                                    if (r1 == 0) goto L32
                                    r1.setAppBackgroundColor(r2)
                                    r5.callbackOk()
                                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                    if (r0 != 0) goto L37
                                L32:
                                    java.lang.String r0 = "not find page"
                                    r5.callbackInternalError(r0)
                                L37:
                                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                    if (r0 != 0) goto L64
                                L3b:
                                    java.lang.String r0 = "page is not cp page"
                                    r5.callbackInternalError(r0)
                                    return
                                L41:
                                    r4 = move-exception
                                    java.lang.String r3 = "java/lang/Throwable"
                                    java.lang.String r2 = "1"
                                    java.lang.String r1 = "c.b.bd.cp.im.ha.ui.ap.SetAppBackgroundColorApiHandler"
                                    java.lang.String r0 = "hapi"
                                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                                    java.lang.String r4 = r5.getApiName()
                                    java.lang.String r3 = "backgroundColor should pass valid color String"
                                    r2 = 20000(0x4e20, float:2.8026E-41)
                                    r1 = 99
                                    java.lang.String r0 = "D"
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData$Builder r0 = com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData.Builder.createFail(r4, r3, r2, r1, r0)
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r0 = r0.build()
                                    r5.callbackData(r0)
                                L64:
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1793350wew.handleApi(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo):void");
                            }

                            {
                                super(iApiRuntime, apiInfoEntity157);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity157, "apiInfoEntity");
                    }
                };
            case 863183491:
                if (!apiName.equals("getPageStack")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity158 = C2300181Etx.LJLILLLLZI;
                return new AbstractC473030Ia2(iApiRuntime, apiInfoEntity158) { // from class: X.0Ia1
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) throws JSONException {
                        int iIntValue;
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        ArrayList<PageRouteParams> pageRouteParamsList = ((MiniAppViewService) this.LIZ.getService(MiniAppViewService.class)).getViewWindowRoot().getPageRouteParamsList();
                        JSONArray jSONArray = new JSONArray();
                        Iterator<PageRouteParams> it = pageRouteParamsList.iterator();
                        while (it.hasNext()) {
                            PageRouteParams next = it.next();
                            JSONObject jSONObject = new JSONObject();
                            JSONObject jSONObjectPut = jSONObject.put("route", next.getPath());
                            Integer renderViewId = next.getRenderViewId();
                            if (renderViewId != null) {
                                iIntValue = renderViewId.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            jSONObjectPut.put("webviewId", iIntValue).put("renderType", next.renderType.getTypeName()).put("query", next.getQuery());
                            jSONArray.put(jSONObject);
                        }
                        C473040Ia3 c473040Ia3 = new C473040Ia3();
                        c473040Ia3.LIZ.put("stack", jSONArray);
                        return buildOkResult(c473040Ia3.LIZ);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity158);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity158, "apiInfoEntity");
                    }
                };
            case 923738173:
                if (!apiName.equals("getBackgroundAudioContext")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity159 = C2300181Etx.LLJLILLLLZIIL;
                return new AbstractC1793980wfx(iApiRuntime, apiInfoEntity159) { // from class: X.0wfz
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity159) { // from class: X.0wfx
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C1793990wfy c1793990wfy = new C1793990wfy(apiInvokeInfo2);
                                final C1794000wfz c1794000wfz = (C1794000wfz) this;
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                ((BackgroundAudioService) c1794000wfz.LIZ.getService(BackgroundAudioService.class)).obtainManager(c1793990wfy.LIZ, new BackgroundAudioService.ResultCallback<Integer>() { // from class: X.0wfw
                                    @Override // com.bytedance.bdp.appbase.service.protocol.media.BackgroundAudioService.ResultCallback
                                    public final void onSucceed(Integer num) {
                                        num.intValue();
                                        callbackOk();
                                    }

                                    @Override // com.bytedance.bdp.appbase.service.protocol.media.BackgroundAudioService.ResultCallback
                                    public final void onFailed(int i, String extraMsg) {
                                        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                                        callbackInternalError(extraMsg);
                                    }
                                });
                            }

                            {
                                super(iApiRuntime, apiInfoEntity159);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity159, "apiInfoEntity");
                    }
                };
            case 960671466:
                if (apiName.equals("removeHTMLWebView")) {
                    return new RemoveWebViewApiHandler(iApiRuntime, C2300181Etx.LJJIIZ);
                }
                return null;
            case 990555704:
                if (!apiName.equals("reportReplayResult")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity160 = C2300181Etx.LLZILL;
                return new AbstractC2300671Euk(iApiRuntime, apiInfoEntity160) { // from class: X.1Eu2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsSyncApiHandler(iApiRuntime, apiInfoEntity160) { // from class: X.1Euk
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) throws JSONException {
                                C2300681Eul c2300681Eul = new C2300681Eul(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2300681Eul.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                AutoTestService autoTestService = (AutoTestService) this.LIZ.getService(AutoTestService.class);
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("caseId", c2300681Eul.LIZIZ);
                                jSONObject.put("commandId", c2300681Eul.LIZJ);
                                Boolean bool = c2300681Eul.LIZLLL;
                                Intrinsics.checkNotNullExpressionValue(bool, "paramParser.success");
                                jSONObject.put("success", bool.booleanValue());
                                jSONObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, c2300681Eul.LJ);
                                String str = c2300681Eul.LJFF;
                                if (str != null) {
                                    jSONObject.put("screenshot", str);
                                }
                                JSONObject jSONObject2 = c2300681Eul.LJI;
                                if (jSONObject2 != null) {
                                    jSONObject.put("assertionResult", jSONObject2);
                                }
                                autoTestService.reportReplayResult(jSONObject);
                                return buildOkResult(null);
                            }

                            {
                                super(iApiRuntime, apiInfoEntity160);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity160, "apiInfoEntity");
                    }
                };
            case 994976390:
                if (apiName.equals("insertLivePlayer")) {
                    return new InsertLivePlayerApiHandler(iApiRuntime, C2300181Etx.LJJIJIIJI);
                }
                return null;
            case 999660003:
                if (apiName.equals("insertRtcRoom")) {
                    return new InsertRtcRoomApiHandler(iApiRuntime, C2300181Etx.LJJJ);
                }
                return null;
            case 1011742215:
                if (apiName.equals("createInnerDownloadTask")) {
                    return new CreateDownloadTaskApiHandler(iApiRuntime, C2300181Etx.LL);
                }
                return null;
            case 1019623583:
                if (!apiName.equals("getSystemVolume")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity161 = C2300181Etx.LLZZLLIL;
                return new AbstractC1804330wwe(iApiRuntime, apiInfoEntity161) { // from class: X.0wwd
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        DataFetchResult<Float> systemVolume = ((DeviceService) this.LIZ.getService(DeviceService.class)).getSystemVolume();
                        if (systemVolume.isSuccess()) {
                            C1804340wwf c1804340wwf = new C1804340wwf();
                            c1804340wwf.LIZ.put("value", systemVolume.getData());
                            return buildOkResult(c1804340wwf.LIZ);
                        }
                        return buildCommonError(systemVolume);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity161);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity161, "apiInfoEntity");
                    }
                };
            case 1021781457:
                if (!apiName.equals("operateDownloadTask")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity162 = C2300181Etx.LJZL;
                return new AbstractC2229251C6u(iApiRuntime, apiInfoEntity162) { // from class: X.1C6v
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity162) { // from class: X.1C6u
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C2229241C6t c2229241C6t = new C2229241C6t(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2229241C6t.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                CpDownloadService cpDownloadService = (CpDownloadService) this.LIZ.getService(CpDownloadService.class);
                                Integer num = c2229241C6t.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(num, "paramParser.downloadTaskId");
                                int iIntValue = num.intValue();
                                String str = c2229241C6t.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.operationType");
                                cpDownloadService.operateTask(iIntValue, str);
                                callbackOk();
                            }

                            {
                                super(iApiRuntime, apiInfoEntity162);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity162, "apiInfoEntity");
                    }
                };
            case 1040530700:
                if (apiName.equals("moveAlong")) {
                    return new MoveAlongHandler(iApiRuntime, C2300181Etx.LJJL);
                }
                return null;
            case 1057282134:
                if (!apiName.equals("operateEventSourceTask")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity163 = C2300181Etx.LLIIII;
                return new AbstractC2228361C3j(iApiRuntime, apiInfoEntity163) { // from class: X.1C3l
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity163) { // from class: X.1C3j
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C2228371C3k c2228371C3k = new C2228371C3k(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2228371C3k.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                String str = c2228371C3k.LIZJ;
                                if (str.hashCode() == 94756344 && str.equals("close")) {
                                    CpRequestService cpRequestService = (CpRequestService) this.LIZ.getService(CpRequestService.class);
                                    Integer num = c2228371C3k.LIZIZ;
                                    Intrinsics.checkNotNullExpressionValue(num, "paramParser.eventSourceTaskId");
                                    cpRequestService.operateRequest(num.intValue(), "abort");
                                    ConcurrentHashMap<Integer, HttpRequestTask> concurrentHashMap = CreateEventSourceTaskApiHandler.LJ;
                                    Integer num2 = c2228371C3k.LIZIZ;
                                    Intrinsics.checkNotNullExpressionValue(num2, "paramParser.eventSourceTaskId");
                                    HttpRequestTask httpRequestTask = CreateEventSourceTaskApiHandler.LJ.get(Integer.valueOf(num2.intValue()));
                                    if (httpRequestTask != null) {
                                        httpRequestTask.cancel();
                                    }
                                    callbackOk();
                                    return;
                                }
                                callbackData(ApiCallbackData.Builder.createFail(getApiName(), "operationType not support", 20000, 99, "D").build());
                            }

                            {
                                super(iApiRuntime, apiInfoEntity163);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity163, "apiInfoEntity");
                    }
                };
            case 1065964361:
                if (!apiName.equals("hideKeyboard")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity164 = C2300181Etx.LLLLL;
                return new AbstractC2223701Btt(iApiRuntime, apiInfoEntity164) { // from class: X.1Btu
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        ((ImeService) this.LIZ.getService(ImeService.class)).hideIme(new com.bytedance.bdp.appbase.service.protocol.ime.ResultCallback() { // from class: X.1Bu2
                            @Override // com.bytedance.bdp.appbase.service.protocol.ime.ResultCallback
                            public final void onSucceed() {
                                callbackOk();
                            }

                            @Override // com.bytedance.bdp.appbase.service.protocol.ime.ResultCallback
                            public final void onFailed(String extraMsg) {
                                Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                                C2223711Btu c2223711Btu = this.LIZ;
                                c2223711Btu.callbackData(ApiCallbackData.Builder.Companion.createFail(c2223711Btu.getApiName(), extraMsg, 21100, 1, "F").build());
                            }
                        });
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity164);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity164, "apiInfoEntity");
                    }
                };
            case 1068861582:
                if (!apiName.equals("loadSkeletonSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity165 = C2300181Etx.LJJZZI;
                return new AbstractC473060Ia5(iApiRuntime, apiInfoEntity165) { // from class: X.0Ia4
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        ((SkeletonService) this.LIZ.getService(SkeletonService.class)).loadSkeleton();
                        return buildOkResult(null);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity165);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity165, "apiInfoEntity");
                    }
                };
            case 1076965653:
                if (!apiName.equals("navigateBackMiniProgram")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity166 = C2300181Etx.LLIILZL;
                return new AbstractC1801220wrd(iApiRuntime, apiInfoEntity166) { // from class: X.0wrf
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity166);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity166, "apiInfoEntity");
                    }
                };
            case 1077412399:
                if (!apiName.equals("exitMiniProgram")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity167 = C2300181Etx.LLIILII;
                return new AbstractC1800750wqs(iApiRuntime, apiInfoEntity167) { // from class: X.0wqu
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity167);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity167, "apiInfoEntity");
                    }
                };
            case 1080408887:
                if (!apiName.equals("readdir")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity168 = C2300181Etx.i0;
                return new AbstractC2224581BvJ(iApiRuntime, apiInfoEntity168) { // from class: X.1BvL
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity168) { // from class: X.1BvJ
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                SandboxJsonObject sandboxJsonObject;
                                ApiCallbackData apiCallbackDataBuildInternalError;
                                C2224591BvK c2224591BvK = new C2224591BvK(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2224591BvK.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                String str = c2224591BvK.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.dirPath");
                                ReadDirEntity$Result dir = ((FileService) this.LIZ.getService(FileService.class)).readDir(new ReadDirEntity$Request(str));
                                int i = C2224571BvI.LIZ[dir.type.ordinal()];
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            if (i != 4) {
                                                Throwable throwable = dir.getThrowable();
                                                if (throwable == null || (apiCallbackDataBuildInternalError = buildInternalError(StackUtil.getStackInfoFromThrowable(throwable, 1, 5))) == null) {
                                                    return buildInternalError("operation fail");
                                                }
                                                return apiCallbackDataBuildInternalError;
                                            }
                                            ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), String.format("no such file or directory, %s%s", getApiName(), C400180Ffp.LIZ(str)), 21103, 3, "D").build();
                                            Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "buildNoSuchFile(apiName,…fStringNotEmpty(dirPath))");
                                            return apiCallbackDataBuild;
                                        }
                                        ApiCallbackData apiCallbackDataBuild2 = ApiCallbackData.Builder.createFail(getApiName(), String.format("operation not permitted, %s%s", getApiName(), C400180Ffp.LIZ(str)), 21102, 2, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild2, "buildNotDirectory(apiNam…fStringNotEmpty(dirPath))");
                                        return apiCallbackDataBuild2;
                                    }
                                    ApiCallbackData apiCallbackDataBuild3 = ApiCallbackData.Builder.createFail(getApiName(), String.format("permission denied, %s%s", getApiName(), C400180Ffp.LIZ(str)), 21101, 1, "D").build();
                                    Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild3, "buildReadPermissionDenie…fStringNotEmpty(dirPath))");
                                    return apiCallbackDataBuild3;
                                }
                                List<String> fileList = dir.getFileList();
                                if (fileList == null) {
                                    sandboxJsonObject = new SandboxJsonObject();
                                    sandboxJsonObject.put("files", new JSONArray());
                                } else {
                                    JSONArray jSONArray = new JSONArray();
                                    Iterator<T> it = fileList.iterator();
                                    while (it.hasNext()) {
                                        jSONArray.put(it.next());
                                    }
                                    sandboxJsonObject = new SandboxJsonObject();
                                    sandboxJsonObject.put("files", jSONArray);
                                }
                                return buildOkResult(sandboxJsonObject);
                            }

                            {
                                super(iApiRuntime, apiInfoEntity168);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity168, "apiInfoEntity");
                    }
                };
            case 1089391545:
                if (!apiName.equals("setStorage")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity169 = C2300181Etx.LLLZIIL;
                return new AbstractC1802470wte(iApiRuntime, apiInfoEntity169) { // from class: X.0wti
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity169) { // from class: X.0wte
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                ApiCallbackData apiCallbackDataBuild;
                                C1802490wtg c1802490wtg = new C1802490wtg(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1802490wtg.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                StorageService storageService = (StorageService) this.LIZ.getService(StorageService.class);
                                StorageService.StorageType storageType = StorageService.StorageType.Developer;
                                String str = c1802490wtg.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.key");
                                String str2 = c1802490wtg.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(str2, "paramParser.data");
                                String str3 = c1802490wtg.LIZLLL;
                                Intrinsics.checkNotNullExpressionValue(str3, "paramParser.dataType");
                                C1802450wtc storage = storageService.setStorage(storageType, str, str2, str3);
                                if (storage.LIZ) {
                                    return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                                }
                                int i = storage.LIZIZ;
                                if (i != 2) {
                                    if (i != 3) {
                                        apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), "set storage fail", 21103, 3, "F").build();
                                    } else {
                                        String str4 = storage.LIZJ;
                                        if (str4 == null) {
                                            str4 = "";
                                        }
                                        apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), String.format("exceed storage max size %sMb", str4), 21102, 2, "D").build();
                                    }
                                } else {
                                    apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), "exceed storage item max length", 21101, 1, "D").build();
                                }
                                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "{\n                when (…          }\n            }");
                                return apiCallbackDataBuild;
                            }

                            {
                                super(iApiRuntime, apiInfoEntity169);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity169, "apiInfoEntity");
                    }
                };
            case 1129109141:
                if (!apiName.equals("systemLog")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity170 = C2300181Etx.LJLJJL;
                return new C1C4O(iApiRuntime, apiInfoEntity170) { // from class: X.1C4Q
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity170) { // from class: X.1C4O
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C1C4P c1c4p = new C1C4P(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1c4p.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                EventReportService eventReportService = (EventReportService) this.LIZ.getService(EventReportService.class);
                                String str = c1c4p.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.tag");
                                JSONObject jSONObject = c1c4p.LIZJ;
                                if (jSONObject == null) {
                                    jSONObject = new JSONObject();
                                }
                                eventReportService.reportEvent(str, jSONObject);
                                IndicatorsManager indicatorsManager = IndicatorsManager.INSTANCE;
                                BdpAppContext context = this.LIZ;
                                Intrinsics.checkNotNullExpressionValue(context, "context");
                                String str2 = c1c4p.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str2, "paramParser.tag");
                                indicatorsManager.handleVideoException(context, str2, c1c4p.LIZJ);
                                callbackOk();
                            }

                            {
                                super(iApiRuntime, apiInfoEntity170);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity170, "apiInfoEntity");
                    }
                };
            case 1136841218:
                if (!apiName.equals("setBgAudioState")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity171 = C2300181Etx.LLJLLIL;
                return new AbstractC1793950wfu(iApiRuntime, apiInfoEntity171) { // from class: X.0wfv
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity171) { // from class: X.0wfu
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(final ApiInvokeInfo apiInvokeInfo2) {
                                new Object(apiInvokeInfo2) { // from class: X.0whS
                                    {
                                        apiInvokeInfo2.getApiName();
                                        boolean z = apiInvokeInfo2.getParam("src", String.class) instanceof String;
                                        boolean z2 = apiInvokeInfo2.getParam("xToutiaoToken", String.class) instanceof String;
                                        boolean z3 = apiInvokeInfo2.getParam("xToutiaoVideoModel", String.class) instanceof String;
                                        boolean z4 = apiInvokeInfo2.getParam("startTime", Long.class) instanceof Long;
                                        boolean z5 = apiInvokeInfo2.getParam("loop", Boolean.class) instanceof Boolean;
                                        boolean z6 = apiInvokeInfo2.getParam("coverImgUrl", String.class) instanceof String;
                                        boolean z7 = apiInvokeInfo2.getParam(MiPushMessage.KEY_TITLE, String.class) instanceof String;
                                        boolean z8 = apiInvokeInfo2.getParam("singer", String.class) instanceof String;
                                        boolean z9 = apiInvokeInfo2.getParam("audioPage", JSONObject.class) instanceof JSONObject;
                                        boolean z10 = apiInvokeInfo2.getParam("recreate", Boolean.class) instanceof Boolean;
                                        boolean z11 = apiInvokeInfo2.getParam("playbackRate", Double.class) instanceof Double;
                                        boolean z12 = apiInvokeInfo2.getParam("referrerPolicy", String.class) instanceof String;
                                    }
                                };
                                final C1793960wfv c1793960wfv = (C1793960wfv) this;
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                ((BackgroundAudioService) c1793960wfv.LIZ.getService(BackgroundAudioService.class)).setBackgroundAudioState(apiInvokeInfo2.getJsonParams().toString(), new BackgroundAudioService.ResultLessCallback() { // from class: X.0wft
                                    @Override // com.bytedance.bdp.appbase.service.protocol.media.BackgroundAudioService.ResultLessCallback
                                    public final void onSucceed() {
                                        callbackOk();
                                    }

                                    @Override // com.bytedance.bdp.appbase.service.protocol.media.BackgroundAudioService.ResultLessCallback
                                    public final void onFailed(int i, String extraMsg) {
                                        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                                        if (i == BackgroundAudioService.Companion.getCAUSE_DEVELOPER_ERROR()) {
                                            C1793960wfv c1793960wfv2 = c1793960wfv;
                                            c1793960wfv2.callbackData(ApiCallbackData.Builder.Companion.createFail(c1793960wfv2.getApiName(), extraMsg, 21203, 4, "D").build());
                                        } else {
                                            callbackInternalError(extraMsg);
                                        }
                                    }
                                });
                            }

                            {
                                super(iApiRuntime, apiInfoEntity171);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity171, "apiInfoEntity");
                    }
                };
            case 1140073019:
                if (apiName.equals("getRandomValues")) {
                    return new RandomValuesApiHandler(iApiRuntime, C2300181Etx.LIZ);
                }
                return null;
            case 1147560609:
                if (!apiName.equals("innerRemoveStorage")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity172 = C2300181Etx.U;
                return new AbstractC1802310wtO(iApiRuntime, apiInfoEntity172) { // from class: X.0wtQ
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity172) { // from class: X.0wtO
                            public final BdpAppContext LIZ;

                            public final ApiCallbackData buildMissingParam(String str) {
                                return ApiCallbackData.Builder.createFail(getApiName(), String.format("%s is invalid", str), 20000, 99, "F").build();
                            }

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo v) {
                                /*
                                    this = this;
                                    X.0wtP r3 = new X.0wtP
                                    r3.<init>(r8)
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r0 = r3.LIZ
                                    if (r0 == 0) goto La
                                    return r0
                                La:
                                    java.lang.String r0 = "apiInvokeInfo"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                                    java.lang.String r0 = r3.LIZIZ
                                    java.lang.String r5 = "paramParser.key"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
                                    int r0 = r0.length()
                                    r6 = 0
                                    r4 = 1
                                    if (r0 != 0) goto L2a
                                    java.lang.String r0 = "key"
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r1 = r7.buildMissingParam(r0)
                                    java.lang.String r0 = "buildMissingParam(\"key\")"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                    return r1
                                L2a:
                                    java.lang.String r1 = r3.LIZJ
                                    java.lang.String r0 = "paramParser.cacheType"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                    int r0 = r1.length()
                                    if (r0 != 0) goto L43
                                    java.lang.String r0 = "cacheType"
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r1 = r7.buildMissingParam(r0)
                                    java.lang.String r0 = "buildMissingParam(\"cacheType\")"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                    return r1
                                L43:
                                    java.lang.String r2 = r3.LIZJ
                                    int r1 = r2.hashCode()
                                    r0 = -677662361(0xffffffffd79bb167, float:-3.42372479E14)
                                    if (r1 == r0) goto L7b
                                    r0 = 3599307(0x36ebcb, float:5.043703E-39)
                                    if (r1 != r0) goto La8
                                    java.lang.String r0 = "user"
                                    boolean r0 = r2.equals(r0)
                                    if (r0 == 0) goto La8
                                    com.bytedance.bdp.appbase.service.protocol.storage.StorageService$StorageType r2 = com.bytedance.bdp.appbase.service.protocol.storage.StorageService.StorageType.InnerUser
                                L5e:
                                    com.bytedance.bdp.appbase.context.BdpAppContext r1 = r7.LIZ
                                    java.lang.Class<com.bytedance.bdp.appbase.service.protocol.storage.StorageService> r0 = com.bytedance.bdp.appbase.service.protocol.storage.StorageService.class
                                    com.bytedance.bdp.appbase.context.service.ContextService r1 = r1.getService(r0)
                                    com.bytedance.bdp.appbase.service.protocol.storage.StorageService r1 = (com.bytedance.bdp.appbase.service.protocol.storage.StorageService) r1
                                    java.lang.String r0 = r3.LIZIZ
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
                                    X.0wtc r0 = r1.removeStorage(r2, r0)
                                    boolean r0 = r0.LIZ
                                    if (r0 == 0) goto L86
                                    r0 = 0
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r1 = com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler.buildOkResult$default(r7, r0, r4, r0)
                                    return r1
                                L7b:
                                    java.lang.String r0 = "forever"
                                    boolean r0 = r2.equals(r0)
                                    if (r0 == 0) goto La8
                                    com.bytedance.bdp.appbase.service.protocol.storage.StorageService$StorageType r2 = com.bytedance.bdp.appbase.service.protocol.storage.StorageService.StorageType.InnerPermanent
                                    goto L5e
                                L86:
                                    java.lang.String r0 = r3.LIZIZ
                                    java.lang.String r3 = r7.getApiName()
                                    java.lang.Object[] r1 = new java.lang.Object[r4]
                                    r1[r6] = r0
                                    java.lang.String r0 = "remove storage fail,key=%s"
                                    java.lang.String r2 = java.lang.String.format(r0, r1)
                                    r1 = 21101(0x526d, float:2.9569E-41)
                                    java.lang.String r0 = "D"
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData$Builder r0 = com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData.Builder.createFail(r3, r2, r1, r4, r0)
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r1 = r0.build()
                                    java.lang.String r0 = "buildRemoveFail(paramParser.key)"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                    return r1
                                La8:
                                    java.lang.String r0 = r3.LIZJ
                                    java.lang.String r5 = r7.getApiName()
                                    java.lang.Object[] r1 = new java.lang.Object[r4]
                                    r1[r6] = r0
                                    java.lang.String r0 = "cacheType is invalid,cacheType=%s"
                                    java.lang.String r3 = java.lang.String.format(r0, r1)
                                    r2 = 2
                                    java.lang.String r1 = "F"
                                    r0 = 21102(0x526e, float:2.957E-41)
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData$Builder r0 = com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData.Builder.createFail(r5, r3, r0, r2, r1)
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r1 = r0.build()
                                    java.lang.String r0 = "buildInvalidParam(paramParser.cacheType)"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                    return r1
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1802310wtO.handleApi(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo):com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData");
                            }

                            {
                                super(iApiRuntime, apiInfoEntity172);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity172, "apiInfoEntity");
                    }
                };
            case 1157692722:
                if (!apiName.equals("showMorePanel")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity173 = C2300181Etx.LLLIZZ;
                return new AbstractC2223581Bth(iApiRuntime, apiInfoEntity173) { // from class: X.1Bti
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        ((TitleBarService) this.LIZ.getService(TitleBarService.class)).showMorePanel(new ResultCallback() { // from class: X.1Btj
                            @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
                            public final void onSucceed() {
                                callbackOk();
                            }

                            @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
                            public final void onFailed(int i, String extraMsg) {
                                Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                                callbackInternalError(extraMsg);
                            }
                        });
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity173);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity173, "apiInfoEntity");
                    }
                };
            case 1174497238:
                if (!apiName.equals("removeFromRecentAppList")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity174 = C2300181Etx.s;
                return new C1C14(iApiRuntime, apiInfoEntity174) { // from class: X.1C16
                };
            case 1216153450:
                if (!apiName.equals("onGetWifiList")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity175 = C2300181Etx.LLLIL;
                return new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity175) { // from class: X.0wnJ
                    public final IApiRuntime LIZ;

                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                    public final void handleApi(final ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        INetworkManagerCn networkManagerCn = ((DeviceServiceCn) this.LIZ.getAppContext().getService(DeviceServiceCn.class)).getNetworkManagerCn();
                        if (TextUtils.equals(getApiName(), "onGetWifiList")) {
                            ExtendDataFetchResult<PermissionFilterResult, AuthorizeError> extendDataFetchResultFilterRequestPermission = ((AuthorizationService) this.LIZ.getAppContext().getService(AuthorizationService.class)).getAuthorizeManager().filterRequestPermission(new AppPermissionRequest(CollectionsKt__CollectionsJVMKt.listOf(MiniAppPermissions.LOCATION), null));
                            if (extendDataFetchResultFilterRequestPermission.isAuthDenyError()) {
                                callbackAuthDeny();
                                return;
                            }
                            if (extendDataFetchResultFilterRequestPermission.isPrivacyScopeBeyondError()) {
                                callbackPrivacyScopeBeyond();
                                return;
                            }
                            if (extendDataFetchResultFilterRequestPermission.isCustomerBizError()) {
                                callbackAuthDeny();
                                return;
                            }
                            if (extendDataFetchResultFilterRequestPermission.isSuccess()) {
                                PermissionFilterResult data = extendDataFetchResultFilterRequestPermission.getData();
                                Intrinsics.checkNotNull(data);
                                PermissionFilterResult permissionFilterResult = data;
                                if (!permissionFilterResult.needAuthAppPermissions.isEmpty()) {
                                    callbackAuthDeny();
                                    return;
                                } else if (!permissionFilterResult.needAuthSystemPermissions.isEmpty()) {
                                    callbackSystemAuthDeny();
                                    return;
                                }
                            }
                            networkManagerCn.registerCpApiWifiListScanListener(new INetworkManagerCn.WifiListScanListener() { // from class: X.0woF
                                @Override // com.bytedance.bdp.appbase.service.protocol.device.manager.INetworkManagerCn.WifiListScanListener
                                public final void onReceiveWifiList(List<INetworkManagerCn.WifiInfo> wifiInfoList) {
                                    Intrinsics.checkNotNullParameter(wifiInfoList, "wifiInfoList");
                                    JSONArray jSONArray = new JSONArray();
                                    for (INetworkManagerCn.WifiInfo wifiInfo : wifiInfoList) {
                                        if (wifiInfo.isValid()) {
                                            SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                                            sandboxJsonObject.put("SSID", wifiInfo.getSSID());
                                            sandboxJsonObject.put("BSSID", wifiInfo.getBSSID());
                                            sandboxJsonObject.put("secure", Boolean.valueOf(wifiInfo.getSecure()));
                                            sandboxJsonObject.put("signalStrength", Integer.valueOf(wifiInfo.getSignalStrength()));
                                            jSONArray.put(sandboxJsonObject.toJson());
                                        }
                                    }
                                    IApiRuntimeBase apiRuntime = apiInvokeInfo2.getApiRuntime();
                                    ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
                                    IApiRuntimeBase currentApiRuntime = getCurrentApiRuntime();
                                    C1799150woI c1799150woI = new C1799150woI();
                                    c1799150woI.LIZ.put("wifiList", jSONArray);
                                    apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, "onGetWifiList", new BdpCpApiInvokeParam(c1799150woI.LIZ)).build());
                                }
                            });
                        } else {
                            networkManagerCn.unregisterCpApiWifiListScanListener();
                        }
                        callbackOk();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity175);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity175, "apiInfoEntity");
                        this.LIZ = iApiRuntime;
                    }
                };
            case 1217622105:
                if (!apiName.equals("getRealPath")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity176 = C2300181Etx.P;
                return new AbstractC2225031Bw2(iApiRuntime, apiInfoEntity176) { // from class: X.1BwC
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity176) { // from class: X.1Bw2
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) throws IOException {
                                C2225061Bw5 c2225061Bw5 = new C2225061Bw5(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2225061Bw5.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                String str = c2225061Bw5.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.path");
                                if (StringsKt__StringsJVMKt.startsWith$default(str, "ttfile://", false, 2, null) && !PathUtil.isLegalTTFilePath(str)) {
                                    callbackPermissionDenied(getApiName(), C400180Ffp.LIZ(c2225061Bw5.LIZIZ));
                                    return;
                                }
                                PathService pathService = (PathService) this.LIZ.getService(PathService.class);
                                if (!pathService.isReadable(str)) {
                                    callbackPermissionDenied(getApiName(), C400180Ffp.LIZ(c2225061Bw5.LIZIZ));
                                    return;
                                }
                                if (!PathUtil.isLocalTTFileSchemePath(str) && !PathUtil.isSdcardFilePath(str)) {
                                    callbackNoSuchFile(getApiName(), C400180Ffp.LIZ(c2225061Bw5.LIZIZ));
                                    return;
                                }
                                File canonicalFile = new File(pathService.toRealPath(str)).getCanonicalFile();
                                if (!canonicalFile.exists()) {
                                    callbackNoSuchFile(getApiName(), C400180Ffp.LIZ(c2225061Bw5.LIZIZ));
                                    return;
                                }
                                C2225111BwA c2225111BwA = new C2225111BwA();
                                c2225111BwA.LIZ.put("realPath", canonicalFile.toURI().toString());
                                callbackOk(c2225111BwA.LIZ);
                            }

                            {
                                super(iApiRuntime, apiInfoEntity176);
                                this.LIZ = iApiRuntime.getAppContext();
                            }

                            public final void callbackNoSuchFile(String str, String str2) {
                                callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("no such file or directory, %s%s", str, str2), 21102, 2, "D").build());
                            }

                            public final void callbackPermissionDenied(String str, String str2) {
                                callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("permission denied, %s%s", str, str2), 21101, 1, "D").build());
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity176, "apiInfoEntity");
                    }
                };
            case 1240524369:
                if (apiName.equals("getAudioState")) {
                    return new C1795230why(iApiRuntime, C2300181Etx.LLJJJJ);
                }
                return null;
            case 1242666576:
                if (!apiName.equals("disableUserScreenRecord")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity177 = C2300181Etx.LLZZ;
                return new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity177) { // from class: X.0J1V
                    public final IApiRuntime LIZ;

                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        boolean zAreEqual = Intrinsics.areEqual(getApiName(), "enableUserScreenRecord");
                        if (BdpLocalAB.ForceRecord.getValue()) {
                            zAreEqual = true;
                        }
                        ((UserScreenService) this.LIZ.getAppContext().getService(UserScreenService.class)).operateUserScreenAbility(zAreEqual, true);
                        callbackOk();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity177);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity177, "apiInfoEntity");
                        this.LIZ = iApiRuntime;
                    }
                };
            case 1257785303:
                if (!apiName.equals("getHostLaunchQuery")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity178 = C2300181Etx.LJLIIIL;
                return new AbstractC2228151C2o(iApiRuntime, apiInfoEntity178) { // from class: X.1C2p
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        String bdpLaunchQuery = ((SandboxAppService) this.LIZ.getService(SandboxAppService.class)).getBdpLaunchQuery();
                        C2228171C2q c2228171C2q = new C2228171C2q();
                        c2228171C2q.LIZ.put("launchQuery", bdpLaunchQuery);
                        return buildOkResult(c2228171C2q.LIZ);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity178);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity178, "apiInfoEntity");
                    }
                };
            case 1317686031:
                if (!apiName.equals("statSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity179 = C2300181Etx.r0;
                return new AbstractC2224141Bub(iApiRuntime, apiInfoEntity179) { // from class: X.1Bua
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity179) { // from class: X.1Bub
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                SandboxJsonObject sandboxJsonObject;
                                ApiCallbackData apiCallbackDataBuildInternalError;
                                C2224151Buc c2224151Buc = new C2224151Buc(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2224151Buc.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                String str = c2224151Buc.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.path");
                                FileService fileService = (FileService) this.LIZ.getService(FileService.class);
                                Boolean bool = c2224151Buc.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(bool, "paramParser.recursive");
                                StatFileEntity$Result statFileEntity$ResultStatFile = fileService.statFile(new StatFileEntity$Request(str, bool.booleanValue()));
                                int i = C2224111BuY.LIZ[statFileEntity$ResultStatFile.type.ordinal()];
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            Throwable throwable = statFileEntity$ResultStatFile.getThrowable();
                                            if (throwable == null || (apiCallbackDataBuildInternalError = buildInternalError(StackUtil.getStackInfoFromThrowable(throwable, 1, 5))) == null) {
                                                return buildInternalError("operation fail");
                                            }
                                            return apiCallbackDataBuildInternalError;
                                        }
                                        ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), String.format("no such file or directory, %s%s", getApiName(), C400180Ffp.LIZ(str)), 21102, 2, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "buildNoSuchFile(apiName,…nkIfStringNotEmpty(path))");
                                        return apiCallbackDataBuild;
                                    }
                                    ApiCallbackData apiCallbackDataBuild2 = ApiCallbackData.Builder.createFail(getApiName(), String.format("permission denied, %s%s", getApiName(), C400180Ffp.LIZ(str)), 21101, 1, "D").build();
                                    Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild2, "buildReadPermissionDenie…nkIfStringNotEmpty(path))");
                                    return apiCallbackDataBuild2;
                                }
                                if (statFileEntity$ResultStatFile.isSingleStat()) {
                                    C2224161Bud c2224161Bud = new C2224161Bud();
                                    c2224161Bud.LIZ.put("stat", statFileEntity$ResultStatFile.getStat());
                                    sandboxJsonObject = c2224161Bud.LIZ;
                                    Intrinsics.checkNotNullExpressionValue(sandboxJsonObject, "{\n            CallbackPa…t.stat).build()\n        }");
                                } else {
                                    C2224161Bud c2224161Bud2 = new C2224161Bud();
                                    c2224161Bud2.LIZ.put("stats", statFileEntity$ResultStatFile.getStats());
                                    sandboxJsonObject = c2224161Bud2.LIZ;
                                    Intrinsics.checkNotNullExpressionValue(sandboxJsonObject, "{\n            CallbackPa…stats).build()\n\n        }");
                                }
                                return buildOkResult(sandboxJsonObject);
                            }

                            {
                                super(iApiRuntime, apiInfoEntity179);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity179, "apiInfoEntity");
                    }
                };
            case 1321118366:
                if (apiName.equals("makePhoneCall")) {
                    return new C1801140wrV(iApiRuntime, C2300181Etx.LLLFZ);
                }
                return null;
            case 1336128910:
                if (apiName.equals("updateExitGuideWindowInfoSync")) {
                    return new UpdateExitGuideWindowInfoApiHandler(iApiRuntime, C2300181Etx.C);
                }
                return null;
            case 1342041536:
                if (!apiName.equals("getFileInfo")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity180 = C2300181Etx.K;
                return new AbstractC2224311Bus(iApiRuntime, apiInfoEntity180) { // from class: X.1BuW
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity180) { // from class: X.1Bus
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                long j;
                                String str;
                                GetFileInfoEntity$FileInfo getFileInfoEntity$FileInfo;
                                GetFileInfoEntity$FileInfo getFileInfoEntity$FileInfo2;
                                C2224321But c2224321But = new C2224321But(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2224321But.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                FileService fileService = (FileService) this.LIZ.getService(FileService.class);
                                String str2 = c2224321But.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str2, "paramParser.filePath");
                                GetFileInfoEntity$Result fileInfo = fileService.getFileInfo(new GetFileInfoEntity$Request(str2, GetFileInfoEntity$FileType.FILE, c2224321But.LIZJ));
                                int i = C2224081BuV.LIZ[fileInfo.type.ordinal()];
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            if (i != 4) {
                                                Throwable throwable = fileInfo.getThrowable();
                                                if (throwable != null) {
                                                    callbackInternalError(StackUtil.getStackInfoFromThrowable(throwable, 1, 5));
                                                    if (Unit.INSTANCE != null) {
                                                        return;
                                                    }
                                                }
                                                callbackInternalError("operation fail");
                                                return;
                                            }
                                            callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("operation not permitted, %s%s", getApiName(), C400180Ffp.LIZ(c2224321But.LIZIZ)), 21103, 3, "D").build());
                                            return;
                                        }
                                        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("no such file or directory, %s%s", getApiName(), C400180Ffp.LIZ(c2224321But.LIZIZ)), 21102, 2, "D").build());
                                        return;
                                    }
                                    callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("permission denied, %s%s", getApiName(), C400180Ffp.LIZ(c2224321But.LIZIZ)), 21101, 1, "D").build());
                                    return;
                                }
                                C2224331Buu c2224331Buu = new C2224331Buu();
                                List<GetFileInfoEntity$FileInfo> fileInfoList = fileInfo.getFileInfoList();
                                if (fileInfoList != null && (getFileInfoEntity$FileInfo2 = fileInfoList.get(0)) != null) {
                                    j = getFileInfoEntity$FileInfo2.size;
                                } else {
                                    j = 0;
                                }
                                c2224331Buu.LIZ.put("size", Long.valueOf(j));
                                List<GetFileInfoEntity$FileInfo> fileInfoList2 = fileInfo.getFileInfoList();
                                if (fileInfoList2 == null || (getFileInfoEntity$FileInfo = fileInfoList2.get(0)) == null || (str = getFileInfoEntity$FileInfo.digest) == null) {
                                    str = "";
                                }
                                c2224331Buu.LIZ.put("digest", str);
                                SandboxJsonObject sandboxJsonObject = c2224331Buu.LIZ;
                                Intrinsics.checkNotNullExpressionValue(sandboxJsonObject, "create().let{\n          … ?: \"\")\n        }.build()");
                                callbackOk(sandboxJsonObject);
                            }

                            {
                                super(iApiRuntime, apiInfoEntity180);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity180, "apiInfoEntity");
                    }
                };
            case 1357370868:
                if (!apiName.equals("setStorageSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity181 = C2300181Etx.LLLZIL;
                return new AbstractC1802470wte(iApiRuntime, apiInfoEntity181) { // from class: X.0wti
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity181) { // from class: X.0wte
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                ApiCallbackData apiCallbackDataBuild;
                                C1802490wtg c1802490wtg = new C1802490wtg(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1802490wtg.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                StorageService storageService = (StorageService) this.LIZ.getService(StorageService.class);
                                StorageService.StorageType storageType = StorageService.StorageType.Developer;
                                String str = c1802490wtg.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.key");
                                String str2 = c1802490wtg.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(str2, "paramParser.data");
                                String str3 = c1802490wtg.LIZLLL;
                                Intrinsics.checkNotNullExpressionValue(str3, "paramParser.dataType");
                                C1802450wtc storage = storageService.setStorage(storageType, str, str2, str3);
                                if (storage.LIZ) {
                                    return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                                }
                                int i = storage.LIZIZ;
                                if (i != 2) {
                                    if (i != 3) {
                                        apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), "set storage fail", 21103, 3, "F").build();
                                    } else {
                                        String str4 = storage.LIZJ;
                                        if (str4 == null) {
                                            str4 = "";
                                        }
                                        apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), String.format("exceed storage max size %sMb", str4), 21102, 2, "D").build();
                                    }
                                } else {
                                    apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), "exceed storage item max length", 21101, 1, "D").build();
                                }
                                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "{\n                when (…          }\n            }");
                                return apiCallbackDataBuild;
                            }

                            {
                                super(iApiRuntime, apiInfoEntity181);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity181, "apiInfoEntity");
                    }
                };
            case 1364265769:
                if (!apiName.equals("clearStorageSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity182 = C2300181Etx.LLLZLL;
                return new AbstractC1802270wtK(iApiRuntime, apiInfoEntity182) { // from class: X.0wtJ
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        if (((StorageService) this.LIZ.getService(StorageService.class)).clearStorage(StorageService.StorageType.Developer).LIZ) {
                            return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                        }
                        ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), "clear storage fail", 21101, 1, "F").build();
                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "buildClearFail()");
                        return apiCallbackDataBuild;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity182);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity182, "apiInfoEntity");
                    }
                };
            case 1373910992:
                if (!apiName.equals("updateKeyboard")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity183 = C2300181Etx.LLLLJ;
                return new C1C0W(iApiRuntime, apiInfoEntity183) { // from class: X.1C0Z
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity183) { // from class: X.1C0W
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C1C0X c1c0x = new C1C0X(apiInvokeInfo2);
                                final C1C0Z c1c0z = (C1C0Z) this;
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                ImeService imeService = (ImeService) c1c0z.LIZ.getService(ImeService.class);
                                String str = c1c0x.LIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.value");
                                imeService.updateKeyboardValue(str, new com.bytedance.bdp.appbase.service.protocol.ime.ResultCallback() { // from class: X.1C0Y
                                    @Override // com.bytedance.bdp.appbase.service.protocol.ime.ResultCallback
                                    public final void onSucceed() {
                                        callbackOk();
                                    }

                                    @Override // com.bytedance.bdp.appbase.service.protocol.ime.ResultCallback
                                    public final void onFailed(String extraMsg) {
                                        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                                        callbackInternalError(extraMsg);
                                    }
                                });
                            }

                            {
                                super(iApiRuntime, apiInfoEntity183);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity183, "apiInfoEntity");
                    }
                };
            case 1382743845:
                if (!apiName.equals("getBatteryInfo")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity184 = C2300181Etx.LLZZZZ;
                return new AbstractC2228071C2g(iApiRuntime, apiInfoEntity184) { // from class: X.1C2f
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        C2228081C2h c2228081C2h = new C2228081C2h();
                        c2228081C2h.LIZ.put("level", String.valueOf(((DeviceInfoService) this.LIZ.getService(DeviceInfoService.class)).getRealtimeDeviceInfo().getBattery()));
                        return buildOkResult(c2228081C2h.LIZ);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity184);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity184, "apiInfoEntity");
                    }
                };
            case 1387646559:
                if (!apiName.equals("protocolPathToAbsPath")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity185 = C2300181Etx.D0;
                return new AbstractC2225071Bw6(iApiRuntime, apiInfoEntity185) { // from class: X.1BwD
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsSyncApiHandler(iApiRuntime, apiInfoEntity185) { // from class: X.1Bw6
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C2225091Bw8 c2225091Bw8 = new C2225091Bw8(apiInvokeInfo2);
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                FileService fileService = (FileService) this.LIZ.getService(FileService.class);
                                String str = c2225091Bw8.LIZ;
                                if (str == null) {
                                    str = "";
                                }
                                ProtocolToAbsPathEntity$Result protocolToAbsPathEntity$ResultConvertProtocolPathToAbsPath = fileService.convertProtocolPathToAbsPath(new ProtocolToAbsPathEntity$Request(str));
                                C2225121BwB c2225121BwB = new C2225121BwB();
                                c2225121BwB.LIZ.put("absPath", protocolToAbsPathEntity$ResultConvertProtocolPathToAbsPath.absPath);
                                return buildOkResult(c2225121BwB.LIZ);
                            }

                            {
                                super(iApiRuntime, apiInfoEntity185);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity185, "apiInfoEntity");
                    }
                };
            case 1392254680:
                if (!apiName.equals("reportTimelinePoints")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity186 = C2300181Etx.LJLJL;
                return new AbstractC2227651C0q(iApiRuntime, apiInfoEntity186) { // from class: X.1C0s
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity186) { // from class: X.1C0q
                            public final BdpAppContext LIZ;

                            /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void handleApi(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo r12) {
                                /*
                                    r11 = this;
                                    X.1C0r r3 = new X.1C0r
                                    r3.<init>(r12)
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r0 = r3.LIZ
                                    if (r0 == 0) goto Ld
                                    r11.callbackData(r0)
                                    return
                                Ld:
                                    java.lang.String r0 = "apiInvokeInfo"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                                    com.bytedance.bdp.appbase.context.BdpAppContext r1 = r11.LIZ
                                    java.lang.Class<com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService> r0 = com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService.class
                                    com.bytedance.bdp.appbase.context.service.ContextService r4 = r1.getService(r0)
                                    com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService r4 = (com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService) r4
                                    java.lang.String r2 = r3.LIZIZ
                                    java.lang.String r0 = "paramParser.points"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
                                    java.lang.Integer r0 = r3.LIZJ
                                    if (r0 == 0) goto L4e
                                    int r0 = r0.intValue()
                                    r1 = 1
                                    if (r0 != r1) goto L4e
                                L2e:
                                    boolean r0 = android.text.TextUtils.isEmpty(r2)
                                    if (r0 == 0) goto L50
                                    if (r1 != 0) goto L55
                                    java.lang.String r4 = r11.getApiName()
                                    java.lang.String r3 = "points is invalid"
                                    r2 = 20000(0x4e20, float:2.8026E-41)
                                    r1 = 99
                                    java.lang.String r0 = "D"
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData$Builder r0 = com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData.Builder.createFail(r4, r3, r2, r1, r0)
                                    com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r0 = r0.build()
                                    r11.callbackData(r0)
                                    return
                                L4e:
                                    r1 = 0
                                    goto L2e
                                L50:
                                    r4.sendPointsDirectly(r2)
                                    if (r1 == 0) goto L58
                                L55:
                                    r4.sendJsEndCollectPoints()
                                L58:
                                    java.lang.String r5 = "verify_time"
                                    long r6 = java.lang.System.currentTimeMillis()
                                    long r8 = android.os.SystemClock.elapsedRealtime()
                                    r10 = 0
                                    r4.addPoint(r5, r6, r8, r10)
                                    r11.callbackOk()
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.AbstractC2227651C0q.handleApi(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo):void");
                            }

                            {
                                super(iApiRuntime, apiInfoEntity186);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity186, "apiInfoEntity");
                    }
                };
            case 1396826517:
                if (apiName.equals("insertHTMLWebView")) {
                    return new InsertWebViewApiHandler(iApiRuntime, C2300181Etx.LJJIIJ);
                }
                return null;
            case 1411797218:
                if (apiName.equals("destroyLivePreview")) {
                    return new DestroyLivePreviewApiHandler(iApiRuntime, C2300181Etx.LJJIJ);
                }
                return null;
            case 1431677348:
                if (!apiName.equals("removePluginStorage")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity187 = C2300181Etx.O0;
                return new AbstractC1802200wtD(iApiRuntime, apiInfoEntity187) { // from class: X.0wtF
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity187) { // from class: X.0wtD
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C1802210wtE c1802210wtE = new C1802210wtE(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1802210wtE.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                StorageService storageService = (StorageService) this.LIZ.getService(StorageService.class);
                                StorageService.StorageType storageType = StorageService.StorageType.Plugin;
                                String str = c1802210wtE.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.pluginId");
                                String str2 = c1802210wtE.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(str2, "paramParser.key");
                                if (storageService.removeStorageNS(storageType, str, str2).LIZ) {
                                    return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                                }
                                ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), String.format("remove storage fail,key == %s", c1802210wtE.LIZJ), 21101, 1, "D").build();
                                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "buildRemoveFail(paramParser.key)");
                                return apiCallbackDataBuild;
                            }

                            {
                                super(iApiRuntime, apiInfoEntity187);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity187, "apiInfoEntity");
                    }
                };
            case 1431909580:
                if (!apiName.equals("copyFileSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity188 = C2300181Etx.f0;
                return new AbstractC2224211Bui(iApiRuntime, apiInfoEntity188) { // from class: X.1Buh
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity188) { // from class: X.1Bui
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                ApiCallbackData apiCallbackDataBuildInternalError;
                                C2224221Buj c2224221Buj = new C2224221Buj(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2224221Buj.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                String str = c2224221Buj.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.srcPath");
                                String str2 = c2224221Buj.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(str2, "paramParser.destPath");
                                BaseResult baseResultCopyFile = ((FileService) this.LIZ.getService(FileService.class)).copyFile(new CopyFileEntity$Request(str, str2));
                                switch (C2224181Buf.LIZ[baseResultCopyFile.type.ordinal()]) {
                                    case 1:
                                        return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                                    case 2:
                                        ApiCallbackData apiCallbackDataBuildPermissionDenied = buildPermissionDenied(getApiName(), str, C400180Ffp.LIZ(str2));
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildPermissionDenied, "{\n                buildP…(destPath))\n            }");
                                        return apiCallbackDataBuildPermissionDenied;
                                    case 3:
                                        ApiCallbackData apiCallbackDataBuildPermissionDenied2 = buildPermissionDenied(getApiName(), str, C400180Ffp.LIZ(str2));
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildPermissionDenied2, "{\n                buildP…         ))\n            }");
                                        return apiCallbackDataBuildPermissionDenied2;
                                    case 4:
                                        ApiCallbackData apiCallbackDataBuildNoSuchFile = buildNoSuchFile(getApiName(), str, C400180Ffp.LIZ(str2));
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildNoSuchFile, "{\n                buildN…         ))\n            }");
                                        return apiCallbackDataBuildNoSuchFile;
                                    case 5:
                                        ApiCallbackData apiCallbackDataBuildNoSuchFile2 = buildNoSuchFile(getApiName(), str, C400180Ffp.LIZ(str2));
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildNoSuchFile2, "{\n                buildN…         ))\n            }");
                                        return apiCallbackDataBuildNoSuchFile2;
                                    case 6:
                                        ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), "user dir saved file size limit exceeded", 21104, 4, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "{\n                buildO…SizeLimit()\n            }");
                                        return apiCallbackDataBuild;
                                    case 7:
                                        ApiCallbackData apiCallbackDataBuild2 = ApiCallbackData.Builder.createFail(getApiName(), String.format("operation not permitted, %s%s", getApiName(), C400180Ffp.LIZ(str)), 21102, 2, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild2, "{\n                buildI…y(srcPath))\n            }");
                                        return apiCallbackDataBuild2;
                                    default:
                                        Throwable throwable = baseResultCopyFile.getThrowable();
                                        if (throwable == null || (apiCallbackDataBuildInternalError = buildInternalError(StackUtil.getStackInfoFromThrowable(throwable, 1, 5))) == null) {
                                            return buildInternalError("operation fail");
                                        }
                                        return apiCallbackDataBuildInternalError;
                                }
                            }

                            {
                                super(iApiRuntime, apiInfoEntity188);
                                this.LIZ = iApiRuntime.getAppContext();
                            }

                            public final ApiCallbackData buildNoSuchFile(String str, String str2, String str3) {
                                return ApiCallbackData.Builder.createFail(getApiName(), String.format("no such file or directory, %s %s ->%s", str, str2, str3), 21103, 3, "D").build();
                            }

                            public final ApiCallbackData buildPermissionDenied(String str, String str2, String str3) {
                                return ApiCallbackData.Builder.createFail(getApiName(), String.format("permission denied, %s %s ->%s", str, str2, str3), 21101, 1, "D").build();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity188, "apiInfoEntity");
                    }
                };
            case 1449032567:
                if (!apiName.equals("redirectTo")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity189 = C2300181Etx.LLIIIZ;
                return new C0JWM(iApiRuntime, apiInfoEntity189) { // from class: X.0JWW
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity189) { // from class: X.0JWM
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                boolean z;
                                C0JWN c0jwn = new C0JWN(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c0jwn.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                final C0JWW c0jww = (C0JWW) this;
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                RouteService routeService = (RouteService) c0jww.LIZ.getService(RouteService.class);
                                MiniAppLaunchConfig miniAppLaunchConfig = ((MiniAppStatusService) c0jww.LIZ.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig();
                                Intrinsics.checkNotNullExpressionValue(miniAppLaunchConfig, "context.getService(MiniA…java).miniAppLaunchConfig");
                                String str = c0jwn.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.url");
                                if (miniAppLaunchConfig.isLaunchWithFloatStyle() && miniAppLaunchConfig.isDragUpWhenHalState() && "fullScreen".equals(c0jwn.LIZJ)) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                routeService.redirectTo(str, z, new InterfaceC473120IaB() { // from class: X.0JWL
                                    @Override // X.InterfaceC473120IaB
                                    public final void onSucceed() {
                                        callbackOk();
                                    }

                                    @Override // X.InterfaceC473120IaB
                                    public final void onFailed(C483960Irf error) {
                                        Intrinsics.checkNotNullParameter(error, "error");
                                        int i = error.LIZ;
                                        if (i != 1002) {
                                            if (i != 1010) {
                                                if (i != 1006) {
                                                    if (i != 1007) {
                                                        C0JWW c0jww2 = c0jww;
                                                        c0jww2.callbackData(ApiCallbackData.Builder.createFail(c0jww2.getApiName(), "Can only jump to non-tab pages", 21102, 2, "D").build());
                                                        return;
                                                    } else {
                                                        C0JWW c0jww3 = c0jww;
                                                        c0jww3.callbackData(ApiCallbackData.Builder.createFail(c0jww3.getApiName(), "The plugin page not found", 21104, 4, "D").build());
                                                        return;
                                                    }
                                                }
                                                C0JWW c0jww4 = c0jww;
                                                c0jww4.callbackData(ApiCallbackData.Builder.createFail(c0jww4.getApiName(), "The app launch page error", 21105, 10, "D").build());
                                                return;
                                            }
                                            C0JWW c0jww5 = c0jww;
                                            c0jww5.callbackData(ApiCallbackData.Builder.createFail(c0jww5.getApiName(), "The plugin not existed", 21000, 6, "D").build());
                                            return;
                                        }
                                        C0JWW c0jww6 = c0jww;
                                        c0jww6.callbackData(ApiCallbackData.Builder.createFail(c0jww6.getApiName(), "top view is null", 21301, 1, "D").build());
                                    }
                                });
                            }

                            {
                                super(iApiRuntime, apiInfoEntity189);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity189, "apiInfoEntity");
                    }
                };
            case 1475610601:
                if (apiName.equals("authorize")) {
                    return new C497110JUs(iApiRuntime, C2300181Etx.LLIL);
                }
                return null;
            case 1486696163:
                if (!apiName.equals("preloadAnniePage")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity190 = C2300181Etx.LLLLLZ;
                return new AbstractC472960IZv(iApiRuntime, apiInfoEntity190) { // from class: X.0IZx
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity190) { // from class: X.0IZv
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                boolean z;
                                MiniAppMetaInfo miniAppMetaInfo;
                                String strLJFF;
                                C472970IZw c472970IZw = new C472970IZw(apiInvokeInfo2);
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                String str = c472970IZw.LIZ;
                                if (str != null && str.length() != 0) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                if (z) {
                                    callbackData(ApiCallbackData.Builder.createFail(getApiName(), "pageUrl is empty", 20000, 99, "D").build());
                                    return;
                                }
                                MetaInfo metaInfo = this.LIZ.getAppInfo().getMetaInfo();
                                if ((metaInfo instanceof MiniAppMetaInfo) && (miniAppMetaInfo = (MiniAppMetaInfo) metaInfo) != null && (strLJFF = miniAppMetaInfo.LJFF(c472970IZw.LIZ)) != null) {
                                    BdpAnnieContainerService bdpAnnieContainerService = (BdpAnnieContainerService) BdpManager.getInst().getService(BdpAnnieContainerService.class);
                                    Boolean bool = c472970IZw.LIZIZ;
                                    if (bool == null) {
                                        bool = Boolean.FALSE;
                                    }
                                    bdpAnnieContainerService.preloadLynxPage(strLJFF, bool.booleanValue());
                                    callbackOk();
                                    return;
                                }
                                callbackData(ApiCallbackData.Builder.createFail(getApiName(), "pageUrl invalid", 20000, 99, "D").build());
                            }

                            {
                                super(iApiRuntime, apiInfoEntity190);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity190, "apiInfoEntity");
                    }
                };
            case 1488572332:
                if (!apiName.equals("getStreamAudioStateSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity191 = C2300181Etx.LLJLIL;
                return new AbstractC1795160whr(iApiRuntime, apiInfoEntity191) { // from class: X.0whv
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsSyncApiHandler(iApiRuntime, apiInfoEntity191) { // from class: X.0whr
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C1795180wht c1795180wht = new C1795180wht(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1795180wht.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                StreamAudioService streamAudioService = (StreamAudioService) this.LIZ.getService(StreamAudioService.class);
                                Integer num = c1795180wht.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(num, "paramParser.audioId");
                                BdpAudioResult audioState = streamAudioService.getAudioState(num.intValue());
                                if (!audioState.getSuccess()) {
                                    if (audioState.getErrCode() == 2) {
                                        ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), "audio not exist", 21102, 1, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "buildAudioNotExist()");
                                        return apiCallbackDataBuild;
                                    }
                                    return buildInternalError("Failed to get audio state info.");
                                }
                                try {
                                    C1795170whs c1795170whs = (C1795170whs) audioState.getResult();
                                    if (c1795170whs == null) {
                                        return buildInternalError("Failed to get audio state info.");
                                    }
                                    C1795190whu c1795190whu = new C1795190whu();
                                    c1795190whu.LIZ.put("numOfChannels", Double.valueOf(c1795170whs.LJ));
                                    c1795190whu.LIZ.put("playbackRate", Double.valueOf(c1795170whs.LIZLLL));
                                    c1795190whu.LIZ.put("volume", Double.valueOf(c1795170whs.LIZJ));
                                    c1795190whu.LIZ.put("sampleRate", Double.valueOf(c1795170whs.LJI));
                                    c1795190whu.LIZ.put("sampleBit", Double.valueOf(c1795170whs.LJFF));
                                    c1795190whu.LIZ.put("autoplay", Boolean.valueOf(c1795170whs.LIZIZ));
                                    c1795190whu.LIZ.put("obeyMuteSwitch", Boolean.valueOf(c1795170whs.LIZ));
                                    return buildOkResult(c1795190whu.LIZ);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.bd.cp.im.ha.med.str48.get81", "hapi", "java/lang/Exception", ProfileManager.VERSION);
                                    return buildInternalError("Failed to get audio state info.");
                                }
                            }

                            {
                                super(iApiRuntime, apiInfoEntity191);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity191, "apiInfoEntity");
                    }
                };
            case 1490611021:
                if (!apiName.equals("reportJsRuntimeError")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity192 = C2300181Etx.LJLJLJ;
                return new AbstractC2300691Eum(iApiRuntime, apiInfoEntity192) { // from class: X.1Eu1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity192) { // from class: X.1Eum
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C2300701Eun c2300701Eun = new C2300701Eun(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2300701Eun.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                InnerService innerService = (InnerService) this.LIZ.getService(InnerService.class);
                                String str = c2300701Eun.LIZIZ;
                                String str2 = c2300701Eun.LIZJ;
                                String str3 = c2300701Eun.LIZLLL;
                                String str4 = c2300701Eun.LJ;
                                Integer num = c2300701Eun.LJFF;
                                Intrinsics.checkNotNullExpressionValue(num, "paramParser.source");
                                innerService.reportJsRuntimeError(new InnerService.JsRuntimeError(str, str2, str3, str4, num.intValue(), apiInvokeInfo2.getJsonParams().toJson()));
                                callbackOk();
                            }

                            {
                                super(iApiRuntime, apiInfoEntity192);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity192, "apiInfoEntity");
                    }
                };
            case 1495070426:
                if (!apiName.equals("getMenuButtonBoundingClientRect")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity193 = C2300181Etx.LLLLII;
                return new AbstractC1796990wko(iApiRuntime, apiInfoEntity193) { // from class: X.0wkn
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        Rect menuButtonBoundingClientRect = ((TitleBarService) this.LIZ.getService(TitleBarService.class)).getMenuButtonBoundingClientRect();
                        C1797000wkp c1797000wkp = new C1797000wkp();
                        c1797000wkp.LIZ.put("left", Integer.valueOf(menuButtonBoundingClientRect.left));
                        c1797000wkp.LIZ.put("top", Integer.valueOf(menuButtonBoundingClientRect.top));
                        c1797000wkp.LIZ.put("right", Integer.valueOf(menuButtonBoundingClientRect.right));
                        c1797000wkp.LIZ.put("bottom", Integer.valueOf(menuButtonBoundingClientRect.bottom));
                        c1797000wkp.LIZ.put("width", Integer.valueOf(menuButtonBoundingClientRect.right - menuButtonBoundingClientRect.left));
                        c1797000wkp.LIZ.put("height", Integer.valueOf(menuButtonBoundingClientRect.bottom - menuButtonBoundingClientRect.top));
                        return buildOkResult(c1797000wkp.LIZ);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity193);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity193, "apiInfoEntity");
                    }
                };
            case 1499009170:
                if (!apiName.equals("removeStorageSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity194 = C2300181Etx.LLLZI;
                return new AbstractC1802170wtA(iApiRuntime, apiInfoEntity194) { // from class: X.0wtC
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity194) { // from class: X.0wtA
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C1802180wtB c1802180wtB = new C1802180wtB(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1802180wtB.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                StorageService storageService = (StorageService) this.LIZ.getService(StorageService.class);
                                StorageService.StorageType storageType = StorageService.StorageType.Developer;
                                String str = c1802180wtB.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.key");
                                if (storageService.removeStorage(storageType, str).LIZ) {
                                    return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                                }
                                ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), String.format("remove storage fail,key == %s", c1802180wtB.LIZIZ), 21101, 1, "D").build();
                                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "buildRemoveFail(paramParser.key)");
                                return apiCallbackDataBuild;
                            }

                            {
                                super(iApiRuntime, apiInfoEntity194);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity194, "apiInfoEntity");
                    }
                };
            case 1548701269:
                if (apiName.equals("createDxppTask")) {
                    return new C1809350x4k(iApiRuntime, C2300181Etx.d);
                }
                return null;
            case 1576904990:
                if (!apiName.equals("setClipboardData")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity195 = C2300181Etx.LLLIIIIL;
                return new AbstractC1799060wo9(iApiRuntime, apiInfoEntity195) { // from class: X.0woD
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity195) { // from class: X.0wo9
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                final C1799070woA c1799070woA = new C1799070woA(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1799070woA.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                final C1799100woD c1799100woD = (C1799100woD) this;
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                if (((ForeBackgroundService) c1799100woD.LIZ.getService(ForeBackgroundService.class)).isBackground()) {
                                    c1799100woD.callbackAppInBackground();
                                } else {
                                    ((DeviceServiceCn) c1799100woD.LIZ.getService(DeviceServiceCn.class)).getClipboardManager().setClipboardData(c1799070woA.LIZIZ, new SimpleOperateListenerWrapper(c1799070woA) { // from class: X.0woB
                                        public final /* synthetic */ C1799070woA LIZJ;

                                        @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleOperateListener
                                        public final void onSuccess() {
                                            C1799100woD c1799100woD2 = this.LIZIZ;
                                            C1799090woC c1799090woC = new C1799090woC();
                                            c1799090woC.LIZ.put("data", this.LIZJ.LIZIZ);
                                            c1799100woD2.callbackOk(c1799090woC.LIZ);
                                        }

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(this.LIZIZ);
                                            this.LIZJ = c1799070woA;
                                        }
                                    });
                                }
                            }

                            {
                                super(iApiRuntime, apiInfoEntity195);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity195, "apiInfoEntity");
                    }
                };
            case 1578099696:
                if (!apiName.equals("preloadDrawAd")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity196 = C2300181Etx.LLZ;
                return new AbstractC1805620wyj(iApiRuntime, apiInfoEntity196) { // from class: X.0wyi
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        ((AdContextService) this.LIZ.getService(AdContextService.class)).preloadDrawAd(this.LIZ, new AdCallback() { // from class: X.0wyh
                            @Override // com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback
                            public final void onNotSupported() {
                                callbackFeatureNotSupport();
                            }

                            @Override // com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback
                            public final void onContextException() {
                                C1805610wyi c1805610wyi = this.LIZ;
                                c1805610wyi.callbackData(ApiCallbackData.Builder.createFail(c1805610wyi.getApiName(), "context exception", 21300, 91, "F").build());
                            }

                            @Override // com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback
                            public final void onNotSupported(String str) {
                                callbackFeatureNotSupport();
                            }

                            @Override // com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback
                            public final void onSuccess(String str) {
                                callbackOk();
                            }

                            @Override // com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback
                            public final void onFailure(int i, String str, Throwable th, int i2, String str2) {
                                C1805610wyi c1805610wyi = this.LIZ;
                                c1805610wyi.callbackData(ApiCallbackData.Builder.createFail(c1805610wyi.getApiName(), str, 21101, i2, str2).build());
                            }
                        });
                    }
                };
            case 1580328380:
                if (!apiName.equals("getDxppTaskStatusSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity197 = C2300181Etx.f;
                return new AbstractC1809450x4u(iApiRuntime, apiInfoEntity197) { // from class: X.0x4x
                };
            case 1582448962:
                if (apiName.equals("createUploadTask")) {
                    return new CreateUploadTaskApiHandler(iApiRuntime, C2300181Etx.LLF);
                }
                return null;
            case 1620845941:
                if (apiName.equals("createHeliumCameraEnvSync")) {
                    return new C2300581Eub(iApiRuntime, C2300181Etx.b0);
                }
                return null;
            case 1626899036:
                if (apiName.equals("setMediaVolume")) {
                    return new SetMediaVolumeApiHandler(iApiRuntime, C2300181Etx.LJJII);
                }
                return null;
            case 1630233946:
                if (apiName.equals("preloadFlowAd")) {
                    return new PreloadFlowAdApiHandler(iApiRuntime, C2300181Etx.LJJJJLL);
                }
                return null;
            case 1630526428:
                if (!apiName.equals("innerConfigNaviToolStatusUI")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity198 = C2300181Etx.LLLLIIL;
                return new AbstractC473090Ia8(iApiRuntime, apiInfoEntity198) { // from class: X.0IaA
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity198) { // from class: X.0Ia8
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C473100Ia9 c473100Ia9 = new C473100Ia9(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c473100Ia9.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                WebViewManager webViewManager = (WebViewManager) this.LIZ.getService(WebViewManager.class);
                                Integer num = c473100Ia9.LIZLLL;
                                Intrinsics.checkNotNullExpressionValue(num, "paramParser.webviewId");
                                WebViewManager.IRender render = webViewManager.getRender(num.intValue());
                                if (render != null) {
                                    if (((MiniAppStatusService) this.LIZ.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().isLaunchWithFloatStyle()) {
                                        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "cannot invoke in xscreen", 10401, 1, "D").build());
                                        return;
                                    }
                                    if (!render.getPage().getImmersiveLayoutEnabled()) {
                                        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "page has given webview id is not novel page", 10401, 2, "D").build());
                                        return;
                                    }
                                    if (c473100Ia9.LIZIZ != null) {
                                        InnerConfigNaviToolStatusUiService innerConfigNaviToolStatusUiService = (InnerConfigNaviToolStatusUiService) this.LIZ.getService(InnerConfigNaviToolStatusUiService.class);
                                        Integer num2 = c473100Ia9.LIZLLL;
                                        Intrinsics.checkNotNullExpressionValue(num2, "paramParser.webviewId");
                                        int iIntValue = num2.intValue();
                                        Boolean bool = c473100Ia9.LIZIZ;
                                        Intrinsics.checkNotNullExpressionValue(bool, "paramParser.toolBarVisible");
                                        innerConfigNaviToolStatusUiService.configCapsule(render, iIntValue, bool.booleanValue());
                                    }
                                    if (c473100Ia9.LIZJ != null) {
                                        InnerConfigNaviToolStatusUiService innerConfigNaviToolStatusUiService2 = (InnerConfigNaviToolStatusUiService) this.LIZ.getService(InnerConfigNaviToolStatusUiService.class);
                                        Integer num3 = c473100Ia9.LIZLLL;
                                        Intrinsics.checkNotNullExpressionValue(num3, "paramParser.webviewId");
                                        int iIntValue2 = num3.intValue();
                                        Boolean bool2 = c473100Ia9.LIZJ;
                                        Intrinsics.checkNotNullExpressionValue(bool2, "paramParser.statusBarVisible");
                                        innerConfigNaviToolStatusUiService2.configSystemBars(render, iIntValue2, bool2.booleanValue());
                                    }
                                    callbackOk();
                                    return;
                                }
                                callbackData(ApiCallbackData.Builder.createFail(getApiName(), "cannot find related page", 10401, 91, "F").build());
                            }

                            {
                                super(iApiRuntime, apiInfoEntity198);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity198, "apiInfoEntity");
                    }
                };
            case 1651364801:
                if (!apiName.equals("switchTab")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity199 = C2300181Etx.LLIIJLIL;
                return new C0JWI(iApiRuntime, apiInfoEntity199) { // from class: X.0JWK
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity199) { // from class: X.0JWI
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C0JWJ c0jwj = new C0JWJ(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c0jwj.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                final C0JWK c0jwk = (C0JWK) this;
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                RouteService routeService = (RouteService) c0jwk.LIZ.getService(RouteService.class);
                                String str = c0jwj.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.url");
                                routeService.switchTab(str, new InterfaceC473120IaB() { // from class: X.0JWH
                                    @Override // X.InterfaceC473120IaB
                                    public final void onSucceed() {
                                        callbackOk();
                                    }

                                    @Override // X.InterfaceC473120IaB
                                    public final void onFailed(C483960Irf error) {
                                        Intrinsics.checkNotNullParameter(error, "error");
                                        int i = error.LIZ;
                                        if (i != 1004) {
                                            if (i != 1010) {
                                                if (i != 1006) {
                                                    if (i != 1007) {
                                                        C0JWK c0jwk2 = c0jwk;
                                                        c0jwk2.callbackData(ApiCallbackData.Builder.createFail(c0jwk2.getApiName(), "top view is null", 21301, 1, "D").build());
                                                        return;
                                                    } else {
                                                        C0JWK c0jwk3 = c0jwk;
                                                        c0jwk3.callbackData(ApiCallbackData.Builder.createFail(c0jwk3.getApiName(), "The plugin page not found", 21104, 4, "D").build());
                                                        return;
                                                    }
                                                }
                                                C0JWK c0jwk4 = c0jwk;
                                                c0jwk4.callbackData(ApiCallbackData.Builder.createFail(c0jwk4.getApiName(), "The app launch page error", 21105, 10, "D").build());
                                                return;
                                            }
                                            C0JWK c0jwk5 = c0jwk;
                                            c0jwk5.callbackData(ApiCallbackData.Builder.createFail(c0jwk5.getApiName(), "The plugin not existed", 21000, 6, "D").build());
                                            return;
                                        }
                                        C0JWK c0jwk6 = c0jwk;
                                        c0jwk6.callbackData(ApiCallbackData.Builder.createFail(c0jwk6.getApiName(), "The target page is not tab", 21102, 2, "D").build());
                                    }
                                });
                            }

                            {
                                super(iApiRuntime, apiInfoEntity199);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity199, "apiInfoEntity");
                    }
                };
            case 1657694992:
                if (apiName.equals("readNovelData")) {
                    return new ReadNovelDataApiHandler(iApiRuntime, C2300181Etx.LJJJJJ);
                }
                return null;
            case 1669102778:
                if (!apiName.equals("updateGuideConditionStatus")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity200 = C2300181Etx.D;
                return new AbstractC2227411Bzs(iApiRuntime, apiInfoEntity200) { // from class: X.1Bzu
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity200) { // from class: X.1Bzs
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                Integer num;
                                C2227421Bzt c2227421Bzt = new C2227421Bzt(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2227421Bzt.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                Integer num2 = c2227421Bzt.LIZIZ;
                                if (num2 != null && num2.intValue() == 1 && (num = c2227421Bzt.LIZJ) != null && num.intValue() == 0) {
                                    ((RevisitGuideService) this.LIZ.getService(RevisitGuideService.class)).recordPaySuccess();
                                }
                            }

                            {
                                super(iApiRuntime, apiInfoEntity200);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity200, "apiInfoEntity");
                    }
                };
            case 1713034038:
                if (!apiName.equals("writeFileSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity201 = C2300181Etx.x0;
                return new AbstractC2224391Bv0(iApiRuntime, apiInfoEntity201) { // from class: X.1Bv1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity201) { // from class: X.1Bv0
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                ApiCallbackData apiCallbackDataBuildInternalError;
                                C2224421Bv3 c2224421Bv3 = new C2224421Bv3(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2224421Bv3.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                String str = c2224421Bv3.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.filePath");
                                FileService fileService = (FileService) this.LIZ.getService(FileService.class);
                                Object dataFromArrayBuffer = c2224421Bv3.LIZLLL;
                                if (dataFromArrayBuffer == null) {
                                    JSONArray jSONArray = c2224421Bv3.LJ;
                                    if (jSONArray != null) {
                                        dataFromArrayBuffer = ArrayBufferUtil.getDataFromArrayBuffer(jSONArray);
                                    } else {
                                        dataFromArrayBuffer = null;
                                    }
                                }
                                String str2 = c2224421Bv3.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(str2, "paramParser.encoding");
                                BaseResult baseResultWriteFile = fileService.writeFile(new WriteFileEntity$Request(str, dataFromArrayBuffer, str2, false));
                                switch (C2224251Bum.LIZ[baseResultWriteFile.type.ordinal()]) {
                                    case 1:
                                        return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                                    case 2:
                                        ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), String.format("permission denied, %s%s", getApiName(), C400180Ffp.LIZ(str)), 21101, 1, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "{\n                buildW…(filePath))\n            }");
                                        return apiCallbackDataBuild;
                                    case 3:
                                        ApiCallbackData apiCallbackDataBuild2 = ApiCallbackData.Builder.createFail(getApiName(), String.format("no such file or directory, %s%s", getApiName(), C400180Ffp.LIZ(str)), 21102, 2, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild2, "{\n                buildN…(filePath))\n            }");
                                        return apiCallbackDataBuild2;
                                    case 4:
                                        ApiCallbackData apiCallbackDataBuild3 = ApiCallbackData.Builder.createFail(getApiName(), "user dir saved file size limit exceeded", 21103, 3, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild3, "{\n                buildOverSize()\n            }");
                                        return apiCallbackDataBuild3;
                                    case 5:
                                        ApiCallbackData apiCallbackDataBuild4 = ApiCallbackData.Builder.createFail(getApiName(), String.format("operation not permitted, %s%s", getApiName(), C400180Ffp.LIZ(c2224421Bv3.LIZIZ)), 21104, 4, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild4, "{\n                buildI….filePath))\n            }");
                                        return apiCallbackDataBuild4;
                                    case 6:
                                        return AbsApiHandler.Companion.buildParamInvalid(getApiName(), "data");
                                    default:
                                        Throwable throwable = baseResultWriteFile.getThrowable();
                                        if (throwable == null || (apiCallbackDataBuildInternalError = buildInternalError(StackUtil.getStackInfoFromThrowable(throwable, 1, 5))) == null) {
                                            return buildInternalError("operation fail");
                                        }
                                        return apiCallbackDataBuildInternalError;
                                }
                            }

                            {
                                super(iApiRuntime, apiInfoEntity201);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity201, "apiInfoEntity");
                    }
                };
            case 1714085202:
                if (!apiName.equals("getNetworkType")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity202 = C2300181Etx.c;
                return new AbstractC1804230wwU(iApiRuntime, apiInfoEntity202) { // from class: X.0wwT
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        C1804240wwV c1804240wwV = new C1804240wwV();
                        c1804240wwV.LIZ.put("networkType", ((DeviceService) this.LIZ.getService(DeviceService.class)).getNetworkManager().getNetworkType());
                        c1804240wwV.LIZ.put("networkLeveL", Integer.valueOf(((BdpNetworkService) BdpManager.getInst().getService(BdpNetworkService.class)).getNetQuality()));
                        callbackOk(c1804240wwV.LIZ);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity202);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity202, "apiInfoEntity");
                    }
                };
            case 1714611372:
                if (!apiName.equals("stopMock")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity203 = C2300181Etx.B;
                return new AbstractC478680Ij9(iApiRuntime, apiInfoEntity203) { // from class: X.0IjB
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity203) { // from class: X.0Ij9
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C478670Ij8 c478670Ij8 = new C478670Ij8(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c478670Ij8.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                if (DebugUtil.debug()) {
                                    MockService mockService = (MockService) this.LIZ.getService(MockService.class);
                                    String str = c478670Ij8.LIZIZ;
                                    Intrinsics.checkNotNullExpressionValue(str, "paramParser.mockType");
                                    JSONObject jSONObjectStopMock = mockService.stopMock(str);
                                    C478690IjA c478690IjA = new C478690IjA();
                                    c478690IjA.LIZ.put("data", jSONObjectStopMock);
                                    callbackOk(c478690IjA.LIZ);
                                    return;
                                }
                                callbackPlatformAuthDeny();
                            }

                            {
                                super(iApiRuntime, apiInfoEntity203);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity203, "apiInfoEntity");
                    }
                };
            case 1716613601:
                if (!apiName.equals("preloadImages")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity204 = C2300181Etx.LLLLLLZZ;
                return new AbstractC2225321BwV(iApiRuntime, apiInfoEntity204) { // from class: X.1BwW
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity204) { // from class: X.1BwV
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C2225311BwU c2225311BwU = new C2225311BwU(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2225311BwU.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                ArrayList arrayList = new ArrayList();
                                int length = c2225311BwU.LIZIZ.length();
                                for (int i = 0; i < length; i++) {
                                    String strOptString = c2225311BwU.LIZIZ.optString(i);
                                    if (strOptString != null) {
                                        arrayList.add(strOptString);
                                    }
                                }
                                WebImageCachePool.workerDownloadImages(this.LIZ, arrayList);
                                callbackOk();
                            }

                            {
                                super(iApiRuntime, apiInfoEntity204);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity204, "apiInfoEntity");
                    }
                };
            case 1717934873:
                if (!apiName.equals("compressImage")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity205 = C2300181Etx.LLJILLL;
                return new C0JVR(iApiRuntime, apiInfoEntity205) { // from class: X.0JVU
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity205) { // from class: X.0JVR
                            public final BdpAppContext LIZ;

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) throws JSONException {
                                C0JVS c0jvs = new C0JVS(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c0jvs.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                final C0JVU c0jvu = (C0JVU) this;
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                if (c0jvs.LIZJ.length() == 0) {
                                    c0jvu.callbackData(AbsApiHandler.Companion.buildParamInvalid(c0jvu.getApiName(), "src"));
                                    return;
                                }
                                if (c0jvs.LIZJ.length() == 1) {
                                    Object obj = c0jvs.LIZJ.get(0);
                                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                                    if (C0JVT.LIZ((String) obj)) {
                                        c0jvu.callbackData(AbsApiHandler.Companion.buildParamInvalid(c0jvu.getApiName(), "src"));
                                        return;
                                    }
                                }
                                final ArrayList arrayList = new ArrayList();
                                int length = c0jvs.LIZJ.length();
                                for (int i = 0; i < length; i++) {
                                    Object obj2 = c0jvs.LIZJ.get(i);
                                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                                    arrayList.add(obj2);
                                }
                                ImageService imageService = (ImageService) c0jvu.LIZ.getService(ImageService.class);
                                Integer num = c0jvs.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(num, "paramParser.quality");
                                imageService.compressImage(arrayList, num.intValue(), new ImageService.ResultCallback<List<? extends String>>() { // from class: X.0JVP
                                    @Override // com.bytedance.bdp.appbase.service.protocol.media.ImageService.ResultCallback
                                    public final void onSucceed(List<? extends String> list) {
                                        List<? extends String> result = list;
                                        Intrinsics.checkNotNullParameter(result, "result");
                                        C0JVU c0jvu2 = c0jvu;
                                        C0JVQ c0jvq = new C0JVQ();
                                        c0jvq.LIZ.put("tempFilePath", new JSONArray((Collection) result));
                                        c0jvu2.callbackOk(c0jvq.LIZ);
                                    }

                                    @Override // com.bytedance.bdp.appbase.service.protocol.media.ImageService.ResultCallback
                                    public final void onFailed(int i2, String extraMsg) {
                                        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                                        if (i2 != 1) {
                                            if (i2 != 2) {
                                                if (i2 != 4) {
                                                    if (i2 != 9) {
                                                        C0JVU c0jvu2 = c0jvu;
                                                        StringBuilder sb = StringBuilderCache.get();
                                                        sb.append("cause: ");
                                                        sb.append(i2);
                                                        sb.append(", errMsg: ");
                                                        sb.append(extraMsg);
                                                        c0jvu2.callbackInternalError(StringBuilderCache.release(sb));
                                                        return;
                                                    }
                                                    C0JVU c0jvu3 = c0jvu;
                                                    c0jvu3.callbackData(ApiCallbackData.Builder.createFail(c0jvu3.getApiName(), "batch compress images fail", 21104, 4, "F").build());
                                                    return;
                                                }
                                                C0JVU c0jvu4 = c0jvu;
                                                c0jvu4.callbackData(ApiCallbackData.Builder.createFail(c0jvu4.getApiName(), "decode image fail", 21102, 2, "D").build());
                                                return;
                                            }
                                            C0JVU c0jvu5 = c0jvu;
                                            c0jvu5.callbackData(ApiCallbackData.Builder.createFail(c0jvu5.getApiName(), String.format("permission denied, %s %s", "read", extraMsg), 21103, 3, "D").build());
                                            return;
                                        }
                                        C0JVU c0jvu6 = c0jvu;
                                        c0jvu6.callbackData(ApiCallbackData.Builder.createFail(c0jvu6.getApiName(), String.format("no such file or directory %s", arrayList.get(0)), 21101, 1, "D").build());
                                    }
                                });
                            }

                            {
                                super(iApiRuntime, apiInfoEntity205);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity205, "apiInfoEntity");
                    }
                };
            case 1789114534:
                if (!apiName.equals("openSetting")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity206 = C2300181Etx.LLILLJJLI;
                return new AbstractC2300411EuK(iApiRuntime, apiInfoEntity206) { // from class: X.1Eu4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity206) { // from class: X.1EuK
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                final C2300441EuN c2300441EuN = new C2300441EuN(apiInvokeInfo2);
                                final C2300251Eu4 c2300251Eu4 = (C2300251Eu4) this;
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                final PreferenceService preferenceService = (PreferenceService) c2300251Eu4.LIZ.getService(PreferenceService.class);
                                Boolean bool = c2300441EuN.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(bool, "paramParser.withSubscriptions");
                                preferenceService.openSetting(bool.booleanValue(), new com.bytedance.bdp.appbase.service.protocol.preference.ResultCallback() { // from class: X.1EuL
                                    @Override // com.bytedance.bdp.appbase.service.protocol.preference.ResultCallback
                                    public final void onFailed(String extraMsg) {
                                        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                                        callbackInternalError(extraMsg);
                                    }

                                    @Override // com.bytedance.bdp.appbase.service.protocol.preference.ResultCallback
                                    public final void onSucceed(JSONObject result) {
                                        Intrinsics.checkNotNullParameter(result, "result");
                                        C2300461EuP c2300461EuP = new C2300461EuP();
                                        Boolean bool2 = c2300441EuN.LIZ;
                                        Intrinsics.checkNotNullExpressionValue(bool2, "paramParser.withNormalPermission");
                                        if (bool2.booleanValue()) {
                                            c2300461EuP.LIZ.put("authSetting", preferenceService.getAuthSetting());
                                        }
                                        Boolean bool3 = c2300441EuN.LIZJ;
                                        Intrinsics.checkNotNullExpressionValue(bool3, "paramParser.withSubscriptions");
                                        if (bool3.booleanValue()) {
                                            c2300461EuP.LIZ.put("subscriptionsSetting", preferenceService.getSubscriptionsSetting());
                                        }
                                        Boolean bool4 = c2300441EuN.LIZIZ;
                                        Intrinsics.checkNotNullExpressionValue(bool4, "paramParser.withLifeServiceInfo");
                                        if (bool4.booleanValue()) {
                                            c2300461EuP.LIZ.put("lifeServiceSetting", preferenceService.getLifeServiceSetting());
                                        }
                                        callbackOk(c2300461EuP.LIZ);
                                    }
                                });
                            }

                            {
                                super(iApiRuntime, apiInfoEntity206);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity206, "apiInfoEntity");
                    }
                };
            case 1812190865:
                if (apiName.equals("removeLivePlayer")) {
                    return new RemoveLivePlayerApiHandler(iApiRuntime, C2300181Etx.LJJIJL);
                }
                return null;
            case 1814405187:
                if (apiName.equals("mapToScreen")) {
                    return new MapToScreenHandler(iApiRuntime, C2300181Etx.LJJLI);
                }
                return null;
            case 1814595221:
                if (apiName.equals("reportDiagnosePoints")) {
                    return new ReportDiagnosePointsApiHandler(iApiRuntime, C2300181Etx.LJIIIIZZ);
                }
                return null;
            case 1852984678:
                if (!apiName.equals("truncate")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity207 = C2300181Etx.B0;
                return new AbstractC2223911BuE(iApiRuntime, apiInfoEntity207) { // from class: X.1BuF
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity207) { // from class: X.1BuE
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                ApiCallbackData apiCallbackDataBuildInternalError;
                                C2223561Btf c2223561Btf = new C2223561Btf(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c2223561Btf.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                String str = c2223561Btf.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.filePath");
                                FileService fileService = (FileService) this.LIZ.getService(FileService.class);
                                Long l = c2223561Btf.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(l, "paramParser.length");
                                BaseResult baseResultTruncate = fileService.truncate(new TruncateEntity$Request(str, l.longValue()));
                                int i = C2224021BuP.LIZ[baseResultTruncate.type.ordinal()];
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            if (i != 4) {
                                                if (i != 5) {
                                                    Throwable throwable = baseResultTruncate.getThrowable();
                                                    if (throwable == null || (apiCallbackDataBuildInternalError = buildInternalError(StackUtil.getStackInfoFromThrowable(throwable, 1, 5))) == null) {
                                                        return buildInternalError("operation fail");
                                                    }
                                                    return apiCallbackDataBuildInternalError;
                                                }
                                                ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), String.format("operation not permitted, %s%s", getApiName(), C400180Ffp.LIZ(c2223561Btf.LIZIZ)), 21104, 4, "D").build();
                                                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "{\n                buildI….filePath))\n            }");
                                                return apiCallbackDataBuild;
                                            }
                                            ApiCallbackData apiCallbackDataBuild2 = ApiCallbackData.Builder.createFail(getApiName(), "user dir saved file size limit exceeded", 21103, 3, "D").build();
                                            Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild2, "{\n                buildOverSize()\n            }");
                                            return apiCallbackDataBuild2;
                                        }
                                        ApiCallbackData apiCallbackDataBuild3 = ApiCallbackData.Builder.createFail(getApiName(), String.format("no such file or directory, %s%s", getApiName(), C400180Ffp.LIZ(str)), 21102, 2, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild3, "{\n                buildN…(filePath))\n            }");
                                        return apiCallbackDataBuild3;
                                    }
                                    ApiCallbackData apiCallbackDataBuild4 = ApiCallbackData.Builder.createFail(getApiName(), String.format("permission denied, %s%s", getApiName(), C400180Ffp.LIZ(str)), 21101, 1, "D").build();
                                    Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild4, "{\n                buildW…(filePath))\n            }");
                                    return apiCallbackDataBuild4;
                                }
                                return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                            }

                            {
                                super(iApiRuntime, apiInfoEntity207);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity207, "apiInfoEntity");
                    }
                };
            case 1856784820:
                if (!apiName.equals("createSocketTask")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity208 = C2300181Etx.LLFZ;
                return new C1C6A(iApiRuntime, apiInfoEntity208) { // from class: X.1C6F
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsSyncApiHandler(iApiRuntime, apiInfoEntity208) { // from class: X.1C6A
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(final ApiInvokeInfo apiInvokeInfo2) {
                                int i;
                                C1C6D c1c6d = new C1C6D(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1c6d.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                final C1C6F c1c6f = (C1C6F) this;
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                Boolean bool = c1c6d.LJ;
                                Intrinsics.checkNotNullExpressionValue(bool, "paramParser.useDouyinCloud");
                                if (!bool.booleanValue()) {
                                    PermissionService permissionService = (PermissionService) c1c6f.LIZ.getService(PermissionService.class);
                                    String str = c1c6d.LIZIZ;
                                    Intrinsics.checkNotNullExpressionValue(str, "paramParser.url");
                                    ExtendOperateResult<UrlPermissionError> extendOperateResultCheckUrlPermission = permissionService.checkUrlPermission("socket", str, null);
                                    if (!extendOperateResultCheckUrlPermission.isSuccess() && !extendOperateResultCheckUrlPermission.isSuccess()) {
                                        UrlPermissionError urlPermissionError = (UrlPermissionError) extendOperateResultCheckUrlPermission.getFailType();
                                        if (urlPermissionError == null) {
                                            i = -1;
                                        } else {
                                            i = C1C7K.LIZ[urlPermissionError.ordinal()];
                                        }
                                        if (i != 1) {
                                            if (i != 2) {
                                                if (i != 3) {
                                                    return AbsApiHandler.buildUnknownError$default(c1c6f, c1c6f.getApiName(), null, 2, null);
                                                }
                                                ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(c1c6f.getApiName(), String.format("url use invalid protocol, url == %s, url support protocol is %s", c1c6d.LIZIZ, extendOperateResultCheckUrlPermission.getErrMsg()), 21100, 99, "D").build();
                                                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "buildInvalidProtocol(par…issionCheckResult.errMsg)");
                                                return apiCallbackDataBuild;
                                            }
                                            ApiCallbackData apiCallbackDataBuild2 = ApiCallbackData.Builder.createFail(c1c6f.getApiName(), String.format("url is invalid, url == %s", c1c6d.LIZIZ), 21100, 99, "D").build();
                                            Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild2, "buildInvalidUrl(paramParser.url)");
                                            return apiCallbackDataBuild2;
                                        }
                                        ApiCallbackData apiCallbackDataBuild3 = ApiCallbackData.Builder.createFail(c1c6f.getApiName(), String.format("url not in domain list, url == %s", c1c6d.LIZIZ), 21100, 1, "D").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild3, "buildInvalidDomain(paramParser.url)");
                                        return apiCallbackDataBuild3;
                                    }
                                }
                                String str2 = NetInfoCollector.LIZ;
                                NetInfoCollector.NetType netType = NetInfoCollector.NetType.API;
                                String str3 = c1c6d.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str3, "paramParser.url");
                                NetInfoCollector.LIZ(netType, str3, "socket");
                                NetRequestService netRequestService = (NetRequestService) c1c6f.LIZ.getService(NetRequestService.class);
                                String str4 = c1c6d.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str4, "paramParser.url");
                                SocketRequest.RequestResult requestResultAddSocketRequest = netRequestService.addSocketRequest(new SocketRequest.RequestTask(str4, c1c6d.LIZJ, c1c6d.LIZLLL, c1c6d.LJFF), new SocketRequest.Callback() { // from class: X.1C6C
                                    @Override // com.bytedance.bdp.appbase.service.protocol.request.entity.SocketRequest.Callback
                                    public final void onStateChanged(SocketRequest.RequestState requestState) {
                                        Intrinsics.checkNotNullParameter(requestState, "requestState");
                                        C1C6K c1c6k = new C1C6K();
                                        getClass();
                                        c1c6k.LIZ.put("socketTaskId", Integer.valueOf(requestState.socketTaskId));
                                        c1c6k.LIZ.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "onSocketTaskStateChange:ok");
                                        c1c6k.LIZ.put("protocolType", requestState.protocolType);
                                        c1c6k.LIZ.put("socketType", requestState.socketType);
                                        int i2 = C1C6J.LIZ[requestState.stateType.ordinal()];
                                        if (i2 != 1) {
                                            if (i2 != 2) {
                                                if (i2 != 3 && i2 != 4) {
                                                    if (i2 == 5) {
                                                        BdpLogger.i("CreateSocketTaskApiHandler", "onStateChanged", requestState);
                                                        c1c6k.LIZ.put("state", "error");
                                                        c1c6k.LIZ.put(MiPushCommandMessage.KEY_REASON, requestState.reason);
                                                        c1c6k.LIZ.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, requestState.reason);
                                                    }
                                                } else {
                                                    BdpLogger.i("CreateSocketTaskApiHandler", "onStateChanged", requestState);
                                                    c1c6k.LIZ.put("state", "close");
                                                    c1c6k.LIZ.put("code", requestState.code);
                                                    c1c6k.LIZ.put(MiPushCommandMessage.KEY_REASON, requestState.reason);
                                                    c1c6k.LIZ.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, requestState.reason);
                                                }
                                            } else {
                                                if (DebugUtil.DEBUGLOG) {
                                                    BdpLogger.d("CreateSocketTaskApiHandler", "onStateChanged", requestState);
                                                }
                                                c1c6k.LIZ.put("state", "message");
                                                String str5 = requestState.text;
                                                if (str5 != null) {
                                                    c1c6k.LIZ.put("data", str5);
                                                }
                                                byte[] bArr = requestState.bytes;
                                                if (bArr != null) {
                                                    c1c6k.LIZ.put("__nativeBuffers__", ArrayBufferUtil.fillDataInArrayBuffer(bArr));
                                                }
                                            }
                                        } else {
                                            BdpLogger.i("CreateSocketTaskApiHandler", "onStateChanged", requestState);
                                            c1c6k.LIZ.put("state", "open");
                                            if (!StringsKt__StringsKt.isBlank(requestState.stringHeaders)) {
                                                c1c6k.LIZ.put("header", requestState.stringHeaders);
                                            } else if (requestState.jsonHeaders.length() > 0) {
                                                c1c6k.LIZ.put("header", requestState.jsonHeaders);
                                            }
                                        }
                                        apiInvokeInfo2.getApiRuntime().handleApiInvoke(ApiInvokeInfo.Builder.Companion.create(getCurrentApiRuntime(), "onSocketTaskStateChange", new BdpCpApiInvokeParam(c1c6k.LIZ)).build());
                                    }
                                }, null);
                                C1C6G c1c6g = new C1C6G();
                                c1c6g.LIZ.put("socketTaskId", Integer.valueOf(requestResultAddSocketRequest.socketTaskId));
                                c1c6g.LIZ.put("socketType", requestResultAddSocketRequest.socketType);
                                return c1c6f.buildOkResult(c1c6g.LIZ);
                            }

                            {
                                super(iApiRuntime, apiInfoEntity208);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity208, "apiInfoEntity");
                    }
                };
            case 1862662092:
                if (!apiName.equals("navigateTo")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity209 = C2300181Etx.LLIIIJ;
                return new C0JWP(iApiRuntime, apiInfoEntity209) { // from class: X.0JWV
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity209) { // from class: X.0JWP
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                boolean z;
                                final C0JWQ c0jwq = new C0JWQ(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c0jwq.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                final C0JWV c0jwv = (C0JWV) this;
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                RouteService routeService = (RouteService) c0jwv.LIZ.getService(RouteService.class);
                                MiniAppLaunchConfig miniAppLaunchConfig = ((MiniAppStatusService) c0jwv.LIZ.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig();
                                Intrinsics.checkNotNullExpressionValue(miniAppLaunchConfig, "context.getService(MiniA…java).miniAppLaunchConfig");
                                String str = c0jwq.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.url");
                                if (miniAppLaunchConfig.isLaunchWithFloatStyle() && miniAppLaunchConfig.isDragUpWhenHalState() && "fullScreen".equals(c0jwq.LIZJ)) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                routeService.navigateTo(str, z, new InterfaceC473120IaB() { // from class: X.0JWO
                                    @Override // X.InterfaceC473120IaB
                                    public final void onSucceed() {
                                        callbackOk();
                                    }

                                    @Override // X.InterfaceC473120IaB
                                    public final void onFailed(C483960Irf error) {
                                        Intrinsics.checkNotNullParameter(error, "error");
                                        int i = error.LIZ;
                                        if (i != 1000) {
                                            if (i != 1010) {
                                                switch (i) {
                                                    case 1005:
                                                        C0JWV c0jwv2 = c0jwv;
                                                        c0jwv2.callbackData(ApiCallbackData.Builder.createFail(c0jwv2.getApiName(), "Full screen player exists", 21103, 3, "D").build());
                                                        break;
                                                    case 1006:
                                                        C0JWV c0jwv3 = c0jwv;
                                                        c0jwv3.callbackData(ApiCallbackData.Builder.createFail(c0jwv3.getApiName(), "The app launch page error", 21105, 10, "D").build());
                                                        break;
                                                    case 1007:
                                                        C0JWV c0jwv4 = c0jwv;
                                                        c0jwv4.callbackData(ApiCallbackData.Builder.createFail(c0jwv4.getApiName(), "The plugin page not found", 21104, 4, "D").build());
                                                        break;
                                                    case 1008:
                                                        C0JWV c0jwv5 = c0jwv;
                                                        c0jwv5.callbackData(ApiCallbackData.Builder.createFail(c0jwv5.getApiName(), String.format("url \"%s\" is not in app.json", c0jwq.LIZIZ), 21500, 5, "D").build());
                                                        break;
                                                    default:
                                                        C0JWV c0jwv6 = c0jwv;
                                                        c0jwv6.callbackData(ApiCallbackData.Builder.createFail(c0jwv6.getApiName(), "Can only jump to non-tab pages", 21102, 2, "D").build());
                                                        break;
                                                }
                                                return;
                                            }
                                            C0JWV c0jwv7 = c0jwv;
                                            c0jwv7.callbackData(ApiCallbackData.Builder.createFail(c0jwv7.getApiName(), "The plugin not existed", 21000, 6, "D").build());
                                            return;
                                        }
                                        C0JWV c0jwv8 = c0jwv;
                                        c0jwv8.callbackData(ApiCallbackData.Builder.createFail(c0jwv8.getApiName(), String.format("Count of page jump is more then %s times", error.LIZIZ), 21101, 1, "D").build());
                                    }
                                });
                            }

                            {
                                super(iApiRuntime, apiInfoEntity209);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity209, "apiInfoEntity");
                    }
                };
            case 1887026814:
                if (!apiName.equals("clearPrefetchCache")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity210 = C2300181Etx.LLIIIILZ;
                return new AbstractC2227571C0i(iApiRuntime, apiInfoEntity210) { // from class: X.1C0k
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity210) { // from class: X.1C0i
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C2227581C0j c2227581C0j = new C2227581C0j(apiInvokeInfo2);
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                ArrayList arrayList = new ArrayList();
                                JSONArray jSONArray = c2227581C0j.LIZ;
                                if (jSONArray != null) {
                                    int length = jSONArray.length();
                                    for (int i = 0; i < length; i++) {
                                        arrayList.add(c2227581C0j.LIZ.optString(i));
                                    }
                                }
                                ((CpRequestService) this.LIZ.getService(CpRequestService.class)).clearPrefetchCache(arrayList);
                                callbackOk();
                            }

                            {
                                super(iApiRuntime, apiInfoEntity210);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity210, "apiInfoEntity");
                    }
                };
            case 1896900567:
                if (!apiName.equals("getEnterOptionsSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity211 = C2300181Etx.LJLIL;
                return new AbstractC473190IaI(iApiRuntime, apiInfoEntity211) { // from class: X.0IaH
                    /* JADX WARN: Removed duplicated region for block: B:6:0x002e A[PHI: r2
                      0x002e: PHI (r2v1 org.json.JSONObject) = (r2v0 org.json.JSONObject), (r2v5 org.json.JSONObject) binds: [B:3:0x0013, B:5:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData handleApi(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo r4) throws org.json.JSONException {
                        /*
                            r3 = this;
                            java.lang.String r0 = "apiInvokeInfo"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r3.LIZ
                            java.lang.Class<com.tt.miniapp.jsbridge.JscCoreService> r0 = com.tt.miniapp.jsbridge.JscCoreService.class
                            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
                            com.tt.miniapp.jsbridge.JscCoreService r0 = (com.tt.miniapp.jsbridge.JscCoreService) r0
                            org.json.JSONObject r2 = r0.getCacheAppLaunchData()
                            if (r2 != 0) goto L2e
                            com.bytedance.bdp.bdpbase.manager.BdpManager r1 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
                            java.lang.Class<com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService> r0 = com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService.class
                            com.bytedance.bdp.bdpbase.service.IBdpService r2 = r1.getService(r0)
                            com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService r2 = (com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService) r2
                            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r3.LIZ
                            java.lang.String r0 = "context"
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                            org.json.JSONObject r2 = r2.getAppLaunchData(r1)
                            if (r2 == 0) goto L47
                        L2e:
                            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r3.LIZ
                            java.lang.Class<com.tt.miniapp.report.pagetimeline.PageTimeline> r0 = com.tt.miniapp.report.pagetimeline.PageTimeline.class
                            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
                            com.tt.miniapp.report.pagetimeline.PageTimeline r0 = (com.tt.miniapp.report.pagetimeline.PageTimeline) r0
                            com.tt.miniapp.report.pagetimeline.RouteType r1 = r0.getCurLaunchType()
                            com.tt.miniapp.report.pagetimeline.RouteType$ColdBoot r0 = com.tt.miniapp.report.pagetimeline.RouteType.ColdBoot.INSTANCE
                            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                            java.lang.String r0 = "isColdBoot"
                            r2.put(r0, r1)
                        L47:
                            com.bytedance.bdp.appbase.base.entity.SandboxJsonObject r0 = new com.bytedance.bdp.appbase.base.entity.SandboxJsonObject
                            r0.<init>(r2)
                            com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r0 = r3.buildOkResult(r0)
                            return r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C473180IaH.handleApi(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo):com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity211);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity211, "apiInfoEntity");
                    }
                };
            case 1907068440:
                if (apiName.equals("createRequestTask")) {
                    return new CreateRequestTaskApiHandler(iApiRuntime, C2300181Etx.LJLLJ);
                }
                return null;
            case 1928371302:
                if (!apiName.equals("getGeneralInfoForClueForm")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity212 = C2300181Etx.LJJLIIJ;
                return new AbstractC1801340wrp(iApiRuntime, apiInfoEntity212) { // from class: X.0wro
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) throws JSONException {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        JSONObject netCommonParams = ((InnerService) this.LIZ.getService(InnerService.class)).getNetCommonParams();
                        if (netCommonParams == null) {
                            callbackData(ApiCallbackData.Builder.createFail(getApiName(), "get net common params fail", 21100, 1, "D").build());
                            return;
                        }
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("device_id", netCommonParams.opt("device_id"));
                        jSONObject.put("ac", netCommonParams.opt("ac"));
                        jSONObject.put("aid", netCommonParams.opt("aid"));
                        jSONObject.put("app_name", netCommonParams.opt("app_name"));
                        jSONObject.put("version_code", netCommonParams.opt("version_code"));
                        jSONObject.put("version_name", netCommonParams.opt("version_name"));
                        jSONObject.put("device_platform", netCommonParams.opt("device_platform"));
                        jSONObject.put("device_type", netCommonParams.opt("device_type"));
                        C1801350wrq c1801350wrq = new C1801350wrq();
                        c1801350wrq.LIZ.put("info", jSONObject);
                        callbackOk(c1801350wrq.LIZ);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity212);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity212, "apiInfoEntity");
                    }
                };
            case 1930376107:
                if (!apiName.equals("setSystemVolume")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity213 = C2300181Etx.LLZZJLIL;
                return new AbstractC1804290wwa(iApiRuntime, apiInfoEntity213) { // from class: X.0wwc
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsSyncApiHandler(iApiRuntime, apiInfoEntity213) { // from class: X.0wwa
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C1804300wwb c1804300wwb = new C1804300wwb(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c1804300wwb.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                double dFloatValue = c1804300wwb.LIZIZ.floatValue();
                                if (0.0d <= dFloatValue && dFloatValue <= 1.0d) {
                                    DeviceService deviceService = (DeviceService) this.LIZ.getService(DeviceService.class);
                                    Float f = c1804300wwb.LIZIZ;
                                    Intrinsics.checkNotNullExpressionValue(f, "paramParser.value");
                                    BaseOperateResult systemVolume = deviceService.setSystemVolume(f.floatValue());
                                    if (systemVolume.isSuccess()) {
                                        return AbsSyncApiHandler.makeOkResult$default(this, null, 1, null);
                                    }
                                    return buildCommonError(systemVolume);
                                }
                                return buildParamOutOfRange("value", 0, 1);
                            }

                            {
                                super(iApiRuntime, apiInfoEntity213);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity213, "apiInfoEntity");
                    }
                };
            case 1934000815:
                if (!apiName.equals("innerSetStorage")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity214 = C2300181Etx.S;
                return new AbstractC1802420wtZ(iApiRuntime, apiInfoEntity214) { // from class: X.0wtb
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity214) { // from class: X.0wtZ
                            public final BdpAppContext LIZ;

                            public final ApiCallbackData buildMissingParam(String str) {
                                return ApiCallbackData.Builder.createFail(getApiName(), String.format("%s is invalid", str), 20000, 99, "F").build();
                            }

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo v) {
                                /*
                                    Method dump skipped, instructions count: 255
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1802420wtZ.handleApi(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo):com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData");
                            }

                            {
                                super(iApiRuntime, apiInfoEntity214);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity214, "apiInfoEntity");
                    }
                };
            case 1985626968:
                if (!apiName.equals("isInUserFavoritesSync")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity215 = C2300181Etx.LLILLL;
                return new C0JO7(iApiRuntime, apiInfoEntity215) { // from class: X.0JO6
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        String str;
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        SandboxAppService sandboxAppService = (SandboxAppService) this.LIZ.getService(SandboxAppService.class);
                        FavoriteService favoriteService = (FavoriteService) this.LIZ.getService(FavoriteService.class);
                        String appId = sandboxAppService.getAppId();
                        if (appId == null) {
                            return buildInternalError("appId is null");
                        }
                        if (!sandboxAppService.isBox()) {
                            str = "";
                        } else {
                            str = "box app not support";
                        }
                        if (!favoriteService.isDisplayFavoriteEnter(false)) {
                            str = "favorites function offline";
                        }
                        if (!((HostInfoService) this.LIZ.getService(HostInfoService.class)).getHostAppUserInfo().isLogin()) {
                            str = "Client NOT login";
                        }
                        Set<String> data = favoriteService.getFavoritesFromLocal().getData();
                        if (data == null || !data.contains(appId)) {
                            str = "not added to favorites list";
                        }
                        boolean zAreEqual = Intrinsics.areEqual(str, "");
                        C0JO8 c0jo8 = new C0JO8();
                        c0jo8.LIZ.put("isIn", Boolean.valueOf(zAreEqual));
                        c0jo8.LIZ.put("msg", str);
                        SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                        sandboxJsonObject.put("data", c0jo8.LIZ.toJson());
                        return buildOkResult(sandboxJsonObject);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity215);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity215, "apiInfoEntity");
                    }
                };
            case 1991135443:
                if (apiName.equals("createRequestTaskSync")) {
                    return new CreateRequestTaskApiHandler(iApiRuntime, C2300181Etx.LJLLL);
                }
                return null;
            case 1999724200:
                if (!apiName.equals("updateGuideCondition")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity216 = C2300181Etx.u;
                return new AbstractC2223611Btk(iApiRuntime, apiInfoEntity216) { // from class: X.1Btl
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        ((RevisitGuideService) this.LIZ.getService(RevisitGuideService.class)).updateGuideCondition();
                        callbackOk();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity216);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity216, "apiInfoEntity");
                    }
                };
            case 2014655581:
                if (!apiName.equals("setAudioState")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity217 = C2300181Etx.LLJJJIL;
                return new AbstractC1794840whL(iApiRuntime, apiInfoEntity217) { // from class: X.0whM
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsSyncApiHandler(iApiRuntime, apiInfoEntity217) { // from class: X.0whL
                            public final BdpAppContext LIZ;

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r0v4, types: [T, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData] */
                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(final ApiInvokeInfo apiInvokeInfo2) throws InterruptedException {
                                new Object(apiInvokeInfo2) { // from class: X.0whR
                                    {
                                        apiInvokeInfo2.getApiName();
                                        boolean z = apiInvokeInfo2.getParam("audioId", Integer.class) instanceof Integer;
                                        boolean z2 = apiInvokeInfo2.getParam("src", String.class) instanceof String;
                                        boolean z3 = apiInvokeInfo2.getParam("encrypt_token", String.class) instanceof String;
                                        boolean z4 = apiInvokeInfo2.getParam("startTime", Long.class) instanceof Long;
                                        boolean z5 = apiInvokeInfo2.getParam("paused", Boolean.class) instanceof Boolean;
                                        boolean z6 = apiInvokeInfo2.getParam("duration", Long.class) instanceof Long;
                                        boolean z7 = apiInvokeInfo2.getParam("obeyMuteSwitch", Boolean.class) instanceof Boolean;
                                        boolean z8 = apiInvokeInfo2.getParam("autoplay", Boolean.class) instanceof Boolean;
                                        boolean z9 = apiInvokeInfo2.getParam("loop", Boolean.class) instanceof Boolean;
                                        boolean z10 = apiInvokeInfo2.getParam("volume", Double.class) instanceof Double;
                                        boolean z11 = apiInvokeInfo2.getParam("recreate", Boolean.class) instanceof Boolean;
                                        boolean z12 = apiInvokeInfo2.getParam("playbackRate", Double.class) instanceof Double;
                                        boolean z13 = apiInvokeInfo2.getParam("referrerPolicy", String.class) instanceof String;
                                    }
                                };
                                final C1794850whM c1794850whM = (C1794850whM) this;
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                final CountDownLatch countDownLatch = new CountDownLatch(1);
                                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                objectRef.element = c1794850whM.buildUnknownError(c1794850whM.getApiName(), new IllegalStateException("No result callback called."));
                                ((AudioService) c1794850whM.LIZ.getService(AudioService.class)).setAudioState(apiInvokeInfo2.getJsonParams().toString(), new AudioService.ResultLessCallback() { // from class: X.0whK
                                    /* JADX WARN: Type inference failed for: r0v1, types: [T, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData] */
                                    @Override // com.bytedance.bdp.appbase.service.protocol.media.AudioService.ResultLessCallback
                                    public final void onSucceed() {
                                        objectRef.element = AbsSyncApiHandler.buildOkResult$default(c1794850whM, null, 1, null);
                                        countDownLatch.countDown();
                                    }

                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // com.bytedance.bdp.appbase.service.protocol.media.AudioService.ResultLessCallback
                                    public final void onFailed(int i, String extraMsg) {
                                        T tBuild;
                                        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                                        Ref.ObjectRef<ApiCallbackData> objectRef2 = objectRef;
                                        if (i != 3) {
                                            if (i != 5) {
                                                if (i != 6) {
                                                    if (i != 7) {
                                                        tBuild = buildInternalError(extraMsg);
                                                    } else {
                                                        tBuild = ApiCallbackData.Builder.createFail(getApiName(), "audio focus request fail ", 21103, 4, "U").build();
                                                    }
                                                } else {
                                                    tBuild = ApiCallbackData.Builder.createFail(getApiName(), String.format("%s", extraMsg), 21101, 3, "D").build();
                                                }
                                            } else {
                                                tBuild = ApiCallbackData.Builder.createFail(getApiName(), String.format("%s", extraMsg), 21100, 1, "D").build();
                                            }
                                        } else {
                                            tBuild = ApiCallbackData.Builder.createFail(getApiName(), "audio not exist", 21102, 2, "D").build();
                                        }
                                        objectRef2.element = tBuild;
                                        countDownLatch.countDown();
                                    }
                                });
                                countDownLatch.await();
                                return (ApiCallbackData) objectRef.element;
                            }

                            {
                                super(iApiRuntime, apiInfoEntity217);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity217, "apiInfoEntity");
                    }
                };
            case 2040026255:
                if (!apiName.equals("innerGetMetaData")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity218 = C2300181Etx.LLLLZ;
                return new AbstractC495520JOp(iApiRuntime, apiInfoEntity218) { // from class: X.0JOs
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsTwinApiHandler(iApiRuntime, apiInfoEntity218) { // from class: X.0JOp
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                boolean z;
                                Object string;
                                C495530JOq c495530JOq = new C495530JOq(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c495530JOq.LIZ;
                                if (apiCallbackData != null) {
                                    return apiCallbackData;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                String str = c495530JOq.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "paramParser.key");
                                if (str.length() == 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), String.format("%s is invalid", "key"), 20000, 99, "F").build();
                                    Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "buildMissingParam(\"key\")");
                                    return apiCallbackDataBuild;
                                }
                                boolean zAreEqual = Intrinsics.areEqual(c495530JOq.LIZJ, Boolean.TRUE);
                                try {
                                    MiniAppMetaInfo miniAppMetaInfo = ((AbsPkgSource) this.LIZ.getService(AbsPkgSource.class)).loadMiniAppFileDao().getOrThrow().metaInfo;
                                    Object objOpt = miniAppMetaInfo.getOriginData().opt(c495530JOq.LIZIZ);
                                    if (objOpt == null) {
                                        ApiCallbackData apiCallbackDataBuild2 = ApiCallbackData.Builder.createFail(getApiName(), String.format("data not found, key=%s", c495530JOq.LIZIZ), 21101, 1, "F").build();
                                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild2, "buildDataNotFound(paramParser.key)");
                                        return apiCallbackDataBuild2;
                                    }
                                    if (zAreEqual) {
                                        if (objOpt instanceof String) {
                                            string = SafetyUtil.AESEncrypt(miniAppMetaInfo.getEncryKey(), miniAppMetaInfo.getEncryIV(), (String) objOpt);
                                            if (string == null) {
                                                string = "";
                                            }
                                        } else {
                                            return buildInternalError("type error");
                                        }
                                    } else if ((objOpt instanceof Number) || (objOpt instanceof Boolean)) {
                                        string = (Serializable) objOpt;
                                    } else {
                                        string = objOpt.toString();
                                    }
                                    C495540JOr c495540JOr = new C495540JOr();
                                    c495540JOr.LIZ.put("data", string);
                                    return buildOkResult(c495540JOr.LIZ);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.bd.cp.im.ha.inn22.api22", "hapi", "java/lang/Throwable", ProfileManager.VERSION);
                                    String stackTraceString = Log.getStackTraceString(th);
                                    Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(t)");
                                    return buildInternalError(stackTraceString);
                                }
                            }

                            {
                                super(iApiRuntime, apiInfoEntity218);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity218, "apiInfoEntity");
                    }
                };
            case 2046820512:
                if (!apiName.equals("setNavigateBackInterception")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity219 = C2300181Etx.f4858J;
                return new AbstractC493580JHd(iApiRuntime, apiInfoEntity219) { // from class: X.0JHf
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity219) { // from class: X.0JHd
                            public final BdpAppContext LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                C493590JHe c493590JHe = new C493590JHe(apiInvokeInfo2);
                                ApiCallbackData apiCallbackData = c493590JHe.LIZ;
                                if (apiCallbackData != null) {
                                    callbackData(apiCallbackData);
                                    return;
                                }
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                Object param = apiInvokeInfo2.getParam("webViewId", Integer.TYPE);
                                Object param2 = apiInvokeInfo2.getParam("routeId", String.class);
                                if (param != null && param2 != null) {
                                    String str = c493590JHe.LIZIZ;
                                    Intrinsics.checkNotNullExpressionValue(str, "paramParser.state");
                                    ((PageContainerService) this.LIZ.getService(PageContainerService.class)).setNavigateBackInterception(((Integer) param).intValue(), (String) param2, str);
                                }
                                callbackOk();
                            }

                            {
                                super(iApiRuntime, apiInfoEntity219);
                                this.LIZ = iApiRuntime.getAppContext();
                            }
                        };
                        Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity219, "apiInfoEntity");
                    }
                };
            case 2052948821:
                if (apiName.equals("createInnerRequestTaskSync")) {
                    return new CreateRequestTaskApiHandler(iApiRuntime, C2300181Etx.LJLZ);
                }
                return null;
            case 2071405409:
                if (apiName.equals("showShareMenu")) {
                    return new C0JD4(iApiRuntime, C2300181Etx.LLLLLZIL);
                }
                return null;
            case 2072157550:
                if (!apiName.equals("checkShortcut")) {
                    return null;
                }
                final ApiInfoEntity apiInfoEntity220 = C2300181Etx.LLILIL;
                return new C0JLY(iApiRuntime, apiInfoEntity220) { // from class: X.0JLV
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        ShortcutService shortcutService = (ShortcutService) this.LIZ.getService(ShortcutService.class);
                        if (!shortcutService.isSupported()) {
                            callbackFeatureNotSupport();
                        } else {
                            shortcutService.checkShortcut(new ShortcutRequest(1, shortcutService.getShortcutEntityFromContext()), new ShortcutResultCallback() { // from class: X.0JLW
                                @Override // com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ShortcutResultCallback
                                public final void onFail(ShortcutResultCallback.ShortcutError error) {
                                    Intrinsics.checkNotNullParameter(error, "error");
                                    if (C442130HFg.LIZ[error.ordinal()] == 1) {
                                        callbackFeatureNotSupport();
                                    } else {
                                        C0JLV c0jlv = this.LIZ;
                                        c0jlv.callbackData(ApiCallbackData.Builder.createFail(c0jlv.getApiName(), "check shortcut fail", 21101, 1, "F").build());
                                    }
                                }

                                @Override // com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ShortcutResultCallback
                                public final void onSuccess(ShortcutResultCallback.ShortcutInfo shortcutInfo) throws JSONException {
                                    boolean z;
                                    C0JLV c0jlv = this.LIZ;
                                    C494590JLa c494590JLa = new C494590JLa();
                                    JSONObject jSONObject = new JSONObject();
                                    boolean z2 = false;
                                    if (shortcutInfo != null) {
                                        z = shortcutInfo.LIZ;
                                    } else {
                                        z = false;
                                    }
                                    jSONObject.put("exist", z);
                                    if (shortcutInfo != null) {
                                        z2 = shortcutInfo.LIZIZ;
                                    }
                                    jSONObject.put("needUpdate", z2);
                                    c494590JLa.LIZ.put("status", jSONObject);
                                    c0jlv.callbackOk(c494590JLa.LIZ);
                                }
                            });
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(iApiRuntime, apiInfoEntity220);
                        Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                        Intrinsics.checkNotNullParameter(apiInfoEntity220, "apiInfoEntity");
                    }
                };
            case 2091319685:
                if (apiName.equals("updateHTMLWebView")) {
                    return new UpdateWebViewApiHandler(iApiRuntime, C2300181Etx.LJJIIJZLJL);
                }
                return null;
            case 2112368109:
                if (apiName.equals("readFileSync")) {
                    return new C2224451Bv6(iApiRuntime, C2300181Etx.v0);
                }
                return null;
            case 2141906060:
                if (apiName.equals("getAudioStateSync")) {
                    return new C1795230why(iApiRuntime, C2300181Etx.LLJJJJJIL);
                }
                return null;
            default:
                return null;
        }
    }

    public static void LIZ() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(RandomValuesApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ShowModalApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ShowActionSheetApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateRtcRoomContextApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateRtcRoomContextApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetUserCryptoKeyApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetStrategosResponseApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(JsbInvocationGuardApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ReportDiagnosePointsApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(StartGyroscopeApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(StopGyroscopeApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(DeviceInfoApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiCanIUseHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetPageTextAndImageApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(LineUpEndApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ExceptionalLineUpApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SetInputKeyboardConfigApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateWebVideoApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(PauseOtherPlayerApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateWebLivePlayerApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(InsertVideoPlayerApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(UpdateVideoPlayerApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateVideoContextApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(RemoveVideoPlayerApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(VideoEventApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SetVideoWaterMarkApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SetMediaVolumeApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetMediaVolumeApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(InsertWebViewApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(UpdateWebViewApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(RemoveWebViewApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ShowLivePreviewApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(DestroyLivePreviewApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(InsertLivePlayerApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(UpdateLivePlayerApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateLivePlayerContextApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(RemoveLivePlayerApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SetLivePlayerWaterMarkApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(StartCameraRecordApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(StopCameraRecordApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(InsertRtcRoomApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(UpdateRtcRoomApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(RemoveRtcRoomApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetRenderEnvSyncApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(WriteNovelDataApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(WriteNovelDataApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ReadNovelDataApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ReadNovelDataApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(DeleteNovelDataApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(DeleteNovelDataApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(PreloadFlowAdApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1794750whC.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C482210Ioq.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2227701C0v.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1808830x3u.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1808800x3r.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(TranslateMarkerHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MoveAlongHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MapToScreenHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ScreenToMapHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SetLocMarkerIconHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SetCenterOffsetHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OpenMapApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AddGroundOverlayHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(UpdateGroundOverlayHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(RemoveGroundOverlayHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1798790wni.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1801330wro.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2228011C2a.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2228011C2a.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1796920wkh.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1794820whJ.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1796650wkG.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C473050Ia4.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C473070Ia6.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C474210Ibw.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2229331C7c.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2228161C2p.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2228161C2p.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C473180IaH.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C473020Ia1.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1800430wqM.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1C98.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1C4Q.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1800490wqS.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2227671C0s.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2300221Eu1.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SentryReportApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C0JHL.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C478240IiR.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C477310Igw.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateRequestTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateRequestTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2228281C3b.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateRequestTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateRequestTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2228281C3b.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateDownloadTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2229261C6v.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateDownloadTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2229261C6v.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateUploadTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2229291C6y.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateUploadTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2229291C6y.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1C6F.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2229061C6b.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateEventSourceTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateEventSourceTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2228381C3l.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2227591C0k.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C0JWV.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C0JWU.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C0JWW.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C0JWF.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C0JWK.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C0JWC.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1800770wqu.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1801240wrf.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C496190JRe.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C497110JUs.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C479040Ijj.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C0JLV.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiAddShortcutHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2300241Eu3.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2300251Eu4.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C0JO6.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AddToFavoritesApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AddToUserFavoritesApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetFavoritesListApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(RemoveFromFavoritesApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SortFavoritesApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ShowFavoriteGuideApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C496950JUc.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1798980wo1.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C0JJO.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1793340wev.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C0JVU.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C0JVO.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2227301Bzh.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2227301Bzh.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1793240wel.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1795660wif.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1795130who.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1794890whQ.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1794850whM.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1795230why.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1795230why.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1795270wi2.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1795000whb.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1794990wha.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1794950whW.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1795200whv.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1794000wfz.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1793930wfs.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1793960wfv.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1793250wem.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C497060JUn.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1798940wnx.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreatePreloadVideoTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperatePreloadVideoTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CanIUseVideoFormatApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C0JUK.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1801140wrV.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1800280wq7.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1800250wq4.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1800250wq4.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1799100woD.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1798630wnS.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1799110woE.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1798550wnK.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1798540wnJ.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1798540wnJ.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2223831Bu6.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2230321CAx.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2223591Bti.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2223871BuA.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C0JW6.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C0JW3.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2223691Bts.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1796980wkn.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1796770wkS.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C473110IaA.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1793370wey.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2223641Btn.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2223731Btw.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2300211Eu0.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1C0Z.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2227521C0d.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2223711Btu.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2300201Etz.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1C1D.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2223661Btp.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2225241BwN.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2225231BwM.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2225271BwQ.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2225531Bwq.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2225451Bwi.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2225411Bwe.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2225491Bwm.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2225371Bwa.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1CCZ.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2225331BwW.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C472980IZx.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C0JD4.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C0JD4.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C495550JOs.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C495550JOs.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1802110wt4.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1802110wt4.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1802540wtl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1802540wtl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1802190wtC.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1802190wtC.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1802510wti.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1802510wti.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1802260wtJ.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1802260wtJ.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1805550wyc.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1805570wye.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1805560wyd.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1805610wyi.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2300341EuD.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2300231Eu2.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1805140wxx.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1804190wwQ.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1805110wxu.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1800810wqy.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C0J1V.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C0J1V.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1804310wwc.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1804320wwd.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2228061C2f.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2228061C2f.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1804260wwX.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1804260wwX.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1804220wwT.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1809350x4k.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1809430x4s.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1809480x4x.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C495680JPf.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C472950IZu.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1C0V.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2225631Bx0.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2225661Bx3.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1807560x1r.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1807590x1u.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2300261Eu5.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C496290JRo.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C496330JRs.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2300511EuU.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1C4R.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1C16.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C481510Ini.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2223621Btl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2227641C0p.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C487920Iy3.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C0J82.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C0JWA.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C0J9K.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C478600Ij1.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C478700IjB.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(UpdateExitGuideWindowInfoApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2227431Bzu.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C473160IaF.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2229811C8y.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2229801C8x.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1804090wwG.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2223551Bte.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C493600JHf.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2224091BuW.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2224341Buv.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2224271Buo.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2223961BuJ.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2224961Bvv.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2225131BwC.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1802370wtU.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1802370wtU.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1802440wtb.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1802440wtb.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1802330wtQ.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1802330wtQ.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1802300wtN.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1802300wtN.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1802410wtY.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1802410wtY.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2300571Eua.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2300581Eub.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2223941BuH.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2223941BuH.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2224201Buh.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2224201Buh.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2224701BvV.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2224701BvV.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2224601BvL.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2224601BvL.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2224551BvG.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2224551BvG.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2224651BvQ.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2224651BvQ.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2224231Buk.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2224231Buk.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2224131Bua.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2224131Bua.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2223981BuL.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2223981BuL.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2224451Bv6.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2224451Bv6.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2224401Bv1.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2224401Bv1.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2224051BuS.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2224371Buy.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2224371Buy.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2223921BuF.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2223921BuF.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2225141BwD.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetLocationApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(StartLocationUpdateApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1801370wrs.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ChooseLocationApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C480390Ilu.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2300481EuR.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1802160wt9.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1802160wt9.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1802590wtq.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1802590wtq.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1802220wtF.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1802220wtF.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1802500wth.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1802500wth.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1802250wtI.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1802250wtI.class.getName());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.cp.apt.api.min15.fet.min117", "precla", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher
    public final Map<String, AbsApiHandler> getAllBaseApiHandler(final IApiRuntimeBase iApiRuntimeBase) {
        HashMap map = new HashMap();
        final ApiInfoEntity apiInfoEntity = C2300181Etx.LJJLJLI;
        map.put("getAppbrandSettingsSync", new AbstractC1796890wke(iApiRuntimeBase, apiInfoEntity) { // from class: X.0wkh
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                new AbsSyncApiHandler(iApiRuntimeBase, apiInfoEntity) { // from class: X.0wke
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) throws JSONException {
                        JSONObject settings;
                        JSONArray jSONArrayOptJSONArray;
                        C1796900wkf c1796900wkf = new C1796900wkf(apiInvokeInfo);
                        ApiCallbackData apiCallbackData = c1796900wkf.LIZ;
                        if (apiCallbackData != null) {
                            return apiCallbackData;
                        }
                        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
                        if (c1796900wkf.LIZIZ.length() == 0) {
                            ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), String.format("invalid param %s %s", "names", ""), 21100, 1, "F").build();
                            Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "buildInvalidSettingsParams(\"names\", \"\")");
                            return apiCallbackDataBuild;
                        }
                        JSONObject jSONObject = new JSONObject();
                        int length = c1796900wkf.LIZIZ.length();
                        for (int i = 0; i < length; i++) {
                            String name = c1796900wkf.LIZIZ.optString(i);
                            Intrinsics.checkNotNullExpressionValue(name, "name");
                            if (name.length() != 0) {
                                if (Intrinsics.areEqual("host", c1796900wkf.LIZLLL)) {
                                    settings = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson(name);
                                } else {
                                    settings = MiniAppSettingsHelper.getSettings(name);
                                }
                                if (settings == null) {
                                    jSONObject.put(name, new JSONObject());
                                } else {
                                    JSONObject jSONObject2 = c1796900wkf.LIZJ;
                                    if (jSONObject2 != null && (jSONArrayOptJSONArray = jSONObject2.optJSONArray(name)) != null && jSONArrayOptJSONArray.length() != 0) {
                                        int length2 = jSONArrayOptJSONArray.length();
                                        int i2 = 0;
                                        while (true) {
                                            if (i2 < length2) {
                                                String key = jSONArrayOptJSONArray.optString(i2);
                                                Intrinsics.checkNotNullExpressionValue(key, "key");
                                                if (key.length() == 0 || settings == null) {
                                                    break;
                                                }
                                                settings = settings.optJSONObject(key);
                                                i2++;
                                            } else if (settings == null) {
                                                break;
                                            }
                                        }
                                        settings = new JSONObject();
                                        jSONObject.put(name, settings);
                                    } else {
                                        jSONObject.put(name, settings);
                                    }
                                }
                            }
                        }
                        C1796910wkg c1796910wkg = new C1796910wkg();
                        c1796910wkg.LIZ.put("data", jSONObject);
                        return buildOkResult(c1796910wkg.LIZ);
                    }
                };
                Intrinsics.checkNotNullParameter(iApiRuntimeBase, "sandboxAppApiRuntime");
                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
            }
        });
        final ApiInfoEntity apiInfoEntity2 = C2300181Etx.LJJLL;
        map.put("exposeAppbrandSettingsSync", new AbstractC1794800whH(iApiRuntimeBase, apiInfoEntity2) { // from class: X.0whJ
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                new AbsSyncApiHandler(iApiRuntimeBase, apiInfoEntity2) { // from class: X.0whH
                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
                        C1794810whI c1794810whI = new C1794810whI(apiInvokeInfo);
                        ApiCallbackData apiCallbackData = c1794810whI.LIZ;
                        if (apiCallbackData != null) {
                            return apiCallbackData;
                        }
                        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
                        ArrayList arrayList = new ArrayList();
                        int length = c1794810whI.LIZIZ.length();
                        for (int i = 0; i < length; i++) {
                            arrayList.add(c1794810whI.LIZIZ.optString(i));
                        }
                        if (!((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).setExposeVids(arrayList)) {
                            return buildInternalError("setExposeVids failed");
                        }
                        return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                    }
                };
                Intrinsics.checkNotNullParameter(iApiRuntimeBase, "sandboxAppApiRuntime");
                Intrinsics.checkNotNullParameter(apiInfoEntity2, "apiInfoEntity");
            }
        });
        return map;
    }
}
