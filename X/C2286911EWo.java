package X;

import android.view.View;
import java.util.Comparator;

/* renamed from: X.1EWo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2286911EWo implements Comparator<View> {
    @Override // java.util.Comparator
    public final int compare(View view, View view2) {
        C2286901EWn c2286901EWn = (C2286901EWn) view.getLayoutParams();
        C2286901EWn c2286901EWn2 = (C2286901EWn) view2.getLayoutParams();
        boolean z = c2286901EWn.LIZ;
        if (z != c2286901EWn2.LIZ) {
            if (z) {
                return 1;
            }
            return -1;
        }
        return c2286901EWn.LJ - c2286901EWn2.LJ;
    }
}
