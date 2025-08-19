package X;

import android.app.Activity;
import android.app.Application;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.anniex.ability.service.IAnnieXActivityResult;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.bpea.cert.token.HybridTokenCert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.clipboard.ClipboardEntry;
import com.bytedance.bpea.entry.api.device.info.SensorEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.monitor.memorywarning.MemoryWarningNotice;
import com.bytedance.ies.bullet.service.receiver.BulletReceiverCenter;
import com.bytedance.ies.bullet.service.receiver.headset.HeadSetType;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionOnPermanentDeniedListener;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.xbridge.utils.XBridgeMethodHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.AbsBridgeLifecycleHandler;
import com.bytedance.sdk.xbridge.cn.PlatformType;
import com.bytedance.sdk.xbridge.cn.XBridge;
import com.bytedance.sdk.xbridge.cn.XBridgeConfig;
import com.bytedance.sdk.xbridge.cn.auth.BDXBridgePermission;
import com.bytedance.sdk.xbridge.cn.protocol.BridgeResultCallback;
import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import com.bytedance.sdk.xbridge.cn.registry.core.BridgeCallContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IChooseMediaResultCallback;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostALogDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostContextDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostExternalStorageDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostHeadSetDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostLocationPermissionDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostMemoryWaringDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostNetworkDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostNetworkDependV2;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostOpenDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostPermissionDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostPermissionDependV2;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostPureNetworkDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostRouterDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostSystemActionDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.OnPermissionCallback;
import com.bytedance.sdk.xbridge.cn.runtime.depend.OnPermissionGrantCallback;
import com.bytedance.sdk.xbridge.cn.runtime.depend.PermissionState;
import com.bytedance.sdk.xbridge.cn.runtime.depend.XBaseRuntime;
import com.bytedance.sdk.xbridge.cn.runtime.depend.XIRetrofit;
import com.bytedance.sdk.xbridge.cn.runtime.model.XChooseMediaParams;
import com.bytedance.sdk.xbridge.cn.runtime.model.XChooseMediaResults;
import com.bytedance.sdk.xbridge.cn.utils.ConvertUtils;
import com.bytedance.sdk.xbridge.cn.utils.XBridgeLogger;
import com.bytedance.timon.clipboard.suite.ab.TMClipboardSuiteAbWrapper;
import com.bytedance.timon.douyin.IUITrackerUserService;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.applog.NetUtil;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.TelecomCarrierService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.crossplatform.SkinHelper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.openplatform_ofg_api.jsbridge.service.IOpenForGoodJsbService;
import com.ss.android.ugc.aweme.openplatform_ofg_impl.jsbridge.service.OpenForGoodJsbServiceImpl;
import com.ss.android.ugc.aweme.qrcode.presenter.IPerceptionScanCallback;
import com.ss.android.ugc.aweme.qrcode.presenter.PerceptionScanResult;
import com.ss.android.ugc.aweme.qrcode.presenter.PerceptionScanStartParam;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanImpl;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.xbridge.depend.BDXPermissionConfig$getConfig$1;
import com.ss.android.ugc.aweme.xbridge.depend.runtime.BDXHostCalendarDependImpl;
import com.ss.android.ugc.aweme.xbridge.depend.runtime.BDXHostRouterDependImpl;
import com.ss.android.ugc.aweme.xbridge.depend.runtime.BDXHostStyleUIDependImpl;
import com.ss.android.ugc.aweme.xbridge.depend.runtime.BDXHostUserDependImpl;
import com.ss.android.ugc.aweme.xbridge.depend.runtime.XBridgeServiceInitializer;
import com.ss.android.ugc.aweme.xbridge.experiment.PermissionLoadOptExperiment;
import com.ss.android.ugc.aweme.xbridge.utils.AuthRecoveryManager;
import com.ss.android.ugc.aweme.xbridge.utils.BDXFileSelectionMethodHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0pay, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1521810pay {
    public static volatile boolean LIZ;

    @JvmStatic
    public static final void LIZ(boolean z) {
        XBridge xBridge = XBridge.INSTANCE;
        XBridgeConfig xBridgeConfig = new XBridgeConfig();
        xBridgeConfig.LIZ = z;
        xBridgeConfig.setLogger(new XBridgeLogger() { // from class: X.0pTW
            @Override // com.bytedance.sdk.xbridge.cn.utils.XBridgeLogger
            public final void log(CharSequence msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                ALog.i("BulletLog", msg.toString());
            }
        });
        xBridgeConfig.setBridgeLifecycle(new AbsBridgeLifecycleHandler() { // from class: X.0pFF
            @Override // com.bytedance.sdk.xbridge.cn.AbsBridgeLifecycleHandler
            public final void onCallbackEnd(BaseBridgeCall<?> call, Object obj) {
                Intrinsics.checkNotNullParameter(call, "call");
                super.onCallbackEnd(call, obj);
                if (call.LIZJ() == PlatformType.WEB) {
                    boolean z2 = ((LinkedHashMap) call.LJJIJIL).get("ofg_auth_result") instanceof C1522830pcc;
                    OpenForGoodJsbServiceImpl.LJII().LIZJ(call.LIZLLL(), call.getMethodName());
                }
            }

            @Override // com.bytedance.sdk.xbridge.cn.AbsBridgeLifecycleHandler
            public final boolean onHandleStart(BaseBridgeCall<Object> call, IBDXBridgeContext context, BridgeResultCallback<Object> callback) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(callback, "callback");
                return super.onHandleStart(call, context, callback);
            }
        });
        xBridgeConfig.LIZJ = new InterfaceC1520640pZ5<Object, Object>() { // from class: X.0pYy
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r6v0, types: [X.0pYx] */
            @Override // X.InterfaceC1520640pZ5
            public final boolean LIZ(InterfaceC1520580pYz interfaceC1520580pYz, BaseBridgeCall call, BridgeCallContext bridgeContext) {
                C1522830pcc c1522830pcc;
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                if (call.LIZJ() != PlatformType.WEB) {
                    return false;
                }
                Object obj = ((LinkedHashMap) call.LJJIJIL).get("ofg_auth_result");
                if (obj instanceof C1522830pcc) {
                    c1522830pcc = (C1522830pcc) obj;
                } else {
                    c1522830pcc = null;
                }
                ?? r6 = new InterfaceC1522090pbQ(interfaceC1520580pYz, call, bridgeContext) { // from class: X.0pYx
                    public final /* synthetic */ BaseBridgeCall<Object> LIZ;
                    public final /* synthetic */ IBDXBridgeContext LIZIZ;

                    @Override // X.InterfaceC1522090pbQ
                    public final String getUrl() {
                        return this.LIZ.LIZLLL();
                    }

                    @Override // X.InterfaceC1522090pbQ
                    public final void sendEvent(String name, JSONObject params) {
                        Intrinsics.checkNotNullParameter(name, "name");
                        Intrinsics.checkNotNullParameter(params, "params");
                        this.LIZIZ.sendEvent(name, ConvertUtils.INSTANCE.jsonToMap(params));
                    }

                    {
                        this.LIZ = call;
                        this.LIZIZ = bridgeContext;
                    }
                };
                if (C166900dk.LIZ && (call.getParams() instanceof JSONObject)) {
                    IOpenForGoodJsbService iOpenForGoodJsbServiceLJII = OpenForGoodJsbServiceImpl.LJII();
                    bridgeContext.getEngineView();
                    String strLIZLLL = call.LIZLLL();
                    String methodName = call.getMethodName();
                    Object params = call.getParams();
                    Intrinsics.checkNotNull(params, "null cannot be cast to non-null type org.json.JSONObject");
                    return iOpenForGoodJsbServiceLJII.LJI(strLIZLLL, methodName, (JSONObject) params, c1522830pcc, r6);
                }
                IOpenForGoodJsbService iOpenForGoodJsbServiceLJII2 = OpenForGoodJsbServiceImpl.LJII();
                bridgeContext.getEngineView();
                return iOpenForGoodJsbServiceLJII2.LJFF(call.LIZLLL(), call.getMethodName(), call.getParams().toString(), c1522830pcc, r6);
            }
        };
        xBridgeConfig.LIZLLL = new InterfaceC1518940pWL() { // from class: X.0pWJ
            @Override // X.InterfaceC1518940pWL
            public final void LIZ(C1518930pWK reportInfo) {
                Intrinsics.checkNotNullParameter(reportInfo, "reportInfo");
                IMonitorReportService iMonitorReportService = (IMonitorReportService) ServiceCenter.Companion.instance().get("default_bid", IMonitorReportService.class);
                if (iMonitorReportService != null) {
                    iMonitorReportService.report(new ReportInfo(reportInfo.LIZ, reportInfo.LIZLLL, null, reportInfo.LIZIZ, reportInfo.LIZJ, Boolean.FALSE, null, null));
                }
                ServiceManager.get().getService(IUITrackerUserService.class);
            }
        };
        xBridge.init(xBridgeConfig);
        if (!LIZ) {
            LIZ = true;
            XBaseRuntime xBaseRuntime = XBaseRuntime.INSTANCE;
            xBaseRuntime.setHostContextDepend(new IHostContextDepend() { // from class: X.02YX
                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostContextDepend
                public final String getLanguage() {
                    return "zh";
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostContextDepend
                public final boolean isDebuggable() {
                    return false;
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostContextDepend
                public final int getAppId() {
                    return AppContextManager.INSTANCE.getAppId();
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostContextDepend
                public final String getAppName() {
                    return AppContextManager.INSTANCE.getAppName();
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostContextDepend
                public final Context getApplicationContext() {
                    return IHostContextDepend.DefaultImpls.getApplicationContext(this);
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostContextDepend
                public final String getChannel() {
                    return AppContextManager.INSTANCE.getChannel();
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostContextDepend
                public final String getSkinType() {
                    return SkinHelper.getSkinType();
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostContextDepend
                public final long getVersionCode() {
                    return AppContextManager.INSTANCE.getBussinessVersionCode();
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostContextDepend
                public final String getVersionName() {
                    return AppContextManager.INSTANCE.getBussinessVersionName();
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostContextDepend
                public final Application getApplication() {
                    Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
                    return (Application) applicationContext;
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostContextDepend
                public final String getBoeChannel() {
                    String boeLane = LocalTest.get().getBoeLane();
                    Intrinsics.checkNotNullExpressionValue(boeLane, "getBoeLane(...)");
                    return boeLane;
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostContextDepend
                public final String getDeviceId() {
                    String deviceId = DeviceRegisterManager.getDeviceId();
                    Intrinsics.checkNotNullExpressionValue(deviceId, "getDeviceId(...)");
                    return deviceId;
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostContextDepend
                public final String getPPEChannel() {
                    String ppeLane = LocalTest.get().getPpeLane();
                    Intrinsics.checkNotNullExpressionValue(ppeLane, "getPpeLane(...)");
                    return ppeLane;
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostContextDepend
                public final String getPackageName() {
                    String packageName = AppContextManager.INSTANCE.getApplicationContext().getPackageName();
                    Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                    return packageName;
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostContextDepend
                public final String getSkinName() {
                    String strCurrentSkinName = TiktokSkinHelper.currentSkinName();
                    Intrinsics.checkNotNullExpressionValue(strCurrentSkinName, "currentSkinName(...)");
                    return strCurrentSkinName;
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostContextDepend
                public final String getUpdateVersion() {
                    return String.valueOf(AppContextManager.INSTANCE.getUpdateVersionCode());
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostContextDepend
                public final boolean isBoeEnable() {
                    return LocalTest.get().enableBoe();
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostContextDepend
                public final boolean isPPEEnable() {
                    return LocalTest.get().enablePpe();
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostContextDepend
                public final boolean isTeenMode() {
                    return ComplianceServiceProvider.teenModeService().isTeenModeON();
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostContextDepend
                public final String getCurrentTelcomCarrier() {
                    C02YY c02yyCarrierService;
                    IAccountService iAccountService = AccountProxyService.get();
                    if (iAccountService != null && (c02yyCarrierService = iAccountService.carrierService()) != null) {
                        return ((TelecomCarrierService) c02yyCarrierService).LIZIZ();
                    }
                    return null;
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostContextDepend
                public final boolean isBaseMode() {
                    try {
                        return ComplianceServiceProvider.businessService().isGuestMode();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xb.dep.ru.bdx1", "isbasmod1", "java/lang/Exception", ProfileManager.VERSION);
                        return false;
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:104:0x01b2 A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:107:0x0066 A[SYNTHETIC] */
                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostContextDepend
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.util.List<com.bytedance.sdk.xbridge.cn.runtime.model.SettingValueEntry> getSettings(java.util.List<com.bytedance.sdk.xbridge.cn.runtime.model.SettingKeyEntry> r15) {
                    /*
                        Method dump skipped, instructions count: 476
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C02YX.getSettings(java.util.List):java.util.List");
                }
            });
            xBaseRuntime.setHostUserDepend(new BDXHostUserDependImpl());
            xBaseRuntime.setHostRouterDepend(new BDXHostRouterDependImpl() { // from class: X.0pPU
                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostRouterDepend
                public final boolean openSchema(IBDXBridgeContext iBDXBridgeContext, String schema, Map<String, ? extends Object> extraParams, Context context) {
                    Map map;
                    Map map2;
                    String str;
                    Map<String, ? extends Object> map3;
                    Intrinsics.checkNotNullParameter(schema, "schema");
                    Intrinsics.checkNotNullParameter(extraParams, "extraParams");
                    Object obj = extraParams.get(MiPushMessage.KEY_EXTRA);
                    View engineView = null;
                    if ((obj instanceof Map) && (map = (Map) obj) != null) {
                        Object obj2 = map.get("btm_params");
                        if ((obj2 instanceof Map) && (map2 = (Map) obj2) != null) {
                            Object obj3 = map2.get("btm");
                            if ((obj3 instanceof String) && (str = (String) obj3) != null && str.length() != 0) {
                                Object obj4 = map2.get("bcm");
                                if (obj4 instanceof Map) {
                                    map3 = (Map) obj4;
                                } else {
                                    map3 = null;
                                }
                                BtmSDK btmSDK = BtmSDK.INSTANCE;
                                BtmModel btmModel = new BtmModel();
                                btmModel.setBtm(str);
                                if (iBDXBridgeContext != null) {
                                    engineView = iBDXBridgeContext.getEngineView();
                                }
                                PageFinder pageFinderVia = PageFinder.via(engineView);
                                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                                btmModel.setPageFinder(pageFinderVia);
                                btmModel.setBcm(BcmParams.Companion.fromMap(map3));
                                btmModel.setUseTopPageWhenNotFindPage(true);
                                String strCreateJumpSourceBtmTokenForJSB = btmSDK.createJumpSourceBtmTokenForJSB(btmModel);
                                if (strCreateJumpSourceBtmTokenForJSB != null && strCreateJumpSourceBtmTokenForJSB.length() != 0) {
                                    Uri.Builder builderBuildUpon = Uri.parse(schema).buildUpon();
                                    builderBuildUpon.appendQueryParameter("source_btm_token", strCreateJumpSourceBtmTokenForJSB);
                                    schema = builderBuildUpon.build().toString();
                                    Intrinsics.checkNotNullExpressionValue(schema, "toString(...)");
                                }
                            }
                        }
                    }
                    return IHostRouterDepend.DefaultImpls.openSchema(this, iBDXBridgeContext, schema, extraParams, context);
                }
            });
            xBaseRuntime.setHostOpenDepend(new IHostOpenDepend() { // from class: X.0p17
                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostOpenDepend
                @Deprecated(message = "No need to inject, Container provide a default implementation", replaceWith = @ReplaceWith(expression = "IHostGeckoDepend", imports = {}))
                public final void unRegisterGeckoUpdateListener(IBDXBridgeContext bridgeContext) {
                    Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostOpenDepend
                @Deprecated(message = "No need to inject, Container provide a default implementation", replaceWith = @ReplaceWith(expression = "IHostGeckoDepend", imports = {}))
                public final void registerGeckoUpdateListener(IBDXBridgeContext iBDXBridgeContext, InterfaceC1499590p18 interfaceC1499590p18) {
                    Intrinsics.checkNotNullParameter(null, "listener");
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostOpenDepend
                @Deprecated(message = "No need to inject, Container provide a default implementation", replaceWith = @ReplaceWith(expression = "IHostGeckoDepend", imports = {}))
                public final Unit getGeckoInfo(String accessKey, String channel, InterfaceC1499600p19 interfaceC1499600p19) {
                    Intrinsics.checkNotNullParameter(accessKey, "accessKey");
                    Intrinsics.checkNotNullParameter(channel, "channel");
                    Intrinsics.checkNotNullParameter(null, "getGeckoInfoCallback");
                    return null;
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostOpenDepend
                @Deprecated(message = "No need to inject, Container provide a default implementation", replaceWith = @ReplaceWith(expression = "IHostGeckoDepend", imports = {}))
                public final Unit updateGecko(String accessKey, String channel, InterfaceC1499610p1A interfaceC1499610p1A, boolean z2) {
                    Intrinsics.checkNotNullParameter(accessKey, "accessKey");
                    Intrinsics.checkNotNullParameter(channel, "channel");
                    Intrinsics.checkNotNullParameter(null, "updateGeckoCallback");
                    return null;
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostOpenDepend
                public final void scanCode(IBDXBridgeContext iBDXBridgeContext, boolean z2, Boolean bool, final IHostOpenDepend.IScanResultCallback scanResultCallback) {
                    Activity ownerActivity;
                    boolean zBooleanValue;
                    Intrinsics.checkNotNullParameter(scanResultCallback, "scanResultCallback");
                    if (iBDXBridgeContext != null && (ownerActivity = iBDXBridgeContext.getOwnerActivity()) != null) {
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from", "h5");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("qr_code_scan_enter", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.xbridge.depend.runtime.BDXHostOpenDependImpl", "com.ss.android.ugc.aweme.xbridge.depend.runtime.BDXHostOpenDependImpl", "scanCode", "(Lcom/bytedance/sdk/xbridge/cn/registry/core/IBDXBridgeContext;ZLjava/lang/Boolean;Lcom/bytedance/sdk/xbridge/cn/runtime/depend/IHostOpenDepend$IScanResultCallback;)V", "0");
                        IPerceptionScanCallback iPerceptionScanCallback = new IPerceptionScanCallback() { // from class: X.0p14
                            @Override // com.ss.android.ugc.aweme.qrcode.presenter.IPerceptionScanCallback
                            public final void onScanFinish(PerceptionScanResult perceptionScanResult) {
                                Intrinsics.checkNotNullParameter(perceptionScanResult, "perceptionScanResult");
                                scanResultCallback.onSuccess(perceptionScanResult.getText());
                            }
                        };
                        PerceptionScanStartParam perceptionScanStartParam = new PerceptionScanStartParam(false, 4, z2);
                        perceptionScanStartParam.setScene("BDXHostOpenDependImpl");
                        if (bool != null) {
                            zBooleanValue = bool.booleanValue();
                        } else {
                            zBooleanValue = true;
                        }
                        perceptionScanStartParam.setDisableAutoJump(true ^ zBooleanValue);
                        Context actContext = XBridgeMethodHelper.INSTANCE.getActContext(ownerActivity);
                        if (actContext != null) {
                            QrCodeScanImpl.LJIIL().LJIIIIZZ(actContext, perceptionScanStartParam, iPerceptionScanCallback);
                            return;
                        }
                        return;
                    }
                    scanResultCallback.onFailure("Context cannot be null");
                }
            });
            xBaseRuntime.setHostStyleUIDepend(new BDXHostStyleUIDependImpl());
            xBaseRuntime.setHostLogDepend(new C1550090qKa());
            xBaseRuntime.setHostMediaDepend(new C523010KWi());
            xBaseRuntime.setHostMediaDependV2(new C18M3());
            C0KT5 c0kt5 = new C0KT5() { // from class: X.0KWg
                @Override // X.C0KT5
                public final void LIZ(Context context, XChooseMediaParams params, final IChooseMediaResultCallback callback, IAnnieXActivityResult iAnnieXActivityResult) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    final Activity activity = ViewUtils.getActivity(context);
                    final WeakReference weakReference = new WeakReference(activity);
                    new BDXFileSelectionMethodHelper(weakReference) { // from class: X.0KWh
                        @Override // X.InterfaceC502160Jfv
                        public final void LIZ(final XChooseMediaResults data) {
                            Intrinsics.checkNotNullParameter(data, "data");
                            Activity activity2 = activity;
                            final IChooseMediaResultCallback iChooseMediaResultCallback = callback;
                            TimonTransmit.android_app_Activity_runOnUiThread(activity2, new Runnable() { // from class: X.0KWl
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    iChooseMediaResultCallback.onSuccess(data, "");
                                }
                            });
                        }

                        @Override // X.InterfaceC502160Jfv
                        public final void onFailed(final int i, final String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            Activity activity2 = activity;
                            final IChooseMediaResultCallback iChooseMediaResultCallback = callback;
                            TimonTransmit.android_app_Activity_runOnUiThread(activity2, new Runnable() { // from class: X.0KWo
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    iChooseMediaResultCallback.onFailure(i, msg);
                                }
                            });
                        }
                    }.LIZIZ(params, iAnnieXActivityResult);
                }
            };
            xBaseRuntime.getClass();
            XBaseRuntime.LIZLLL = c0kt5;
            xBaseRuntime.setHostNetworkDepend(new IHostNetworkDepend() { // from class: X.0pcw
                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostNetworkDepend
                public final Map<String, Object> getAPIParams() {
                    String str = C1551980qNd.LIZ;
                    HashMap map = new HashMap();
                    NetUtil.putCommonParams(map, true);
                    return map;
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostNetworkDepend
                @Deprecated(message = "与网络库之前的参数传递不够通用", replaceWith = @ReplaceWith(expression = "please use the method include networkConfig", imports = {}))
                public final XIRetrofit createRetrofit(String baseUrl, boolean z2) {
                    IRetrofit iRetrofitCreate;
                    Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
                    IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
                    if (iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin != null && (iRetrofitCreate = iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.create(baseUrl)) != null) {
                        return new XIRetrofit(iRetrofitCreate) { // from class: X.0pcv
                            public final IRetrofit LIZ;

                            {
                                Intrinsics.checkNotNullParameter(iRetrofitCreate, "retrofit");
                                this.LIZ = iRetrofitCreate;
                            }

                            @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.XIRetrofit
                            public final <T> T create(Class<T> service) {
                                Intrinsics.checkNotNullParameter(service, "service");
                                return (T) this.LIZ.create(service);
                            }
                        };
                    }
                    return null;
                }
            });
            xBaseRuntime.setHostNetworkDependV2(new IHostNetworkDependV2() { // from class: X.0jfg
                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostNetworkDepend
                public final Map<String, Object> getAPIParams() {
                    return null;
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostNetworkDepend
                public final XIRetrofit createRetrofit(String baseUrl, boolean z2) {
                    IRetrofit iRetrofitCreate;
                    Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
                    IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
                    if (iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin != null && (iRetrofitCreate = iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.create(baseUrl)) != null) {
                        return new C1294100jfh(iRetrofitCreate);
                    }
                    return null;
                }

                /* JADX WARN: Removed duplicated region for block: B:10:0x001b A[PHI: r1
                  0x001b: PHI (r1v5 java.lang.Object) = (r1v0 java.lang.Object), (r1v6 java.lang.Object) binds: [B:7:0x0011, B:9:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0013 A[PHI: r1
                  0x0013: PHI (r1v6 java.lang.Object) = (r1v0 java.lang.Object), (r1v7 java.lang.Object) binds: [B:7:0x0011, B:5:0x000d] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostNetworkDependV2
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final X.C1294100jfh LIZ(java.lang.String r7, java.util.Map r8) {
                    /*
                        r6 = this;
                        java.lang.String r0 = "baseUrl"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                        if (r8 == 0) goto Lf
                        java.lang.String r0 = "needAddCommonParams"
                        java.lang.Object r1 = r8.get(r0)
                        if (r1 != 0) goto L13
                    Lf:
                        java.lang.Boolean r1 = java.lang.Boolean.TRUE
                        if (r8 == 0) goto L1b
                    L13:
                        java.lang.String r0 = "isCustomizedCookie"
                        java.lang.Object r5 = r8.get(r0)
                        if (r5 != 0) goto L1d
                    L1b:
                        java.lang.Boolean r5 = java.lang.Boolean.FALSE
                    L1d:
                        java.lang.Boolean r4 = java.lang.Boolean.TRUE
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
                        r2 = 0
                        r3 = 0
                        if (r0 == 0) goto L58
                        com.bytedance.ies.ugc.aweme.network.IRetrofitFactory r1 = com.bytedance.ies.ugc.aweme.network.RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(r3)
                        if (r1 == 0) goto L4b
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r4)
                        if (r0 == 0) goto L4c
                        com.bytedance.ies.ugc.aweme.network.IBuilder r1 = r1.createBuilder(r7)
                        com.ss.android.ugc.aweme.xbridge.depend.network.CustomCookieInterceptor r0 = new com.ss.android.ugc.aweme.xbridge.depend.network.CustomCookieInterceptor
                        r0.<init>()
                        com.bytedance.ies.ugc.aweme.network.IBuilder r0 = r1.addInterceptor(r0)
                        com.bytedance.ies.ugc.aweme.network.IRetrofit r0 = r0.build()
                        if (r0 == 0) goto L4b
                        X.0jfh r2 = new X.0jfh
                        r2.<init>(r0)
                    L4b:
                        return r2
                    L4c:
                        com.bytedance.ies.ugc.aweme.network.IRetrofit r0 = r1.create(r7)
                        if (r0 == 0) goto L4b
                        X.0jfh r2 = new X.0jfh
                        r2.<init>(r0)
                        return r2
                    L58:
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r4)
                        if (r0 == 0) goto L87
                        com.bytedance.ies.ugc.aweme.network.IRetrofitFactory r0 = com.bytedance.ies.ugc.aweme.network.RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(r3)
                        if (r0 == 0) goto L86
                        com.bytedance.ies.ugc.aweme.network.IBuilder r1 = r0.createBuilder(r7)
                        if (r1 == 0) goto L86
                        com.ss.android.ugc.aweme.xbridge.depend.network.CustomCookieInterceptor r0 = new com.ss.android.ugc.aweme.xbridge.depend.network.CustomCookieInterceptor
                        r0.<init>()
                        com.bytedance.ies.ugc.aweme.network.IBuilder r0 = r1.addInterceptor(r0)
                        if (r0 == 0) goto L86
                        com.bytedance.ies.ugc.aweme.network.IBuilder r0 = r0.needCommonParams(r3)
                        if (r0 == 0) goto L86
                        com.bytedance.ies.ugc.aweme.network.IRetrofit r0 = r0.build()
                        if (r0 == 0) goto L86
                        X.0jfh r2 = new X.0jfh
                        r2.<init>(r0)
                    L86:
                        return r2
                    L87:
                        com.bytedance.ies.ugc.aweme.network.IRetrofitFactory r0 = com.bytedance.ies.ugc.aweme.network.RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(r3)
                        if (r0 == 0) goto Laa
                        com.bytedance.ies.ugc.aweme.network.IBuilder r0 = r0.createBuilder(r7)
                        if (r0 == 0) goto Laa
                        com.bytedance.ies.ugc.aweme.network.IBuilder r0 = r0.needInterceptor(r3)
                        if (r0 == 0) goto Laa
                        com.bytedance.ies.ugc.aweme.network.IBuilder r0 = r0.needCommonParams(r3)
                        if (r0 == 0) goto Laa
                        com.bytedance.ies.ugc.aweme.network.IRetrofit r0 = r0.build()
                        if (r0 == 0) goto Laa
                        X.0jfh r2 = new X.0jfh
                        r2.<init>(r0)
                    Laa:
                        return r2
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1294090jfg.LIZ(java.lang.String, java.util.Map):X.0jfh");
                }
            });
            xBaseRuntime.setHostPureNetworkDepend(new IHostPureNetworkDepend() { // from class: X.0pcr
                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostNetworkDepend
                public final Map<String, Object> getAPIParams() {
                    return null;
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostNetworkDepend
                public final XIRetrofit createRetrofit(String baseUrl, boolean z2) {
                    IBuilder iBuilderCreateBuilder;
                    IBuilder iBuilderNeedInterceptor;
                    IBuilder iBuilderNeedCommonParams;
                    final IRetrofit iRetrofitBuild;
                    Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
                    IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
                    if (iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin != null && (iBuilderCreateBuilder = iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(baseUrl)) != null && (iBuilderNeedInterceptor = iBuilderCreateBuilder.needInterceptor(false)) != null && (iBuilderNeedCommonParams = iBuilderNeedInterceptor.needCommonParams(false)) != null && (iRetrofitBuild = iBuilderNeedCommonParams.build()) != null) {
                        return new XIRetrofit(iRetrofitBuild) { // from class: X.0pcu
                            public final IRetrofit LIZ;

                            {
                                Intrinsics.checkNotNullParameter(iRetrofitBuild, "retrofit");
                                this.LIZ = iRetrofitBuild;
                            }

                            @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.XIRetrofit
                            public final <T> T create(Class<T> service) {
                                Intrinsics.checkNotNullParameter(service, "service");
                                return (T) this.LIZ.create(service);
                            }
                        };
                    }
                    return null;
                }
            });
            xBaseRuntime.setHostPermissionDepend(new IHostPermissionDepend() { // from class: X.0Ke6
                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostPermissionDepend
                public final boolean isPermissionAllGranted(Context context, String... permission) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(permission, "permission");
                    return EzPermission.isAllGranted(context, (String[]) Arrays.copyOf(permission, permission.length));
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostPermissionDepend
                public final void requestPermission(Activity activity, IBDXBridgeContext bridgeContext, String bridgeName, String[] permission, final OnPermissionCallback callback) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                    Intrinsics.checkNotNullParameter(bridgeName, "bridgeName");
                    Intrinsics.checkNotNullParameter(permission, "permission");
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("request permission:");
                    sb.append(permission);
                    C1499270p0c.LIZIZ(StringBuilderCache.release(sb));
                    final LinkedHashMap linkedHashMap = new LinkedHashMap();
                    HybridTokenCert hybridTokenCertWith = HybridTokenCert.Companion.with("bpea-bdxbridge_general_request_permission");
                    hybridTokenCertWith.pageContext(C1250470iXK.LIZIZ(bridgeContext));
                    hybridTokenCertWith.apiContext(C1250470iXK.LIZ(bridgeContext, bridgeName));
                    EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity, hybridTokenCertWith);
                    ezPermissionRequestBuilderWith.onPermanentDenied(new PermissionOnPermanentDeniedListener() { // from class: X.0Jdy
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // com.bytedance.ies.ezpermission.core.PermissionOnPermanentDeniedListener
                        public final void onPermanentDenied(List<String> deniedList, Continuation<? super Boolean> continuation) {
                            Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                            Intrinsics.checkNotNullParameter(continuation, "continuation");
                            Map<String, PermissionState> map = linkedHashMap;
                            Iterator<T> it = deniedList.iterator();
                            while (it.hasNext()) {
                                map.put(it.next(), PermissionState.REJECTED);
                            }
                            Boolean bool = Boolean.FALSE;
                            Result.m1866constructorimpl(bool);
                            continuation.resumeWith(bool);
                        }
                    });
                    ezPermissionRequestBuilderWith.permissions((String[]) Arrays.copyOf(permission, permission.length));
                    ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0KS4
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                        public final void onResult(boolean z2, List<String> grantedList, List<String> deniedList) {
                            Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                            Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                            Map<String, PermissionState> map = linkedHashMap;
                            Iterator<T> it = grantedList.iterator();
                            while (it.hasNext()) {
                                map.put(it.next(), PermissionState.GRANTED);
                            }
                            Map<String, PermissionState> map2 = linkedHashMap;
                            for (Object obj : deniedList) {
                                if (!map2.containsKey(obj)) {
                                    map2.put(obj, PermissionState.DENIED);
                                }
                            }
                            callback.onResult(z2, linkedHashMap);
                        }
                    });
                }
            });
            IHostPermissionDependV2 iHostPermissionDependV2 = new IHostPermissionDependV2() { // from class: X.0KSA
                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostPermissionDependV2
                public final void requestPermissions(Activity activity, String[] permission, final OnPermissionCallback callback) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(permission, "permission");
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("request permission:");
                    sb.append(permission);
                    C1499270p0c.LIZIZ(StringBuilderCache.release(sb));
                    final LinkedHashMap linkedHashMap = new LinkedHashMap();
                    EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity, TokenCert.Companion.with("bpea-bdxbridge_general_request_permission"));
                    ezPermissionRequestBuilderWith.onPermanentDenied(new PermissionOnPermanentDeniedListener() { // from class: X.0Jdz
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // com.bytedance.ies.ezpermission.core.PermissionOnPermanentDeniedListener
                        public final void onPermanentDenied(List<String> deniedList, Continuation<? super Boolean> continuation) {
                            Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                            Intrinsics.checkNotNullParameter(continuation, "continuation");
                            Map<String, PermissionState> map = linkedHashMap;
                            Iterator<T> it = deniedList.iterator();
                            while (it.hasNext()) {
                                map.put(it.next(), PermissionState.REJECTED);
                            }
                            Boolean bool = Boolean.FALSE;
                            Result.m1866constructorimpl(bool);
                            continuation.resumeWith(bool);
                        }
                    });
                    ezPermissionRequestBuilderWith.permissions((String[]) Arrays.copyOf(permission, permission.length));
                    ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0KS5
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                        public final void onResult(boolean z2, List<String> grantedList, List<String> deniedList) {
                            Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                            Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                            Map<String, PermissionState> map = linkedHashMap;
                            Iterator<T> it = grantedList.iterator();
                            while (it.hasNext()) {
                                map.put(it.next(), PermissionState.GRANTED);
                            }
                            Map<String, PermissionState> map2 = linkedHashMap;
                            for (Object obj : deniedList) {
                                if (!map2.containsKey(obj)) {
                                    map2.put(obj, PermissionState.DENIED);
                                }
                            }
                            callback.onResult(z2, linkedHashMap);
                        }
                    });
                }
            };
            xBaseRuntime.getClass();
            XBaseRuntime.LJIILIIL = iHostPermissionDependV2;
            xBaseRuntime.setHostExternalStorageDepend(new IHostExternalStorageDepend() { // from class: X.0pNG
                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostExternalStorageDepend
                public final Object readStorageValue(String key) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("host read storage key:");
                    sb.append(key);
                    C1499270p0c.LIZIZ(StringBuilderCache.release(sb));
                    return C807920Vfv.LIZ.LIZ(key, "");
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostExternalStorageDepend
                public final boolean removeStorageValue(String key) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("host remove-storage key:");
                    sb.append(key);
                    C1499270p0c.LIZIZ(StringBuilderCache.release(sb));
                    C807920Vfv.LIZ.LIZ.erase(key);
                    return true;
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostExternalStorageDepend
                public final boolean setStorageValue(String key, Object obj) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("host set-storage key:");
                    sb.append(key);
                    sb.append(" value:");
                    sb.append(obj);
                    C1499270p0c.LIZIZ(StringBuilderCache.release(sb));
                    return C807920Vfv.LIZ.LIZIZ(key, obj);
                }
            });
            xBaseRuntime.setHostSystemActionDepend(new IHostSystemActionDepend() { // from class: X.0iZ2
                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostSystemActionDepend
                public final void LIZJ(Context context, final C1498770ozo callback) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    SimpleLocationHelper instance = SimpleLocationHelper.Companion.getINSTANCE();
                    TokenCert tokenCertWith = TokenCert.Companion.with("bpea-aweme_ug_jsb_getLocation");
                    tokenCertWith.auth("wwac");
                    instance.tryToLocate(tokenCertWith, new LocationCallback() { // from class: X.0ozv
                        @Override // com.ss.android.ugc.aweme.location.LocationCallback
                        public final void onLocationError(LocationException locationException) {
                            Intrinsics.checkNotNullParameter(locationException, "locationException");
                            InterfaceC1498830ozu interfaceC1498830ozu = callback;
                            String detailMessage = locationException.getDetailMessage();
                            if (detailMessage == null) {
                                detailMessage = "tryToLocate onLocationError";
                            }
                            interfaceC1498830ozu.onFail(detailMessage);
                        }

                        @Override // com.ss.android.ugc.aweme.location.LocationCallback
                        public final void onLocationSuccess(LocationResult locationResult) {
                            if (locationResult != null) {
                                callback.LIZ(new C0ISS(locationResult.getLatitude(), locationResult.getLongitude()));
                            } else {
                                callback.onFail("LocationResult is null");
                            }
                        }
                    });
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostSystemActionDepend
                public final boolean LIZ(Context context, IBDXBridgeContext bridgeContext, String bridgeName) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                    Intrinsics.checkNotNullParameter(bridgeName, "bridgeName");
                    ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
                    if (clipboardManager != null) {
                        ClipboardEntry.Companion companion = ClipboardEntry.Companion;
                        HybridTokenCert hybridTokenCertWith = HybridTokenCert.Companion.with("bpea-bdxbridge_clipboard");
                        hybridTokenCertWith.pageContext(C1250470iXK.LIZIZ(bridgeContext));
                        hybridTokenCertWith.apiContext(C1250470iXK.LIZ(bridgeContext, bridgeName));
                        if (companion.hasPrimaryClip(clipboardManager, hybridTokenCertWith)) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostSystemActionDepend
                public final Sensor LIZIZ(SensorManager sensorManager, IBDXBridgeContext bridgeContext, String bridgeName) {
                    Intrinsics.checkNotNullParameter(sensorManager, "sensorManager");
                    Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                    Intrinsics.checkNotNullParameter(bridgeName, "bridgeName");
                    SensorEntry.Companion companion = SensorEntry.Companion;
                    HybridTokenCert hybridTokenCertWith = HybridTokenCert.Companion.with("bpea-bdxbridge_aweme_sensor");
                    hybridTokenCertWith.pageContext(C1250470iXK.LIZIZ(bridgeContext));
                    hybridTokenCertWith.apiContext(C1250470iXK.LIZ(bridgeContext, bridgeName));
                    return companion.getDefaultSensor(sensorManager, 15, hybridTokenCertWith);
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostSystemActionDepend
                public final ClipData LIZLLL(Context context, IBDXBridgeContext bridgeContext, String bridgeName) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                    Intrinsics.checkNotNullParameter(bridgeName, "bridgeName");
                    ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
                    HybridTokenCert hybridTokenCertWith = HybridTokenCert.Companion.with("bpea-bdxbridge_clipboard");
                    hybridTokenCertWith.pageContext(C1250470iXK.LIZIZ(bridgeContext));
                    hybridTokenCertWith.apiContext(C1250470iXK.LIZ(bridgeContext, bridgeName));
                    return TMClipboardSuiteAbWrapper.getPrimaryClip(clipboardManager, hybridTokenCertWith);
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostSystemActionDepend
                public final void LJ(Context context, IBDXBridgeContext bridgeContext, String bridgeName, ClipData clipData) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                    Intrinsics.checkNotNullParameter(bridgeName, "bridgeName");
                    Intrinsics.checkNotNullParameter(clipData, "clipData");
                    ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
                    HybridTokenCert hybridTokenCertWith = HybridTokenCert.Companion.with("bpea-bdxbridge_clipboard");
                    hybridTokenCertWith.pageContext(C1250470iXK.LIZIZ(bridgeContext));
                    hybridTokenCertWith.apiContext(C1250470iXK.LIZ(bridgeContext, bridgeName));
                    TMClipboardSuiteAbWrapper.setPrimaryClip(clipboardManager, hybridTokenCertWith, clipData);
                }
            });
            xBaseRuntime.setHostLocationPermissionDepend(new IHostLocationPermissionDepend() { // from class: X.0Kwq
                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostLocationPermissionDepend
                public final void requestPermission(Activity activity, IBDXBridgeContext bridgeContext, String bridgeName, final OnPermissionGrantCallback callback) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                    Intrinsics.checkNotNullParameter(bridgeName, "bridgeName");
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    SimpleLocationHelper instance = SimpleLocationHelper.Companion.getINSTANCE();
                    HybridTokenCert hybridTokenCertWith = HybridTokenCert.Companion.with("bpea-hybrid_requestPermission_xbridge_request_location_permission");
                    hybridTokenCertWith.pageContext(C1250470iXK.LIZIZ(bridgeContext));
                    hybridTokenCertWith.apiContext(C1250470iXK.LIZ(bridgeContext, bridgeName));
                    instance.requestLocationPermissionWithCertification(activity, hybridTokenCertWith, new C0L2B() { // from class: X.0Kwr
                        @Override // X.C0L2B
                        public final void onPermissionDenied() {
                            callback.onNotGranted();
                        }

                        @Override // X.C0L2B
                        public final void onPermissionGranted() {
                            callback.onAllGranted();
                        }
                    });
                }
            });
            xBaseRuntime.setHeadsetDepend(new IHostHeadSetDepend() { // from class: X.0H4t
                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostHeadSetDepend
                public final void unRegisterHeadSetListener(IBDXBridgeContext bridgeContext) {
                    Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                    String containerID = bridgeContext.getContainerID();
                    if (containerID != null) {
                        BulletReceiverCenter.INSTANCE.getClass();
                        BulletReceiverCenter.LIZIZ(containerID);
                    }
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostHeadSetDepend
                public final void registerHeadSetListener(IBDXBridgeContext iBDXBridgeContext, InterfaceC439410H4u interfaceC439410H4u) {
                    Intrinsics.checkNotNullParameter(null, "listener");
                    String containerID = iBDXBridgeContext.getContainerID();
                    if (containerID != null) {
                        BulletReceiverCenter bulletReceiverCenter = BulletReceiverCenter.INSTANCE;
                        InterfaceC439340H4n interfaceC439340H4n = new InterfaceC439340H4n() { // from class: X.0H4p
                            @Override // X.InterfaceC439340H4n
                            public final void LIZ(boolean z2, HeadSetType type) {
                                Intrinsics.checkNotNullParameter(type, "type");
                                type.getValue();
                                throw null;
                            }
                        };
                        bulletReceiverCenter.getClass();
                        BulletReceiverCenter.LIZ(containerID, interfaceC439340H4n);
                    }
                }
            });
            xBaseRuntime.setMemoryWarningDepend(new IHostMemoryWaringDepend() { // from class: X.0pb1
                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostMemoryWaringDepend
                public final void unRegisterMemoryWaringListener(IBDXBridgeContext bridgeContext) {
                    Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                    String containerID = bridgeContext.getContainerID();
                    if (containerID != null) {
                        MemoryWarningNotice.INSTANCE.getClass();
                        Map<String, InterfaceC1521880pb5> map = MemoryWarningNotice.LIZ;
                        synchronized (map) {
                            map.remove(containerID);
                        }
                    }
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostMemoryWaringDepend
                public final void registerMemoryWaringListener(IBDXBridgeContext iBDXBridgeContext, InterfaceC1521830pb0 interfaceC1521830pb0) {
                    Intrinsics.checkNotNullParameter(null, "listener");
                    String containerID = iBDXBridgeContext.getContainerID();
                    if (containerID != null) {
                        MemoryWarningNotice memoryWarningNotice = MemoryWarningNotice.INSTANCE;
                        InterfaceC1521880pb5 interfaceC1521880pb5 = new InterfaceC1521880pb5() { // from class: X.0pb4
                            @Override // X.InterfaceC1521880pb5
                            public final void onTrimMemory(int i) {
                                throw null;
                            }
                        };
                        memoryWarningNotice.getClass();
                        MemoryWarningNotice.LIZ(containerID, interfaceC1521880pb5);
                    }
                }
            });
            xBaseRuntime.setHostALogDepend(new IHostALogDepend() { // from class: X.0p59
                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostALogDepend
                public final void d(String tag, String msg) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    ALog.d(tag, msg);
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostALogDepend
                public final void e(String tag, String msg) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    ALog.e(tag, msg);
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostALogDepend
                public final void i(String tag, String msg) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    ALog.i(tag, msg);
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostALogDepend
                public final void v(String tag, String msg) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    ALog.v(tag, msg);
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostALogDepend
                public final void w(String tag, String msg) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    ALog.w(tag, msg);
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostALogDepend
                public final void e(String tag, String msg, Throwable tr) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    Intrinsics.checkNotNullParameter(tr, "tr");
                    ALog.e(tag, msg, tr);
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostALogDepend
                public final void w(String tag, String msg, Throwable tr) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    Intrinsics.checkNotNullParameter(tr, "tr");
                    ALog.w(tag, msg, tr);
                }
            });
            xBaseRuntime.setHostLogDependV2(new C1521890pb6());
            BDXHostCalendarDependImpl bDXHostCalendarDependImpl = new BDXHostCalendarDependImpl();
            xBaseRuntime.getClass();
            XBaseRuntime.LJIJJLI = bDXHostCalendarDependImpl;
            XBridgeServiceInitializer.initialize();
            AuthRecoveryManager.LIZ.getClass();
            AuthRecoveryManager.LIZ();
            if (C1258500ikH.LIZIZ) {
                C1522140pbV.LIZ = true;
            }
            if (C337501Co.LIZ) {
                C598802Fb.LIZ = true;
            }
            BDXBridgePermission bDXBridgePermission = BDXBridgePermission.INSTANCE;
            BDXPermissionConfig$getConfig$1 bDXPermissionConfig$getConfig$1 = new BDXPermissionConfig$getConfig$1();
            boolean zBooleanValue = ((Boolean) PermissionLoadOptExperiment.LIZ.getValue()).booleanValue();
            bDXBridgePermission.getClass();
            BDXBridgePermission.LIZIZ(bDXPermissionConfig$getConfig$1, zBooleanValue);
        }
    }
}
