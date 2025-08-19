package X;

import com.bytedance.ies.bullet.service.base.ReportInfo;
import org.json.JSONObject;

/* renamed from: X.0pjK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1526990pjK {
    public final ReportInfo LIZ;
    public final ReportInfo LIZIZ;

    public C1526990pjK() {
        ReportInfo reportInfo = new ReportInfo("bdx_monitor_cpu", null, null, null, null, Boolean.FALSE, null, null);
        reportInfo.setCategory(new JSONObject());
        reportInfo.setMetrics(new JSONObject());
        this.LIZ = reportInfo;
        ReportInfo reportInfo2 = new ReportInfo("bdx_monitor_memory", null, null, null, null, Boolean.FALSE, null, null);
        reportInfo2.setCategory(new JSONObject());
        reportInfo2.setMetrics(new JSONObject());
        this.LIZIZ = reportInfo2;
    }
}
