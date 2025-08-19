package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0rr5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1608680rr5 implements InterfaceC1591640rPb {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final long LIZJ;
    public final boolean LIZLLL;

    public C1608680rr5() {
        this(false, false, 0L, false, 15);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1608680rr5) {
            return CheckNpe.checkEqual(((C1608680rr5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FlowLikeFeatureConfig:%s,%s,%s,%s", LIZ());
    }

    public C1608680rr5(boolean z, boolean z2, long j, boolean z3, int i) {
        z = (i & 1) != 0 ? false : z;
        z2 = (i & 2) != 0 ? false : z2;
        j = (i & 4) != 0 ? 200L : j;
        z3 = (i & 8) != 0 ? false : z3;
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = j;
        this.LIZLLL = z3;
    }
}
