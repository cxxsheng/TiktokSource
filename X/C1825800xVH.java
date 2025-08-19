package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0xVH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1825800xVH {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public final boolean LJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1825800xVH) {
            return CheckNpe.checkEqual(((C1825800xVH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchShowHideEvent:%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C1825800xVH(int i) {
        this(true, true, false, i, false);
    }

    public C1825800xVH(boolean z, boolean z2, boolean z3, int i, boolean z4) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = i;
        this.LJ = z4;
    }
}
