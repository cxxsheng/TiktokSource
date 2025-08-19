package X;

import O.O;
import android.app.Activity;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bridge.BridgeConfig;
import com.bytedance.sdk.bridge.BridgeManager;
import com.bytedance.sdk.bridge.BridgeParamInfo;
import com.bytedance.sdk.bridge.Logger;
import com.bytedance.sdk.bridge.js.JsBridgeManager;
import com.bytedance.sdk.bridge.js.delegate.JsCallInterceptor;
import com.bytedance.sdk.bridge.js.spec.JsBridgeContext;
import com.bytedance.sdk.bridge.js.webview.IWebView;
import com.bytedance.sdk.bridge.model.BridgeResult;
import com.bytedance.sdk.bridge.monitor.BridgeMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pUI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1517670pUI {
    public static final String LIZ;
    public static final String LIZIZ;
    public static final TransmitHandler LIZJ;
    public static final String LIZLLL;
    public static final WeakHashMap<WebView, C0WAL> LJ;

    static {
        String schema;
        StringBuilder sb = StringBuilderCache.get();
        BridgeConfig bridgeConfig = BridgeManager.INSTANCE.getBridgeConfig();
        if (bridgeConfig == null || (schema = bridgeConfig.getSchema()) == null) {
            schema = "nativeapp";
        }
        sb.append(schema);
        sb.append("://");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append("dispatch_message/");
        LIZ = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append("private/setresult/");
        LIZIZ = StringBuilderCache.release(sb3);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "JsBridgeDelegate_<clinit>_mainHander");
        LIZJ = transmitHandler;
        LIZLLL = "event";
        LJ = new WeakHashMap<>();
    }

    public static C0WAL LIZ(WebView webView) throws JSONException {
        C0WAL c0wal;
        try {
            c0wal = LJ.get(webView);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.br.js.del.JsBridgeDelegate", "getWebViewWrapper", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getWebViewWrapper exception ");
                sb.append(Log.getStackTraceString(e));
                jSONObject2.put("error_msg", StringBuilderCache.release(sb));
                jSONObject2.put("error_code", 1);
                jSONObject2.put("event_type", "getWebViewWrapper");
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sd.br.js.del.JsBridgeDelegate", "getWebViewWrapper", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            BridgeMonitor.INSTANCE.monitorEvent(1, "getWebViewWrapper", jSONObject, jSONObject2, null);
            c0wal = null;
        }
        if (c0wal instanceof C0WAL) {
            Logger.INSTANCE.d("JsBridgeDelegate", "getWebViewWrapper webViewWrapperContainer contains.");
            return c0wal;
        }
        Logger.INSTANCE.d("JsBridgeDelegate", "getWebViewWrapper webViewWrapperContainer not contains.");
        C0WAL c0wal2 = new C0WAL(webView);
        LJ.put(webView, c0wal2);
        return c0wal2;
    }

    public static List LJIIIIZZ(IWebView iWebView, String str) throws JSONException {
        if (StringsKt__StringsJVMKt.startsWith$default(str, LIZ, false, 2, null)) {
            LIZJ(iWebView, "javascript:if(window.JSBridge && window.JSBridge._fetchQueue){ JSBridge._fetchQueue()} else if (window.Native2JSBridge && window.Native2JSBridge._fetchQueue){Native2JSBridge._fetchQueue()}", null);
            return null;
        }
        String str2 = LIZIZ;
        if (!StringsKt__StringsJVMKt.startsWith$default(str, str2, false, 2, null)) {
            return null;
        }
        int length = str2.length();
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, '&', length, false, 4, (Object) null);
        if (iIndexOf$default > 0) {
            if (str != null) {
                String strSubstring = str.substring(length, iIndexOf$default);
                Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                String strSubstring2 = str.substring(iIndexOf$default + 1);
                Intrinsics.checkExpressionValueIsNotNull(strSubstring2, "(this as java.lang.String).substring(startIndex)");
                if (Intrinsics.areEqual(strSubstring, "SCENE_FETCHQUEUE") && strSubstring2.length() > 0) {
                    try {
                        byte[] bArrDecode = Base64.decode(strSubstring2, 2);
                        Intrinsics.checkExpressionValueIsNotNull(bArrDecode, "Base64.decode(msg, Base64.NO_WRAP)");
                        JSONArray jSONArray = new JSONArray(new String(bArrDecode, Charsets.UTF_8));
                        int length2 = jSONArray.length();
                        ArrayList arrayList = new ArrayList();
                        for (int i = 0; i < length2; i++) {
                            JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                            String func = jSONObject.optString("func");
                            String strOptString = jSONObject.optString("__msg_type");
                            if (!TextUtils.isEmpty(strOptString) && !Intrinsics.areEqual(LIZLLL, strOptString) && !TextUtils.isEmpty(func)) {
                                Intrinsics.checkExpressionValueIsNotNull(func, "func");
                                arrayList.add(new C1516070pRi(jSONObject, func));
                            }
                        }
                        return arrayList;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.sd.br.js.del.JsBridgeDelegate", "parseJsbridgeSchema", "java/lang/Exception", ProfileManager.VERSION);
                        return null;
                    }
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
        }
        return null;
    }

    public static boolean LIZIZ(IWebView iWebView, String str, Lifecycle lifecycle) {
        Logger.INSTANCE.d("JsBridgeDelegate", O.C(" handleSchema url = ", str));
        try {
            if (!StringsKt__StringsJVMKt.startsWith$default(str, LIZ, false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str, LIZIZ, false, 2, null)) {
                return false;
            }
            List listLJIIIIZZ = LJIIIIZZ(iWebView, str);
            if (listLJIIIIZZ != null) {
                Iterator it = listLJIIIIZZ.iterator();
                while (it.hasNext()) {
                    LIZLLL(iWebView, (C1516070pRi) it.next(), lifecycle);
                }
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.br.js.del.JsBridgeDelegate", "hsc", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public static void LIZLLL(IWebView iWebView, C1516070pRi c1516070pRi, Lifecycle lifecycle) {
        if (c1516070pRi.LIZIZ != null) {
            Logger logger = Logger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onJsbridgeRequest - ");
            sb.append(c1516070pRi.LIZIZ);
            logger.d("JsBridgeDelegate", StringBuilderCache.release(sb));
            LinkedBlockingDeque<JsCallInterceptor> linkedBlockingDeque = C1509910pHm.LIZ;
            String str = c1516070pRi.LIZIZ;
            JSONObject jSONObject = c1516070pRi.LIZJ;
            JsBridgeContext jsBridgeContext = new JsBridgeContext(iWebView, c1516070pRi.LIZ, "");
            Iterator<JsCallInterceptor> it = C1509910pHm.LIZ.iterator();
            while (it.hasNext()) {
                if (it.next().LIZ(str, jSONObject, jsBridgeContext)) {
                    return;
                }
            }
            ConcurrentHashMap<String, List<C1517730pUO>> concurrentHashMap = C1517690pUK.LIZ;
            String str2 = c1516070pRi.LIZIZ;
            if (str2 == null) {
                Intrinsics.throwNpe();
            }
            JSONObject jSONObject2 = c1516070pRi.LIZJ;
            C1517690pUK.LJI.post(new RunnableC1517680pUJ(lifecycle, new JsBridgeContext(iWebView, c1516070pRi.LIZ, ""), str2, jSONObject2));
        }
    }

    public static void LJII(final IWebView iWebView, JSONObject jSONObject, final InterfaceC1512130pLM interfaceC1512130pLM) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("javascript:if(window.JSBridge && window.JSBridge._handleMessageFromApp){ ");
        sb.append("window.JSBridge && window.JSBridge._handleMessageFromApp(");
        sb.append(jSONObject);
        sb.append(')');
        sb.append("} else if(window.Native2JSBridge && window.Native2JSBridge._handleMessageFromApp){ ");
        sb.append("window.Native2JSBridge && window.Native2JSBridge._handleMessageFromApp(");
        sb.append(jSONObject);
        sb.append(')');
        sb.append("}");
        final String strRelease = StringBuilderCache.release(sb);
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
            Intrinsics.checkExpressionValueIsNotNull(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "Looper.getMainLooper()");
            if (Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper), ThreadMethodProxy.currentThread())) {
                LIZJ(iWebView, strRelease, interfaceC1512130pLM);
                return;
            }
        }
        LIZJ.post(new Runnable(strRelease, interfaceC1512130pLM) { // from class: X.0pLW
            public CallbackRunnable _d_p;
            public final /* synthetic */ String b;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String str = C1517670pUI.LIZ;
                C1517670pUI.LIZJ(this.a, this.b, null);
            }
        });
    }

    public static void LIZJ(IWebView iWebView, final String str, final InterfaceC1512130pLM interfaceC1512130pLM) throws JSONException {
        try {
            if (iWebView instanceof C0WAL) {
                iWebView.evaluateJavascript(str, new ValueCallback<String>(interfaceC1512130pLM, str) { // from class: X.0pUG
                    public final /* synthetic */ String LIZ;

                    {
                        this.LIZ = str;
                    }

                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(String str2) throws JSONException {
                        String str3 = str2;
                        Logger logger = Logger.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("loadUrl = ");
                        sb.append(str3);
                        logger.d("JsBridgeDelegate", StringBuilderCache.release(sb));
                        if (!TextUtils.isEmpty(str3) && !TextUtils.equals("null", str3)) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("error_msg", str3);
                            jSONObject.put("error_url", this.LIZ);
                            jSONObject.put("error_code", 2);
                            jSONObject.put("event_type", "loadUrl");
                            BridgeMonitor.INSTANCE.monitorEvent(2, "loadUrl", new JSONObject(), jSONObject, null);
                        }
                    }
                });
            } else {
                iWebView.evaluateJavascript(str, null);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.br.js.del.JsBridgeDelegate", "lour", "java/lang/Throwable", ProfileManager.VERSION);
            if (!(th instanceof IllegalStateException)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            Unit.INSTANCE.toString();
            try {
                iWebView.loadUrl(str);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.sd.br.js.del.JsBridgeDelegate", "lour", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                String string = Unit.INSTANCE.toString();
                if (interfaceC1512130pLM != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("js loadUrl error, url =  ");
                    sb.append(str);
                    sb.append(" , errMsg = ");
                    sb.append(string);
                    StringBuilderCache.release(sb);
                    interfaceC1512130pLM.LIZ();
                }
                JSONObject jSONObject = new JSONObject();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("js loadUrl error, url =  ");
                sb2.append(str);
                sb2.append(" , errMsg = ");
                sb2.append(string);
                jSONObject.put("error_msg", StringBuilderCache.release(sb2));
                jSONObject.put("error_url", str);
                jSONObject.put("error_code", 1);
                jSONObject.put("event_type", "loadUrl");
                BridgeMonitor.INSTANCE.monitorEvent(1, "loadUrl", new JSONObject(), jSONObject, null);
                return;
            }
        }
        if (interfaceC1512130pLM != null) {
            interfaceC1512130pLM.LIZ();
        }
    }

    public static boolean LJ(C1516070pRi c1516070pRi, JsBridgeContext jsBridgeContext, Lifecycle lifecycle) throws JSONException {
        C1517700pUL.LIZLLL();
        if (c1516070pRi.LIZIZ != null) {
            Logger logger = Logger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onJsbridgeRequest - ");
            sb.append(c1516070pRi.LIZIZ);
            logger.d("JsBridgeDelegate", StringBuilderCache.release(sb));
            LinkedBlockingDeque<JsCallInterceptor> linkedBlockingDeque = C1509910pHm.LIZ;
            String str = c1516070pRi.LIZIZ;
            JSONObject jSONObject = c1516070pRi.LIZJ;
            Iterator<JsCallInterceptor> it = C1509910pHm.LIZ.iterator();
            while (it.hasNext()) {
                if (it.next().LIZ(str, jSONObject, jsBridgeContext)) {
                    return true;
                }
            }
            ConcurrentHashMap<String, List<C1517730pUO>> concurrentHashMap = C1517690pUK.LIZ;
            String str2 = c1516070pRi.LIZIZ;
            Object webView = jsBridgeContext.getWebView();
            if (webView == null) {
                webView = jsBridgeContext.getIWebView();
            }
            if (C1517690pUK.LIZLLL(str2, webView, lifecycle) == null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("error_msg", "old js call bridgeInfo == null is true");
                jSONObject2.put("error_code", 1);
                jSONObject2.put("event_type", "oldJsCall");
                BridgeMonitor bridgeMonitor = BridgeMonitor.INSTANCE;
                jSONObject2.put("extra_params", bridgeMonitor.dealWithFetchMethod(c1516070pRi.LIZIZ, c1516070pRi.LIZJ));
                bridgeMonitor.monitorEvent(1, "oldJsCall", new JSONObject(), jSONObject2, jsBridgeContext);
                jsBridgeContext.callback(BridgeResult.Companion.createMethodNotFoundResult("", null));
                return false;
            }
            C1517690pUK.LJI.post(new RunnableC1517680pUJ(lifecycle, jsBridgeContext, c1516070pRi.LIZIZ, c1516070pRi.LIZJ));
            return true;
        }
        jsBridgeContext.callback(BridgeResult.Companion.createErrorResult("request.function == null", null));
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.String] */
    public static BridgeResult LJFF(final IWebView iWebView, C1516070pRi c1516070pRi, Lifecycle lifecycle) throws JSONException {
        String uri;
        BridgeResult bridgeResultLIZ;
        int i;
        final Object obj = new Object();
        if (c1516070pRi.LIZIZ != null) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = c1516070pRi.LIZLLL;
            AsyncStackHandler.postAtFrontOfQueue(C1517690pUK.LJI, new Runnable() { // from class: X.0pLX
                public CallbackRunnable _d_p;

                /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.String] */
                @Override // java.lang.Runnable
                public final void run() {
                    objectRef.element = iWebView.getUrl();
                    synchronized (obj) {
                        obj.notify();
                    }
                }
            });
            synchronized (obj) {
                obj.wait(PageSessionHandleDelay.DEFAULT);
            }
            if (TextUtils.isEmpty((String) objectRef.element)) {
                return BridgeResult.Companion.createErrorResult("param currentUrl must not be null in sync-call.", null);
            }
            String str = c1516070pRi.LIZIZ;
            if (str == null) {
                Intrinsics.throwNpe();
            }
            JSONObject jSONObject = c1516070pRi.LIZJ;
            String str2 = c1516070pRi.LIZ;
            String str3 = (String) objectRef.element;
            if (str3 == null) {
                Intrinsics.throwNpe();
            }
            JsBridgeContext jsBridgeContext = new JsBridgeContext(iWebView, str2, str3);
            long jCurrentTimeMillis = System.currentTimeMillis();
            Object webView = jsBridgeContext.getWebView();
            if (webView == null) {
                webView = jsBridgeContext.getIWebView();
            }
            C1517730pUO c1517730pUOLIZLLL = C1517690pUK.LIZLLL(str, webView, lifecycle);
            WebView webView2 = jsBridgeContext.getWebView();
            if (webView2 == null || (uri = webView2.getUrl()) == null) {
                uri = jsBridgeContext.getUri();
            }
            Activity activity = jsBridgeContext.getActivity();
            if (c1517730pUOLIZLLL == null) {
                JsBridgeManager jsBridgeManager = JsBridgeManager.INSTANCE;
                jsBridgeManager.getJsBridgeMessageHandler();
                JSONObject jSONObject2 = new JSONObject();
                if (uri != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("webPageUrl =  ");
                    sb.append(uri);
                    jSONObject2.put("error_url", StringBuilderCache.release(sb));
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("js call error with method not found, bridgeName =  ");
                sb2.append(str);
                jSONObject2.put("error_msg", StringBuilderCache.release(sb2));
                jSONObject2.put("bridge_name", str);
                jSONObject2.put("is_sync", 1);
                i = 5;
                jSONObject2.put("error_code", 5);
                jSONObject2.put("event_type", "jsCallSync");
                BridgeMonitor bridgeMonitor = BridgeMonitor.INSTANCE;
                jSONObject2.put("extra_params", bridgeMonitor.dealWithFetchMethod(str, jSONObject));
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("js_callSync_not_found_time_cost", System.currentTimeMillis() - jCurrentTimeMillis);
                bridgeMonitor.monitorEvent(5, "jsCallSync", jSONObject3, jSONObject2, jsBridgeContext);
                jsBridgeManager.getFlutterInterceptorListener();
                bridgeResultLIZ = BridgeResult.Companion.createMethodNotFoundResult("", null);
            } else {
                ConcurrentHashMap<String, CopyOnWriteArrayList<C1517730pUO>> concurrentHashMap = C1517700pUL.LIZ;
                BridgeParamInfo[] paramInfos = c1517730pUOLIZLLL.LIZIZ.getParamInfos();
                Intrinsics.checkExpressionValueIsNotNull(paramInfos, "bridgeInfo.birdgeMethodinfo.paramInfos");
                bridgeResultLIZ = C1517700pUL.LIZ(jSONObject, paramInfos);
                if (bridgeResultLIZ != null) {
                    JSONObject jSONObject4 = new JSONObject();
                    if (uri != null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("webPageUrl =  ");
                        sb3.append(uri);
                        jSONObject4.put("error_url", StringBuilderCache.release(sb3));
                    }
                    if (activity != null) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("activity = ");
                        sb4.append(activity.getPackageName());
                        jSONObject4.put("error_activity", StringBuilderCache.release(sb4));
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("js call error with no params, bridgeName =  ");
                    sb5.append(str);
                    jSONObject4.put("error_msg", StringBuilderCache.release(sb5));
                    jSONObject4.put("bridge_name", str);
                    jSONObject4.put("is_sync", 1);
                    i = 6;
                    jSONObject4.put("error_code", 6);
                    jSONObject4.put("event_type", "jsCallSync");
                    BridgeMonitor bridgeMonitor2 = BridgeMonitor.INSTANCE;
                    jSONObject4.put("extra_params", bridgeMonitor2.dealWithFetchMethod(str, jSONObject));
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject5.put("js_callSync_no_params_time_cost", System.currentTimeMillis() - jCurrentTimeMillis);
                    bridgeMonitor2.monitorEvent(6, "jsCallSync", jSONObject5, jSONObject4, jsBridgeContext);
                } else if (!"SYNC".equals(c1517730pUOLIZLLL.LIZIZ.getSyncType())) {
                    JSONObject jSONObject6 = new JSONObject();
                    if (uri != null) {
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("webPageUrl =  ");
                        sb6.append(uri);
                        jSONObject6.put("error_url", StringBuilderCache.release(sb6));
                    }
                    if (activity != null) {
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("activity = ");
                        sb7.append(activity.getPackageName());
                        jSONObject6.put("error_activity", StringBuilderCache.release(sb7));
                    }
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("js callSync the method does not support synchronous calls, bridgeName =  ");
                    sb8.append(str);
                    jSONObject6.put("error_msg", StringBuilderCache.release(sb8));
                    jSONObject6.put("bridge_name", str);
                    jSONObject6.put("is_sync", 1);
                    jSONObject6.put("error_code", 2);
                    jSONObject6.put("event_type", "jsCallSync");
                    BridgeMonitor bridgeMonitor3 = BridgeMonitor.INSTANCE;
                    jSONObject6.put("extra_params", bridgeMonitor3.dealWithFetchMethod(str, jSONObject));
                    JSONObject jSONObject7 = new JSONObject();
                    jSONObject7.put("js_callSync_not_support_sync_time_cost", System.currentTimeMillis() - jCurrentTimeMillis);
                    bridgeMonitor3.monitorEvent(2, "jsCallSync", jSONObject7, jSONObject6, jsBridgeContext);
                    i = 2;
                    bridgeResultLIZ = BridgeResult.Companion.createMethodNotFoundResult("The method does not support synchronous calls", null);
                } else if (!C1517690pUK.LIZ(jsBridgeContext, c1517730pUOLIZLLL.LIZIZ)) {
                    JSONObject jSONObject8 = new JSONObject();
                    if (uri != null) {
                        StringBuilder sb9 = StringBuilderCache.get();
                        sb9.append("webPageUrl =  ");
                        sb9.append(uri);
                        jSONObject8.put("error_url", StringBuilderCache.release(sb9));
                    }
                    if (activity != null) {
                        StringBuilder sb10 = StringBuilderCache.get();
                        sb10.append("activity = ");
                        sb10.append(activity.getPackageName());
                        jSONObject8.put("error_activity", StringBuilderCache.release(sb10));
                    }
                    StringBuilder sb11 = StringBuilderCache.get();
                    sb11.append("js callSync error with no privilege, bridgeName =  ");
                    sb11.append(str);
                    jSONObject8.put("error_msg", StringBuilderCache.release(sb11));
                    jSONObject8.put("bridge_name", str);
                    jSONObject8.put("is_sync", 1);
                    i = 3;
                    jSONObject8.put("error_code", 3);
                    jSONObject8.put("event_type", "jsCallSync");
                    BridgeMonitor bridgeMonitor4 = BridgeMonitor.INSTANCE;
                    jSONObject8.put("extra_params", bridgeMonitor4.dealWithFetchMethod(str, jSONObject));
                    JSONObject jSONObject9 = new JSONObject();
                    jSONObject9.put("js_callSync_no_privilege_time_cost", System.currentTimeMillis() - jCurrentTimeMillis);
                    bridgeMonitor4.monitorEvent(3, "jsCallSync", jSONObject9, jSONObject8, jsBridgeContext);
                    bridgeResultLIZ = BridgeResult.Companion.createNoPrivilegeResult("", null);
                } else {
                    bridgeResultLIZ = C1517700pUL.LJFF(c1517730pUOLIZLLL, jSONObject, jsBridgeContext);
                    if (bridgeResultLIZ == null) {
                        JSONObject jSONObject10 = new JSONObject();
                        if (uri != null) {
                            StringBuilder sb12 = StringBuilderCache.get();
                            sb12.append("webPageUrl =  ");
                            sb12.append(uri);
                            jSONObject10.put("error_url", StringBuilderCache.release(sb12));
                        }
                        if (activity != null) {
                            StringBuilder sb13 = StringBuilderCache.get();
                            sb13.append("activity = ");
                            sb13.append(activity.getPackageName());
                            jSONObject10.put("error_activity", StringBuilderCache.release(sb13));
                        }
                        StringBuilder sb14 = StringBuilderCache.get();
                        sb14.append("js callSync error with null, bridgeName =  ");
                        sb14.append(str);
                        jSONObject10.put("error_msg", StringBuilderCache.release(sb14));
                        jSONObject10.put("bridge_name", str);
                        jSONObject10.put("is_sync", 1);
                        i = 4;
                        jSONObject10.put("error_code", 4);
                        jSONObject10.put("event_type", "jsCallSync");
                        BridgeMonitor bridgeMonitor5 = BridgeMonitor.INSTANCE;
                        jSONObject10.put("extra_params", bridgeMonitor5.dealWithFetchMethod(str, jSONObject));
                        JSONObject jSONObject11 = new JSONObject();
                        jSONObject11.put("js_callSync_null_time_cost", System.currentTimeMillis() - jCurrentTimeMillis);
                        bridgeMonitor5.monitorEvent(4, "jsCallSync", jSONObject11, jSONObject10, jsBridgeContext);
                        bridgeResultLIZ = BridgeResult.Companion.createErrorResult("js callSync error with result null", null);
                    } else {
                        i = 0;
                    }
                }
            }
            Boolean boolJsCallSuccessCostEnable = BridgeManager.INSTANCE.getBridgeConfig().jsCallSuccessCostEnable();
            Intrinsics.checkExpressionValueIsNotNull(boolJsCallSuccessCostEnable, "BridgeManager.bridgeConf…jsCallSuccessCostEnable()");
            if (boolJsCallSuccessCostEnable.booleanValue()) {
                JSONObject jSONObject12 = new JSONObject();
                StringBuilder sb15 = StringBuilderCache.get();
                sb15.append(str);
                sb15.append("_js_callSync_success_time_cost");
                jSONObject12.put(StringBuilderCache.release(sb15), System.currentTimeMillis() - jCurrentTimeMillis);
                JSONObject jSONObject13 = new JSONObject();
                jSONObject13.put("jsCallSync", i);
                jSONObject13.put("bridge_name", str);
                BridgeMonitor.INSTANCE.monitorJsSuccessEvent(jSONObject13, jSONObject12, new JSONObject());
            }
            return bridgeResultLIZ;
        }
        return BridgeResult.Companion.createErrorResult("param functionName is null.", null);
    }

    public static void LJI(String str, JSONObject jSONObject, IWebView iWebView, boolean z, InterfaceC1512130pLM interfaceC1512130pLM) throws JSONException {
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (!z) {
                jSONObject2.put("__msg_type", "callback");
            } else {
                jSONObject2.put("__msg_type", "event");
                jSONObject2.put("__event_id", str);
            }
            jSONObject2.put("__callback_id", str);
            if (jSONObject != null) {
                jSONObject2.put("__params", jSONObject);
            }
            LJII(iWebView, jSONObject2, interfaceC1512130pLM);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.br.js.del.JsBridgeDelegate", "sencal1ms", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (interfaceC1512130pLM != null) {
                e.toString();
                interfaceC1512130pLM.LIZ();
            }
        }
    }
}
