package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HwC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2378011HwC {
    public final C2378021HwD LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public final int LIZIZ() {
        int i;
        double dMax;
        int i2;
        if (this.LIZJ) {
            C2378021HwD c2378021HwD = this.LIZ;
            Intrinsics.checkNotNull(c2378021HwD);
            if (c2378021HwD.LIZLLL != 0) {
                C2378021HwD c2378021HwD2 = this.LIZ;
                Intrinsics.checkNotNull(c2378021HwD2);
                i2 = c2378021HwD2.LIZLLL;
            } else {
                i2 = 30;
            }
            if (this.LIZIZ) {
                Intrinsics.checkNotNull(this.LIZ);
                dMax = Math.min(r0.LIZLLL, 30.0d);
            } else {
                return i2;
            }
        } else {
            C2378021HwD c2378021HwD3 = this.LIZ;
            Intrinsics.checkNotNull(c2378021HwD3);
            if (c2378021HwD3.LIZLLL != 0) {
                C2378021HwD c2378021HwD4 = this.LIZ;
                Intrinsics.checkNotNull(c2378021HwD4);
                i = c2378021HwD4.LIZLLL;
            } else {
                i = 90;
            }
            if (!this.LIZIZ) {
                return i;
            }
            Intrinsics.checkNotNull(this.LIZ);
            dMax = Math.max(r0.LIZLLL, 90.0d);
        }
        return (int) dMax;
    }

    public final boolean LIZ(int i, boolean z) {
        int i2;
        int i3;
        if (this.LIZJ) {
            C2378021HwD c2378021HwD = this.LIZ;
            if (c2378021HwD != null && (i3 = c2378021HwD.LIZ) >= 0 && i3 <= 1 && i3 != 1) {
                if (i <= LIZIZ()) {
                    C2378021HwD c2378021HwD2 = this.LIZ;
                    Intrinsics.checkNotNull(c2378021HwD2);
                    if (z != c2378021HwD2.LIZJ) {
                        return false;
                    }
                } else {
                    return false;
                }
            } else if (i > LIZIZ()) {
                C2378021HwD c2378021HwD3 = this.LIZ;
                Intrinsics.checkNotNull(c2378021HwD3);
                if (z == c2378021HwD3.LIZJ) {
                    return true;
                }
                return false;
            }
        } else {
            C2378021HwD c2378021HwD4 = this.LIZ;
            if (c2378021HwD4 != null && (i2 = c2378021HwD4.LIZ) >= 0 && i2 <= 1 && i2 != 1) {
                if (i >= LIZIZ()) {
                    C2378021HwD c2378021HwD5 = this.LIZ;
                    Intrinsics.checkNotNull(c2378021HwD5);
                    if (z == c2378021HwD5.LIZJ) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            if (i < LIZIZ()) {
                C2378021HwD c2378021HwD6 = this.LIZ;
                Intrinsics.checkNotNull(c2378021HwD6);
                if (z == c2378021HwD6.LIZJ) {
                    return true;
                }
                return false;
            }
        }
        return true;
    }

    public C2378011HwC(C2378021HwD c2378021HwD, boolean z, boolean z2) {
        this.LIZ = c2378021HwD;
        this.LIZIZ = z;
        this.LIZJ = z2;
    }
}
