package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Sfe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C731310Sfe {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final float LJFF;
    public final float LJI;
    public final float LJII;
    public final float LJIIIIZZ;
    public final float LJIIIZ;
    public final int LJIIJ;
    public final long LJIIJJI;
    public final boolean LJIIL;
    public final boolean LJIILIIL;
    public final int LJIILJJIL;
    public final boolean LJIILL;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Float.valueOf(this.LJ), Float.valueOf(this.LJFF), Float.valueOf(this.LJI), Float.valueOf(this.LJII), Float.valueOf(this.LJIIIIZZ), Float.valueOf(this.LJIIIZ), Integer.valueOf(this.LJIIJ), Long.valueOf(this.LJIIJJI), Boolean.valueOf(this.LJIIL), Boolean.valueOf(this.LJIILIIL), Integer.valueOf(this.LJIILJJIL), Boolean.valueOf(this.LJIILL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C731310Sfe) {
            return CheckNpe.checkEqual(((C731310Sfe) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreviewScaleParams:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public static C731310Sfe LIZ(C731310Sfe c731310Sfe, float f, int i) {
        boolean z;
        boolean z2;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        int i2;
        long j;
        boolean z3;
        boolean z4;
        int i3;
        boolean z5;
        float f9 = f;
        if ((i & 1) != 0) {
            z = c731310Sfe.LIZ;
        } else {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = c731310Sfe.LIZIZ;
        } else {
            z2 = false;
        }
        if ((i & 4) != 0) {
            f2 = c731310Sfe.LIZJ;
        } else {
            f2 = 0.0f;
        }
        if ((i & 8) != 0) {
            f3 = c731310Sfe.LIZLLL;
        } else {
            f3 = 0.0f;
        }
        if ((i & 16) != 0) {
            f4 = c731310Sfe.LJ;
        } else {
            f4 = 0.0f;
        }
        if ((i & 32) != 0) {
            f5 = c731310Sfe.LJFF;
        } else {
            f5 = 0.0f;
        }
        if ((i & 64) != 0) {
            f6 = c731310Sfe.LJI;
        } else {
            f6 = 0.0f;
        }
        if ((i & 128) != 0) {
            f7 = c731310Sfe.LJII;
        } else {
            f7 = 0.0f;
        }
        if ((i & 256) != 0) {
            f8 = c731310Sfe.LJIIIIZZ;
        } else {
            f8 = 0.0f;
        }
        if ((i & 512) != 0) {
            f9 = c731310Sfe.LJIIIZ;
        }
        if ((i & 1024) != 0) {
            i2 = c731310Sfe.LJIIJ;
        } else {
            i2 = 0;
        }
        if ((i & 2048) != 0) {
            j = c731310Sfe.LJIIJJI;
        } else {
            j = 0;
        }
        if ((i & 4096) != 0) {
            z3 = c731310Sfe.LJIIL;
        } else {
            z3 = false;
        }
        if ((i & 8192) != 0) {
            z4 = c731310Sfe.LJIILIIL;
        } else {
            z4 = false;
        }
        if ((i & 16384) != 0) {
            i3 = c731310Sfe.LJIILJJIL;
        } else {
            i3 = 0;
        }
        if ((i & 32768) != 0) {
            z5 = c731310Sfe.LJIILL;
        } else {
            z5 = false;
        }
        c731310Sfe.getClass();
        float f10 = f9;
        return new C731310Sfe(z, z2, f2, f3, f4, f5, f6, f7, f8, f10, i2, j, z3, z4, i3, z5);
    }

    public C731310Sfe(boolean z, boolean z2, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, int i, long j, boolean z3, boolean z4, int i2, boolean z5) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = f;
        this.LIZLLL = f2;
        this.LJ = f3;
        this.LJFF = f4;
        this.LJI = f5;
        this.LJII = f6;
        this.LJIIIIZZ = f7;
        this.LJIIIZ = f8;
        this.LJIIJ = i;
        this.LJIIJJI = j;
        this.LJIIL = z3;
        this.LJIILIIL = z4;
        this.LJIILJJIL = i2;
        this.LJIILL = z5;
    }
}
