package X;

import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;

/* renamed from: X.0SVp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C726660SVp {
    public static RectF LIZJ(PointF[] pointFArr) {
        PointF pointF = pointFArr[0];
        float f = pointF.x;
        float f2 = pointF.y;
        float f3 = f;
        float f4 = f2;
        for (PointF pointF2 : pointFArr) {
            float f5 = pointF2.x;
            if (f5 < f) {
                f = f5;
            }
            if (f5 > f3) {
                f3 = f5;
            }
            float f6 = pointF2.y;
            if (f6 < f2) {
                f2 = f6;
            }
            if (f6 > f4) {
                f4 = f6;
            }
        }
        return new RectF(f, f2, f3, f4);
    }

    public static boolean LIZ(Rect rect, PointF[] pointFArr) {
        boolean z = false;
        if (pointFArr == null || rect == null) {
            return false;
        }
        RectF rectFLIZJ = LIZJ(pointFArr);
        if (rectFLIZJ.right < rect.left) {
            z = true;
        }
        if (rectFLIZJ.left > rect.right) {
            z = true;
        }
        if (rectFLIZJ.bottom < rect.top) {
            z = true;
        }
        if (rectFLIZJ.top > rect.bottom) {
            return true;
        }
        return z;
    }

    public static boolean LIZIZ(Rect rect, PointF[] pointFArr) {
        if (pointFArr == null || rect == null) {
            return false;
        }
        RectF rectFLIZJ = LIZJ(pointFArr);
        if (rectFLIZJ.right < rect.left || rectFLIZJ.left > rect.right || rectFLIZJ.bottom < rect.top || rectFLIZJ.top > rect.bottom) {
            return false;
        }
        return true;
    }
}
