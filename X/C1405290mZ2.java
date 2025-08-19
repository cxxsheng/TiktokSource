package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0mZ2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1405290mZ2 {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    public C1405290mZ2() {
        this(false, false, 31);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1405290mZ2) {
            return CheckNpe.checkEqual(((C1405290mZ2) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ExclusiveMomentScope:%s,%s,%s,%s,%s", LIZ());
    }

    public C1405290mZ2(boolean z, boolean z2, int i) {
        z = (i & 2) != 0 ? false : z;
        z2 = (i & 16) != 0 ? true : z2;
        this.LIZ = false;
        this.LIZIZ = z;
        this.LIZJ = false;
        this.LIZLLL = false;
        this.LJ = z2;
    }
}
