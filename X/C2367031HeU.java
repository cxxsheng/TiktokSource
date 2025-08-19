package X;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.Collections;
import java.util.List;

/* renamed from: X.1HeU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2367031HeU implements InterfaceC2367231Heo<PointF, PointF> {
    public final List<C2367131Hee<PointF>> LIZ;

    public C2367031HeU() {
        this.LIZ = Collections.singletonList(new C2367131Hee(new PointF(0.0f, 0.0f)));
    }

    @Override // X.InterfaceC2367231Heo
    public final AbstractC2367101Heb<PointF, PointF> LIZ() {
        if (this.LIZ.get(0).LIZLLL == null) {
            return new C2366841HeB(this.LIZ);
        }
        final List<C2367131Hee<PointF>> list = this.LIZ;
        return new AbstractC2367081HeZ<PointF>(list) { // from class: X.1HeV
            public final PointF LJI = new PointF();
            public final float[] LJII = new float[2];
            public C2367141Hef LJIIIIZZ;
            public PathMeasure LJIIIZ;

            @Override // X.AbstractC2367101Heb
            public final Object LJFF(C2367131Hee c2367131Hee, float f) {
                C2367141Hef c2367141Hef = (C2367141Hef) c2367131Hee;
                Path path = c2367141Hef.LJIIJ;
                if (path == null) {
                    return c2367131Hee.LIZIZ;
                }
                C2367701HfZ<A> c2367701HfZ = this.LJ;
                if (c2367701HfZ != 0) {
                    c2367141Hef.LJFF.floatValue();
                    T t2 = c2367141Hef.LIZIZ;
                    T t3 = c2367141Hef.LIZJ;
                    LIZLLL();
                    Object objLIZ = c2367701HfZ.LIZ(t2, t3);
                    if (objLIZ != null) {
                        return objLIZ;
                    }
                }
                if (this.LJIIIIZZ != c2367141Hef) {
                    this.LJIIIZ = new PathMeasure(path, false);
                    this.LJIIIIZZ = c2367141Hef;
                }
                PathMeasure pathMeasure = this.LJIIIZ;
                pathMeasure.getPosTan(f * pathMeasure.getLength(), this.LJII, null);
                PointF pointF = this.LJI;
                float[] fArr = this.LJII;
                pointF.set(fArr[0], fArr[1]);
                return this.LJI;
            }
        };
    }

    public C2367031HeU(List<C2367131Hee<PointF>> list) {
        this.LIZ = list;
    }
}
