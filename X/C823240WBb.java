package X;

import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.service.base.web.IWebKitViewService;
import com.bytedance.ies.bullet.service.base.web.IWebResourceError;
import com.bytedance.ies.bullet.service.base.web.IWebResourceRequest;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WBb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C823240WBb extends BulletWebViewClient {
    public boolean b;
    public boolean c;
    public boolean d;
    public AbstractC823250WBc e;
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
            AbstractC823250WBc abstractC823250WBc = this.e;
            if (abstractC823250WBc != null) {
                IWebKitViewService iWebKitViewService = this.a;
                Intrinsics.checkNotNull(iWebKitViewService);
                abstractC823250WBc.LIZIZ(2, iWebKitViewService);
            }
        }
        AbstractC823250WBc abstractC823250WBc2 = this.e;
        if (abstractC823250WBc2 != null) {
            IWebKitViewService iWebKitViewService2 = this.a;
            Intrinsics.checkNotNull(iWebKitViewService2);
            abstractC823250WBc2.LIZIZ(4, iWebKitViewService2);
        }
        AbstractC823250WBc abstractC823250WBc3 = this.e;
        if (abstractC823250WBc3 != null) {
            abstractC823250WBc3.LIZ(4);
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
        AbstractC823250WBc abstractC823250WBc = this.e;
        if (abstractC823250WBc != null) {
            IWebKitViewService iWebKitViewService = this.a;
            Intrinsics.checkNotNull(iWebKitViewService);
            abstractC823250WBc.LIZIZ(1, iWebKitViewService);
        }
        AbstractC823250WBc abstractC823250WBc2 = this.e;
        if (abstractC823250WBc2 != null) {
            abstractC823250WBc2.LIZ(1);
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
    public final void onReceivedError(WebView webView, IWebResourceRequest iWebResourceRequest, IWebResourceError iWebResourceError) {
        String string;
        Uri url;
        if (iWebResourceRequest != null && (url = iWebResourceRequest.getUrl()) != null) {
            string = url.toString();
        } else {
            string = null;
        }
        if (!Intrinsics.areEqual(string, "about:blank") && iWebResourceRequest != null && iWebResourceRequest.isForMainFrame()) {
            this.c = true;
            AbstractC823250WBc abstractC823250WBc = this.e;
            if (abstractC823250WBc != null) {
                IWebKitViewService iWebKitViewService = this.a;
                Intrinsics.checkNotNull(iWebKitViewService);
                abstractC823250WBc.LIZIZ(3, iWebKitViewService);
            }
            AbstractC823250WBc abstractC823250WBc2 = this.e;
            if (abstractC823250WBc2 != null) {
                abstractC823250WBc2.LIZ(3);
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        if (Intrinsics.areEqual(str2, "about:blank")) {
            return;
        }
        this.c = true;
        AbstractC823250WBc abstractC823250WBc = this.e;
        if (abstractC823250WBc != null) {
            IWebKitViewService iWebKitViewService = this.a;
            Intrinsics.checkNotNull(iWebKitViewService);
            abstractC823250WBc.LIZIZ(3, iWebKitViewService);
        }
        AbstractC823250WBc abstractC823250WBc2 = this.e;
        if (abstractC823250WBc2 != null) {
            abstractC823250WBc2.LIZ(3);
        }
    }
}
