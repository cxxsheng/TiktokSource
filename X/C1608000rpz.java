package X;

import android.content.Context;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rpz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1608000rpz extends LinearSmoothScroller {
    public long LIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1608000rpz(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = 300L;
    }

    @Override // androidx.recyclerview.widget.LinearSmoothScroller
    public final int calculateTimeForScrolling(int i) {
        float width;
        float f = i;
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (layoutManager != null) {
            width = layoutManager.getWidth();
        } else {
            width = 1.0f;
        }
        return (int) (this.LIZ * (f / width));
    }
}
