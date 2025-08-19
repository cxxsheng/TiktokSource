package X;

import android.graphics.PointF;
import android.graphics.RectF;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SVd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C726540SVd {
    public static final RectF LIZ(PointF[] borders) {
        Intrinsics.checkNotNullParameter(borders, "borders");
        if (borders.length == 0) {
            return new RectF();
        }
        PointF pointF = borders[0];
        float f = pointF.x;
        float f2 = pointF.y;
        float f3 = f;
        float f4 = f2;
        for (PointF pointF2 : borders) {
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

    public static final PointF[] LIZIZ(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "rectF");
        return new PointF[]{new PointF(rectF.left, rectF.top), new PointF(rectF.right, rectF.top), new PointF(rectF.right, rectF.bottom), new PointF(rectF.left, rectF.bottom)};
    }
}
