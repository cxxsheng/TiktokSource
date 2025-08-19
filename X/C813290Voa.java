package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Voa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C813290Voa {
    public final long LIZ;
    public final long LIZIZ;
    public final C813300Vob LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C813290Voa) {
            return CheckNpe.checkEqual(((C813290Voa) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AttestationResult$MonitorData:%s,%s,%s", LIZ());
    }

    public C813290Voa(long j, long j2, C813300Vob c813300Vob) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = c813300Vob;
    }
}
