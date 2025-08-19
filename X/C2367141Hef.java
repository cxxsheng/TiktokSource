package X;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import com.bytedance.lottie.LottieComposition;

/* renamed from: X.1Hef, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2367141Hef extends C2367131Hee<PointF> {
    public final Path LJIIJ;

    /* JADX WARN: Illegal instructions before constructor call */
    public C2367141Hef(LottieComposition lottieComposition, C2367131Hee<PointF> c2367131Hee) {
        PointF pointF = c2367131Hee.LIZIZ;
        PointF pointF2 = c2367131Hee.LIZJ;
        super(lottieComposition, pointF, pointF2, c2367131Hee.LIZLLL, c2367131Hee.LJ, c2367131Hee.LJFF);
        if (pointF2 != null) {
            if (pointF != null) {
                PointF pointF3 = pointF2;
                if (pointF.equals(pointF3.x, pointF3.y)) {
                    return;
                }
            }
            PointF pointF4 = pointF;
            PointF pointF5 = pointF2;
            PointF pointF6 = c2367131Hee.LJIIIIZZ;
            PointF pointF7 = c2367131Hee.LJIIIZ;
            PathMeasure pathMeasure = C2367381Hf3.LIZ;
            Path path = new Path();
            path.moveTo(pointF4.x, pointF4.y);
            if (pointF6 != null && pointF7 != null && (pointF6.length() != 0.0f || pointF7.length() != 0.0f)) {
                float f = pointF6.x + pointF4.x;
                float f2 = pointF4.y + pointF6.y;
                float f3 = pointF5.x;
                float f4 = f3 + pointF7.x;
                float f5 = pointF5.y;
                path.cubicTo(f, f2, f4, f5 + pointF7.y, f3, f5);
            } else {
                path.lineTo(pointF5.x, pointF5.y);
            }
            this.LJIIJ = path;
        }
    }
}
