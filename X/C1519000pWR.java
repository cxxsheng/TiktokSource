package X;

import android.text.TextUtils;
import android.util.Base64;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.platform.web.WebBridgeCall;
import com.bytedance.sdk.xbridge.cn.platform.web.WebBridgeProtocol;
import java.nio.charset.Charset;
import java.util.Arrays;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pWR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1519000pWR extends WebBridgeProtocol {
    @JavascriptInterface
    public final void invokeMethod(String str) {
        LJIIIIZZ(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1519000pWR(String namespace) {
        super(namespace);
        Intrinsics.checkNotNullParameter(namespace, "namespace");
    }

    @Override // com.bytedance.sdk.xbridge.cn.platform.web.WebBridgeProtocol
    public final void LJIIJJI(WebView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.addJavascriptInterface(this, "ToutiaoJSBridge");
    }

    @Override // com.bytedance.sdk.xbridge.cn.platform.web.WebBridgeProtocol
    public final WebBridgeCall LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        JSONObject jSONObject = new JSONObject(msg);
        String bridgeName = jSONObject.optString("func");
        String strLJII = LJII();
        if (strLJII == null) {
            strLJII = "";
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("params");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        Intrinsics.checkNotNullExpressionValue(bridgeName, "bridgeName");
        WebBridgeCall webBridgeCall = new WebBridgeCall(bridgeName, jSONObjectOptJSONObject, strLJII);
        String strOptString = jSONObject.optString("__callback_id");
        Intrinsics.checkNotNullExpressionValue(strOptString, "request.optString(\"__callback_id\")");
        webBridgeCall.LJJJ = strOptString;
        Intrinsics.checkNotNullExpressionValue(jSONObject.optString("__msg_type"), "request.optString(\"__msg_type\")");
        jSONObject.optLong("__timestamp", System.currentTimeMillis());
        Intrinsics.checkNotNullExpressionValue(jSONObject.optString("JSSDK"), "request.optString(\"JSSDK\")");
        String strOptString2 = jSONObject.optString("namespace", this.LJFF);
        Intrinsics.checkNotNullExpressionValue(strOptString2, "request.optString(\"namespace\", defaultNameSpace)");
        webBridgeCall.LJ(WebBridgeProtocol.LJIILJJIL(strOptString2));
        String strOptString3 = jSONObject.optString("__iframe_url");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "request.optString(\"__iframe_url\")");
        webBridgeCall.LJJIZ = strOptString3;
        webBridgeCall.LJIILL = Integer.valueOf(jSONObject.optInt("appID", 0));
        webBridgeCall.LJJIII = this.LJII.getCode();
        webBridgeCall.LJJJI = "2";
        String strOptString4 = jSONObject.optString("__bridgeAuthToken");
        Intrinsics.checkNotNullExpressionValue(strOptString4, "request.optString(BRIDGE_AUTH_TOKEN_NAME)");
        webBridgeCall.LJJJIL = strOptString4;
        return webBridgeCall;
    }

    @Override // com.bytedance.sdk.xbridge.cn.platform.web.WebBridgeProtocol
    public final void LJIIL(String event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("__msg_type", "event");
            jSONObject2.put("__event_id", event);
            jSONObject2.put("__params", jSONObject);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("javascript:window.ToutiaoJSBridge && ToutiaoJSBridge._handleMessageFromToutiao && ToutiaoJSBridge._handleMessageFromToutiao(");
            sb.append(jSONObject2);
            sb.append(')');
            LIZJ(null, StringBuilderCache.release(sb));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.pla.web.pro12.jsb28", "sene", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Result.m1869exceptionOrNullimpl(objCreateFailure);
        }
    }

    @Override // com.bytedance.sdk.xbridge.cn.platform.web.WebBridgeProtocol
    public final String LIZIZ(WebBridgeCall call, JSONObject data) throws JSONException {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(data, "data");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("__callback_id", call.LJJJ);
        jSONObject.put("__params", data);
        jSONObject.put("__msg_type", "callback");
        if (!TextUtils.isEmpty(call.LJJIZ)) {
            String str = call.LJJIZ;
            Charset charset = Charsets.UTF_8;
            byte[] bytes = str.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            String strEncodeToString = Base64.encodeToString(bytes, 2);
            Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(iFrameUrl…eArray(), Base64.NO_WRAP)");
            String str2 = String.format("iframe[src=\"%s\"", Arrays.copyOf(new Object[]{str}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            byte[] bytes2 = str2.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            String strEncodeToString2 = Base64.encodeToString(bytes2, 2);
            Intrinsics.checkNotNullExpressionValue(strEncodeToString2, "encodeToString(\n        …e64.NO_WRAP\n            )");
            String str3 = String.format("javascript:(function(){   const iframe = document.querySelector(atob('%s'));   if (iframe && iframe.contentWindow) {        iframe.contentWindow.postMessage(%s, atob('%s'));   }})()", Arrays.copyOf(new Object[]{strEncodeToString2, jSONObject, strEncodeToString}, 3));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            return str3;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("javascript:ToutiaoJSBridge._handleMessageFromToutiao(");
        sb.append(jSONObject);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
