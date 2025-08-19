package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0zxg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1920290zxg {
    public final long LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1920290zxg) {
            return CheckNpe.checkEqual(((C1920290zxg) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InternalLatLng:%s,%s", LIZ());
    }

    public C1920290zxg(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
