package X;

import com.bytedance.android.live.profit.privilege.model.ReportType;

/* renamed from: X.0skO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1642970skO {
    public static ReportType LIZ(long j) {
        for (ReportType reportType : ReportType.values()) {
            if (reportType.getValue() == j) {
                return reportType;
            }
        }
        return ReportType.Unknown;
    }
}
