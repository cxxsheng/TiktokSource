package X;

import android.graphics.Paint;

/* renamed from: X.1CI7, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CI7 extends C1CI2 {
    public C1CI6 LIZLLL;
    public float LJ;
    public C1CI6 LJFF;
    public float LJI;
    public int LJII;
    public float LJIIIIZZ;
    public float LJIIIZ;
    public float LJIIJ;
    public float LJIIJJI;
    public Paint.Cap LJIIL;
    public Paint.Join LJIILIIL;
    public float LJIILJJIL;

    public float getFillAlpha() {
        return this.LJIIIIZZ;
    }

    public float getStrokeAlpha() {
        return this.LJI;
    }

    public float getStrokeWidth() {
        return this.LJ;
    }

    public float getTrimPathEnd() {
        return this.LJIIJ;
    }

    public float getTrimPathOffset() {
        return this.LJIIJJI;
    }

    public float getTrimPathStart() {
        return this.LJIIIZ;
    }

    public int getFillColor() {
        return this.LJFF.LIZJ;
    }

    public int getStrokeColor() {
        return this.LIZLLL.LIZJ;
    }

    public C1CI7() {
        this.LJI = 1.0f;
        this.LJIIIIZZ = 1.0f;
        this.LJIIJ = 1.0f;
        this.LJIIL = Paint.Cap.BUTT;
        this.LJIILIIL = Paint.Join.MITER;
        this.LJIILJJIL = 4.0f;
    }

    @Override // X.C1CI4
    public final boolean LIZ() {
        if (!this.LJFF.LIZIZ() && !this.LIZLLL.LIZIZ()) {
            return false;
        }
        return true;
    }

    public void setFillAlpha(float f) {
        this.LJIIIIZZ = f;
    }

    public void setStrokeAlpha(float f) {
        this.LJI = f;
    }

    public void setStrokeWidth(float f) {
        this.LJ = f;
    }

    public void setTrimPathEnd(float f) {
        this.LJIIJ = f;
    }

    public void setTrimPathOffset(float f) {
        this.LJIIJJI = f;
    }

    public void setTrimPathStart(float f) {
        this.LJIIIZ = f;
    }

    public void setFillColor(int i) {
        this.LJFF.LIZJ = i;
    }

    public void setStrokeColor(int i) {
        this.LIZLLL.LIZJ = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    @Override // X.C1CI4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(int[] r6) {
        /*
            r5 = this;
            X.1CI6 r2 = r5.LJFF
            boolean r0 = r2.LIZIZ()
            r4 = 1
            if (r0 == 0) goto L36
            android.content.res.ColorStateList r1 = r2.LIZIZ
            int r0 = r1.getDefaultColor()
            int r1 = r1.getColorForState(r6, r0)
            int r0 = r2.LIZJ
            if (r1 == r0) goto L36
            r2.LIZJ = r1
            r3 = 1
        L1a:
            X.1CI6 r2 = r5.LIZLLL
            boolean r0 = r2.LIZIZ()
            if (r0 == 0) goto L34
            android.content.res.ColorStateList r1 = r2.LIZIZ
            int r0 = r1.getDefaultColor()
            int r1 = r1.getColorForState(r6, r0)
            int r0 = r2.LIZJ
            if (r1 == r0) goto L34
            r2.LIZJ = r1
        L32:
            r4 = r4 | r3
            return r4
        L34:
            r4 = 0
            goto L32
        L36:
            r3 = 0
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1CI7.LIZIZ(int[]):boolean");
    }

    public C1CI7(C1CI7 c1ci7) {
        super(c1ci7);
        this.LJI = 1.0f;
        this.LJIIIIZZ = 1.0f;
        this.LJIIJ = 1.0f;
        this.LJIIL = Paint.Cap.BUTT;
        this.LJIILIIL = Paint.Join.MITER;
        this.LJIILJJIL = 4.0f;
        this.LIZLLL = c1ci7.LIZLLL;
        this.LJ = c1ci7.LJ;
        this.LJI = c1ci7.LJI;
        this.LJFF = c1ci7.LJFF;
        this.LJII = c1ci7.LJII;
        this.LJIIIIZZ = c1ci7.LJIIIIZZ;
        this.LJIIIZ = c1ci7.LJIIIZ;
        this.LJIIJ = c1ci7.LJIIJ;
        this.LJIIJJI = c1ci7.LJIIJJI;
        this.LJIIL = c1ci7.LJIIL;
        this.LJIILIIL = c1ci7.LJIILIIL;
        this.LJIILJJIL = c1ci7.LJIILJJIL;
    }
}
