package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.06A7, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06A7 {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    public C06A7() {
        this(false, false, false, false, 31);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C06A7) {
            return CheckNpe.checkEqual(((C06A7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LandscapeVisibilityControllerWidget$Config:%s,%s,%s,%s,%s", LIZ());
    }

    public C06A7(boolean z, boolean z2, boolean z3, boolean z4, int i) {
        boolean z5;
        z = (i & 1) != 0 ? false : z;
        z2 = (i & 2) != 0 ? false : z2;
        z3 = (i & 4) != 0 ? false : z3;
        if ((i & 8) != 0) {
            z5 = z;
        } else {
            z5 = false;
        }
        z4 = (i & 16) != 0 ? false : z4;
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z5;
        this.LJ = z4;
    }
}
