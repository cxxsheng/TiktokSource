package X;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1G2J, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G2J {
    public final float LIZ;
    public final float LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final boolean LJFF;
    public final float[] LJI;
    public final float[] LJII;
    public final float LJIIIIZZ;
    public final Float LJIIIZ;
    public final boolean LJIIJ;
    public final boolean LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1G2J)) {
            return false;
        }
        C1G2J c1g2j = (C1G2J) obj;
        return Float.compare(this.LIZ, c1g2j.LIZ) == 0 && Float.compare(this.LIZIZ, c1g2j.LIZIZ) == 0 && this.LIZJ == c1g2j.LIZJ && this.LIZLLL == c1g2j.LIZLLL && this.LJ == c1g2j.LJ && this.LJFF == c1g2j.LJFF && Intrinsics.areEqual(this.LJI, c1g2j.LJI) && Intrinsics.areEqual(this.LJII, c1g2j.LJII) && Float.compare(this.LJIIIIZZ, c1g2j.LJIIIIZZ) == 0 && Intrinsics.areEqual((Object) this.LJIIIZ, (Object) c1g2j.LJIIIZ) && this.LJIIJ == c1g2j.LJIIJ && this.LJIIJJI == c1g2j.LJIIJJI;
    }

    public final int hashCode() {
        int iFloatToIntBits = ((((((((((Float.floatToIntBits(this.LIZ) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        float[] fArr = this.LJI;
        int iHashCode = (((((iFloatToIntBits + (fArr == null ? 0 : Arrays.hashCode(fArr))) * 31) + Arrays.hashCode(this.LJII)) * 31) + Float.floatToIntBits(this.LJIIIIZZ)) * 31;
        Float f = this.LJIIIZ;
        return ((((iHashCode + (f != null ? f.hashCode() : 0)) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31) + (this.LJIIJJI ? 1231 : 1237);
    }

    public final String toString() {
        return "ECHotAtmosphereUIConfig(topImageHeight=" + this.LIZ + ", bgHeight=" + this.LIZIZ + ", xFontSize=" + this.LIZJ + ", numFontSize=" + this.LIZLLL + ", appendFontSize=" + this.LJ + ", useColors=" + this.LJFF + ", linearColorPosition=" + Arrays.toString(this.LJI) + ", radius=" + Arrays.toString(this.LJII) + ", hotIconMarginRightDp=" + this.LJIIIIZZ + ", paddingRightDp=" + this.LJIIIZ + ", disableBackground=" + this.LJIIJ + ", disableBorder=" + this.LJIIJJI + ')';
    }

    public C1G2J(float f, float f2, int i, int i2, int i3, boolean z, float[] fArr, float[] radius, float f3, Float f4, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(radius, "radius");
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = z;
        this.LJI = fArr;
        this.LJII = radius;
        this.LJIIIIZZ = f3;
        this.LJIIIZ = f4;
        this.LJIIJ = z2;
        this.LJIIJJI = z3;
    }
}
