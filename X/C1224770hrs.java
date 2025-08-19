package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0hrs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1224770hrs {
    public final boolean LIZ;
    public final long LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1224770hrs) {
            return CheckNpe.checkEqual(((C1224770hrs) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HubbleSearchRequestDurationEvent:%s,%s,%s", LIZ());
    }

    public C1224770hrs(boolean z, long j, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = z2;
    }
}
