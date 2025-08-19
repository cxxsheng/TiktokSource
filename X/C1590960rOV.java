package X;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rOV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1590960rOV extends RecyclerView.OnScrollListener {
    public RecyclerView a;
    public boolean b = true;

    public final void LLJJIJIL() {
        LinearLayoutManager linearLayoutManager;
        RecyclerView recyclerView = this.a;
        if (recyclerView == null) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (!(layoutManager instanceof LinearLayoutManager) || (linearLayoutManager = (LinearLayoutManager) layoutManager) == null || !linearLayoutManager.getStackFromEnd()) {
            return;
        }
        if (!this.b) {
            int iFindFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
            int iFindLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
            if (iFindFirstCompletelyVisibleItemPosition == -1 || iFindLastCompletelyVisibleItemPosition == -1 || iFindFirstCompletelyVisibleItemPosition > iFindLastCompletelyVisibleItemPosition) {
                return;
            }
            while (true) {
                View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindFirstCompletelyVisibleItemPosition);
                if (viewFindViewByPosition != null && viewFindViewByPosition.isFocusableInTouchMode()) {
                    viewFindViewByPosition.requestFocus();
                    return;
                } else if (iFindFirstCompletelyVisibleItemPosition == iFindLastCompletelyVisibleItemPosition) {
                    return;
                } else {
                    iFindFirstCompletelyVisibleItemPosition++;
                }
            }
        } else {
            if (recyclerView.getFocusedChild() == null) {
                return;
            }
            recyclerView.clearFocus();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        LLJJIJIL();
    }
}
