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

/* renamed from: X.0qU5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1555980qU5 extends BulletWebViewClient {
    public boolean b;
    public boolean c;
    public boolean d;
    public long e;
    public InterfaceC1556120qUJ f;

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
    }

    public final void LIZJ(boolean z) {
        InterfaceC1556120qUJ interfaceC1556120qUJ;
        this.d = z;
        if (z && !this.b && !this.c && (interfaceC1556120qUJ = this.f) != null) {
            interfaceC1556120qUJ.LIZIZ(System.currentTimeMillis() - this.e);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        if (!Intrinsics.areEqual(str, "about:blank") && !this.b && !this.c && !this.d) {
            this.b = true;
            InterfaceC1556120qUJ interfaceC1556120qUJ = this.f;
            if (interfaceC1556120qUJ != null) {
                interfaceC1556120qUJ.LIZ(System.currentTimeMillis() - this.e);
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        if (Intrinsics.areEqual(str, "about:blank")) {
            return;
        }
        this.b = false;
        this.c = false;
        LIZJ(false);
        this.e = System.currentTimeMillis();
        InterfaceC1556120qUJ interfaceC1556120qUJ = this.f;
        if (interfaceC1556120qUJ != null) {
            interfaceC1556120qUJ.onLoadStart();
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
            InterfaceC1556120qUJ interfaceC1556120qUJ = this.f;
            if (interfaceC1556120qUJ != null) {
                interfaceC1556120qUJ.onLoadFail();
            }
        }
    }
}
