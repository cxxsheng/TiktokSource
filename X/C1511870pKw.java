package X;

import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.bridge.js.delegate.JsCallHandler;
import com.bytedance.sdk.bridge.js.delegate.JsCallInterceptor;
import com.bytedance.sdk.bridge.js.spec.JsBridgeContext;
import com.bytedance.sdk.bridge.js.webview.IWebView;
import com.lynx.tasm.LynxView;
import com.tt.miniapphost.AppbrandHostConstants;
import java.lang.ref.WeakReference;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__IteratorsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pKw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1511870pKw extends JsCallInterceptor {
    public WeakReference<View> LIZJ;
    public final ConcurrentHashMap<String, JsCallHandler> LIZIZ = new ConcurrentHashMap<>();
    public final C1511900pKz LIZLLL = new C1511900pKz();

    @Override // com.bytedance.sdk.bridge.js.delegate.JsCallInterceptor
    public final void LIZIZ() {
        Enumeration<JsCallHandler> enumerationElements = this.LIZIZ.elements();
        Intrinsics.checkExpressionValueIsNotNull(enumerationElements, "jsInfo.elements()");
        Iterator it = CollectionsKt__IteratorsJVMKt.iterator(enumerationElements);
        while (it.hasNext()) {
            ((JsCallHandler) it.next()).onTerminate();
        }
        this.LIZIZ.clear();
    }

    public final void LIZJ(String str, JsCallHandler jsCallHandler) {
        JsCallHandler jsCallHandler2;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.LIZIZ.get(str) != null && (jsCallHandler2 = this.LIZIZ.get(str)) != null) {
            jsCallHandler2.onTerminate();
        }
        this.LIZIZ.put(str, jsCallHandler);
    }

    @Override // com.bytedance.sdk.bridge.js.delegate.JsCallInterceptor
    public final boolean LIZ(String str, JSONObject jSONObject, JsBridgeContext jsBridgeContext) throws JSONException {
        LynxView lynxView;
        View view;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String path = null;
        if (jsBridgeContext instanceof C1512090pLI) {
            IWebView iWebView = jsBridgeContext.getIWebView();
            if (iWebView != null && (iWebView instanceof C1512100pLJ)) {
                lynxView = ((C1512100pLJ) iWebView).d.getLynxView();
            } else {
                lynxView = null;
            }
            WeakReference<View> weakReference = this.LIZJ;
            if (weakReference != null) {
                view = weakReference.get();
            } else {
                view = null;
            }
            if (Intrinsics.areEqual(lynxView, view)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("name ");
                sb.append(str);
                sb.append(" params ");
                if (jSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) == null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "params is null or empty";
                }
                sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                C1160410gC4.LIZJ("luckycat_lynx", StringBuilderCache.release(sb));
                if (!TextUtils.isEmpty(str) && this.LIZIZ.get(str) != null) {
                    JsCallHandler jsCallHandler = this.LIZIZ.get(str);
                    if (jsCallHandler != null) {
                        jsCallHandler.invoke(jSONObject, jsBridgeContext);
                        return true;
                    }
                    return true;
                }
                C1511900pKz c1511900pKz = this.LIZLLL;
                c1511900pKz.getClass();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("bridge", str);
                jSONObject2.put("url", String.valueOf(c1511900pKz.LIZIZ));
                Uri uri = c1511900pKz.LIZIZ;
                if (uri != null) {
                    path = uri.getPath();
                }
                jSONObject2.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, path);
                C1158560g95.onMonitorEvent("ug_sdk_luckycat_bridge_not_found", 0, null, jSONObject2, null, null);
            }
        }
        return false;
    }
}
