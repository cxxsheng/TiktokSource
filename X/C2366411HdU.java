package X;

import android.graphics.Matrix;
import android.graphics.PointF;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.value.LottieValueCallback;

/* renamed from: X.1HdU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2366411HdU {
    public final Matrix LIZ = new Matrix();
    public final AbstractC2367091Hea LIZIZ;
    public final AbstractC2367111Hec<?, PointF> LIZJ;
    public final C2366951HeM LIZLLL;
    public final C2366971HeO LJ;
    public final C2366961HeN LJFF;
    public final C2366971HeO LJI;
    public final C2366971HeO LJII;

    /* JADX WARN: Multi-variable type inference failed */
    public final Matrix LIZLLL() {
        this.LIZ.reset();
        PointF pointFLJI = this.LIZJ.LJI();
        float f = pointFLJI.x;
        if (f != 0.0f || pointFLJI.y != 0.0f) {
            this.LIZ.preTranslate(f, pointFLJI.y);
        }
        float fFloatValue = this.LJ.LJI().floatValue();
        if (fFloatValue != 0.0f) {
            this.LIZ.preRotate(fFloatValue);
        }
        C2366481Hdb c2366481HdbLJI = LJI();
        float f2 = c2366481HdbLJI.LIZ;
        if (f2 != 1.0f || c2366481HdbLJI.LIZIZ != 1.0f) {
            this.LIZ.preScale(f2, c2366481HdbLJI.LIZIZ);
        }
        PointF pointF = (PointF) this.LIZIZ.LJI();
        float f3 = pointF.x;
        if (f3 != 0.0f || pointF.y != 0.0f) {
            this.LIZ.preTranslate(-f3, -pointF.y);
        }
        return this.LIZ;
    }

    public final void LIZ(AbstractC2366621Hdp abstractC2366621Hdp) {
        abstractC2366621Hdp.LIZ(this.LIZIZ);
        abstractC2366621Hdp.LIZ(this.LIZJ);
        abstractC2366621Hdp.LIZ(this.LIZLLL);
        abstractC2366621Hdp.LIZ(this.LJ);
        abstractC2366621Hdp.LIZ(this.LJFF);
        C2366971HeO c2366971HeO = this.LJI;
        if (c2366971HeO != null) {
            abstractC2366621Hdp.LIZ(c2366971HeO);
        }
        C2366971HeO c2366971HeO2 = this.LJII;
        if (c2366971HeO2 != null) {
            abstractC2366621Hdp.LIZ(c2366971HeO2);
        }
    }

    public final void LIZIZ(C1HXM c1hxm) {
        this.LIZIZ.LIZ(c1hxm);
        this.LIZJ.LIZ(c1hxm);
        LIZ(c1hxm);
        this.LJ.LIZ(c1hxm);
        LIZ(c1hxm);
        C2366971HeO c2366971HeO = this.LJI;
        if (c2366971HeO != null) {
            c2366971HeO.LIZ(c1hxm);
        }
        C2366971HeO c2366971HeO2 = this.LJII;
        if (c2366971HeO2 != null) {
            c2366971HeO2.LIZ(c1hxm);
        }
    }

    public C2366411HdU(C2366021Hcr c2366021Hcr) {
        this.LIZIZ = (AbstractC2367091Hea) c2366021Hcr.LIZ.LIZ();
        this.LIZJ = c2366021Hcr.LIZIZ.LIZ();
        this.LIZLLL = (C2366951HeM) c2366021Hcr.LIZJ.LIZ();
        this.LJ = (C2366971HeO) c2366021Hcr.LIZLLL.LIZ();
        this.LJFF = (C2366961HeN) c2366021Hcr.LJ.LIZ();
        C2366901HeH c2366901HeH = c2366021Hcr.LJFF;
        if (c2366901HeH != null) {
            this.LJI = (C2366971HeO) c2366901HeH.LIZ();
        } else {
            this.LJI = null;
        }
        C2366901HeH c2366901HeH2 = c2366021Hcr.LJI;
        if (c2366901HeH2 != null) {
            this.LJII = (C2366971HeO) c2366901HeH2.LIZ();
        } else {
            this.LJII = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Matrix LJ(float f) {
        PointF pointFLJI = this.LIZJ.LJI();
        PointF pointF = (PointF) this.LIZIZ.LJI();
        C2366481Hdb c2366481HdbLJI = LJI();
        float fFloatValue = this.LJ.LJI().floatValue();
        this.LIZ.reset();
        this.LIZ.preTranslate(pointFLJI.x * f, pointFLJI.y * f);
        double d = f;
        this.LIZ.preScale((float) Math.pow(c2366481HdbLJI.LIZ, d), (float) Math.pow(c2366481HdbLJI.LIZIZ, d));
        this.LIZ.preRotate(fFloatValue * f, pointF.x, pointF.y);
        return this.LIZ;
    }

    public final <T> boolean LIZJ(T t2, LottieValueCallback<T> lottieValueCallback) {
        C2366971HeO c2366971HeO;
        C2366971HeO c2366971HeO2;
        if (t2 == LottieProperty.LJ) {
            this.LIZIZ.LJIIJ(lottieValueCallback);
            return true;
        }
        if (t2 == LottieProperty.LJFF) {
            this.LIZJ.LJIIJ(lottieValueCallback);
            return true;
        }
        if (t2 == LottieProperty.LJIIIIZZ) {
            LJIIJ(lottieValueCallback);
            return true;
        }
        if (t2 == LottieProperty.LJIIIZ) {
            this.LJ.LJIIJ(lottieValueCallback);
            return true;
        }
        if (t2 == LottieProperty.LIZJ) {
            LJIIJ(lottieValueCallback);
            return true;
        }
        if (t2 == LottieProperty.LJIJJ && (c2366971HeO2 = this.LJI) != null) {
            c2366971HeO2.LJIIJ(lottieValueCallback);
            return true;
        }
        if (t2 == LottieProperty.LJIJJLI && (c2366971HeO = this.LJII) != null) {
            c2366971HeO.LJIIJ(lottieValueCallback);
            return true;
        }
        return false;
    }
}
