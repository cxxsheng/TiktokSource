package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0IJo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C468730IJo {
    public final boolean LIZ;
    public final long LIZIZ;
    public final long LIZJ;

    public C468730IJo() {
        this(false, 0L, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C468730IJo) {
            return CheckNpe.checkEqual(((C468730IJo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReplayShotConfig:%s,%s,%s", LIZ());
    }

    public C468730IJo(boolean z, long j, int i) {
        long j2;
        z = (i & 1) != 0 ? true : z;
        j = (i & 2) != 0 ? 60000L : j;
        if ((i & 4) != 0) {
            j2 = 5000;
        } else {
            j2 = 0;
        }
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = j2;
    }
}
