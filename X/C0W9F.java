package X;

import android.graphics.Bitmap;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.android.monitorV2.webview.WebViewMonitorHelper;
import com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;

/* renamed from: X.0W9F, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0W9F extends WebViewClientDelegate {
    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewClientLancet)) {
            super.onPageFinished(webView, str);
        } else {
            WebViewPageContextProvider.INSTANCE.getAndAddPageContainer(webView).loadNewUrl(str);
            super.onPageFinished(webView, str);
        }
        WebViewMonitorHelper.getInstance().onPageFinished(webView, str);
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        WebViewMonitorHelper.getInstance().handleRequestError(webView, webResourceRequest, webResourceError);
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        WebViewMonitorHelper.getInstance().handleRequestHttpError(webView, webResourceRequest, webResourceResponse);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewClientLancet)) {
            super.onPageStarted(webView, str, bitmap);
        } else {
            WebViewPageContextProvider.INSTANCE.getAndAddPageContainer(webView).loadNewUrl(str);
            super.onPageStarted(webView, str, bitmap);
        }
        WebViewMonitorHelper.getInstance().onPageStarted(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        WebViewMonitorHelper.getInstance().handleRequestError(webView, i, str, str2);
    }
}
