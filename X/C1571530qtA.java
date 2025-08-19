package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0qtA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1571530qtA {
    public static volatile C1571530qtA LIZJ = null;
    public static InterfaceC1274130j9U LIZLLL = null;
    public static int LJ = 0;
    public static long LJFF = 0;
    public static long LJI = 0;
    public static long LJII = 50;
    public static long LJIIIIZZ = 1800000;
    public static long LJIIIZ = 1800000;
    public C1571590qtG LIZ;
    public final ConcurrentHashMap<String, List<C1571610qtI>> LIZIZ = new ConcurrentHashMap<>();

    public static C1571530qtA LIZIZ() {
        if (LIZJ == null) {
            synchronized (C1571530qtA.class) {
                if (LIZJ == null) {
                    LIZJ = new C1571530qtA();
                }
            }
        }
        return LIZJ;
    }

    public final void LIZ(C1571610qtI c1571610qtI, C1557280qWB c1557280qWB, String str) {
        if (c1571610qtI == null) {
            return;
        }
        String strLIZ = C1571590qtG.LIZ(c1571610qtI.LIZ, c1571610qtI.LIZIZ, c1571610qtI.LIZJ);
        if (TextUtils.isEmpty(strLIZ)) {
            return;
        }
        C1571590qtG c1571590qtG = this.LIZ;
        if (c1571590qtG != null) {
            synchronized (c1571590qtG) {
                c1571590qtG.LJI = true;
            }
            C1571590qtG c1571590qtG2 = this.LIZ;
            c1571590qtG2.LJ = c1557280qWB;
            c1571590qtG2.LJFF = str;
        }
        try {
            List<C1571610qtI> listRemove = this.LIZIZ.remove(strLIZ);
            if (listRemove != null && listRemove.size() > 0) {
                for (int i = 0; i < listRemove.size(); i++) {
                    C1571610qtI c1571610qtI2 = listRemove.get(i);
                    if (c1571610qtI2 != null) {
                        try {
                            InterfaceC1571670qtO interfaceC1571670qtO = c1571610qtI2.LJII;
                            if (interfaceC1571670qtO != null) {
                                if (c1557280qWB != null && c1557280qWB.LIZIZ) {
                                    interfaceC1571670qtO.LIZ(c1571610qtI.LIZJ, c1557280qWB);
                                } else {
                                    interfaceC1571670qtO.onFail(c1571610qtI.LIZJ, str);
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.webx.sec1.req1.CheckUrlSecManager", "dispatchVerifyResult", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.webx.sec1.req1.CheckUrlSecManager", "dispatchVerifyResult", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }
}
