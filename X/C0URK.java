package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0URK, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0URK {
    public final long LIZ;
    public long LIZIZ = 0;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0URK) {
            return CheckNpe.checkEqual(((C0URK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NoticeRequestTime:%s,%s", LIZ());
    }

    public C0URK(long j) {
        this.LIZ = j;
    }
}
