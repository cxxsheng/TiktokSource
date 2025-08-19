package X;

import Y.ACallableS399S0100000_12;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.util.LruCache;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.hook.ISendMsgHook;
import com.bytedance.ies.web.jsbridge.hook.Js2MsgData;
import com.bytedance.ies.web.jsbridge2.CallbackHook;
import com.bytedance.ies.web.jsbridge2.ISafeWebView;
import com.bytedance.ies.web.jsbridge2.Js2JavaCall;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import com.bytedance.ies.web.jsbridge2.XBridgeSupport;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.nio.charset.Charset;
import java.util.Arrays;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0pXD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1519480pXD {
    public final WebView LIZ;
    public final IESJsBridge LIZIZ;
    public final XBridgeSupport LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final LruCache<String, C1519510pXG> LJFF;

    public static void LIZLLL(C1519500pXF data) throws JSONException {
        Intrinsics.checkNotNullParameter(data, "data");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("code", data.LIZIZ);
        jSONObject.put(Constants.APP_ID, data.LIZJ);
        jSONObject.put("url", data.LJII);
        jSONObject.put("channel", data.LIZLLL);
        jSONObject.put("method", data.LIZ);
        jSONObject.put("container_type", data.LJ);
        jSONObject.put("protocol_version", data.LJFF);
        jSONObject2.put("duration", data.LJI);
        jSONObject2.put("request_data_length", data.LJIIIIZZ);
        jSONObject2.put("request_send_timestamp", data.LJIIIZ);
        jSONObject2.put("request_receive_timestamp", data.LJIIJ);
        jSONObject2.put("request_decode_duration", data.LJIIJJI);
        jSONObject2.put("request_duration", data.LJIIL);
        jSONObject2.put("response_data_length", data.LJIILIIL);
        jSONObject2.put("response_send_timestamp", data.LJIILL);
        jSONObject2.put("response_receive_timestamp", data.LJIILLIIL);
        jSONObject2.put("response_encode_duration", data.LJIILJJIL);
        jSONObject2.put("response_duration", data.LJIIZILJ);
        ReportInfo reportInfo = new ReportInfo("bdxbridge_performance", null, null, null, null, Boolean.FALSE, null, null);
        reportInfo.setUrl(jSONObject.optString(reportInfo.getUrl()));
        reportInfo.setCategory(jSONObject);
        reportInfo.setMetrics(jSONObject2);
        reportInfo.setExtra(null);
        Task.callInBackground(new ACallableS399S0100000_12(reportInfo, 53));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JavascriptInterface
    public final void _invokeMethod(String str) {
        String url;
        int length;
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject(str);
        WebView webView = this.LIZ;
        if (webView instanceof ISafeWebView) {
            Intrinsics.checkNotNull(webView, "null cannot be cast to non-null type com.bytedance.ies.web.jsbridge2.ISafeWebView");
            url = ((ISafeWebView) webView).getSafeUrl();
            if (TextUtils.isEmpty(url)) {
                url = this.LIZ.getUrl();
            }
        } else {
            url = webView.getUrl();
        }
        String string = JSONObjectProtectorUtils.getString(jSONObject, "__msg_type");
        Intrinsics.checkNotNullExpressionValue(string, "request.getString(\"__msg_type\")");
        String string2 = JSONObjectProtectorUtils.getString(jSONObject, "params");
        Intrinsics.checkNotNullExpressionValue(string2, "request.getString(\"params\")");
        String string3 = JSONObjectProtectorUtils.getString(jSONObject, "JSSDK");
        Intrinsics.checkNotNullExpressionValue(string3, "request.getString(\"JSSDK\")");
        String strOptString = jSONObject.optString("namespace", "");
        Intrinsics.checkNotNullExpressionValue(strOptString, "request.optString(\"namespace\", \"\")");
        String strOptString2 = jSONObject.optString("__iframe_url");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "request.optString(\"__iframe_url\")");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bdxbridge");
        sb.append(jSONObject.optString("__callback_id"));
        String strRelease = StringBuilderCache.release(sb);
        String bridgeName = jSONObject.optString("func");
        long jOptLong = jSONObject.optLong("__timestamp", System.currentTimeMillis());
        boolean zOptBoolean = jSONObject.optBoolean("shouldHook", false);
        C1519510pXG c1519510pXG = new C1519510pXG();
        c1519510pXG.LJIIJ = Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
        c1519510pXG.LJIIIIZZ = Long.valueOf(jOptLong);
        Long lValueOf = Long.valueOf(jCurrentTimeMillis);
        c1519510pXG.LJIIIZ = lValueOf;
        if (lValueOf != null && c1519510pXG.LJIIIIZZ != null) {
            Intrinsics.checkNotNull(lValueOf);
            long jLongValue = lValueOf.longValue();
            Long l = c1519510pXG.LJIIIIZZ;
            Intrinsics.checkNotNull(l);
            c1519510pXG.LJIIJJI = Long.valueOf(jLongValue - l.longValue());
        }
        if (str != null) {
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            length = bytes.length;
        } else {
            length = 0;
        }
        c1519510pXG.LJII = Integer.valueOf(length);
        Intrinsics.checkNotNullExpressionValue(bridgeName, "bridgeName");
        c1519510pXG.LIZIZ = bridgeName;
        if (url == null) {
            url = "";
        }
        c1519510pXG.LJI = url;
        String id = String.valueOf(this.LIZLLL);
        Intrinsics.checkNotNullParameter(id, "id");
        c1519510pXG.LIZJ = id;
        this.LJFF.put(strRelease, c1519510pXG);
        Js2JavaCall.Builder builder = Js2JavaCall.builder();
        builder.setVersion(string3);
        builder.setType(string);
        builder.setMethodName(bridgeName);
        builder.setParams(string2);
        builder.setCallbackId(strRelease);
        builder.setNamespace(strOptString);
        builder.setIFrameUrl(strOptString2);
        builder.shouldHook(Boolean.valueOf(zOptBoolean));
        final Js2JavaCall js2JavaCallBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(js2JavaCallBuild, "builder()\n            .s…ook)\n            .build()");
        this.LIZJ.invoke(js2JavaCallBuild);
        this.LIZJ.setCallbackHook(new CallbackHook() { // from class: X.0pXI
            @Override // com.bytedance.ies.web.jsbridge2.CallbackHook
            public final void onBridgeReject(Js2JavaCall call, int i) throws JSONException {
                if (i == 1) {
                    C1519480pXD c1519480pXD = this.LIZ;
                    Intrinsics.checkNotNullExpressionValue(call, "call");
                    C1519480pXD.LIZJ(c1519480pXD, call, -1);
                } else {
                    C1519480pXD c1519480pXD2 = this.LIZ;
                    Intrinsics.checkNotNullExpressionValue(call, "call");
                    C1519480pXD.LIZJ(c1519480pXD2, call, -2);
                }
            }
        });
        IESJsBridge iESJsBridge = this.LIZIZ;
        if (iESJsBridge != null) {
            iESJsBridge.setHook(new ISendMsgHook() { // from class: X.0pWa
                @Override // com.bytedance.ies.web.jsbridge.hook.ISendMsgHook
                public final Js2MsgData beforeSendJsMsg(String id2, JSONObject result, int i) throws JSONException {
                    Object objCreateFailure;
                    if (i == 1) {
                        if (id2 == null || !StringsKt__StringsJVMKt.startsWith$default(id2, "bdxbridge", false, 2, null)) {
                            return null;
                        }
                        String strSubstring = id2.substring(9);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        C1519480pXD c1519480pXD = this.LIZ;
                        Js2JavaCall call = js2JavaCallBuild;
                        Intrinsics.checkNotNullExpressionValue(result, "result");
                        c1519480pXD.getClass();
                        Intrinsics.checkNotNullParameter(call, "call");
                        c1519480pXD.LIZIZ(null, C1519480pXD.LIZ(result, call));
                        return new Js2MsgData(strSubstring, result);
                    }
                    if (i != 2) {
                        return null;
                    }
                    JSONObject jSONObjectOptJSONObject = result.optJSONObject("jsMsg");
                    if (jSONObjectOptJSONObject != null) {
                        String callbackId = jSONObjectOptJSONObject.optString("callback_id");
                        Intrinsics.checkNotNullExpressionValue(callbackId, "callbackId");
                        if (StringsKt__StringsJVMKt.startsWith$default(callbackId, "bdxbridge", false, 2, null)) {
                            String strSubstring2 = callbackId.substring(9);
                            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                            jSONObjectOptJSONObject.put("callback_id", strSubstring2);
                        }
                    }
                    C1519480pXD c1519480pXD2 = this.LIZ;
                    Intrinsics.checkNotNullExpressionValue(id2, "id");
                    c1519480pXD2.getClass();
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        JSONObject jSONObject3 = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(result));
                        if (!jSONObject3.has("code")) {
                            jSONObject3.put("code", 1);
                        }
                        jSONObject2.put("__msg_type", "event");
                        jSONObject2.put("__event_id", id2);
                        jSONObject2.put("__params", jSONObject3);
                        jSONObject2.put("__timestamp", System.currentTimeMillis());
                        jSONObject2.put("__sdk_version", "4.0");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("javascript:window.BDXBridge && BDXBridge._handleMessageFromApp && BDXBridge._handleMessageFromApp(");
                        sb2.append(jSONObject2);
                        sb2.append(')');
                        c1519480pXD2.LIZIZ(null, StringBuilderCache.release(sb2));
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.bul.ki.web.j.jsb24", "sene", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Result.m1869exceptionOrNullimpl(objCreateFailure);
                    return null;
                }
            });
        }
    }

    public final void LIZIZ(final ValueCallback valueCallback, final String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            this.LIZ.evaluateJavascript(url, valueCallback);
        } else {
            TimonTransmit.android_view_View_post(this.LIZ, new Runnable() { // from class: X.0pXH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1519480pXD c1519480pXD = this.a;
                    c1519480pXD.LIZ.evaluateJavascript(url, valueCallback);
                }
            });
        }
    }

    public static String LIZ(JSONObject data, Js2JavaCall call) throws JSONException {
        String strSubstring;
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(data, "data");
        JSONObject jSONObject = new JSONObject();
        String str = call.callbackId;
        Intrinsics.checkNotNullExpressionValue(str, "call.callbackId");
        if (StringsKt__StringsJVMKt.startsWith$default(str, "bdxbridge", false, 2, null)) {
            String str2 = call.callbackId;
            Intrinsics.checkNotNullExpressionValue(str2, "call.callbackId");
            strSubstring = str2.substring(9);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = call.callbackId;
        }
        jSONObject.put("__msg_type", "callback");
        jSONObject.put("__callback_id", strSubstring);
        jSONObject.put("__params", data);
        jSONObject.put("__timestamp", System.currentTimeMillis());
        jSONObject.put("__sdk_version", "4.0");
        if (!TextUtils.isEmpty(call.iFrameUrl)) {
            String str3 = call.iFrameUrl;
            Intrinsics.checkNotNullExpressionValue(str3, "call.iFrameUrl");
            Charset charset = Charsets.UTF_8;
            byte[] bytes = str3.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            String strEncodeToString = Base64.encodeToString(bytes, 2);
            Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(iFrameUrl…eArray(), Base64.NO_WRAP)");
            String str4 = String.format("iframe[src=\"%s\"", Arrays.copyOf(new Object[]{str3}, 1));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            byte[] bytes2 = str4.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            String strEncodeToString2 = Base64.encodeToString(bytes2, 2);
            Intrinsics.checkNotNullExpressionValue(strEncodeToString2, "encodeToString(\n        …e64.NO_WRAP\n            )");
            String str5 = String.format("javascript:(function(){   const iframe = document.querySelector(atob('%s'));   if (iframe && iframe.contentWindow) {        iframe.contentWindow.postMessage(%s, atob('%s'));   }})()", Arrays.copyOf(new Object[]{strEncodeToString2, jSONObject, strEncodeToString}, 3));
            Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
            return str5;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("javascript:BDXBridge._handleMessageFromApp(");
        sb.append(jSONObject);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1519480pXD(WebView webView, JsBridge2 jsBridge2, IESJsBridge iESJsBridge) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        this.LIZ = webView;
        this.LIZIZ = iESJsBridge;
        XBridgeSupport xBridgeSupport = new XBridgeSupport();
        this.LIZJ = xBridgeSupport;
        this.LJFF = new LruCache<>(64);
        webView.addJavascriptInterface(this, "BDXBridge");
        xBridgeSupport.setJsBridge2(jsBridge2);
        BulletEnv.Companion companion = BulletEnv.Companion;
        this.LIZLLL = companion.getInstance().LIZLLL;
        this.LJ = companion.getInstance().LJ;
    }

    public static void LIZJ(final C1519480pXD c1519480pXD, final Js2JavaCall call, int i) throws JSONException {
        c1519480pXD.getClass();
        Intrinsics.checkNotNullParameter(call, "call");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", i);
        jSONObject.put("msg", "");
        c1519480pXD.LIZIZ(new ValueCallback() { // from class: X.0pXE
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                C1519510pXG c1519510pXGCreateFailure;
                String str = (String) obj;
                if (str != null && !str.equals("null")) {
                    C1519480pXD c1519480pXD2 = this.LIZ;
                    Js2JavaCall js2JavaCall = call;
                    try {
                        JSONObject jSONObject2 = new JSONObject(str);
                        C1519510pXG c1519510pXG = c1519480pXD2.LJFF.get(js2JavaCall.callbackId);
                        if (c1519510pXG != null) {
                            Long lValueOf = Long.valueOf(jSONObject2.optLong("__timestamp"));
                            c1519510pXG.LJIILIIL = lValueOf;
                            if (lValueOf != null && c1519510pXG.LJIIIIZZ != null) {
                                Intrinsics.checkNotNull(lValueOf);
                                long jLongValue = lValueOf.longValue();
                                Long l = c1519510pXG.LJIIIIZZ;
                                Intrinsics.checkNotNull(l);
                                c1519510pXG.LJFF = Long.valueOf(jLongValue - l.longValue());
                            }
                            byte[] bytes = str.getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                            c1519510pXG.LJIIL = Integer.valueOf(bytes.length);
                            c1519510pXG.LJ = "h5";
                            String str2 = c1519480pXD2.LJ;
                            if (str2 != null) {
                                c1519510pXG.LIZLLL = str2;
                            }
                        }
                        C1519480pXD.LIZLLL(c1519510pXG.LIZ());
                        c1519510pXGCreateFailure = c1519480pXD2.LJFF.remove(js2JavaCall.callbackId);
                        Result.m1866constructorimpl(c1519510pXGCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.bul.ki.web.j.JSB4Support$callbackToFront$1", "orec1va", "java/lang/Throwable", ProfileManager.VERSION);
                        c1519510pXGCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(c1519510pXGCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(c1519510pXGCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
                    }
                }
            }
        }, LIZ(jSONObject, call));
    }
}
