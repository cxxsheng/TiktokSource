package X;

import android.graphics.Bitmap;
import android.util.Size;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ITS, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1ITS {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public C1376540lof LJFF;
    public C1376530loe LJI;
    public C1376500lob LJII;
    public C1376350loM LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public boolean LJIIL;
    public String LJIILIIL;
    public Bitmap LJIILJJIL;
    public C745600T6l LJIILL;

    public C1ITS() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1ITS)) {
            return false;
        }
        C1ITS c1its = (C1ITS) obj;
        return Intrinsics.areEqual(this.LIZ, c1its.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1its.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1its.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1its.LIZLLL) && Intrinsics.areEqual(this.LJ, c1its.LJ) && Intrinsics.areEqual(this.LJFF, c1its.LJFF) && Intrinsics.areEqual(this.LJI, c1its.LJI) && Intrinsics.areEqual(this.LJII, c1its.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1its.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1its.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1its.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1its.LJIIJJI) && this.LJIIL == c1its.LJIIL && Intrinsics.areEqual(this.LJIILIIL, c1its.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1its.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1its.LJIILL);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ.hashCode()) * 31) + this.LJIIJ.hashCode()) * 31) + this.LJIIJJI.hashCode()) * 31) + (this.LJIIL ? 1231 : 1237)) * 31) + this.LJIILIIL.hashCode()) * 31;
        Bitmap bitmap = this.LJIILJJIL;
        return ((iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31) + this.LJIILL.hashCode();
    }

    public final String toString() {
        return "EraseTaskShareData(sourcePath=" + this.LIZ + ", compressedSourcePath=" + this.LIZIZ + ", compressedSourceTosUri=" + this.LIZJ + ", maskPath=" + this.LIZLLL + ", maskTosUri=" + this.LJ + ", compressConfig=" + this.LJFF + ", uploadConfig=" + this.LJI + ", saveConfig=" + this.LJII + ", eraseBizModel=" + this.LJIIIIZZ + ", eraseResultTosUri=" + this.LJIIIZ + ", eraseAlphaHttpUrl=" + this.LJIIJ + ", eraseAlphaPath=" + this.LJIIJJI + ", isSecurityPass=" + this.LJIIL + ", outputPath=" + this.LJIILIIL + ", outputBitmap=" + this.LJIILJJIL + ", perfModel=" + this.LJIILL + ')';
    }

    public final String LIZ() {
        return C0U2L.LIZ(this.LIZ, this.LJFF.LIZIZ);
    }

    public C1ITS(int i) {
        C1376540lof c1376540lof = new C1376540lof((Size) null, 3);
        int i2 = 0;
        C1376530loe c1376530loe = new C1376530loe(i2);
        C1376500lob c1376500lob = new C1376500lob(i2);
        C1376350loM c1376350loM = new C1376350loM(0, 0, 0, null, null, false, null, 255);
        C745600T6l c745600T6l = new C745600T6l();
        this.LIZ = "";
        this.LIZIZ = "";
        this.LIZJ = "";
        this.LIZLLL = "";
        this.LJ = "";
        this.LJFF = c1376540lof;
        this.LJI = c1376530loe;
        this.LJII = c1376500lob;
        this.LJIIIIZZ = c1376350loM;
        this.LJIIIZ = "";
        this.LJIIJ = "";
        this.LJIIJJI = "";
        this.LJIIL = false;
        this.LJIILIIL = "";
        this.LJIILJJIL = null;
        this.LJIILL = c745600T6l;
    }
}
