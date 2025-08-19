package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UPj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776000UPj {
    public final long LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C776000UPj) {
            return CheckNpe.checkEqual(((C776000UPj) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchTimeLineFetchReqParams:%s,%s,%s", LIZ());
    }

    public C776000UPj() {
        this(0L, 50, 0);
    }

    public C776000UPj(long j, int i, int i2) {
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
