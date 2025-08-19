package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import com.facebook.keyframes.model.KFAnimation;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* renamed from: X.1ERC, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1ERC extends Drawable implements C1E7V {
    public final C2285481ERb a;
    public final Paint b;
    public final List<C1ERD> c;
    public final SparseArray<Matrix> d;
    public final C1E7X e;
    public final Matrix f;
    public final Matrix g;
    public final Matrix h;
    public float i;
    public float j;
    public float k;
    public final Map<String, C2280421E7p> l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4810m;
    public WeakReference<InterfaceC880280YYl> n;

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    public final void LIZIZ() {
        C1E7X c1e7x = this.e;
        c1e7x.e = false;
        c1e7x.LIZIZ();
        c1e7x.LIZJ();
    }

    @Override // X.C1E7V
    public final void onStop() {
        InterfaceC880280YYl interfaceC880280YYl;
        WeakReference<InterfaceC880280YYl> weakReference = this.n;
        if (weakReference == null || (interfaceC880280YYl = weakReference.get()) == null) {
            return;
        }
        interfaceC880280YYl.onAnimationEnd();
        this.n.clear();
    }

    @Override // X.C1E7V
    public final void onProgressUpdate(float f) {
        LIZ(f);
        invalidateSelf();
    }

    public C1ERC(C2280321E7f c2280321E7f) {
        Map<String, C2280421E7p> mapUnmodifiableMap;
        Paint paint = new Paint(1);
        this.b = paint;
        this.f4810m = false;
        C2285481ERb c2285481ERb = c2280321E7f.LIZ;
        this.a = c2285481ERb;
        Map<String, C2280421E7p> map = c2280321E7f.LIZIZ.LIZ;
        if (map == null) {
            mapUnmodifiableMap = null;
        } else {
            mapUnmodifiableMap = Collections.unmodifiableMap(map);
        }
        this.l = mapUnmodifiableMap;
        this.f = new Matrix();
        this.g = new Matrix();
        this.h = new Matrix();
        this.e = new C1E7X(this, c2285481ERb.LIZ, c2285481ERb.LIZIZ);
        paint.setStrokeCap(Paint.Cap.ROUND);
        ArrayList arrayList = new ArrayList();
        int size = c2285481ERb.LIZJ.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(new C1ERD(this, this.a.LIZJ.get(i)));
        }
        this.c = Collections.unmodifiableList(arrayList);
        this.d = new SparseArray<>();
        List<C1ERI> list = this.a.LIZLLL;
        int size2 = list.size();
        for (int i2 = 0; i2 < size2; i2++) {
            this.d.put(list.get(i2).LIZ, new Matrix());
        }
        C1E7X c1e7x = this.e;
        c1e7x.getClass();
        c1e7x.g = 16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v7 */
    public final void LIZ(float f) {
        Shader shader;
        C2280421E7p c2280421E7p;
        boolean z = true;
        this.f4810m = true;
        C2285481ERb c2285481ERb = this.a;
        SparseArray<Matrix> sparseArray = this.d;
        int size = c2285481ERb.LIZLLL.size();
        int i = 0;
        while (true) {
            C1ERM c1erm = null;
            if (i >= size) {
                break;
            }
            C1ERI c1eri = c2285481ERb.LIZLLL.get(i);
            Matrix matrix = sparseArray.get(c1eri.LIZ);
            matrix.reset();
            KFAnimation kFAnimation = c1eri.LIZLLL;
            if (kFAnimation != null && kFAnimation.LIZJ != null) {
                if (kFAnimation != null) {
                    c1erm = (C1ERM) kFAnimation.LIZJ;
                }
                matrix.postTranslate(-c1erm.LJ, -c1erm.LJFF);
            }
            int size2 = c1eri.LIZJ.size();
            for (int i2 = 0; i2 < size2; i2++) {
                c1eri.LIZJ.get(i2).LIZJ.LIZ(f, matrix);
            }
            int i3 = c1eri.LIZIZ;
            if (i3 > 0) {
                matrix.postConcat(sparseArray.get(i3));
            }
            i++;
        }
        int size3 = this.c.size();
        int i4 = 0;
        while (i4 < size3) {
            C1ERD c1erd = this.c.get(i4);
            C1ERH c1erh = c1erd.LIZ;
            if (f >= c1erh.LIZLLL && f <= c1erh.LJ) {
                c1erd.LJFF = z;
                Matrix matrix2 = c1erd.LIZLLL;
                if (matrix2 != null) {
                    matrix2.reset();
                    if (c1erh.LJIIIZ != null) {
                        KFAnimation kFAnimation2 = c1erh.LJIIJ;
                        if (kFAnimation2 != null) {
                            C1ERM c1erm2 = (C1ERM) kFAnimation2.LIZJ;
                            matrix2.postTranslate(-c1erm2.LJ, -c1erm2.LJFF);
                        }
                        int size4 = c1erh.LJIIIZ.size();
                        for (int i5 = 0; i5 < size4; i5++) {
                            c1erh.LJIIIZ.get(i5).LIZJ.LIZ(f, matrix2);
                        }
                    }
                }
                Matrix matrix3 = c1erd.LJIIIIZZ.d.get(c1erd.LIZ.LJI);
                if (matrix3 != null && !matrix3.isIdentity()) {
                    c1erd.LIZLLL.postConcat(matrix3);
                }
                C1ERH c1erh2 = c1erd.LIZ;
                C1ERP c1erp = c1erh2.LJIILIIL;
                Map<String, C2280421E7p> map = c1erd.LJIIIIZZ.l;
                if ((map == null || (c2280421E7p = map.get(c1erh2.LJIIL)) == null || c2280421E7p.LIZ == null) && c1erp != null) {
                    C1ERG c1erg = c1erd.LIZIZ;
                    c1erg.LIZ.reset();
                    float[] fArr = c1erg.LIZIZ;
                    fArr[0] = 0.0f;
                    fArr[z ? 1 : 0] = 0.0f;
                    c1erp.LIZ(f, c1erd.LIZIZ);
                    c1erd.LIZIZ.LIZIZ(c1erd.LIZLLL);
                    C1ERH c1erh3 = c1erd.LIZ;
                    C1ERF c1erf = c1erd.LIZJ;
                    if (c1erf == null) {
                        c1erh3.getClass();
                    } else {
                        c1erf.LIZ = c1erh3.LIZJ;
                        KFAnimation kFAnimation3 = c1erh3.LJIIIIZZ;
                        if (kFAnimation3 != null) {
                            kFAnimation3.LIZJ.LIZ(f, c1erf);
                        }
                    }
                    C1ERF c1erf2 = c1erd.LIZJ;
                    c1erd.LIZLLL.getValues(c1erd.LJ);
                    c1erf2.LIZ *= (Math.abs(c1erd.LJ[0]) + Math.abs(c1erd.LJ[4])) / 2.0f;
                    C1ERH c1erh4 = c1erd.LIZ;
                    if (c1erh4.LJIIJJI != null && c1erd.LJI == null) {
                        C2285481ERb c2285481ERb2 = c1erd.LJIIIIZZ.a;
                        int i6 = c2285481ERb2.LIZ;
                        float f2 = c2285481ERb2.LIZIZ;
                        int iRound = Math.round((30.0f * f2) / i6);
                        c1erd.LJI = new LinearGradient[iRound + 1];
                        C1ERE c1ere = new C1ERE();
                        C1ERS c1ers = c1erh4.LJIIJJI.LIZ;
                        int i7 = 0;
                        ?? r13 = z;
                        while (i7 < iRound) {
                            float f3 = (i7 / iRound) * f2;
                            c1ers.LIZ.LIZ(f3, c1ere);
                            c1ers.LIZIZ.LIZ(f3, c1ere);
                            c1erd.LJI[i7] = new LinearGradient(0.0f, 0.0f, 0.0f, c1erd.LJIIIIZZ.a.LJ[r13], c1ere.LIZ, c1ere.LIZIZ, Shader.TileMode.CLAMP);
                            i7++;
                            r13 = 1;
                        }
                    }
                    Shader[] shaderArr = c1erd.LJI;
                    if (shaderArr == null) {
                        shader = null;
                    } else {
                        shader = shaderArr[(int) ((f / c1erd.LJIIIIZZ.a.LIZIZ) * (shaderArr.length - 1))];
                    }
                    c1erd.LJII = shader;
                }
            } else {
                c1erd.LJFF = false;
            }
            i4++;
            z = true;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        C2280421E7p c2280421E7p;
        boolean z;
        Rect bounds = getBounds();
        canvas.translate(bounds.left, bounds.top);
        int size = this.c.size();
        for (int i = 0; i < size; i++) {
            C1ERD c1erd = this.c.get(i);
            if (c1erd.LJFF) {
                Map<String, C2280421E7p> map = c1erd.LJIIIIZZ.l;
                if (map == null) {
                    c2280421E7p = null;
                } else {
                    c2280421E7p = map.get(c1erd.LIZ.LJIIL);
                }
                Matrix matrix = c1erd.LIZLLL;
                if (matrix == c1erd.LJIIIIZZ.f) {
                    matrix = null;
                }
                if (c2280421E7p != null && c2280421E7p.LIZ != null && matrix != null) {
                    canvas.save();
                    canvas.concat(this.g);
                    canvas.concat(matrix);
                    Matrix matrix2 = c2280421E7p.LIZIZ;
                    if (matrix2 != null && !matrix2.isIdentity()) {
                        z = true;
                        canvas.save();
                        canvas.concat(c2280421E7p.LIZIZ);
                    } else {
                        z = false;
                    }
                    c2280421E7p.LIZ.draw(canvas);
                    if (z) {
                        canvas.restore();
                    }
                    canvas.restore();
                } else {
                    C1ERG c1erg = c1erd.LIZIZ;
                    if (c1erg != null && !c1erg.LIZ.isEmpty()) {
                        this.b.setShader(null);
                        this.b.setStrokeCap(c1erd.LIZ.LJII);
                        if (c1erd.LIZ.LIZ != 0) {
                            this.b.setStyle(Paint.Style.FILL);
                            Shader shader = c1erd.LJII;
                            if (shader == null) {
                                this.b.setColor(c1erd.LIZ.LIZ);
                                c1erg.LIZIZ(this.g);
                                canvas.drawPath(c1erg.LIZ, this.b);
                                c1erg.LIZIZ(this.h);
                            } else {
                                this.b.setShader(shader);
                                canvas.concat(this.g);
                                canvas.drawPath(c1erg.LIZ, this.b);
                                canvas.concat(this.h);
                            }
                        }
                        if (c1erd.LIZ.LIZIZ != 0) {
                            C1ERF c1erf = c1erd.LIZJ;
                            float fAbs = 0.0f;
                            if (c1erf != null && Math.abs(c1erf.LIZ) > 0.0f) {
                                this.b.setColor(c1erd.LIZ.LIZIZ);
                                this.b.setStyle(Paint.Style.STROKE);
                                Paint paint = this.b;
                                C1ERF c1erf2 = c1erd.LIZJ;
                                if (c1erf2 != null) {
                                    fAbs = Math.abs(c1erf2.LIZ);
                                }
                                paint.setStrokeWidth(fAbs * this.i * this.j * this.k);
                                c1erg.LIZIZ(this.g);
                                canvas.drawPath(c1erg.LIZ, this.b);
                                c1erg.LIZIZ(this.h);
                            }
                        }
                    }
                }
            }
        }
        canvas.translate(-bounds.left, -bounds.top);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        float[] fArr = this.a.LJ;
        float fMin = Math.min((i3 - i) / fArr[0], (i4 - i2) / fArr[1]);
        this.i = fMin;
        if (this.j != 1.0f || this.k != 1.0f) {
            this.g.setScale(fMin, fMin);
            this.j = 1.0f;
            this.k = 1.0f;
            this.g.invert(this.h);
        }
        if (!this.f4810m) {
            LIZ(0.0f);
        }
    }
}
