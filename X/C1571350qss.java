package X;

import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0qss, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1571350qss implements InterfaceC1571670qtO {
    public final /* synthetic */ C1571330qsq LIZ;

    public C1571350qss(C1571330qsq c1571330qsq) {
        this.LIZ = c1571330qsq;
    }

    @Override // X.InterfaceC1571670qtO
    public final void onFail(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFail url : ");
        sb.append(str);
        sb.append(", message : ");
        sb.append(str2);
        StringBuilderCache.release(sb);
        C1571430qt0.LIZIZ("AsyncSecStrategy");
    }

    @Override // X.InterfaceC1571670qtO
    public final void LIZ(final String str, C1557280qWB c1557280qWB) {
        if (c1557280qWB != null) {
            C1571330qsq c1571330qsq = this.LIZ;
            InterfaceC1524250peu interfaceC1524250peu = c1571330qsq.LJII;
            if (interfaceC1524250peu != null) {
                interfaceC1524250peu.LIZ(c1571330qsq.LIZ, c1557280qWB);
            }
            if (c1557280qWB.LIZLLL) {
                this.LIZ.LJIIIIZZ(str, c1557280qWB);
                this.LIZ.LJIIIIZZ.post(new Runnable() { // from class: X.0qsr
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            C1571330qsq c1571330qsq2 = this.b.LIZ;
                            if (c1571330qsq2.LIZ != null && str.equals(c1571330qsq2.LJFF)) {
                                C1571330qsq c1571330qsq3 = this.b.LIZ;
                                WebView webView = c1571330qsq3.LIZ;
                                String str2 = str;
                                String str3 = c1571330qsq3.LIZJ;
                                String str4 = c1571330qsq3.LIZIZ;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, C1571470qt4.LIZ(str2, -1, str3, str4, "sec_link_strategy", c1571330qsq3.LJFF(str4, str2)));
                                return;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onSuccess url is not same with current，task url: ");
                            sb.append(str);
                            sb.append(" urlFromOverride : ");
                            sb.append(this.b.LIZ.LJFF);
                            StringBuilderCache.release(sb);
                            C1571430qt0.LIZJ("AsyncSecStrategy");
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.webx.sec1.ba.im.AsyncSecStrategy$2$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            if (C1571430qt0.LIZ) {
                                C0H2Q.LIZ("AsyncSecStrategy");
                            }
                        }
                    }
                });
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSuccess url : ");
        sb.append(str);
        sb.append(", response : ");
        sb.append(c1557280qWB);
        StringBuilderCache.release(sb);
        C1571430qt0.LIZJ("AsyncSecStrategy");
    }
}
