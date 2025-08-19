package X;

import android.R;
import android.app.Activity;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONException;

/* renamed from: X.12N4, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12N4 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Activity a;
    public final /* synthetic */ C12N7 b;
    public final /* synthetic */ BdpAppContext c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ FrameLayout.LayoutParams f;

    /* JADX WARN: Type inference failed for: r3v0, types: [X.12N5, java.lang.Runnable] */
    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        final WebView webView = new WebView(this.a);
        ?? r3 = new Runnable() { // from class: X.12N5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19819012Zl.LIZ(webView);
                ((ArrayList) C12N6.LIZ).remove(webView);
                C12KK c12kk = (C12KK) this.b.b;
                c12kk.getClass();
                c12kk.LIZ.onPayFail("long time not response");
            }
        };
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDefaultTextEncodingName("UTF-8");
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        webView.setWebChromeClient(new WebChromeClient());
        GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(webView, new C21712419rT(this, this.c, r3, webView));
        HashMap map = new HashMap();
        map.put("Referer", this.d);
        GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, this.e, map);
        ((ArrayList) C12N6.LIZ).add(webView);
        if (this.f != null) {
            ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) this.a.findViewById(R.id.content), 0)).addView(webView, this.f);
        }
        BdpPool.postMain(5000L, (Runnable) r3);
    }

    public C12N4(Activity activity, FrameLayout.LayoutParams layoutParams, BdpAppContext bdpAppContext, C12KK c12kk, String str, String str2) {
        this.a = activity;
        this.b = c12kk;
        this.c = bdpAppContext;
        this.d = str;
        this.e = str2;
        this.f = layoutParams;
    }
}
