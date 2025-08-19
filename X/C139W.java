package X;

import android.graphics.PointF;
import android.graphics.RectF;
import java.util.LinkedList;

/* renamed from: X.139W, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C139W {
    public final RectF[] LIZ = {new RectF(), new RectF()};
    public final LinkedList<RectF>[] LIZIZ = {new LinkedList<>(), new LinkedList<>()};
    public int LIZJ;

    public static RectF LIZ(C139P c139p) {
        RectF rectF = new RectF();
        int i = c139p.LJIILLIIL;
        PointF pointF = new PointF();
        for (int i2 = 0; i2 < i; i2++) {
            c139p.LIZLLL(pointF, i2);
            float f = pointF.x;
            float f2 = pointF.y;
            float f3 = rectF.left;
            if (f3 == 0.0f || f < f3) {
                rectF.left = f;
            }
            float f4 = rectF.top;
            if (f4 == 0.0f || f2 < f4) {
                rectF.top = f2;
            }
            float f5 = rectF.right;
            if (f5 == 0.0f || f > f5) {
                rectF.right = f;
            }
            float f6 = rectF.bottom;
            if (f6 == 0.0f || f2 > f6) {
                rectF.bottom = f2;
            }
        }
        return rectF;
    }

    public static void LIZIZ(RectF rectF, RectF rectF2, RectF rectF3, RectF rectF4) {
        float f = rectF4.left;
        if (f > rectF3.left) {
            rectF3.left = f;
        }
        float f2 = rectF.left;
        if (f < f2) {
            rectF.left = f;
            f = f2;
        }
        if (f < rectF2.left) {
            rectF2.left = f;
        }
        float f3 = rectF4.top;
        if (f3 > rectF3.top) {
            rectF3.top = f3;
        }
        float f4 = rectF.top;
        if (f3 < f4) {
            rectF.top = f3;
            f3 = f4;
        }
        if (f3 < rectF2.top) {
            rectF2.top = f3;
        }
        float f5 = rectF4.right;
        if (f5 < rectF3.right) {
            rectF3.right = f5;
        }
        float f6 = rectF.right;
        if (f5 > f6) {
            rectF.right = f5;
            f5 = f6;
        }
        if (f5 > rectF2.right) {
            rectF2.right = f5;
        }
        float f7 = rectF4.bottom;
        if (f7 < rectF3.bottom) {
            rectF3.bottom = f7;
        }
        float f8 = rectF.bottom;
        if (f7 > f8) {
            rectF.bottom = f7;
            f7 = f8;
        }
        if (f7 > rectF2.bottom) {
            rectF2.bottom = f7;
        }
        float f9 = rectF3.top;
        float f10 = rectF3.bottom;
        if (f9 > f10) {
            rectF3.top = f10;
            rectF3.bottom = f9;
        }
        float f11 = rectF3.left;
        float f12 = rectF3.right;
        if (f11 > f12) {
            rectF3.left = f12;
            rectF3.right = f11;
        }
    }
}
