package X;

import android.graphics.Bitmap;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.ies.bullet.service.base.web.IWebKitViewService;
import com.bytedance.ies.bullet.service.base.web.IWebResourceRequest;

/* renamed from: X.0qBn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1544640qBn {
    void LIZ(IWebKitViewService iWebKitViewService);

    void LIZIZ(WebView webView, IWebResourceRequest iWebResourceRequest, WebResourceResponse webResourceResponse);

    void onPageFinished(WebView webView, String str);

    void onPageStarted(WebView webView, String str, Bitmap bitmap);

    void onReceivedError(WebView webView, int i, String str, String str2);
}
