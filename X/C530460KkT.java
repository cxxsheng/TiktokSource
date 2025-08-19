package X;

import android.net.Uri;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0KkT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C530460KkT {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Uri schema, String status, int i, int i2, String str, String bid) throws JSONException {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(bid, "bid");
        ReportInfo reportInfo = new ReportInfo("bdx_monitor_xpool_create_view", null, null, null, null, Boolean.FALSE, null, null);
        reportInfo.setPageIdentifier(new C1224980hsD(schema));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", status);
        if (str != null) {
            jSONObject.put("failed_message", str);
        }
        jSONObject.put("max_count", i);
        jSONObject.put("remaining_count", i - i2);
        reportInfo.setCategory(jSONObject);
        IMonitorReportService iMonitorReportService = (IMonitorReportService) ServiceCenter.Companion.instance().get(bid, IMonitorReportService.class);
        if (iMonitorReportService != null) {
            iMonitorReportService.report(reportInfo);
        }
    }

    public static void LIZIZ(Uri schema, String status, int i, int i2, String str, String bid) throws JSONException {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(bid, "bid");
        ReportInfo reportInfo = new ReportInfo("bdx_monitor_xpool_fetch_view", null, null, null, null, Boolean.FALSE, null, null);
        reportInfo.setPageIdentifier(new C1224980hsD(schema));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", status);
        jSONObject.put("identifier", str);
        jSONObject.put("max_count", i);
        jSONObject.put("remaining_count", i - i2);
        reportInfo.setCategory(jSONObject);
        IMonitorReportService iMonitorReportService = (IMonitorReportService) ServiceCenter.Companion.instance().get(bid, IMonitorReportService.class);
        if (iMonitorReportService != null) {
            iMonitorReportService.report(reportInfo);
        }
    }
}
