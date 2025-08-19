package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0MEK, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MEK {
    public final int LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0MEK) {
            return CheckNpe.checkEqual(((C0MEK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FastRefreshConfig:%s,%s", LIZ());
    }

    public C0MEK() {
        this(2, 200L);
    }

    public C0MEK(int i, long j) {
        this.LIZ = i;
        this.LIZIZ = j;
    }
}
