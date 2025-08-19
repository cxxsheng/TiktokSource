package X;

import android.app.Activity;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FXG, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FXG extends C1FXF {
    public boolean f;
    public final float g;
    public final float h;
    public final float i;
    public final float j;
    public final float k;
    public final float l;

    /* renamed from: m, reason: collision with root package name */
    public final float f4878m;
    public final float n;
    public final float o;
    public final float p;
    public RectF q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public float f4879t;

    public final float LJIIL() {
        double dAbs;
        float f = this.f4879t;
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

    /* JADX WARN: Removed duplicated region for block: B:15:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL() {
        /*
            r5 = this;
            X.1FXD r1 = r5.c
            r4 = 48
            r1.g = r4
            X.1FXA r0 = r1.a
            X.1FX8 r0 = r0.LIZIZ()
            com.ss.android.ugc.aweme.editSticker.bubble.FixBubbleLayout r3 = r0.LIZJ()
            if (r3 == 0) goto L24
            int r2 = r1.g
            r1 = 3
            if (r2 == r1) goto L4d
            r0 = 5
            if (r2 == r0) goto L4b
            if (r2 == r4) goto L21
            r0 = 80
            if (r2 != r0) goto L4b
            r1 = 0
        L21:
            r3.setBubbleOrientation(r1)
        L24:
            int r0 = r5.LJII()
            float r1 = (float) r0
            r0 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r0
            int r2 = (int) r1
            X.1FXD r0 = r5.c
            r0.h = r2
            android.view.View r0 = r5.getContentView()
            android.content.Context r1 = r0.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r0 = 1080033280(0x40600000, float:3.5)
            float r0 = X.C693020R0f.LIZ(r1, r0)
            int r0 = (int) r0
            int r2 = r2 - r0
            X.1FXD r0 = r5.c
            r0.h = r2
            return
        L4b:
            r1 = 1
            goto L21
        L4d:
            r1 = 2
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1FXG.LJIILIIL():void");
    }

    public C1FXG(Activity activity) {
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
        this.f4878m = UIUtils.dip2Px(activity8, 1.0f);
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

    public static float[] LJIIIIZZ(float f, RectF rectF) {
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

    public static PointF LJIIJJI(float f, RectF rectF, boolean z) {
        PointF pointF = new PointF();
        float[] fArrLJIIIIZZ = LJIIIIZZ(f, rectF);
        float f2 = fArrLJIIIIZZ[1] + fArrLJIIIIZZ[3];
        float f3 = fArrLJIIIIZZ[5] + fArrLJIIIIZZ[7];
        if (f2 < f3 && !z) {
            pointF.set((fArrLJIIIIZZ[0] + fArrLJIIIIZZ[2]) / 2.0f, f2 / 2.0f);
            return pointF;
        }
        pointF.set((fArrLJIIIIZZ[4] + fArrLJIIIIZZ[6]) / 2.0f, f3 / 2.0f);
        return pointF;
    }

    public static float LJIIIZ(RectF rectF, float f, boolean z, float f2) {
        float f3;
        float[] fArrLJIIIIZZ = LJIIIIZZ(f, rectF);
        float f4 = fArrLJIIIIZZ[1];
        float f5 = fArrLJIIIIZZ[3];
        float f6 = f4 + f5;
        float f7 = fArrLJIIIIZZ[5];
        float f8 = fArrLJIIIIZZ[7];
        if (f6 < f7 + f8 && !z) {
            f3 = (f5 - f4) / (fArrLJIIIIZZ[2] - fArrLJIIIIZZ[0]);
        } else {
            f3 = (f8 - f7) / (fArrLJIIIIZZ[6] - fArrLJIIIIZZ[4]);
        }
        if (f3 == 0.0f) {
            return 0.0f;
        }
        return f2 / f3;
    }

    public static float LJIIJ(RectF rectF, float f, boolean z, float f2) {
        float f3;
        float[] fArrLJIIIIZZ = LJIIIIZZ(f, rectF);
        float f4 = fArrLJIIIIZZ[1];
        float f5 = fArrLJIIIIZZ[3];
        float f6 = f4 + f5;
        float f7 = fArrLJIIIIZZ[5];
        float f8 = fArrLJIIIIZZ[7];
        if (f6 < f7 + f8 && !z) {
            f3 = (f5 - f4) / (fArrLJIIIIZZ[2] - fArrLJIIIIZZ[0]);
        } else {
            f3 = (f8 - f7) / (fArrLJIIIIZZ[6] - fArrLJIIIIZZ[4]);
        }
        float fAbs = (Math.abs(fArrLJIIIIZZ[2] - fArrLJIIIIZZ[0]) * f3) / 2.0f;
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
