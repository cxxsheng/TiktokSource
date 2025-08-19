package X;

import android.text.TextUtils;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.webx.seclink.SecLinkFacade;
import com.bytedance.webx.seclink.util.ReportUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;

/* renamed from: X.0qsp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1571320qsp extends AbstractC1571270qsk {
    public final WebView LIZ;
    public final String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public InterfaceC1524250peu LJ;
    public final TransmitHandler LJFF;
    public C1571440qt1 LJI;
    public final String LJII;
    public final C1571370qsu LJIIIIZZ;

    @Override // com.bytedance.webx.seclink.base.ISecLinkStrategy
    public final boolean canGoBack() {
        return AbstractC1571270qsk.LIZJ(this.LIZ, true);
    }

    @Override // com.bytedance.webx.seclink.base.ISecLinkStrategy
    public final void prepare() {
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJI = null;
        C1571430qt0.LIZ("AsyncSecStrategyV2");
    }

    @Override // com.bytedance.webx.seclink.base.ISecLinkStrategy
    public final boolean handleGoBack() {
        if (!AbstractC1571270qsk.LIZJ(this.LIZ, false)) {
            return false;
        }
        this.LIZ.goBackOrForward(-2);
        this.LJI = null;
        C1571430qt0.LIZ("AsyncSecStrategyV2");
        return true;
    }

    @Override // com.bytedance.webx.seclink.base.ISecLinkStrategy
    public final void LIZ(InterfaceC1524250peu interfaceC1524250peu) {
        this.LJ = interfaceC1524250peu;
    }

    public final int LJI(String str) {
        if (C1571470qt4.LJ(this.LIZJ, str)) {
            return 1;
        }
        return 3;
    }

    @Override // com.bytedance.webx.seclink.base.ISecLinkStrategy
    public final boolean LIZIZ(String str) {
        int iLIZLLL;
        String str2;
        C1557280qWB c1557280qWB;
        try {
            if (C1571470qt4.LJFF(str, this.LIZIZ)) {
                this.LIZLLL = str;
            }
            iLIZLLL = LIZLLL(str, this.LIZIZ);
            ReportUtil.LIZJ(iLIZLLL, 1, str, this.LIZIZ, "sec_link_strategy_v2");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.webx.sec1.ba.im.AsyncSecStrategyV2", "syhovurloa", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (iLIZLLL != 0) {
            return false;
        }
        C1571440qt1 c1571440qt1 = this.LJI;
        if (c1571440qt1 != null) {
            str2 = c1571440qt1.LIZ;
        } else {
            str2 = "";
        }
        if (!C1571470qt4.LJ(str2, str)) {
            return LJ(LJI(str), str, true, false);
        }
        C1571440qt1 c1571440qt12 = this.LJI;
        if (c1571440qt12 != null && (c1557280qWB = c1571440qt12.LIZIZ) != null && c1557280qWB.LIZJ == 9) {
            return LJ(LJI(str), str, true, false);
        }
        return false;
    }

    @Override // com.bytedance.webx.seclink.base.ISecLinkStrategy
    public final String handleLoadUrl(String str) throws JSONException {
        boolean z;
        C1571630qtK c1571630qtK;
        if (this.LIZJ == null) {
            this.LIZJ = str;
        }
        int iLIZLLL = LIZLLL(str, this.LIZIZ);
        C1571500qt7 c1571500qt7LIZJ = C1571500qt7.LIZJ();
        C1571600qtH c1571600qtHLIZLLL = c1571500qt7LIZJ.LIZLLL(this.LIZIZ);
        if (c1571600qtHLIZLLL != null) {
            z = c1571600qtHLIZLLL.LIZJ;
        } else {
            C1557320qWF c1557320qWFLIZIZ = c1571500qt7LIZJ.LIZIZ();
            if (c1557320qWFLIZIZ != null && (c1571630qtK = c1557320qWFLIZIZ.LIZJ) != null) {
                z = c1571630qtK.LIZIZ;
            } else {
                z = true;
            }
        }
        boolean z2 = !z;
        ReportUtil.LIZIZ(iLIZLLL, z2 ? 1 : 0, str, this.LIZIZ, "sec_link_strategy_v2");
        if (iLIZLLL == 0) {
            this.LIZLLL = str;
            LJII(str, null);
            LJ(LJI(str), str, z2, true);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleLoadUrl : first force check :");
            sb.append(str);
            StringBuilderCache.release(sb);
            C1571430qt0.LIZ("AsyncSecStrategyV2");
        }
        return str;
    }

    @Override // com.bytedance.webx.seclink.base.ISecLinkStrategy
    public final void handleOverrideUrlLoading(String str) {
        boolean z;
        C1571630qtK c1571630qtK;
        int i;
        String str2;
        C1557280qWB c1557280qWB;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleOverrideUrlLoading :");
        sb.append(str);
        StringBuilderCache.release(sb);
        C1571430qt0.LIZ("AsyncSecStrategyV2");
        try {
            if (C1571470qt4.LJFF(str, this.LIZIZ)) {
                this.LIZLLL = str;
            }
            int iLIZLLL = LIZLLL(str, this.LIZIZ);
            C1571500qt7 c1571500qt7LIZJ = C1571500qt7.LIZJ();
            C1571600qtH c1571600qtHLIZLLL = c1571500qt7LIZJ.LIZLLL(this.LIZIZ);
            boolean z2 = true;
            if (c1571600qtHLIZLLL != null) {
                z = c1571600qtHLIZLLL.LIZJ;
            } else {
                C1557320qWF c1557320qWFLIZIZ = c1571500qt7LIZJ.LIZIZ();
                if (c1557320qWFLIZIZ != null && (c1571630qtK = c1557320qWFLIZIZ.LIZJ) != null) {
                    z = c1571630qtK.LIZIZ;
                } else {
                    z = true;
                }
            }
            String str3 = this.LIZIZ;
            if (z) {
                i = 0;
            } else {
                i = 1;
            }
            ReportUtil.LIZJ(iLIZLLL, i, str, str3, "sec_link_strategy_v2");
            if (iLIZLLL != 0) {
                return;
            }
            C1571440qt1 c1571440qt1 = this.LJI;
            if (c1571440qt1 != null) {
                str2 = c1571440qt1.LIZ;
            } else {
                str2 = "";
            }
            if (!C1571470qt4.LJ(str2, str)) {
                int iLJI = LJI(str);
                if (z) {
                    z2 = false;
                }
                LJ(iLJI, str, z2, false);
                return;
            }
            C1571440qt1 c1571440qt12 = this.LJI;
            if (c1571440qt12 != null && (c1557280qWB = c1571440qt12.LIZIZ) != null && c1557280qWB.LIZJ == 9) {
                int iLJI2 = LJI(str);
                if (z) {
                    z2 = false;
                }
                LJ(iLJI2, str, z2, false);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.webx.sec1.ba.im.AsyncSecStrategyV2", "hovurloa", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractC1571270qsk
    public final int LIZLLL(String str, String str2) {
        if (!C1571500qt7.LJII(str2)) {
            C1571430qt0.LIZ("AsyncSecStrategyV2");
            return 6;
        }
        return super.LIZLLL(str, str2);
    }

    public final Map<String, Object> LJFF(String str, String str2) {
        C1557180qW1 c1557180qW1 = SecLinkFacade.LIZIZ;
        InterfaceC900103Wy interfaceC900103Wy = null;
        if (c1557180qW1 == null || c1557180qW1.LJIIIIZZ == null) {
            return null;
        }
        if (c1557180qW1 != null) {
            interfaceC900103Wy = c1557180qW1.LJIIIIZZ;
        }
        return interfaceC900103Wy.LIZ(str, str2);
    }

    public final void LJII(String str, C1557280qWB c1557280qWB) {
        if (this.LJI == null) {
            this.LJI = new C1571440qt1();
        }
        C1571440qt1 c1571440qt1 = this.LJI;
        c1571440qt1.LIZ = str;
        c1571440qt1.LIZIZ = c1557280qWB;
    }

    public C1571320qsp(WebView webView, String str) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AsyncSecStrategyV2_<init>_mainHandler");
        this.LJFF = transmitHandler;
        this.LJIIIIZZ = new C1571370qsu(this);
        this.LIZ = webView;
        this.LIZIZ = str;
        this.LJII = "";
    }

    public final boolean LJ(final int i, final String str, boolean z, final boolean z2) {
        boolean z3 = false;
        if (z) {
            try {
                C1557280qWB c1557280qWB = (C1557280qWB) C1571470qt4.LIZIZ(i, str, this.LJII, this.LIZIZ, "sec_link_strategy_v2", LJFF(this.LIZIZ, str), z2).get(C1571500qt7.LIZJ().LJ(), TimeUnit.MILLISECONDS);
                InterfaceC1524250peu interfaceC1524250peu = this.LJ;
                if (interfaceC1524250peu != null) {
                    if (c1557280qWB == null) {
                        return false;
                    }
                    interfaceC1524250peu.LIZ(this.LIZ, c1557280qWB);
                } else if (c1557280qWB == null) {
                    return false;
                }
                if (!c1557280qWB.LIZIZ || !c1557280qWB.LIZLLL) {
                    return false;
                }
                LJII(str, c1557280qWB);
                WebView webView = this.LIZ;
                String str2 = this.LJII;
                String str3 = this.LIZIZ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, C1571470qt4.LIZ(str, c1557280qWB.LIZJ, str2, str3, "sec_link_strategy_v2", LJFF(str3, str)));
                z3 = true;
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.webx.sec1.ba.im.AsyncSecStrategyV2", "sych", "java/lang/Exception", ProfileManager.VERSION);
                return z3;
            }
        }
        final Map<String, Object> mapLJFF = LJFF(this.LIZIZ, str);
        if (!TextUtils.isEmpty(str)) {
            this.LJFF.postDelayed(new Runnable() { // from class: X.0qsw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    String str4 = str;
                    if (str4 != null) {
                        C1571320qsp c1571320qsp = this.e;
                        if (c1571320qsp.LIZ != null && str4.equals(c1571320qsp.LIZLLL)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("checkUrlSafely : send seclink request :");
                            sb.append(str);
                            StringBuilderCache.release(sb);
                            C1571430qt0.LIZ("AsyncSecStrategyV2");
                            String str5 = str;
                            C1571320qsp c1571320qsp2 = this.e;
                            C1571470qt4.LIZJ(str5, c1571320qsp2.LJII, c1571320qsp2.LIZIZ, i, mapLJFF, "sec_link_strategy_v2", c1571320qsp2.LJIIIIZZ, z2);
                        }
                    }
                }
            }, 100L);
        }
        return false;
    }
}
