package com.bytedance.android.ad.rewarded.web;

import X.C969750bEY;
import android.graphics.Bitmap;
import android.webkit.WebView;

/* loaded from: classes26.dex */
public abstract class BaseWebViewClient implements IWebViewClient {
    public final IWebViewClient client;
    public C969750bEY loadError;
    public boolean loadFinished;

    public abstract void onLoadError(WebView webView, String str, int i, String str2);

    public abstract void onLoadStart(WebView webView, String str);

    public abstract void onLoadSuccess(WebView webView, String str);

    public final IWebViewClient getClient() {
        return this.client;
    }

    public BaseWebViewClient() {
        this(null);
    }

    public BaseWebViewClient(IWebViewClient iWebViewClient) {
        this.client = iWebViewClient;
    }

    private final boolean isBlankPage(String str) {
        if (str == null || !str.equals("about:blank")) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.ad.rewarded.web.IWebViewClient
    public void onReceivedTitle(WebView webView, String str) {
        IWebViewClient iWebViewClient = this.client;
        if (iWebViewClient != null) {
            iWebViewClient.onReceivedTitle(webView, str);
        }
    }

    @Override // com.bytedance.android.ad.rewarded.web.IWebViewClient
    public void onPageFinished(WebView webView, String str) {
        IWebViewClient iWebViewClient = this.client;
        if (iWebViewClient != null) {
            iWebViewClient.onPageFinished(webView, str);
        }
        if (!isBlankPage(str) && !this.loadFinished) {
            this.loadFinished = true;
            C969750bEY c969750bEY = this.loadError;
            this.loadError = null;
            if (c969750bEY == null) {
                onLoadSuccess(webView, str);
            } else {
                onLoadError(webView, str, c969750bEY.LIZ, c969750bEY.LIZIZ);
            }
        }
    }

    @Override // com.bytedance.android.ad.rewarded.web.IWebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        IWebViewClient iWebViewClient = this.client;
        if (iWebViewClient != null) {
            iWebViewClient.onPageStarted(webView, str, bitmap);
        }
        if (isBlankPage(str)) {
            return;
        }
        this.loadFinished = false;
        onLoadStart(webView, str);
    }

    @Override // com.bytedance.android.ad.rewarded.web.IWebViewClient
    public void onReceivedError(WebView webView, String str, int i, String str2) {
        IWebViewClient iWebViewClient = this.client;
        if (iWebViewClient != null) {
            iWebViewClient.onReceivedError(webView, str, i, str2);
        }
        if (isBlankPage(str)) {
            return;
        }
        this.loadError = new C969750bEY(i, str2);
    }

    @Override // com.bytedance.android.ad.rewarded.web.IWebViewClient
    public void onReceivedHttpError(WebView webView, String str, int i, String str2) {
        IWebViewClient iWebViewClient = this.client;
        if (iWebViewClient != null) {
            iWebViewClient.onReceivedHttpError(webView, str, i, str2);
        }
        if (isBlankPage(str)) {
            return;
        }
        this.loadError = new C969750bEY(i, str2);
    }
}
