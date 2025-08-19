package Y;

import X.C0WBX;
import android.os.Looper;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.accountseal.view.BdAccountSealActivity;
import com.bytedance.accountseal.view.SealWebView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class ARunnableS45S1100000_20 implements Runnable {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$1(ARunnableS45S1100000_20 aRunnableS45S1100000_20) {
        BdAccountSealActivity this$0 = (BdAccountSealActivity) aRunnableS45S1100000_20.l1;
        String str = aRunnableS45S1100000_20.s0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        SealWebView sealWebView = this$0.b;
        if (sealWebView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(sealWebView, str);
        }
    }

    public static final void run$0(ARunnableS45S1100000_20 aRunnableS45S1100000_20) {
        WebView webView;
        C0WBX this$0 = (C0WBX) aRunnableS45S1100000_20.l1;
        String jsCode = aRunnableS45S1100000_20.s0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(jsCode, "$jsCode");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) && (webView = this$0.LIZIZ) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("javascript:window.Native2JSBridge._handleMessageFromApp(");
            sb.append(jsCode);
            sb.append(')');
            webView.evaluateJavascript(StringBuilderCache.release(sb), null);
        }
    }

    public ARunnableS45S1100000_20(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
