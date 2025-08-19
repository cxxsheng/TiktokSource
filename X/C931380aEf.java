package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0aEf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C931380aEf {
    public static final HashMap<Integer, Pair<Integer, Boolean>> LIZ = new HashMap<>();

    public static void LIZ(final RecyclerView recyclerView, final int i) {
        if (recyclerView == null) {
            return;
        }
        HashMap<Integer, Pair<Integer, Boolean>> map = LIZ;
        if (!map.containsKey(Integer.valueOf(recyclerView.hashCode()))) {
            map.put(Integer.valueOf(recyclerView.hashCode()), new Pair<>(0, Boolean.FALSE));
            recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.0aEg
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrollStateChanged(RecyclerView recyclerView2, int i2) {
                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                    super.onScrollStateChanged(recyclerView2, i2);
                    HashMap<Integer, Pair<Integer, Boolean>> map2 = C931380aEf.LIZ;
                    Pair<Integer, Boolean> pair = map2.get(Integer.valueOf(recyclerView2.hashCode()));
                    if (pair != null && pair.getSecond().booleanValue() && i2 == 0) {
                        map2.put(Integer.valueOf(recyclerView2.hashCode()), new Pair<>(0, Boolean.FALSE));
                        C931380aEf.LIZ(recyclerView2, pair.getFirst().intValue());
                    }
                }
            });
        }
        TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0aEe
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RecyclerView recyclerView2 = recyclerView;
                int childLayoutPosition = recyclerView2.getChildLayoutPosition(recyclerView2.getChildAt(0));
                RecyclerView recyclerView3 = recyclerView;
                int childLayoutPosition2 = recyclerView3.getChildLayoutPosition(recyclerView3.getChildAt(recyclerView3.getChildCount() - 1));
                if (childLayoutPosition == childLayoutPosition2) {
                    return;
                }
                int i2 = i;
                if (childLayoutPosition <= i2 && i2 <= childLayoutPosition2) {
                    int i3 = i2 - childLayoutPosition;
                    if (i3 >= 0 && i3 < recyclerView.getChildCount()) {
                        View childAt = recyclerView.getChildAt(i3);
                        recyclerView.smoothScrollBy(childAt.getLeft() - ((recyclerView.getWidth() - childAt.getWidth()) / 2), 0);
                        return;
                    }
                    return;
                }
                recyclerView.smoothScrollToPosition(i2);
                C931380aEf.LIZ.put(Integer.valueOf(recyclerView.hashCode()), new Pair<>(Integer.valueOf(i), Boolean.TRUE));
            }
        });
    }
}
