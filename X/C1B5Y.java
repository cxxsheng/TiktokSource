package X;

import android.content.Context;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1B5Y, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B5Y {
    public static void LIZIZ(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null) {
            return;
        }
        final Context context = recyclerView.getContext();
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.1B5e
            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final int calculateDtToFit(int i2, int i3, int i4, int i5, int i6) {
                return (i4 + ((i5 - i4) / 2)) - (i2 + ((i3 - i2) / 2));
            }
        };
        linearSmoothScroller.setTargetPosition(i);
        layoutManager.startSmoothScroll(linearSmoothScroller);
    }

    public static void LIZ(final C1B5X c1b5x, final RecyclerView recyclerView, final int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
        if (viewHolderFindViewHolderForAdapterPosition != null) {
            int top = (viewHolderFindViewHolderForAdapterPosition.itemView.getTop() + (viewHolderFindViewHolderForAdapterPosition.itemView.getHeight() / 2)) - (recyclerView.getHeight() / 2);
            boolean z = false;
            if (top > 0) {
                recyclerView.smoothScrollBy(0, top);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("need scroll:");
            if (top > 0) {
                z = true;
            }
            sb.append(z);
            sb.append(",to index::");
            sb.append(i);
            sb.append(",offset:");
            sb.append(top);
            C21331418Td.LIZIZ(StringBuilderCache.release(sb));
            return;
        }
        TimonTransmit.android_view_View_postDelayed(recyclerView, new Runnable() { // from class: X.1B5a
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                c1b5x.LIZIZ(recyclerView, i);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("need scroll to index when not visible,to index::");
                sb2.append(i);
                C21331418Td.LIZIZ(StringBuilderCache.release(sb2));
            }
        }, 100L);
    }
}
