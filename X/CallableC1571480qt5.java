package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.webx.seclink.util.ReportUtil;
import java.util.concurrent.Callable;
import org.json.JSONException;

/* renamed from: X.0qt5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class CallableC1571480qt5 extends AbstractC1571490qt6 implements Callable<C1557280qWB> {
    @Override // java.util.concurrent.Callable
    public final C1557280qWB call() throws JSONException {
        String str;
        String str2;
        C1571620qtJ c1571620qtJ;
        boolean z;
        int i;
        C1571610qtI c1571610qtI = this.a;
        String str3 = "";
        if (c1571610qtI == null) {
            str = "";
            str2 = "";
        } else {
            str = c1571610qtI.LIZJ;
            str2 = c1571610qtI.LIZIZ;
            str3 = c1571610qtI.LJIIIZ;
        }
        if (TextUtils.isEmpty(str3)) {
            str3 = "unknown";
        }
        C1571530qtA c1571530qtALIZIZ = C1571530qtA.LIZIZ();
        C1571610qtI c1571610qtI2 = this.a;
        c1571530qtALIZIZ.getClass();
        boolean z2 = true;
        if (c1571610qtI2 != null) {
            String str4 = c1571610qtI2.LIZIZ;
            String str5 = c1571610qtI2.LIZJ;
            if (TextUtils.isEmpty(str5)) {
                InterfaceC1571670qtO interfaceC1571670qtO = c1571610qtI2.LJII;
                if (interfaceC1571670qtO != null) {
                    interfaceC1571670qtO.onFail(str5, "url is empty");
                }
            } else if (!C1571500qt7.LJII(str4)) {
                InterfaceC1571670qtO interfaceC1571670qtO2 = c1571610qtI2.LJII;
                if (interfaceC1571670qtO2 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("scene:");
                    sb.append(str4);
                    sb.append(",sec_link is disable by sec_link_sdk setting cfg");
                    interfaceC1571670qtO2.onFail(str5, StringBuilderCache.release(sb));
                }
            } else if (C1571470qt4.LJI(str5)) {
                C1571430qt0.LIZIZ("CheckUrlSecManager");
                InterfaceC1571670qtO interfaceC1571670qtO3 = c1571610qtI2.LJII;
                if (interfaceC1571670qtO3 != null) {
                    interfaceC1571670qtO3.onFail(str5, "url start with sec Host");
                }
            } else {
                C1557280qWB c1557280qWBLIZIZ = C1571550qtC.LIZ().LIZIZ(str2, str);
                if (c1557280qWBLIZIZ != null && c1557280qWBLIZIZ.LIZIZ) {
                    ReportUtil.LIZLLL(str, str2, str3, "send_http_sync", c1557280qWBLIZIZ.LIZLLL);
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                String strLIZLLL = C1571470qt4.LIZLLL();
                if (c1557280qWBLIZIZ == null || !c1557280qWBLIZIZ.LIZIZ) {
                    try {
                        if (C1571530qtA.LIZLLL == null) {
                            C1571530qtA.LIZLLL = new C1274140j9V();
                        }
                        String strLIZIZ = C1571530qtA.LIZLLL.LIZIZ(LIZJ(), LIZ());
                        if (!TextUtils.isEmpty(strLIZIZ)) {
                            try {
                                c1557280qWBLIZIZ = AbstractC1571490qt6.LJFF(str, strLIZIZ);
                                C1557320qWF c1557320qWFLIZIZ = C1571500qt7.LIZJ().LIZIZ();
                                if (c1557320qWFLIZIZ != null && (c1571620qtJ = c1557320qWFLIZIZ.LIZ) != null && c1571620qtJ.LIZ) {
                                    C1571550qtC c1571550qtCLIZ = C1571550qtC.LIZ();
                                    C1571610qtI c1571610qtI3 = this.a;
                                    c1571550qtCLIZ.LIZLLL(c1571610qtI3.LIZIZ, c1571610qtI3.LIZJ, c1557280qWBLIZIZ);
                                }
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.webx.sec1.req1.CheckUrlSecManager$CheckUrlCallable", "cal", "org/json/JSONException", ProfileManager.VERSION);
                                c1557280qWBLIZIZ = new C1557280qWB(str);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("source:  ");
                                sb2.append(strLIZIZ);
                                sb2.append("  case : ");
                                sb2.append(e.getMessage());
                                LIZLLL(2, StringBuilderCache.release(sb2));
                            }
                        } else {
                            LIZLLL(1, "response body is empty");
                            c1557280qWBLIZIZ = new C1557280qWB(str);
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.webx.sec1.req1.CheckUrlSecManager$CheckUrlCallable", "cal", "java/lang/Exception", ProfileManager.VERSION);
                        c1557280qWBLIZIZ = new C1557280qWB(str);
                        LIZLLL(3, e2.getMessage());
                    }
                }
                if (c1557280qWBLIZIZ.LIZIZ) {
                    i = c1557280qWBLIZIZ.LIZJ;
                    z = c1557280qWBLIZIZ.LIZLLL;
                } else {
                    z2 = false;
                    z = false;
                    i = 0;
                }
                C1571610qtI c1571610qtI4 = this.a;
                ReportUtil.LJIIIZ(strLIZLLL, z2, c1571610qtI4.LIZIZ, c1571610qtI4.LIZJ, str3, z, System.currentTimeMillis() - jCurrentTimeMillis, 1, "", i);
                return c1557280qWBLIZIZ;
            }
        }
        return new C1557280qWB(str);
    }

    public CallableC1571480qt5(C1571610qtI c1571610qtI) {
        super(c1571610qtI);
    }
}
