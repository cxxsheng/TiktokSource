package X;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.Collections;
import java.util.List;

/* renamed from: X.1HeT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2367021HeT implements InterfaceC2367221Hen<PointF, PointF> {
    public final List<C2367121Hed<PointF>> LIZ;

    public C2367021HeT() {
        this.LIZ = Collections.singletonList(new C2367121Hed(new PointF(0.0f, 0.0f)));
    }

    @Override // X.InterfaceC2367221Hen
    public final AbstractC2367111Hec<PointF, PointF> LIZ() {
        if (this.LIZ.get(0).LIZLLL == null) {
            return new C2366981HeP(this.LIZ);
        }
        final List<C2367121Hed<PointF>> list = this.LIZ;
        return new AbstractC2367091Hea<PointF>(list) { // from class: X.1HeW
            public final PointF LJIIJ = new PointF();
            public final float[] LJIIJJI = new float[2];
            public C2367151Heg LJIIL;
            public PathMeasure LJIILIIL;

            {
                if (C2368421Hgj.LIZJ.LIZ) {
                    this.LJIILIIL = new PathMeasure();
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC2367111Hec
            public final Object LJII(C2367121Hed c2367121Hed, float f) {
                PathMeasure pathMeasure;
                C2367151Heg c2367151Heg = (C2367151Heg) c2367121Hed;
                Path path = c2367151Heg.LJIILJJIL;
                if (path == null) {
                    return c2367121Hed.LIZIZ;
                }
                LottieValueCallback<A> lottieValueCallback = this.LJFF;
                if (lottieValueCallback != 0) {
                    return lottieValueCallback.getValueInternal(c2367151Heg.LJ, c2367151Heg.LJFF.floatValue(), c2367151Heg.LIZIZ, c2367151Heg.LIZJ, LJ(), f, this.LJ);
                }
                if (this.LJIIL != c2367151Heg) {
                    if (C2368421Hgj.LIZJ.LIZ && (pathMeasure = this.LJIILIIL) != null) {
                        pathMeasure.setPath(path, false);
                    } else {
                        this.LJIILIIL = new PathMeasure(path, false);
                    }
                    this.LJIIL = c2367151Heg;
                }
                PathMeasure pathMeasure2 = this.LJIILIIL;
                pathMeasure2.getPosTan(f * pathMeasure2.getLength(), this.LJIIJJI, null);
                PointF pointF = this.LJIIJ;
                float[] fArr = this.LJIIJJI;
                pointF.set(fArr[0], fArr[1]);
                return this.LJIIJ;
            }
        };
    }

    public C2367021HeT(List<C2367121Hed<PointF>> list) {
        this.LIZ = list;
    }
}
