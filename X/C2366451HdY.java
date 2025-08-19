package X;

import android.graphics.Matrix;
import android.graphics.PointF;

/* renamed from: X.1HdY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2366451HdY {
    public final Matrix LIZ = new Matrix();
    public final AbstractC2367081HeZ LIZIZ;
    public final AbstractC2367101Heb<?, PointF> LIZJ;
    public final C2366801He7 LIZLLL;
    public final C2366831HeA LJ;
    public final C2366821He9 LJFF;
    public final C2366831HeA LJI;
    public final C2366831HeA LJII;

    /* JADX WARN: Multi-variable type inference failed */
    public final Matrix LIZLLL() {
        this.LIZ.reset();
        PointF pointFLJ = this.LIZJ.LJ();
        float f = pointFLJ.x;
        if (f != 0.0f || pointFLJ.y != 0.0f) {
            this.LIZ.preTranslate(f, pointFLJ.y);
        }
        float fFloatValue = this.LJ.LJ().floatValue();
        if (fFloatValue != 0.0f) {
            this.LIZ.preRotate(fFloatValue);
        }
        C2366471Hda c2366471HdaLJ = LJ();
        float f2 = c2366471HdaLJ.LIZ;
        if (f2 != 1.0f || c2366471HdaLJ.LIZIZ != 1.0f) {
            this.LIZ.preScale(f2, c2366471HdaLJ.LIZIZ);
        }
        Object[] objArr = C2366491Hdc.LIZIZ.LIZ;
        if (objArr[0] == null) {
            objArr[0] = c2366471HdaLJ;
        } else if (objArr[1] == null) {
            objArr[1] = c2366471HdaLJ;
        } else if (objArr[2] == null) {
            objArr[2] = c2366471HdaLJ;
        }
        PointF pointF = (PointF) this.LIZIZ.LJ();
        float f3 = pointF.x;
        if (f3 != 0.0f || pointF.y != 0.0f) {
            this.LIZ.preTranslate(-f3, -pointF.y);
        }
        return this.LIZ;
    }

    public final void LIZ(AbstractC2366631Hdq abstractC2366631Hdq) {
        abstractC2366631Hdq.LIZJ(this.LIZIZ);
        abstractC2366631Hdq.LIZJ(this.LIZJ);
        abstractC2366631Hdq.LIZJ(this.LIZLLL);
        abstractC2366631Hdq.LIZJ(this.LJ);
        abstractC2366631Hdq.LIZJ(this.LJFF);
        C2366831HeA c2366831HeA = this.LJI;
        if (c2366831HeA != null) {
            abstractC2366631Hdq.LIZJ(c2366831HeA);
        }
        C2366831HeA c2366831HeA2 = this.LJII;
        if (c2366831HeA2 != null) {
            abstractC2366631Hdq.LIZJ(c2366831HeA2);
        }
    }

    public final void LIZIZ(InterfaceC2366281HdH interfaceC2366281HdH) {
        this.LIZIZ.LIZ(interfaceC2366281HdH);
        this.LIZJ.LIZ(interfaceC2366281HdH);
        LIZ(interfaceC2366281HdH);
        this.LJ.LIZ(interfaceC2366281HdH);
        LIZ(interfaceC2366281HdH);
        C2366831HeA c2366831HeA = this.LJI;
        if (c2366831HeA != null) {
            c2366831HeA.LIZ(interfaceC2366281HdH);
        }
        C2366831HeA c2366831HeA2 = this.LJII;
        if (c2366831HeA2 != null) {
            c2366831HeA2.LIZ(interfaceC2366281HdH);
        }
    }

    public C2366451HdY(C2366461HdZ c2366461HdZ) {
        this.LIZIZ = (AbstractC2367081HeZ) c2366461HdZ.LIZ.LIZ();
        this.LIZJ = c2366461HdZ.LIZIZ.LIZ();
        this.LIZLLL = (C2366801He7) c2366461HdZ.LIZJ.LIZ();
        this.LJ = (C2366831HeA) c2366461HdZ.LIZLLL.LIZ();
        this.LJFF = (C2366821He9) c2366461HdZ.LJ.LIZ();
        C2366781He5 c2366781He5 = c2366461HdZ.LJFF;
        if (c2366781He5 != null) {
            this.LJI = (C2366831HeA) c2366781He5.LIZ();
        } else {
            this.LJI = null;
        }
        C2366781He5 c2366781He52 = c2366461HdZ.LJI;
        if (c2366781He52 != null) {
            this.LJII = (C2366831HeA) c2366781He52.LIZ();
        } else {
            this.LJII = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Matrix LJ(float f) {
        PointF pointFLJ = this.LIZJ.LJ();
        PointF pointF = (PointF) this.LIZIZ.LJ();
        C2366471Hda c2366471HdaLJ = LJ();
        float fFloatValue = this.LJ.LJ().floatValue();
        this.LIZ.reset();
        this.LIZ.preTranslate(pointFLJ.x * f, pointFLJ.y * f);
        double d = f;
        this.LIZ.preScale((float) Math.pow(c2366471HdaLJ.LIZ, d), (float) Math.pow(c2366471HdaLJ.LIZIZ, d));
        this.LIZ.preRotate(fFloatValue * f, pointF.x, pointF.y);
        return this.LIZ;
    }

    public final <T> boolean LIZJ(T t2, C2367701HfZ<T> c2367701HfZ) {
        C2366831HeA c2366831HeA;
        C2366831HeA c2366831HeA2;
        if (t2 == InterfaceC2366421HdV.LJ) {
            this.LIZIZ.LJIIIIZZ(c2367701HfZ);
            return true;
        }
        if (t2 == InterfaceC2366421HdV.LJFF) {
            this.LIZJ.LJIIIIZZ(c2367701HfZ);
            return true;
        }
        if (t2 == InterfaceC2366421HdV.LJIIIIZZ) {
            LJIIIIZZ(c2367701HfZ);
            return true;
        }
        if (t2 == InterfaceC2366421HdV.LJIIIZ) {
            this.LJ.LJIIIIZZ(c2367701HfZ);
            return true;
        }
        if (t2 == InterfaceC2366421HdV.LIZJ) {
            LJIIIIZZ(c2367701HfZ);
            return true;
        }
        if (t2 == InterfaceC2366421HdV.LJIJJ && (c2366831HeA2 = this.LJI) != null) {
            c2366831HeA2.LJIIIIZZ(c2367701HfZ);
            return true;
        }
        if (t2 == InterfaceC2366421HdV.LJIJJLI && (c2366831HeA = this.LJII) != null) {
            c2366831HeA.LJIIIIZZ(c2367701HfZ);
            return true;
        }
        return false;
    }
}
