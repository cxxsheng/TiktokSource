package X;

import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0hEi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1200490hEi {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;

    public C1200490hEi() {
        this(false, false, false, false, NitaOptAB.OPEN_ALL);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1200490hEi) {
            return CheckNpe.checkEqual(((C1200490hEi) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AiTTSModuleConfig:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1200490hEi(boolean z, boolean z2, boolean z3, boolean z4, int i) {
        boolean z5;
        boolean z6;
        z = (i & 1) != 0 ? false : z;
        if ((i & 2) != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if ((i & 4) != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        boolean z7 = (i & 8) != 0;
        z2 = (i & 16) != 0 ? false : z2;
        z3 = (i & 32) != 0 ? false : z3;
        z4 = (i & 64) != 0 ? false : z4;
        this.LIZ = z;
        this.LIZIZ = z5;
        this.LIZJ = z6;
        this.LIZLLL = z7;
        this.LJ = z2;
        this.LJFF = z3;
        this.LJI = z4;
    }
}
