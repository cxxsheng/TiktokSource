package X;

import android.view.View;
import java.util.Comparator;

/* renamed from: X.1EWv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2286981EWv implements Comparator<View> {
    @Override // java.util.Comparator
    public final int compare(View view, View view2) {
        C2286971EWu c2286971EWu = (C2286971EWu) view.getLayoutParams();
        C2286971EWu c2286971EWu2 = (C2286971EWu) view2.getLayoutParams();
        boolean z = c2286971EWu.LIZ;
        if (z != c2286971EWu2.LIZ) {
            if (z) {
                return 1;
            }
            return -1;
        }
        return c2286971EWu.LJ - c2286971EWu2.LJ;
    }
}
