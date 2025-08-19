package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.task.newTimer.network.LuckyTimerReportWrapper;
import com.bytedance.ug.sdk.luckyhost.api.api.timer.LuckyTimerStatus;
import java.util.Iterator;
import kotlin.TypeCastException;
import org.json.JSONObject;

/* renamed from: X.14xm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20477514xm {
    public C20479914yA LIZ;
    public C20481114yM LIZIZ;
    public C20477214xj LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final C20473814xB LJFF;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.14y9] */
    public C20477514xm(String str, String str2, JSONObject jSONObject, C20473814xB c20473814xB) {
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = c20473814xB;
        final C20479914yA c20479914yA = new C20479914yA(c20473814xB);
        C20481114yM c20481114yM = new C20481114yM(c20473814xB, jSONObject);
        this.LIZIZ = c20481114yM;
        this.LIZ = c20479914yA;
        final LuckyTimerReportWrapper luckyTimerReportWrapper = new LuckyTimerReportWrapper(this.LIZLLL, this.LJ, this.LJFF, c20479914yA, c20481114yM);
        this.LIZJ = new C20477214xj(str, str2, c20473814xB, new InterfaceC20477914xq() { // from class: X.14y9
            @Override // X.InterfaceC20477914xq
            public final void LIZ(LuckyTimerStatus luckyTimerStatus) {
                C20481114yM c20481114yM2 = this.LIZ.LIZIZ;
                if (c20481114yM2 != null) {
                    c20481114yM2.LIZJ(luckyTimerStatus);
                }
                c20479914yA.LJ(luckyTimerStatus);
            }

            @Override // X.InterfaceC20477914xq
            public final void LIZJ(float f) {
                float f2;
                LuckyTimerReportWrapper luckyTimerReportWrapper2 = luckyTimerReportWrapper;
                float fIntValue = 0.0f;
                if (f != 0.0f && luckyTimerReportWrapper2.q.LJ() != null) {
                    luckyTimerReportWrapper2.b += f;
                    luckyTimerReportWrapper2.k += f;
                    C1139700fef c1139700fefLJ = luckyTimerReportWrapper2.q.LJ();
                    if (c1139700fefLJ != null) {
                        if (c1139700fefLJ.LJI() != -1) {
                            if (luckyTimerReportWrapper2.d >= c1139700fefLJ.LJI()) {
                                luckyTimerReportWrapper2.f = true;
                            } else {
                                luckyTimerReportWrapper2.f = false;
                                luckyTimerReportWrapper2.d += f;
                            }
                        } else if (luckyTimerReportWrapper2.q.LIZ()) {
                            luckyTimerReportWrapper2.f = true;
                        } else {
                            luckyTimerReportWrapper2.d += f;
                        }
                        if (luckyTimerReportWrapper2.k >= c1139700fefLJ.LJFF()) {
                            luckyTimerReportWrapper2.k = 0.0f;
                            LuckyTimerReportWrapper.LJIJI(luckyTimerReportWrapper2, luckyTimerReportWrapper2.b, false, "interval");
                        }
                        if (luckyTimerReportWrapper2.e.peek() != null) {
                            float f3 = luckyTimerReportWrapper2.d;
                            Integer numPeek = luckyTimerReportWrapper2.e.peek();
                            if (numPeek != null) {
                                fIntValue = numPeek.intValue();
                            }
                            if (f3 >= fIntValue) {
                                LuckyTimerReportWrapper.LJIJI(luckyTimerReportWrapper2, luckyTimerReportWrapper2.b, false, "millsTsReport");
                                luckyTimerReportWrapper2.e.poll();
                            }
                        }
                        if (!luckyTimerReportWrapper2.g && luckyTimerReportWrapper2.f) {
                            LuckyTimerReportWrapper.LJIJI(luckyTimerReportWrapper2, luckyTimerReportWrapper2.b, true, "complete");
                            luckyTimerReportWrapper2.g = true;
                        }
                        try {
                            luckyTimerReportWrapper2.LJIJ(f);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.newTimer.n.LuckyTimerReportWrapper", "notifyProgress", "java/lang/Throwable", ProfileManager.VERSION);
                            String str3 = luckyTimerReportWrapper2.a;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("incrTsCache error: ");
                            sb.append(th);
                            LuckyDogLogger.e(str3, StringBuilderCache.release(sb));
                        }
                        f2 = luckyTimerReportWrapper2.d;
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.ug.sdk.luckyhost.api.api.timer.TimerConfig");
                    }
                } else {
                    f2 = luckyTimerReportWrapper2.d;
                }
                C20481114yM c20481114yM2 = this.LIZ.LIZIZ;
                if (c20481114yM2 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("updateTimerProgress() 更新计时进度，1秒调用一次; progressS ");
                    sb2.append(f2);
                    LuckyDogLogger.i("LuckyPendantHelper", StringBuilderCache.release(sb2));
                    if (c20481114yM2.g) {
                        LuckyDogLogger.i("LuckyPendantHelper", "updateTimerProgress() 已经销毁释放了");
                    } else {
                        InterfaceC20481314yO interfaceC20481314yO = c20481114yM2.a;
                        if (interfaceC20481314yO != null) {
                            interfaceC20481314yO.LJI(f2);
                        }
                    }
                }
                ((InterfaceC1153560g11) C1127650fLE.LIZ(InterfaceC1153560g11.class)).updateProgress(f);
                Iterator<InterfaceC20480114yC> it = c20479914yA.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().LIZ();
                }
            }
        });
    }
}
