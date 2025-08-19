package X;

import com.bytedance.android.live.profit.privilege.model.ReportType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0skL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1642940skL {
    public final C1234820i85 LIZ;
    public final ReportType LIZIZ;
    public final long LIZJ;
    public final Map<String, String> LIZLLL;
    public final Map<String, Object> LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ), this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1642940skL) {
            return CheckNpe.checkEqual(((C1642940skL) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ProfitCheckTask:%s,%s,%s,%s,%s", LIZ());
    }

    public C1642940skL(C1234820i85 type, ReportType reportType, long j, Map<String, String> traceMetaData, Map<String, Object> traceIndexData) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(reportType, "reportType");
        Intrinsics.checkNotNullParameter(traceMetaData, "traceMetaData");
        Intrinsics.checkNotNullParameter(traceIndexData, "traceIndexData");
        this.LIZ = type;
        this.LIZIZ = reportType;
        this.LIZJ = j;
        this.LIZLLL = traceMetaData;
        this.LJ = traceIndexData;
    }
}
