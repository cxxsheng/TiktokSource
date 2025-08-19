package X;

import android.animation.TypeEvaluator;
import android.graphics.PointF;

/* renamed from: X.0D1U, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D1U implements TypeEvaluator<PointF> {
    @Override // android.animation.TypeEvaluator
    public final PointF evaluate(float f, PointF pointF, PointF pointF2) {
        PointF pointF3 = pointF;
        PointF pointF4 = pointF2;
        if (pointF3 != null && pointF4 != null) {
            float f2 = pointF3.x;
            float f3 = f2 + ((pointF4.x - f2) * f);
            float f4 = pointF3.y;
            return new PointF(f3, f4 + ((pointF4.y - f4) * f));
        }
        return new PointF(0.0f, 0.0f);
    }
}
