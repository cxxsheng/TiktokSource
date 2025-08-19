package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0lxe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1382110lxe {
    public final double LIZ;
    public final double LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;

    public final Object[] LIZ() {
        return new Object[]{Double.valueOf(this.LIZ), Double.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1382110lxe) {
            return CheckNpe.checkEqual(((C1382110lxe) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Face2FaceRequestInfo:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1382110lxe(double d, double d2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.LIZ = d;
        this.LIZIZ = d2;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = z4;
        this.LJI = z5;
    }
}
