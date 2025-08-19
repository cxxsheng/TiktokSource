package X;

import android.view.View;
import java.util.Comparator;

/* renamed from: X.1EXT, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1EXT implements Comparator<View> {
    @Override // java.util.Comparator
    public final int compare(View view, View view2) {
        C1EXN c1exn = (C1EXN) view.getLayoutParams();
        C1EXN c1exn2 = (C1EXN) view2.getLayoutParams();
        boolean z = c1exn.LIZ;
        if (z != c1exn2.LIZ) {
            if (z) {
                return 1;
            }
            return -1;
        }
        return c1exn.LJ - c1exn2.LJ;
    }
}
