package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12nw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19906912nw {
    public final String LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19906912nw) {
            return CheckNpe.checkEqual(((C19906912nw) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IntervalMetric:%s,%s", LIZ());
    }

    public C19906912nw(String intervalName, long j) {
        Intrinsics.checkNotNullParameter(intervalName, "intervalName");
        this.LIZ = intervalName;
        this.LIZIZ = j;
    }
}
