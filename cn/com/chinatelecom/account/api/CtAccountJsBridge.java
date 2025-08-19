package cn.com.chinatelecom.account.api;

import android.os.Handler;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes49.dex */
public class CtAccountJsBridge implements cn.com.chinatelecom.account.api.b.a {
    public static final String TAG = "CtAccountJsBridge";
    public static Handler mHandler;
    public a callback;
    public WebView mWebView;

    public interface a {
        void a(String str);
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CtAccountJsBridge_<clinit>_mHandler");
        mHandler = transmitHandler;
    }

    public CtAccountJsBridge(WebView webView) {
        this.mWebView = webView;
    }

    public CtAccountJsBridge(a aVar) {
        this.callback = aVar;
    }

    @Override // cn.com.chinatelecom.account.api.b.a
    public void callbackPreCode(final String str) {
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("callbackPreCode:");
        sb.append(str);
        CtAuth.info(str2, StringBuilderCache.release(sb));
        mHandler.post(new Runnable() { // from class: cn.com.chinatelecom.account.api.CtAccountJsBridge.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                CtAccountJsBridge ctAccountJsBridge = CtAccountJsBridge.this;
                if (ctAccountJsBridge.mWebView != null) {
                    WebView webView = ctAccountJsBridge.mWebView;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("javascript:ejsBridge.callbackPreCode('");
                    sb2.append(str);
                    sb2.append("')");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, StringBuilderCache.release(sb2));
                    return;
                }
                a aVar = ctAccountJsBridge.callback;
                if (aVar != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("javascript:ejsBridge.callbackPreCode('");
                    sb3.append(str);
                    sb3.append("')");
                    aVar.a(StringBuilderCache.release(sb3));
                }
            }
        });
    }

    @Override // cn.com.chinatelecom.account.api.b.a
    public void callbackPreCodeParams(final String str) {
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("callbackPreCodeParams:");
        sb.append(str);
        CtAuth.info(str2, StringBuilderCache.release(sb));
        mHandler.post(new Runnable() { // from class: cn.com.chinatelecom.account.api.CtAccountJsBridge.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                CtAccountJsBridge ctAccountJsBridge = CtAccountJsBridge.this;
                if (ctAccountJsBridge.mWebView != null) {
                    WebView webView = ctAccountJsBridge.mWebView;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("javascript:ejsBridge.callbackPreCodeParams('");
                    sb2.append(str);
                    sb2.append("')");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, StringBuilderCache.release(sb2));
                    return;
                }
                a aVar = ctAccountJsBridge.callback;
                if (aVar != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("javascript:ejsBridge.callbackPreCodeParams('");
                    sb3.append(str);
                    sb3.append("')");
                    aVar.a(StringBuilderCache.release(sb3));
                }
            }
        });
    }

    @JavascriptInterface
    public void getPreCodeParams(String str) {
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPreCodeParams:");
        sb.append(str);
        CtAuth.info(str2, StringBuilderCache.release(sb));
        CtAuth.getInstance().getPreCodeParamsByJs(str, this);
    }

    @JavascriptInterface
    public void requestPreCode(String str) {
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestPreCode:");
        sb.append(str);
        CtAuth.info(str2, StringBuilderCache.release(sb));
        CtAuth.getInstance().requestPreCodeByJs(str, this);
    }
}
