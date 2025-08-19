package X;

import android.webkit.WebView;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.security.web.safe.SecLinkProcessorStub;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.util.ToolUtils;
import com.tt.miniapp.view.webcore.webclient.BaseWebViewClient;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;

/* renamed from: X.0JTL, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0JTL extends BaseWebViewClient {
    public final /* synthetic */ Runnable LIZ;
    public final /* synthetic */ WebView LIZIZ;
    public final /* synthetic */ C0JTK LIZJ;

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
            return LIZJ(this, webView, str);
        }
        if (LIZJ(this, webView, str)) {
            return true;
        }
        try {
            return SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().shouldOverrideUrlLoading(webView, str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.se.bu.pay1.PayManager$2$2", "com_bytedance_bdp_app_miniapp_se_business_pay_PayManager$2$2_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public final boolean LIZ(WebView webView, String str) {
        if (this.LIZJ.c.LIZIZ(str)) {
            BdpPool.cancelRunnable(this.LIZ);
            C0JTR.LIZ(this.LIZJ.d, str, true, r0.c.LIZ(), this.LIZJ.a.stop());
            BdpPool.runOnMain(new Runnable() { // from class: X.0JTN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ToolUtils.clearWebView(this.a.LIZIZ);
                    ((ArrayList) C0JTR.LIZ).remove(this.a.LIZIZ);
                }
            });
            C0JTK c0jtk = this.LIZJ;
            if (C0JTR.LIZJ(c0jtk.b, str, c0jtk.c)) {
                return true;
            }
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }

    public C0JTL(C0JTK c0jtk, C0JTM c0jtm, WebView webView) {
        this.LIZJ = c0jtk;
        this.LIZ = c0jtm;
        this.LIZIZ = webView;
    }

    public static boolean LIZIZ(C0JTL c0jtl, WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet)) {
            return c0jtl.LIZ(webView, str);
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            boolean zShouldOverrideUrlLoading = SecLinkProcessorStub.INSTANCE.shouldOverrideUrlLoading(webView, str);
            System.nanoTime();
            if (zShouldOverrideUrlLoading) {
                return true;
            }
        }
        return c0jtl.LIZ(webView, str);
    }

    public static boolean LIZJ(C0JTL c0jtl, WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            return LIZIZ(c0jtl, webView, str);
        }
        boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c0jtl.getClass().getCanonicalName());
        sb.append("@");
        sb.append(c0jtl.hashCode());
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("MultiPlatformSecurityLancet.shouldOverrideUrlLoading: permit=");
        sb2.append(!zShouldOverrideUrlLoading);
        sb2.append(" url: ");
        sb2.append(str);
        StringBuilderCache.release(sb2);
        if (zShouldOverrideUrlLoading || TeenInnerServiceProxy.INSTANCE.shouldOverrideUrlLoading(webView, str)) {
            return true;
        }
        return LIZIZ(c0jtl, webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        BdpPool.cancelRunnable(this.LIZ);
        BdpPool.runOnMain(new Runnable() { // from class: X.0JTO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ToolUtils.clearWebView(this.a.LIZIZ);
                ((ArrayList) C0JTR.LIZ).remove(this.a.LIZIZ);
            }
        });
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceivedError:");
        sb.append(str);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(str2);
        BdpLogger.e("PayManager", StringBuilderCache.release(sb));
        this.LIZJ.c.onPayFail(str);
    }
}
