package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Smq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C735770Smq extends AbstractC735750Smo {
    public boolean f;
    public final float g;
    public final float h;
    public final float i;
    public final float j;
    public final float k;
    public final float l;

    /* renamed from: m, reason: collision with root package name */
    public final float f2240m;
    public final float n;
    public final float o;
    public final float p;
    public RectF q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public float f2241t;

    public final void LJIJI() {
        LJIILIIL(48);
        LJIIL((int) (LJIIJ() / 2.0f));
        int iLJIIIIZZ = LJIIIIZZ();
        Context context = getContentView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LJIIL(iLJIIIIZZ - ((int) UIUtils.dip2Px(context, 3.5f)));
    }

    public final float LJIJ() {
        double dAbs;
        float f = this.f2241t;
        while (f < 0.0f) {
            f += 360;
        }
        while (f > 360.0f) {
            f -= 360;
        }
        double dSin = this.j * Math.sin(Math.toRadians(f));
        if (f <= 90.0f) {
            dAbs = Math.abs(dSin);
        } else if (f > 180.0f && f <= 270.0f) {
            dAbs = Math.abs(dSin);
        } else {
            double dAbs2 = Math.abs(dSin);
            dAbs = -dAbs2;
        }
        return (float) dAbs;
    }

    public C735770Smq(Activity activity) {
        super(activity);
        Activity activity2 = this.a;
        Intrinsics.checkNotNullExpressionValue(activity2, "activity");
        this.g = UIUtils.dip2Px(activity2, 37.0f);
        Activity activity3 = this.a;
        Intrinsics.checkNotNullExpressionValue(activity3, "activity");
        this.h = UIUtils.dip2Px(activity3, 25.0f);
        Activity activity4 = this.a;
        Intrinsics.checkNotNullExpressionValue(activity4, "activity");
        this.i = UIUtils.dip2Px(activity4, 7.0f);
        Activity activity5 = this.a;
        Intrinsics.checkNotNullExpressionValue(activity5, "activity");
        this.j = UIUtils.dip2Px(activity5, 8.0f);
        Activity activity6 = this.a;
        Intrinsics.checkNotNullExpressionValue(activity6, "activity");
        this.k = UIUtils.dip2Px(activity6, 30.0f);
        Activity activity7 = this.a;
        Intrinsics.checkNotNullExpressionValue(activity7, "activity");
        this.l = UIUtils.dip2Px(activity7, 8.0f);
        Activity activity8 = this.a;
        Intrinsics.checkNotNullExpressionValue(activity8, "activity");
        this.f2240m = UIUtils.dip2Px(activity8, 1.0f);
        Activity activity9 = this.a;
        Intrinsics.checkNotNullExpressionValue(activity9, "activity");
        this.n = UIUtils.dip2Px(activity9, 12.0f);
        Activity activity10 = this.a;
        Intrinsics.checkNotNullExpressionValue(activity10, "activity");
        this.o = UIUtils.dip2Px(activity10, 42.0f);
        Activity activity11 = this.a;
        Intrinsics.checkNotNullExpressionValue(activity11, "activity");
        this.p = UIUtils.dip2Px(activity11, 48.0f);
        this.q = new RectF();
    }

    public final float[] LJIILJJIL(float f, RectF rectF) {
        float f2 = rectF.left;
        float f3 = rectF.top;
        float f4 = rectF.right;
        float f5 = rectF.bottom;
        float[] fArr = {f2, f3, f4, f3, f2, f5, f4, f5};
        Matrix matrix = new Matrix();
        float f6 = fArr[2];
        float f7 = fArr[0];
        float f8 = ((f6 - f7) / 2.0f) + f7;
        float f9 = fArr[5];
        float f10 = fArr[3];
        matrix.postRotate(f, f8, ((f9 - f10) / 2.0f) + f10);
        matrix.mapPoints(fArr);
        return fArr;
    }

    public final PointF LJIIZILJ(float f, RectF rectF, boolean z) {
        PointF pointF = new PointF();
        float[] fArrLJIILJJIL = LJIILJJIL(f, rectF);
        float f2 = fArrLJIILJJIL[1];
        float f3 = fArrLJIILJJIL[3];
        float f4 = f2 + f3;
        float f5 = fArrLJIILJJIL[5];
        float f6 = fArrLJIILJJIL[7];
        if (f4 < f5 + f6 && !z) {
            pointF.set((fArrLJIILJJIL[0] + fArrLJIILJJIL[2]) / 2.0f, (f2 + f3) / 2.0f);
            return pointF;
        }
        pointF.set((fArrLJIILJJIL[4] + fArrLJIILJJIL[6]) / 2.0f, (f5 + f6) / 2.0f);
        return pointF;
    }

    public final float LJIILL(RectF rectF, float f, boolean z, float f2) {
        float f3;
        float[] fArrLJIILJJIL = LJIILJJIL(f, rectF);
        float f4 = fArrLJIILJJIL[1];
        float f5 = fArrLJIILJJIL[3];
        float f6 = f4 + f5;
        float f7 = fArrLJIILJJIL[5];
        float f8 = fArrLJIILJJIL[7];
        if (f6 < f7 + f8 && !z) {
            f3 = (f5 - f4) / (fArrLJIILJJIL[2] - fArrLJIILJJIL[0]);
        } else {
            f3 = (f8 - f7) / (fArrLJIILJJIL[6] - fArrLJIILJJIL[4]);
        }
        if (f3 == 0.0f) {
            return 0.0f;
        }
        return f2 / f3;
    }

    public final float LJIILLIIL(RectF rectF, float f, boolean z, float f2) {
        float f3;
        float[] fArrLJIILJJIL = LJIILJJIL(f, rectF);
        float f4 = fArrLJIILJJIL[1];
        float f5 = fArrLJIILJJIL[3];
        float f6 = f4 + f5;
        float f7 = fArrLJIILJJIL[5];
        float f8 = fArrLJIILJJIL[7];
        if (f6 < f7 + f8 && !z) {
            f3 = (f5 - f4) / (fArrLJIILJJIL[2] - fArrLJIILJJIL[0]);
        } else {
            f3 = (f8 - f7) / (fArrLJIILJJIL[6] - fArrLJIILJJIL[4]);
        }
        float fAbs = (Math.abs(fArrLJIILJJIL[2] - fArrLJIILJJIL[0]) * f3) / 2.0f;
        float f9 = f3 * f2;
        if (Math.abs(fAbs) < Math.abs(f9)) {
            if ((f9 < 0.0f && fAbs > 0.0f) || (f9 > 0.0f && fAbs < 0.0f)) {
                return -fAbs;
            }
            return fAbs;
        }
        return f9;
    }
}
