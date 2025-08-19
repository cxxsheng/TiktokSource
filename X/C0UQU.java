package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UQU, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UQU {
    public final long LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UQU) {
            return CheckNpe.checkEqual(((C0UQU) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LimitRecord:%s,%s", LIZ());
    }

    public C0UQU(long j, int i) {
        this.LIZ = j;
        this.LIZIZ = i;
    }
}
