package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dqk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2272711Dqk {
    public static final /* synthetic */ C2272711Dqk LIZ = new C2272711Dqk();

    public static C1ED0 LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
            Object behavior = ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
            if (behavior instanceof C1ED0) {
                return (C1ED0) behavior;
            }
            "The view is not associated with IAdBottomSheetBehavior".toString();
            throw new IllegalArgumentException("The view is not associated with IAdBottomSheetBehavior");
        }
        "The view is not a child of CoordinatorLayout".toString();
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }
}
