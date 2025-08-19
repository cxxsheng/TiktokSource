package X;

import android.view.View;
import java.util.Comparator;

/* renamed from: X.1EXe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2287071EXe implements Comparator<View> {
    @Override // java.util.Comparator
    public final int compare(View view, View view2) {
        C1EXX c1exx = (C1EXX) view.getLayoutParams();
        C1EXX c1exx2 = (C1EXX) view2.getLayoutParams();
        boolean z = c1exx.LIZ;
        if (z != c1exx2.LIZ) {
            if (z) {
                return 1;
            }
            return -1;
        }
        return c1exx.LJ - c1exx2.LJ;
    }
}
