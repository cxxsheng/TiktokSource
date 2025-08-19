package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Wgn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C833940Wgn {
    public final int LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    public C833940Wgn() {
        this(0, 31);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C833940Wgn) {
            return CheckNpe.checkEqual(((C833940Wgn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyHighlightMaskView$HighlightProps:%s,%s,%s,%s,%s", LIZ());
    }

    public C833940Wgn(int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        i = (i2 & 1) != 0 ? 0 : i;
        if ((i2 & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i2 & 4) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i2 & 8) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        boolean z4 = (i2 & 16) != 0;
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = z4;
    }
}
