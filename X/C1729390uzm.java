package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0uzm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1729390uzm {
    public volatile int LIZ;
    public volatile int LIZIZ;

    public C1729390uzm() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1729390uzm) {
            return CheckNpe.checkEqual(((C1729390uzm) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CacheMetrics:%s,%s", LIZ());
    }

    public C1729390uzm(int i) {
        this.LIZ = 0;
        this.LIZIZ = 0;
    }
}
