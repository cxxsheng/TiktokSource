package X;

import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.service.base.web.IWebResourceError;
import com.bytedance.ies.bullet.service.base.web.IWebResourceRequest;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qTZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1555660qTZ extends BulletWebViewClient {
    public boolean b;
    public boolean c;
    public boolean d;
    public InterfaceC1555690qTc e;
    public boolean f = true;

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        if (Intrinsics.areEqual(str, "about:blank")) {
            return;
        }
        if (this.f) {
            this.f = false;
            if (webView != null) {
                webView.clearHistory();
            }
        }
        if (!this.b && !this.c && !this.d) {
            this.b = true;
            InterfaceC1555690qTc interfaceC1555690qTc = this.e;
            if (interfaceC1555690qTc != null) {
                interfaceC1555690qTc.onLoadSuccess();
            }
        }
        InterfaceC1555690qTc interfaceC1555690qTc2 = this.e;
        if (interfaceC1555690qTc2 != null) {
            interfaceC1555690qTc2.onLoadFinish();
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        if (Intrinsics.areEqual(str, "about:blank")) {
            return;
        }
        this.b = false;
        this.c = false;
        this.d = false;
        System.currentTimeMillis();
        InterfaceC1555690qTc interfaceC1555690qTc = this.e;
        if (interfaceC1555690qTc != null) {
            interfaceC1555690qTc.onLoadStart();
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
    public final void onReceivedError(WebView webView, IWebResourceRequest iWebResourceRequest, IWebResourceError iWebResourceError) {
        String string;
        InterfaceC1555690qTc interfaceC1555690qTc;
        Uri url;
        if (iWebResourceRequest != null && (url = iWebResourceRequest.getUrl()) != null) {
            string = url.toString();
        } else {
            string = null;
        }
        if (!Intrinsics.areEqual(string, "about:blank") && iWebResourceRequest != null && iWebResourceRequest.isForMainFrame()) {
            if (!this.c && (interfaceC1555690qTc = this.e) != null) {
                interfaceC1555690qTc.onLoadFail();
            }
            this.c = true;
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        InterfaceC1555690qTc interfaceC1555690qTc;
        if (Intrinsics.areEqual(str2, "about:blank")) {
            return;
        }
        if (!this.c && (interfaceC1555690qTc = this.e) != null) {
            interfaceC1555690qTc.onLoadFail();
        }
        this.c = true;
    }
}
