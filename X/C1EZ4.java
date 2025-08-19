package X;

import android.graphics.PointF;
import android.view.View;

/* renamed from: X.1EZ4, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EZ4 implements C1EZ8 {
    public PointF LIZ;
    public C1EZ8 LIZIZ;
    public boolean LIZJ = true;

    public final boolean LIZ(View view) {
        C1EZ8 c1ez8 = this.LIZIZ;
        if (c1ez8 != null) {
            return ((C1EZ4) c1ez8).LIZ(view);
        }
        return InterpolatorC2287501EYv.LIZ(view, this.LIZ, this.LIZJ);
    }

    public final boolean LIZIZ(View view) {
        C1EZ8 c1ez8 = this.LIZIZ;
        if (c1ez8 != null) {
            return ((C1EZ4) c1ez8).LIZIZ(view);
        }
        return InterpolatorC2287501EYv.LIZIZ(view, this.LIZ);
    }
}
