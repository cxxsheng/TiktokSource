package X;

import com.bytedance.android.anniex.pitaya.StrategyError;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0LTg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C547690LTg {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(long j, String result, boolean z, C1222890hoq taskConfig, StrategyError strategyError, JSONObject jSONObject, C0CZQ c0czq) throws JSONException {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(taskConfig, "taskConfig");
        IMonitorReportService iMonitorReportService = (IMonitorReportService) ServiceCenter.Companion.instance().get(IMonitorReportService.class);
        if (iMonitorReportService != null) {
            ReportInfo reportInfo = new ReportInfo("bdx_monitor_anniex_model_execute_result", null, null, null, null, Boolean.FALSE, null, null);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("duration", j);
            jSONObject2.put("result", result);
            jSONObject2.put("success", z);
            jSONObject2.put("task_name", taskConfig.LIZ);
            jSONObject2.put("error", String.valueOf(strategyError));
            jSONObject2.put("output_data_pty", jSONObject);
            jSONObject2.put("package_info", String.valueOf(c0czq));
            reportInfo.setCategory(jSONObject2);
            iMonitorReportService.report(reportInfo);
        }
    }
}
