package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0yeO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1869890yeO {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1869890yeO() {
        boolean z = false;
        this(z, z, z, z, 63);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1869890yeO) {
            return CheckNpe.checkEqual(((C1869890yeO) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreloadOptions:%s,%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1869890yeO(boolean z, boolean z2, boolean z3, boolean z4, int i) {
        boolean z5;
        boolean z6 = z4;
        boolean z7 = z3;
        boolean z8 = z2;
        boolean z9 = (i & 1) != 0 ? false : z;
        z8 = (i & 2) != 0 ? true : z8;
        if ((i & 4) != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this(z9, z8, z5, (i & 8) != 0 ? false : z7, false, (i & 32) != 0 ? false : z6);
    }

    public C1869890yeO(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = z6;
    }
}
