package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.06j6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1728906j6 {
    public final long LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1728906j6) {
            return CheckNpe.checkEqual(((C1728906j6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReplayLocalProgress:%s,%s", LIZ());
    }

    public C1728906j6(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
