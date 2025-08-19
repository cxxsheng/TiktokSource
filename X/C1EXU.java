package X;

import android.view.View;
import java.util.Comparator;

/* renamed from: X.1EXU, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1EXU implements Comparator<View> {
    @Override // java.util.Comparator
    public final int compare(View view, View view2) {
        C1EXO c1exo = (C1EXO) view.getLayoutParams();
        C1EXO c1exo2 = (C1EXO) view2.getLayoutParams();
        boolean z = c1exo.LIZ;
        if (z != c1exo2.LIZ) {
            if (z) {
                return 1;
            }
            return -1;
        }
        return c1exo.LJ - c1exo2.LJ;
    }
}
