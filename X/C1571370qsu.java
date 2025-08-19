package X;

import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0qsu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1571370qsu implements InterfaceC1571670qtO {
    public final /* synthetic */ C1571320qsp LIZ;

    public C1571370qsu(C1571320qsp c1571320qsp) {
        this.LIZ = c1571320qsp;
    }

    @Override // X.InterfaceC1571670qtO
    public final void onFail(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFail url : ");
        sb.append(str);
        sb.append(", message : ");
        sb.append(str2);
        StringBuilderCache.release(sb);
        C1571430qt0.LIZIZ("AsyncSecStrategyV2");
    }

    @Override // X.InterfaceC1571670qtO
    public final void LIZ(final String str, final C1557280qWB c1557280qWB) {
        if (c1557280qWB != null) {
            C1571320qsp c1571320qsp = this.LIZ;
            InterfaceC1524250peu interfaceC1524250peu = c1571320qsp.LJ;
            if (interfaceC1524250peu != null) {
                interfaceC1524250peu.LIZ(c1571320qsp.LIZ, c1557280qWB);
            }
            if (c1557280qWB.LIZLLL) {
                this.LIZ.LJII(str, c1557280qWB);
                this.LIZ.LJFF.post(new Runnable() { // from class: X.0qst
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            C1571320qsp c1571320qsp2 = this.c.LIZ;
                            if (c1571320qsp2.LIZ != null && str.equals(c1571320qsp2.LIZLLL)) {
                                C1571320qsp c1571320qsp3 = this.c.LIZ;
                                WebView webView = c1571320qsp3.LIZ;
                                String str2 = str;
                                String str3 = c1571320qsp3.LJII;
                                String str4 = c1571320qsp3.LIZIZ;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, C1571470qt4.LIZ(str2, c1557280qWB.LIZJ, str3, str4, "sec_link_strategy_v2", c1571320qsp3.LJFF(str4, str2)));
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.webx.sec1.ba.im.AsyncSecStrategyV2$2$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            if (C1571430qt0.LIZ) {
                                C0H2Q.LIZ("AsyncSecStrategyV2");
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
        C1571430qt0.LIZJ("AsyncSecStrategyV2");
    }
}
