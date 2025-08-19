package X;

import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder;

/* renamed from: X.0XGh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C850080XGh {
    public ViewPager2 LIZ;
    public RecyclerView LIZIZ;
    public int LIZJ = -1;
    public final C850090XGi LIZLLL = new ViewPager2.OnPageChangeCallback() { // from class: X.0XGi
        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public final void onPageSelected(int i) {
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
            EzViewHolder ezViewHolder;
            EzViewHolder ezViewHolder2;
            super.onPageSelected(i);
            RecyclerView recyclerView = this.a.LIZIZ;
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = null;
            if (recyclerView != null) {
                viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
            } else {
                viewHolderFindViewHolderForAdapterPosition = null;
            }
            if ((viewHolderFindViewHolderForAdapterPosition instanceof EzViewHolder) && (ezViewHolder2 = (EzViewHolder) viewHolderFindViewHolderForAdapterPosition) != null) {
                ezViewHolder2.onPageSelected(i);
            }
            C850080XGh c850080XGh = this.a;
            int i2 = c850080XGh.LIZJ;
            if (i2 >= 0) {
                RecyclerView recyclerView2 = c850080XGh.LIZIZ;
                if (recyclerView2 != null) {
                    viewHolderFindViewHolderForAdapterPosition2 = recyclerView2.findViewHolderForAdapterPosition(i2);
                }
                if ((viewHolderFindViewHolderForAdapterPosition2 instanceof EzViewHolder) && (ezViewHolder = (EzViewHolder) viewHolderFindViewHolderForAdapterPosition2) != null) {
                    ezViewHolder.onPageUnSelected(this.a.LIZJ);
                }
            }
            this.a.LIZJ = i;
        }
    };
}
