package com.bytedance.android.live.browser.jsbridge;

import X.AbstractC1419370mvk;
import X.AbstractC1520010pY4;
import X.AbstractC1520060pY9;
import X.C04Y3;
import X.C1157504Xy;
import X.C1157604Xz;
import X.C1409310mfW;
import X.C1409320mfX;
import X.C1410900mi5;
import X.C1412930mlM;
import X.C1416970mrs;
import X.C1416980mrt;
import X.C1416990mru;
import X.C1417020mrx;
import X.C1417040mrz;
import X.C1418420muD;
import X.C1425430n5W;
import X.C1425440n5X;
import X.C1425570n5k;
import X.C1425580n5l;
import X.C1426200n6l;
import X.C1426240n6p;
import X.C1426880n7r;
import X.C1430620nDt;
import X.C1430630nDu;
import X.C1455140nrR;
import X.C1480070oVe;
import X.C1519780pXh;
import X.C1520300pYX;
import X.C1713206gZ;
import X.C1782106rg;
import X.C269480AaV;
import X.C297240BeB;
import X.C461750Hww;
import X.C921760Zz9;
import X.InterfaceC1413200mln;
import X.InterfaceC1421220myj;
import X.InterfaceC1426230n6o;
import X.InterfaceC1426560n7L;
import X.InterfaceC1426730n7c;
import X.InterfaceC1429040nBL;
import X.InterfaceC945780abt;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.annie.xbridge.mix.XBridgeMixManager;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.browser.BrowserServiceImpl;
import com.bytedance.android.live.browser.jsbridge.base.IResultCode;
import com.bytedance.android.live.browser.jsbridge.base.IResultModel;
import com.bytedance.android.live.browser.jsbridge.base.ResultCodeEnumSerializer;
import com.bytedance.android.live.browser.jsbridge.newmethods.GetVisualEventTrackingSettingsMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.OpenLiveEffectPanelMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.OpenVerifyMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.ShowPaidLiveTicketEditPageMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.ShowStikerMethod;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.room.api.ILiveShareService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.interactivity.api.IBarrageService;
import com.bytedance.android.livesdk.interactivity.api.IImageRecognitionService;
import com.bytedance.android.livesdk.interactivity.api.IVirtualInteractService;
import com.bytedance.android.livesdkapi.jsb.ExternalJsBridgeMethodInjector;
import com.bytedance.android.monitorV2.entity.JSBError;
import com.bytedance.android.monitorV2.webview.IWebViewMonitorHelper;
import com.bytedance.android.monitorV2.webview.WebViewMonitorHelper;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge2.AbstractBridge;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.ies.web.jsbridge2.Environment;
import com.bytedance.ies.web.jsbridge2.IDataConverter;
import com.bytedance.ies.web.jsbridge2.IMethodInvocationListener;
import com.bytedance.ies.web.jsbridge2.Js2JavaCall;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import com.bytedance.ies.web.jsbridge2.JsBridge2IESSupport;
import com.bytedance.ies.web.jsbridge2.PermissionGroup;
import com.bytedance.ies.web.jsbridge2.TimeLineEventSummary;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XBridgeRegister;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.api.IContainerIDProvider;
import com.bytedance.ies.xbridge.api.INameSpaceProvider;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.event.bridge.XPublishEventMethod;
import com.bytedance.ies.xbridge.event.bridge.XSubscribeEventMethod;
import com.bytedance.ies.xbridge.event.bridge.XUnsubscribeEventMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.utils.XReadableJSONUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.webx.monitor.jsb2.MonitorJSBListener;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class JsBridgeManager implements InterfaceC945780abt {
    public static final Lazy<List<String>> LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(255));
    public final InterfaceC1421220myj LIZ;
    public final Activity LIZIZ;
    public final int LIZJ;
    public final Function1<JsBridgeManager, Unit> LIZLLL;
    public final HashSet<AbstractC1419370mvk> LJ;
    public final InterfaceC1413200mln LJFF;
    public final List<String> LJI;
    public JsBridge2 LJII;
    public JsBridge2IESSupport LJIIIIZZ;
    public InterfaceC1426560n7L LJIIIZ;

    public JsBridgeManager() {
        throw null;
    }

    @Override // X.InterfaceC945780abt
    public final List<String> LIZIZ() {
        return this.LJI;
    }

    @Override // X.InterfaceC945780abt
    public final Activity getActivity() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC945780abt
    public final InterfaceC1413200mln getContainer() {
        return this.LJFF;
    }

    /* JADX WARN: Type inference failed for: r0v408, types: [T, kotlin.Unit] */
    public final void LIZJ(Activity activity, final WebView webView, WebViewClient webViewClient, WebChromeClient webChromeClient) throws JSONException {
        JsBridge2 jsBridge2;
        Environment environmentCreateWith = JsBridge2.createWith(webView);
        environmentCreateWith.LJFF = activity;
        environmentCreateWith.setDataConverter(new IDataConverter() { // from class: X.0n9h
            @Override // com.bytedance.ies.web.jsbridge2.IDataConverter
            public final <T> String toRawData(T value) {
                String json;
                Intrinsics.checkNotNullParameter(value, "value");
                Class<?> cls = value.getClass();
                if (!Intrinsics.areEqual(cls, JsonObject.class) && !Intrinsics.areEqual(cls, JsonArray.class)) {
                    if (Intrinsics.areEqual(cls, String.class)) {
                        return value.toString();
                    }
                    if (value instanceof IResultModel) {
                        GsonBuilder gsonBuilder = C0E5W.LIZ;
                        gsonBuilder.registerTypeHierarchyAdapter(IResultCode.class, new ResultCodeEnumSerializer());
                        json = GsonProtectorUtils.toJson(gsonBuilder.create(), value);
                    } else {
                        json = GsonProtectorUtils.toJson(GsonHelper.get(), value);
                    }
                    Intrinsics.checkNotNull(json);
                    return json;
                }
                return value.toString();
            }

            @Override // com.bytedance.ies.web.jsbridge2.IDataConverter
            public final <T> T fromRawData(String data, Type type) {
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(type, "type");
                T t2 = (T) GsonProtectorUtils.fromJson(GsonHelper.get(), data, type);
                Intrinsics.checkNotNullExpressionValue(t2, "fromJson(...)");
                return t2;
            }
        });
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            environmentCreateWith.setMethodInvocationListener(new IMethodInvocationListener(webView) { // from class: X.0pXi
                public final SoftReference<WebView> LIZ;
                public final Map<String, Long> LIZIZ = new ConcurrentHashMap();
                public final boolean LIZJ = AnnieConfigSettingKeys.LIVE_HYBRID_USE_MONITOR_SAMPLE_RATE.LIZ().booleanValue();

                @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
                public final /* synthetic */ void onRejected(Js2JavaCall js2JavaCall, int i, Object obj) {
                    IMethodInvocationListener.CC.$default$onRejected(this, js2JavaCall, i, obj);
                }

                {
                    this.LIZ = new SoftReference<>(webView);
                }

                @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
                public final void onInvoked(String str, String str2) {
                    WebView webView2 = this.LIZ.get();
                    if (webView2 != null && !TextUtils.isEmpty(str2)) {
                        C1519830pXm c1519830pXm = new C1519830pXm();
                        c1519830pXm.LIZ = str2;
                        c1519830pXm.LIZIZ = 0;
                        c1519830pXm.LIZLLL = 0L;
                        if (((ConcurrentHashMap) this.LIZIZ).containsKey(str2)) {
                            c1519830pXm.LIZLLL = ((Long) ((ConcurrentHashMap) this.LIZIZ).get(str2)).longValue();
                        }
                        if (c1519830pXm.LIZLLL != 0) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            c1519830pXm.LJ = jCurrentTimeMillis;
                            c1519830pXm.LIZJ = jCurrentTimeMillis - c1519830pXm.LIZLLL;
                        }
                        if (this.LIZJ) {
                            WebViewMonitorHelper.getInstance().handleJSBInfo(webView2, C1519800pXj.LIZ(c1519830pXm));
                        } else {
                            C1GXE.LJII.handleJSBInfo(webView2, c1519830pXm);
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("methodName:");
                        sb.append(str2);
                        sb.append(" url = ");
                        sb.append(str);
                        ALogger.i("LiveMonitorJSBListener", StringBuilderCache.release(sb));
                    }
                }

                @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
                public final void onInvoked(String str, String str2, TimeLineEventSummary timeLineEventSummary) {
                    onInvoked(str, str2);
                }

                @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
                public final void onRejected(String str, String str2, int i) {
                    int i2;
                    WebView webView2 = this.LIZ.get();
                    if (webView2 != null && !TextUtils.isEmpty(str2)) {
                        C1519830pXm c1519830pXm = new C1519830pXm();
                        c1519830pXm.LIZ = str2;
                        int i3 = 3;
                        if (i != 1) {
                            if (i != 2) {
                                i2 = 3;
                            } else {
                                i2 = 2;
                            }
                        } else {
                            i2 = 1;
                        }
                        c1519830pXm.LIZIZ = i2;
                        c1519830pXm.LIZLLL = 0L;
                        if (((ConcurrentHashMap) this.LIZIZ).containsKey(str2)) {
                            c1519830pXm.LIZLLL = ((Long) ((ConcurrentHashMap) this.LIZIZ).get(str2)).longValue();
                        }
                        if (c1519830pXm.LIZLLL != 0) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            c1519830pXm.LJ = jCurrentTimeMillis;
                            c1519830pXm.LIZJ = jCurrentTimeMillis - c1519830pXm.LIZLLL;
                        }
                        if (this.LIZJ) {
                            WebViewMonitorHelper.getInstance().handleJSBInfo(webView2, C1519800pXj.LIZ(c1519830pXm));
                        } else {
                            C1GXE.LJII.handleJSBInfo(webView2, c1519830pXm);
                        }
                        C1517790pUU c1517790pUU = new C1517790pUU();
                        c1517790pUU.LIZIZ = str2;
                        if (i != 1) {
                            if (i == 2) {
                                i3 = 2;
                            }
                        } else {
                            i3 = 1;
                        }
                        c1517790pUU.LIZ = i3;
                        if (this.LIZJ) {
                            IWebViewMonitorHelper webViewMonitorHelper = WebViewMonitorHelper.getInstance();
                            JSBError jSBError = new JSBError();
                            jSBError.bridgeName = c1517790pUU.LIZIZ;
                            jSBError.errorActivity = null;
                            jSBError.errorCode = c1517790pUU.LIZ;
                            jSBError.errorMessage = null;
                            jSBError.errorUrl = null;
                            jSBError.eventType = null;
                            jSBError.isSync = 0;
                            webViewMonitorHelper.handleJSBError(webView2, jSBError);
                            return;
                        }
                        C1GXE.LJII.handleJSBError(webView2, c1517790pUU);
                    }
                }

                @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
                public final void onRejected(String str, String str2, int i, String str3) {
                    onRejected(str, str2, i);
                }

                @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
                public final void onRejected(String str, String str2, int i, String str3, TimeLineEventSummary timeLineEventSummary) {
                    onRejected(str, str2, i);
                }
            });
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        environmentCreateWith.setDebug(false);
        environmentCreateWith.setShouldFlattenData(true);
        InterfaceC1426560n7L interfaceC1426560n7L = this.LJIIIZ;
        if (interfaceC1426560n7L == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jsBridgeService");
            interfaceC1426560n7L = null;
        }
        environmentCreateWith.addSafeHost(interfaceC1426560n7L.getSafeHostList());
        environmentCreateWith.addMethodInvocationListener(new MonitorJSBListener(webView));
        if (C04Y3.LIZ.getValue().booleanValue()) {
            environmentCreateWith.addMethodInvocationListener(new C1519780pXh(new InterfaceC1426730n7c() { // from class: X.0n5U
                @Override // X.InterfaceC1426730n7c
                public final void LIZ(Map map) {
                    C2359291HGy.LIZLLL().sendLog("livesdk_live_jsbridge_call", map, new Object[0]);
                }
            }));
        }
        environmentCreateWith.setJsObjectName("ToutiaoJSBridge");
        environmentCreateWith.LJIIJJI = "webcast";
        JsBridge2 jsBridge2Build = environmentCreateWith.build();
        Intrinsics.checkNotNullExpressionValue(jsBridge2Build, "build(...)");
        this.LJII = jsBridge2Build;
        JsBridge2IESSupport jsBridge2IESSupportFrom = JsBridge2IESSupport.from(webView, LIZ());
        jsBridge2IESSupportFrom.LIZIZ.setBridgeScheme("bytedance");
        jsBridge2IESSupportFrom.LIZIZ.setWebViewClient(webViewClient);
        jsBridge2IESSupportFrom.LIZIZ.setWebChromeClient(webChromeClient);
        InterfaceC1426560n7L interfaceC1426560n7L2 = this.LJIIIZ;
        if (interfaceC1426560n7L2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jsBridgeService");
            interfaceC1426560n7L2 = null;
        }
        List<String> safeHostList = interfaceC1426560n7L2.getSafeHostList();
        jsBridge2IESSupportFrom.LIZIZ.setSafeHost(safeHostList);
        jsBridge2IESSupportFrom.LIZ.LJII.LIZIZ.LIZ.addAll(safeHostList);
        List<String> value = LJIIJ.getValue();
        jsBridge2IESSupportFrom.LIZIZ.setPublicFunc(value);
        jsBridge2IESSupportFrom.LIZ.LJII.LIZIZ.LIZIZ.addAll(value);
        Iterator<String> it = value.iterator();
        while (it.hasNext()) {
            AbstractC1520010pY4 abstractC1520010pY4 = (AbstractC1520010pY4) ((ConcurrentHashMap) jsBridge2IESSupportFrom.LIZLLL).get(it.next());
            if (abstractC1520010pY4 != null) {
                abstractC1520010pY4.a = PermissionGroup.PUBLIC;
            }
        }
        this.LJIIIIZZ = jsBridge2IESSupportFrom;
        if (C1425580n5l.LIZ.getValue().booleanValue() && (jsBridge2 = (JsBridge2) ((InterfaceC1429040nBL) ServiceManager.LJIIJ(InterfaceC1429040nBL.class)).LJJIJIIJI(activity, LIZ())) != null) {
            LIZ().LIZLLL(jsBridge2);
        }
        if (C1425570n5k.LIZ.getValue().booleanValue()) {
            ((InterfaceC1429040nBL) ServiceManager.LJIIJ(InterfaceC1429040nBL.class)).LIZ();
        }
        JsBridge2 jsBridge2LIZ = LIZ();
        JsBridge2IESSupport jsBridge2IESSupport = this.LJIIIIZZ;
        if (jsBridge2IESSupport == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_supportJsBridge");
            jsBridge2IESSupport = null;
        }
        jsBridge2LIZ.LJ = jsBridge2IESSupport;
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("getXTtToken", new C1418420muD()), TuplesKt.to("sendLogV3", new C921760Zz9()), TuplesKt.to("open_webview_action", new C1417040mrz()), TuplesKt.to("setBannerVisibility", new C1425440n5X()), TuplesKt.to("sendPokemon", new C1426240n6p()), TuplesKt.to("statusNotification", new C1417020mrx()), TuplesKt.to("resetHostVerify", new C1416990mru()), TuplesKt.to("saveLocalData", new C1416970mrs()), TuplesKt.to("openCashVerify", new C1416980mrt()), TuplesKt.to("addRedDot", new C1480070oVe()), TuplesKt.to("openPanel", new C1430630nDu()), TuplesKt.to("fansClubMsgGuide", new C1425430n5W()), TuplesKt.to("openFaceStickerPanel", new ShowStikerMethod()), TuplesKt.to("webcastBroadcast", new C1426200n6l()), TuplesKt.to("__getCurrentState", new C1426880n7r()), TuplesKt.to("GetMaixuRoomStatus", new C1713206gZ()), TuplesKt.to("getMaixuRoomStatus", new C1713206gZ()), TuplesKt.to("isInstalledApp", new C461750Hww()), TuplesKt.to("liveDownloadMedia", new C1430620nDt()), TuplesKt.to("bindSourceParams", new C269480AaV()), TuplesKt.to("reportStarEvent", new C1782106rg()), TuplesKt.to("shareScreen", ((ILiveShareService) ServiceManager.LJIIJ(ILiveShareService.class)).getShareScreenMethod()), TuplesKt.to("dismissFinishPage", new C297240BeB()), TuplesKt.to("reportAppLog", new C921760Zz9()));
        mapMutableMapOf.putAll(this.LIZ.LIZIZ(this.LJFF, this.LIZIZ, LIZ(), this));
        for (Map.Entry entry : mapMutableMapOf.entrySet()) {
            LJI((String) entry.getKey(), (BaseStatelessMethod) entry.getValue());
        }
        Map mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("openTimeSchedule", new BaseStatefulMethod.Provider() { // from class: X.0n6V
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1461110o14();
            }
        }), TuplesKt.to("community.liveAppointmentStatus", new BaseStatefulMethod.Provider() { // from class: X.0ajm
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C950620ajh();
            }
        }), TuplesKt.to("checkDesktopGuideCanShow", new BaseStatefulMethod.Provider() { // from class: X.0mnf
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
                if (iHostBusiness != null) {
                    return iHostBusiness.getCanShowMethod();
                }
                return null;
            }
        }), TuplesKt.to("ug.requestShowDesktopGuide", new BaseStatefulMethod.Provider() { // from class: X.0mnd
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
                if (iHostBusiness != null) {
                    return iHostBusiness.getRequestShowMethod();
                }
                return null;
            }
        }), TuplesKt.to("getContainerID", new BaseStatefulMethod.Provider() { // from class: X.0mlm
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1413170mlk(this.a.LJFF);
            }
        }), TuplesKt.to("canIUse", new BaseStatefulMethod.Provider() { // from class: X.0mji
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1411890mjg(this.a);
            }
        }), TuplesKt.to("changeVsCameraView", new BaseStatefulMethod.Provider() { // from class: X.0Bm4
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C0B2N();
            }
        }), TuplesKt.to("getCurrentCameraId", new BaseStatefulMethod.Provider() { // from class: X.0Bo9
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C303380Bo5();
            }
        }), TuplesKt.to("format.openSchema", new BaseStatefulMethod.Provider() { // from class: X.0mgK
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1409780mgH();
            }
        }), TuplesKt.to("format.sendLog", new BaseStatefulMethod.Provider() { // from class: X.0mkN
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1412290mkK();
            }
        }), TuplesKt.to("showPaidLiveTicketEditPage", new BaseStatefulMethod.Provider() { // from class: X.0n63
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new ShowPaidLiveTicketEditPageMethod();
            }
        }), TuplesKt.to("observeShakeMobile", new BaseStatefulMethod.Provider() { // from class: X.0n6T
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1507110pDG();
            }
        }), TuplesKt.to("openZmCert", new BaseStatefulMethod.Provider() { // from class: X.0mqA
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1415880mq7();
            }
        }), TuplesKt.to("openHostVerify", new BaseStatefulMethod.Provider() { // from class: X.0mnI
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new OpenVerifyMethod();
            }
        }), TuplesKt.to("liveLoading", new BaseStatefulMethod.Provider() { // from class: X.07LI
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C07LG();
            }
        }), TuplesKt.to("webcastAlertModal", new BaseStatefulMethod.Provider() { // from class: X.0n5x
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1456890nuG();
            }
        }), TuplesKt.to("alert", new BaseStatefulMethod.Provider() { // from class: X.0mpk
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1415620mph();
            }
        }), TuplesKt.to("alertCheckDialog", new BaseStatefulMethod.Provider() { // from class: X.0n5s
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1IE0();
            }
        }), TuplesKt.to("setFansStatus", new BaseStatefulMethod.Provider() { // from class: X.0mrd
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1416790mra();
            }
        }), TuplesKt.to("setAppointmentStatus", new BaseStatefulMethod.Provider() { // from class: X.0aTw
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C940740aTl();
            }
        }), TuplesKt.to("startAnimationEvent", new BaseStatefulMethod.Provider() { // from class: X.0779
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new AnonymousClass0771();
            }
        }), TuplesKt.to("preloadReplay", new BaseStatefulMethod.Provider() { // from class: X.0aDo
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C930800aDj();
            }
        }), TuplesKt.to("authorization", new BaseStatefulMethod.Provider() { // from class: X.0Bm2
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C300130Biq();
            }
        }), TuplesKt.to("commercialComponentOperation", new BaseStatefulMethod.Provider() { // from class: X.0n65
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1426810n7k();
            }
        }), TuplesKt.to("requestOrientationPermission", new BaseStatefulMethod.Provider() { // from class: X.0n5Y
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                JsBridge2 jsBridge22 = this.a.LJII;
                if (jsBridge22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_jsBridge2");
                    jsBridge22 = null;
                }
                return new C1507120pDH(jsBridge22);
            }
        }), TuplesKt.to("setMemoryByContainer", new BaseStatefulMethod.Provider() { // from class: X.0mhe
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1410600mhb();
            }
        }), TuplesKt.to("preDownloadGame", new BaseStatefulMethod.Provider() { // from class: X.0mkd
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1412470mkc();
            }
        }), TuplesKt.to("refreshActivityBannerNumber", new BaseStatefulMethod.Provider() { // from class: X.0mhs
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1410740mhp();
            }
        }), TuplesKt.to("setTitle", new BaseStatefulMethod.Provider() { // from class: X.0abv
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new BaseStatefulMethod<JSONObject, Object>(this.a.LJFF) { // from class: X.0abu
                    public final InterfaceC1413200mln a;

                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void onTerminate() {
                    }

                    {
                        this.a = interfaceC1413200mln;
                    }

                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(JSONObject jSONObject, CallContext context) {
                        JSONObject params = jSONObject;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        String strOptString = params.optString(MiPushMessage.KEY_TITLE);
                        InterfaceC1413200mln interfaceC1413200mln = this.a;
                        if (interfaceC1413200mln != null) {
                            Intrinsics.checkNotNull(strOptString);
                            interfaceC1413200mln.LIZIZ();
                        }
                        finishWithResult(null);
                    }
                };
            }
        }), TuplesKt.to("openTicketPriceInputPanel", new BaseStatefulMethod.Provider() { // from class: X.0mjW
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1411740mjR();
            }
        }), TuplesKt.to("createChatGroup", new BaseStatefulMethod.Provider() { // from class: X.0C2v
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C311450C2q();
            }
        }), TuplesKt.to("openFansGroupSettingDirect", new BaseStatefulMethod.Provider() { // from class: X.0mrm
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1416870mri();
            }
        }), TuplesKt.to("liveSaveHighlightVideo", new BaseStatefulMethod.Provider() { // from class: X.0n5u
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1430590nDq();
            }
        }), TuplesKt.to("adLiveUpdateFeed", new BaseStatefulMethod.Provider() { // from class: X.0mfu
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1409530mfs();
            }
        }), TuplesKt.to("sendAdLog", new BaseStatefulMethod.Provider() { // from class: X.0mmO
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1413530mmK();
            }
        }), TuplesKt.to("adInfo", new BaseStatefulMethod.Provider() { // from class: X.0n3E
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1423970n3A();
            }
        }), TuplesKt.to("sendThirdTrack", new BaseStatefulMethod.Provider() { // from class: X.0mna
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1414280mnX();
            }
        }), TuplesKt.to("openPaidRightsFullView", new BaseStatefulMethod.Provider() { // from class: X.06mw
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1751306mi();
            }
        }), TuplesKt.to("openPanelInRoom", new BaseStatefulMethod.Provider() { // from class: X.0mfq
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1409490mfo();
            }
        }), TuplesKt.to("imageToast", new BaseStatefulMethod.Provider() { // from class: X.0mgm
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1410060mgj();
            }
        }), TuplesKt.to("openAnchorShowAddDialog", new BaseStatefulMethod.Provider() { // from class: X.0mk1
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1412060mjx();
            }
        }), TuplesKt.to("getClientSetting", new BaseStatefulMethod.Provider() { // from class: X.0mqz
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1416350mqs();
            }
        }), TuplesKt.to("openAnchorInputDialog", new BaseStatefulMethod.Provider() { // from class: X.0mfZ
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1409270mfS();
            }
        }), TuplesKt.to("openAnchorShowAddDialog", new BaseStatefulMethod.Provider() { // from class: X.0mk2
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1412060mjx();
            }
        }), TuplesKt.to("showToast", new BaseStatefulMethod.Provider() { // from class: X.0n17
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1422670n14();
            }
        }), TuplesKt.to("sendCommerceEvent", new BaseStatefulMethod.Provider() { // from class: X.0Bp8
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C303990Bp4();
            }
        }), TuplesKt.to("live.operateInteractPlugin", new BaseStatefulMethod.Provider() { // from class: X.0n3p
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1424340n3l();
            }
        }), TuplesKt.to("showCarnivalTrayContent", new BaseStatefulMethod.Provider() { // from class: X.06gm
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return ((IBarrageService) ServiceManager.LJIIJ(IBarrageService.class)).createShowCarnivalTrayContentMethod();
            }
        }), TuplesKt.to("showCarnivalRedPacketEgg", new BaseStatefulMethod.Provider() { // from class: X.06go
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return ((IBarrageService) ServiceManager.LJIIJ(IBarrageService.class)).createShowCarnivalRedPacketEggMethod();
            }
        }), TuplesKt.to("imageRecognition", new BaseStatefulMethod.Provider() { // from class: X.0n5c
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return ((IImageRecognitionService) ServiceManager.LJIIJ(IImageRecognitionService.class)).createImageRecognitionMethod();
            }
        }), TuplesKt.to("createActor", new BaseStatefulMethod.Provider() { // from class: X.0n5e
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return ((IVirtualInteractService) ServiceManager.LJIIJ(IVirtualInteractService.class)).getCreateActorMethod();
            }
        }), TuplesKt.to("interactionCommand", new BaseStatefulMethod.Provider() { // from class: X.0n5g
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return ((IVirtualInteractService) ServiceManager.LJIIJ(IVirtualInteractService.class)).getInteractionCommandMethod();
            }
        }), TuplesKt.to("getStarInfo", new BaseStatefulMethod.Provider() { // from class: X.0n6Q
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C302610Bmq();
            }
        }), TuplesKt.to("openExplainCardSettingDialog", new BaseStatefulMethod.Provider() { // from class: X.0mjZ
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1411800mjX();
            }
        }), TuplesKt.to("notifyClearMountData", new BaseStatefulMethod.Provider() { // from class: X.0mnA
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1414030mn8();
            }
        }), TuplesKt.to("getPersonCardInfo", new BaseStatefulMethod.Provider() { // from class: X.0n6B
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1425850n6C();
            }
        }), TuplesKt.to("getStarInfo", new BaseStatefulMethod.Provider() { // from class: X.0n6R
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C302610Bmq();
            }
        }), TuplesKt.to("showAnchorColumnPosterDialog", new BaseStatefulMethod.Provider() { // from class: X.0mgR
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1409830mgM();
            }
        }), TuplesKt.to("openLiveEffectPanel", new BaseStatefulMethod.Provider() { // from class: X.0n5H
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new OpenLiveEffectPanelMethod();
            }
        }), TuplesKt.to("updateLivePanelEffect", new BaseStatefulMethod.Provider() { // from class: X.0n3j
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1424240n3b();
            }
        }), TuplesKt.to("checkEffectInUsed", new BaseStatefulMethod.Provider() { // from class: X.0n2O
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1423450n2K();
            }
        }), TuplesKt.to("live.openLiveEffectSelectPanel", new BaseStatefulMethod.Provider() { // from class: X.0mlV
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1412990mlS();
            }
        }), TuplesKt.to("live.getLiveEffectInfo", new BaseStatefulMethod.Provider() { // from class: X.0n2A
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1423320n27();
            }
        }), TuplesKt.to("live.updateNotifyGiftMessageChannel", new BaseStatefulMethod.Provider() { // from class: X.0msX
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1417350msU();
            }
        }), TuplesKt.to("closeAnchorStatusCenterPanel", new BaseStatefulMethod.Provider() { // from class: X.0Bly
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C287300B7t();
            }
        }), TuplesKt.to("checkAnchorEffectInUsed", new BaseStatefulMethod.Provider() { // from class: X.0n2S
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1423500n2P();
            }
        }), TuplesKt.to("canLoadFromLoki", new BaseStatefulMethod.Provider() { // from class: X.0n5z
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1438190nQ6();
            }
        }), TuplesKt.to("live.getInteractToolInfo", new BaseStatefulMethod.Provider() { // from class: X.0n4a
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1424790n4U();
            }
        }), TuplesKt.to("getRevenueLotteryLogParams", new BaseStatefulMethod.Provider() { // from class: X.0n61
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C0CH9();
            }
        }), TuplesKt.to("getDynamicSettings", new BaseStatefulMethod.Provider() { // from class: X.0aSP
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C939870aSM();
            }
        }), TuplesKt.to("getVisualEventTrackingEditor", new BaseStatefulMethod.Provider() { // from class: X.0n67
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1428830nB0();
            }
        }), TuplesKt.to("getVisualEventTrackingSettings", new BaseStatefulMethod.Provider() { // from class: X.0n69
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new GetVisualEventTrackingSettingsMethod();
            }
        }), TuplesKt.to("paidPreviewVisibilityOptions", new BaseStatefulMethod.Provider() { // from class: X.0mlG
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).getPaidPreviewVisibilityOptionsMethod();
            }
        }), TuplesKt.to("setMessageBoardData", new BaseStatefulMethod.Provider() { // from class: X.0n6J
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1426780n7h();
            }
        }), TuplesKt.to("openVSMessageBoardInputPanel", new BaseStatefulMethod.Provider() { // from class: X.0n6L
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1427070n8A();
            }
        }), TuplesKt.to("getMessageBoardData", new BaseStatefulMethod.Provider() { // from class: X.0n6N
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1615950s2o();
            }
        }), TuplesKt.to("streamBottomOffset", new BaseStatefulMethod.Provider() { // from class: X.0msb
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1417390msY();
            }
        }), TuplesKt.to("getMuteStatus", new BaseStatefulMethod.Provider() { // from class: X.0mp9
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1415250mp6();
            }
        }), TuplesKt.to("getLiveFoldState", new BaseStatefulMethod.Provider() { // from class: X.0PDl
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C0PDM();
            }
        }), TuplesKt.to("getCurrentDegradeInfo", new BaseStatefulMethod.Provider() { // from class: X.0mou
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1415100mor();
            }
        }), TuplesKt.to("requestPinWidget", new BaseStatefulMethod.Provider() { // from class: X.0mgX
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1409910mgU();
            }
        }), TuplesKt.to("checkWidgetInstallation", new BaseStatefulMethod.Provider() { // from class: X.0Bmo
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C302540Bmj();
            }
        }), TuplesKt.to("closeShelfManagementPage", new BaseStatefulMethod.Provider() { // from class: X.0Bm0
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C301880Blf();
            }
        }), TuplesKt.to("adTrackInfoFromCid", new BaseStatefulMethod.Provider() { // from class: X.0BmI
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C302210BmC();
            }
        }), TuplesKt.to("gcpLoadPerfAddExtraParams", new BaseStatefulMethod.Provider() { // from class: X.0mkJ
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1412250mkG();
            }
        }), TuplesKt.to("gcpLoadPerfFinishLoadWithError", new BaseStatefulMethod.Provider() { // from class: X.0mj9
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1411530mj6();
            }
        }), TuplesKt.to("gcpLoadPerfLoad", new BaseStatefulMethod.Provider() { // from class: X.0mjG
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1411600mjD();
            }
        }), TuplesKt.to("shareItem", new BaseStatefulMethod.Provider() { // from class: X.0n6Y
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1426090n6a();
            }
        }), TuplesKt.to("urgeGiftSend", new BaseStatefulMethod.Provider() { // from class: X.0PKt
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C647360PKp();
            }
        }), TuplesKt.to("openLiveMicroApp", new BaseStatefulMethod.Provider() { // from class: X.0mkY
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1412390mkU();
            }
        }), TuplesKt.to("sendLiveMicroAppLog", new BaseStatefulMethod.Provider() { // from class: X.0mka
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1412380mkT();
            }
        }), TuplesKt.to("live.startDiscoveryService", new BaseStatefulMethod.Provider() { // from class: X.0n1z
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1423200n1v();
            }
        }), TuplesKt.to("live.stopDiscoveryService", new BaseStatefulMethod.Provider() { // from class: X.0BpJ
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C304100BpF();
            }
        }));
        mapMutableMapOf2.putAll(this.LIZ.LIZ(this.LJFF, this.LIZIZ, LIZ(), this));
        for (Map.Entry entry2 : mapMutableMapOf2.entrySet()) {
            LJFF((String) entry2.getKey(), (BaseStatefulMethod.Provider) entry2.getValue());
        }
        Activity activity2 = this.LIZIZ;
        final int i = this.LIZJ;
        Intrinsics.checkNotNullParameter(activity2, "activity");
        final XContextProviderFactory xContextProviderFactory = new XContextProviderFactory();
        xContextProviderFactory.registerWeakHolder(Context.class, activity2);
        xContextProviderFactory.registerHolder(INameSpaceProvider.class, new INameSpaceProvider() { // from class: X.0n6X
            @Override // com.bytedance.ies.xbridge.api.INameSpaceProvider
            public final String getNameSpace() {
                return "DEFAULT";
            }
        });
        xContextProviderFactory.registerHolder(XBridgeMethod.JsEventDelegate.class, new XBridgeMethod.JsEventDelegate() { // from class: X.0n7Y
            @Override // com.bytedance.ies.xbridge.XBridgeMethod.JsEventDelegate
            public final void sendJsEvent(String eventName, XReadableMap xReadableMap) {
                JSONObject jSONObject;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                if (xReadableMap == null || (jSONObject = XReadableJSONUtils.INSTANCE.xReadableMapToJSONObject(xReadableMap)) == null) {
                    jSONObject = new JSONObject();
                }
                this.LIZ().LJI(eventName, jSONObject);
            }
        });
        xContextProviderFactory.registerHolder(IContainerIDProvider.class, new IContainerIDProvider() { // from class: X.0n5a
            @Override // com.bytedance.ies.xbridge.api.IContainerIDProvider
            public final String provideContainerID() {
                String containerId;
                InterfaceC1413200mln container = this.getContainer();
                if (container == null || (containerId = container.getContainerId()) == null) {
                    return this.LIZ().toString();
                }
                return containerId;
            }
        });
        C1157604Xz.LIZ(XPublishEventMethod.class);
        C1157604Xz.LIZ(XSubscribeEventMethod.class);
        C1157604Xz.LIZ(XUnsubscribeEventMethod.class);
        C1157504Xy.LIZIZ();
        Map<String, BaseStatefulMethod.Provider> dynamicXBridge = XBridgeMixManager.INSTANCE.getDynamicXBridge();
        if (dynamicXBridge != null) {
            for (Map.Entry<String, BaseStatefulMethod.Provider> entry3 : dynamicXBridge.entrySet()) {
                LJFF(entry3.getKey(), entry3.getValue());
            }
        }
        XBridgeRegister xBridgeRegister = new XBridgeRegister();
        Iterator<Class<? extends Object>> it2 = C1157604Xz.LIZ.iterator();
        while (it2.hasNext()) {
            Class<? extends Object> next = it2.next();
            Intrinsics.checkNotNull(next, "null cannot be cast to non-null type java.lang.Class<out com.bytedance.ies.xbridge.XBridgeMethod>");
            final XBridgeMethod xBridgeMethod = (XBridgeMethod) next.newInstance();
            xBridgeRegister.LIZJ(new InterfaceC1426230n6o() { // from class: X.0n5o
                @Override // X.InterfaceC1426230n6o
                public final XBridgeMethod provideMethod() {
                    xBridgeMethod.setProviderFactory(xContextProviderFactory);
                    XBridgeMethod xBridgeMethod2 = xBridgeMethod;
                    Intrinsics.checkNotNull(xBridgeMethod2);
                    return xBridgeMethod2;
                }
            }, xBridgeMethod.getName());
        }
        for (final Map.Entry<String, InterfaceC1426230n6o> entry4 : xBridgeRegister.LIZ().entrySet()) {
            final String key = entry4.getKey();
            LJFF(key, new BaseStatefulMethod.Provider() { // from class: X.0n5Z
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    final String str = key;
                    final Map.Entry<String, InterfaceC1426230n6o> entry5 = entry4;
                    final int i2 = i;
                    return new BaseStatefulMethod<JSONObject, JSONObject>() { // from class: X.0n83
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                        public final void onTerminate() {
                            entry5.getValue().provideMethod().release();
                        }

                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                        public final void invoke(JSONObject jSONObject, CallContext context) throws JSONException {
                            XBridgePlatformType xBridgePlatformType;
                            JSONObject params = jSONObject;
                            Intrinsics.checkNotNullParameter(params, "params");
                            Intrinsics.checkNotNullParameter(context, "context");
                            if (entry5.getValue().provideMethod() instanceof XCoreBridgeMethod) {
                                XBridgeMethod xBridgeMethodProvideMethod = entry5.getValue().provideMethod();
                                Intrinsics.checkNotNull(xBridgeMethodProvideMethod, "null cannot be cast to non-null type com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod");
                                XContextProviderFactory contextProviderFactory = ((XCoreBridgeMethod) xBridgeMethodProvideMethod).getContextProviderFactory();
                                if (contextProviderFactory != null) {
                                    contextProviderFactory.registerWeakHolder(CallContext.class, context);
                                }
                            }
                            params.put("func", str);
                            XBridgeMethod xBridgeMethodProvideMethod2 = entry5.getValue().provideMethod();
                            C1507500pDt c1507500pDt = new C1507500pDt(params);
                            XBridgeMethod.Callback callback = new XBridgeMethod.Callback() { // from class: X.01kS
                                @Override // com.bytedance.ies.xbridge.XBridgeMethod.Callback
                                public final void invoke(Map<String, Object> data) {
                                    Intrinsics.checkNotNullParameter(data, "data");
                                    Object obj = data.get("data");
                                    if (obj instanceof Map) {
                                        finishWithResult(new JSONObject((Map) obj));
                                    } else {
                                        finishWithResult(new JSONObject(data));
                                    }
                                }
                            };
                            if (i2 == 2) {
                                xBridgePlatformType = XBridgePlatformType.LYNX;
                            } else {
                                xBridgePlatformType = XBridgePlatformType.WEB;
                            }
                            xBridgeMethodProvideMethod2.handle(c1507500pDt, callback, xBridgePlatformType);
                        }
                    };
                }
            });
        }
        C1410900mi5 c1410900mi5 = new C1410900mi5(LIZ(), null);
        LJFF("connectLongLink", new C1409310mfW(c1410900mi5));
        LJFF("disconnectLongLink", new C1409320mfX(c1410900mi5));
        LJFF("registerLongLinkMessageType", new C1412930mlM(c1410900mi5));
        ExternalJsBridgeMethodInjector.LIZ.getClass();
        Iterator it3 = ((CopyOnWriteArrayList) ExternalJsBridgeMethodInjector.LIZIZ).iterator();
        while (it3.hasNext()) {
            for (Map.Entry entry5 : ((Map) ((Function0) it3.next()).invoke()).entrySet()) {
                LJI((String) entry5.getKey(), (BaseStatelessMethod) entry5.getValue());
            }
        }
        ExternalJsBridgeMethodInjector.LIZ.getClass();
        Iterator it4 = ((CopyOnWriteArrayList) ExternalJsBridgeMethodInjector.LIZJ).iterator();
        while (it4.hasNext()) {
            for (Map.Entry entry6 : ((Map) ((Function0) it4.next()).invoke()).entrySet()) {
                LJFF((String) entry6.getKey(), (BaseStatefulMethod.Provider) entry6.getValue());
            }
        }
        ExternalJsBridgeMethodInjector.LIZ.getClass();
        Iterator it5 = ((CopyOnWriteArrayList) ExternalJsBridgeMethodInjector.LJ).iterator();
        while (it5.hasNext()) {
            for (Map.Entry entry7 : ((Map) ((Function0) it5.next()).invoke()).entrySet()) {
                LJ((String) entry7.getKey(), (IJavaMethod) entry7.getValue());
            }
        }
        InterfaceC1426560n7L interfaceC1426560n7L3 = this.LJIIIZ;
        if (interfaceC1426560n7L3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jsBridgeService");
            interfaceC1426560n7L3 = null;
        }
        for (AbstractC1419370mvk abstractC1419370mvk : interfaceC1426560n7L3.getFactoryCollection()) {
            this.LJ.add(abstractC1419370mvk);
            Iterator<T> it6 = abstractC1419370mvk.LJII(this).entrySet().iterator();
            while (it6.hasNext()) {
                Map.Entry entry8 = (Map.Entry) it6.next();
                LJI((String) entry8.getKey(), (BaseStatelessMethod) entry8.getValue());
            }
            Iterator<T> it7 = abstractC1419370mvk.LJ(this).entrySet().iterator();
            while (it7.hasNext()) {
                Map.Entry entry9 = (Map.Entry) it7.next();
                LJFF((String) entry9.getKey(), (BaseStatefulMethod.Provider) entry9.getValue());
            }
            Iterator<T> it8 = abstractC1419370mvk.LIZIZ(this).entrySet().iterator();
            while (it8.hasNext()) {
                Map.Entry entry10 = (Map.Entry) it8.next();
                LJ((String) entry10.getKey(), (IJavaMethod) entry10.getValue());
            }
        }
    }

    @Override // X.InterfaceC945780abt
    public final JsBridge2 LIZ() {
        JsBridge2 jsBridge2 = this.LJII;
        if (jsBridge2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_jsBridge2");
            return null;
        }
        return jsBridge2;
    }

    public final void LJ(String name, IJavaMethod method) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        JsBridge2IESSupport jsBridge2IESSupport = this.LJIIIIZZ;
        if (jsBridge2IESSupport == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_supportJsBridge");
            jsBridge2IESSupport = null;
        }
        jsBridge2IESSupport.registerJavaMethod(name, method);
        ((ArrayList) this.LJI).add(name);
    }

    public final void LJFF(String name, BaseStatefulMethod.Provider provider) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(provider, "provider");
        LIZ().LJ(name, provider);
        ((ArrayList) this.LJI).add(name);
    }

    public final <P, R> void LJI(String name, BaseStatelessMethod<P, R> method) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        LIZ().LJFF(name, method);
        ((ArrayList) this.LJI).add(name);
    }

    @Override // X.InterfaceC945780abt
    public final <T> void sendJsEvent(String name, T data) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(data, "data");
        if (!LIZ().LJFF) {
            LIZ().LJI(name, data);
        }
    }

    public final void LIZLLL(Activity activity, final AbstractBridge abstractBridge) {
        AbstractC1520060pY9 abstractC1520060pY9 = new AbstractC1520060pY9() { // from class: X.0n5p
            @Override // X.AbstractC1520060pY9
            public final View LIZIZ() {
                return abstractBridge.getHybridView();
            }
        };
        C1520300pYX c1520300pYX = JsBridge2.LJI;
        Environment environment = new Environment(abstractC1520060pY9);
        environment.LJFF = activity;
        environment.LIZJ = abstractBridge;
        environment.setDebug(false);
        environment.setShouldFlattenData(true);
        environment.setJsObjectName("ToutiaoJSBridge");
        InterfaceC1426560n7L interfaceC1426560n7L = this.LJIIIZ;
        if (interfaceC1426560n7L == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jsBridgeService");
            interfaceC1426560n7L = null;
        }
        environment.addSafeHost(interfaceC1426560n7L.getSafeHostList());
        if (C04Y3.LIZ.getValue().booleanValue()) {
            environment.addMethodInvocationListener(new C1519780pXh(new InterfaceC1426730n7c() { // from class: X.0n5V
                @Override // X.InterfaceC1426730n7c
                public final void LIZ(Map map) {
                    C2359291HGy.LIZLLL().sendLog("livesdk_live_jsbridge_call", map, new Object[0]);
                }
            }));
        }
        environment.setDataConverter(new IDataConverter() { // from class: X.0n9i
            @Override // com.bytedance.ies.web.jsbridge2.IDataConverter
            public final <T> String toRawData(T value) {
                String json;
                Intrinsics.checkNotNullParameter(value, "value");
                Class<?> cls = value.getClass();
                if (!Intrinsics.areEqual(cls, JsonObject.class) && !Intrinsics.areEqual(cls, JsonArray.class)) {
                    if (Intrinsics.areEqual(cls, String.class)) {
                        return value.toString();
                    }
                    if (value instanceof IResultModel) {
                        GsonBuilder gsonBuilder = C0E5W.LIZ;
                        gsonBuilder.registerTypeHierarchyAdapter(IResultCode.class, new ResultCodeEnumSerializer());
                        json = GsonProtectorUtils.toJson(gsonBuilder.create(), value);
                    } else {
                        json = GsonProtectorUtils.toJson(GsonHelper.get(), value);
                    }
                    Intrinsics.checkNotNull(json);
                    return json;
                }
                return value.toString();
            }

            @Override // com.bytedance.ies.web.jsbridge2.IDataConverter
            public final <T> T fromRawData(String data, Type type) {
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(type, "type");
                T t2 = (T) GsonProtectorUtils.fromJson(GsonHelper.get(), data, type);
                Intrinsics.checkNotNullExpressionValue(t2, "fromJson(...)");
                return t2;
            }
        });
        environment.enablePermissionCheck(false);
        environment.LJIIJJI = "webcast";
        JsBridge2 jsBridge2Build = environment.build();
        Intrinsics.checkNotNullExpressionValue(jsBridge2Build, "build(...)");
        this.LJII = jsBridge2Build;
        JsBridge2IESSupport jsBridge2IESSupportFrom = JsBridge2IESSupport.from(null, LIZ());
        Intrinsics.checkNotNullExpressionValue(jsBridge2IESSupportFrom, "from(...)");
        this.LJIIIIZZ = jsBridge2IESSupportFrom;
        if (C1425570n5k.LIZ.getValue().booleanValue()) {
            ((InterfaceC1429040nBL) ServiceManager.LJIIJ(InterfaceC1429040nBL.class)).LIZ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public JsBridgeManager(InterfaceC1421220myj interfaceC1421220myj, Activity activity, int i, Function1<? super JsBridgeManager, Unit> function1) {
        this.LIZ = interfaceC1421220myj;
        this.LIZIZ = activity;
        this.LIZJ = i;
        this.LIZLLL = function1;
        this.LJ = new HashSet<>();
        new WeakReference(this.LIZIZ);
        this.LJI = new ArrayList();
        BrowserServiceImpl.Companion.getClass();
        InterfaceC1426560n7L interfaceC1426560n7L = ((C1455140nrR) BrowserServiceImpl.diComponent).LIZ().LIZ.LIZJ.get();
        Intrinsics.checkNotNullParameter(interfaceC1426560n7L, "<set-?>");
        this.LJIIIZ = interfaceC1426560n7L;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public JsBridgeManager(InterfaceC1421220myj middlewareJsBridgeManager, InterfaceC1413200mln container, AbstractBridge bridgeImpl, int i, Function1<? super JsBridgeManager, Unit> onRelease) {
        Intrinsics.checkNotNullParameter(middlewareJsBridgeManager, "middlewareJsBridgeManager");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(bridgeImpl, "bridgeImpl");
        Intrinsics.checkNotNullParameter(onRelease, "onRelease");
        Activity currentActivity = container.getCurrentActivity();
        this(middlewareJsBridgeManager, currentActivity, i, onRelease);
        this.LJFF = container;
        LIZLLL(currentActivity, bridgeImpl);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public JsBridgeManager(InterfaceC1421220myj middlewareJsBridgeManager, InterfaceC1413200mln container, WebView webView, WebViewClient webViewClient, WebChromeClient webChromeClient, int i, Function1<? super JsBridgeManager, Unit> onRelease) throws JSONException {
        Intrinsics.checkNotNullParameter(middlewareJsBridgeManager, "middlewareJsBridgeManager");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(webViewClient, "webViewClient");
        Intrinsics.checkNotNullParameter(webChromeClient, "webChromeClient");
        Intrinsics.checkNotNullParameter(onRelease, "onRelease");
        Activity currentActivity = container.getCurrentActivity();
        this(middlewareJsBridgeManager, currentActivity, i, onRelease);
        this.LJFF = container;
        LIZJ(currentActivity, webView, webViewClient, webChromeClient);
    }
}
