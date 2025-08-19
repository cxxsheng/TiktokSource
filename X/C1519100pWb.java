package X;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import com.bytedance.ies.android.loki_base.LokiLogger;
import com.bytedance.ies.android.loki_web.protocol.WebBridgeProtocol;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.nio.charset.Charset;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pWb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1519100pWb extends WebBridgeProtocol {
    public final String LJ = "bytedance";
    public final String LJFF = "JSB1Impl";

    @Override // com.bytedance.ies.android.loki_web.protocol.WebBridgeProtocol
    public final void LJIIJ(WebView view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.bytedance.ies.android.loki_web.protocol.WebBridgeProtocol
    public final void LJIILIIL(String event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // com.bytedance.ies.android.loki_web.protocol.WebBridgeProtocol
    public final void LJIIIZ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        LJIILL(url);
    }

    @Override // com.bytedance.ies.android.loki_web.protocol.WebBridgeProtocol
    public final boolean LJIILJJIL(String str) {
        String lowerCase;
        if (str != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(this.LJ)) {
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "Uri.parse(url)");
            String scheme = uri.getScheme();
            if (scheme != null) {
                lowerCase = scheme.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
            } else {
                lowerCase = null;
            }
            if (Intrinsics.areEqual(this.LJ, lowerCase) && LJIILL(str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean LJIILL(String str) {
        if (!StringsKt__StringsJVMKt.startsWith$default(str, this.LJ, false, 2, null)) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJ);
        sb.append("://dispatch_message/");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LJ);
        sb2.append("://private/setresult/");
        String strRelease2 = StringBuilderCache.release(sb2);
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.a.loki_web.pro12.JSB1Impl", "chbrsch", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (Intrinsics.areEqual(str, strRelease)) {
            LIZJ(new ValueCallback<String>() { // from class: X.0WNW
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(String str2) {
                    String it = str2;
                    C1519100pWb c1519100pWb = this.LIZ;
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    c1519100pWb.getClass();
                    try {
                        String strOptString = new JSONObject("{a=" + it + '}').optString("a", "");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(\"a\", \"\")");
                        try {
                            JSONArray jSONArray = new JSONArray(strOptString);
                            int length = jSONArray.length();
                            for (int i = 0; i < length; i++) {
                                c1519100pWb.LJII(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JSONArrayProtectorUtils.getJSONObject(jSONArray, i)));
                            }
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.ie.a.loki_web.pro12.JSB1Impl", "pamsqu", "java/lang/Exception", ProfileManager.VERSION);
                            Lazy lazy = LokiLogger.LIZ;
                            String str3 = c1519100pWb.LJFF;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("e =");
                            sb3.append(e2);
                            LokiLogger.LIZIZ(str3, StringBuilderCache.release(sb3), null);
                        }
                    } catch (JSONException e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.ie.a.loki_web.pro12.JSB1Impl", "pajvaenc3msqu", "org/json/JSONException", ProfileManager.VERSION);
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

    @Override // com.bytedance.ies.android.loki_web.protocol.WebBridgeProtocol
    public final C1519120pWd LIZ(String msg, LokiComponentContextHolder contextHolder) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(contextHolder, "contextHolder");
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
        long jOptLong = jSONObject.optLong("__timestamp", System.currentTimeMillis());
        String frameUrl = jSONObject.optString("__iframe_url");
        String strLJFF = LJFF();
        if (strLJFF != null) {
            str = strLJFF;
        }
        Intrinsics.checkNotNullExpressionValue(bridgeName, "bridgeName");
        C1519120pWd c1519120pWd = new C1519120pWd(bridgeName, jSONObjectOptJSONObject, contextHolder);
        c1519120pWd.LIZ = str;
        Intrinsics.checkNotNullExpressionValue(frameUrl, "frameUrl");
        c1519120pWd.LJI = frameUrl;
        c1519120pWd.LIZLLL = jOptLong;
        Intrinsics.checkNotNullExpressionValue(sdkVersion, "sdkVersion");
        c1519120pWd.LJ = sdkVersion;
        Intrinsics.checkNotNullExpressionValue(callbackId, "callbackId");
        c1519120pWd.LIZIZ = callbackId;
        Intrinsics.checkNotNullExpressionValue(msgType, "msgType");
        c1519120pWd.LIZJ = msgType;
        c1519120pWd.LJII = jSONObject.optInt("appID", -1);
        return c1519120pWd;
    }

    @Override // com.bytedance.ies.android.loki_web.protocol.WebBridgeProtocol
    public final String LIZIZ(C1519120pWd call, JSONObject data) throws JSONException {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(data, "data");
        if (!TextUtils.isEmpty(call.LJI)) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("__msg_type", "callback");
            jSONObject.put("__callback_id", call.LIZIZ);
            jSONObject.put("__params", data);
            String str = call.LJI;
            Charset charset = Charsets.UTF_8;
            if (str != null) {
                byte[] bytes = str.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
                String strEncodeToString = Base64.encodeToString(bytes, 2);
                Intrinsics.checkNotNullExpressionValue(strEncodeToString, "Base64.encodeToString(iF…eArray(), Base64.NO_WRAP)");
                String str2 = String.format("iframe[src=\"%s\"", Arrays.copyOf(new Object[]{str}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "java.lang.String.format(format, *args)");
                byte[] bytes2 = str2.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes2, "(this as java.lang.String).getBytes(charset)");
                String strEncodeToString2 = Base64.encodeToString(bytes2, 2);
                Intrinsics.checkNotNullExpressionValue(strEncodeToString2, "Base64.encodeToString(\n … Base64.NO_WRAP\n        )");
                String str3 = String.format("javascript:(function(){   const iframe = document.querySelector(atob('%s'));   if (iframe && iframe.contentWindow) {        iframe.contentWindow.postMessage(%s, atob('%s'));   }})()", Arrays.copyOf(new Object[]{strEncodeToString2, jSONObject, strEncodeToString}, 3));
                Intrinsics.checkNotNullExpressionValue(str3, "java.lang.String.format(format, *args)");
                return str3;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("__msg_type", "callback");
        jSONObject2.put("__callback_id", call.LIZIZ);
        jSONObject2.put("__params", data);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("javascript:ToutiaoJSBridge._handleMessageFromToutiao(");
        sb.append(jSONObject2);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
