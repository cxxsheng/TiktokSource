package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.webx.seclink.util.ReportUtil;
import org.json.JSONException;

/* renamed from: X.0qtD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1571560qtD implements InterfaceC1274120j9T {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ long LIZJ;
    public final /* synthetic */ RunnableC1571540qtB LIZLLL;

    public final void LIZ(String str) {
        String str2 = this.LIZ;
        C1571610qtI c1571610qtI = this.LIZLLL.a;
        ReportUtil.LJIIIZ(str2, false, c1571610qtI.LIZIZ, c1571610qtI.LIZJ, this.LIZIZ, false, System.currentTimeMillis() - this.LIZJ, 0, str, 0);
        this.LIZLLL.LIZLLL(1, str);
    }

    public final void LIZIZ(String str) {
        C1571620qtJ c1571620qtJ;
        try {
            if (TextUtils.isEmpty(str)) {
                this.LIZLLL.LIZLLL(1, "response body is empty");
                String str2 = this.LIZ;
                C1571610qtI c1571610qtI = this.LIZLLL.a;
                ReportUtil.LJIIIZ(str2, false, c1571610qtI.LIZIZ, c1571610qtI.LIZJ, this.LIZIZ, false, System.currentTimeMillis() - this.LIZJ, 0, "json exception", 0);
                return;
            }
            C1557280qWB c1557280qWBLJFF = AbstractC1571490qt6.LJFF(this.LIZLLL.a.LIZJ, str);
            if (c1557280qWBLJFF.LIZIZ) {
                C1557320qWF c1557320qWFLIZIZ = C1571500qt7.LIZJ().LIZIZ();
                if (c1557320qWFLIZIZ != null && (c1571620qtJ = c1557320qWFLIZIZ.LIZ) != null && c1571620qtJ.LIZ) {
                    C1571550qtC c1571550qtCLIZ = C1571550qtC.LIZ();
                    C1571610qtI c1571610qtI2 = this.LIZLLL.a;
                    c1571550qtCLIZ.LIZLLL(c1571610qtI2.LIZIZ, c1571610qtI2.LIZJ, c1557280qWBLJFF);
                }
                String str3 = this.LIZ;
                C1571610qtI c1571610qtI3 = this.LIZLLL.a;
                ReportUtil.LJIIIZ(str3, true, c1571610qtI3.LIZIZ, c1571610qtI3.LIZJ, this.LIZIZ, c1557280qWBLJFF.LIZLLL, System.currentTimeMillis() - this.LIZJ, 0, "", c1557280qWBLJFF.LIZJ);
            }
            this.LIZLLL.LJI(c1557280qWBLJFF);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.webx.sec1.req1.CheckUrlSecManager$checkUrlRunnable$1", "osu", "org/json/JSONException", ProfileManager.VERSION);
            String str4 = this.LIZ;
            C1571610qtI c1571610qtI4 = this.LIZLLL.a;
            ReportUtil.LJIIIZ(str4, false, c1571610qtI4.LIZIZ, c1571610qtI4.LIZJ, this.LIZIZ, false, System.currentTimeMillis() - this.LIZJ, 0, "json exception", 0);
            RunnableC1571540qtB runnableC1571540qtB = this.LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("source:  ");
            sb.append(str);
            sb.append("  case : ");
            sb.append(e.getMessage());
            runnableC1571540qtB.LIZLLL(2, StringBuilderCache.release(sb));
        }
    }

    public C1571560qtD(RunnableC1571540qtB runnableC1571540qtB, String str, String str2, long j) {
        this.LIZLLL = runnableC1571540qtB;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = j;
    }
}
