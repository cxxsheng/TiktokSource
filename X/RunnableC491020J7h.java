package X;

import android.R;
import android.app.Activity;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.minigame.merge.miniapp.WebViewManager;
import com.minigame.merge.miniapp.extraWeb.control.ModalWebViewControl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import t.TimonTransmit;

/* renamed from: X.0J7h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class RunnableC491020J7h implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Activity a;
    public final /* synthetic */ Uri b;
    public final /* synthetic */ C0J4E c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ String e;
    public final /* synthetic */ String f;
    public final /* synthetic */ C491110J7q g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ ModalWebViewControl i;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        int iGenerateViewId = View.generateViewId();
        final WebView webView = new WebView(this.a);
        webView.setBackgroundColor(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(webView, new C0JS3(this, this.i.getAppContext(), new boolean[]{true}, iGenerateViewId));
        C489960J3f c489960J3f = new C489960J3f(this.i.getAppContext(), webView, iGenerateViewId);
        C0JPH c0jph = new C0JPH(this.i.getAppContext(), c489960J3f);
        c489960J3f.LIZJ = c0jph;
        webView.addJavascriptInterface(c0jph, "ttJSCore");
        new C0JQ1(webView.getSettings()).LIZ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, this.f);
        synchronized (this.i) {
            this.i.mModalWebViewRenderArray.put(iGenerateViewId, c489960J3f);
            this.i.mModalWebViewIndex.put(Integer.valueOf(iGenerateViewId), Integer.valueOf(this.g.LJ));
        }
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) this.a.findViewById(R.id.content), 0);
        C491110J7q c491110J7q = this.g;
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(c491110J7q.LIZJ, c491110J7q.LIZLLL);
        C491110J7q c491110J7q2 = this.g;
        marginLayoutParams.leftMargin = c491110J7q2.LIZ;
        marginLayoutParams.topMargin = c491110J7q2.LIZIZ;
        viewGroup.addView(webView, this.i.getModalWebViewInsertIndex(viewGroup, iGenerateViewId), marginLayoutParams);
        C491110J7q c491110J7q3 = this.g;
        if (c491110J7q3.LIZ > 0 || c491110J7q3.LIZIZ > 0) {
            TimonTransmit.android_view_View_post(webView, new Runnable() { // from class: X.0J7i
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) webView.getLayoutParams();
                    int i = marginLayoutParams2.leftMargin;
                    C491110J7q c491110J7q4 = this.b.g;
                    int i2 = c491110J7q4.LIZ;
                    if (i != i2) {
                        marginLayoutParams2.leftMargin = i2;
                    }
                    int i3 = marginLayoutParams2.topMargin;
                    int i4 = c491110J7q4.LIZIZ;
                    if (i3 != i4) {
                        marginLayoutParams2.topMargin = i4;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(webView, marginLayoutParams2);
                }
            });
        }
        WebViewManager webViewManager = (WebViewManager) this.i.getAppContext().getService(WebViewManager.class);
        if (webViewManager != null) {
            webViewManager.addRender(c489960J3f);
        }
        if (this.h) {
            webView.setVisibility(8);
        }
    }

    public RunnableC491020J7h(ModalWebViewControl modalWebViewControl, Activity activity, Uri uri, C0J4E c0j4e, boolean z, String str, String str2, C491110J7q c491110J7q, boolean z2) {
        this.i = modalWebViewControl;
        this.a = activity;
        this.b = uri;
        this.c = c0j4e;
        this.d = z;
        this.e = str;
        this.f = str2;
        this.g = c491110J7q;
        this.h = z2;
    }
}
