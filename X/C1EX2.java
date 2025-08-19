package X;

import android.view.View;
import java.util.Comparator;

/* renamed from: X.1EX2, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1EX2 implements Comparator<View> {
    @Override // java.util.Comparator
    public final int compare(View view, View view2) {
        C1EX1 c1ex1 = (C1EX1) view.getLayoutParams();
        C1EX1 c1ex12 = (C1EX1) view2.getLayoutParams();
        boolean z = c1ex1.LIZ;
        if (z != c1ex12.LIZ) {
            if (z) {
                return 1;
            }
            return -1;
        }
        return c1ex1.LJ - c1ex12.LJ;
    }
}
