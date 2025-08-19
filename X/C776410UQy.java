package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UQy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776410UQy {
    public final boolean LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C776410UQy) {
            return CheckNpe.checkEqual(((C776410UQy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LivePagingStatus:%s,%s", LIZ());
    }

    public C776410UQy(boolean z, long j) {
        this.LIZ = z;
        this.LIZIZ = j;
    }
}
