package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0US1, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0US1 {
    public final long LIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0US1) {
            return CheckNpe.checkEqual(((C0US1) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveEndEvent:%s", LIZ());
    }

    public C0US1(long j) {
        this.LIZ = j;
    }
}
