package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YHK, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YHK {
    public final int LIZ;
    public final int LIZIZ;
    public int LIZLLL;
    public boolean LJ;
    public WeakReference<RecyclerView> LJFF;
    public final C292360BRf LJII;
    public final int LIZJ = 3;
    public int LJI = -1;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0BRf] */
    public C0YHK(int i, final int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LJII = new RecyclerView.ItemDecoration(i2) { // from class: X.0BRf
            public final int a;

            {
                this.a = i2;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                int itemCount;
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                RecyclerView.ViewHolder viewHolderFindContainingViewHolder = parent.findContainingViewHolder(view);
                RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
                int adapterPosition = -1;
                if (layoutManager != null) {
                    itemCount = layoutManager.getItemCount();
                } else {
                    itemCount = -1;
                }
                if (viewHolderFindContainingViewHolder != null) {
                    adapterPosition = viewHolderFindContainingViewHolder.getAdapterPosition();
                }
                if (adapterPosition >= 0 && adapterPosition < itemCount - 1) {
                    outRect.right = this.a;
                } else {
                    outRect.right = 0;
                }
            }
        };
    }

    public final void LIZ(C0YHL itemHolder, int i) {
        Pair<Integer, Integer> pair;
        Intrinsics.checkNotNullParameter(itemHolder, "itemHolder");
        Pair<Integer, Integer> pairLLJLIL = itemHolder.LLJLIL();
        if (i == -1) {
            itemHolder.w1(pairLLJLIL);
            return;
        }
        if (this.LJI == 0) {
            pair = new Pair<>(pairLLJLIL.getFirst(), Integer.valueOf(i));
        } else {
            pair = new Pair<>(Integer.valueOf(i), pairLLJLIL.getSecond());
        }
        itemHolder.w1(pair);
    }
}
