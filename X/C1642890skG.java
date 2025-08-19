package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0skG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1642890skG {
    public final String LIZ;
    public final String LIZIZ;
    public final Map<String, String> LIZJ;
    public final Map<String, Object> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1642890skG) {
            return CheckNpe.checkEqual(((C1642890skG) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveTaskPanelTraceMonitor$TaskPanelTraceTask:%s,%s,%s,%s", LIZ());
    }

    public C1642890skG(String eventName, String step, Map<String, String> traceMetaData, Map<String, Object> traceIndexData) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(traceMetaData, "traceMetaData");
        Intrinsics.checkNotNullParameter(traceIndexData, "traceIndexData");
        this.LIZ = eventName;
        this.LIZIZ = step;
        this.LIZJ = traceMetaData;
        this.LIZLLL = traceIndexData;
    }
}
