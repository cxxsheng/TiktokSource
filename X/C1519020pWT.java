package X;

import android.net.Uri;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.platform.web.WebBridgeCall;
import com.bytedance.sdk.xbridge.cn.platform.web.WebBridgeProtocol;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.nio.charset.Charset;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pWT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1519020pWT extends WebBridgeProtocol {
    public final String LJIIIIZZ;

    @Override // com.bytedance.sdk.xbridge.cn.platform.web.WebBridgeProtocol
    public final void LJIIJJI(WebView view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.bytedance.sdk.xbridge.cn.platform.web.WebBridgeProtocol
    public final void LJIIL(String event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1519020pWT(String namespace) {
        super(namespace);
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        this.LJIIIIZZ = "bytedance";
    }

    @Override // com.bytedance.sdk.xbridge.cn.platform.web.WebBridgeProtocol
    public final void LJIIJ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        LJIILL(url);
    }

    @Override // com.bytedance.sdk.xbridge.cn.platform.web.WebBridgeProtocol
    public final boolean LJIILIIL(String str) {
        String lowerCase;
        if (str != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(this.LJIIIIZZ)) {
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(url)");
            String scheme = uri.getScheme();
            if (scheme != null) {
                lowerCase = scheme.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (Intrinsics.areEqual(this.LJIIIIZZ, lowerCase) && LJIILL(str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean LJIILL(String str) {
        if (!StringsKt__StringsJVMKt.startsWith$default(str, this.LJIIIIZZ, false, 2, null)) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJIIIIZZ);
        sb.append("://dispatch_message/");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LJIIIIZZ);
        sb2.append("://private/setresult/");
        String strRelease2 = StringBuilderCache.release(sb2);
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.pla.web.pro12.ies3", "chbrsch", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (Intrinsics.areEqual(str, strRelease)) {
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                this.LJI = LJFF();
            } else {
                this.LIZLLL.post(new Runnable() { // from class: X.0pWV
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.LJI = this.LJFF();
                    }
                });
            }
            LIZJ(new ValueCallback() { // from class: X.0WNX
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    String it = (String) obj;
                    C1519020pWT c1519020pWT = this.LIZ;
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    c1519020pWT.getClass();
                    try {
                        String strOptString = new JSONObject("{a=" + it + '}').optString("a", "");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(\"a\", \"\")");
                        try {
                            JSONArray jSONArray = new JSONArray(strOptString);
                            int length = jSONArray.length();
                            for (int i = 0; i < length; i++) {
                                c1519020pWT.LJIIIIZZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JSONArrayProtectorUtils.getJSONObject(jSONArray, i)));
                            }
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.sd.xb.cn.pla.web.pro12.ies3", "pamsqu", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    } catch (JSONException e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.sd.xb.cn.pla.web.pro12.ies3", "pajvaenc3msqu", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
            }, "javascript:ToutiaoJSBridge._fetchQueue()");
            return true;
        }
        if (!StringsKt__StringsJVMKt.startsWith$default(str, strRelease2, false, 2, null)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.sdk.xbridge.cn.platform.web.WebBridgeProtocol
    public final WebBridgeCall LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        JSONObject jSONObject = new JSONObject(msg);
        String msgType = jSONObject.optString("__msg_type");
        String callbackId = jSONObject.optString("__callback_id");
        String str = "";
        String bridgeName = jSONObject.optString("func", "");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("params");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        String sdkVersion = jSONObject.optString("JSSDK");
        String nameSpace = jSONObject.optString("namespace", this.LJFF);
        jSONObject.optLong("__timestamp", System.currentTimeMillis());
        String frameUrl = jSONObject.optString("__iframe_url");
        String strLJII = LJII();
        if (strLJII != null) {
            str = strLJII;
        }
        Intrinsics.checkNotNullExpressionValue(bridgeName, "bridgeName");
        WebBridgeCall webBridgeCall = new WebBridgeCall(bridgeName, jSONObjectOptJSONObject, str);
        Intrinsics.checkNotNullExpressionValue(frameUrl, "frameUrl");
        webBridgeCall.LJJIZ = frameUrl;
        Intrinsics.checkNotNullExpressionValue(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullExpressionValue(nameSpace, "nameSpace");
        webBridgeCall.LJ(WebBridgeProtocol.LJIILJJIL(nameSpace));
        Intrinsics.checkNotNullExpressionValue(callbackId, "callbackId");
        webBridgeCall.LJJJ = callbackId;
        Intrinsics.checkNotNullExpressionValue(msgType, "msgType");
        webBridgeCall.LJIILL = Integer.valueOf(jSONObject.optInt("appID", 0));
        webBridgeCall.LJJIII = this.LJII.getCode();
        webBridgeCall.LJJJI = ProfileManager.VERSION;
        String strOptString = jSONObject.optString("__bridgeAuthToken");
        Intrinsics.checkNotNullExpressionValue(strOptString, "request.optString(BRIDGE_AUTH_TOKEN_NAME)");
        webBridgeCall.LJJJIL = strOptString;
        return webBridgeCall;
    }

    @Override // com.bytedance.sdk.xbridge.cn.platform.web.WebBridgeProtocol
    public final String LIZIZ(WebBridgeCall call, JSONObject data) throws JSONException {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(data, "data");
        if (!TextUtils.isEmpty(call.LJJIZ)) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("__msg_type", "callback");
            jSONObject.put("__callback_id", call.LJJJ);
            jSONObject.put("__params", data);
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
            Intrinsics.checkNotNullExpressionValue(strEncodeToString2, "encodeToString(\n        … Base64.NO_WRAP\n        )");
            String str3 = String.format("javascript:(function(){   const iframe = document.querySelector(atob('%s'));   if (iframe && iframe.contentWindow) {        iframe.contentWindow.postMessage(%s, atob('%s'));   }})()", Arrays.copyOf(new Object[]{strEncodeToString2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), strEncodeToString}, 3));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            return str3;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("__msg_type", "callback");
        jSONObject2.put("__callback_id", call.LJJJ);
        jSONObject2.put("__params", data);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("javascript:ToutiaoJSBridge._handleMessageFromToutiao(");
        sb.append(jSONObject2);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
