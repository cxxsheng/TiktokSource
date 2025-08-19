package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0VYb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C803740VYb {
    public final long LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C803740VYb) {
            return CheckNpe.checkEqual(((C803740VYb) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EventTime:%s,%s", LIZ());
    }

    public C803740VYb(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
