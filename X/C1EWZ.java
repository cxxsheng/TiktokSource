package X;

import android.view.View;
import java.util.Comparator;

/* renamed from: X.1EWZ, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1EWZ implements Comparator<View> {
    @Override // java.util.Comparator
    public final int compare(View view, View view2) {
        C1EWY c1ewy = (C1EWY) view.getLayoutParams();
        C1EWY c1ewy2 = (C1EWY) view2.getLayoutParams();
        boolean z = c1ewy.LIZ;
        if (z != c1ewy2.LIZ) {
            if (z) {
                return 1;
            }
            return -1;
        }
        return c1ewy.LJ - c1ewy2.LJ;
    }
}
