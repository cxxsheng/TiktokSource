package X;

import android.app.Activity;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Smp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C735760Smp extends AbstractC735750Smo {
    public final int f;
    public final float g;
    public final float h;
    public final float i;
    public final float j;
    public final float k;
    public final float l;

    /* renamed from: m, reason: collision with root package name */
    public final float f2239m;
    public final float n;
    public final float o;
    public RectF p;
    public int q;
    public int r;
    public float s;

    public final void LJIJ() {
        LJIILIIL(48);
        LJIIL((int) (LJIIJ() / 2.0f));
        LJIIL(LJIIIIZZ() - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 3.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    public C735760Smp(Activity activity) {
        super(activity);
        this.f = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 75.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        Activity activity2 = this.a;
        Intrinsics.checkNotNullExpressionValue(activity2, "activity");
        this.g = UIUtils.dip2Px(activity2, 8.0f);
        Activity activity3 = this.a;
        Intrinsics.checkNotNullExpressionValue(activity3, "activity");
        this.h = UIUtils.dip2Px(activity3, 15.0f);
        Activity activity4 = this.a;
        Intrinsics.checkNotNullExpressionValue(activity4, "activity");
        this.i = UIUtils.dip2Px(activity4, 8.0f);
        Activity activity5 = this.a;
        Intrinsics.checkNotNullExpressionValue(activity5, "activity");
        this.j = UIUtils.dip2Px(activity5, 30.0f);
        Activity activity6 = this.a;
        Intrinsics.checkNotNullExpressionValue(activity6, "activity");
        this.k = UIUtils.dip2Px(activity6, 8.0f);
        Activity activity7 = this.a;
        Intrinsics.checkNotNullExpressionValue(activity7, "activity");
        this.l = UIUtils.dip2Px(activity7, 1.0f);
        Activity activity8 = this.a;
        Intrinsics.checkNotNullExpressionValue(activity8, "activity");
        this.f2239m = UIUtils.dip2Px(activity8, 12.0f);
        Activity activity9 = this.a;
        Intrinsics.checkNotNullExpressionValue(activity9, "activity");
        this.n = UIUtils.dip2Px(activity9, 42.0f);
        Activity activity10 = this.a;
        Intrinsics.checkNotNullExpressionValue(activity10, "activity");
        this.o = UIUtils.dip2Px(activity10, 48.0f);
        this.p = new RectF();
        new Rect();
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
