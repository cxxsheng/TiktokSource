package X;

import android.view.View;
import android.widget.HorizontalScrollView;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DnS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C353950DnS {
    @JvmStatic
    public static final void LIZJ(View view, HorizontalScrollView horizontalScrollView) {
        if (view != null && horizontalScrollView != null) {
            horizontalScrollView.smoothScrollTo(LIZ(view, horizontalScrollView) - ((horizontalScrollView.getWidth() - view.getWidth()) / 2), 0);
        }
    }

    @JvmStatic
    public static final int LIZ(View view, View view2) {
        View view3;
        if (view != null && view2 != null) {
            if (Intrinsics.areEqual(view.getParent(), view2)) {
                return view.getLeft();
            }
            int left = view.getLeft();
            Object parent = view.getParent();
            if (parent instanceof View) {
                view3 = (View) parent;
            } else {
                view3 = null;
            }
            return left + LIZ(view3, view2);
        }
        return 0;
    }

    @JvmStatic
    public static final int LIZIZ(View view, View view2) {
        View view3;
        if (view != null && view2 != null) {
            if (Intrinsics.areEqual(view.getParent(), view2)) {
                return view.getTop();
            }
            int top = view.getTop();
            Object parent = view.getParent();
            if (parent instanceof View) {
                view3 = (View) parent;
            } else {
                view3 = null;
            }
            return top + LIZIZ(view3, view2);
        }
        return 0;
    }
}
