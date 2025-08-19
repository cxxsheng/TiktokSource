package X;

import Y.ACListenerS42S0100000_4;
import android.app.Activity;
import android.os.Looper;
import android.os.Message;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.browser.LuckyCatBrowserActivity;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONException;

/* renamed from: X.0g6d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1157040g6d {
    public final boolean LIZ;
    public final InterfaceC1156830g6I LIZIZ;
    public volatile PthreadTimer LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public String LJI;
    public final Activity LJII;
    public final InterfaceC1151850fyG LJIIIIZZ;
    public int LJIIIZ;
    public boolean LJIIJ;
    public volatile boolean LJIIJJI;
    public WebView LJIIL;
    public C1157710g7i LJIILIIL;
    public volatile boolean LJIILJJIL;
    public final HandlerC1157060g6f LJIILL;

    public final void LIZIZ() {
        InterfaceC1156830g6I interfaceC1156830g6I = this.LIZIZ;
        if (interfaceC1156830g6I != null && interfaceC1156830g6I.isShowRetryView()) {
            this.LIZIZ.dismissRetryView();
            Activity activity = this.LJII;
            if (activity != null && (activity instanceof LuckyCatBrowserActivity)) {
                ((LuckyCatBrowserActivity) activity).Z3("back_btn");
            }
        }
    }

    public final void LIZLLL() {
        if (this.LIZJ != null) {
            this.LIZJ.cancel();
            this.LIZJ.purge();
            this.LIZJ = null;
        }
    }

    public final void LIZ(String str) {
        if (!LuckyCatConfigManager.getInstance().isEnableShowWebViewLoading()) {
            return;
        }
        InterfaceC1156830g6I interfaceC1156830g6I = this.LIZIZ;
        if (interfaceC1156830g6I != null && interfaceC1156830g6I.isShowLoadingView()) {
            this.LIZIZ.dismissLoadingView();
            C1157710g7i c1157710g7i = this.LJIILIIL;
            if (c1157710g7i != null) {
                c1157710g7i.LIZJ(str);
            }
        }
        Activity activity = this.LJII;
        if (activity != null && (activity instanceof LuckyCatBrowserActivity)) {
            ((LuckyCatBrowserActivity) activity).a4();
        }
    }

    public final void LIZJ(WebView webView, int i, String str) throws JSONException {
        if (LuckyCatConfigManager.getInstance().isEnableWebViewTimeOut()) {
            LIZLLL();
        }
        if (this.LIZIZ != null) {
            LIZ("show_error_view");
            this.LJIIIZ = i;
            InterfaceC1156830g6I interfaceC1156830g6I = this.LIZIZ;
            if (interfaceC1156830g6I != null && !interfaceC1156830g6I.isShowRetryView()) {
                InterfaceC1156830g6I interfaceC1156830g6I2 = this.LIZIZ;
                if (interfaceC1156830g6I2 instanceof InterfaceC1156860g6L) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(i);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb.append(str);
                    StringBuilderCache.release(sb);
                    ((InterfaceC1156860g6L) interfaceC1156830g6I2).LIZIZ();
                } else {
                    interfaceC1156830g6I2.showRetryView();
                }
                Activity activity = this.LJII;
                if (activity != null && (activity instanceof LuckyCatBrowserActivity)) {
                    ((LuckyCatBrowserActivity) activity).a4();
                }
                C1157710g7i c1157710g7i = this.LJIILIIL;
                if (c1157710g7i != null) {
                    c1157710g7i.LJ(i, str);
                }
            }
            try {
                webView.stopLoading();
                GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, "about:blank");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.we.ErrorViewHelper", "showErrorView", "java/lang/Throwable", ProfileManager.VERSION);
                th.getMessage();
                C1160410gC4.LIZ("ErrorViewHelper", th.getMessage());
            }
        }
    }

    public C1157040g6d(FragmentActivity fragmentActivity, InterfaceC1156830g6I interfaceC1156830g6I, InterfaceC1151850fyG interfaceC1151850fyG, boolean z) {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0g6f
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    switch (message.what) {
                        case 90010:
                            InterfaceC1156830g6I interfaceC1156830g6I2 = this.r.LIZIZ;
                            if (interfaceC1156830g6I2 != null && !interfaceC1156830g6I2.isShowRetryView()) {
                                this.r.LJFF = true;
                                break;
                            }
                            break;
                        case 90011:
                            LuckyCatConfigManager.getInstance().foreReport(this.r.LJIIL, "report_blank_detect");
                            break;
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "ErrorViewHelper_<init>_mHandler");
        this.LJIILL = (HandlerC1157060g6f) transmitHandler;
        this.LJII = fragmentActivity;
        this.LJIIIIZZ = interfaceC1151850fyG;
        this.LIZIZ = interfaceC1156830g6I;
        this.LIZ = z;
        interfaceC1156830g6I.setOnRetryClickListener(new ACListenerS42S0100000_4(this, 2));
        if ((!(fragmentActivity instanceof LuckyCatBrowserActivity)) && LuckyCatConfigManager.getInstance().getAppId() == 2329) {
            interfaceC1156830g6I.showCloseBtn();
        }
        interfaceC1156830g6I.setOnCloseClickListener(new ACListenerS42S0100000_4(this, 3));
    }
}
