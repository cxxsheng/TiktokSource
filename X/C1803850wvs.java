package X;

import android.graphics.Matrix;
import android.graphics.Path;
import com.ss.android.ugc.aweme.utils.superellipse.SuperEllipse;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0wvs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1803850wvs {
    public int LIZ;
    public int LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final boolean LJ;
    public final SuperEllipse LJFF;
    public final float LJIIJJI;
    public final float LJIIL;
    public final Path LJIILL;
    public final Path LJIILLIIL;
    public final Path LJIIZILJ;
    public final Path LJIJ;
    public final Path LJI = new Path();
    public final Matrix LJII = new Matrix();
    public final Matrix LJIIIIZZ = new Matrix();
    public final Matrix LJIIIZ = new Matrix();
    public final Matrix LJIIJ = new Matrix();
    public int LJIILIIL = -1;
    public int LJIILJJIL = -1;

    public final Path LIZ() {
        Path path = this.LJI;
        int i = this.LIZ;
        if (i != this.LJIILIIL || this.LIZIZ != this.LJIILJJIL) {
            this.LJIILIIL = i;
            this.LJIILJJIL = this.LIZIZ;
            Matrix matrix = this.LJII;
            matrix.reset();
            matrix.setScale(this.LJIIJJI, this.LJIIL);
            matrix.postTranslate(this.LJIIJJI, this.LJIIL);
            Matrix matrix2 = this.LJIIIIZZ;
            matrix2.setScale(this.LJIIJJI, this.LJIIL);
            matrix2.postTranslate(this.LIZ - this.LJIIJJI, this.LJIIL);
            Matrix matrix3 = this.LJIIIZ;
            matrix3.setScale(this.LJIIJJI, this.LJIIL);
            matrix3.postTranslate(this.LIZ - this.LJIIJJI, this.LIZIZ - this.LJIIL);
            Matrix matrix4 = this.LJIIJ;
            matrix4.setScale(this.LJIIJJI, this.LJIIL);
            matrix4.postTranslate(this.LJIIJJI, this.LIZIZ - this.LJIIL);
            path.reset();
            path.moveTo(0.0f, this.LJIIL);
            this.LJIILL.reset();
            ((C769250Tzk) this.LJFF.LJ.getValue()).LIZ.transform(this.LJII, this.LJIILL);
            path.addPath(this.LJIILL);
            this.LJIILLIIL.reset();
            ((C769250Tzk) this.LJFF.LJ.getValue()).LIZIZ.transform(this.LJIIIIZZ, this.LJIILLIIL);
            path.addPath(this.LJIILLIIL);
            this.LJIIZILJ.reset();
            ((C769250Tzk) this.LJFF.LJ.getValue()).LIZJ.transform(this.LJIIIZ, this.LJIIZILJ);
            path.addPath(this.LJIIZILJ);
            this.LJIJ.reset();
            ((C769250Tzk) this.LJFF.LJ.getValue()).LIZLLL.transform(this.LJIIJ, this.LJIJ);
            path.addPath(this.LJIJ);
            if (!this.LJ) {
                float f = this.LIZ;
                float f2 = this.LIZIZ;
                path.moveTo(0.0f, this.LJIIL);
                path.lineTo(this.LJIIJJI, 0.0f);
                path.lineTo(f - this.LJIIJJI, 0.0f);
                path.lineTo(f, this.LJIIL);
                path.lineTo(f, f2 - this.LJIIL);
                path.lineTo(f - this.LJIIJJI, f2);
                path.lineTo(this.LJIIJJI, f2);
                path.lineTo(0.0f, f2 - this.LJIIL);
                path.lineTo(0.0f, this.LJIIL);
                path.close();
            }
        }
        return this.LJI;
    }

    public final void LIZIZ(int i, int i2) {
        float f = 2;
        float f2 = 1;
        this.LIZ = RangesKt___RangesKt.coerceAtLeast(i, (int) ((this.LIZJ * f) + f2));
        this.LIZIZ = RangesKt___RangesKt.coerceAtLeast(i2, (int) ((f * this.LIZLLL) + f2));
    }

    public C1803850wvs(float f, float f2, int i, int i2, boolean z) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = f;
        this.LIZLLL = f2;
        this.LJ = z;
        this.LJFF = new SuperEllipse(new C958840awx(f2 / f, z));
        float f3 = 2;
        this.LJIIJJI = f / f3;
        this.LJIIL = f2 / f3;
        LIZIZ(this.LIZ, this.LIZIZ);
        this.LJIILL = new Path();
        this.LJIILLIIL = new Path();
        this.LJIIZILJ = new Path();
        this.LJIJ = new Path();
    }
}
