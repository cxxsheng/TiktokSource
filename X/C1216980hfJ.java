package X;

import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.ss.android.ugc.aweme.discover.commodity.kiwifruit.behavior.KiwiFruitBehavior;
import com.ss.android.ugc.aweme.discover.commodity.view.NestedCoordinatorLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hfJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1216980hfJ {
    public static KiwiFruitBehavior LIZ(NestedCoordinatorLayout view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
            CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
            if (behavior instanceof KiwiFruitBehavior) {
                Intrinsics.checkNotNull(behavior, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.commodity.kiwifruit.behavior.KiwiFruitBehavior<V of com.ss.android.ugc.aweme.discover.commodity.kiwifruit.behavior.KiwiFruitBehavior.Companion.from>");
                return (KiwiFruitBehavior) behavior;
            }
            "The view is not associated with ViewPagerBottomSheetBehavior".toString();
            throw new IllegalArgumentException("The view is not associated with ViewPagerBottomSheetBehavior");
        }
        "The view is not a child of CoordinatorLayout".toString();
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }
}
