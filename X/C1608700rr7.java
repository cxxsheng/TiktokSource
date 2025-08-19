package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0rr7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1608700rr7 implements InterfaceC1591640rPb {
    public final long LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1608700rr7() {
        boolean z = false;
        this(0L, z, z, z, z, 63);
    }

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1608700rr7) {
            return CheckNpe.checkEqual(((C1608700rr7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TapLikeFeatureConfig:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1608700rr7(long j, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.LIZ = j;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = z4;
        this.LJFF = z5;
    }

    public /* synthetic */ C1608700rr7(long j, boolean z, boolean z2, boolean z3, boolean z4, int i) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2, false, (i & 16) != 0 ? false : z3, (i & 32) != 0 ? false : z4);
    }
}
