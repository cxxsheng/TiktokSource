package X;

import android.app.Application;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import org.json.JSONObject;

/* renamed from: X.0g9B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1158620g9B {
    void LIZ(WebView webView, String str);

    void LIZIZ(WebView webView, String str);

    void LIZJ(WebView webView, String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, int i);

    void LIZLLL(WebView webView, C1157870g7y c1157870g7y);

    void LJ(WebView webView, String str, int i);

    void LJFF(Application application);

    void LJI(WebView webView, String str, String str2, String str3, String str4, String str5, String str6);

    void destroy(WebView webView);

    void forceReport(WebView webView, String str);

    void goBack(WebView webView);

    void handleViewCreate(WebView webView);

    void onAttachedToWindow(WebView webView);

    void onPageFinished(WebView webView, String str);

    void onPageStarted(WebView webView, String str);

    void onProgressChanged(WebView webView, int i);

    void onReceivedError(WebView webView, int i, String str, String str2);

    void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError);

    void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse);

    void reload(WebView webView);
}
