package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WFx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C824500WFx {
    public final String LIZ;
    public final long LIZIZ;
    public long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C824500WFx) {
            return CheckNpe.checkEqual(((C824500WFx) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TraceEventData:%s,%s,%s", LIZ());
    }

    public C824500WFx(String traceName, long j, long j2) {
        Intrinsics.checkNotNullParameter(traceName, "traceName");
        this.LIZ = traceName;
        this.LIZIZ = j;
        this.LIZJ = j2;
    }
}
