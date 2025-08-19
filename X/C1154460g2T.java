package X;

import android.app.Activity;
import android.text.TextUtils;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.utils.LuckyCatUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0g2T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1154460g2T extends WebChromeClient {
    public final Activity LIZ;
    public boolean LIZIZ;
    public final WebView LIZJ;
    public final C1157070g6g LIZLLL;
    public final InterfaceC1151850fyG LJ;

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i) {
        InterfaceC1151850fyG interfaceC1151850fyG = this.LJ;
        if (interfaceC1151850fyG != null) {
            interfaceC1151850fyG.DH(webView, i);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTitle(WebView webView, String str) {
        super.onReceivedTitle(webView, str);
        if (this.LIZIZ && this.LIZ != null && !TextUtils.isEmpty(str)) {
            this.LIZ.setTitle(str);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onConsoleMessage(String str, int i, String str2) {
        C1160410gC4.LIZJ("LuckyCatWebChromeClient", str + " -- line " + i);
        try {
            C1157070g6g c1157070g6g = this.LIZLLL;
            if (c1157070g6g != null && c1157070g6g.LIZLLL != null && str != null && str.startsWith("bytedance://") && !TextUtils.isEmpty(str)) {
                try {
                    C1151490fxg.LIZ(str);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.br.LuckyCatBridge3", "checkLogMsg", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            WebView webView = this.LIZJ;
            if (!TextUtils.isEmpty(str) && str.startsWith("luckycat_webview_custom_report_")) {
                try {
                    LuckyCatUtils.LJI(webView, new JSONObject(str.substring(31)));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.ut.LuckyCatUtils", "checkConsoleLogEvent", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ug.sd.lu.im.bro1.we.LuckyCatWebChromeClient", "ocon39me", "java/lang/Exception", ProfileManager.VERSION);
            C1160410gC4.LIZIZ("LuckyCatWebChromeClient", str + " -- line " + i);
        }
    }

    public C1154460g2T(WebView webView, FragmentActivity fragmentActivity, C1157070g6g c1157070g6g, InterfaceC1151850fyG interfaceC1151850fyG) {
        this.LIZ = fragmentActivity;
        this.LIZJ = webView;
        this.LIZLLL = c1157070g6g;
        this.LJ = interfaceC1151850fyG;
    }
}
