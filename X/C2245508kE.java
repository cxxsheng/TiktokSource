package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08kE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2245508kE extends RecyclerView.ItemDecoration {
    public final int a;
    public final int b = -1;

    public C2245508kE(int i) {
        this.a = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        int itemCount;
        int i;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getItemOffsets position ");
        sb.append(childAdapterPosition);
        sb.append(' ');
        sb.append(childAdapterPosition);
        CrashlyticsWrapper.log("ActionItemDecoration", StringBuilderCache.release(sb));
        RecyclerView.Adapter adapter = parent.getAdapter();
        if (adapter != null) {
            itemCount = adapter.getItemCount();
        } else {
            itemCount = 0;
        }
        if (childAdapterPosition < itemCount - 1) {
            outRect.right = this.a;
        }
        if (childAdapterPosition == 0 && (i = this.b) != -1) {
            outRect.left = i;
        }
    }
}
