package X;

import android.app.Activity;
import android.content.Context;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.sdk.bridge.js.webview.IWebView;
import java.lang.ref.WeakReference;

/* renamed from: X.0WAL, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WAL implements IWebView {
    public final WeakReference<WebView> a;

    @Override // com.bytedance.sdk.bridge.js.webview.IWebView
    public final Activity getActivity() {
        Context context;
        WebView webView = this.a.get();
        Context context2 = null;
        if (webView != null) {
            context = webView.getContext();
        } else {
            context = null;
        }
        if (context instanceof Activity) {
            context2 = context;
        }
        return (Activity) context2;
    }

    @Override // com.bytedance.sdk.bridge.js.webview.IWebView
    public final String getUrl() {
        WebView webView = this.a.get();
        if (webView != null) {
            return webView.getUrl();
        }
        return null;
    }

    public C0WAL(WebView webView) {
        this.a = new WeakReference<>(webView);
    }

    @Override // com.bytedance.sdk.bridge.js.webview.IWebView
    public final void loadUrl(String str) {
        WebView webView = this.a.get();
        if (webView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str);
        }
    }

    @Override // com.bytedance.sdk.bridge.js.webview.IWebView
    public final void addJavascriptInterface(Object obj, String str) {
        WebView webView = this.a.get();
        if (webView != null) {
            webView.addJavascriptInterface(obj, str);
        }
    }

    @Override // com.bytedance.sdk.bridge.js.webview.IWebView
    public final void evaluateJavascript(String str, Object obj) {
        if (obj instanceof ValueCallback) {
            WebView webView = this.a.get();
            if (webView != null) {
                webView.evaluateJavascript(str, (ValueCallback) obj);
                return;
            }
            return;
        }
        WebView webView2 = this.a.get();
        if (webView2 == null) {
            return;
        }
        webView2.evaluateJavascript(str, null);
    }
}
