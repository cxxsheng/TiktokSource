package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ydK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1869230ydK {
    public final String LIZ;
    public final long LIZIZ;
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1869230ydK) {
            return CheckNpe.checkEqual(((C1869230ydK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TempoLogContext:%s,%s,%s", LIZ());
    }

    public C1869230ydK(String threadName, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Intrinsics.checkNotNullParameter(threadName, "threadName");
        this.LIZ = threadName;
        this.LIZIZ = j;
        this.LIZJ = jCurrentTimeMillis;
    }
}
