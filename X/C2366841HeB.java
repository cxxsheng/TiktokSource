package X;

import android.graphics.PointF;
import java.util.List;

/* renamed from: X.1HeB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2366841HeB extends AbstractC2367081HeZ<PointF> {
    public final PointF LJI;

    public C2366841HeB(List<C2367131Hee<PointF>> list) {
        super(list);
        this.LJI = new PointF();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC2367101Heb
    public final Object LJFF(C2367131Hee c2367131Hee, float f) {
        T t2;
        T t3 = c2367131Hee.LIZIZ;
        if (t3 != 0 && (t2 = c2367131Hee.LIZJ) != 0) {
            PointF pointF = (PointF) t3;
            PointF pointF2 = (PointF) t2;
            C2367701HfZ<A> c2367701HfZ = this.LJ;
            if (c2367701HfZ != 0) {
                c2367131Hee.LJFF.floatValue();
                LIZLLL();
                Object objLIZ = c2367701HfZ.LIZ(pointF, pointF2);
                if (objLIZ != null) {
                    return objLIZ;
                }
            }
            PointF pointF3 = this.LJI;
            float f2 = pointF.x;
            float f3 = f2 + ((pointF2.x - f2) * f);
            float f4 = pointF.y;
            pointF3.set(f3, f4 + (f * (pointF2.y - f4)));
            return this.LJI;
        }
        throw new IllegalStateException("Missing values for keyframe.");
    }
}
