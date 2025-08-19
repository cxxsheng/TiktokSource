package com.bytedance.android.gamecp.host_api;

import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.gamecp.host_api.business.IHostBusiness;
import com.bytedance.android.gamecp.host_api.business.auth.IOpenAuthListener;
import com.bytedance.android.gamecp.host_api.cloudgame.IFeatureService;
import com.bytedance.android.gamecp.host_api.cloudgame.IHostCloudGameService;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.android.gamecp.host_api.model.PushInfo;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.android.gamecp.host_api.model.abtest.ClientABTestKey;
import com.bytedance.android.gamecp.host_api.model.network.NameValuePair;
import com.bytedance.android.gamecp.host_api.model.user.FollowPair;
import com.bytedance.android.gamecp.host_api.model.user.FollowParams;
import com.bytedance.android.gamecp.host_api.model.user.IUser;
import com.bytedance.android.gamecp.host_api.model.user.User;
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
import com.bytedance.android.gamecp.host_api.service.ILiveCloudGameTraceMonitor;
import com.bytedance.android.gamecp.host_api.service.ILiveGameTraceMonitor;
import com.bytedance.android.gamecp.host_api.service.aircompress.AirCompressModel;
import com.bytedance.android.gamecp.host_api.service.aircompress.IACPluginListener;
import com.bytedance.android.gamecp.host_api.service.aircompress.IAirCompressLogger;
import com.bytedance.android.gamecp.host_api.service.aircompress.IHostAirCompressService;
import com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewService;
import com.bytedance.android.gamecp.host_api.service.depend.ILiveImService;
import com.bytedance.android.gamecp.host_api.service.depend.ILiveMonitorService;
import com.bytedance.android.gamecp.host_api.service.depend.ILiveMultiLinkService;
import com.bytedance.android.gamecp.host_api.service.depend.ILiveRoomLandScapeService;
import com.bytedance.android.gamecp.host_api.service.depend.IPluginInstallCallback;
import com.bytedance.android.gamecp.host_api.service.hybrid.GamecpSubscriberJsEvent;
import com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService;
import com.bytedance.android.gamecp.host_api.strategy.IFeedPlayerController;
import com.bytedance.android.gamecp.host_api.strategy.card.IAwemeCard;
import com.bytedance.android.gamecp.host_api.user.UserChangedCallback;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.JavaCalls;
import com.bytedance.gamecp.cloudgame_impl.helper.CGMapJumpEditorTool$jumpAlbumAndEdit$1;
import com.bytedance.gamecp.cloudgame_impl.helper.CGMapJumpEditorTool$jumpToEditorPageWithRetry$2;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class HostProxy {
    public static final HostProxy LIZ = new HostProxy();
    public static volatile IHostService LIZIZ;

    @JvmStatic
    public static final IHostService getHostService() {
        if (LIZIZ != null) {
            IHostService iHostService = LIZIZ;
            Intrinsics.checkNotNull(iHostService);
            return iHostService;
        }
        synchronized (LIZ) {
            if (LIZIZ != null) {
                IHostService iHostService2 = LIZIZ;
                Intrinsics.checkNotNull(iHostService2);
                return iHostService2;
            }
            try {
                LIZIZ = (IHostService) JavaCalls.newEmptyInstance(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.gamecp_business_impl.service.HostServiceImpl"));
                if (LIZIZ != null) {
                    IHostService iHostService3 = LIZIZ;
                    Intrinsics.checkNotNull(iHostService3);
                    return iHostService3;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.hos11.hos26", "ghosser", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            return new IHostService() { // from class: X.11hO
                @Override // com.bytedance.android.gamecp.host_api.service.IHostService
                public final ILiveActionHandleService getActionHandleService() {
                    return new ILiveActionHandleService() { // from class: X.11hQ
                        @Override // com.bytedance.android.gamecp.host_api.service.ILiveActionHandleService
                        public final boolean handle(Context context, Uri uri) {
                            return false;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.ILiveActionHandleService
                        public final boolean handle(Context context, String str) {
                            return false;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.ILiveActionHandleService
                        public final boolean handleWithCallback(Context context, Uri uri, DialogInterface.OnDismissListener onDismissListener) {
                            return false;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.ILiveActionHandleService
                        public final void openExternalBrowser(Context context, String url, String gameId) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(url, "url");
                            Intrinsics.checkNotNullParameter(gameId, "gameId");
                        }
                    };
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostService
                public final InterfaceC19606911ge getAiService() {
                    return new InterfaceC19606911ge() { // from class: X.11gk
                        @Override // X.InterfaceC19606911ge
                        public final void LJJIL(JSONObject params, C912670ZkU callback) {
                            Intrinsics.checkNotNullParameter(params, "params");
                            Intrinsics.checkNotNullParameter(callback, "callback");
                        }

                        @Override // X.InterfaceC19606911ge
                        public final void LJL(JSONObject params, C120I callback) {
                            Intrinsics.checkNotNullParameter(params, "params");
                            Intrinsics.checkNotNullParameter(callback, "callback");
                        }

                        @Override // X.InterfaceC19606911ge
                        public final void stopGameDetailPreloadPredict() {
                        }

                        @Override // X.InterfaceC19606911ge
                        public final void stopGamePredict() {
                        }
                    };
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostService
                public final IBrowserService getBrowserService() {
                    return new IBrowserService() { // from class: X.0nBi
                        @Override // com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService
                        public final Object LJJII(BaseStatelessMethod methodInstance, ContextProviderFactory contextProviderFactory, String methodName) {
                            Intrinsics.checkNotNullParameter(methodName, "methodName");
                            Intrinsics.checkNotNullParameter(methodInstance, "methodInstance");
                            Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                            return null;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService
                        public final void LJJIJ(Context context, Uri schema) {
                            Intrinsics.checkNotNullParameter(schema, "schema");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService
                        public final void LJJLIIIJ(HybridCard hybridCard) {
                            Intrinsics.checkNotNullParameter(hybridCard, "hybridCard");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService
                        public final Object LJLIIL(View view) {
                            return null;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService
                        public final boolean LJLLL(HybridCard HybridCard) {
                            Intrinsics.checkNotNullParameter(HybridCard, "HybridCard");
                            return false;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService
                        public final Object LLIIZ(String methodName, BaseStatefulMethod methodInstance, ContextProviderFactory contextProviderFactory) {
                            Intrinsics.checkNotNullParameter(methodName, "methodName");
                            Intrinsics.checkNotNullParameter(methodInstance, "methodInstance");
                            Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                            return null;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService
                        public final void activateGeckoResource(Context context) {
                            Intrinsics.checkNotNullParameter(context, "context");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService
                        public final void closeWebDialog() {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService
                        public final HybridCard getHybridCard(Context context, Uri uri, CommonLifecycle commonLifecycle) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(uri, "uri");
                            return null;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService
                        public final void initAnnie() {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService
                        public final <T> void sendEventToAllJsBridges(String event, T t2) {
                            Intrinsics.checkNotNullParameter(event, "event");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService
                        public final HybridDialog showHybridDialog(Context context, Uri uri, CommonLifecycle commonLifecycle) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(uri, "uri");
                            return null;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService
                        public final List<Object> getBehaviorList() {
                            return new ArrayList();
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService
                        public final Long getGeckoLatestChannelVersion(String str) {
                            return 0L;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService
                        public final Observable<Unit> LJLJL(AbstractC1418470muI factory) {
                            Intrinsics.checkNotNullParameter(factory, "factory");
                            Observable<Unit> observableEmpty = Observable.empty();
                            Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
                            return observableEmpty;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService
                        public final Observable<GamecpSubscriberJsEvent> registerJsEventSubscriber(String eventName) {
                            Intrinsics.checkNotNullParameter(eventName, "eventName");
                            Observable<GamecpSubscriberJsEvent> observableEmpty = Observable.empty();
                            Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
                            return observableEmpty;
                        }
                    };
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostService
                public final IHostCloudGameService getCloudGameService() {
                    return new IHostCloudGameService() { // from class: X.12DL
                        @Override // com.bytedance.android.gamecp.host_api.cloudgame.IHostCloudGameService
                        public final IXPlayApiForLive LJJIII() {
                            return null;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.cloudgame.IHostCloudGameService
                        public final void LJJIIJZLJL(TokenCert bpeaCert, Function3 requestResultCallback) {
                            Intrinsics.checkNotNullParameter(bpeaCert, "bpeaCert");
                            Intrinsics.checkNotNullParameter(requestResultCallback, "requestResultCallback");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.cloudgame.IHostCloudGameService
                        public final void LJJJJJL() {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.cloudgame.IHostCloudGameService
                        public final void LJJJLIIL(FragmentActivity activity, String destPath, String destFileName, String sourceAbsolutePath, int i, Function4 function4) {
                            Intrinsics.checkNotNullParameter(activity, "activity");
                            Intrinsics.checkNotNullParameter(destPath, "destPath");
                            Intrinsics.checkNotNullParameter(destFileName, "destFileName");
                            Intrinsics.checkNotNullParameter(sourceAbsolutePath, "sourceAbsolutePath");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.cloudgame.IHostCloudGameService
                        public final void LJLLILLLL(FragmentActivity activity, TokenCert cert, Function2 permanentListener, Function3 permissionResultListener) {
                            Intrinsics.checkNotNullParameter(activity, "activity");
                            Intrinsics.checkNotNullParameter(cert, "cert");
                            Intrinsics.checkNotNullParameter(permanentListener, "permanentListener");
                            Intrinsics.checkNotNullParameter(permissionResultListener, "permissionResultListener");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.cloudgame.IHostCloudGameService
                        public final void LJZI(Context ctx, String clientKey, String scopes, Boolean bool, Function2<? super String, ? super String, Unit> onSuccess, Function2<? super Integer, ? super String, Unit> onError, Function2<? super Integer, ? super String, Unit> onCancel) {
                            Intrinsics.checkNotNullParameter(ctx, "ctx");
                            Intrinsics.checkNotNullParameter(clientKey, "clientKey");
                            Intrinsics.checkNotNullParameter(scopes, "scopes");
                            Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
                            Intrinsics.checkNotNullParameter(onError, "onError");
                            Intrinsics.checkNotNullParameter(onCancel, "onCancel");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.cloudgame.IHostCloudGameService
                        public final void LLFZ(Map data, CGMapJumpEditorTool$jumpAlbumAndEdit$1.AnonymousClass1 anonymousClass1) {
                            Intrinsics.checkNotNullParameter(data, "data");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.cloudgame.IHostCloudGameService
                        public final void LLIIL(FragmentActivity activity, C12CS adModel) {
                            Intrinsics.checkNotNullParameter(activity, "activity");
                            Intrinsics.checkNotNullParameter(adModel, "adModel");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.cloudgame.IHostCloudGameService
                        public final InterfaceC197469127s LLIILII() {
                            return null;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.cloudgame.IHostCloudGameService
                        public final void LLIL(Context context, Map data, CGMapJumpEditorTool$jumpToEditorPageWithRetry$2 cGMapJumpEditorTool$jumpToEditorPageWithRetry$2, Function1 startCallApi) {
                            Intrinsics.checkNotNullParameter(data, "data");
                            Intrinsics.checkNotNullParameter(startCallApi, "startCallApi");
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
                            return null;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.cloudgame.IHostCloudGameService
                        public final Class<?> getDeepLinkHandlerActivityClass() {
                            return null;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.cloudgame.IHostCloudGameService
                        public final boolean isTeenMode() {
                            return false;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.cloudgame.IHostCloudGameService
                        public final int openTxQQLogin(Context ctx, String miniId, String miniPath, String str) {
                            Intrinsics.checkNotNullParameter(ctx, "ctx");
                            Intrinsics.checkNotNullParameter(miniId, "miniId");
                            Intrinsics.checkNotNullParameter(miniPath, "miniPath");
                            return -1;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.cloudgame.IHostCloudGameService
                        public final int openTxWechatLogin(Context ctx, String miniId, String miniPath, int i) {
                            Intrinsics.checkNotNullParameter(ctx, "ctx");
                            Intrinsics.checkNotNullParameter(miniId, "miniId");
                            Intrinsics.checkNotNullParameter(miniPath, "miniPath");
                            return -1;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.cloudgame.IHostCloudGameService
                        public final void queuePush(String gameIcon, Function0<Unit> bannerClickListener, Function0<Unit> onWindowShow, Function1<? super Boolean, Unit> onWindowDismiss, boolean z) {
                            Intrinsics.checkNotNullParameter(gameIcon, "gameIcon");
                            Intrinsics.checkNotNullParameter(bannerClickListener, "bannerClickListener");
                            Intrinsics.checkNotNullParameter(onWindowShow, "onWindowShow");
                            Intrinsics.checkNotNullParameter(onWindowDismiss, "onWindowDismiss");
                        }
                    };
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostService
                public final IFeatureService getFeatureServiceApi() {
                    return new IFeatureService() { // from class: X.0Zkk
                        @Override // com.bytedance.android.gamecp.host_api.cloudgame.IFeatureService
                        public final Object oi(Object obj, String factorName) {
                            Intrinsics.checkNotNullParameter(factorName, "factorName");
                            return obj;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.cloudgame.IFeatureService
                        public final LiveData pi(Object obj, String factorName, boolean z) {
                            Intrinsics.checkNotNullParameter(factorName, "factorName");
                            return null;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.cloudgame.IFeatureService
                        public final void qi(String featureName, Object obj, IFeatureService.FeatureType type) {
                            Intrinsics.checkNotNullParameter(featureName, "featureName");
                            Intrinsics.checkNotNullParameter(type, "type");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.cloudgame.IFeatureService
                        public final void removeFeature(String featureName) {
                            Intrinsics.checkNotNullParameter(featureName, "featureName");
                        }
                    };
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostService
                public final IHostAction getHostAction() {
                    return new IHostAction() { // from class: X.11hP
                        @Override // com.bytedance.android.gamecp.host_api.platform.IHostAction
                        public final void LJJJIL(Activity activity, C2273481Drz c2273481Drz, Cert cert, String... permissions) {
                            Intrinsics.checkNotNullParameter(permissions, "permissions");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.platform.IHostAction
                        public final void LLF(Object obj) {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.platform.IHostAction
                        public final void LLILLL(String str, String str2, Long l, String str3, C19691411uH c19691411uH) {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.platform.IHostAction
                        public final boolean handleSchema(Context context, String str, Bundle bundle) {
                            return false;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.platform.IHostAction
                        public final boolean isGranted(Context context, String... permissions) {
                            Intrinsics.checkNotNullParameter(permissions, "permissions");
                            return false;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.platform.IHostAction
                        public final void smartRouterJump(Context context, String url) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(url, "url");
                        }
                    };
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostService
                public final IHostAirCompressService getHostAirCompressService() {
                    return new IHostAirCompressService() { // from class: X.11dj
                        @Override // com.bytedance.android.gamecp.host_api.service.aircompress.IHostAirCompressService
                        public final void airCompress(AirCompressModel airCompressModel) {
                            Intrinsics.checkNotNullParameter(airCompressModel, "airCompressModel");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.aircompress.IHostAirCompressService
                        public final void initPlugin(IACPluginListener listener) {
                            Intrinsics.checkNotNullParameter(listener, "listener");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.aircompress.IHostAirCompressService
                        public final boolean isCompressFile(String filePath) {
                            Intrinsics.checkNotNullParameter(filePath, "filePath");
                            return false;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.aircompress.IHostAirCompressService
                        public final boolean isReady() {
                            return false;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.aircompress.IHostAirCompressService
                        public final boolean isRestoringTask(String sourceFilePath) {
                            Intrinsics.checkNotNullParameter(sourceFilePath, "sourceFilePath");
                            return false;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.aircompress.IHostAirCompressService
                        public final void setAirCompressLogger(IAirCompressLogger logger) {
                            Intrinsics.checkNotNullParameter(logger, "logger");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.aircompress.IHostAirCompressService
                        public final void setTmpSuffixConfig(String tmpSuffix, String replaceSuffix) {
                            Intrinsics.checkNotNullParameter(tmpSuffix, "tmpSuffix");
                            Intrinsics.checkNotNullParameter(replaceSuffix, "replaceSuffix");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.aircompress.IHostAirCompressService
                        public final void startPatch(AirCompressModel airCompressModel) {
                            Intrinsics.checkNotNullParameter(airCompressModel, "airCompressModel");
                        }
                    };
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostService
                public final IHostAppService getHostAppService() {
                    return new IHostAppService() { // from class: X.11f2
                        @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
                        public final void centerToast(Context context, String str, int i) {
                            Intrinsics.checkNotNullParameter(context, "context");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
                        public final void checkUploadPlugin(Context context, boolean z, IPluginInstallCallback callback) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(callback, "callback");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
                        public final void cjPay(Context context, String aid, String did, Map<String, String> map, String str, Map<String, String> map2, Map<String, String> map3, InterfaceC1422990n1a interfaceC1422990n1a) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(aid, "aid");
                            Intrinsics.checkNotNullParameter(did, "did");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
                        public final Activity[] getActivityStack() {
                            return null;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
                        public final String getAppLogCurrentSessionId() {
                            return "";
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
                        public final Activity getCurrentActivity() {
                            return null;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
                        public final float getDeviceScore() {
                            return -1.0f;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
                        public final void getFont(Context context, String str, Function1<? super Typeface, Unit> callback) {
                            Intrinsics.checkNotNullParameter(callback, "callback");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
                        public final float getFontScale() {
                            return 1.0f;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
                        public final Activity getMainActivity() {
                            return null;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
                        public final Activity getPreviousActivity() {
                            return null;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
                        public final Activity getResumedActivity() {
                            return null;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
                        public final String getSessionId() {
                            return "";
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
                        public final Activity getTopActivity() {
                            return null;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
                        public final Activity getValidTopActivity() {
                            return null;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
                        public final boolean isAppBackground() {
                            return false;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
                        public final boolean isPreinstall() {
                            return false;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
                        public final void makeShowCustomToast(Context context, String str, int i) {
                            Intrinsics.checkNotNullParameter(context, "context");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
                        public final void registerLiveLifeCycleListener(InterfaceC2252571CzM interfaceC2252571CzM) {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
                        public final void showLocalInnerPush(PushInfo pushInfo) {
                            Intrinsics.checkNotNullParameter(pushInfo, "pushInfo");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
                        public final void startFileCacheClean(Activity activity) {
                            Intrinsics.checkNotNullParameter(activity, "activity");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
                        public final Map<String, String> getNQEParams() {
                            return new LinkedHashMap();
                        }
                    };
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostService
                public final IHostBusiness getHostBusiness() {
                    return new IHostBusiness() { // from class: X.11yE
                        @Override // com.bytedance.android.gamecp.host_api.business.IHostBusiness
                        public final void LIZLLL() {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.business.IHostBusiness
                        public final void LJ(Activity activity, String str) {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.business.IHostBusiness
                        public final void LJII(Activity activity, C12CX c12cx, Map<String, String> map) {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.business.IHostBusiness
                        public final Dialog LJIIJJI(Context context, String str, CharSequence charSequence, String str2, DialogInterface.OnClickListener onClickListener, String str3, DialogInterface.OnClickListener onClickListener2) {
                            return null;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.business.IHostBusiness
                        public final void LJIILL(Context context) {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.business.IHostBusiness
                        public final void LJJLI(String str, C1919160zvr c1919160zvr, C19630011kN c19630011kN) {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.business.IHostBusiness
                        public final void LJJZZI(Context context, JSONObject jSONObject, C19716311yI c19716311yI) {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.business.IHostBusiness
                        public final void LLILIL(Context context, JSONObject jSONObject, C19716211yH c19716211yH) {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.business.IHostBusiness
                        public final boolean hasToolbarShow() {
                            return false;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.business.IHostBusiness
                        public final boolean isEnablePersonalRecommend() {
                            return false;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.business.IHostBusiness
                        public final boolean isSideBarPageInMain() {
                            return false;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.business.IHostBusiness
                        public final void preloadMiniApp(String str) {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.business.IHostBusiness
                        public final void registerEvent(String str) {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.business.IHostBusiness
                        public final void showCloudGameIconAnim(String str, Bitmap bitmap, Map<String, String> reportParams) {
                            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                            Intrinsics.checkNotNullParameter(reportParams, "reportParams");
                        }
                    };
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostService
                public final C11HR getHostCommonSubscribeService() {
                    return new C11HR() { // from class: X.0FUy
                        @Override // X.C11HR
                        public final void LJIILJJIL(String popId, String str) {
                            Intrinsics.checkNotNullParameter(popId, "popId");
                        }

                        @Override // X.C11HR
                        public final void LJJLIL(String popId, Function1<? super Integer, Unit> successEvent, Function2<? super Integer, ? super String, Unit> failEvent) {
                            Intrinsics.checkNotNullParameter(popId, "popId");
                            Intrinsics.checkNotNullParameter(successEvent, "successEvent");
                            Intrinsics.checkNotNullParameter(failEvent, "failEvent");
                        }
                    };
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostService
                public final IHostContext getHostContext() {
                    return new IHostContext() { // from class: X.11hz
                        @Override // com.bytedance.android.gamecp.host_api.service.IHostContext
                        public final String LIZ(Context ctx) {
                            Intrinsics.checkNotNullParameter(ctx, "ctx");
                            return "";
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostContext
                        public final void LJIIZILJ() {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostContext
                        public final String LJJIJL() {
                            return "";
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostContext
                        public final boolean LJJLIIIJLLLLLLLZ() {
                            return false;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostContext
                        public final String LJJLIIJ(String key) {
                            Intrinsics.checkNotNullParameter(key, "key");
                            return null;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostContext
                        public final void LJLILLLLZI() {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostContext
                        public final int getAppIcon() {
                            return 0;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostContext
                        public final int getAppId() {
                            return 0;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostContext
                        public final String getAppName() {
                            return "";
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostContext
                        public final String getChannel() {
                            return "";
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostContext
                        public final String getDeviceId() {
                            return "";
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostContext
                        public final String getDevicePlatform() {
                            return "";
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostContext
                        public final long getVersionCode() {
                            return 0L;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostContext
                        public final int hostAppId() {
                            return 0;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostContext
                        public final boolean isBoe() {
                            return false;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostContext
                        public final boolean isLocalTest() {
                            return false;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostContext
                        public final boolean isOpSandboxDevMode() {
                            return false;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostContext
                        public final HashMap<String, String> LJJJLZIJ() {
                            return new HashMap<>();
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostContext
                        public final Application getApplication() {
                            return new Application();
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostContext
                        public final Context getAppContext() {
                            Context applicationContext = new Application().getApplicationContext();
                            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                            return applicationContext;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostContext
                        public final <T> T LJJLIIIJJIZ(ClientABTestKey<T> abTest, boolean z) {
                            Intrinsics.checkNotNullParameter(abTest, "abTest");
                            return (T) new Object();
                        }
                    };
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostService
                public final InterfaceC19535511Ok getHostDownloadService() {
                    return new InterfaceC19535511Ok() { // from class: X.11Oj
                        @Override // X.InterfaceC19535511Ok
                        public final boolean LJFF() {
                            return false;
                        }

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
                        public final void cancelOrder(Context context, JSONObject params) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(params, "params");
                        }

                        @Override // X.InterfaceC19535511Ok
                        public final void initGameCenterConfig(Context context) {
                        }

                        @Override // X.InterfaceC19535511Ok
                        public final void orderGame(Context context, JSONObject params) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(params, "params");
                        }
                    };
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostService
                public final IHostFmpCalculatorService getHostFmpCalculatorService() {
                    return new IHostFmpCalculatorService() { // from class: X.11hN
                        @Override // com.bytedance.android.gamecp.host_api.service.IHostFmpCalculatorService
                        public final IHostFmpCalculatorService.Disposable startMonitorFmp(FmpCalculator fmpCalculator) {
                            Intrinsics.checkNotNullParameter(fmpCalculator, "fmpCalculator");
                            return null;
                        }
                    };
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostService
                public final InterfaceC19643111mU getHostFoldPadService() {
                    return new InterfaceC19643111mU() { // from class: X.11hR
                        @Override // X.InterfaceC19643111mU
                        public final boolean LJIJJ(FragmentActivity activity, Function0 getContentFragment) {
                            Intrinsics.checkNotNullParameter(activity, "activity");
                            Intrinsics.checkNotNullParameter(getContentFragment, "getContentFragment");
                            return false;
                        }

                        @Override // X.InterfaceC19643111mU
                        public final void LJLJJLL(FragmentActivity activity, String str) {
                            Intrinsics.checkNotNullParameter(activity, "activity");
                        }

                        @Override // X.InterfaceC19643111mU
                        public final boolean LJLZ(FragmentActivity activity) {
                            Intrinsics.checkNotNullParameter(activity, "activity");
                            return false;
                        }

                        @Override // X.InterfaceC19643111mU
                        public final int LLIIIL(Context context) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            return 0;
                        }

                        @Override // X.InterfaceC19643111mU
                        public final boolean LLILL() {
                            return false;
                        }

                        @Override // X.InterfaceC19643111mU
                        public final int getFoldType() {
                            return 0;
                        }

                        @Override // X.InterfaceC19643111mU
                        public final boolean isFoldDevice() {
                            return false;
                        }

                        @Override // X.InterfaceC19643111mU
                        public final boolean isPad() {
                            return false;
                        }
                    };
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostService
                public final IHostGameBindService getHostGameBindService() {
                    return new IHostGameBindService() { // from class: X.11fD
                        @Override // com.bytedance.android.gamecp.host_api.service.IHostGameBindService
                        public final void openLoadingAuthDialog(FragmentActivity activity, Map<String, Object> params, IHostOpenAuthListener listener) {
                            Intrinsics.checkNotNullParameter(activity, "activity");
                            Intrinsics.checkNotNullParameter(params, "params");
                            Intrinsics.checkNotNullParameter(listener, "listener");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostGameBindService
                        public final void showTencentBindPage(Context context, Map<String, Object> params, IGameBindPanelActionListener listener) {
                            Intrinsics.checkNotNullParameter(params, "params");
                            Intrinsics.checkNotNullParameter(listener, "listener");
                        }
                    };
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostService
                public final IHostMonitorService getHostMonitorService() {
                    return new IHostMonitorService() { // from class: X.0jWG
                        @Override // com.bytedance.android.gamecp.host_api.service.IHostMonitorService
                        public final void LJJIJLIJ() {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostMonitorService
                        public final void LJJJJI(String logType, String str, Throwable th) {
                            Intrinsics.checkNotNullParameter(logType, "logType");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostMonitorService
                        public final void LJJLIIIJLJLI() {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostMonitorService
                        public final void LJJLJLI() {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostMonitorService
                        public final void LLD(String str, JSONObject jSONObject) {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostMonitorService
                        public final void LLIIIILZ(String scene) {
                            Intrinsics.checkNotNullParameter(scene, "scene");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostMonitorService
                        public final void LLIIIZ() {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostMonitorService
                        public final void LLIIJLIL(Window window, String str) {
                            Intrinsics.checkNotNullParameter(window, "window");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostMonitorService
                        public final void clear() {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostMonitorService
                        public final void monitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostMonitorService
                        public final void startMonitorFluency(String str, Map<String, Object> map) {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostMonitorService
                        public final void stopMonitorFluency(String str, Map<String, Object> map) {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostMonitorService
                        public final void updatePowerReportExtra(String str, String str2) {
                        }
                    };
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostService
                public final C12CM getHostNetwork() {
                    return new C12CM() { // from class: X.12CN
                        @Override // X.C12CM
                        public final String getHostDomain() {
                            return "";
                        }

                        @Override // X.C12CM
                        public final InterfaceC19776912Jg<C19776412Jb> get(String str, List<NameValuePair> list) {
                            return new C12CO();
                        }

                        @Override // X.C12CM
                        public final InterfaceC19776912Jg<C19776412Jb> post(String str, List<NameValuePair> list, String str2, byte[] bArr) {
                            return new C12CO();
                        }

                        @Override // X.C12CM
                        public final InterfaceC19776912Jg<C19776412Jb> uploadFile(int i, String str, List<NameValuePair> list, String str2, byte[] bArr, long j, String str3) {
                            return new C12CO();
                        }
                    };
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostService
                public final InterfaceC1682940tmr getHostPlayCardService() {
                    return new InterfaceC1682940tmr() { // from class: X.11hT
                        @Override // X.InterfaceC1682940tmr
                        public final InterfaceC1674890tZs LIZ() {
                            return null;
                        }
                    };
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostService
                public final InterfaceC19530911Mq getHostRouteOutCertDataService() {
                    return new InterfaceC19530911Mq() { // from class: X.0eVk
                        @Override // X.InterfaceC19530911Mq
                        public final String LJIIJ(String str) {
                            return null;
                        }

                        @Override // X.InterfaceC19530911Mq
                        public final void LJIJ(Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
                        }

                        @Override // X.InterfaceC19530911Mq
                        public final Map LJJJI(View view) {
                            return new LinkedHashMap();
                        }

                        @Override // X.InterfaceC19530911Mq
                        public final Map<String, Object> LJIILIIL(String str, String jumpReason) {
                            Intrinsics.checkNotNullParameter(jumpReason, "jumpReason");
                            return new LinkedHashMap();
                        }

                        @Override // X.InterfaceC19530911Mq
                        public final Map<String, Object> LJIJI(String str, String jumpReason) {
                            Intrinsics.checkNotNullParameter(jumpReason, "jumpReason");
                            return new LinkedHashMap();
                        }
                    };
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostService
                public final InterfaceC19541511Qs getHostSettingService() {
                    return new InterfaceC19541511Qs() { // from class: X.11hW
                        @Override // X.InterfaceC19541511Qs
                        public final boolean LJJIIJ() {
                            return false;
                        }
                    };
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostService
                public final IHostStateService getHostStateService() {
                    return new IHostStateService() { // from class: X.11hU
                        @Override // com.bytedance.android.gamecp.host_api.service.IHostStateService
                        public final void registerNetworkStateListener(IHostStateService.OnNetworkStateListener listener) {
                            Intrinsics.checkNotNullParameter(listener, "listener");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostStateService
                        public final void unregisterNetworkStateListener(IHostStateService.OnNetworkStateListener listener) {
                            Intrinsics.checkNotNullParameter(listener, "listener");
                        }
                    };
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostService
                public final InterfaceC19609611h5 getHostVerifyService() {
                    return new InterfaceC19609611h5() { // from class: X.11hS
                        @Override // X.InterfaceC19609611h5
                        public final void LLIIIJ(Activity activity, String str, InterfaceC21315318My interfaceC21315318My) {
                        }
                    };
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostService
                public final IHostVideoPlayerService getHostVideoPlayerService() {
                    return new IHostVideoPlayerService() { // from class: X.11hV
                        @Override // com.bytedance.android.gamecp.host_api.service.IHostVideoPlayerService
                        public final void LJLL(int i, long j, Object obj) {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostVideoPlayerService
                        public final boolean LJZL(Object obj) {
                            return false;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostVideoPlayerService
                        public final void onGameDetailDialogStateChange(Context context, boolean z) {
                            Intrinsics.checkNotNullParameter(context, "context");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostVideoPlayerService
                        public final void pauseVideoPlaying(Object obj) {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostVideoPlayerService
                        public final void recoverVideoPlay(Object obj) {
                        }
                    };
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostService
                public final IHostLiveService getLiveService() {
                    return new IHostLiveService() { // from class: X.11ru
                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final boolean LIZIZ() {
                            return false;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final Room LIZJ() {
                            return null;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final C11NP LJIIIIZZ() {
                            return null;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final Room LJJJJZ(long j, String uniqueKey, String name) {
                            Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
                            Intrinsics.checkNotNullParameter(name, "name");
                            return null;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final void LJJZ(Activity activity, String scene, String flow, boolean z, C19609411h3 c19609411h3) {
                            Intrinsics.checkNotNullParameter(scene, "scene");
                            Intrinsics.checkNotNullParameter(flow, "flow");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final void LJLJI(InterfaceC19775612It callback) {
                            Intrinsics.checkNotNullParameter(callback, "callback");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final Class LJLJLJ() {
                            return null;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final void LJZ(Activity activity, String str, Bundle bundle, C19715511yA c19715511yA, Map map) {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final Object dataCenterOperate(boolean z, String key, Object obj, Object obj2) {
                            Intrinsics.checkNotNullParameter(key, "key");
                            return null;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final void fullDialogHoverStateChange(int i, int i2, int i3) {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final void gamePrivacyMonitorEnsureRelease() {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final ILiveCloudGameTraceMonitor getCloudGameTraceMonitor() {
                            return null;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final int getCurrentScene() {
                            return 0;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final String getEventLiveType() {
                            return "";
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final String getGamePromoteSceneSub() {
                            return "";
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final ILiveGameTraceMonitor getGameTraceMonitor() {
                            return null;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final String getIfClearModeValueWithClick() {
                            return "";
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final String getIfClearModeValueWithIntroCardShow() {
                            return "";
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final ILiveImService getImService() {
                            return null;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final ILiveFloatViewService getLiveFloatViewService() {
                            return null;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final Pair<Bitmap, String> getLiveGeckoImgSrc(String str) {
                            return null;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final C0PKS getLiveMiniGamePlayService() {
                            return null;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final ILiveMonitorService getLiveMonitorService() {
                            return null;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final ILiveMultiLinkService getLiveMultiLinkService() {
                            return null;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final ILiveRoomLandScapeService getLiveRoomLandScapeService() {
                            return null;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final String getLiveSdkVersion() {
                            return "";
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final <T> T getLiveSettingValue(String key, Type type, T t2, T t3, Boolean bool) {
                            Intrinsics.checkNotNullParameter(key, "key");
                            Intrinsics.checkNotNullParameter(type, "type");
                            return null;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final <T> T getLiveSettingsValue(String key, T defaultValue) {
                            Intrinsics.checkNotNullParameter(key, "key");
                            Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
                            return null;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final String getLiveTypeForH5() {
                            return "";
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final String getPreviewEventLiveType() {
                            return "";
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final long getStartRoomTime() {
                            return 0L;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final long getTimeStamp(String scene, String milestone) {
                            Intrinsics.checkNotNullParameter(scene, "scene");
                            Intrinsics.checkNotNullParameter(milestone, "milestone");
                            return 0L;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final boolean hasFullWatchRight() {
                            return false;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final boolean hideToolbar(boolean z) {
                            return false;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final boolean isAnchor() {
                            return false;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final boolean isEqualOnVoice() {
                            return false;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final boolean isLivePlayerClientMute() {
                            return false;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final boolean isNewLandscape() {
                            return false;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final boolean isPreviewMergeInteract() {
                            return false;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final void muteLivePlayerClient() {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final void onRoomExit(long j) {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final void pauseLive() {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final void putFunctionTypeToLogMap(Map<String, String> logMap, int i) {
                            Intrinsics.checkNotNullParameter(logMap, "logMap");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final void setLiveLogData(HashMap<String, String> map) {
                            Intrinsics.checkNotNullParameter(map, "map");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final void setOrientation(int i) {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final void setPromoteInstanceId(String id) {
                            Intrinsics.checkNotNullParameter(id, "id");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final boolean shouldRegisterAnimationListener(String uniqueKey, String name) {
                            Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
                            Intrinsics.checkNotNullParameter(name, "name");
                            return false;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final void showAnchorFloatBallGamePromoteNotice(Integer num, String promoteText, String introduceText, String gameIcon, String gameName, long j, String gameId) {
                            Intrinsics.checkNotNullParameter(promoteText, "promoteText");
                            Intrinsics.checkNotNullParameter(introduceText, "introduceText");
                            Intrinsics.checkNotNullParameter(gameIcon, "gameIcon");
                            Intrinsics.checkNotNullParameter(gameName, "gameName");
                            Intrinsics.checkNotNullParameter(gameId, "gameId");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final void showInteractionAndEnterRoom(String roomId) {
                            Intrinsics.checkNotNullParameter(roomId, "roomId");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final void showLiveAdLandingPage(Context context, Bundle arguments, FragmentManager fm) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(arguments, "arguments");
                            Intrinsics.checkNotNullParameter(fm, "fm");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final void toolbarMoveToFold(boolean z, int i) {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final void unMuteLivePlayerClient() {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final void updateAnchorFloatBallDownloadData(int i, boolean z, int i2, boolean z2, boolean z3) {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final void updatePlayData(String playId, int i) {
                            Intrinsics.checkNotNullParameter(playId, "playId");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final void updateTeamApplyMsg(String name, boolean z, long j) {
                            Intrinsics.checkNotNullParameter(name, "name");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final Map<String, Object> getLiveSettingMap() {
                            return new LinkedHashMap();
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final Disposable LLILII(Runnable runnable) {
                            Intrinsics.checkNotNullParameter(runnable, "runnable");
                            runnable.run();
                            return null;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
                        public final Map<String, Object> getPreviewTrackParams(String roomId, String uniqueKey, String source) {
                            Intrinsics.checkNotNullParameter(roomId, "roomId");
                            Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
                            Intrinsics.checkNotNullParameter(source, "source");
                            return new HashMap();
                        }
                    };
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostService
                public final IHostLogService getLogService() {
                    return new IHostLogService() { // from class: X.0mmW
                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLogService
                        public final void LJJL() {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLogService
                        public final void LJJLIIIJJI(String label, String str, String str2, String str3, String logExtra, Map adExtraData) {
                            Intrinsics.checkNotNullParameter(label, "label");
                            Intrinsics.checkNotNullParameter(logExtra, "logExtra");
                            Intrinsics.checkNotNullParameter(adExtraData, "adExtraData");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLogService
                        public final Map<String, String> LJLI(String str) {
                            return null;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLogService
                        public final void LJLLJ(String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLogService
                        public final void LLFFF() {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLogService
                        public final void dataMapping(String str, String str2, Map<String, String> map) {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLogService
                        public final Map<String, Object> getAdLogExtra() {
                            return null;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLogService
                        public final void logV3(String str, Map<String, String> map) {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLogService
                        public final void logV3NoPrefix(String str, Map<String, String> map) {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostLogService
                        public final void sendLiveAdLog(String label, String refer, Long l, JSONObject adExtraData, boolean z) {
                            Intrinsics.checkNotNullParameter(label, "label");
                            Intrinsics.checkNotNullParameter(refer, "refer");
                            Intrinsics.checkNotNullParameter(adExtraData, "adExtraData");
                        }
                    };
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostService
                public final InterfaceC19710511xM getStrategyService() {
                    return new InterfaceC19710511xM() { // from class: X.11xP
                        @Override // X.InterfaceC19710511xM
                        public final IFeedPlayerController LIZ() {
                            return null;
                        }

                        @Override // X.InterfaceC19710511xM
                        public final InterfaceC19710611xN LIZIZ() {
                            return null;
                        }

                        @Override // X.InterfaceC19710511xM
                        public final InterfaceC19710211xJ LIZJ(String awemeJson) {
                            Intrinsics.checkNotNullParameter(awemeJson, "awemeJson");
                            return null;
                        }

                        @Override // X.InterfaceC19710511xM
                        public final InterfaceC19711611xX LIZLLL(com.bytedance.android.livesdkapi.depend.model.live.Room room) {
                            Intrinsics.checkNotNullParameter(room, "room");
                            return null;
                        }

                        @Override // X.InterfaceC19710511xM
                        public final InterfaceC19710211xJ LJ(String roomId, String roomJson) {
                            Intrinsics.checkNotNullParameter(roomId, "roomId");
                            Intrinsics.checkNotNullParameter(roomJson, "roomJson");
                            return null;
                        }

                        @Override // X.InterfaceC19710511xM
                        public final IAwemeCard LJFF() {
                            return null;
                        }

                        @Override // X.InterfaceC19710511xM
                        public final void setStrategyPhotoConfig() {
                        }
                    };
                }

                @Override // com.bytedance.android.gamecp.host_api.service.IHostService
                public final IHostUserService getUserService() {
                    return new IHostUserService() { // from class: X.11mO
                        @Override // com.bytedance.android.gamecp.host_api.service.IHostUserService
                        public final void LJJLIIIIJ(FragmentActivity fragmentActivity, C19726111zs c19726111zs, String str) {
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostUserService
                        public final void LJJLJ(int i, String userId) {
                            Intrinsics.checkNotNullParameter(userId, "userId");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostUserService
                        public final void LLIIII(FragmentActivity activity, IOpenAuthListener.OpenData params, AnonymousClass1264 listener) {
                            Intrinsics.checkNotNullParameter(activity, "activity");
                            Intrinsics.checkNotNullParameter(params, "params");
                            Intrinsics.checkNotNullParameter(listener, "listener");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostUserService
                        public final String getCurUserId() {
                            return "";
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostUserService
                        public final String getProtectedName(String nickName, String userId) {
                            Intrinsics.checkNotNullParameter(nickName, "nickName");
                            Intrinsics.checkNotNullParameter(userId, "userId");
                            return "";
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostUserService
                        public final int getUidContactPermissionState() {
                            return 0;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostUserService
                        public final boolean isLogin() {
                            return false;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostUserService
                        public final void registerCurrentUserUpdateListener(UserChangedCallback callback) {
                            Intrinsics.checkNotNullParameter(callback, "callback");
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostUserService
                        public final boolean userNameIsProtected() {
                            return false;
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostUserService
                        public final User getCurrentUser() {
                            return new User();
                        }

                        @Override // com.bytedance.android.gamecp.host_api.service.IHostUserService
                        public final InterfaceC19642211mL user() {
                            return new InterfaceC19642211mL() { // from class: X.11mN
                                @Override // X.InterfaceC19642211mL
                                public final String getCurrentUserId() {
                                    return "";
                                }

                                @Override // X.InterfaceC19642211mL
                                public final String getSecUserId(String userId) {
                                    Intrinsics.checkNotNullParameter(userId, "userId");
                                    return "";
                                }

                                @Override // X.InterfaceC19642211mL
                                public final boolean isLogin() {
                                    return false;
                                }

                                @Override // X.InterfaceC19642211mL
                                public final IUser getCurrentUser() {
                                    return new User();
                                }

                                @Override // X.InterfaceC19642211mL
                                public final Observable<FollowPair> LIZ(FollowParams followParams) {
                                    Observable<FollowPair> observableEmpty = Observable.empty();
                                    Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
                                    return observableEmpty;
                                }

                                @Override // X.InterfaceC19642211mL
                                public final Observable<IUser> LIZIZ(Context context, C19604111gC c19604111gC) {
                                    Observable<IUser> observableEmpty = Observable.empty();
                                    Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
                                    return observableEmpty;
                                }
                            };
                        }
                    };
                }
            };
        }
    }
}
