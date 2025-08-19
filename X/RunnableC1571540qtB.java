package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.webx.seclink.util.ReportUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0qtB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class RunnableC1571540qtB extends AbstractC1571490qt6 implements Runnable {
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String str2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!TextUtils.isEmpty(this.a.LJIIIZ)) {
            str = this.a.LJIIIZ;
        } else {
            str = "unknown";
        }
        String strLIZLLL = C1571470qt4.LIZLLL();
        try {
            C1571550qtC c1571550qtCLIZ = C1571550qtC.LIZ();
            C1571610qtI c1571610qtI = this.a;
            C1557280qWB c1557280qWBLIZIZ = c1571550qtCLIZ.LIZIZ(c1571610qtI.LIZIZ, c1571610qtI.LIZJ);
            if (c1557280qWBLIZIZ != null && c1557280qWBLIZIZ.LIZIZ) {
                C1571610qtI c1571610qtI2 = this.a;
                InterfaceC1571670qtO interfaceC1571670qtO = c1571610qtI2.LJII;
                if (interfaceC1571670qtO != null) {
                    interfaceC1571670qtO.LIZ(c1571610qtI2.LIZJ, c1557280qWBLIZIZ);
                }
                C1571530qtA.LIZIZ().LIZ(this.a, c1557280qWBLIZIZ, "");
                C1571610qtI c1571610qtI3 = this.a;
                ReportUtil.LIZLLL(c1571610qtI3.LIZJ, c1571610qtI3.LIZIZ, str, "send_http_async", c1557280qWBLIZIZ.LIZLLL);
                C1571610qtI c1571610qtI4 = this.a;
                ReportUtil.LJIIIZ(strLIZLLL, true, c1571610qtI4.LIZIZ, c1571610qtI4.LIZJ, str, c1557280qWBLIZIZ.LIZLLL, System.currentTimeMillis() - jCurrentTimeMillis, 0, "", c1557280qWBLIZIZ.LIZJ);
                return;
            }
            if (C1571530qtA.LIZLLL == null) {
                C1571530qtA.LIZLLL = new C1274140j9V();
            }
            str2 = str;
            try {
                C1571530qtA.LIZLLL.LIZ(LIZJ(), LIZ(), new C1571560qtD(this, strLIZLLL, str2, jCurrentTimeMillis));
            } catch (Exception e) {
                e = e;
                CatcherTrace.reportThrowable(e, "c.b.webx.sec1.req1.CheckUrlSecManager$checkUrlRunnable", "ru", "java/lang/Exception", ProfileManager.VERSION);
                C1571610qtI c1571610qtI5 = this.a;
                ReportUtil.LJIIIZ(strLIZLLL, false, c1571610qtI5.LIZIZ, c1571610qtI5.LIZJ, str2, false, System.currentTimeMillis() - jCurrentTimeMillis, 0, e.getMessage(), 0);
                LIZLLL(3, e.getMessage());
            }
        } catch (Exception e2) {
            e = e2;
            str2 = str;
        }
    }

    public RunnableC1571540qtB(C1571610qtI c1571610qtI) {
        super(c1571610qtI);
    }
}
