package X;

import android.view.View;

/* renamed from: X.0zdV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1907780zdV<T extends View> extends AbstractC1907790zdW {
    public abstract T LIZIZ(View view);

    public abstract int LIZJ(T t2);

    @Override // X.AbstractC1907790zdW
    public final boolean LIZ(C1907890zdg c1907890zdg, View view, int i, int i2, int i3, int i4, int i5, int i6, AbstractC1907790zdW abstractC1907790zdW) {
        View viewLIZIZ = LIZIZ(view);
        int iLIZJ = 0;
        if (viewLIZIZ == null) {
            return false;
        }
        if (!C1907760zdT.LIZ(view) && (iLIZJ = LIZJ(viewLIZIZ)) == 0) {
            iLIZJ = C1907760zdT.LIZIZ(view.getBackground());
        }
        c1907890zdg.LIZ(i3, i4, i5, i6, iLIZJ);
        return true;
    }
}
