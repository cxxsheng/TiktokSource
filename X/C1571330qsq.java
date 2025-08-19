package X;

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

/* renamed from: X.0qsq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1571330qsq extends AbstractC1571270qsk {
    public final WebView LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public boolean LIZLLL = true;
    public String LJ;
    public String LJFF;
    public C1571440qt1 LJI;
    public InterfaceC1524250peu LJII;
    public final TransmitHandler LJIIIIZZ;
    public final C1571350qss LJIIIZ;

    @Override // com.bytedance.webx.seclink.base.ISecLinkStrategy
    public final boolean canGoBack() {
        return AbstractC1571270qsk.LIZJ(this.LIZ, true);
    }

    @Override // com.bytedance.webx.seclink.base.ISecLinkStrategy
    public final void prepare() {
        this.LIZLLL = true;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        C1571430qt0.LIZ("AsyncSecStrategy");
    }

    @Override // com.bytedance.webx.seclink.base.ISecLinkStrategy
    public final boolean handleGoBack() {
        if (!AbstractC1571270qsk.LIZJ(this.LIZ, false)) {
            return false;
        }
        this.LIZ.goBackOrForward(-2);
        C1571430qt0.LIZ("AsyncSecStrategy");
        this.LJI = null;
        return true;
    }

    @Override // com.bytedance.webx.seclink.base.ISecLinkStrategy
    public final void LIZ(InterfaceC1524250peu interfaceC1524250peu) {
        this.LJII = interfaceC1524250peu;
    }

    public final int LJI(String str) {
        if (C1571470qt4.LJ(this.LJ, str)) {
            return 1;
        }
        if (this.LIZLLL) {
            this.LIZLLL = false;
            return 2;
        }
        return 3;
    }

    @Override // com.bytedance.webx.seclink.base.ISecLinkStrategy
    public final String handleLoadUrl(String str) throws JSONException {
        String strLIZ = str;
        this.LJ = strLIZ;
        LJIIIIZZ(strLIZ, null);
        int iLIZLLL = LIZLLL(strLIZ, this.LIZIZ);
        ReportUtil.LIZIZ(iLIZLLL, 2, strLIZ, this.LIZIZ, "sec_link_strategy");
        if (iLIZLLL == 0) {
            String str2 = this.LIZJ;
            String str3 = this.LIZIZ;
            strLIZ = C1571470qt4.LIZ(strLIZ, -1, str2, str3, "sec_link_strategy", LJFF(str3, strLIZ));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleLoadUrl : first force check :");
            sb.append(strLIZ);
            StringBuilderCache.release(sb);
            C1571430qt0.LIZ("AsyncSecStrategy");
        }
        this.LIZLLL = true;
        return strLIZ;
    }

    @Override // com.bytedance.webx.seclink.base.ISecLinkStrategy
    public final boolean LIZIZ(String str) {
        int iLIZLLL;
        String str2;
        C1557280qWB c1557280qWB;
        try {
            LJII(str);
            iLIZLLL = LIZLLL(str, this.LIZIZ);
            ReportUtil.LIZJ(iLIZLLL, 1, str, this.LIZIZ, "sec_link_strategy");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.webx.sec1.ba.im.AsyncSecStrategy", "syhovurloa", "java/lang/Exception", ProfileManager.VERSION);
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
            return LJ(LJI(str), str, true);
        }
        C1571440qt1 c1571440qt12 = this.LJI;
        if (c1571440qt12 != null && (c1557280qWB = c1571440qt12.LIZIZ) != null && c1557280qWB.LIZJ == 9) {
            return LJ(LJI(str), str, true);
        }
        return false;
    }

    public final void LJII(String str) {
        String str2;
        C1571440qt1 c1571440qt1 = this.LJI;
        if (c1571440qt1 != null) {
            str2 = c1571440qt1.LIZ;
        } else {
            str2 = "";
        }
        if (C1571470qt4.LJ(str2, str) && C1571470qt4.LJ(this.LJ, str)) {
            C1557280qWB c1557280qWB = new C1557280qWB(str);
            c1557280qWB.LIZLLL = false;
            c1557280qWB.LIZJ = 0;
            C1571550qtC.LIZ().LIZLLL(this.LIZIZ, str, c1557280qWB);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleLoadUrl save first check in cache :");
            sb.append(str);
            StringBuilderCache.release(sb);
            C1571430qt0.LIZ("AsyncSecStrategy");
        }
        if (C1571470qt4.LJFF(str, this.LIZIZ)) {
            this.LJFF = str;
        }
    }

    @Override // com.bytedance.webx.seclink.base.ISecLinkStrategy
    public final void handleOverrideUrlLoading(String str) {
        String str2;
        C1557280qWB c1557280qWB;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleOverrideUrlLoading :");
        sb.append(str);
        StringBuilderCache.release(sb);
        C1571430qt0.LIZ("AsyncSecStrategy");
        try {
            LJII(str);
            int iLIZLLL = LIZLLL(str, this.LIZIZ);
            ReportUtil.LIZJ(iLIZLLL, 0, str, this.LIZIZ, "sec_link_strategy");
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
                LJ(LJI(str), str, false);
                return;
            }
            C1571440qt1 c1571440qt12 = this.LJI;
            if (c1571440qt12 != null && (c1557280qWB = c1571440qt12.LIZIZ) != null && c1557280qWB.LIZJ == 9) {
                LJ(LJI(str), str, false);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.webx.sec1.ba.im.AsyncSecStrategy", "hovurloa", "java/lang/Exception", ProfileManager.VERSION);
        }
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

    public final void LJIIIIZZ(String str, C1557280qWB c1557280qWB) {
        if (this.LJI == null) {
            this.LJI = new C1571440qt1();
        }
        C1571440qt1 c1571440qt1 = this.LJI;
        c1571440qt1.LIZ = str;
        c1571440qt1.LIZIZ = c1557280qWB;
    }

    public C1571330qsq(WebView webView, String str) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AsyncSecStrategy_<init>_mainHandler");
        this.LJIIIIZZ = transmitHandler;
        this.LJIIIZ = new C1571350qss(this);
        this.LIZ = webView;
        this.LIZIZ = str;
        this.LIZJ = "";
    }

    public final boolean LJ(final int i, final String str, boolean z) throws JSONException {
        C1557280qWB c1557280qWBLIZIZ = C1571550qtC.LIZ().LIZIZ(this.LIZIZ, str);
        if (c1557280qWBLIZIZ == null) {
            if (LIZLLL(str, this.LIZIZ) == 0) {
                if (z) {
                    try {
                        C1557280qWB c1557280qWB = (C1557280qWB) C1571470qt4.LIZIZ(i, str, this.LIZJ, this.LIZIZ, "sec_link_strategy", LJFF(this.LIZIZ, str), true).get(C1571500qt7.LIZJ().LJ(), TimeUnit.MILLISECONDS);
                        InterfaceC1524250peu interfaceC1524250peu = this.LJII;
                        if (interfaceC1524250peu != null && c1557280qWB != null) {
                            interfaceC1524250peu.LIZ(this.LIZ, c1557280qWB);
                        }
                        if (c1557280qWB.LIZIZ && c1557280qWB.LIZLLL) {
                            LJIIIIZZ(str, c1557280qWB);
                            WebView webView = this.LIZ;
                            String str2 = this.LIZJ;
                            String str3 = this.LIZIZ;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, C1571470qt4.LIZ(str, c1557280qWB.LIZJ, str2, str3, "sec_link_strategy", LJFF(str3, str)));
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onSuccess url : ");
                            sb.append(str);
                            sb.append(", response : ");
                            sb.append(c1557280qWB);
                            StringBuilderCache.release(sb);
                            C1571430qt0.LIZJ("AsyncSecStrategy");
                            return true;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onFail url : ");
                        sb2.append(str);
                        StringBuilderCache.release(sb2);
                        C1571430qt0.LIZIZ("AsyncSecStrategy");
                        return false;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.webx.sec1.ba.im.AsyncSecStrategy", "sych", "java/lang/Exception", ProfileManager.VERSION);
                        return false;
                    }
                }
                LJFF(this.LIZIZ, str);
                this.LJIIIIZZ.postDelayed(new Runnable() { // from class: X.0qsv
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        String str4 = str;
                        if (str4 != null) {
                            C1571330qsq c1571330qsq = this.c;
                            if (c1571330qsq.LIZ != null && str4.equals(c1571330qsq.LJFF)) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("checkUrlSafely : send seclink request :");
                                sb3.append(str);
                                StringBuilderCache.release(sb3);
                                C1571430qt0.LIZ("AsyncSecStrategy");
                                String str5 = str;
                                C1571330qsq c1571330qsq2 = this.c;
                                String str6 = c1571330qsq2.LIZJ;
                                String str7 = c1571330qsq2.LIZIZ;
                                C1571470qt4.LIZJ(str5, str6, str7, i, c1571330qsq2.LJFF(str7, str5), "sec_link_strategy", this.c.LJIIIZ, false);
                                return;
                            }
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("checkUrlSafely url is not same with current task: ");
                        sb4.append(str);
                        sb4.append("  urlFromOverride : ");
                        sb4.append(this.c.LJFF);
                        StringBuilderCache.release(sb4);
                        C1571430qt0.LIZJ("AsyncSecStrategy");
                    }
                }, 100L);
                return false;
            }
        } else {
            InterfaceC1524250peu interfaceC1524250peu2 = this.LJII;
            if (interfaceC1524250peu2 != null) {
                interfaceC1524250peu2.LIZ(this.LIZ, c1557280qWBLIZIZ);
            }
            ReportUtil.LIZLLL(str, this.LIZIZ, "sec_link_strategy", "url_verify", c1557280qWBLIZIZ.LIZLLL);
            if (c1557280qWBLIZIZ.LIZLLL) {
                LJIIIIZZ(str, c1557280qWBLIZIZ);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("checkUrlSafely : jump seclink page directly : ");
                sb3.append(str);
                StringBuilderCache.release(sb3);
                C1571430qt0.LIZ("AsyncSecStrategy");
                GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(this.LIZ, C1571470qt4.LIZ(str, -1, this.LIZJ, this.LIZIZ, "sec_link_strategy", null));
                return true;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("checkUrlSafely : safe url : ");
            sb4.append(str);
            StringBuilderCache.release(sb4);
            C1571430qt0.LIZ("AsyncSecStrategy");
        }
        return false;
    }
}
