package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.ss.android.ugc.aweme.search.vision.result.panel.behavior.PhotoSearchBottomSheetBehavior;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hCR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1199080hCR {
    public static PhotoSearchBottomSheetBehavior LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
            CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
            if (behavior instanceof PhotoSearchBottomSheetBehavior) {
                Intrinsics.checkNotNull(behavior, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.vision.result.panel.behavior.PhotoSearchBottomSheetBehavior<V of com.ss.android.ugc.aweme.search.vision.result.panel.behavior.PhotoSearchBottomSheetBehavior.Companion.from>");
                return (PhotoSearchBottomSheetBehavior) behavior;
            }
            "The view is not associated with ViewPagerBottomSheetBehavior".toString();
            throw new IllegalArgumentException("The view is not associated with ViewPagerBottomSheetBehavior");
        }
        "The view is not a child of CoordinatorLayout".toString();
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }
}
