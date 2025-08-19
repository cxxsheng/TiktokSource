package X;

import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.log.ReportTool;
import com.ss.android.ugc.aweme.log.ReportType;
import kotlin.jvm.JvmStatic;
import org.json.JSONObject;

/* renamed from: X.0dh3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1064300dh3 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZIZ(String str, String str2, ReportType reportType) {
        if (reportType != null) {
            int i = C1064310dh4.LIZIZ[reportType.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    CrashlyticsWrapper.log(4, str, str2);
                    return;
                }
                return;
            }
            CrashlyticsWrapper.log(6, str, str2);
        }
    }

    @JvmStatic
    public static final void LIZ(AbstractC1064350dh8 abstractC1064350dh8, AbstractC1064280dh1 abstractC1064280dh1, ReportType reportType) {
        int i;
        ReportTool reportTool;
        String strLIZIZ = abstractC1064350dh8.LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = "commentlog";
        }
        String strLIZ = null;
        if (abstractC1064280dh1 != null && (reportTool = abstractC1064280dh1.LIZIZ) != null) {
            i = C1064310dh4.LIZ[reportTool.ordinal()];
        } else {
            i = -1;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            JSONObject jSONObject = new JSONObject(C1064320dh5.LIZ(abstractC1064350dh8, abstractC1064280dh1));
                            jSONObject.put("report_type", reportType);
                            if (abstractC1064350dh8.LIZIZ != null) {
                                strLIZ = C1064320dh5.LIZ(abstractC1064350dh8, abstractC1064280dh1);
                            }
                            LIZIZ(strLIZIZ, strLIZ, reportType);
                            Ensure.ensureNotReachHere(new IllegalStateException(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)), strLIZIZ);
                            return;
                        }
                        return;
                    }
                    JSONObject jSONObject2 = new JSONObject(C1064320dh5.LIZ(abstractC1064350dh8, abstractC1064280dh1));
                    jSONObject2.put("report_type", reportType);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                    ReportType reportType2 = ReportType.NORMAL;
                    if (reportType2 == null) {
                        return;
                    }
                    int[] iArr = C1064310dh4.LIZIZ;
                    reportType2.ordinal();
                    return;
                }
                JSONObject jSONObject3 = new JSONObject(C1064320dh5.LIZ(abstractC1064350dh8, abstractC1064280dh1));
                jSONObject3.put("report_type", reportType);
                ApmAgent.monitorEvent(strLIZIZ, jSONObject3, null, null);
                return;
            }
            JSONObject jSONObject4 = new JSONObject(C1064320dh5.LIZ(abstractC1064350dh8, abstractC1064280dh1));
            jSONObject4.put("report_type", reportType);
            TrackerAttributionWrapper.mobClickHelperOnEventV3(strLIZIZ, jSONObject4, "com.ss.android.ugc.aweme.log.LogManager", "com.ss.android.ugc.aweme.log.LogManager", "log", "(Lcom/ss/android/ugc/aweme/log/chain/AbsChain;Lcom/ss/android/ugc/aweme/log/node/AbsNode;Lcom/ss/android/ugc/aweme/log/ReportType;)V", ProfileManager.VERSION);
            return;
        }
        abstractC1064280dh1.LIZ.put("report_type", String.valueOf(reportType));
        if (abstractC1064350dh8.LIZIZ != null) {
            strLIZ = C1064320dh5.LIZ(abstractC1064350dh8, abstractC1064280dh1);
        }
        LIZIZ(strLIZIZ, strLIZ, reportType);
    }
}
