package X;

import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0BR0, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BR0 extends RecyclerView.OnScrollListener {
    public RecyclerView a;
    public Function1<? super SparseArray<View>, Unit> b;
    public final RunnableC292300BQz c = new Runnable() { // from class: X.0BQz
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            RecyclerView.LayoutManager layoutManager;
            C0BR0 c0br0 = this.a;
            RecyclerView recyclerView = c0br0.a;
            SparseArray sparseArray = new SparseArray();
            if (recyclerView != null && (layoutManager = recyclerView.getLayoutManager()) != null && (layoutManager instanceof LinearLayoutManager)) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                linearLayoutManager.findFirstCompletelyVisibleItemPosition();
                linearLayoutManager.findLastCompletelyVisibleItemPosition();
                int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                if (iFindFirstVisibleItemPosition <= iFindLastVisibleItemPosition) {
                    while (true) {
                        View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
                        if (viewFindViewByPosition != null && viewFindViewByPosition.getVisibility() == 0 && viewFindViewByPosition.getParent() != null && viewFindViewByPosition.hasWindowFocus() && viewFindViewByPosition.getGlobalVisibleRect(new Rect()) && viewFindViewByPosition.getHeight() * viewFindViewByPosition.getWidth() > 0 && !c0br0.d.contains(Integer.valueOf(iFindFirstVisibleItemPosition))) {
                            sparseArray.put(iFindFirstVisibleItemPosition, viewFindViewByPosition);
                            c0br0.d.add(Integer.valueOf(iFindFirstVisibleItemPosition));
                        }
                        if (iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
                            break;
                        } else {
                            iFindFirstVisibleItemPosition++;
                        }
                    }
                }
            }
            Function1<? super SparseArray<View>, Unit> function1 = c0br0.b;
            if (function1 != null) {
                function1.invoke(sparseArray);
            }
        }
    };
    public final HashSet<Integer> d = new HashSet<>();

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            TimonTransmit.android_view_View_removeCallbacks(recyclerView, this.c);
            TimonTransmit.android_view_View_post(recyclerView, this.c);
        }
    }
}
