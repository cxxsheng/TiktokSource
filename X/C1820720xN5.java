package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0xN5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1820720xN5 {
    public final long LIZ;
    public long LIZIZ;
    public long LIZJ = -1;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1820720xN5) {
            return CheckNpe.checkEqual(((C1820720xN5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("XrGameUserRoleInfo:%s,%s,%s", LIZ());
    }

    public C1820720xN5(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
