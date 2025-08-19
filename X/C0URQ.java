package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0URQ, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0URQ {
    public final long LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0URQ) {
            return CheckNpe.checkEqual(((C0URQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("JankRecordInfo:%s,%s", LIZ());
    }

    public C0URQ(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
