package X;

import android.view.View;
import android.webkit.WebView;
import com.bytedance.ies.security.settings.JSBHookLogcat;
import com.bytedance.ies.web.jsbridge2.AbstractBridge;
import com.bytedance.ies.web.jsbridge2.Js2JavaCall;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0iVJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249220iVJ {
    public static final AbstractC1248690iUS LIZ;

    static {
        AbstractC1248690iUS.Companion.getClass();
        LIZ = C1248700iUT.LIZ();
    }

    @JvmStatic
    public static final void LIZ(AbstractBridge abstractBridge, Js2JavaCall js2JavaCall) {
        WebView webView;
        String url;
        String str;
        AbstractC1248690iUS abstractC1248690iUS = LIZ;
        if (abstractC1248690iUS != null && abstractBridge != null) {
            View hybridView = abstractBridge.getHybridView();
            String url2 = null;
            if (hybridView instanceof WebView) {
                webView = (WebView) hybridView;
            } else {
                webView = null;
            }
            C1249210iVI c1249210iVI = new C1249210iVI(0);
            String str2 = "";
            if (webView == null || (url = webView.getUrl()) == null) {
                url = "";
            }
            c1249210iVI.a = url;
            c1249210iVI.d = System.currentTimeMillis();
            if (js2JavaCall == null || (str = js2JavaCall.methodName) == null) {
                str = "";
            }
            c1249210iVI.c = str;
            String canonicalName = abstractBridge.getClass().getCanonicalName();
            if (canonicalName != null) {
                str2 = canonicalName;
            }
            c1249210iVI.b = str2;
            abstractC1248690iUS.addJsbEvent(c1249210iVI);
            if (((Boolean) JSBHookLogcat.LIZ.getValue()).booleanValue()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handleCall: bridge=");
                sb.append(abstractBridge);
                sb.append(" call=");
                sb.append(js2JavaCall);
                sb.append(" url=");
                if (webView != null) {
                    url2 = webView.getUrl();
                }
                sb.append(url2);
                StringBuilderCache.release(sb);
            }
        }
    }
}
