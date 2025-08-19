package X;

import android.graphics.PointF;
import android.view.View;

/* renamed from: X.1EYz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2287541EYz implements C1EZ1 {
    public PointF LIZ;
    public C1EZ1 LIZIZ;
    public boolean LIZJ = true;

    public final boolean LIZ(View view) {
        C1EZ1 c1ez1 = this.LIZIZ;
        if (c1ez1 != null) {
            return ((C2287541EYz) c1ez1).LIZ(view);
        }
        return InterpolatorC2287511EYw.LIZ(view, this.LIZ, this.LIZJ);
    }

    public final boolean LIZIZ(View view) {
        C1EZ1 c1ez1 = this.LIZIZ;
        if (c1ez1 != null) {
            return ((C2287541EYz) c1ez1).LIZIZ(view);
        }
        return InterpolatorC2287511EYw.LIZIZ(view, this.LIZ);
    }
}
