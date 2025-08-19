package X;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mEd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1392640mEd {
    public String LIZ = "";
    public final List<PointF> LIZIZ = new ArrayList();

    public final void LIZ(float[] pointArrays) {
        Intrinsics.checkNotNullParameter(pointArrays, "pointArrays");
        int length = pointArrays.length;
        for (int i = 0; i < length; i++) {
            float f = pointArrays[i];
            if (i % 2 == 0) {
                ((ArrayList) this.LIZIZ).add(new PointF(f, 0.0f));
            } else {
                ((PointF) ((ArrayList) this.LIZIZ).get(r1.size() - 1)).y = f;
            }
        }
    }
}
