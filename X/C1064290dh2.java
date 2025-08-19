package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.log.ReportTool;
import com.ss.android.ugc.aweme.log.ReportType;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0dh2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1064290dh2 {
    @JvmStatic
    public final void LIZ(String str, C1046610dEW c1046610dEW) {
        AbstractC1064350dh8 abstractC1064350dh8;
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        if (appMonitor.getCurrentActivity() instanceof FragmentActivity) {
            Activity currentActivity = appMonitor.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            C1064340dh7 c1064340dh7LIZ = C1064330dh6.LIZ((FragmentActivity) currentActivity);
            if (((HashMap) c1064340dh7LIZ.LIZ).containsKey(str) && (abstractC1064350dh8 = (AbstractC1064350dh8) ((HashMap) c1064340dh7LIZ.LIZ).get(str)) != null) {
                c1046610dEW.LIZJ = "end";
                C1064300dh3.LIZ(abstractC1064350dh8, c1046610dEW, ReportType.NORMAL);
                if (((HashMap) c1064340dh7LIZ.LIZ).containsKey(str)) {
                    ((HashMap) c1064340dh7LIZ.LIZ).remove(str);
                    return;
                }
                return;
            }
            C1064290dh2 c1064290dh2 = C1064340dh7.LIZIZ;
            ReportType reportType = ReportType.NORMAL;
            c1064290dh2.getClass();
            LIZLLL(str, c1046610dEW, reportType);
            return;
        }
        Map<String, String> map = c1046610dEW.LIZ;
        if (map != null) {
            map.put("reportSingleInfo", "AppMonitor_getCurrentActivity is null");
        }
        ReportType reportType2 = ReportType.NORMAL;
        getClass();
        LIZLLL(str, c1046610dEW, reportType2);
    }

    @JvmStatic
    public final void LJFF(C1064360dh9 c1064360dh9, C1046610dEW c1046610dEW) {
        Map<String, String> map;
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        if (appMonitor.getCurrentActivity() instanceof FragmentActivity) {
            Activity currentActivity = appMonitor.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            C1064340dh7 c1064340dh7LIZ = C1064330dh6.LIZ((FragmentActivity) currentActivity);
            c1064340dh7LIZ.getClass();
            ((HashMap) c1064340dh7LIZ.LIZ).put(c1064360dh9.LIZLLL, c1064360dh9);
            if (c1046610dEW != null) {
                c1046610dEW.LIZJ = "start";
            }
            C1064300dh3.LIZ(c1064360dh9, c1046610dEW, ReportType.NORMAL);
            return;
        }
        String str = c1064360dh9.LIZLLL;
        if (c1046610dEW != null && (map = c1046610dEW.LIZ) != null) {
            map.put("reportSingleInfo", "AppMonitor_getCurrentActivity is null");
        }
        ReportType reportType = ReportType.NORMAL;
        getClass();
        LIZLLL(str, c1046610dEW, reportType);
    }

    @JvmStatic
    public final void LIZIZ(String str, AbstractC1064280dh1 abstractC1064280dh1, ReportType reportType) {
        AbstractC1064350dh8 abstractC1064350dh8;
        Intrinsics.checkNotNullParameter(reportType, "reportType");
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        if (appMonitor.getCurrentActivity() instanceof FragmentActivity) {
            Activity currentActivity = appMonitor.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            C1064340dh7 c1064340dh7LIZ = C1064330dh6.LIZ((FragmentActivity) currentActivity);
            c1064340dh7LIZ.getClass();
            if (((HashMap) c1064340dh7LIZ.LIZ).containsKey(str) && (abstractC1064350dh8 = (AbstractC1064350dh8) ((HashMap) c1064340dh7LIZ.LIZ).get(str)) != null) {
                abstractC1064280dh1.LIZJ = "report";
                C1064300dh3.LIZ(abstractC1064350dh8, abstractC1064280dh1, reportType);
                if (C775180UMf.LIZ[reportType.ordinal()] == 1 && ((HashMap) c1064340dh7LIZ.LIZ).containsKey(str)) {
                    ((HashMap) c1064340dh7LIZ.LIZ).remove(str);
                    return;
                }
                return;
            }
            LIZLLL(str, abstractC1064280dh1, reportType);
            return;
        }
        Map<String, String> map = abstractC1064280dh1.LIZ;
        if (map != null) {
            map.put("reportSingleInfo", "AppMonitor_getCurrentActivity is null");
        }
        ReportType reportType2 = ReportType.NORMAL;
        getClass();
        LIZLLL(str, abstractC1064280dh1, reportType2);
    }

    @JvmStatic
    public static void LIZLLL(String str, AbstractC1064280dh1 abstractC1064280dh1, ReportType reportType) {
        int i;
        ReportTool reportTool;
        String str2 = str;
        Intrinsics.checkNotNullParameter(reportType, "reportType");
        if (str2 == null) {
            str2 = "commentlog";
        }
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
                            abstractC1064280dh1.LIZ.put("report_type", String.valueOf(reportType));
                            JSONObject jSONObject = new JSONObject(abstractC1064280dh1.LIZ());
                            C1064300dh3.LIZIZ(str2, abstractC1064280dh1.LIZ(), reportType);
                            Ensure.ensureNotReachHere(new IllegalStateException(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)), str2);
                            return;
                        }
                        return;
                    }
                    JSONObject jSONObject2 = new JSONObject(abstractC1064280dh1.LIZ());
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
                JSONObject jSONObject3 = new JSONObject(abstractC1064280dh1.LIZ());
                jSONObject3.put("report_type", reportType);
                ApmAgent.monitorEvent(str2, jSONObject3, null, null);
                return;
            }
            JSONObject jSONObject4 = new JSONObject(abstractC1064280dh1.LIZ());
            jSONObject4.put("report_type", reportType);
            TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, jSONObject4, "com.ss.android.ugc.aweme.log.LogManager", "com.ss.android.ugc.aweme.log.LogManager", "logSingle", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/log/node/AbsNode;Lcom/ss/android/ugc/aweme/log/ReportType;)V", ProfileManager.VERSION);
            return;
        }
        abstractC1064280dh1.LIZ.put("report_type", String.valueOf(reportType));
        C1064300dh3.LIZIZ(str2, abstractC1064280dh1.LIZ(), reportType);
    }
}
