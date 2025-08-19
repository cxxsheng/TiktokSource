package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.04Q2, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04Q2 {
    public long LIZ;
    public long LIZIZ;

    public C04Q2() {
        this(0L, 3);
    }

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C04Q2) {
            return CheckNpe.checkEqual(((C04Q2) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveEnterRoomMonitor$BaseDuration:%s,%s", LIZ());
    }

    public C04Q2(long j, int i) {
        j = (i & 1) != 0 ? -1L : j;
        long j2 = (i & 2) == 0 ? 0L : -1L;
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
