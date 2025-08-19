package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0KdO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C526070KdO {
    public long LIZ;
    public long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C526070KdO) {
            return CheckNpe.checkEqual(((C526070KdO) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ContinuePlayCacheHelper$Progress:%s,%s", LIZ());
    }

    public C526070KdO(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
