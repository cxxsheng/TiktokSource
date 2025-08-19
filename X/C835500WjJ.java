package X;

import android.animation.TypeEvaluator;
import android.graphics.Point;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WjJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C835500WjJ implements TypeEvaluator<Point> {
    public final Point LIZ;

    public C835500WjJ(Point controllPoint) {
        Intrinsics.checkNotNullParameter(controllPoint, "controllPoint");
        this.LIZ = controllPoint;
    }

    @Override // android.animation.TypeEvaluator
    public final Point evaluate(float f, Point point, Point point2) {
        int i;
        int i2;
        int i3;
        Point point3 = point;
        Point point4 = point2;
        float f2 = 1 - f;
        float f3 = f2 * f2;
        int i4 = 0;
        if (point3 != null) {
            i = point3.x;
        } else {
            i = 0;
        }
        float f4 = 2 * f * f2;
        Point point5 = this.LIZ;
        float f5 = (i * f3) + (point5.x * f4);
        float f6 = f * f;
        if (point4 != null) {
            i2 = point4.x;
        } else {
            i2 = 0;
        }
        int i5 = (int) (f5 + (i2 * f6));
        if (point3 != null) {
            i3 = point3.y;
        } else {
            i3 = 0;
        }
        float f7 = (f3 * i3) + (f4 * point5.y);
        if (point4 != null) {
            i4 = point4.y;
        }
        return new Point(i5, (int) (f7 + (f6 * i4)));
    }
}
