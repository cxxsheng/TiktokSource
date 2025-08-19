package X;

import android.view.View;
import java.util.Comparator;

/* renamed from: X.1EX9, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1EX9 implements Comparator<View> {
    @Override // java.util.Comparator
    public final int compare(View view, View view2) {
        C1EX8 c1ex8 = (C1EX8) view.getLayoutParams();
        C1EX8 c1ex82 = (C1EX8) view2.getLayoutParams();
        boolean z = c1ex8.LIZ;
        if (z != c1ex82.LIZ) {
            if (z) {
                return 1;
            }
            return -1;
        }
        return c1ex8.LJ - c1ex82.LJ;
    }
}
