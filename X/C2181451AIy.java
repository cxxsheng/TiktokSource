package X;

import android.view.View;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AIy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2181451AIy {
    /* JADX WARN: Multi-variable type inference failed */
    public static final ViewParent LIZ(RecyclerView recyclerView, View view) {
        View view2;
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (!Intrinsics.areEqual(view.getParent(), recyclerView) && recyclerView != null) {
            Object parent = view.getParent();
            if (!(parent instanceof View) || (view2 = (View) parent) == null) {
                return null;
            }
            return LIZ(recyclerView, view2);
        }
        if (!(view instanceof ViewParent)) {
            return null;
        }
        return (ViewParent) view;
    }

    public static final int LIZIZ(ViewParent viewParent, View view) {
        int iLIZIZ;
        View view2;
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (!Intrinsics.areEqual(view.getParent(), viewParent) && viewParent != null) {
            int top = view.getTop();
            Object parent = view.getParent();
            if ((parent instanceof View) && (view2 = (View) parent) != null) {
                iLIZIZ = LIZIZ(viewParent, view2);
            } else {
                iLIZIZ = 0;
            }
            return top + iLIZIZ;
        }
        return view.getTop();
    }
}
