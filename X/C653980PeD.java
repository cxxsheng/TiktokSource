package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0PeD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C653980PeD {
    public long LIZ;
    public long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C653980PeD) {
            return CheckNpe.checkEqual(((C653980PeD) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DurationModel:%s,%s", LIZ());
    }

    public C653980PeD(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
