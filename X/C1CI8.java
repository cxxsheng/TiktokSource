package X;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Shader;
import androidx.collection.RenamedArrayMap;
import androidx.core.view.ViewCompat;

/* renamed from: X.1CI8, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CI8 {
    public static final Matrix LJIILL = new Matrix();
    public final Path LIZ;
    public final Path LIZIZ;
    public final Matrix LIZJ;
    public Paint LIZLLL;
    public Paint LJ;
    public PathMeasure LJFF;
    public final C1CI5 LJI;
    public float LJII;
    public float LJIIIIZZ;
    public float LJIIIZ;
    public float LJIIJ;
    public int LJIIJJI;
    public String LJIIL;
    public Boolean LJIILIIL;
    public final RenamedArrayMap<String, Object> LJIILJJIL;

    public int getRootAlpha() {
        return this.LJIIJJI;
    }

    public float getAlpha() {
        return getRootAlpha() / 255.0f;
    }

    public C1CI8() {
        this.LIZJ = new Matrix();
        this.LJII = 0.0f;
        this.LJIIIIZZ = 0.0f;
        this.LJIIIZ = 0.0f;
        this.LJIIJ = 0.0f;
        this.LJIIJJI = 255;
        this.LJIIL = null;
        this.LJIILIIL = null;
        this.LJIILJJIL = new RenamedArrayMap<>();
        this.LJI = new C1CI5();
        this.LIZ = new Path();
        this.LIZIZ = new Path();
    }

    public void setRootAlpha(int i) {
        this.LJIIJJI = i;
    }

    public void setAlpha(float f) {
        setRootAlpha((int) (f * 255.0f));
    }

    public C1CI8(C1CI8 c1ci8) {
        this.LIZJ = new Matrix();
        this.LJII = 0.0f;
        this.LJIIIIZZ = 0.0f;
        this.LJIIIZ = 0.0f;
        this.LJIIJ = 0.0f;
        this.LJIIJJI = 255;
        this.LJIIL = null;
        this.LJIILIIL = null;
        RenamedArrayMap<String, Object> renamedArrayMap = new RenamedArrayMap<>();
        this.LJIILJJIL = renamedArrayMap;
        this.LJI = new C1CI5(c1ci8.LJI, renamedArrayMap);
        this.LIZ = new Path(c1ci8.LIZ);
        this.LIZIZ = new Path(c1ci8.LIZIZ);
        this.LJII = c1ci8.LJII;
        this.LJIIIIZZ = c1ci8.LJIIIIZZ;
        this.LJIIIZ = c1ci8.LJIIIZ;
        this.LJIIJ = c1ci8.LJIIJ;
        this.LJIIJJI = c1ci8.LJIIJJI;
        this.LJIIL = c1ci8.LJIIL;
        String str = c1ci8.LJIIL;
        if (str != null) {
            renamedArrayMap.put(str, this);
        }
        this.LJIILIIL = c1ci8.LJIILIIL;
    }

    public final void LIZ(C1CI5 c1ci5, Matrix matrix, Canvas canvas, int i, int i2) {
        boolean z;
        Path.FillType fillType;
        c1ci5.LIZ.set(matrix);
        c1ci5.LIZ.preConcat(c1ci5.LJIIIZ);
        canvas.save();
        for (int i3 = 0; i3 < c1ci5.LIZIZ.size(); i3++) {
            C1CI4 c1ci4 = c1ci5.LIZIZ.get(i3);
            if (c1ci4 instanceof C1CI5) {
                LIZ((C1CI5) c1ci4, c1ci5.LIZ, canvas, i, i2);
            } else if (c1ci4 instanceof C1CI2) {
                C1CI2 c1ci2 = (C1CI2) c1ci4;
                float f = i / this.LJIIIZ;
                float f2 = i2 / this.LJIIJ;
                float fMin = Math.min(f, f2);
                Matrix matrix2 = c1ci5.LIZ;
                this.LIZJ.set(matrix2);
                this.LIZJ.postScale(f, f2);
                float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
                matrix2.mapVectors(fArr);
                float fHypot = (float) Math.hypot(fArr[0], fArr[1]);
                float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
                float f3 = (fArr[0] * fArr[3]) - (fArr[1] * fArr[2]);
                float fMax = Math.max(fHypot, fHypot2);
                if (fMax > 0.0f) {
                    float fAbs = Math.abs(f3) / fMax;
                    if (fAbs != 0.0f) {
                        Path path = this.LIZ;
                        c1ci2.getClass();
                        path.reset();
                        C1CI0[] c1ci0Arr = c1ci2.LIZ;
                        if (c1ci0Arr != null) {
                            C1CI0.LIZIZ(c1ci0Arr, path);
                        }
                        Path path2 = this.LIZ;
                        this.LIZIZ.reset();
                        if (c1ci2 instanceof C1CI3) {
                            this.LIZIZ.addPath(path2, this.LIZJ);
                            canvas.clipPath(this.LIZIZ);
                        } else {
                            C1CI7 c1ci7 = (C1CI7) c1ci2;
                            float f4 = c1ci7.LJIIIZ;
                            if (f4 != 0.0f || c1ci7.LJIIJ != 1.0f) {
                                float f5 = c1ci7.LJIIJJI;
                                float f6 = (f4 + f5) % 1.0f;
                                float f7 = (c1ci7.LJIIJ + f5) % 1.0f;
                                if (this.LJFF == null) {
                                    this.LJFF = new PathMeasure();
                                }
                                this.LJFF.setPath(this.LIZ, false);
                                float length = this.LJFF.getLength();
                                float f8 = f6 * length;
                                float f9 = f7 * length;
                                path2.reset();
                                if (f8 > f9) {
                                    this.LJFF.getSegment(f8, length, path2, true);
                                    this.LJFF.getSegment(0.0f, f9, path2, true);
                                } else {
                                    this.LJFF.getSegment(f8, f9, path2, true);
                                }
                                path2.rLineTo(0.0f, 0.0f);
                            }
                            this.LIZIZ.addPath(path2, this.LIZJ);
                            C1CI6 c1ci6 = c1ci7.LJFF;
                            if (c1ci6.LIZ == null && c1ci6.LIZJ == 0) {
                                z = false;
                            } else {
                                z = true;
                            }
                            if (z) {
                                if (this.LJ == null) {
                                    Paint paint = new Paint(1);
                                    this.LJ = paint;
                                    paint.setStyle(Paint.Style.FILL);
                                }
                                Paint paint2 = this.LJ;
                                Shader shader = c1ci6.LIZ;
                                if (shader != null) {
                                    shader.setLocalMatrix(this.LIZJ);
                                    paint2.setShader(shader);
                                    paint2.setAlpha(Math.round(c1ci7.LJIIIIZZ * 255.0f));
                                } else {
                                    paint2.setColor((c1ci6.LIZJ & ViewCompat.MEASURED_SIZE_MASK) | (((int) (Color.alpha(r2) * c1ci7.LJIIIIZZ)) << 24));
                                }
                                paint2.setColorFilter(null);
                                Path path3 = this.LIZIZ;
                                if (c1ci7.LJII == 0) {
                                    fillType = Path.FillType.WINDING;
                                } else {
                                    fillType = Path.FillType.EVEN_ODD;
                                }
                                path3.setFillType(fillType);
                                canvas.drawPath(this.LIZIZ, paint2);
                            }
                            C1CI6 c1ci62 = c1ci7.LIZLLL;
                            if (c1ci62.LIZ != null || c1ci62.LIZJ != 0) {
                                if (this.LIZLLL == null) {
                                    Paint paint3 = new Paint(1);
                                    this.LIZLLL = paint3;
                                    paint3.setStyle(Paint.Style.STROKE);
                                }
                                Paint paint4 = this.LIZLLL;
                                Paint.Join join = c1ci7.LJIILIIL;
                                if (join != null) {
                                    paint4.setStrokeJoin(join);
                                }
                                Paint.Cap cap = c1ci7.LJIIL;
                                if (cap != null) {
                                    paint4.setStrokeCap(cap);
                                }
                                paint4.setStrokeMiter(c1ci7.LJIILJJIL);
                                Shader shader2 = c1ci62.LIZ;
                                if (shader2 != null) {
                                    shader2.setLocalMatrix(this.LIZJ);
                                    paint4.setShader(shader2);
                                    paint4.setAlpha(Math.round(c1ci7.LJI * 255.0f));
                                } else {
                                    paint4.setColor((c1ci62.LIZJ & ViewCompat.MEASURED_SIZE_MASK) | (((int) (Color.alpha(r2) * c1ci7.LJI)) << 24));
                                }
                                paint4.setColorFilter(null);
                                paint4.setStrokeWidth(c1ci7.LJ * fAbs * fMin);
                                canvas.drawPath(this.LIZIZ, paint4);
                            }
                        }
                    }
                }
            }
        }
        canvas.restore();
    }
}
