package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Flk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C403850Flk {
    public final long LIZ;
    public final long LIZIZ;
    public final long LIZJ;

    public C403850Flk() {
        this(0L, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C403850Flk) {
            return CheckNpe.checkEqual(((C403850Flk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PoiTraceService$TraceBean:%s,%s,%s", LIZ());
    }

    public C403850Flk(long j, int i) {
        this.LIZ = (i & 1) != 0 ? 0L : j;
        this.LIZIZ = 0L;
        this.LIZJ = 0L;
    }
}
