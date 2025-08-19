package X;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DVg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C344370DVg extends PagerSnapHelper {
    public C344370DVg(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
    public final int[] calculateDistanceToFinalSnap(RecyclerView.LayoutManager layoutManager, View targetView) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        int[] iArr = new int[2];
        if (layoutManager.canScrollHorizontally()) {
            OrientationHelper orientationHelperCreateHorizontalHelper = OrientationHelper.createHorizontalHelper(layoutManager);
            Intrinsics.checkNotNullExpressionValue(orientationHelperCreateHorizontalHelper, "createHorizontalHelper(...)");
            iArr[0] = orientationHelperCreateHorizontalHelper.getDecoratedStart(targetView) - orientationHelperCreateHorizontalHelper.getStartAfterPadding();
        } else {
            iArr[0] = 0;
        }
        if (layoutManager.canScrollVertically()) {
            OrientationHelper orientationHelperCreateVerticalHelper = OrientationHelper.createVerticalHelper(layoutManager);
            Intrinsics.checkNotNullExpressionValue(orientationHelperCreateVerticalHelper, "createVerticalHelper(...)");
            iArr[1] = orientationHelperCreateVerticalHelper.getDecoratedStart(targetView) - orientationHelperCreateVerticalHelper.getStartAfterPadding();
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }
}
