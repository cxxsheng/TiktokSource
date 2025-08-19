package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XR8, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XR8 {
    public final String LIZ;
    public final long LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0XR8) {
            return CheckNpe.checkEqual(((C0XR8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SideBarOpenLandingPagePerfMonitor$LandingPageInfo:%s,%s,%s", LIZ());
    }

    public C0XR8(String businessId, long j, String schema) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZ = businessId;
        this.LIZIZ = j;
        this.LIZJ = schema;
    }
}
