package X;

import android.view.View;
import java.util.Comparator;

/* renamed from: X.1EXS, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1EXS implements Comparator<View> {
    @Override // java.util.Comparator
    public final int compare(View view, View view2) {
        C1EXL c1exl = (C1EXL) view.getLayoutParams();
        C1EXL c1exl2 = (C1EXL) view2.getLayoutParams();
        boolean z = c1exl.LIZ;
        if (z != c1exl2.LIZ) {
            if (z) {
                return 1;
            }
            return -1;
        }
        return c1exl.LJ - c1exl2.LJ;
    }
}
