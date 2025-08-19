package X;

import android.graphics.Bitmap;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.service.base.web.IWebKitViewService;
import com.bytedance.ies.bullet.service.base.web.IWebResourceRequest;

/* renamed from: X.0W88, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0W88 implements InterfaceC1544640qBn {
    public final /* synthetic */ C0W87 LIZ;

    public C0W88(C0W86 c0w86) {
        this.LIZ = c0w86;
    }

    @Override // X.InterfaceC1544640qBn
    public final void LIZ(IWebKitViewService iWebKitViewService) {
        this.LIZ.LIZIZ(iWebKitViewService);
    }

    @Override // X.InterfaceC1544640qBn
    public final void onPageFinished(WebView webView, String str) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebViewClientLancet_onPageFinished(this.LIZ, webView, str);
    }

    @Override // X.InterfaceC1544640qBn
    public final void LIZIZ(WebView webView, IWebResourceRequest iWebResourceRequest, WebResourceResponse webResourceResponse) {
        this.LIZ.onReceivedHttpError(webView, iWebResourceRequest, webResourceResponse);
    }

    @Override // X.InterfaceC1544640qBn
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebViewClientLancet_onPageStarted(this.LIZ, webView, str, bitmap);
    }

    @Override // X.InterfaceC1544640qBn
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        this.LIZ.onReceivedError(webView, i, str, str2);
    }
}
