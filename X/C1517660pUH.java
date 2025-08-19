package X;

import android.util.Log;
import android.webkit.JavascriptInterface;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bridge.Logger;
import com.bytedance.sdk.bridge.js.webview.IWebView;
import com.bytedance.sdk.bridge.model.BridgeResult;
import com.bytedance.sdk.bridge.monitor.BridgeMonitor;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pUH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1517660pUH {
    public final IWebView LIZ;
    public final Lifecycle LIZIZ;

    @JavascriptInterface
    public final String _invokeMethod(String str) throws JSONException {
        Logger logger = Logger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("_invokeMethod - ");
        sb.append(str);
        logger.d("JavaScriptModule", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject(str);
        try {
            String bridgeName = jSONObject.optString("func", "");
            Intrinsics.checkExpressionValueIsNotNull(bridgeName, "bridgeName");
            C1516070pRi c1516070pRi = new C1516070pRi(jSONObject, bridgeName);
            String str2 = C1517670pUI.LIZ;
            C1517670pUI.LIZLLL(this.LIZ, c1516070pRi, this.LIZIZ);
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.br.js.del.JavaScriptInterfaceModule", "_invokeMethod", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            JSONObject jSONObject2 = new JSONObject();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("call error ");
            sb2.append(Log.getStackTraceString(e));
            jSONObject2.put("error_msg", StringBuilderCache.release(sb2));
            BridgeMonitor bridgeMonitor = BridgeMonitor.INSTANCE;
            String strOptString = jSONObject.optString("func", "");
            Intrinsics.checkExpressionValueIsNotNull(strOptString, "msg.optString(\"func\",\"\")");
            jSONObject2.put("extra_params", bridgeMonitor.dealWithFetchMethod(strOptString, jSONObject.optJSONObject("params")));
            bridgeMonitor.monitorEvent(1, "jsCall", new JSONObject(), jSONObject2, null);
            return null;
        }
    }

    public C1517660pUH(IWebView iWebView, Lifecycle lifecycle) {
        this.LIZ = iWebView;
        this.LIZIZ = lifecycle;
    }

    @JavascriptInterface
    public final String call(String str, String str2) throws JSONException {
        Logger logger = Logger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call - ");
        sb.append(str);
        sb.append(' ');
        sb.append(str2);
        logger.d("JavaScriptModule", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject(str2);
        try {
            if (str == null) {
                Intrinsics.throwNpe();
            }
            C1516070pRi c1516070pRi = new C1516070pRi(jSONObject, str);
            String str3 = C1517670pUI.LIZ;
            C1517670pUI.LIZLLL(this.LIZ, c1516070pRi, this.LIZIZ);
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.br.js.del.JavaScriptInterfaceModule", "cal", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            JSONObject jSONObject2 = new JSONObject();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("call error ");
            sb2.append(Log.getStackTraceString(e));
            jSONObject2.put("error_msg", StringBuilderCache.release(sb2));
            jSONObject2.put("bridge_name", str);
            jSONObject2.put("is_sync", 0);
            jSONObject2.put("error_code", 1);
            jSONObject2.put("event_type", "jsCall");
            BridgeMonitor bridgeMonitor = BridgeMonitor.INSTANCE;
            String strOptString = jSONObject.optString("func", "");
            Intrinsics.checkExpressionValueIsNotNull(strOptString, "msg.optString(\"func\",\"\")");
            jSONObject2.put("extra_params", bridgeMonitor.dealWithFetchMethod(strOptString, jSONObject.optJSONObject("params")));
            bridgeMonitor.monitorEvent(1, "jsCall", new JSONObject(), jSONObject2, null);
            return null;
        }
    }

    @JavascriptInterface
    public final String callSync(String str, String str2) throws JSONException {
        JSONObject json;
        Logger logger = Logger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("callSync - ");
        sb.append(str);
        sb.append(' ');
        sb.append(str2);
        logger.d("JavaScriptModule", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject(str2);
        try {
            if (str == null) {
                Intrinsics.throwNpe();
            }
            C1516070pRi c1516070pRi = new C1516070pRi(jSONObject, str);
            String str3 = C1517670pUI.LIZ;
            BridgeResult bridgeResultLJFF = C1517670pUI.LJFF(this.LIZ, c1516070pRi, this.LIZIZ);
            if (bridgeResultLJFF != null) {
                json = bridgeResultLJFF.toJSON();
            } else {
                json = null;
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(json);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.br.js.del.JavaScriptInterfaceModule", "calsy", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            JSONObject jSONObject2 = new JSONObject();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("callSync error ");
            sb2.append(Log.getStackTraceString(e));
            jSONObject2.put("error_msg", StringBuilderCache.release(sb2));
            jSONObject2.put("bridge_name", str);
            jSONObject2.put("is_sync", 1);
            jSONObject2.put("error_code", 1);
            jSONObject2.put("event_type", "jsCallSync");
            BridgeMonitor bridgeMonitor = BridgeMonitor.INSTANCE;
            String strOptString = jSONObject.optString("func", "");
            Intrinsics.checkExpressionValueIsNotNull(strOptString, "msg.optString(\"func\",\"\")");
            jSONObject2.put("extra_params", bridgeMonitor.dealWithFetchMethod(strOptString, jSONObject.optJSONObject("params")));
            bridgeMonitor.monitorEvent(1, "jsCallSync", new JSONObject(), jSONObject2, null);
            return null;
        }
    }
}
