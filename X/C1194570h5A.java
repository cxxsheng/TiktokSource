package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.ss.android.ugc.aweme.search.common.ab.ECSearchABBottomSheetBehavior;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h5A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1194570h5A {
    public static ECSearchABBottomSheetBehavior LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
            CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
            if (behavior instanceof ECSearchABBottomSheetBehavior) {
                Intrinsics.checkNotNull(behavior, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.common.ab.ECSearchABBottomSheetBehavior<V of com.ss.android.ugc.aweme.search.common.ab.ECSearchABBottomSheetBehavior.Companion.from>");
                return (ECSearchABBottomSheetBehavior) behavior;
            }
            "The view is not associated with ViewPagerBottomSheetBehavior".toString();
            throw new IllegalArgumentException("The view is not associated with ViewPagerBottomSheetBehavior");
        }
        "The view is not a child of CoordinatorLayout".toString();
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }
}
