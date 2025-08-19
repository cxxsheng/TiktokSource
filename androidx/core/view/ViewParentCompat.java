package androidx.core.view;

import X.C1EUB;
import android.view.View;
import android.view.ViewParent;

/* loaded from: classes46.dex */
public final class ViewParentCompat {
    public static boolean onStartNestedScroll(ViewParent viewParent, View view, View view2, int i) {
        boolean zLJFF = false;
        if (viewParent instanceof NestedScrollingParent2) {
            return ((NestedScrollingParent2) viewParent).onStartNestedScroll(view, view2, i, 0);
        }
        try {
            zLJFF = C1EUB.LJFF(viewParent, view, view2, i);
            return zLJFF;
        } catch (AbstractMethodError unused) {
            return zLJFF;
        }
    }
}
