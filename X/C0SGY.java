package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0SGY, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SGY {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    /* JADX WARN: Illegal instructions before constructor call */
    public C0SGY() {
        boolean z = false;
        this(z, z, z, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0SGY) {
            return CheckNpe.checkEqual(((C0SGY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VolumeChangeBizExtra:%s,%s,%s", LIZ());
    }

    public C0SGY(boolean z, boolean z2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
    }

    public /* synthetic */ C0SGY(boolean z, boolean z2, boolean z3, int i) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3);
    }
}
