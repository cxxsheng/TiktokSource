package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Sl9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C734720Sl9 {
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final float LJFF;
    public final float LJI;
    public final float LJII;
    public final float LJIIIIZZ;
    public final float LJIIIZ;
    public final float LJIIJ;
    public final float LJIIJJI;
    public final float LJIIL;
    public final float LJIILIIL;
    public final float LJIILJJIL;
    public final float LJIILL;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Float.valueOf(this.LJ), Float.valueOf(this.LJFF), Float.valueOf(this.LJI), Float.valueOf(this.LJII), Float.valueOf(this.LJIIIIZZ), Float.valueOf(this.LJIIIZ), Float.valueOf(this.LJIIJ), Float.valueOf(this.LJIIJJI), Float.valueOf(this.LJIIL), Float.valueOf(this.LJIILIIL), Float.valueOf(this.LJIILJJIL), Float.valueOf(this.LJIILL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C734720Sl9) {
            return CheckNpe.checkEqual(((C734720Sl9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CoordinateSystemParams:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C734720Sl9(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12) {
        this(f, f2, f3, f4, f5, f6, f7, f8, f9, f10, 0.0f, 0.0f, 0.0f, 0.0f, f11, f12);
    }

    public C734720Sl9(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
        this.LJ = f5;
        this.LJFF = f6;
        this.LJI = f7;
        this.LJII = f8;
        this.LJIIIIZZ = f9;
        this.LJIIIZ = f10;
        this.LJIIJ = f11;
        this.LJIIJJI = f12;
        this.LJIIL = f13;
        this.LJIILIIL = f14;
        this.LJIILJJIL = f15;
        this.LJIILL = f16;
    }
}
