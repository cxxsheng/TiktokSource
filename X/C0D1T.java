package X;

import android.animation.TypeEvaluator;
import android.graphics.Point;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D1T, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D1T implements TypeEvaluator<Point> {
    public final Point LIZ;

    public C0D1T(Point controlPoint) {
        Intrinsics.checkNotNullParameter(controlPoint, "controlPoint");
        this.LIZ = controlPoint;
    }

    @Override // android.animation.TypeEvaluator
    public final Point evaluate(float f, Point point, Point point2) {
        Point point3 = point2;
        if (point != null && point3 != null) {
            float f2 = 1 - f;
            float f3 = f2 * f2;
            float f4 = r7.x * f3;
            float f5 = 2 * f * f2;
            Point point4 = this.LIZ;
            float f6 = f * f;
            return new Point((int) (f4 + (point4.x * f5) + (point3.x * f6)), (int) ((f3 * r7.y) + (f5 * point4.y) + (f6 * point3.y)));
        }
        return new Point(0, 0);
    }
}
