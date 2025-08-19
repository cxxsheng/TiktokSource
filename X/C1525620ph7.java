package X;

import android.webkit.WebView;
import com.bytedance.android.monitorV2.webview.WebViewMonitorHelper;
import com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate;

/* renamed from: X.0ph7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1525620ph7 extends WebChromeClientDelegate {
    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i) {
        super.onProgressChanged(webView, i);
        WebViewMonitorHelper.getInstance().onProgressChanged(webView, i);
    }
}
