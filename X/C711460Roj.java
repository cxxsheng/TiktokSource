package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Roj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C711460Roj {
    public long LIZ;
    public long LIZIZ = -1;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C711460Roj) {
            return CheckNpe.checkEqual(((C711460Roj) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ProgressPerformanceMonitor$TimeCost:%s,%s", LIZ());
    }

    public C711460Roj(long j) {
        this.LIZ = j;
    }
}
