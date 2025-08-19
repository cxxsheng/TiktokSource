package X;

import android.animation.TypeEvaluator;
import android.graphics.Point;

/* renamed from: X.18k7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21412018k7 implements TypeEvaluator<Point> {
    public final Point LIZ;

    public C21412018k7(Point point) {
        this.LIZ = point;
    }

    @Override // android.animation.TypeEvaluator
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final Point evaluate(float f, Point point, Point point2) {
        float f2 = 1.0f - f;
        float f3 = f2 * f2;
        float f4 = point.x * f3;
        float f5 = 2.0f * f * f2;
        Point point3 = this.LIZ;
        float f6 = f * f;
        return new Point((int) (f4 + (point3.x * f5) + (point2.x * f6)), (int) ((f3 * point.y) + (f5 * point3.y) + (f6 * point2.y)));
    }
}
