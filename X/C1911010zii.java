package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.bytedance.ies.ugc.aweme.dito.interact.CustomBottomBehavior;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zii, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1911010zii {
    @JvmStatic
    public static CustomBottomBehavior LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
            CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
            if (behavior instanceof CustomBottomBehavior) {
                return (CustomBottomBehavior) behavior;
            }
            throw new IllegalArgumentException("The view is not associated with CustomBottomBehavior");
        }
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }
}
