package X;

import com.bytedance.kmp.performance.model.KPerfFrameTraceData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GNT, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GNT {
    public final C390470FCo LIZ;
    public final KPerfFrameTraceData LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1GNT) {
            return CheckNpe.checkEqual(((C1GNT) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FrameTimingData:%s,%s", LIZ());
    }

    public C1GNT(C390470FCo frameData, KPerfFrameTraceData traceData) {
        Intrinsics.checkNotNullParameter(frameData, "frameData");
        Intrinsics.checkNotNullParameter(traceData, "traceData");
        this.LIZ = frameData;
        this.LIZIZ = traceData;
    }
}
