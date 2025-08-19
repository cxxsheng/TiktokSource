package X;

import android.text.TextUtils;
import android.webkit.WebView;
import com.bytedance.lynx.webview.TTWebSdk;
import com.bytedance.lynx.webview.glue.IWebViewExtension;
import java.util.WeakHashMap;

/* renamed from: X.19rF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21711019rF {
    public static volatile WeakHashMap<Object, IWebViewExtension.TTSafeBrowsingListener> LIZ;
    public static C21710919rE LIZIZ;

    public static boolean LIZ(WebView webView, String str) {
        IWebViewExtension.TTSafeBrowsingListener tTSafeBrowsingListener;
        if (TextUtils.isEmpty(str) || TTWebSdk.isTTWebView(webView) || (tTSafeBrowsingListener = LIZ.get(webView)) == null) {
            return false;
        }
        return !tTSafeBrowsingListener.shouldSkipCheck(webView, str);
    }
}
