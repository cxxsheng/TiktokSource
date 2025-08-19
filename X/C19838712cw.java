package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.internal.EventStatistics;
import com.bytedance.lynx.webview.internal.Setting;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* renamed from: X.12cw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19838712cw implements InterfaceC21706719qY {
    public static volatile boolean LIZ;

    @Override // X.InterfaceC21706719qY
    public final void LIZ(JSONObject jSONObject) {
    }

    public static void LIZJ() {
        C19838712cw c19838712cw = C19838912cy.LIZ;
        if (!LIZ) {
            synchronized (c19838712cw) {
                if (LIZ) {
                    return;
                }
                LIZ = true;
                C1551150qMI.LIZJ(new InterfaceC280720Asd() { // from class: X.0AtD
                    @Override // X.InterfaceC280720Asd
                    public final void LIZ(String str, Map<String, String> map) {
                        HashMap map2 = new HashMap();
                        for (Map.Entry entry : ((HashMap) map).entrySet()) {
                            map2.put(entry.getKey(), entry.getValue());
                        }
                        EventStatistics.LIZLLL(str, map2, map2);
                    }
                });
                Setting.LIZLLL();
                C21701619pj.LJ().LIZ(c19838712cw);
                C1551150qMI.LIZLLL(new InterfaceC19828512bI() { // from class: X.12cm
                    @Override // X.InterfaceC19828512bI
                    public final C19828312bG LIZ(C19828412bH c19828412bH, boolean z) throws InterruptedException {
                        final CountDownLatch countDownLatch = new CountDownLatch(1);
                        C19838112cq c19838112cq = new C19838112cq(c19828412bH.LIZIZ);
                        c19838112cq.LIZJ = c19828412bH.LIZJ;
                        c19838112cq.LIZLLL = c19828412bH.LIZLLL;
                        c19838112cq.LIZ = c19828412bH.LIZ;
                        c19838112cq.LJ = c19828412bH.LJ;
                        C19837912co c19837912co = new C19837912co();
                        final C19828312bG c19828312bG = new C19828312bG();
                        c19837912co.LIZ = new InterfaceC19838312cs() { // from class: X.12cn
                            @Override // X.InterfaceC19838312cs
                            public final void LIZ(C19838012cp c19838012cp) {
                                LIZJ(c19838012cp);
                                countDownLatch.countDown();
                            }

                            @Override // X.InterfaceC19838312cs
                            public final void LIZIZ(C19838012cp c19838012cp) {
                                LIZJ(c19838012cp);
                                countDownLatch.countDown();
                            }

                            public final void LIZJ(C19838012cp c19838012cp) {
                                c19828312bG.LIZ = Integer.parseInt(c19838012cp.LIZ);
                                C19828312bG c19828312bG2 = c19828312bG;
                                c19828312bG2.LIZLLL = c19838012cp.LJ;
                                c19828312bG2.LIZJ = c19838012cp.LIZLLL;
                                c19828312bG2.LIZIZ = c19838012cp.LIZIZ;
                            }
                        };
                        C19838812cx.LIZ().LIZIZ(c19838112cq, c19837912co, z);
                        try {
                            countDownLatch.await(c19828412bH.LJ, TimeUnit.MILLISECONDS);
                            return c19828312bG;
                        } catch (InterruptedException e) {
                            CatcherTrace.reportThrowable(e, "c.b.ly.we.cloudservice.SccInitializer$2", "sensy", "java/lang/InterruptedException", ProfileManager.VERSION);
                            return c19828312bG;
                        }
                    }
                });
                Setting settingLIZLLL = Setting.LIZLLL();
                C1551260qMT c1551260qMT = C1551150qMI.LIZLLL;
                c1551260qMT.LIZ = settingLIZLLL.LIZJ("scc_cs_sys_enable", false);
                c1551260qMT.LIZIZ = settingLIZLLL.LIZJ("scc_cs_sys_enable_prefetch", false);
                c1551260qMT.LIZJ = settingLIZLLL.LJ(3000, "scc_cs_sys_max_wait_time");
            }
        }
    }

    @Override // X.InterfaceC21706719qY
    public final void LIZIZ(JSONObject jSONObject, boolean z) {
        if (z) {
            boolean zLIZJ = Setting.LIZLLL().LIZJ("scc_cs_sys_enable", false);
            C1551260qMT c1551260qMT = C1551150qMI.LIZLLL;
            if (c1551260qMT.LIZ != zLIZJ) {
                c1551260qMT.LIZ = zLIZJ;
            }
        }
    }
}
