package X;

import android.graphics.Path;
import android.graphics.PointF;

/* renamed from: X.1Elu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2295191Elu {
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final PointF LJ;
    public final Path LJFF;
    public final float LJI;
    public boolean LJII;

    public C2295191Elu(float f, float f2, float f3, float f4, int i) {
        PointF pointF = new PointF();
        this.LJ = pointF;
        this.LJFF = new Path();
        this.LIZJ = f;
        float f5 = (float) ((i / 180.0f) * 3.141592653589793d);
        this.LIZLLL = f5;
        float f6 = f2 / 2.0f;
        pointF.y = f6;
        pointF.x = f6;
        this.LJI = f4;
        C2295161Elr.LIZIZ(pointF, f6, f6, f5, f3 - f);
        this.LIZ = pointF.x;
        this.LIZIZ = pointF.y;
    }
}
