package X;

import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.landscape.gallery.GalleryRecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OK5, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OK5 extends LinearSmoothScroller {
    public final boolean LIZ;

    @Override // androidx.recyclerview.widget.LinearSmoothScroller
    public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
        if (this.LIZ) {
            f = displayMetrics.densityDpi;
            f2 = 300.0f;
        } else {
            f = displayMetrics.densityDpi;
            f2 = 1.0f;
        }
        return f2 / f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0OK5(GalleryRecyclerView recyclerView, boolean z) {
        super(recyclerView.getContext());
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.LIZ = z;
    }

    @Override // androidx.recyclerview.widget.LinearSmoothScroller
    public final int calculateDxToMakeVisible(View view, int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (layoutManager == null) {
            return 0;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return calculateDtToFit(layoutManager.getDecoratedLeft(view) - marginLayoutParams.leftMargin, layoutManager.getDecoratedRight(view) + marginLayoutParams.rightMargin, layoutManager.getPaddingLeft(), layoutManager.getWidth() - layoutManager.getPaddingRight(), i);
    }

    @Override // androidx.recyclerview.widget.LinearSmoothScroller
    public final int calculateDtToFit(int i, int i2, int i3, int i4, int i5) {
        return (i3 + ((i4 - i3) / 2)) - (i + ((i2 - i) / 2));
    }
}
