package X;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.LottieComposition;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.1Heg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2367151Heg extends C2367121Hed<PointF> {
    public Path LJIILJJIL;
    public final C2367121Hed<PointF> LJIILL;

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL() {
        boolean z;
        T t2;
        T t3 = this.LIZJ;
        if (t3 != 0 && (t2 = this.LIZIZ) != 0 && ((PointF) t2).equals(((PointF) t3).x, ((PointF) t3).y)) {
            z = true;
        } else {
            z = false;
        }
        T t4 = this.LIZJ;
        if (t4 != 0 && !z) {
            PointF pointF = (PointF) this.LIZIZ;
            PointF pointF2 = (PointF) t4;
            C2367121Hed<PointF> c2367121Hed = this.LJIILL;
            PointF pointF3 = c2367121Hed.LJIIL;
            PointF pointF4 = c2367121Hed.LJIILIIL;
            TransmitHandler transmitHandler = C2367371Hf2.LIZ;
            Path path = new Path();
            path.moveTo(pointF.x, pointF.y);
            if (pointF3 != null && pointF4 != null && (pointF3.length() != 0.0f || pointF4.length() != 0.0f)) {
                float f = pointF3.x + pointF.x;
                float f2 = pointF.y + pointF3.y;
                float f3 = pointF2.x;
                float f4 = f3 + pointF4.x;
                float f5 = pointF2.y;
                path.cubicTo(f, f2, f4, f5 + pointF4.y, f3, f5);
            } else {
                path.lineTo(pointF2.x, pointF2.y);
            }
            this.LJIILJJIL = path;
        }
    }

    public C2367151Heg(LottieComposition lottieComposition, C2367121Hed<PointF> c2367121Hed) {
        super(lottieComposition, c2367121Hed.LIZIZ, c2367121Hed.LIZJ, c2367121Hed.LIZLLL, c2367121Hed.LJ, c2367121Hed.LJFF);
        this.LJIILL = c2367121Hed;
        LIZLLL();
    }
}
