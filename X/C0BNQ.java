package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0BNQ, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BNQ extends RecyclerView.ItemDecoration {
    public final int a;

    public C0BNQ(int i) {
        this.a = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(final Rect outRect, final View view, final RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        if (childAdapterPosition == 0) {
            outRect.top = 0;
            return;
        }
        RecyclerView.Adapter adapter = parent.getAdapter();
        if (adapter != null && childAdapterPosition == adapter.getItemCount() - 1) {
            final int height = parent.getHeight();
            int height2 = view.getHeight();
            if (height2 > 0) {
                outRect.bottom = (height - (height2 * 4)) + this.a;
                return;
            } else {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0BNR
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int height3 = view.getHeight();
                        outRect.bottom = (height - (height3 * 4)) + this.a;
                        parent.invalidateItemDecorations();
                    }
                });
                return;
            }
        }
        outRect.bottom = this.a;
    }
}
