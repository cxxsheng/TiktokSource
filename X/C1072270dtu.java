package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.ss.android.ugc.aweme.search.visualsearch.VisualSearchBehavior;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dtu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1072270dtu {
    public static VisualSearchBehavior LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
            CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
            if (behavior instanceof VisualSearchBehavior) {
                Intrinsics.checkNotNull(behavior, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.visualsearch.VisualSearchBehavior<V of com.ss.android.ugc.aweme.search.visualsearch.VisualSearchBehavior.Companion.from>");
                return (VisualSearchBehavior) behavior;
            }
            "The view is not associated with ViewPagerBottomSheetBehavior".toString();
            throw new IllegalArgumentException("The view is not associated with ViewPagerBottomSheetBehavior");
        }
        "The view is not a child of CoordinatorLayout".toString();
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }
}
