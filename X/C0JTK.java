package X;

import android.R;
import android.app.Activity;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.util.ToolUtils;
import com.tt.miniapp.view.webcore.webclient.WebRenderProcessGoneCallback;
import com.tt.miniapphost.util.TimeMeter;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONException;

/* renamed from: X.0JTK, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JTK implements Runnable {
    public CallbackRunnable _d_p;
    public final TimeMeter a = new TimeMeter();
    public final /* synthetic */ Activity b;
    public final /* synthetic */ C0JTU c;
    public final /* synthetic */ BdpAppContext d;
    public final /* synthetic */ String e;
    public final /* synthetic */ String f;
    public final /* synthetic */ FrameLayout.LayoutParams g;

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0JTM, java.lang.Runnable] */
    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        long j;
        final WebView webView = new WebView(this.b);
        ?? r2 = new Runnable() { // from class: X.0JTM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ToolUtils.clearWebView(webView);
                ((ArrayList) C0JTR.LIZ).remove(webView);
                this.b.c.onPayFail("long time not response");
                C0JTK c0jtk = this.b;
                C0JTR.LIZ(c0jtk.d, c0jtk.e, false, c0jtk.c.LIZ(), this.b.a.stop());
                if (DebugUtil.DEBUGLOG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("long time not response,url:");
                    sb.append(this.b.e);
                    BdpLogger.d("PayManager", StringBuilderCache.release(sb));
                }
            }
        };
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDefaultTextEncodingName("UTF-8");
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        webView.setWebChromeClient(new WebChromeClient());
        C0JTL c0jtl = new C0JTL(this, r2, webView);
        c0jtl.setWebRenderProcessGoneCallback(new WebRenderProcessGoneCallback() { // from class: X.0JTJ
            @Override // com.tt.miniapp.view.webcore.webclient.WebRenderProcessGoneCallback
            public final void processGone(WebView webView2, boolean z) {
                ((LaunchScheduler) this.LIZ.d.getService(LaunchScheduler.class)).onRenderProcessGone(Boolean.valueOf(z));
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(webView, c0jtl);
        if (this.f != null) {
            HashMap map = new HashMap();
            map.put("Referer", this.f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, this.e, map);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, this.e);
        }
        ((ArrayList) C0JTR.LIZ).add(webView);
        if (this.g != null) {
            ((ViewGroup) ((ViewGroup) this.b.findViewById(R.id.content)).getChildAt(0)).addView(webView, this.g);
        }
        int iLIZ = this.c.LIZ();
        if (iLIZ > 0) {
            j = iLIZ;
        } else {
            j = 5000;
        }
        BdpPool.postMain(j, (Runnable) r2);
        this.a.start();
    }

    public C0JTK(Activity activity, FrameLayout.LayoutParams layoutParams, C0JTS c0jts, BdpAppContext bdpAppContext, String str, String str2) {
        this.b = activity;
        this.c = c0jts;
        this.d = bdpAppContext;
        this.e = str;
        this.f = str2;
        this.g = layoutParams;
    }
}
