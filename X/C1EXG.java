package X;

import android.view.View;
import java.util.Comparator;

/* renamed from: X.1EXG, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1EXG implements Comparator<View> {
    @Override // java.util.Comparator
    public final int compare(View view, View view2) {
        C1EXF c1exf = (C1EXF) view.getLayoutParams();
        C1EXF c1exf2 = (C1EXF) view2.getLayoutParams();
        boolean z = c1exf.LIZ;
        if (z != c1exf2.LIZ) {
            if (z) {
                return 1;
            }
            return -1;
        }
        return c1exf.LJ - c1exf2.LJ;
    }
}
