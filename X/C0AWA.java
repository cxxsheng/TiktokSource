package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0AWA, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AWA {
    public final long LIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0AWA) {
            return CheckNpe.checkEqual(((C0AWA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MultiInfo:%s", LIZ());
    }

    public C0AWA(long j) {
        this.LIZ = j;
    }
}
