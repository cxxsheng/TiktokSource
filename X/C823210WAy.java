package X;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.helios.mark.proxy.AppJumpProxy;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.security.web.safe.SecLinkProcessorStub;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.example.webviewclient_hook_library.WebViewClientUtils;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tencent.connect.auth.a;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0WAy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C823210WAy extends WebViewClient {
    public final /* synthetic */ a LIZ;

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        return WebViewClientUtils.insertActionInMethod(webView, renderProcessGoneDetail);
    }

    public C823210WAy(a aVar) {
        this.LIZ = aVar;
    }

    public final boolean LIZ(String str) throws JSONException {
        Uri uri;
        List<String> pathSegments;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("-->Redirect URL: ");
        sb.append(str);
        C0IFT.LJII("openSDK_LOG.AuthDialog", StringBuilderCache.release(sb));
        if (str.startsWith("auth://browser")) {
            JSONObject jSONObjectLJIILLIIL = C467600IFf.LJIILLIIL(str);
            a aVar = this.LIZ;
            aVar.f14193m = aVar.e();
            if (!this.LIZ.f14193m) {
                if (jSONObjectLJIILLIIL.optString("fail_cb", null) != null) {
                    this.LIZ.a(jSONObjectLJIILLIIL.optString("fail_cb"), "");
                } else if (jSONObjectLJIILLIIL.optInt("fall_to_wv") == 1) {
                    a aVar2 = this.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(this.LIZ.a);
                    String str2 = "?";
                    if (this.LIZ.a.indexOf("?") > -1) {
                        str2 = "&";
                    }
                    sb2.append(str2);
                    aVar2.a = StringBuilderCache.release(sb2);
                    a aVar3 = this.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(this.LIZ.a);
                    sb3.append("browser_error=1");
                    aVar3.a = StringBuilderCache.release(sb3);
                    if (this.LIZ.j != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(this.LIZ.j, this.LIZ.a);
                        return true;
                    }
                } else {
                    String strOptString = jSONObjectLJIILLIIL.optString("redir", null);
                    if (strOptString != null && this.LIZ.j != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(this.LIZ.j, strOptString);
                        return true;
                    }
                }
            }
            return true;
        }
        if (str.startsWith("auth://tauth.qq.com/")) {
            this.LIZ.b.onComplete(C467600IFf.LJIILLIIL(str));
            this.LIZ.dismiss();
            return true;
        }
        if (str.startsWith("auth://cancel")) {
            this.LIZ.b.onCancel();
            this.LIZ.dismiss();
            return true;
        }
        if (str.startsWith("auth://close")) {
            this.LIZ.dismiss();
            return true;
        }
        if (!str.startsWith("download://") && !str.endsWith(".apk")) {
            if (str.startsWith("auth://progress")) {
                try {
                    pathSegments = Uri.parse(str).getPathSegments();
                } catch (Exception unused) {
                }
                if (pathSegments.isEmpty()) {
                    return true;
                }
                int iIntValue = Integer.valueOf(pathSegments.get(0)).intValue();
                if (iIntValue == 0) {
                    this.LIZ.g.setVisibility(8);
                    if (this.LIZ.j != null) {
                        this.LIZ.j.setVisibility(0);
                        return true;
                    }
                } else if (iIntValue == 1) {
                    this.LIZ.g.setVisibility(0);
                }
                return true;
            }
            if (str.startsWith("auth://onLoginSubmit")) {
                try {
                    List<String> pathSegments2 = Uri.parse(str).getPathSegments();
                    if (!pathSegments2.isEmpty()) {
                        this.LIZ.p = pathSegments2.get(0);
                    }
                } catch (Exception unused2) {
                }
                return true;
            }
            if (LIZIZ(this.LIZ.j, str)) {
                return true;
            }
            C0IFT.LJFF("openSDK_LOG.AuthDialog", "-->Redirect URL: return false");
            return false;
        }
        try {
            if (str.startsWith("download://")) {
                uri = Uri.parse(Uri.decode(str.substring(11)));
            } else {
                uri = Uri.parse(Uri.decode(str));
            }
            Intent intent = new Intent("android.intent.action.VIEW", uri);
            intent.addFlags(268435456);
            AppJumpProxy.startActivity(this.LIZ.k, intent, TokenCert.with("bpea-auto_create_com_tencent_connect_auth_a$a_shouldOverrideUrlLoading_android_content_Context_startActivity"));
            return true;
        } catch (Exception e) {
            C0IFT.LIZLLL("openSDK_LOG.AuthDialog", "-->start download activity exception, e: ", e);
            return true;
        }
    }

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
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("-->onPageFinished, url: ");
        sb.append(str);
        C0IFT.LJII("openSDK_LOG.AuthDialog", StringBuilderCache.release(sb));
        this.LIZ.g.setVisibility(8);
        if (this.LIZ.j != null) {
            this.LIZ.j.setVisibility(0);
        }
        if (!TextUtils.isEmpty(str)) {
            QmiHandler.removeCallbacks2(this.LIZ.d, (Runnable) this.LIZ.s.remove(str));
        }
    }

    public static boolean LIZIZ(C823210WAy c823210WAy, WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet)) {
            return c823210WAy.LIZ(str);
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            boolean zShouldOverrideUrlLoading = SecLinkProcessorStub.INSTANCE.shouldOverrideUrlLoading(webView, str);
            System.nanoTime();
            if (zShouldOverrideUrlLoading) {
                return true;
            }
        }
        return c823210WAy.LIZ(str);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("-->onReceivedSslError ");
            sb.append(sslError.getPrimaryError());
            sb.append("请求不合法，请检查手机安全设置，如系统时间、代理等");
            C0IFT.LIZJ("openSDK_LOG.AuthDialog", StringBuilderCache.release(sb));
        } catch (Throwable unused) {
            C0IFT.LIZJ("openSDK_LOG.AuthDialog", "-->onReceivedSslError 请求不合法，请检查手机安全设置，如系统时间、代理等");
        }
        sslErrorHandler.cancel();
    }

    public static boolean LIZJ(C823210WAy c823210WAy, WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            return LIZIZ(c823210WAy, webView, str);
        }
        boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c823210WAy.getClass().getCanonicalName());
        sb.append("@");
        sb.append(c823210WAy.hashCode());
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
        return LIZIZ(c823210WAy, webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("-->onPageStarted, url: ");
        sb.append(str);
        C0IFT.LJII("openSDK_LOG.AuthDialog", StringBuilderCache.release(sb));
        super.onPageStarted(webView, str, bitmap);
        this.LIZ.g.setVisibility(0);
        this.LIZ.q = SystemClock.elapsedRealtime();
        if (!TextUtils.isEmpty(this.LIZ.o)) {
            QmiHandler.removeCallbacks2(this.LIZ.d, (Runnable) this.LIZ.s.remove(this.LIZ.o));
        }
        this.LIZ.o = str;
        final a aVar = this.LIZ;
        final String str2 = aVar.o;
        Runnable runnable = new Runnable(str2) { // from class: X.0IGg
            public CallbackRunnable _d_p;
            public final String a;

            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("-->timeoutUrl: ");
                sb2.append(this.a);
                sb2.append(" | mRetryUrl: ");
                sb2.append(this.b.o);
                C0IFT.LJII("openSDK_LOG.AuthDialog", StringBuilderCache.release(sb2));
                if (this.a.equals(this.b.o)) {
                    this.b.b.LIZIZ(new C467840IGd(9002, "请求页面超时，请稍后重试！", this.b.o));
                    this.b.dismiss();
                }
            }

            {
                this.a = "";
                this.a = str2;
            }
        };
        this.LIZ.s.put(str, runnable);
        this.LIZ.d.postDelayed(runnable, 120000L);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("-->onReceivedError, errorCode: ");
        sb.append(i);
        sb.append(" | description: ");
        sb.append(str);
        C0IFT.LJFF("openSDK_LOG.AuthDialog", StringBuilderCache.release(sb));
        if (!C467600IFf.LJIILJJIL(this.LIZ.k)) {
            this.LIZ.b.LIZIZ(new C467840IGd(9001, "当前网络不可用，请稍后重试！", str2));
            this.LIZ.dismiss();
            return;
        }
        if (!this.LIZ.o.startsWith("https://imgcache.qq.com/ptlogin/static/qzsjump.html?")) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.LIZ.q;
            if (this.LIZ.n < 1 && jElapsedRealtime < this.LIZ.r) {
                a.m(this.LIZ);
                this.LIZ.d.postDelayed(new Runnable() { // from class: X.0WAz
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (this.a.LIZ.j != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(this.a.LIZ.j, this.a.LIZ.o);
                        }
                    }
                }, 500L);
                return;
            } else {
                if (this.LIZ.j == null) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(this.LIZ.j, this.LIZ.a());
                return;
            }
        }
        this.LIZ.b.LIZIZ(new C467840IGd(i, str, str2));
        this.LIZ.dismiss();
    }
}
