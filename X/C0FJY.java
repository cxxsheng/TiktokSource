package X;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FJY, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FJY implements C0F8Q {
    public final Path LIZIZ;
    public RectF LIZJ;
    public float[] LIZLLL;
    public Matrix LJ;

    public C0FJY() {
        this(0);
    }

    @Override // X.C0F8Q
    public final boolean LIZJ() {
        return this.LIZIZ.isConvex();
    }

    public final boolean LJIJ() {
        return this.LIZIZ.isEmpty();
    }

    @Override // X.C0F8Q
    public final void close() {
        this.LIZIZ.close();
    }

    @Override // X.C0F8Q
    public final void reset() {
        this.LIZIZ.reset();
    }

    @Override // X.C0F8Q
    public final void rewind() {
        this.LIZIZ.rewind();
    }

    @Override // X.C0F8Q
    public final int LIZ() {
        if (this.LIZIZ.getFillType() == Path.FillType.EVEN_ODD) {
            return 1;
        }
        return 0;
    }

    public final C370530EXw LJIIZILJ() {
        if (this.LIZJ == null) {
            this.LIZJ = new RectF();
        }
        RectF rectF = this.LIZJ;
        Intrinsics.checkNotNull(rectF);
        this.LIZIZ.computeBounds(rectF, true);
        return new C370530EXw(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public /* synthetic */ C0FJY(int i) {
        this(new Path());
    }

    @Override // X.C0F8Q
    public final void LJI(int i) {
        Path.FillType fillType;
        Path path = this.LIZIZ;
        if (i == 1) {
            fillType = Path.FillType.EVEN_ODD;
        } else {
            fillType = Path.FillType.WINDING;
        }
        path.setFillType(fillType);
    }

    public C0FJY(Path path) {
        this.LIZIZ = path;
    }

    @Override // X.C0F8Q
    public final void LJFF(float[] fArr) {
        if (this.LJ == null) {
            this.LJ = new Matrix();
        }
        Matrix matrix = this.LJ;
        Intrinsics.checkNotNull(matrix);
        C392810FLo.LIZ(matrix, fArr);
        Path path = this.LIZIZ;
        Matrix matrix2 = this.LJ;
        Intrinsics.checkNotNull(matrix2);
        path.transform(matrix2);
    }

    public final void LJIJI(long j) {
        Matrix matrix = this.LJ;
        if (matrix == null) {
            this.LJ = new Matrix();
        } else {
            Intrinsics.checkNotNull(matrix);
            matrix.reset();
        }
        Matrix matrix2 = this.LJ;
        Intrinsics.checkNotNull(matrix2);
        matrix2.setTranslate(C0EYM.LIZLLL(j), C0EYM.LJ(j));
        Path path = this.LIZIZ;
        Matrix matrix3 = this.LJ;
        Intrinsics.checkNotNull(matrix3);
        path.transform(matrix3);
    }

    public final void LJIILL(C370530EXw c370530EXw) {
        if (!Float.isNaN(c370530EXw.LIZ)) {
            if (!Float.isNaN(c370530EXw.LIZIZ)) {
                if (!Float.isNaN(c370530EXw.LIZJ)) {
                    if (!Float.isNaN(c370530EXw.LIZLLL)) {
                        if (this.LIZJ == null) {
                            this.LIZJ = new RectF();
                        }
                        RectF rectF = this.LIZJ;
                        Intrinsics.checkNotNull(rectF);
                        rectF.set(c370530EXw.LIZ, c370530EXw.LIZIZ, c370530EXw.LIZJ, c370530EXw.LIZLLL);
                        Path path = this.LIZIZ;
                        RectF rectF2 = this.LIZJ;
                        Intrinsics.checkNotNull(rectF2);
                        path.addRect(rectF2, Path.Direction.CCW);
                        return;
                    }
                    "Rect.bottom is NaN".toString();
                    throw new IllegalStateException("Rect.bottom is NaN");
                }
                "Rect.right is NaN".toString();
                throw new IllegalStateException("Rect.right is NaN");
            }
            "Rect.top is NaN".toString();
            throw new IllegalStateException("Rect.top is NaN");
        }
        "Rect.left is NaN".toString();
        throw new IllegalStateException("Rect.left is NaN");
    }

    @Override // X.C0F8Q
    public final void LJIIJJI(C0F8J c0f8j) {
        if (this.LIZJ == null) {
            this.LIZJ = new RectF();
        }
        RectF rectF = this.LIZJ;
        Intrinsics.checkNotNull(rectF);
        rectF.set(c0f8j.LIZ, c0f8j.LIZIZ, c0f8j.LIZJ, c0f8j.LIZLLL);
        if (this.LIZLLL == null) {
            this.LIZLLL = new float[8];
        }
        float[] fArr = this.LIZLLL;
        Intrinsics.checkNotNull(fArr);
        fArr[0] = C0F8G.LIZIZ(c0f8j.LJ);
        fArr[1] = C0F8G.LIZJ(c0f8j.LJ);
        fArr[2] = C0F8G.LIZIZ(c0f8j.LJFF);
        fArr[3] = C0F8G.LIZJ(c0f8j.LJFF);
        fArr[4] = C0F8G.LIZIZ(c0f8j.LJI);
        fArr[5] = C0F8G.LIZJ(c0f8j.LJI);
        fArr[6] = C0F8G.LIZIZ(c0f8j.LJII);
        fArr[7] = C0F8G.LIZJ(c0f8j.LJII);
        Path path = this.LIZIZ;
        RectF rectF2 = this.LIZJ;
        Intrinsics.checkNotNull(rectF2);
        float[] fArr2 = this.LIZLLL;
        Intrinsics.checkNotNull(fArr2);
        path.addRoundRect(rectF2, fArr2, Path.Direction.CCW);
    }

    @Override // X.C0F8Q
    public final void LIZIZ(float f, float f2) {
        this.LIZIZ.moveTo(f, f2);
    }

    @Override // X.C0F8Q
    public final void LJII(float f, float f2) {
        this.LIZIZ.rLineTo(f, f2);
    }

    @Override // X.C0F8Q
    public final void LJIILIIL(float f, float f2) {
        this.LIZIZ.rMoveTo(f, f2);
    }

    @Override // X.C0F8Q
    public final void LJIILJJIL(float f, float f2) {
        this.LIZIZ.lineTo(f, f2);
    }

    @Override // X.C0F8Q
    public final void LIZLLL(C0F8Q c0f8q, long j) {
        Path path = this.LIZIZ;
        if (c0f8q instanceof C0FJY) {
            path.addPath(((C0FJY) c0f8q).LIZIZ, C0EYM.LIZLLL(j), C0EYM.LJ(j));
            return;
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    public final void LJIILLIIL(C370530EXw c370530EXw, float f) {
        float f2 = c370530EXw.LIZ;
        float f3 = c370530EXw.LIZIZ;
        float f4 = c370530EXw.LIZJ;
        float f5 = c370530EXw.LIZLLL;
        if (this.LIZJ == null) {
            this.LIZJ = new RectF();
        }
        RectF rectF = this.LIZJ;
        Intrinsics.checkNotNull(rectF);
        rectF.set(f2, f3, f4, f5);
        Path path = this.LIZIZ;
        RectF rectF2 = this.LIZJ;
        Intrinsics.checkNotNull(rectF2);
        path.arcTo(rectF2, f, 90.0f, false);
    }

    @Override // X.C0F8Q
    public final boolean LJ(C0F8Q c0f8q, C0F8Q c0f8q2, int i) {
        Path.Op op;
        if (i == 0) {
            op = Path.Op.DIFFERENCE;
        } else if (i == 1) {
            op = Path.Op.INTERSECT;
        } else if (i == 4) {
            op = Path.Op.REVERSE_DIFFERENCE;
        } else if (i == 2) {
            op = Path.Op.UNION;
        } else {
            op = Path.Op.XOR;
        }
        Path path = this.LIZIZ;
        if (c0f8q instanceof C0FJY) {
            Path path2 = ((C0FJY) c0f8q).LIZIZ;
            if (c0f8q2 instanceof C0FJY) {
                return path.op(path2, ((C0FJY) c0f8q2).LIZIZ, op);
            }
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    @Override // X.C0F8Q
    public final void LJIIIZ(float f, float f2, float f3, float f4) {
        this.LIZIZ.rQuadTo(f, f2, f3, f4);
    }

    @Override // X.C0F8Q
    public final void LJIIJ(float f, float f2, float f3, float f4) {
        this.LIZIZ.quadTo(f, f2, f3, f4);
    }

    @Override // X.C0F8Q
    public final void LJIIIIZZ(float f, float f2, float f3, float f4, float f5, float f6) {
        this.LIZIZ.rCubicTo(f, f2, f3, f4, f5, f6);
    }

    @Override // X.C0F8Q
    public final void LJIIL(float f, float f2, float f3, float f4, float f5, float f6) {
        this.LIZIZ.cubicTo(f, f2, f3, f4, f5, f6);
    }
}
