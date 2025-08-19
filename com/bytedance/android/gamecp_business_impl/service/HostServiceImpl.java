package com.bytedance.android.gamecp_business_impl.service;

import X.C11HR;
import X.C12CM;
import X.C19774812Il;
import X.C19826912b2;
import X.C912820Zkj;
import X.InterfaceC1682940tmr;
import X.InterfaceC19530911Mq;
import X.InterfaceC19535511Ok;
import X.InterfaceC19541511Qs;
import X.InterfaceC19606911ge;
import X.InterfaceC19609611h5;
import X.InterfaceC19643111mU;
import X.InterfaceC19710511xM;
import Y.AFunctionS463S0100000_30;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.webkit.URLUtil;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.annie.business.AnnieBusinessUtil;
import com.bytedance.android.annie.xbridge.mix.XBridgeConvertUtilsKt;
import com.bytedance.android.anniex.api.AnnieXApiKt;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.ITrackService;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.host_api.GameCpTargetUtils;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.business.IHostBusiness;
import com.bytedance.android.gamecp.host_api.cloudgame.IFeatureService;
import com.bytedance.android.gamecp.host_api.cloudgame.IHostCloudGameService;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.android.gamecp.host_api.cloudgame.PublishListener;
import com.bytedance.android.gamecp.host_api.model.abtest.ClientABTestKey;
import com.bytedance.android.gamecp.host_api.model.network.NameValuePair;
import com.bytedance.android.gamecp.host_api.platform.IHostAction;
import com.bytedance.android.gamecp.host_api.service.FmpCalculator;
import com.bytedance.android.gamecp.host_api.service.IGameBindPanelActionListener;
import com.bytedance.android.gamecp.host_api.service.IHostAppService;
import com.bytedance.android.gamecp.host_api.service.IHostContext;
import com.bytedance.android.gamecp.host_api.service.IHostFmpCalculatorService;
import com.bytedance.android.gamecp.host_api.service.IHostGameBindService;
import com.bytedance.android.gamecp.host_api.service.IHostLiveService;
import com.bytedance.android.gamecp.host_api.service.IHostLogService;
import com.bytedance.android.gamecp.host_api.service.IHostMonitorService;
import com.bytedance.android.gamecp.host_api.service.IHostOpenAuthListener;
import com.bytedance.android.gamecp.host_api.service.IHostService;
import com.bytedance.android.gamecp.host_api.service.IHostStateService;
import com.bytedance.android.gamecp.host_api.service.IHostUserService;
import com.bytedance.android.gamecp.host_api.service.IHostVideoPlayerService;
import com.bytedance.android.gamecp.host_api.service.ILiveActionHandleService;
import com.bytedance.android.gamecp.host_api.service.aircompress.IHostAirCompressService;
import com.bytedance.android.gamecp.host_api.service.hybrid.GamecpSubscriberJsEvent;
import com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService;
import com.bytedance.android.gamecp.host_api.strategy.IFeedPlayerController;
import com.bytedance.android.gamecp.host_api.strategy.card.IAwemeCard;
import com.bytedance.android.gamecp.host_api.util.gson.GsonHelper;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.CloudGameQueueBannerInfo;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.CloudGameQueuePush;
import com.bytedance.android.gamecp_business_impl.service.network.IGamecpApi;
import com.bytedance.android.gamecp_business_impl.service.strategy.card.AwemeCardImpl;
import com.bytedance.android.gamecp_business_impl.service.strategy.card.LiveCardImpl;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.log.model.LiveDrawerLog;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.gamecp.IAiService;
import com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService;
import com.bytedance.android.livesdkapi.service.gamecp.IHybridService;
import com.bytedance.apm.ApmAgent;
import com.bytedance.bdinstall.oaid.Oaid;
import com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.crash.Npth;
import com.bytedance.dataplatform.ExperimentManager;
import com.bytedance.gamecp.cloudgame_impl.helper.CGMapJumpEditorTool$jumpAlbumAndEdit$1;
import com.bytedance.gamecp.cloudgame_impl.helper.CGMapJumpEditorTool$jumpToEditorPageWithRetry$2;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionOnPermanentDeniedListener;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback;
import com.bytedance.ies.ugc.aweme.fmp.core.diff.DiffCalMode;
import com.bytedance.ies.ugc.aweme.fmp.core.diff.DiffResult;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribePanelService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.bytedance.router.SmartRouter;
import com.bytedance.sdk.account.common.model.SendAuth$Request;
import com.bytedance.sdk.account.common.model.SendAuth$Response;
import com.bytedance.timon.permission.storage.TimonMedia;
import com.bytedance.timon.permission.storage.callback.TimonMediaCallback;
import com.bytedance.timon.permission.storage.constant.ResultCode;
import com.bytedance.timon.permission.storage.constant.TimonMediaType;
import com.lynx.tasm.LynxView;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.GameCenterServiceImpl;
import com.ss.android.ugc.aweme.IGameCenterService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.utils.open.WechatOpenUtilsImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.protection.serviceimpl.TeenModeServiceImpl;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.video_intercept.InterceptVideoPlayImpl;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.frontier.ws.WsServiceManager;
import com.ss.android.ugc.aweme.frontier.ws.model.PsmIdentifier;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.LiveHostOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.minigame_api.merge.services.MiniGameServiceProxy;
import com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener;
import com.ss.android.ugc.aweme.openplatform.api.model.AuthJsbType;
import com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.android.ugc.aweme.rewarded_ad.RewardedAdSdkService;
import com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdSdkService;
import com.ss.android.ugc.aweme.sandbox_api.IOpenPlatformDevelopModeService;
import com.ss.android.ugc.aweme.sec.SecApiImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.sidebar.entrance.anim.SideBarEntryAnimFailReason;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.ALambdaS332S0300000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class HostServiceImpl implements IHostService {
    public IHostCloudGameService mCloudGameService;
    public IFeatureService mFeatureService;
    public IHostAction mHostAction;
    public InterfaceC19606911ge mHostAiService;
    public IHostAirCompressService mHostAirCompressService;
    public IHostAppService mHostAppService;
    public IBrowserService mHostBrowserService;
    public IHostBusiness mHostBusiness;
    public C11HR mHostCommonSubscribeService;
    public IHostContext mHostContext;
    public InterfaceC19535511Ok mHostDownloadService;
    public IHostFmpCalculatorService mHostFmpCalculatorService;
    public IHostGameBindService mHostGameBindService;
    public ILiveActionHandleService mHostLiveActionHandleService;
    public IHostLiveService mHostLiveService;
    public IHostLogService mHostLogService;
    public IHostMonitorService mHostMonitorService;
    public C12CM mHostNetwork;
    public InterfaceC1682940tmr mHostPlayCardService;
    public InterfaceC19541511Qs mHostSettingService;
    public IHostStateService mHostStateService;
    public IHostUserService mHostUserService;
    public InterfaceC19609611h5 mHostVerify;
    public IHostVideoPlayerService mHostVideoPlayerService;
    public InterfaceC19643111mU mIHostFoldPadService;
    public InterfaceC19530911Mq mIHostRouteOutCertDataService;
    public InterfaceC19710511xM mStrategyService;

    @Override // com.bytedance.android.gamecp.host_api.service.IHostService
    public ILiveActionHandleService getActionHandleService() {
        if (this.mHostLiveActionHandleService == null) {
            this.mHostLiveActionHandleService = new ILiveActionHandleService() { // from class: X.11up
                @Override // com.bytedance.android.gamecp.host_api.service.ILiveActionHandleService
                public final boolean handle(Context context, String str) {
                    Boolean boolValueOf;
                    ILiveOuterService iLiveOuterServiceLLLLLLIL;
                    if (context == null || str == null) {
                        return false;
                    }
                    try {
                        String queryParameter = Uri.parse(str).getQueryParameter("gamecp_detail_page_pad_adapt");
                        if (queryParameter == null) {
                            queryParameter = ProfileManager.VERSION;
                        }
                        if (Intrinsics.areEqual(queryParameter, ProfileManager.VERSION) && C19643211mV.LIZIZ(context) && (iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL()) != null && Intrinsics.areEqual(iLiveOuterServiceLLLLLLIL.getLiveSettingValue("gamecp_detail_page_pad_adapt", Boolean.FALSE), Boolean.TRUE)) {
                            str = C19643211mV.LIZ(str);
                        }
                        IGamecpDependService iGamecpDependServiceGamecpDependService = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
                        if (iGamecpDependServiceGamecpDependService != null) {
                            boolValueOf = Boolean.valueOf(iGamecpDependServiceGamecpDependService.handle(context, str));
                        } else {
                            boolValueOf = null;
                        }
                        Result.m1866constructorimpl(boolValueOf);
                        return true;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.LiveActionHandleServiceImpl", "h", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                        return true;
                    }
                }

                @Override // com.bytedance.android.gamecp.host_api.service.ILiveActionHandleService
                public final boolean handle(Context context, Uri uri) {
                    Boolean boolValueOf;
                    ILiveOuterService iLiveOuterServiceLLLLLLIL;
                    if (context == null || uri == null) {
                        return false;
                    }
                    try {
                        String queryParameter = uri.getQueryParameter("gamecp_detail_page_pad_adapt");
                        if (queryParameter == null) {
                            queryParameter = ProfileManager.VERSION;
                        }
                        if (Intrinsics.areEqual(queryParameter, ProfileManager.VERSION) && C19643211mV.LIZIZ(context) && (iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL()) != null && Intrinsics.areEqual(iLiveOuterServiceLLLLLLIL.getLiveSettingValue("gamecp_detail_page_pad_adapt", Boolean.FALSE), Boolean.TRUE)) {
                            uri = Uri.parse(C19643211mV.LIZ(uri.toString()));
                        }
                        IGamecpDependService iGamecpDependServiceGamecpDependService = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
                        if (iGamecpDependServiceGamecpDependService != null) {
                            boolValueOf = Boolean.valueOf(iGamecpDependServiceGamecpDependService.handle(context, uri));
                        } else {
                            boolValueOf = null;
                        }
                        Result.m1866constructorimpl(boolValueOf);
                        return true;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.LiveActionHandleServiceImpl", "h", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                        return true;
                    }
                }

                @Override // com.bytedance.android.gamecp.host_api.service.ILiveActionHandleService
                public final boolean handleWithCallback(Context context, Uri uri, DialogInterface.OnDismissListener onDismissListener) {
                    Boolean boolValueOf;
                    ILiveOuterService iLiveOuterServiceLLLLLLIL;
                    if (context == null || uri == null) {
                        return false;
                    }
                    try {
                        String queryParameter = uri.getQueryParameter("gamecp_detail_page_pad_adapt");
                        if (queryParameter == null) {
                            queryParameter = ProfileManager.VERSION;
                        }
                        if (Intrinsics.areEqual(queryParameter, ProfileManager.VERSION) && C19643211mV.LIZIZ(context) && (iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL()) != null && Intrinsics.areEqual(iLiveOuterServiceLLLLLLIL.getLiveSettingValue("gamecp_detail_page_pad_adapt", Boolean.FALSE), Boolean.TRUE)) {
                            uri = Uri.parse(C19643211mV.LIZ(uri.toString()));
                        }
                        IGamecpDependService iGamecpDependServiceGamecpDependService = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
                        if (iGamecpDependServiceGamecpDependService != null) {
                            boolValueOf = Boolean.valueOf(iGamecpDependServiceGamecpDependService.handleWithCallback(context, uri, onDismissListener));
                        } else {
                            boolValueOf = null;
                        }
                        Result.m1866constructorimpl(boolValueOf);
                        return true;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.LiveActionHandleServiceImpl", "handleWithCallback", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                        return true;
                    }
                }

                @Override // com.bytedance.android.gamecp.host_api.service.ILiveActionHandleService
                public final void openExternalBrowser(Context context, String url, String gameId) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(url, "url");
                    Intrinsics.checkNotNullParameter(gameId, "gameId");
                    TokenCert tokenCertWith = TokenCert.Companion.with("bpea-gamecp_privacy_url_jump");
                    tokenCertWith.attachCustomInfo(MapsKt__MapsKt.mapOf(TuplesKt.to("privacy_url", url), TuplesKt.to("game_id", gameId)));
                    if (URLUtil.isNetworkUrl(url)) {
                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url));
                        if (intent.resolveActivity(context.getPackageManager()) != null) {
                            AppJumpEntry.startActivity(context, intent, tokenCertWith);
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("没有找到合适的浏览器，url=");
                        sb.append(url);
                        C1EWE.LIZIZ(6, "openExternalBrowser", StringBuilderCache.release(sb));
                    }
                }
            };
        }
        ILiveActionHandleService iLiveActionHandleService = this.mHostLiveActionHandleService;
        Intrinsics.checkNotNull(iLiveActionHandleService);
        return iLiveActionHandleService;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostService
    public InterfaceC19606911ge getAiService() {
        if (this.mHostAiService == null) {
            this.mHostAiService = new InterfaceC19606911ge() { // from class: X.120F
                @Override // X.InterfaceC19606911ge
                public final void stopGameDetailPreloadPredict() {
                    IAiService aiService;
                    IGamecpDependService iGamecpDependServiceGamecpDependService = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
                    if (iGamecpDependServiceGamecpDependService != null && (aiService = iGamecpDependServiceGamecpDependService.getAiService()) != null) {
                        aiService.stopGameDetailPreloadPredict();
                    }
                }

                @Override // X.InterfaceC19606911ge
                public final void stopGamePredict() {
                    IAiService aiService;
                    IGamecpDependService iGamecpDependServiceGamecpDependService = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
                    if (iGamecpDependServiceGamecpDependService != null && (aiService = iGamecpDependServiceGamecpDependService.getAiService()) != null) {
                        aiService.stopGamePredict();
                    }
                }

                @Override // X.InterfaceC19606911ge
                public final void LJJIL(JSONObject params, final C912670ZkU callback) {
                    IAiService aiService;
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    InterfaceC910760ZhP interfaceC910760ZhP = new InterfaceC910760ZhP() { // from class: X.120G
                        @Override // X.InterfaceC910760ZhP
                        public final void onComplete(JSONObject result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            callback.onComplete(result);
                        }
                    };
                    IGamecpDependService iGamecpDependServiceGamecpDependService = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
                    if (iGamecpDependServiceGamecpDependService != null && (aiService = iGamecpDependServiceGamecpDependService.getAiService()) != null) {
                        aiService.triggerGameDetailPreloadPredict(params, interfaceC910760ZhP);
                    }
                }

                @Override // X.InterfaceC19606911ge
                public final void LJL(JSONObject params, final C120I callback) {
                    IAiService aiService;
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    InterfaceC910760ZhP interfaceC910760ZhP = new InterfaceC910760ZhP() { // from class: X.120H
                        @Override // X.InterfaceC910760ZhP
                        public final void onComplete(JSONObject result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            callback.onComplete(result);
                        }
                    };
                    IGamecpDependService iGamecpDependServiceGamecpDependService = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
                    if (iGamecpDependServiceGamecpDependService != null && (aiService = iGamecpDependServiceGamecpDependService.getAiService()) != null) {
                        aiService.triggerGamePredict(params, interfaceC910760ZhP);
                    }
                }
            };
        }
        InterfaceC19606911ge interfaceC19606911ge = this.mHostAiService;
        Intrinsics.checkNotNull(interfaceC19606911ge);
        return interfaceC19606911ge;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostService
    public IBrowserService getBrowserService() {
        if (this.mHostBrowserService == null) {
            this.mHostBrowserService = new IBrowserService() { // from class: X.0o0C
                @Override // com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService
                public final void closeWebDialog() {
                    ILive live;
                    IGamecpDependService iGamecpDependServiceGamecpDependService;
                    IHybridService hybridService;
                    ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                    if (iLiveOuterServiceLLLLLLIL != null && (live = iLiveOuterServiceLLLLLLIL.getLive()) != null && (iGamecpDependServiceGamecpDependService = live.gamecpDependService()) != null && (hybridService = iGamecpDependServiceGamecpDependService.getHybridService()) != null) {
                        hybridService.closeWebDialog();
                    }
                }

                @Override // com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService
                public final void initAnnie() {
                    ILive live;
                    IGamecpDependService iGamecpDependServiceGamecpDependService;
                    IHybridService hybridService;
                    ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                    if (iLiveOuterServiceLLLLLLIL != null && (live = iLiveOuterServiceLLLLLLIL.getLive()) != null && (iGamecpDependServiceGamecpDependService = live.gamecpDependService()) != null && (hybridService = iGamecpDependServiceGamecpDependService.getHybridService()) != null) {
                        hybridService.initAnnie();
                    }
                }

                @Override // com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService
                public final List<Object> getBehaviorList() {
                    ILive live;
                    IGamecpDependService iGamecpDependServiceGamecpDependService;
                    IHybridService hybridService;
                    List<Object> behaviorList;
                    ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                    if (iLiveOuterServiceLLLLLLIL != null && (live = iLiveOuterServiceLLLLLLIL.getLive()) != null && (iGamecpDependServiceGamecpDependService = live.gamecpDependService()) != null && (hybridService = iGamecpDependServiceGamecpDependService.getHybridService()) != null && (behaviorList = hybridService.getBehaviorList()) != null) {
                        return behaviorList;
                    }
                    return new ArrayList();
                }

                @Override // com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService
                public final Object LJLIIL(View view) {
                    if (view instanceof AnnieXLynxView) {
                        return ((AnnieXLynxView) view).LJIIL(ContextProviderFactory.class);
                    }
                    return null;
                }

                @Override // com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService
                public final boolean LJLLL(HybridCard hybridCard) {
                    Intrinsics.checkNotNullParameter(hybridCard, "hybridCard");
                    return hybridCard.isAnnieXCard();
                }

                @Override // com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService
                public final void LJJLIIIJ(HybridCard hybridCard) {
                    Intrinsics.checkNotNullParameter(hybridCard, "hybridCard");
                    if (hybridCard.getHybridView() instanceof LynxView) {
                        AnnieX annieX = AnnieX.INSTANCE;
                        View hybridView = hybridCard.getHybridView();
                        Intrinsics.checkNotNull(hybridView, "null cannot be cast to non-null type com.lynx.tasm.LynxView");
                        AnnieXApiKt.reportNavigationStart(annieX, (LynxView) hybridView);
                    }
                }

                @Override // com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService
                public final Long getGeckoLatestChannelVersion(String str) {
                    ILive live;
                    IGamecpDependService iGamecpDependServiceGamecpDependService;
                    IHybridService hybridService;
                    ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                    if (iLiveOuterServiceLLLLLLIL != null && (live = iLiveOuterServiceLLLLLLIL.getLive()) != null && (iGamecpDependServiceGamecpDependService = live.gamecpDependService()) != null && (hybridService = iGamecpDependServiceGamecpDependService.getHybridService()) != null) {
                        return hybridService.getGeckoLatestChannelVersion(str);
                    }
                    return null;
                }

                @Override // com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService
                public final Observable<Unit> LJLJL(final AbstractC1418470muI factory) {
                    ILive live;
                    IGamecpDependService iGamecpDependServiceGamecpDependService;
                    IHybridService hybridService;
                    Observable<Unit> observableRegisterExternalMethodFactory;
                    Intrinsics.checkNotNullParameter(factory, "factory");
                    ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                    if (iLiveOuterServiceLLLLLLIL != null && (live = iLiveOuterServiceLLLLLLIL.getLive()) != null && (iGamecpDependServiceGamecpDependService = live.gamecpDependService()) != null && (hybridService = iGamecpDependServiceGamecpDependService.getHybridService()) != null && (observableRegisterExternalMethodFactory = hybridService.registerExternalMethodFactory(new AbstractC1419370mvk() { // from class: X.0muJ
                        @Override // X.AbstractC1419370mvk
                        public final Map<String, IJavaMethod> LIZ() {
                            factory.getClass();
                            return MapsKt__MapsKt.emptyMap();
                        }

                        @Override // X.AbstractC1419370mvk
                        public final Map<String, BaseStatefulMethod.Provider> LIZLLL() {
                            factory.getClass();
                            return MapsKt__MapsKt.emptyMap();
                        }

                        @Override // X.AbstractC1419370mvk
                        public final Map<String, BaseStatelessMethod<?, ?>> LJI() {
                            factory.getClass();
                            return MapsKt__MapsKt.emptyMap();
                        }

                        @Override // X.AbstractC1419370mvk
                        public final Map<String, IJavaMethod> LIZIZ(InterfaceC945780abt manager) {
                            Intrinsics.checkNotNullParameter(manager, "manager");
                            AbstractC1418470muI abstractC1418470muI = factory;
                            new C1418110mti(manager);
                            abstractC1418470muI.getClass();
                            return MapsKt__MapsKt.plus(MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap());
                        }

                        @Override // X.AbstractC1419370mvk
                        public final Map<String, IJavaMethod> LIZJ(InterfaceC945780abt manager) {
                            Intrinsics.checkNotNullParameter(manager, "manager");
                            AbstractC1418470muI abstractC1418470muI = factory;
                            new C1418110mti(manager);
                            abstractC1418470muI.getClass();
                            return MapsKt__MapsKt.emptyMap();
                        }

                        @Override // X.AbstractC1419370mvk
                        public final Map<String, BaseStatefulMethod.Provider> LJ(InterfaceC945780abt manager) {
                            Intrinsics.checkNotNullParameter(manager, "manager");
                            return factory.LIZ(new C1418110mti(manager));
                        }

                        @Override // X.AbstractC1419370mvk
                        public final Map<String, BaseStatefulMethod.Provider> LJFF(InterfaceC945780abt manager) {
                            Intrinsics.checkNotNullParameter(manager, "manager");
                            AbstractC1418470muI abstractC1418470muI = factory;
                            new C1418110mti(manager);
                            abstractC1418470muI.getClass();
                            return MapsKt__MapsKt.emptyMap();
                        }

                        @Override // X.AbstractC1419370mvk
                        public final Map<String, BaseStatelessMethod<?, ?>> LJII(InterfaceC945780abt manager) {
                            Intrinsics.checkNotNullParameter(manager, "manager");
                            return factory.LIZIZ(new C1418110mti(manager));
                        }

                        @Override // X.AbstractC1419370mvk
                        public final Map<String, BaseStatelessMethod<?, ?>> LJIIIIZZ(InterfaceC945780abt manager) {
                            Intrinsics.checkNotNullParameter(manager, "manager");
                            AbstractC1418470muI abstractC1418470muI = factory;
                            new C1418110mti(manager);
                            abstractC1418470muI.getClass();
                            return MapsKt__MapsKt.emptyMap();
                        }
                    })) != null) {
                        return observableRegisterExternalMethodFactory;
                    }
                    Observable<Unit> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.023k
                        @Override // io.reactivex.ObservableOnSubscribe
                        public final void subscribe(ObservableEmitter<Unit> it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                    return observableCreate;
                }

                @Override // com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService
                public final void activateGeckoResource(Context context) {
                    ILive live;
                    IGamecpDependService iGamecpDependServiceGamecpDependService;
                    IHybridService hybridService;
                    Intrinsics.checkNotNullParameter(context, "context");
                    ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                    if (iLiveOuterServiceLLLLLLIL != null && (live = iLiveOuterServiceLLLLLLIL.getLive()) != null && (iGamecpDependServiceGamecpDependService = live.gamecpDependService()) != null && (hybridService = iGamecpDependServiceGamecpDependService.getHybridService()) != null) {
                        hybridService.activateGeckoResource(context);
                    }
                }

                @Override // com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService
                public final Observable<GamecpSubscriberJsEvent> registerJsEventSubscriber(String eventName) {
                    Observable<C18485075s> observableCreate;
                    ILive live;
                    IGamecpDependService iGamecpDependServiceGamecpDependService;
                    IHybridService hybridService;
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                    ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                    if (iLiveOuterServiceLLLLLLIL != null && (live = iLiveOuterServiceLLLLLLIL.getLive()) != null && (iGamecpDependServiceGamecpDependService = live.gamecpDependService()) != null && (hybridService = iGamecpDependServiceGamecpDependService.getHybridService()) != null) {
                        observableCreate = hybridService.registerJsEventSubscriber(eventName);
                    } else {
                        observableCreate = null;
                    }
                    if (observableCreate == null) {
                        observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.06yZ
                            @Override // io.reactivex.ObservableOnSubscribe
                            public final void subscribe(ObservableEmitter<C18485075s> it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                            }
                        });
                        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                    }
                    Observable observableFlatMap = observableCreate.flatMap(new AFunctionS463S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(8), 5));
                    Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
                    return observableFlatMap;
                }

                @Override // com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService
                public final void LJJIJ(Context context, Uri schema) {
                    Intrinsics.checkNotNullParameter(schema, "schema");
                    AnnieBusinessUtil.INSTANCE.initBulletSDK(context, schema, "card");
                }

                @Override // com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService
                public final <T> void sendEventToAllJsBridges(String event, T t2) {
                    ILive live;
                    IGamecpDependService iGamecpDependServiceGamecpDependService;
                    IHybridService hybridService;
                    Intrinsics.checkNotNullParameter(event, "event");
                    ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                    if (iLiveOuterServiceLLLLLLIL != null && (live = iLiveOuterServiceLLLLLLIL.getLive()) != null && (iGamecpDependServiceGamecpDependService = live.gamecpDependService()) != null && (hybridService = iGamecpDependServiceGamecpDependService.getHybridService()) != null) {
                        hybridService.sendEventToAllJsBridges(event, t2);
                    }
                }

                @Override // com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService
                public final Object LJJII(BaseStatelessMethod methodInstance, ContextProviderFactory contextProviderFactory, String methodName) {
                    Intrinsics.checkNotNullParameter(methodName, "methodName");
                    Intrinsics.checkNotNullParameter(methodInstance, "methodInstance");
                    Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                    return XBridgeConvertUtilsKt.getJSB2ToXBridge(methodName, (BaseStatelessMethod<?, ?>) methodInstance, contextProviderFactory);
                }

                @Override // com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService
                public final Object LLIIZ(String methodName, BaseStatefulMethod methodInstance, ContextProviderFactory contextProviderFactory) {
                    Intrinsics.checkNotNullParameter(methodName, "methodName");
                    Intrinsics.checkNotNullParameter(methodInstance, "methodInstance");
                    Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                    return XBridgeConvertUtilsKt.getJSB2ToXBridge(methodName, (BaseStatefulMethod<?, ?>) methodInstance, contextProviderFactory);
                }

                @Override // com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService
                public final HybridCard getHybridCard(Context context, Uri uri, CommonLifecycle commonLifecycle) {
                    ILive live;
                    IGamecpDependService iGamecpDependServiceGamecpDependService;
                    IHybridService hybridService;
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                    if (iLiveOuterServiceLLLLLLIL != null && (live = iLiveOuterServiceLLLLLLIL.getLive()) != null && (iGamecpDependServiceGamecpDependService = live.gamecpDependService()) != null && (hybridService = iGamecpDependServiceGamecpDependService.getHybridService()) != null) {
                        return hybridService.getHybridCard(context, uri, commonLifecycle);
                    }
                    return null;
                }

                @Override // com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService
                public final HybridDialog showHybridDialog(Context context, Uri uri, CommonLifecycle commonLifecycle) {
                    ILive live;
                    IGamecpDependService iGamecpDependServiceGamecpDependService;
                    IHybridService hybridService;
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                    if (iLiveOuterServiceLLLLLLIL != null && (live = iLiveOuterServiceLLLLLLIL.getLive()) != null && (iGamecpDependServiceGamecpDependService = live.gamecpDependService()) != null && (hybridService = iGamecpDependServiceGamecpDependService.getHybridService()) != null) {
                        return hybridService.showHybridDialog(context, uri, commonLifecycle);
                    }
                    return null;
                }
            };
        }
        IBrowserService iBrowserService = this.mHostBrowserService;
        Intrinsics.checkNotNull(iBrowserService);
        return iBrowserService;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostService
    public IHostCloudGameService getCloudGameService() {
        if (this.mCloudGameService == null) {
            this.mCloudGameService = new IHostCloudGameService() { // from class: X.12Di
                @Override // com.bytedance.android.gamecp.host_api.cloudgame.IHostCloudGameService
                public final InterfaceC197469127s LLIILII() {
                    return new InterfaceC197469127s() { // from class: X.129N
                        public static final C440140H7p LIZIZ = new C440140H7p();
                        public static final C912820Zkj LIZJ = new C912820Zkj();
                        public static final C0PMF LIZLLL = new C0PMF();
                        public static final C12EJ LJ = new C12EJ();

                        @Override // X.InterfaceC197469127s
                        public final C12EJ LIZ() {
                            return LJ;
                        }

                        @Override // X.InterfaceC197469127s
                        public final C912820Zkj LIZIZ() {
                            return LIZJ;
                        }

                        @Override // X.InterfaceC197469127s
                        public final C0PMF LIZJ() {
                            return LIZLLL;
                        }

                        @Override // X.InterfaceC197469127s
                        public final C440140H7p LIZLLL() {
                            return LIZIZ;
                        }
                    };
                }

                @Override // com.bytedance.android.gamecp.host_api.cloudgame.IHostCloudGameService
                public final IXPlayApiForLive LJJIII() {
                    return new C19759612Cp();
                }

                @Override // com.bytedance.android.gamecp.host_api.cloudgame.IHostCloudGameService
                public final Class<?> getDeepLinkHandlerActivityClass() {
                    return DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class();
                }

                @Override // com.bytedance.android.gamecp.host_api.cloudgame.IHostCloudGameService
                public final boolean isTeenMode() {
                    return TeenModeServiceImpl.LIZ().isTeenModeON();
                }

                @Override // com.bytedance.android.gamecp.host_api.cloudgame.IHostCloudGameService
                public final void LJJJJJL() {
                    C19761812Dl c19761812Dl = C19761812Dl.a;
                    if (!C19761812Dl.b.compareAndSet(false, true)) {
                        GameCPLogger.LIZ("TeamPlayRefundToastWsDataReceiveListener", "has registered listener");
                    } else {
                        GameCPLogger.LIZ("TeamPlayRefundToastWsDataReceiveListener", "start register listener");
                        WsServiceManager.INSTANCE.getWsChannelBridgeService().registerDataReceiveListenerForTargetData(new PsmIdentifier(33554814, 1), c19761812Dl);
                    }
                }

                @Override // com.bytedance.android.gamecp.host_api.cloudgame.IHostCloudGameService
                public final void LJJIIJZLJL(TokenCert bpeaCert, final Function3 requestResultCallback) {
                    Intrinsics.checkNotNullParameter(bpeaCert, "bpeaCert");
                    Intrinsics.checkNotNullParameter(requestResultCallback, "requestResultCallback");
                    SimpleLocationHelper instance = SimpleLocationHelper.Companion.getINSTANCE();
                    LocationCallback locationCallback = new LocationCallback() { // from class: X.12Dk
                        @Override // com.ss.android.ugc.aweme.location.LocationCallback
                        public final void onLocationError(LocationException locationException) {
                            Intrinsics.checkNotNullParameter(locationException, "locationException");
                            requestResultCallback.invoke(null, locationException.getCode(), locationException.getDetailMessage());
                        }

                        @Override // com.ss.android.ugc.aweme.location.LocationCallback
                        public final void onLocationSuccess(LocationResult locationResult) {
                            double latitude;
                            long time;
                            float accuracy;
                            double longitude = 0.0d;
                            if (locationResult != null) {
                                latitude = locationResult.getLatitude();
                                longitude = locationResult.getLongitude();
                            } else {
                                latitude = 0.0d;
                            }
                            if (locationResult != null) {
                                time = locationResult.getTime();
                            } else {
                                time = 0;
                            }
                            if (locationResult != null) {
                                accuracy = locationResult.getAccuracy();
                            } else {
                                accuracy = 0.0f;
                            }
                            requestResultCallback.invoke(new C959200axX(latitude, longitude, time, accuracy), "", "");
                        }
                    };
                    C1014360cOV c1014360cOV = new C1014360cOV();
                    c1014360cOV.LIZ = true;
                    c1014360cOV.LIZLLL = true;
                    instance.tryToLocate(bpeaCert, locationCallback, c1014360cOV);
                }

                @Override // com.bytedance.android.gamecp.host_api.cloudgame.IHostCloudGameService
                public final void LLFZ(Map data, CGMapJumpEditorTool$jumpAlbumAndEdit$1.AnonymousClass1 anonymousClass1) {
                    C528930Ki0 c528930Ki0;
                    Intrinsics.checkNotNullParameter(data, "data");
                    Activity resumedActivity = ActivityStack.getResumedActivity();
                    Activity validTopActivity = ActivityStack.getValidTopActivity();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("jumpAlbumAndEdit, resumedActivity=");
                    sb.append(resumedActivity);
                    sb.append(", topActivity=");
                    sb.append(validTopActivity);
                    C1EWE.LIZIZ(4, "HostCloudGameServiceImpl", StringBuilderCache.release(sb));
                    if (resumedActivity == null) {
                        if (validTopActivity == null) {
                            return;
                        } else {
                            resumedActivity = validTopActivity;
                        }
                    }
                    Object obj = data.get("jump_editor_page_config");
                    if (obj instanceof C528930Ki0) {
                        c528930Ki0 = (C528930Ki0) obj;
                    } else {
                        c528930Ki0 = null;
                    }
                    Creation creation = CreationDslKt.creation(new ALambdaS235S0300000_12(c528930Ki0, (C528930Ki0) data, (Map<String, Object>) anonymousClass1, (PublishListener) 3));
                    creation.setAlbum(CreationDslKt.album(AFLambdaS362S0000000_9.get$arr$(15)));
                    creation.setFeatureConfig(CreationDslKt.featureConfig(AFLambdaS396S0000000_38.get$arr$(14)));
                    AlbumComposer album = creation.getAlbum();
                    if (album == null) {
                        return;
                    }
                    Hive.INSTANCE.loadServiceByUser(IExternalService.class, "cloud_game", new ALambdaS332S0300000_12(resumedActivity, album, creation, 1));
                }

                @Override // com.bytedance.android.gamecp.host_api.cloudgame.IHostCloudGameService
                public final void LLIIL(final FragmentActivity activity, final C12CS adModel) throws JSONException {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(adModel, "adModel");
                    AnonymousClass1282 anonymousClass1282 = adModel.LJ;
                    final C19761912Dm c19761912Dm = new C19761912Dm(false, null, true, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
                    if (anonymousClass1282 != null) {
                        Boolean bool = anonymousClass1282.LIZ;
                        if (bool != null) {
                            if (bool.booleanValue()) {
                                c19761912Dm.LJI(true);
                                c19761912Dm.LJFF(null);
                            } else {
                                c19761912Dm.LJI(false);
                            }
                        }
                        String str = anonymousClass1282.LJ;
                        if (str != null) {
                            c19761912Dm.LJIIJJI(str);
                        }
                        String str2 = anonymousClass1282.LIZIZ;
                        if (str2 != null) {
                            c19761912Dm.LJIILL(str2);
                        }
                        String str3 = anonymousClass1282.LIZJ;
                        if (str3 != null) {
                            c19761912Dm.LJII(str3);
                        }
                        String str4 = anonymousClass1282.LIZLLL;
                        if (str4 != null) {
                            c19761912Dm.LJIILIIL(str4);
                        }
                        String str5 = anonymousClass1282.LJFF;
                        if (str5 != null) {
                            c19761912Dm.LJIIL(str5);
                        }
                    }
                    final JSONObject jSONObject = new JSONObject();
                    jSONObject.put("creator_type", adModel.LIZLLL);
                    IRewardedAdSdkService iRewardedAdSdkServiceLIZ = RewardedAdSdkService.LIZ();
                    if (iRewardedAdSdkServiceLIZ != null) {
                        iRewardedAdSdkServiceLIZ.loadRewardVideoAdV2(activity, adModel.LIZ, adModel.LIZJ, adModel.LIZIZ, c19761912Dm, new InterfaceC21456618rJ() { // from class: X.12CT
                            @Override // X.InterfaceC21456618rJ
                            public final void onSuccess() {
                                C12CV c12cv = adModel.LJFF;
                                if (c12cv != null) {
                                    c12cv.loadSuccess();
                                }
                                C19761512Di c19761512Di = this;
                                Activity activity2 = activity;
                                final C12CS c12cs = adModel;
                                C19761912Dm c19761912Dm2 = c19761912Dm;
                                JSONObject jSONObject2 = jSONObject;
                                c19761512Di.getClass();
                                IRewardedAdSdkService iRewardedAdSdkServiceLIZ2 = RewardedAdSdkService.LIZ();
                                if (iRewardedAdSdkServiceLIZ2 != null) {
                                    iRewardedAdSdkServiceLIZ2.showRewardVideoAdV2(activity2, c12cs.LIZ, c12cs.LIZJ, c12cs.LIZIZ, c19761912Dm2, new InterfaceC21457118rO() { // from class: X.12CU
                                        @Override // X.InterfaceC21457118rO
                                        public final void LIZIZ(int i, int i2) {
                                        }

                                        @Override // X.InterfaceC21457118rO
                                        public final void onClose() {
                                            C12CV c12cv2 = c12cs.LJFF;
                                            if (c12cv2 != null) {
                                                c12cv2.onClose();
                                            }
                                        }

                                        @Override // X.InterfaceC21457118rO
                                        public final void onSuccess() {
                                            C12CV c12cv2 = c12cs.LJFF;
                                            if (c12cv2 != null) {
                                                c12cv2.LJJJIL();
                                            }
                                        }

                                        @Override // X.InterfaceC21457118rO
                                        public final void LIZ(C12CW params) {
                                            Intrinsics.checkNotNullParameter(params, "params");
                                            C12CV c12cv2 = c12cs.LJFF;
                                            if (c12cv2 != null) {
                                                c12cv2.LIZJ(params.LIZ, params.LIZIZ);
                                            }
                                        }

                                        @Override // X.InterfaceC21457118rO
                                        public final void onError(int i, String str6, JSONObject jSONObject3) {
                                            C12CV c12cv2 = c12cs.LJFF;
                                            if (c12cv2 != null) {
                                                c12cv2.LIZ(i, str6);
                                            }
                                        }
                                    }, null, jSONObject2, null);
                                }
                            }

                            @Override // X.InterfaceC21456618rJ
                            public final void onError(int i, String str6, JSONObject jSONObject2) {
                                C12CV c12cv = adModel.LJFF;
                                if (c12cv != null) {
                                    c12cv.LIZIZ(i, str6);
                                }
                            }
                        }, jSONObject, null);
                    }
                }

                @Override // com.bytedance.android.gamecp.host_api.cloudgame.IHostCloudGameService
                public final void LJLLILLLL(FragmentActivity activity, TokenCert cert, final Function2 permanentListener, final Function3 permissionResultListener) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(cert, "cert");
                    Intrinsics.checkNotNullParameter(permanentListener, "permanentListener");
                    Intrinsics.checkNotNullParameter(permissionResultListener, "permissionResultListener");
                    EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity, cert);
                    ezPermissionRequestBuilderWith.permissions("android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION");
                    ezPermissionRequestBuilderWith.onPermanentDenied(new PermissionOnPermanentDeniedListener() { // from class: X.0JYR
                        @Override // com.bytedance.ies.ezpermission.core.PermissionOnPermanentDeniedListener
                        public final void onPermanentDenied(List<String> deniedList, Continuation<? super Boolean> continuation) {
                            Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                            Intrinsics.checkNotNullParameter(continuation, "continuation");
                            permanentListener.invoke(deniedList, continuation);
                        }
                    });
                    ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.08wp
                        @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                        public final void onResult(boolean z, List<String> grantedList, List<String> deniedList) {
                            Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                            Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                            permissionResultListener.invoke(Boolean.valueOf(z), grantedList, deniedList);
                        }
                    });
                }

                @Override // com.bytedance.android.gamecp.host_api.cloudgame.IHostCloudGameService
                public final void LLIL(Context context, Map data, CGMapJumpEditorTool$jumpToEditorPageWithRetry$2 cGMapJumpEditorTool$jumpToEditorPageWithRetry$2, Function1 startCallApi) {
                    C528930Ki0 c528930Ki0;
                    Intrinsics.checkNotNullParameter(data, "data");
                    Intrinsics.checkNotNullParameter(startCallApi, "startCallApi");
                    Object obj = ((LinkedHashMap) data).get("jump_editor_page_config");
                    if (obj instanceof C528930Ki0) {
                        c528930Ki0 = (C528930Ki0) obj;
                    } else {
                        c528930Ki0 = null;
                    }
                    Hive.INSTANCE.loadServiceByUser(IExternalService.class, "cloud_game", new ALambdaS332S0300000_12(startCallApi, (Function1<? super Map<String, String>, Unit>) context, (Context) CreationDslKt.creation(new ALambdaS235S0300000_12(c528930Ki0, (C528930Ki0) data, (Map<String, Object>) cGMapJumpEditorTool$jumpToEditorPageWithRetry$2, (PublishListener) 3)), (Creation) 2));
                }

                @Override // com.bytedance.android.gamecp.host_api.cloudgame.IHostCloudGameService
                public final int openTxWechatLogin(Context ctx, String miniId, String miniPath, int i) {
                    Intrinsics.checkNotNullParameter(ctx, "ctx");
                    Intrinsics.checkNotNullParameter(miniId, "miniId");
                    Intrinsics.checkNotNullParameter(miniPath, "miniPath");
                    if (C0HUE.LIZ(ctx, "com.tencent.mm") != null) {
                        if (WechatOpenUtilsImpl.LJI().LIZ(ctx, i, miniId, miniPath)) {
                            return 0;
                        }
                        return -2;
                    }
                    return -1;
                }

                @Override // com.bytedance.android.gamecp.host_api.cloudgame.IHostCloudGameService
                public final int openTxQQLogin(Context ctx, String miniId, String miniPath, String str) {
                    Activity topActivity;
                    Intrinsics.checkNotNullParameter(ctx, "ctx");
                    Intrinsics.checkNotNullParameter(miniId, "miniId");
                    Intrinsics.checkNotNullParameter(miniPath, "miniPath");
                    if (C0HUE.LIZ(ctx, "com.tencent.mobileqq") != null) {
                        if (!(ctx instanceof Activity) || (topActivity = (Activity) ctx) == null) {
                            topActivity = HostProxy.getHostService().getHostAppService().getTopActivity();
                        }
                        return C0IGX.LIZ(ctx).LJII(topActivity, miniId, miniPath, BuildConfig.BUILD_TYPE);
                    }
                    if (str != null && (!StringsKt__StringsKt.isBlank(str))) {
                        HostProxy.getHostService().getHostAction().smartRouterJump(ctx, str);
                        return 0;
                    }
                    C1EWE.LIZIZ(4, "cloud game tx login", "no install qq");
                    return -1;
                }

                @Override // com.bytedance.android.gamecp.host_api.cloudgame.IHostCloudGameService
                public final void queuePush(String gameIcon, Function0<Unit> bannerClickListener, Function0<Unit> onWindowShow, Function1<? super Boolean, Unit> onWindowDismiss, boolean z) {
                    Intrinsics.checkNotNullParameter(gameIcon, "gameIcon");
                    Intrinsics.checkNotNullParameter(bannerClickListener, "bannerClickListener");
                    Intrinsics.checkNotNullParameter(onWindowShow, "onWindowShow");
                    Intrinsics.checkNotNullParameter(onWindowDismiss, "onWindowDismiss");
                    CloudGameQueuePush.a.LJIIIIZZ(new CloudGameQueueBannerInfo(gameIcon, bannerClickListener, onWindowShow, onWindowDismiss), z);
                }

                @Override // com.bytedance.android.gamecp.host_api.cloudgame.IHostCloudGameService
                public final void LJJJLIIL(FragmentActivity activity, String destPath, String destFileName, String sourceAbsolutePath, int i, final Function4 function4) {
                    TimonMediaType timonMediaType;
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(destPath, "destPath");
                    Intrinsics.checkNotNullParameter(destFileName, "destFileName");
                    Intrinsics.checkNotNullParameter(sourceAbsolutePath, "sourceAbsolutePath");
                    if (i != 1) {
                        if (i != 2) {
                            timonMediaType = TimonMediaType.IMAGE;
                        } else {
                            timonMediaType = TimonMediaType.IMAGE;
                        }
                    } else {
                        timonMediaType = TimonMediaType.VIDEO;
                    }
                    C538250Kx2 c538250Kx2 = new C538250Kx2(timonMediaType);
                    c538250Kx2.LJ = sourceAbsolutePath;
                    c538250Kx2.LIZIZ = destFileName;
                    c538250Kx2.LJFF = destPath;
                    TimonMedia.insertAlbum(activity, c538250Kx2, new TimonMedia.ExtraInfo("bpea-gmcp_xplay_support_camera_and_album", true, true, "你还没有开启存储权限，开启后即可保存媒体文件", false), new TimonMediaCallback<Uri>() { // from class: X.0Kva
                        @Override // com.bytedance.timon.permission.storage.callback.TimonMediaCallback
                        public final void LIZ(int i2, Uri uri, String str) {
                            boolean z;
                            if (i2 == ResultCode.RESULT_OK.getValue()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            Function4<Boolean, Integer, Uri, String, Unit> function42 = function4;
                            if (function42 != null) {
                                function42.invoke(Boolean.valueOf(z), Integer.valueOf(i2), uri, str);
                            }
                        }
                    });
                }

                @Override // com.bytedance.android.gamecp.host_api.cloudgame.IHostCloudGameService
                public final String generateGameCenterSchema(String scene, Map<String, String> query, String launchFrom, String location, String entranceForm, String enterFromMerge, String enterPosition) {
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    Intrinsics.checkNotNullParameter(query, "query");
                    Intrinsics.checkNotNullParameter(launchFrom, "launchFrom");
                    Intrinsics.checkNotNullParameter(location, "location");
                    Intrinsics.checkNotNullParameter(entranceForm, "entranceForm");
                    Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
                    Intrinsics.checkNotNullParameter(enterPosition, "enterPosition");
                    SchemaInfo.Builder builder = new SchemaInfo.Builder();
                    builder.protocol("sslocal");
                    builder.host(SchemaInfo.Host.MICROAPP);
                    builder.appId("ttacffda4233d51d45");
                    builder.scene(scene);
                    builder.startPageAndQuery("pages/index/index", query);
                    builder.customField("launch_from", launchFrom);
                    builder.customField("location", location);
                    builder.customField("entrance_form", entranceForm);
                    builder.customField("enter_from_merge", enterFromMerge);
                    builder.customField("enter_position", enterPosition);
                    builder.bdpLogLaunchFrom(launchFrom);
                    builder.bdpLogLocation(location);
                    builder.bdpLogField("entrance_form", entranceForm);
                    builder.bdpLogField("enter_from_merge", enterFromMerge);
                    builder.bdpLogField("enter_position", enterPosition);
                    SchemaInfo schemaInfoBuild = builder.build();
                    if (schemaInfoBuild != null) {
                        return schemaInfoBuild.toSchema();
                    }
                    return null;
                }

                @Override // com.bytedance.android.gamecp.host_api.cloudgame.IHostCloudGameService
                public final void LJZI(Context ctx, String clientKey, String scopes, Boolean bool, final Function2<? super String, ? super String, Unit> onSuccess, final Function2<? super Integer, ? super String, Unit> onError, final Function2<? super Integer, ? super String, Unit> onCancel) {
                    Context context;
                    Object objCreateFailure;
                    StringBuilder sb;
                    Intrinsics.checkNotNullParameter(ctx, "ctx");
                    Intrinsics.checkNotNullParameter(clientKey, "clientKey");
                    Intrinsics.checkNotNullParameter(scopes, "scopes");
                    Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
                    Intrinsics.checkNotNullParameter(onError, "onError");
                    Intrinsics.checkNotNullParameter(onCancel, "onCancel");
                    Object obj = null;
                    if (ctx instanceof FragmentActivity) {
                        context = ctx;
                    } else {
                        context = null;
                    }
                    if (context == null) {
                        onError.invoke(-1, "ctx is no a FragmentActivity");
                        return;
                    }
                    SendAuth$Request sendAuth$Request = new SendAuth$Request();
                    sendAuth$Request.clientKey = clientKey;
                    try {
                        objCreateFailure = (HashMap) GsonUtil.fromJson(scopes, (Class) new HashMap().getClass());
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.hos40", "hoptsco1", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (!Result.m1872isFailureimpl(objCreateFailure)) {
                        obj = objCreateFailure;
                    }
                    HashMap map = (HashMap) obj;
                    int i = 2;
                    if (map == null) {
                        onError.invoke(-1, "scopes format failed");
                        return;
                    }
                    StringBuilder sb2 = new StringBuilder();
                    StringBuilder sb3 = new StringBuilder();
                    StringBuilder sb4 = new StringBuilder();
                    for (Map.Entry entry : map.entrySet()) {
                        String str = (String) entry.getKey();
                        int iIntValue = ((Number) entry.getValue()).intValue();
                        if (iIntValue != 1) {
                            if (iIntValue != 2) {
                                sb = sb2;
                            } else {
                                sb = sb4;
                            }
                        } else {
                            sb = sb3;
                        }
                        if (sb.length() > 0) {
                            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                        sb.append(StringsKt__StringsKt.trim((CharSequence) str).toString());
                    }
                    if (!StringsKt__StringsKt.isBlank(sb2)) {
                        sendAuth$Request.scope = sb2.toString();
                    }
                    if (!StringsKt__StringsKt.isBlank(sb3)) {
                        sendAuth$Request.optionalScope0 = sb3.toString();
                    }
                    if (!StringsKt__StringsKt.isBlank(sb4)) {
                        sendAuth$Request.optionalScope1 = sb4.toString();
                    }
                    Bundle bundle = new Bundle();
                    sendAuth$Request.toBundle(bundle);
                    if (bool != null) {
                        bool.booleanValue();
                        if (bool.booleanValue()) {
                            i = 1;
                        }
                        bundle.putInt("aweme_auth_dialog_orientation", i);
                    }
                    OpenPlatformServiceImpl.LJJIII().openLoadingAuthDialog(bundle, new IAuthHalfResponseListener() { // from class: X.0LJa
                        @Override // com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener
                        public final void onCancel(SendAuth$Response response, String isAutoAuth) {
                            Intrinsics.checkNotNullParameter(response, "response");
                            Intrinsics.checkNotNullParameter(isAutoAuth, "isAutoAuth");
                            Function2<Integer, String, Unit> function2 = onCancel;
                            Integer numValueOf = Integer.valueOf(response.errorCode);
                            String str2 = response.errorMsg;
                            if (str2 == null) {
                                str2 = "";
                            }
                            function2.invoke(numValueOf, str2);
                        }

                        @Override // com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener
                        public final void onError(SendAuth$Response response, String isAutoAuth) {
                            Intrinsics.checkNotNullParameter(response, "response");
                            Intrinsics.checkNotNullParameter(isAutoAuth, "isAutoAuth");
                            Function2<Integer, String, Unit> function2 = onError;
                            Integer numValueOf = Integer.valueOf(response.errorCode);
                            String str2 = response.errorMsg;
                            if (str2 == null) {
                                str2 = "";
                            }
                            function2.invoke(numValueOf, str2);
                        }

                        @Override // com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener
                        public final void onSuccess(SendAuth$Response response, String isAutoAuth) {
                            Intrinsics.checkNotNullParameter(response, "response");
                            Intrinsics.checkNotNullParameter(isAutoAuth, "isAutoAuth");
                            Function2<String, String, Unit> function2 = onSuccess;
                            String str2 = response.grantedPermissions;
                            String str3 = "";
                            if (str2 == null) {
                                str2 = "";
                            }
                            String str4 = response.authCode;
                            if (str4 != null) {
                                str3 = str4;
                            }
                            function2.invoke(str2, str3);
                        }
                    }, (FragmentActivity) ctx, AuthJsbType.AUTH_NORMAL);
                }
            };
        }
        IHostCloudGameService iHostCloudGameService = this.mCloudGameService;
        Intrinsics.checkNotNull(iHostCloudGameService);
        return iHostCloudGameService;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostService
    public IFeatureService getFeatureServiceApi() {
        if (this.mFeatureService == null) {
            this.mFeatureService = new C912820Zkj();
        }
        IFeatureService iFeatureService = this.mFeatureService;
        if (iFeatureService == null) {
            return new C912820Zkj();
        }
        return iFeatureService;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostService
    public IHostAction getHostAction() {
        if (this.mHostAction == null) {
            this.mHostAction = new IHostAction() { // from class: X.11zX
                @Override // com.bytedance.android.gamecp.host_api.platform.IHostAction
                public final void LLF(Object obj) {
                    RxBus.LIZJ().LIZ(obj);
                }

                @Override // com.bytedance.android.gamecp.host_api.platform.IHostAction
                public final boolean isGranted(Context context, String... permissions) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    String[] permissions2 = (String[]) Arrays.copyOf(permissions, permissions.length);
                    Intrinsics.checkNotNullParameter(permissions2, "permissions");
                    return EzPermission.isAllGranted(context, (String[]) Arrays.copyOf(permissions2, permissions2.length));
                }

                @Override // com.bytedance.android.gamecp.host_api.platform.IHostAction
                public final void smartRouterJump(Context context, String url) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(url, "url");
                    SmartRouter.buildRoute(context, url).open();
                }

                @Override // com.bytedance.android.gamecp.host_api.platform.IHostAction
                public final boolean handleSchema(Context context, String str, Bundle bundle) {
                    ILiveOuterService iLiveOuterServiceLLLLLLIL;
                    if (context == null || str == null) {
                        return false;
                    }
                    String queryParameter = Uri.parse(str).getQueryParameter("gamecp_detail_page_pad_adapt");
                    if (queryParameter == null) {
                        queryParameter = ProfileManager.VERSION;
                    }
                    if (Intrinsics.areEqual(queryParameter, ProfileManager.VERSION) && (iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL()) != null && Intrinsics.areEqual(iLiveOuterServiceLLLLLLIL.getLiveSettingValue("gamecp_detail_page_pad_adapt", Boolean.FALSE), Boolean.TRUE) && C19643211mV.LIZIZ(context)) {
                        str = C19643211mV.LIZ(str);
                    }
                    LiveOuterService.LLLLLLIL().LLJJJ().getClass();
                    return Live.getHostService().action().handleSchema(context, str, bundle);
                }

                @Override // com.bytedance.android.gamecp.host_api.platform.IHostAction
                public final void LJJJIL(Activity activity, C2273481Drz c2273481Drz, Cert cert, String... permissions) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(cert, "cert");
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    C19842312dW.LIZ(activity, c2273481Drz, cert, (String[]) Arrays.copyOf(permissions, permissions.length));
                }

                @Override // com.bytedance.android.gamecp.host_api.platform.IHostAction
                public final void LLILLL(String str, String str2, Long l, String str3, final C19691411uH c19691411uH) {
                    long j = 0;
                    if (str3 != null) {
                        try {
                            j = Long.parseLong(str3);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.hos36", "agrmem1lifofan", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                    ((com.bytedance.android.livehostapi.platform.IHostAction) ServiceManager.LJIIJ(com.bytedance.android.livehostapi.platform.IHostAction.class)).addGroupMemberListForFans(str, str2, l, Long.valueOf(j), 7, new InterfaceC20645315jk() { // from class: X.11zW
                        @Override // X.InterfaceC20645315jk
                        public final void onFailure(JSONObject jSONObject) {
                            InterfaceC19723811zV interfaceC19723811zV = c19691411uH;
                            if (interfaceC19723811zV != null) {
                                interfaceC19723811zV.onFailure(jSONObject);
                            }
                        }

                        @Override // X.InterfaceC20645315jk
                        public final void onSuccess(JSONObject jSONObject) {
                            InterfaceC19723811zV interfaceC19723811zV = c19691411uH;
                            if (interfaceC19723811zV != null) {
                                interfaceC19723811zV.onSuccess();
                            }
                        }
                    });
                }
            };
        }
        IHostAction iHostAction = this.mHostAction;
        Intrinsics.checkNotNull(iHostAction);
        return iHostAction;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostService
    public IHostAirCompressService getHostAirCompressService() {
        if (this.mHostAirCompressService == null) {
            this.mHostAirCompressService = new C19826912b2();
        }
        IHostAirCompressService iHostAirCompressService = this.mHostAirCompressService;
        Intrinsics.checkNotNull(iHostAirCompressService);
        return iHostAirCompressService;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostService
    public IHostAppService getHostAppService() {
        if (this.mHostAppService == null) {
            this.mHostAppService = new HostAppServiceImpl();
        }
        IHostAppService iHostAppService = this.mHostAppService;
        Intrinsics.checkNotNull(iHostAppService);
        return iHostAppService;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostService
    public IHostBusiness getHostBusiness() {
        if (this.mHostBusiness == null) {
            this.mHostBusiness = new IHostBusiness() { // from class: X.11yJ
                public String a = "";

                @Override // com.bytedance.android.gamecp.host_api.business.IHostBusiness
                public final void LIZLLL() {
                    EventBusWrapper.unregister(this);
                }

                @Override // com.bytedance.android.gamecp.host_api.business.IHostBusiness
                public final boolean isSideBarPageInMain() {
                    return HomeSideBarServiceProxy.INSTANCE.isLeftSideBarPageInMain();
                }

                @Override // com.bytedance.android.gamecp.host_api.business.IHostBusiness
                public final boolean isEnablePersonalRecommend() {
                    com.bytedance.android.livehostapi.business.IHostBusiness iHostBusiness = (com.bytedance.android.livehostapi.business.IHostBusiness) ServiceManager.getService(com.bytedance.android.livehostapi.business.IHostBusiness.class);
                    if (iHostBusiness == null || !iHostBusiness.isEnablePersonalRecommend()) {
                        return false;
                    }
                    return true;
                }

                @Override // com.bytedance.android.gamecp.host_api.business.IHostBusiness
                public final boolean hasToolbarShow() {
                    IGamecpDependService iGamecpDependServiceGamecpDependService;
                    if (C19644211mf.LIZ.LIZ()) {
                        ILive iLiveLLLFF = LiveOuterService.LLLLLLIL().LLLFF();
                        if (iLiveLLLFF == null || (iGamecpDependServiceGamecpDependService = iLiveLLLFF.gamecpDependService()) == null || !iGamecpDependServiceGamecpDependService.hasToolbarShow()) {
                            return false;
                        }
                        return true;
                    }
                    IGamecpDependService iGamecpDependServiceGamecpDependService2 = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
                    if (iGamecpDependServiceGamecpDependService2 == null) {
                        return false;
                    }
                    return iGamecpDependServiceGamecpDependService2.hasToolbarShow();
                }

                @Override // com.bytedance.android.gamecp.host_api.business.IHostBusiness
                public final void LJIILL(Context context) {
                    LiveHostOuterService.LJ().LJIILL(context);
                }

                @Override // com.bytedance.android.gamecp.host_api.business.IHostBusiness
                public final void registerEvent(String reactId) {
                    Intrinsics.checkNotNullParameter(reactId, "reactId");
                    this.a = reactId;
                    EventBusWrapper.register(this);
                }

                @Override // com.bytedance.android.gamecp.host_api.business.IHostBusiness
                public final void preloadMiniApp(String str) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("preload mini game: ");
                    sb.append(str);
                    GameCPLogger.LIZJ("MiniGame", StringBuilderCache.release(sb));
                    MiniGameServiceProxy.inst().getService().preloadMiniApp(str);
                }

                @Subscribe
                public final void onEvent(C1215880hdX event) throws JSONException {
                    IGamecpDependService iGamecpDependServiceGamecpDependService;
                    IHybridService hybridService;
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (TextUtils.equals(event.LIZ, this.a) && (iGamecpDependServiceGamecpDependService = LiveOuterService.LLLLLLIL().getLive().gamecpDependService()) != null && (hybridService = iGamecpDependServiceGamecpDependService.getHybridService()) != null) {
                        JSONObject jSONObject = new JSONObject();
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("play_state", event.LIZIZ);
                        jSONObject2.put("current_time", Float.valueOf(RangesKt___RangesKt.coerceAtLeast(event.LIZJ, 0L) / 1000.0f));
                        jSONObject2.put("current_item_id", event.LIZLLL);
                        jSONObject2.put("react_id", this.a);
                        jSONObject.put("data", jSONObject2);
                        jSONObject.put("eventName", "video_state_change");
                        hybridService.sendEventToAllJsBridges("notification", jSONObject);
                    }
                }

                @Override // com.bytedance.android.gamecp.host_api.business.IHostBusiness
                public final void LJ(Activity activity, String str) {
                    LiveOuterService.LLLLLLIL().LJ(activity, str);
                }

                @Override // com.bytedance.android.gamecp.host_api.business.IHostBusiness
                public final void LJII(Activity activity, C12CX c12cx, Map<String, String> map) {
                    LiveOuterService.LLLLLLIL().LJII(activity, c12cx, map);
                }

                @Override // com.bytedance.android.gamecp.host_api.business.IHostBusiness
                public final void LJJZZI(Context context, JSONObject jSONObject, C19716311yI c19716311yI) {
                    LiveHostOuterService.LJ().LJJL(context, jSONObject, new C19716711yM(c19716311yI));
                }

                @Override // com.bytedance.android.gamecp.host_api.business.IHostBusiness
                public final void LLILIL(Context context, JSONObject jSONObject, C19716211yH c19716211yH) {
                    LiveHostOuterService.LJ().LJJJJLL(context, jSONObject, new C19716611yL(c19716211yH));
                }

                @Override // com.bytedance.android.gamecp.host_api.business.IHostBusiness
                public final void showCloudGameIconAnim(String str, Bitmap bitmap, final Map<String, String> reportParams) {
                    String str2 = str;
                    Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                    Intrinsics.checkNotNullParameter(reportParams, "reportParams");
                    if (str2 == null) {
                        str2 = "";
                    }
                    HomeSideBarServiceProxy.INSTANCE.showEntranceAnim(new C0XTA("recently_apps", str2, bitmap, "最近玩过的", C0XTE.LIZ, 24), new InterfaceC852270XOs() { // from class: X.0wbX
                        @Override // X.InterfaceC852270XOs
                        public final void onShowCancel() {
                        }

                        @Override // X.InterfaceC852270XOs
                        public final void onShowEnd() {
                        }

                        @Override // X.InterfaceC852270XOs
                        public final void onShowStart() {
                            IHostLogService logService = HostProxy.getHostService().getLogService();
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.putAll(reportParams);
                            linkedHashMap.put("result", "success");
                            logService.logV3("livesdk_cg_side_dynamic_request_result", linkedHashMap);
                        }

                        @Override // X.InterfaceC852270XOs
                        public final void LIZ(SideBarEntryAnimFailReason reason) {
                            Intrinsics.checkNotNullParameter(reason, "reason");
                            IHostLogService logService = HostProxy.getHostService().getLogService();
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.putAll(reportParams);
                            linkedHashMap.put("result", "fail");
                            linkedHashMap.put("fail_reason", reason.name());
                            linkedHashMap.put("error_code", String.valueOf(reason.getCode()));
                            logService.logV3("livesdk_cg_side_dynamic_request_result", linkedHashMap);
                        }
                    });
                    HostProxy.getHostService().getLogService().logV3("livesdk_cg_side_dynamic_request", reportParams);
                }

                @Override // com.bytedance.android.gamecp.host_api.business.IHostBusiness
                public final void LJJLI(String str, C1919160zvr c1919160zvr, final C19630011kN c19630011kN) throws JSONException {
                    String schema;
                    String str2;
                    String str3;
                    String str4;
                    String str5;
                    String str6;
                    String str7;
                    String str8;
                    SchemaInfo.Builder builder = new SchemaInfo.Builder(str);
                    C19629911kM c19629911kM = c1919160zvr.LIZIZ;
                    if (c19629911kM != null) {
                        String str9 = c19629911kM.LIZIZ;
                        if (Intrinsics.areEqual(str9, "0")) {
                            String str10 = c19629911kM.LIZLLL;
                            if (str10 == null) {
                                str10 = "";
                            }
                            builder.customField("room_id", str10);
                            String str11 = c19629911kM.LJFF;
                            if (str11 == null) {
                                str11 = "";
                            }
                            builder.customField("anchor_id", str11);
                            String str12 = c19629911kM.LIZLLL;
                            if (str12 == null) {
                                str12 = "";
                            }
                            builder.bdpLogField("room_id", str12);
                            String str13 = c19629911kM.LJFF;
                            if (str13 == null) {
                                str13 = "";
                            }
                            builder.bdpLogField("anchor_id", str13);
                            if (c19629911kM.LIZJ) {
                                str8 = "anchor";
                            } else {
                                str8 = "audience";
                            }
                            builder.extraField("role", str8);
                        } else if (Intrinsics.areEqual(str9, ProfileManager.VERSION)) {
                            String str14 = c19629911kM.LJ;
                            if (str14 == null) {
                                str14 = "";
                            }
                            builder.customField("group_id", str14);
                            String str15 = c19629911kM.LJFF;
                            if (str15 == null) {
                                str15 = "";
                            }
                            builder.customField("author_id", str15);
                            String str16 = c19629911kM.LJ;
                            if (str16 == null) {
                                str16 = "";
                            }
                            builder.bdpLogField("group_id", str16);
                            String str17 = c19629911kM.LJFF;
                            if (str17 == null) {
                                str17 = "";
                            }
                            builder.bdpLogField("author_id", str17);
                        }
                        if (GameCpTargetUtils.isDouyin() && ((str7 = c19629911kM.LIZLLL) == null || StringsKt__StringsKt.isBlank(str7))) {
                            str3 = "203037";
                        } else if (GameCpTargetUtils.isDouyin() && (str6 = c19629911kM.LIZLLL) != null && !StringsKt__StringsKt.isBlank(str6)) {
                            str3 = "023013";
                        } else if (GameCpTargetUtils.isDylite() && ((str5 = c19629911kM.LIZLLL) == null || StringsKt__StringsKt.isBlank(str5))) {
                            str3 = "103037";
                        } else if (!GameCpTargetUtils.isDylite() || (str4 = c19629911kM.LIZLLL) == null || StringsKt__StringsKt.isBlank(str4)) {
                            str3 = "";
                        } else {
                            str3 = "103013";
                        }
                        builder.scene(str3);
                    }
                    builder.customField("game_type", "live_play+");
                    builder.bdpLogLaunchFrom("live_play+");
                    String str18 = c1919160zvr.LIZ;
                    if (str18 == null) {
                        str18 = "";
                    }
                    builder.bdpLogLocation(str18);
                    Map<String, String> map = c1919160zvr.LIZJ;
                    if (map != null) {
                        for (Map.Entry<String, String> entry : map.entrySet()) {
                            String key = entry.getKey();
                            String value = entry.getValue();
                            if (value == null) {
                                value = "";
                            }
                            builder.bdpLogField(key, value);
                        }
                    }
                    builder.launchMode(SchemaInfo.LaunchMode.HOST_STACK);
                    SchemaInfo schemaInfoBuild = builder.build();
                    if (schemaInfoBuild != null) {
                        schema = schemaInfoBuild.toSchema();
                        if (schema != null) {
                            str2 = schema;
                        }
                        GameCPLogger.LIZJ("MiniGame", str2);
                        MiniGameServiceProxy.inst().getService().openMiniApp(AppContextManager.INSTANCE.getApplicationContext(), schema, (ExtraParams) null, new AbsBdpAppStatusListener() { // from class: X.11yD
                            @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
                            public final void onLaunchFinish(int i, String msg, Bundle bundle) {
                                Intrinsics.checkNotNullParameter(msg, "msg");
                                super.onLaunchFinish(i, msg, bundle);
                                if (i == 0) {
                                    InterfaceC19630111kO interfaceC19630111kO = c19630011kN;
                                    if (interfaceC19630111kO != null) {
                                        interfaceC19630111kO.onSuccess();
                                        return;
                                    }
                                    return;
                                }
                                InterfaceC19630111kO interfaceC19630111kO2 = c19630011kN;
                                if (interfaceC19630111kO2 == null) {
                                    return;
                                }
                                interfaceC19630111kO2.onFail(i, msg);
                            }
                        });
                    }
                    schema = null;
                    str2 = "schema parse error";
                    GameCPLogger.LIZJ("MiniGame", str2);
                    MiniGameServiceProxy.inst().getService().openMiniApp(AppContextManager.INSTANCE.getApplicationContext(), schema, (ExtraParams) null, new AbsBdpAppStatusListener() { // from class: X.11yD
                        @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
                        public final void onLaunchFinish(int i, String msg, Bundle bundle) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            super.onLaunchFinish(i, msg, bundle);
                            if (i == 0) {
                                InterfaceC19630111kO interfaceC19630111kO = c19630011kN;
                                if (interfaceC19630111kO != null) {
                                    interfaceC19630111kO.onSuccess();
                                    return;
                                }
                                return;
                            }
                            InterfaceC19630111kO interfaceC19630111kO2 = c19630011kN;
                            if (interfaceC19630111kO2 == null) {
                                return;
                            }
                            interfaceC19630111kO2.onFail(i, msg);
                        }
                    });
                }

                @Override // com.bytedance.android.gamecp.host_api.business.IHostBusiness
                public final Dialog LJIIJJI(Context context, String str, CharSequence charSequence, String str2, DialogInterface.OnClickListener onClickListener, String str3, DialogInterface.OnClickListener onClickListener2) {
                    return LiveHostOuterService.LJ().LJIIJJI(context, str, charSequence, str2, onClickListener, str3, onClickListener2);
                }
            };
        }
        IHostBusiness iHostBusiness = this.mHostBusiness;
        Intrinsics.checkNotNull(iHostBusiness);
        return iHostBusiness;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostService
    public C11HR getHostCommonSubscribeService() {
        if (this.mHostCommonSubscribeService == null) {
            this.mHostCommonSubscribeService = new C11HR() { // from class: X.0FUu
                @Override // X.C11HR
                public final void LJIILJJIL(String popId, String str) {
                    Intrinsics.checkNotNullParameter(popId, "popId");
                    if (C390120FBf.LIZ()) {
                        ICommonSubscribePanelService iCommonSubscribePanelService = (ICommonSubscribePanelService) C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(ICommonSubscribePanelService.class));
                        if (iCommonSubscribePanelService != null) {
                            iCommonSubscribePanelService.LJJLIIIJLJLI(new C389610F9g(popId, "cloud_game_container", true, null, null));
                            return;
                        }
                        return;
                    }
                    C0FVR.LIZIZ.LJFF().LIZIZ(new C0FUU(popId, "cloud_game_container", true, null, null));
                }

                @Override // X.C11HR
                public final void LJJLIL(String popId, final Function1<? super Integer, Unit> successEvent, final Function2<? super Integer, ? super String, Unit> failEvent) {
                    Intrinsics.checkNotNullParameter(popId, "popId");
                    Intrinsics.checkNotNullParameter(successEvent, "successEvent");
                    Intrinsics.checkNotNullParameter(failEvent, "failEvent");
                    if (C390120FBf.LIZ()) {
                        ICommonSubscribePanelService iCommonSubscribePanelService = (ICommonSubscribePanelService) C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(ICommonSubscribePanelService.class));
                        if (iCommonSubscribePanelService != null) {
                            iCommonSubscribePanelService.LJIJ(popId, new InterfaceC389730F9s() { // from class: X.04dQ
                                @Override // X.InterfaceC389730F9s
                                public final void onSuccess() {
                                    successEvent.invoke(1);
                                }

                                @Override // X.InterfaceC389730F9s
                                public final void onFailure(String msg) {
                                    Intrinsics.checkNotNullParameter(msg, "msg");
                                    failEvent.invoke(0, msg);
                                }
                            });
                            return;
                        }
                        return;
                    }
                    C0FVR.LIZIZ.LJFF().LIZ(popId, new InterfaceC395120FUl() { // from class: X.04dR
                        @Override // X.InterfaceC395120FUl
                        public final void onSuccess() {
                            successEvent.invoke(1);
                        }

                        @Override // X.InterfaceC395120FUl
                        public final void onFailure(String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            failEvent.invoke(0, msg);
                        }
                    });
                }
            };
        }
        C11HR c11hr = this.mHostCommonSubscribeService;
        if (c11hr == null) {
            return new C11HR() { // from class: X.0FUu
                @Override // X.C11HR
                public final void LJIILJJIL(String popId, String str) {
                    Intrinsics.checkNotNullParameter(popId, "popId");
                    if (C390120FBf.LIZ()) {
                        ICommonSubscribePanelService iCommonSubscribePanelService = (ICommonSubscribePanelService) C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(ICommonSubscribePanelService.class));
                        if (iCommonSubscribePanelService != null) {
                            iCommonSubscribePanelService.LJJLIIIJLJLI(new C389610F9g(popId, "cloud_game_container", true, null, null));
                            return;
                        }
                        return;
                    }
                    C0FVR.LIZIZ.LJFF().LIZIZ(new C0FUU(popId, "cloud_game_container", true, null, null));
                }

                @Override // X.C11HR
                public final void LJJLIL(String popId, final Function1<? super Integer, Unit> successEvent, final Function2<? super Integer, ? super String, Unit> failEvent) {
                    Intrinsics.checkNotNullParameter(popId, "popId");
                    Intrinsics.checkNotNullParameter(successEvent, "successEvent");
                    Intrinsics.checkNotNullParameter(failEvent, "failEvent");
                    if (C390120FBf.LIZ()) {
                        ICommonSubscribePanelService iCommonSubscribePanelService = (ICommonSubscribePanelService) C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(ICommonSubscribePanelService.class));
                        if (iCommonSubscribePanelService != null) {
                            iCommonSubscribePanelService.LJIJ(popId, new InterfaceC389730F9s() { // from class: X.04dQ
                                @Override // X.InterfaceC389730F9s
                                public final void onSuccess() {
                                    successEvent.invoke(1);
                                }

                                @Override // X.InterfaceC389730F9s
                                public final void onFailure(String msg) {
                                    Intrinsics.checkNotNullParameter(msg, "msg");
                                    failEvent.invoke(0, msg);
                                }
                            });
                            return;
                        }
                        return;
                    }
                    C0FVR.LIZIZ.LJFF().LIZ(popId, new InterfaceC395120FUl() { // from class: X.04dR
                        @Override // X.InterfaceC395120FUl
                        public final void onSuccess() {
                            successEvent.invoke(1);
                        }

                        @Override // X.InterfaceC395120FUl
                        public final void onFailure(String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            failEvent.invoke(0, msg);
                        }
                    });
                }
            };
        }
        return c11hr;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostService
    public IHostContext getHostContext() {
        if (this.mHostContext == null) {
            this.mHostContext = new IHostContext() { // from class: X.11yT
                @Override // com.bytedance.android.gamecp.host_api.service.IHostContext
                public final void LJIIZILJ() {
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostContext
                public final void LJLILLLLZI() {
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostContext
                public final boolean isLocalTest() {
                    return false;
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostContext
                public final HashMap<String, String> LJJJLZIJ() {
                    return new HashMap<>();
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostContext
                public final Context getAppContext() {
                    return AppContextManager.INSTANCE.getApplicationContext();
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostContext
                public final int getAppId() {
                    return AppContextManager.INSTANCE.getAppId();
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostContext
                public final String getAppName() {
                    return AppContextManager.INSTANCE.getAppName();
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostContext
                public final String getChannel() {
                    return AppContextManager.INSTANCE.getChannel();
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostContext
                public final long getVersionCode() {
                    return AppContextManager.INSTANCE.getVersionCode();
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostContext
                public final int hostAppId() {
                    return AppContextManager.INSTANCE.getAppId();
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostContext
                public final String LJJIJL() {
                    String deviceId = DeviceRegisterManager.getDeviceId();
                    Intrinsics.checkNotNullExpressionValue(deviceId, "getDeviceId(...)");
                    return deviceId;
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostContext
                public final int getAppIcon() {
                    LiveHostOuterService.LJ().getAppIcon();
                    return R.mipmap.__res_0x7f0e0004;
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostContext
                public final Application getApplication() {
                    Application application = ApplicationHolder.getApplication();
                    Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
                    return application;
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostContext
                public final String getDeviceId() {
                    String deviceId = DeviceRegisterManager.getDeviceId();
                    Intrinsics.checkNotNullExpressionValue(deviceId, "getDeviceId(...)");
                    return deviceId;
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostContext
                public final String getDevicePlatform() {
                    if (PadCommonServiceImpl.LIZJ().isPad()) {
                        return "Android_Pad";
                    }
                    return "Android";
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostContext
                public final boolean isBoe() {
                    return LiveHostOuterService.LJ().enableBoe();
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostContext
                public final boolean LJJLIIIJLLLLLLLZ() {
                    com.ss.android.ugc.aweme.framework.services.ServiceManager serviceManager = com.ss.android.ugc.aweme.framework.services.ServiceManager.get();
                    Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
                    IOpenPlatformDevelopModeService iOpenPlatformDevelopModeService = (IOpenPlatformDevelopModeService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IOpenPlatformDevelopModeService.class));
                    if (iOpenPlatformDevelopModeService != null) {
                        return iOpenPlatformDevelopModeService.shouldDevelopModeEntranceVisible();
                    }
                    return false;
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostContext
                public final boolean isOpSandboxDevMode() {
                    com.ss.android.ugc.aweme.framework.services.ServiceManager serviceManager = com.ss.android.ugc.aweme.framework.services.ServiceManager.get();
                    Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
                    IOpenPlatformDevelopModeService iOpenPlatformDevelopModeService = (IOpenPlatformDevelopModeService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IOpenPlatformDevelopModeService.class));
                    if (iOpenPlatformDevelopModeService != null) {
                        return iOpenPlatformDevelopModeService.isDevelopMode();
                    }
                    return false;
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostContext
                public final String LJJLIIJ(String key) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    return ExperimentManager.LIZJ(key);
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostContext
                public final String LIZ(Context ctx) {
                    Object objCreateFailure;
                    Intrinsics.checkNotNullParameter(ctx, "ctx");
                    try {
                        objCreateFailure = Oaid.instance(ctx).getOaidId();
                        if (objCreateFailure == null) {
                            objCreateFailure = C0ICE.LIZJ(ctx).LIZ();
                        }
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.hos37", "goa", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    return (String) objCreateFailure;
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostContext
                public final <T> T LJJLIIIJJIZ(ClientABTestKey<T> key, boolean z) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    return (T) ExperimentManager.getExperimentValue(key.LIZ, key.LIZIZ, key.LIZJ, key.LIZLLL, z);
                }
            };
        }
        IHostContext iHostContext = this.mHostContext;
        Intrinsics.checkNotNull(iHostContext);
        return iHostContext;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostService
    public InterfaceC19535511Ok getHostDownloadService() {
        if (this.mHostDownloadService == null) {
            this.mHostDownloadService = new InterfaceC19535511Ok() { // from class: X.11Of
                @Override // X.InterfaceC19535511Ok
                public final void LJJJJJ(String gameId, InterfaceC19535311Oi permissionCallback) {
                    Intrinsics.checkNotNullParameter(gameId, "gameId");
                    Intrinsics.checkNotNullParameter(permissionCallback, "permissionCallback");
                }

                @Override // X.InterfaceC19535511Ok
                public final void LJJJLL() {
                }

                @Override // X.InterfaceC19535511Ok
                public final void LLILLIZIL() {
                }

                @Override // X.InterfaceC19535511Ok
                public final boolean LJFF() {
                    C19535811On c19535811On = C19535111Og.LIZ;
                    return C19535111Og.LIZ.LIZJ();
                }

                @Override // X.InterfaceC19535511Ok
                public final void initGameCenterConfig(Context context) {
                    IGameCenterService iGameCenterServiceLIZIZ = GameCenterServiceImpl.LIZIZ();
                    if (iGameCenterServiceLIZIZ != null) {
                        iGameCenterServiceLIZIZ.initGameCenterConfig(context);
                    }
                }

                @Override // X.InterfaceC19535511Ok
                public final void cancelOrder(Context context, JSONObject params) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(params, "params");
                    try {
                        IGameCenterService iGameCenterServiceLIZIZ = GameCenterServiceImpl.LIZIZ();
                        if (iGameCenterServiceLIZIZ != null) {
                            iGameCenterServiceLIZIZ.cancelOrder(context, params);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.hos19", "can1ord", "java/lang/Exception", ProfileManager.VERSION);
                        GameCPLogger.LIZIZ("HostDownloadServiceImpl", "cancelOrder exception = " + e);
                    }
                }

                @Override // X.InterfaceC19535511Ok
                public final void orderGame(Context context, JSONObject params) throws Exception {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(params, "params");
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("action_type", 1);
                        jSONObject.put("order_info", params);
                        IGameCenterService iGameCenterServiceLIZIZ = GameCenterServiceImpl.LIZIZ();
                        if (iGameCenterServiceLIZIZ != null) {
                            iGameCenterServiceLIZIZ.orderGame(context, jSONObject);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.hos19", "ordga", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        if (params.optBoolean("throw_error", false)) {
                            throw e;
                        }
                    }
                }
            };
        }
        InterfaceC19535511Ok interfaceC19535511Ok = this.mHostDownloadService;
        Intrinsics.checkNotNull(interfaceC19535511Ok);
        return interfaceC19535511Ok;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostService
    public IHostFmpCalculatorService getHostFmpCalculatorService() {
        if (this.mHostFmpCalculatorService == null) {
            this.mHostFmpCalculatorService = new IHostFmpCalculatorService() { // from class: X.11um
                @Override // com.bytedance.android.gamecp.host_api.service.IHostFmpCalculatorService
                public final IHostFmpCalculatorService.Disposable startMonitorFmp(FmpCalculator fmpCalculator) {
                    Intrinsics.checkNotNullParameter(fmpCalculator, "fmpCalculator");
                    com.bytedance.ies.ugc.aweme.fmp.core.FmpCalculator fmpCalculator2 = new com.bytedance.ies.ugc.aweme.fmp.core.FmpCalculator(fmpCalculator.LIZIZ, fmpCalculator.LIZJ, fmpCalculator.LIZLLL, fmpCalculator.LJFF, fmpCalculator.LJI, fmpCalculator.LJII, fmpCalculator.LJIIIIZZ, fmpCalculator.LJIIIZ, fmpCalculator.LJIIJ, fmpCalculator.LJIIJJI, DiffCalMode.CLOSE, false);
                    fmpCalculator2.setFmpCallback(new FmpCallback(fmpCalculator.LJ) { // from class: X.0cWA
                        public final FmpCalculator.FmpCallback LIZ;

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final boolean canStartCalculate() {
                            FmpCalculator.FmpCallback fmpCallback = this.LIZ;
                            if (fmpCallback != null) {
                                return fmpCallback.canStartCalculate();
                            }
                            return false;
                        }

                        {
                            this.LIZ = fmpCallback;
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final String getViewGroupName(View view) {
                            return FmpCallback.DefaultImpls.getViewGroupName(this, view);
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final boolean needCalculateCardFmp(View view) {
                            return FmpCallback.DefaultImpls.needCalculateCardFmp(this, view);
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final boolean isViewValid(View view) {
                            Intrinsics.checkNotNullParameter(view, "view");
                            FmpCalculator.FmpCallback fmpCallback = this.LIZ;
                            if (fmpCallback != null) {
                                return fmpCallback.isViewValid(view);
                            }
                            return true;
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final void onFmpResult(FmpCallback.Type type, long j, long j2, FmpCallback.Metrics metrics) {
                            Unit unit;
                            Intrinsics.checkNotNullParameter(type, "type");
                            Intrinsics.checkNotNullParameter(metrics, "metrics");
                            FmpCallback.DefaultImpls.onFmpResult(this, type, j, j2, metrics);
                            try {
                                FmpCalculator.FmpCallback fmpCallback = this.LIZ;
                                if (fmpCallback != null) {
                                    fmpCallback.onFmpResult(FmpCalculator.FmpCallback.Type.valueOf(type.name()), j, j2, new FmpCalculator.FmpCallback.Metrics(metrics.LIZ, metrics.LIZIZ, metrics.LIZJ));
                                    unit = Unit.INSTANCE;
                                } else {
                                    unit = null;
                                }
                                Result.m1866constructorimpl(unit);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.hos14", "ofmres", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final void onCardStateChange(View view, boolean z, boolean z2, long j, long j2) {
                            FmpCallback.DefaultImpls.onCardStateChange(this, view, z, z2, j, j2);
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final void onCalculateLayoutChange(long j, long j2, int i, int i2, int i3, int i4, float f, float f2, boolean z) {
                            Unit unit;
                            FmpCallback.DefaultImpls.onCalculateLayoutChange(this, j, j2, i, i2, i3, i4, f, f2, z);
                            try {
                                FmpCalculator.FmpCallback fmpCallback = this.LIZ;
                                if (fmpCallback != null) {
                                    fmpCallback.onCalculateLayoutChange(j, j2, i, i2, i3, i4, f, f2, z);
                                    unit = Unit.INSTANCE;
                                } else {
                                    unit = null;
                                }
                                Result.m1866constructorimpl(unit);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.hos14", "ocal2laycha", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final void onCalculateLayoutChange(long j, long j2, byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4, float f, float f2, boolean z, DiffResult diffResult) {
                            FmpCallback.DefaultImpls.onCalculateLayoutChange(this, j, j2, bArr, bArr2, i, i2, i3, i4, f, f2, z, diffResult);
                        }
                    });
                    fmpCalculator2.startMonitorFmp();
                    return new IHostFmpCalculatorService.Disposable(fmpCalculator, fmpCalculator2) { // from class: X.11ul
                        {
                            Intrinsics.checkNotNullParameter(fmpCalculator, "fmpCalculator");
                            Intrinsics.checkNotNullParameter(fmpCalculator2, "fmpCalculatorCore");
                        }
                    };
                }
            };
        }
        IHostFmpCalculatorService iHostFmpCalculatorService = this.mHostFmpCalculatorService;
        if (iHostFmpCalculatorService == null) {
            return new IHostFmpCalculatorService() { // from class: X.11um
                @Override // com.bytedance.android.gamecp.host_api.service.IHostFmpCalculatorService
                public final IHostFmpCalculatorService.Disposable startMonitorFmp(FmpCalculator fmpCalculator) {
                    Intrinsics.checkNotNullParameter(fmpCalculator, "fmpCalculator");
                    com.bytedance.ies.ugc.aweme.fmp.core.FmpCalculator fmpCalculator2 = new com.bytedance.ies.ugc.aweme.fmp.core.FmpCalculator(fmpCalculator.LIZIZ, fmpCalculator.LIZJ, fmpCalculator.LIZLLL, fmpCalculator.LJFF, fmpCalculator.LJI, fmpCalculator.LJII, fmpCalculator.LJIIIIZZ, fmpCalculator.LJIIIZ, fmpCalculator.LJIIJ, fmpCalculator.LJIIJJI, DiffCalMode.CLOSE, false);
                    fmpCalculator2.setFmpCallback(new FmpCallback(fmpCalculator.LJ) { // from class: X.0cWA
                        public final FmpCalculator.FmpCallback LIZ;

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final boolean canStartCalculate() {
                            FmpCalculator.FmpCallback fmpCallback = this.LIZ;
                            if (fmpCallback != null) {
                                return fmpCallback.canStartCalculate();
                            }
                            return false;
                        }

                        {
                            this.LIZ = fmpCallback;
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final String getViewGroupName(View view) {
                            return FmpCallback.DefaultImpls.getViewGroupName(this, view);
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final boolean needCalculateCardFmp(View view) {
                            return FmpCallback.DefaultImpls.needCalculateCardFmp(this, view);
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final boolean isViewValid(View view) {
                            Intrinsics.checkNotNullParameter(view, "view");
                            FmpCalculator.FmpCallback fmpCallback = this.LIZ;
                            if (fmpCallback != null) {
                                return fmpCallback.isViewValid(view);
                            }
                            return true;
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final void onFmpResult(FmpCallback.Type type, long j, long j2, FmpCallback.Metrics metrics) {
                            Unit unit;
                            Intrinsics.checkNotNullParameter(type, "type");
                            Intrinsics.checkNotNullParameter(metrics, "metrics");
                            FmpCallback.DefaultImpls.onFmpResult(this, type, j, j2, metrics);
                            try {
                                FmpCalculator.FmpCallback fmpCallback = this.LIZ;
                                if (fmpCallback != null) {
                                    fmpCallback.onFmpResult(FmpCalculator.FmpCallback.Type.valueOf(type.name()), j, j2, new FmpCalculator.FmpCallback.Metrics(metrics.LIZ, metrics.LIZIZ, metrics.LIZJ));
                                    unit = Unit.INSTANCE;
                                } else {
                                    unit = null;
                                }
                                Result.m1866constructorimpl(unit);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.hos14", "ofmres", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final void onCardStateChange(View view, boolean z, boolean z2, long j, long j2) {
                            FmpCallback.DefaultImpls.onCardStateChange(this, view, z, z2, j, j2);
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final void onCalculateLayoutChange(long j, long j2, int i, int i2, int i3, int i4, float f, float f2, boolean z) {
                            Unit unit;
                            FmpCallback.DefaultImpls.onCalculateLayoutChange(this, j, j2, i, i2, i3, i4, f, f2, z);
                            try {
                                FmpCalculator.FmpCallback fmpCallback = this.LIZ;
                                if (fmpCallback != null) {
                                    fmpCallback.onCalculateLayoutChange(j, j2, i, i2, i3, i4, f, f2, z);
                                    unit = Unit.INSTANCE;
                                } else {
                                    unit = null;
                                }
                                Result.m1866constructorimpl(unit);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.hos14", "ocal2laycha", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final void onCalculateLayoutChange(long j, long j2, byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4, float f, float f2, boolean z, DiffResult diffResult) {
                            FmpCallback.DefaultImpls.onCalculateLayoutChange(this, j, j2, bArr, bArr2, i, i2, i3, i4, f, f2, z, diffResult);
                        }
                    });
                    fmpCalculator2.startMonitorFmp();
                    return new IHostFmpCalculatorService.Disposable(fmpCalculator, fmpCalculator2) { // from class: X.11ul
                        {
                            Intrinsics.checkNotNullParameter(fmpCalculator, "fmpCalculator");
                            Intrinsics.checkNotNullParameter(fmpCalculator2, "fmpCalculatorCore");
                        }
                    };
                }
            };
        }
        return iHostFmpCalculatorService;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostService
    public InterfaceC19643111mU getHostFoldPadService() {
        if (this.mIHostFoldPadService == null) {
            this.mIHostFoldPadService = new InterfaceC19643111mU() { // from class: X.1DUw
                @Override // X.InterfaceC19643111mU
                public final boolean LLILL() {
                    return IPadMultiScreenDelegate.INSTANCE.LJIIJJI();
                }

                @Override // X.InterfaceC19643111mU
                public final int getFoldType() {
                    return IFoldCommonServiceDelegate.INSTANCE.getFoldType();
                }

                @Override // X.InterfaceC19643111mU
                public final boolean isFoldDevice() {
                    return IFoldCommonServiceDelegate.INSTANCE.isFoldDevice();
                }

                @Override // X.InterfaceC19643111mU
                public final boolean isPad() {
                    return IPadCommonServiceDelegate.INSTANCE.isPad();
                }

                @Override // X.InterfaceC19643111mU
                public final boolean LJLZ(FragmentActivity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    return IPadMultiScreenDelegate.INSTANCE.LJIILL(activity, "gamecp_detail_page");
                }

                @Override // X.InterfaceC19643111mU
                public final int LLIIIL(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return IFoldCommonServiceDelegate.INSTANCE.LIZIZ(context);
                }

                @Override // X.InterfaceC19643111mU
                public final void LJLJJLL(FragmentActivity activity, String str) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    IPadMultiScreenDelegate.INSTANCE.LIZJ(activity, true, str, null);
                }

                @Override // X.InterfaceC19643111mU
                public final boolean LJIJJ(FragmentActivity activity, Function0 getContentFragment) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(getContentFragment, "getContentFragment");
                    return IPadMultiScreenDelegate.INSTANCE.LJJIJ(activity, "gamecp_detail_page", 0, getContentFragment);
                }
            };
        }
        InterfaceC19643111mU interfaceC19643111mU = this.mIHostFoldPadService;
        if (interfaceC19643111mU == null) {
            return new InterfaceC19643111mU() { // from class: X.1DUw
                @Override // X.InterfaceC19643111mU
                public final boolean LLILL() {
                    return IPadMultiScreenDelegate.INSTANCE.LJIIJJI();
                }

                @Override // X.InterfaceC19643111mU
                public final int getFoldType() {
                    return IFoldCommonServiceDelegate.INSTANCE.getFoldType();
                }

                @Override // X.InterfaceC19643111mU
                public final boolean isFoldDevice() {
                    return IFoldCommonServiceDelegate.INSTANCE.isFoldDevice();
                }

                @Override // X.InterfaceC19643111mU
                public final boolean isPad() {
                    return IPadCommonServiceDelegate.INSTANCE.isPad();
                }

                @Override // X.InterfaceC19643111mU
                public final boolean LJLZ(FragmentActivity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    return IPadMultiScreenDelegate.INSTANCE.LJIILL(activity, "gamecp_detail_page");
                }

                @Override // X.InterfaceC19643111mU
                public final int LLIIIL(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return IFoldCommonServiceDelegate.INSTANCE.LIZIZ(context);
                }

                @Override // X.InterfaceC19643111mU
                public final void LJLJJLL(FragmentActivity activity, String str) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    IPadMultiScreenDelegate.INSTANCE.LIZJ(activity, true, str, null);
                }

                @Override // X.InterfaceC19643111mU
                public final boolean LJIJJ(FragmentActivity activity, Function0 getContentFragment) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(getContentFragment, "getContentFragment");
                    return IPadMultiScreenDelegate.INSTANCE.LJJIJ(activity, "gamecp_detail_page", 0, getContentFragment);
                }
            };
        }
        return interfaceC19643111mU;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostService
    public IHostGameBindService getHostGameBindService() {
        if (this.mHostGameBindService == null) {
            this.mHostGameBindService = new IHostGameBindService() { // from class: X.12Dj
                public static void LJIIIZ(String str, Map map) {
                    String string;
                    Unit unit;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("jump_reason", str);
                    Object obj = map.get("track_params");
                    if (obj != null) {
                        string = obj.toString();
                    } else {
                        string = null;
                    }
                    if (string != null) {
                        try {
                            JSONObject jSONObject = new JSONObject(string);
                            Iterator<String> itKeys = jSONObject.keys();
                            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                Intrinsics.checkNotNull(next);
                                if (C19586411dL.LIZ(next)) {
                                    linkedHashMap.put(next, jSONObject.optString(next));
                                }
                            }
                            unit = Unit.INSTANCE;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.hos13", "triggerRouteOutCertData", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    } else {
                        unit = null;
                    }
                    Result.m1866constructorimpl(unit);
                    C19586411dL.LIZIZ(linkedHashMap, null);
                }

                public static void LJI(Context context, Map map, IGameBindPanelActionListener iGameBindPanelActionListener) {
                    String string;
                    Boolean boolValueOf;
                    ILive live;
                    IGamecpDependService iGamecpDependServiceGamecpDependService;
                    Object obj = map.get("web_url");
                    if (obj == null || (string = obj.toString()) == null) {
                        string = "";
                    }
                    if (TextUtils.isEmpty(string)) {
                        iGameBindPanelActionListener.onNotInstalled(ProfileManager.VERSION);
                        return;
                    }
                    try {
                        Uri uri = Uri.parse(string);
                        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                        if (iLiveOuterServiceLLLLLLIL != null && (live = iLiveOuterServiceLLLLLLIL.getLive()) != null && (iGamecpDependServiceGamecpDependService = live.gamecpDependService()) != null) {
                            boolValueOf = Boolean.valueOf(iGamecpDependServiceGamecpDependService.handle(context, uri));
                        } else {
                            boolValueOf = null;
                        }
                        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                            iGameBindPanelActionListener.onJumpToBindPageSuccess("qq_h5");
                        } else {
                            iGameBindPanelActionListener.onError("qq_h5", "open qq h5 fail");
                        }
                    } catch (NullPointerException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.hos13", "sqqh5bipag", "java/lang/NullPointerException", ProfileManager.VERSION);
                        iGameBindPanelActionListener.onError("qq_h5", "url wrong");
                    }
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostGameBindService
                public final void openLoadingAuthDialog(FragmentActivity activity, Map<String, Object> params, final IHostOpenAuthListener listener) {
                    String string;
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    Object obj = params.get("comment_id");
                    if (obj != null) {
                        string = obj.toString();
                    } else {
                        string = null;
                    }
                    SendAuth$Request sendAuth$Request = new SendAuth$Request();
                    sendAuth$Request.clientKey = String.valueOf(params.get("client_key"));
                    try {
                        Object objFromJson = GsonUtil.fromJson(String.valueOf(params.get("scopes")), (Class<Object>) new HashMap().getClass());
                        StringBuilder sb = new StringBuilder();
                        StringBuilder sb2 = new StringBuilder();
                        StringBuilder sb3 = new StringBuilder();
                        if (objFromJson != null) {
                            for (Map.Entry entry : ((Map) objFromJson).entrySet()) {
                                String str = (String) entry.getKey();
                                int iIntValue = ((Number) entry.getValue()).intValue();
                                if (iIntValue != 0) {
                                    if (iIntValue != 1) {
                                        if (iIntValue == 2) {
                                            if (sb3.length() > 0) {
                                                sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                            }
                                            sb3.append(StringsKt__StringsKt.trim((CharSequence) str).toString());
                                        }
                                    } else {
                                        if (sb2.length() > 0) {
                                            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                        }
                                        sb2.append(str);
                                    }
                                } else {
                                    if (sb.length() > 0) {
                                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                    }
                                    sb.append(str);
                                }
                            }
                        }
                        if (sb.length() > 0) {
                            sendAuth$Request.scope = sb.toString();
                        }
                        if (sb2.length() > 0) {
                            sendAuth$Request.optionalScope0 = sb2.toString();
                        }
                        if (sb3.length() > 0) {
                            sendAuth$Request.optionalScope1 = sb3.toString();
                        }
                        Bundle bundle = new Bundle();
                        sendAuth$Request.toBundle(bundle);
                        if (!TextUtils.isEmpty(string)) {
                            bundle.putString("_bytedance_params_auth_comment_id", string);
                        }
                        OpenPlatformServiceImpl.LJJIII().openLoadingAuthDialog(bundle, new IAuthHalfResponseListener() { // from class: X.12EL
                            @Override // com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener
                            public final void onCancel(SendAuth$Response response, String isAutoAuth) {
                                Intrinsics.checkNotNullParameter(response, "response");
                                Intrinsics.checkNotNullParameter(isAutoAuth, "isAutoAuth");
                                IHostOpenAuthListener iHostOpenAuthListener = listener;
                                int i = response.errorCode;
                                String str2 = response.errorMsg;
                                if (str2 == null) {
                                    str2 = "";
                                }
                                iHostOpenAuthListener.onError(i, str2);
                            }

                            @Override // com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener
                            public final void onError(SendAuth$Response response, String isAutoAuth) {
                                Intrinsics.checkNotNullParameter(response, "response");
                                Intrinsics.checkNotNullParameter(isAutoAuth, "isAutoAuth");
                                IHostOpenAuthListener iHostOpenAuthListener = listener;
                                int i = response.errorCode;
                                String str2 = response.errorMsg;
                                if (str2 == null) {
                                    str2 = "";
                                }
                                iHostOpenAuthListener.onError(i, str2);
                            }

                            @Override // com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener
                            public final void onSuccess(SendAuth$Response response, String isAutoAuth) {
                                boolean z;
                                Intrinsics.checkNotNullParameter(response, "response");
                                Intrinsics.checkNotNullParameter(isAutoAuth, "isAutoAuth");
                                IHostOpenAuthListener iHostOpenAuthListener = listener;
                                String str2 = response.grantedPermissions;
                                String str3 = "";
                                if (str2 == null) {
                                    str2 = "";
                                }
                                String str4 = response.authCode;
                                if (str4 != null) {
                                    str3 = str4;
                                }
                                Bundle bundle2 = response.extras;
                                if (bundle2 != null) {
                                    z = bundle2.getBoolean("with_privacy_agreement");
                                } else {
                                    z = false;
                                }
                                iHostOpenAuthListener.onSuccess(str2, str3, z);
                            }
                        }, activity, AuthJsbType.AUTH_NORMAL);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.hos13", "hoptsco1", "java/lang/Exception", ProfileManager.VERSION);
                        listener.onError(-1, "scopes format failed");
                    }
                }

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
                java.lang.NullPointerException
                 */
                /* JADX WARN: Removed duplicated region for block: B:19:0x0066  */
                /* JADX WARN: Removed duplicated region for block: B:44:0x00dd  */
                @Override // com.bytedance.android.gamecp.host_api.service.IHostGameBindService
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void showTencentBindPage(android.content.Context r13, java.util.Map<java.lang.String, java.lang.Object> r14, com.bytedance.android.gamecp.host_api.service.IGameBindPanelActionListener r15) {
                    /*
                        Method dump skipped, instructions count: 298
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C19761612Dj.showTencentBindPage(android.content.Context, java.util.Map, com.bytedance.android.gamecp.host_api.service.IGameBindPanelActionListener):void");
                }
            };
        }
        IHostGameBindService iHostGameBindService = this.mHostGameBindService;
        Intrinsics.checkNotNull(iHostGameBindService);
        return iHostGameBindService;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostService
    public IHostMonitorService getHostMonitorService() {
        if (this.mHostMonitorService == null) {
            this.mHostMonitorService = new IHostMonitorService() { // from class: X.0jVb
                public final HashMap<String, C1287700jVN> a = new HashMap<>();
                public long b;

                @Override // com.bytedance.android.gamecp.host_api.service.IHostMonitorService
                public final void LJJLIIIJLJLI() {
                    ApmAgent.stopScene("gamecp_game_detail_page");
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostMonitorService
                public final void LLIIIZ() {
                    ApmAgent.startScene("gamecp_game_detail_page");
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostMonitorService
                public final void clear() {
                    this.a.clear();
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostMonitorService
                public final void LJJIJLIJ() {
                    try {
                        Npth.removeTag("gamecp_game_detail_page");
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.hos15", "stonpmo", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostMonitorService
                public final void LJJLJLI() {
                    try {
                        Npth.addTag("gamecp_game_detail_page", "");
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.hos15", "stnpmo", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostMonitorService
                public final void LLIIIILZ(String scene) {
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    C1287700jVN c1287700jVN = this.a.get(scene);
                    if (c1287700jVN != null) {
                        c1287700jVN.LJFF();
                    }
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostMonitorService
                public final void LLD(String str, JSONObject jSONObject) throws JSONException {
                    ApmAgent.monitorStatusAndEvent(str, 1, null, null, jSONObject);
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostMonitorService
                public final void updatePowerReportExtra(String str, String str2) {
                    if (str != null && str2 != null) {
                        Iterator it = ((ArrayList) C1288260jWH.LIZ).iterator();
                        while (it.hasNext()) {
                            ((InterfaceC1287850jVc) it.next()).LIZJ(str, str2);
                        }
                    }
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostMonitorService
                public final void LLIIJLIL(Window window, String scene) {
                    C1287700jVN c1287700jVN;
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    if (this.a.get(scene) == null) {
                        this.a.put(scene, new C1287700jVN(scene, true, null));
                    }
                    if (window != null && (c1287700jVN = this.a.get(scene)) != null) {
                        c1287700jVN.LIZLLL(window);
                    }
                    C1287700jVN c1287700jVN2 = this.a.get(scene);
                    if (c1287700jVN2 != null) {
                        c1287700jVN2.LJ();
                    }
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostMonitorService
                public final void startMonitorFluency(String str, Map<String, Object> map) {
                    if (str == null) {
                        return;
                    }
                    FpsMonitor fpsMonitorCreate = FpsMonitorFactory.Companion.create(str);
                    if (map != null) {
                        for (Map.Entry<String, Object> entry : map.entrySet()) {
                            fpsMonitorCreate.LIZ(entry.getValue(), entry.getKey());
                        }
                    }
                    fpsMonitorCreate.start();
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostMonitorService
                public final void stopMonitorFluency(String str, Map<String, Object> map) {
                    if (str == null) {
                        return;
                    }
                    FpsMonitor fpsMonitorCreate = FpsMonitorFactory.Companion.create(str);
                    if (map != null) {
                        for (Map.Entry<String, Object> entry : map.entrySet()) {
                            fpsMonitorCreate.LIZ(entry.getValue(), entry.getKey());
                        }
                    }
                    fpsMonitorCreate.stop();
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostMonitorService
                public final void LJJJJI(String logType, String message, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(logType, "logType");
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    Intrinsics.checkNotNullParameter(message, "message");
                    if (System.currentTimeMillis() - this.b < 500) {
                        return;
                    }
                    this.b = System.currentTimeMillis();
                    Ensure.ensureNotReachHereWithLogType(logType, throwable, message);
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostMonitorService
                public final void monitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
                    ApmAgent.monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
                }
            };
        }
        IHostMonitorService iHostMonitorService = this.mHostMonitorService;
        Intrinsics.checkNotNull(iHostMonitorService);
        return iHostMonitorService;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostService
    public C12CM getHostNetwork() {
        if (this.mHostNetwork == null) {
            this.mHostNetwork = new C12CM() { // from class: X.12Jj
                public static final /* synthetic */ int b = 0;
                public final IGamecpApi a;

                @Override // X.C12CM
                public final String getHostDomain() {
                    LiveOuterService.LLLLLLIL().LLL().getClass();
                    String liveDomain = Live.getLiveDomain();
                    Intrinsics.checkNotNullExpressionValue(liveDomain, "getLiveDomain(...)");
                    return liveDomain;
                }

                {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("https://");
                    LiveHostOuterService.LJ().LIZIZ();
                    sb.append("aweme.snssdk.com");
                    this.a = (IGamecpApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(StringBuilderCache.release(sb)).create(IGamecpApi.class);
                }

                public static Map LJI(List list) {
                    HashMap map = new HashMap();
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            NameValuePair nameValuePair = (NameValuePair) it.next();
                            map.put(nameValuePair.getName(), nameValuePair.getValue());
                        }
                    }
                    return map;
                }

                @Override // X.C12CM
                public final InterfaceC19776912Jg<C19776412Jb> get(String url, List<NameValuePair> list) {
                    Call<TypedInput> call;
                    Intrinsics.checkNotNullParameter(url, "url");
                    Map<String, String> mapLJI = LJI(list);
                    IGamecpApi iGamecpApi = this.a;
                    if (iGamecpApi != null) {
                        call = iGamecpApi.get(url, mapLJI);
                    } else {
                        call = null;
                    }
                    return new C19776312Ja(call, false);
                }

                @Override // X.C12CM
                public final InterfaceC19776912Jg<C19776412Jb> post(String url, List<NameValuePair> list, String str, byte[] bArr) {
                    Call<TypedInput> callPost;
                    Intrinsics.checkNotNullParameter(url, "url");
                    Map<String, String> mapLJI = LJI(list);
                    IGamecpApi iGamecpApi = this.a;
                    if (iGamecpApi != null) {
                        callPost = iGamecpApi.post(url, new TypedByteArray(str, bArr, new String[0]), mapLJI);
                    } else {
                        callPost = null;
                    }
                    return new C19776312Ja(callPost, false);
                }

                @Override // X.C12CM
                public final InterfaceC19776912Jg<C19776412Jb> uploadFile(int i, String url, List<NameValuePair> list, final String str, final byte[] bArr, final long j, final String str2) {
                    Call<TypedInput> callPostMultiPart;
                    Intrinsics.checkNotNullParameter(url, "url");
                    Map<String, String> mapLJI = LJI(list);
                    IGamecpApi iGamecpApi = this.a;
                    if (iGamecpApi != null) {
                        callPostMultiPart = iGamecpApi.postMultiPart(i, url, mapLJI, new TypedOutput() { // from class: X.12Jk
                            @Override // com.bytedance.retrofit2.mime.TypedOutput
                            public final String fileName() {
                                return null;
                            }

                            @Override // com.bytedance.retrofit2.mime.TypedOutput
                            public final long length() {
                                return j;
                            }

                            @Override // com.bytedance.retrofit2.mime.TypedOutput
                            public final String md5Stub() {
                                String str3 = str2;
                                Intrinsics.checkNotNull(str3);
                                return str3;
                            }

                            @Override // com.bytedance.retrofit2.mime.TypedOutput, com.bytedance.retrofit2.mime.TypedInput
                            public final String mimeType() {
                                String str3 = str;
                                Intrinsics.checkNotNull(str3);
                                return str3;
                            }

                            @Override // com.bytedance.retrofit2.mime.TypedOutput
                            public final void writeTo(OutputStream out) throws IOException {
                                Intrinsics.checkNotNullParameter(out, "out");
                                out.write(bArr);
                            }
                        });
                    } else {
                        callPostMultiPart = null;
                    }
                    return new C19776312Ja(callPostMultiPart, false);
                }
            };
        }
        C12CM c12cm = this.mHostNetwork;
        Intrinsics.checkNotNull(c12cm);
        return c12cm;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostService
    public InterfaceC1682940tmr getHostPlayCardService() {
        if (this.mHostPlayCardService == null) {
            this.mHostPlayCardService = new InterfaceC1682940tmr() { // from class: X.0tZo
                @Override // X.InterfaceC1682940tmr
                public final InterfaceC1674890tZs LIZ() {
                    return new C1674820tZl();
                }
            };
        }
        InterfaceC1682940tmr interfaceC1682940tmr = this.mHostPlayCardService;
        if (interfaceC1682940tmr == null) {
            return new InterfaceC1682940tmr() { // from class: X.0tZo
                @Override // X.InterfaceC1682940tmr
                public final InterfaceC1674890tZs LIZ() {
                    return new C1674820tZl();
                }
            };
        }
        return interfaceC1682940tmr;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostService
    public InterfaceC19530911Mq getHostRouteOutCertDataService() {
        if (this.mIHostRouteOutCertDataService == null) {
            this.mIHostRouteOutCertDataService = new InterfaceC19530911Mq() { // from class: X.11dM
                @Override // X.InterfaceC19530911Mq
                public final String LJIIJ(String str) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getGameDetailCertId location: ");
                    sb.append(str);
                    GameCPLogger.LIZJ("RouteOutCertDataHelper", StringBuilderCache.release(sb));
                    return "1026220034";
                }

                @Override // X.InterfaceC19530911Mq
                public final Map LJJJI(View view) {
                    ITrackService iTrackServiceLLLILZ;
                    Map<String, String> mapLJJJJZI;
                    Unit unit;
                    Set<String> setKeySet;
                    String str;
                    ITrackService iTrackServiceLLLILZ2;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("jump_reason", "open_privacy");
                    Unit unit2 = null;
                    try {
                        IGameCPService iGameCPServiceLIZ = C19543011Rh.LIZ();
                        if (iGameCPServiceLIZ != null && (iTrackServiceLLLILZ2 = iGameCPServiceLIZ.LLLILZ()) != null) {
                            mapLJJJJZI = iTrackServiceLLLILZ2.LJJJJZI(null, null);
                        } else {
                            mapLJJJJZI = null;
                        }
                        if (mapLJJJJZI != null && (setKeySet = mapLJJJJZI.keySet()) != null) {
                            for (String str2 : setKeySet) {
                                if (C19586411dL.LIZ(str2) && (str = mapLJJJJZI.get(str2)) != null) {
                                    linkedHashMap.put(str2, str);
                                }
                            }
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        Result.m1866constructorimpl(unit);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.ut.GameCPRouteOutCertDataHelper", "crp", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    if (view != null) {
                        try {
                            HashMap<String, Object> map = new HashMap<>();
                            IGameCPService iGameCPServiceLIZ2 = C19543011Rh.LIZ();
                            if (iGameCPServiceLIZ2 != null && (iTrackServiceLLLILZ = iGameCPServiceLIZ2.LLLILZ()) != null) {
                                iTrackServiceLLLILZ.LJJIZ(view, map, MapsKt__MapsKt.emptyMap(), false);
                            }
                            JSONObject jSONObject = new JSONObject(map);
                            Iterator<String> itKeys = jSONObject.keys();
                            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                Intrinsics.checkNotNull(next);
                                if (C19586411dL.LIZ(next)) {
                                    linkedHashMap.put(next, jSONObject.optString(next));
                                }
                            }
                            unit2 = Unit.INSTANCE;
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.a.gam3.se.ut.GameCPRouteOutCertDataHelper", "crp", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th2));
                            return linkedHashMap;
                        }
                    }
                    Result.m1866constructorimpl(unit2);
                    return linkedHashMap;
                }

                @Override // X.InterfaceC19530911Mq
                public final void LJIJ(Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
                    C19586411dL.LIZIZ(map, map2);
                }

                @Override // X.InterfaceC19530911Mq
                public final Map<String, Object> LJIILIIL(String str, String jumpReason) {
                    Intrinsics.checkNotNullParameter(jumpReason, "jumpReason");
                    Map<String, Object> mapLJIJI = LJIJI(str, jumpReason);
                    try {
                        String strOptString = new JSONObject(str).optString("dygame_info");
                        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(strOptString)) {
                            mapLJIJI.putAll(LJIJI(strOptString, jumpReason));
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                        return mapLJIJI;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.HostRouteOutCertDataServiceImpl", "createReportParamsFromExtra", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                        return mapLJIJI;
                    }
                }

                @Override // X.InterfaceC19530911Mq
                public final Map<String, Object> LJIJI(String str, String jumpReason) {
                    Unit unit;
                    Intrinsics.checkNotNullParameter(jumpReason, "jumpReason");
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (str != null) {
                        try {
                            JSONObject jSONObject = new JSONObject(str);
                            Iterator<String> itKeys = jSONObject.keys();
                            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                            while (itKeys.hasNext()) {
                                String key = itKeys.next();
                                Intrinsics.checkNotNull(key);
                                Intrinsics.checkNotNullParameter(key, "key");
                                if (C19586411dL.LIZ(key)) {
                                    linkedHashMap.put(key, jSONObject.optString(key));
                                }
                            }
                            unit = Unit.INSTANCE;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.HostRouteOutCertDataServiceImpl", "crp", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    } else {
                        unit = null;
                    }
                    Result.m1866constructorimpl(unit);
                    linkedHashMap.put("jump_reason", jumpReason);
                    return linkedHashMap;
                }
            };
        }
        InterfaceC19530911Mq interfaceC19530911Mq = this.mIHostRouteOutCertDataService;
        if (interfaceC19530911Mq == null) {
            return new InterfaceC19530911Mq() { // from class: X.11dM
                @Override // X.InterfaceC19530911Mq
                public final String LJIIJ(String str) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getGameDetailCertId location: ");
                    sb.append(str);
                    GameCPLogger.LIZJ("RouteOutCertDataHelper", StringBuilderCache.release(sb));
                    return "1026220034";
                }

                @Override // X.InterfaceC19530911Mq
                public final Map LJJJI(View view) {
                    ITrackService iTrackServiceLLLILZ;
                    Map<String, String> mapLJJJJZI;
                    Unit unit;
                    Set<String> setKeySet;
                    String str;
                    ITrackService iTrackServiceLLLILZ2;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("jump_reason", "open_privacy");
                    Unit unit2 = null;
                    try {
                        IGameCPService iGameCPServiceLIZ = C19543011Rh.LIZ();
                        if (iGameCPServiceLIZ != null && (iTrackServiceLLLILZ2 = iGameCPServiceLIZ.LLLILZ()) != null) {
                            mapLJJJJZI = iTrackServiceLLLILZ2.LJJJJZI(null, null);
                        } else {
                            mapLJJJJZI = null;
                        }
                        if (mapLJJJJZI != null && (setKeySet = mapLJJJJZI.keySet()) != null) {
                            for (String str2 : setKeySet) {
                                if (C19586411dL.LIZ(str2) && (str = mapLJJJJZI.get(str2)) != null) {
                                    linkedHashMap.put(str2, str);
                                }
                            }
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        Result.m1866constructorimpl(unit);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.ut.GameCPRouteOutCertDataHelper", "crp", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    if (view != null) {
                        try {
                            HashMap<String, Object> map = new HashMap<>();
                            IGameCPService iGameCPServiceLIZ2 = C19543011Rh.LIZ();
                            if (iGameCPServiceLIZ2 != null && (iTrackServiceLLLILZ = iGameCPServiceLIZ2.LLLILZ()) != null) {
                                iTrackServiceLLLILZ.LJJIZ(view, map, MapsKt__MapsKt.emptyMap(), false);
                            }
                            JSONObject jSONObject = new JSONObject(map);
                            Iterator<String> itKeys = jSONObject.keys();
                            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                Intrinsics.checkNotNull(next);
                                if (C19586411dL.LIZ(next)) {
                                    linkedHashMap.put(next, jSONObject.optString(next));
                                }
                            }
                            unit2 = Unit.INSTANCE;
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.a.gam3.se.ut.GameCPRouteOutCertDataHelper", "crp", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th2));
                            return linkedHashMap;
                        }
                    }
                    Result.m1866constructorimpl(unit2);
                    return linkedHashMap;
                }

                @Override // X.InterfaceC19530911Mq
                public final void LJIJ(Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
                    C19586411dL.LIZIZ(map, map2);
                }

                @Override // X.InterfaceC19530911Mq
                public final Map<String, Object> LJIILIIL(String str, String jumpReason) {
                    Intrinsics.checkNotNullParameter(jumpReason, "jumpReason");
                    Map<String, Object> mapLJIJI = LJIJI(str, jumpReason);
                    try {
                        String strOptString = new JSONObject(str).optString("dygame_info");
                        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(strOptString)) {
                            mapLJIJI.putAll(LJIJI(strOptString, jumpReason));
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                        return mapLJIJI;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.HostRouteOutCertDataServiceImpl", "createReportParamsFromExtra", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                        return mapLJIJI;
                    }
                }

                @Override // X.InterfaceC19530911Mq
                public final Map<String, Object> LJIJI(String str, String jumpReason) {
                    Unit unit;
                    Intrinsics.checkNotNullParameter(jumpReason, "jumpReason");
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (str != null) {
                        try {
                            JSONObject jSONObject = new JSONObject(str);
                            Iterator<String> itKeys = jSONObject.keys();
                            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                            while (itKeys.hasNext()) {
                                String key = itKeys.next();
                                Intrinsics.checkNotNull(key);
                                Intrinsics.checkNotNullParameter(key, "key");
                                if (C19586411dL.LIZ(key)) {
                                    linkedHashMap.put(key, jSONObject.optString(key));
                                }
                            }
                            unit = Unit.INSTANCE;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.HostRouteOutCertDataServiceImpl", "crp", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    } else {
                        unit = null;
                    }
                    Result.m1866constructorimpl(unit);
                    linkedHashMap.put("jump_reason", jumpReason);
                    return linkedHashMap;
                }
            };
        }
        return interfaceC19530911Mq;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostService
    public InterfaceC19541511Qs getHostSettingService() {
        if (this.mHostSettingService == null) {
            this.mHostSettingService = new InterfaceC19541511Qs() { // from class: X.11mn
                @Override // X.InterfaceC19541511Qs
                public final boolean LJJIIJ() {
                    C19645211mp c19645211mp = C19644211mf.LIZ;
                    return C19644211mf.LIZ.LIZ();
                }
            };
        }
        InterfaceC19541511Qs interfaceC19541511Qs = this.mHostSettingService;
        Intrinsics.checkNotNull(interfaceC19541511Qs);
        return interfaceC19541511Qs;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostService
    public IHostStateService getHostStateService() {
        if (this.mHostStateService == null) {
            this.mHostStateService = new HostStateServiceImpl();
        }
        IHostStateService iHostStateService = this.mHostStateService;
        Intrinsics.checkNotNull(iHostStateService);
        return iHostStateService;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostService
    public InterfaceC19609611h5 getHostVerifyService() {
        if (this.mHostVerify == null) {
            this.mHostVerify = new InterfaceC19609611h5() { // from class: X.18Mw
                @Override // X.InterfaceC19609611h5
                public final void LLIIIJ(Activity activity, String str, final InterfaceC21315318My interfaceC21315318My) {
                    if (activity != null && str != null) {
                        SecApiImpl.LIZ().popCaptchaV2(activity, str, new C825810WKy() { // from class: X.18Mx
                            @Override // X.C825810WKy
                            public final void onResult(boolean z, int i) {
                                super.onResult(z, i);
                                if (z) {
                                    InterfaceC21315318My interfaceC21315318My2 = interfaceC21315318My;
                                    if (interfaceC21315318My2 != null) {
                                        interfaceC21315318My2.onSuccess();
                                        return;
                                    }
                                    return;
                                }
                                InterfaceC21315318My interfaceC21315318My3 = interfaceC21315318My;
                                if (interfaceC21315318My3 == null) {
                                    return;
                                }
                                interfaceC21315318My3.onFailure(i);
                            }
                        });
                    }
                }
            };
        }
        InterfaceC19609611h5 interfaceC19609611h5 = this.mHostVerify;
        Intrinsics.checkNotNull(interfaceC19609611h5);
        return interfaceC19609611h5;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostService
    public IHostVideoPlayerService getHostVideoPlayerService() {
        if (this.mHostVideoPlayerService == null) {
            this.mHostVideoPlayerService = new IHostVideoPlayerService() { // from class: X.0twZ
                @Override // com.bytedance.android.gamecp.host_api.service.IHostVideoPlayerService
                public final boolean LJZL(Object obj) {
                    VideoItemParams videoItemParams;
                    InterfaceC1659530tB6 interfaceC1659530tB6;
                    FeedPlayerContext feedPlayerContext;
                    if ((obj instanceof VideoItemParams) && (interfaceC1659530tB6 = (videoItemParams = (VideoItemParams) obj).mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                        return feedPlayerContext.LJIJJLI(videoItemParams.getAweme());
                    }
                    return ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying();
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostVideoPlayerService
                public final void pauseVideoPlaying(Object obj) {
                    VideoItemParams videoItemParams;
                    InterfaceC1659530tB6 interfaceC1659530tB6;
                    FeedPlayerContext feedPlayerContext;
                    Activity topActivity = HostProxy.getHostService().getHostAppService().getTopActivity();
                    if (topActivity != null && (topActivity instanceof FragmentActivity)) {
                        InterceptVideoPlayImpl.LIZJ().LIZIZ(true, "", "GameCPGameDetailDialog", (FragmentActivity) topActivity, false, true, null);
                        return;
                    }
                    if ((obj instanceof VideoItemParams) && (interfaceC1659530tB6 = (videoItemParams = (VideoItemParams) obj).mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                        if (feedPlayerContext.LJIJJLI(videoItemParams.getAweme())) {
                            feedPlayerContext.LJJIJIL(videoItemParams.getAweme(), true);
                        }
                    } else {
                        ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
                        ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJFF();
                    }
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostVideoPlayerService
                public final void recoverVideoPlay(Object obj) {
                    VideoItemParams videoItemParams;
                    InterfaceC1659530tB6 interfaceC1659530tB6;
                    FeedPlayerContext feedPlayerContext;
                    Activity topActivity = HostProxy.getHostService().getHostAppService().getTopActivity();
                    if (topActivity != null && (topActivity instanceof FragmentActivity)) {
                        InterceptVideoPlayImpl.LIZJ().LIZIZ(false, "", "GameCPGameDetailDialog", (FragmentActivity) topActivity, false, false, null);
                        return;
                    }
                    if ((obj instanceof VideoItemParams) && (interfaceC1659530tB6 = (videoItemParams = (VideoItemParams) obj).mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                        if (feedPlayerContext.LJIJI(videoItemParams.getAweme())) {
                            feedPlayerContext.LJJIL(videoItemParams.getAweme());
                        }
                    } else {
                        ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
                        ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJLJLJ();
                    }
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostVideoPlayerService
                public final void onGameDetailDialogStateChange(Context context, boolean z) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    DialogShowingManager.Companion.getInstance(context).setGameCPGameDetailDialogShowing(z);
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostVideoPlayerService
                public final void LJLL(int i, long j, Object obj) {
                    FeedPlayerContext feedPlayerContext;
                    if (obj instanceof VideoItemParams) {
                        VideoItemParams videoItemParams = (VideoItemParams) obj;
                        InterfaceC1659530tB6 interfaceC1659530tB6 = videoItemParams.mFeedContext;
                        if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null && feedPlayerContext.LJIIIIZZ() > 0) {
                            feedPlayerContext.seek(videoItemParams.getAweme(), (j * 100.0f) / feedPlayerContext.LJIIIIZZ());
                        }
                        Aweme aweme = videoItemParams.getAweme();
                        if (aweme != null && C1671410tUG.LIZLLL(aweme)) {
                            EventBusWrapper.post(new C1656760t6d(videoItemParams.getEventType(), videoItemParams.getAweme().getAid(), i));
                        }
                    }
                }
            };
        }
        IHostVideoPlayerService iHostVideoPlayerService = this.mHostVideoPlayerService;
        Intrinsics.checkNotNull(iHostVideoPlayerService);
        return iHostVideoPlayerService;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostService
    public IHostLiveService getLiveService() {
        if (this.mHostLiveService == null) {
            this.mHostLiveService = new HostLiveServiceImpl();
        }
        IHostLiveService iHostLiveService = this.mHostLiveService;
        Intrinsics.checkNotNull(iHostLiveService);
        return iHostLiveService;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostService
    public IHostLogService getLogService() {
        if (this.mHostLogService == null) {
            this.mHostLogService = new IHostLogService() { // from class: X.12Iy
                @Override // com.bytedance.android.gamecp.host_api.service.IHostLogService
                public final void LJJL() {
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostLogService
                public final void LLFFF() {
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostLogService
                public final Map<String, Object> getAdLogExtra() {
                    ILive live;
                    IGamecpDependService iGamecpDependServiceGamecpDependService;
                    ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                    if (iLiveOuterServiceLLLLLLIL != null && (live = iLiveOuterServiceLLLLLLIL.getLive()) != null && (iGamecpDependServiceGamecpDependService = live.gamecpDependService()) != null) {
                        return iGamecpDependServiceGamecpDependService.getAdLogExtra();
                    }
                    return null;
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostLogService
                public final void LJLLJ(String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    C1EWE.LIZIZ(6, "GameCpTargetUtils", msg);
                }

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
                java.lang.NullPointerException
                 */
                @Override // com.bytedance.android.gamecp.host_api.service.IHostLogService
                public final Map<String, String> LJLI(String str) {
                    ILiveLogFilter filter;
                    ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                    HashMap map = null;
                    if (iLiveOuterServiceLLLLLLIL != null && iLiveOuterServiceLLLLLLIL.LLJJJ() != null) {
                        Lazy lazy = ServiceCache.LIZ;
                        ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService();
                        if (str != null && str.length() != 0 && liveService != null && liveService.liveLogger() != null) {
                            if (liveService.liveLogger() != null) {
                                map = new HashMap();
                                switch (str.hashCode()) {
                                    case -1310213515:
                                        if (str.equals("LiveAdLog")) {
                                            filter = C2359291HGy.LIZLLL().getFilter(LiveAdLog.class);
                                            break;
                                        }
                                        break;
                                    case -831166662:
                                        if (str.equals("PageSourceLog")) {
                                            filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                                            break;
                                        }
                                        break;
                                    case 2553083:
                                        if (str.equals("Room")) {
                                            filter = C2359291HGy.LIZLLL().getFilter(Room.class);
                                            break;
                                        }
                                        break;
                                    case 2041293031:
                                        if (str.equals("LiveDrawerLog")) {
                                            filter = C2359291HGy.LIZLLL().getFilter(LiveDrawerLog.class);
                                            break;
                                        }
                                        break;
                                }
                                if (filter != null) {
                                    filter.filter(map);
                                    return map;
                                }
                            } else {
                                return new HashMap();
                            }
                        } else {
                            return new HashMap();
                        }
                    }
                    return map;
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostLogService
                public final void logV3NoPrefix(String str, Map<String, String> map) {
                    ILive live;
                    IGamecpDependService iGamecpDependServiceGamecpDependService;
                    ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                    if (iLiveOuterServiceLLLLLLIL != null && (live = iLiveOuterServiceLLLLLLIL.getLive()) != null && (iGamecpDependServiceGamecpDependService = live.gamecpDependService()) != null) {
                        iGamecpDependServiceGamecpDependService.logV3NoPrefix(str, map);
                    }
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostLogService
                public final void logV3(String str, Map<String, String> map) {
                    try {
                        C1EWE.LIZIZ(4, str, String.valueOf(map));
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.hos30", "lv3", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(str, map, "com.bytedance.android.gamecp_business_impl.service.HostLogServiceImpl", "com.bytedance.android.gamecp_business_impl.service.HostLogServiceImpl", "logV3", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostLogService
                public final void dataMapping(String str, String str2, Map<String, String> map) {
                    ILive live;
                    IGamecpDependService iGamecpDependServiceGamecpDependService;
                    ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                    if (iLiveOuterServiceLLLLLLIL != null && (live = iLiveOuterServiceLLLLLLIL.getLive()) != null && (iGamecpDependServiceGamecpDependService = live.gamecpDependService()) != null) {
                        iGamecpDependServiceGamecpDependService.dataMapping(str, str2, map);
                    }
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostLogService
                public final void sendLiveAdLog(String label, String refer, Long l, JSONObject adExtraData, boolean z) {
                    ILive live;
                    IGamecpDependService iGamecpDependServiceGamecpDependService;
                    Intrinsics.checkNotNullParameter(label, "label");
                    Intrinsics.checkNotNullParameter(refer, "refer");
                    Intrinsics.checkNotNullParameter(adExtraData, "adExtraData");
                    ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                    if (iLiveOuterServiceLLLLLLIL != null && (live = iLiveOuterServiceLLLLLLIL.getLive()) != null && (iGamecpDependServiceGamecpDependService = live.gamecpDependService()) != null) {
                        iGamecpDependServiceGamecpDependService.sendLiveAdLog(label, refer, l, adExtraData, z);
                    }
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostLogService
                public final void LJJLIIIJJI(String label, String str, String str2, String str3, String logExtra, Map adExtraData) {
                    String str4 = str3;
                    Intrinsics.checkNotNullParameter(label, "label");
                    Intrinsics.checkNotNullParameter(logExtra, "logExtra");
                    Intrinsics.checkNotNullParameter(adExtraData, "adExtraData");
                    String curUserId = AccountProxyService.userService().getCurUserId();
                    IAdLogService iAdLogServiceLJI = AdLogService.LJI();
                    if (str4 == null) {
                        str4 = "";
                    }
                    C19818112Zc c19818112ZcLIZ = iAdLogServiceLJI.LIZ("anchor", label, str4, logExtra, str, null);
                    c19818112ZcLIZ.LIZLLL("anchor_page", "refer");
                    c19818112ZcLIZ.LIZLLL(curUserId, "user_id");
                    c19818112ZcLIZ.LIZLLL(str2, "value");
                    c19818112ZcLIZ.LIZ(adExtraData);
                    c19818112ZcLIZ.LJIIIZ();
                }
            };
        }
        IHostLogService iHostLogService = this.mHostLogService;
        Intrinsics.checkNotNull(iHostLogService);
        return iHostLogService;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostService
    public InterfaceC19710511xM getStrategyService() {
        if (this.mStrategyService == null) {
            this.mStrategyService = new InterfaceC19710511xM() { // from class: X.11yX
                @Override // X.InterfaceC19710511xM
                public final IFeedPlayerController LIZ() {
                    return new C20233013zR();
                }

                @Override // X.InterfaceC19710511xM
                public final InterfaceC19710611xN LIZIZ() {
                    return new LiveCardImpl();
                }

                @Override // X.InterfaceC19710511xM
                public final IAwemeCard LJFF() {
                    return new AwemeCardImpl();
                }

                @Override // X.InterfaceC19710511xM
                public final void setStrategyPhotoConfig() {
                    PhotosService.LIZIZ.LJJJLZIJ();
                }

                @Override // X.InterfaceC19710511xM
                public final InterfaceC19711611xX LIZLLL(Room room) {
                    Intrinsics.checkNotNullParameter(room, "room");
                    return new C266140AOj(room);
                }

                @Override // X.InterfaceC19710511xM
                public final InterfaceC19710211xJ LIZJ(String awemeJson) {
                    Aweme aweme;
                    Intrinsics.checkNotNullParameter(awemeJson, "awemeJson");
                    try {
                        aweme = (Aweme) GsonHelper.get().fromJson(awemeJson, Aweme.class);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.str.mo.AwemeModelImpl", "<i", "java/lang/Exception", ProfileManager.VERSION);
                        ALogger.i("AwemeModelImpl", e.getMessage());
                        aweme = null;
                    }
                    return new C405370FoC(aweme);
                }

                @Override // X.InterfaceC19710511xM
                public final InterfaceC19710211xJ LJ(String roomId, String roomJson) {
                    Intrinsics.checkNotNullParameter(roomId, "roomId");
                    Intrinsics.checkNotNullParameter(roomJson, "roomJson");
                    Aweme aweme = new Aweme();
                    aweme.setAwemeType(101);
                    try {
                        aweme.setNewLiveRoomDataStr(roomJson);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.hos32", "gawmodfro", "java/lang/Exception", ProfileManager.VERSION);
                        String message = e.getMessage();
                        if (message != null) {
                            GameCPLogger.LIZIZ("HostStrategyServiceImpl", message);
                        }
                    }
                    aweme.setAid(roomId);
                    return new C405370FoC(aweme);
                }
            };
        }
        InterfaceC19710511xM interfaceC19710511xM = this.mStrategyService;
        Intrinsics.checkNotNull(interfaceC19710511xM);
        return interfaceC19710511xM;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostService
    public IHostUserService getUserService() {
        if (this.mHostUserService == null) {
            this.mHostUserService = new C19774812Il();
        }
        IHostUserService iHostUserService = this.mHostUserService;
        Intrinsics.checkNotNull(iHostUserService);
        return iHostUserService;
    }
}
