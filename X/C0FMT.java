package X;

import androidx.compose.ui.window.SecureFlagPolicy;

/* renamed from: X.0FMT, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FMT {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final SecureFlagPolicy LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;

    public C0FMT() {
        this(false, true, true, SecureFlagPolicy.Inherit, true, true, false);
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z = this.LIZIZ;
        int i7 = 1231;
        if (z) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i8 = i * 31;
        if (this.LIZ) {
            i2 = 1231;
        } else {
            i2 = 1237;
        }
        int i9 = (i8 + i2) * 31;
        if (z) {
            i3 = 1231;
        } else {
            i3 = 1237;
        }
        int i10 = (i9 + i3) * 31;
        if (this.LIZJ) {
            i4 = 1231;
        } else {
            i4 = 1237;
        }
        int iHashCode = (((i10 + i4) * 31) + this.LIZLLL.hashCode()) * 31;
        if (this.LJ) {
            i5 = 1231;
        } else {
            i5 = 1237;
        }
        int i11 = (iHashCode + i5) * 31;
        if (this.LJFF) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        int i12 = (i11 + i6) * 31;
        if (!this.LJI) {
            i7 = 1237;
        }
        return i12 + i7;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0FMT(int i) {
        boolean z;
        boolean z2;
        SecureFlagPolicy secureFlagPolicy;
        boolean z3;
        boolean z4;
        if ((i & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i & 8) != 0) {
            secureFlagPolicy = SecureFlagPolicy.Inherit;
        } else {
            secureFlagPolicy = null;
        }
        if ((i & 16) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((i & 32) != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this(false, z, z2, secureFlagPolicy, z3, z4, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0FMT)) {
            return false;
        }
        C0FMT c0fmt = (C0FMT) obj;
        if (this.LIZ == c0fmt.LIZ && this.LIZIZ == c0fmt.LIZIZ && this.LIZJ == c0fmt.LIZJ && this.LIZLLL == c0fmt.LIZLLL && this.LJ == c0fmt.LJ && this.LJFF == c0fmt.LJFF && this.LJI == c0fmt.LJI) {
            return true;
        }
        return false;
    }

    public C0FMT(boolean z, boolean z2, boolean z3, SecureFlagPolicy secureFlagPolicy, boolean z4, boolean z5, boolean z6) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = secureFlagPolicy;
        this.LJ = z4;
        this.LJFF = z5;
        this.LJI = z6;
    }
}
