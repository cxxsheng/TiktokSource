package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.04W4, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04W4 {
    public final long LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C04W4) {
            return CheckNpe.checkEqual(((C04W4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SeiTimePair:%s,%s", LIZ());
    }

    public C04W4(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
