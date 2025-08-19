package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rPz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1591880rPz {
    public final String LIZ;
    public long LIZIZ;
    public long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1591880rPz) {
            return CheckNpe.checkEqual(((C1591880rPz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AvgIndicator:%s,%s,%s", LIZ());
    }

    public C1591880rPz(String indicatorName, long j, long j2) {
        Intrinsics.checkNotNullParameter(indicatorName, "indicatorName");
        this.LIZ = indicatorName;
        this.LIZIZ = j;
        this.LIZJ = j2;
    }
}
