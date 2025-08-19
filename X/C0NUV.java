package X;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.android.ec.window.base.product.holder.WindowLayoutTypes;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NUV, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NUV extends C0NUT<C04FM, RecyclerView.ViewHolder> {
    public static final C0NUG h = new DiffUtil.ItemCallback<C04FM>() { // from class: X.0NUG
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final boolean areContentsTheSame(C04FM oldItemRecommended, C04FM newItemRecommended) {
            Intrinsics.checkNotNullParameter(oldItemRecommended, "oldItemRecommended");
            Intrinsics.checkNotNullParameter(newItemRecommended, "newItemRecommended");
            return Intrinsics.areEqual(oldItemRecommended, newItemRecommended);
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final boolean areItemsTheSame(C04FM oldItemRecommended, C04FM newItemRecommended) {
            Intrinsics.checkNotNullParameter(oldItemRecommended, "oldItemRecommended");
            Intrinsics.checkNotNullParameter(newItemRecommended, "newItemRecommended");
            return Intrinsics.areEqual(oldItemRecommended, newItemRecommended);
        }
    };
    public final Fragment c;
    public final WindowLayoutTypes d;
    public RecyclerView e;
    public boolean f;
    public int g;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // X.C0NUT, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.e = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.e = null;
    }

    @Override // X.C0NUT, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        StaggeredGridLayoutManager.LayoutParams layoutParams;
        StaggeredGridLayoutManager.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (!(holder instanceof C04FJ) && !(holder instanceof C0NUZ)) {
            if (((holder instanceof C0NUW) || (holder instanceof C0NUS)) && this.d == WindowLayoutTypes.RECYCLER_VIEW_ITEM_SINGLE) {
                ViewGroup.LayoutParams layoutParams3 = holder.itemView.getLayoutParams();
                if ((layoutParams3 instanceof StaggeredGridLayoutManager.LayoutParams) && (layoutParams2 = (StaggeredGridLayoutManager.LayoutParams) layoutParams3) != null) {
                    layoutParams2.setFullSpan(true);
                    return;
                }
                return;
            }
            return;
        }
        ViewGroup.LayoutParams layoutParams4 = holder.itemView.getLayoutParams();
        if (!(layoutParams4 instanceof StaggeredGridLayoutManager.LayoutParams) || (layoutParams = (StaggeredGridLayoutManager.LayoutParams) layoutParams4) == null) {
            return;
        }
        layoutParams.setFullSpan(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NUV(Fragment fragment, WindowLayoutTypes layoutType) {
        super(h);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        this.c = fragment;
        this.d = layoutType;
        this.f = true;
        setHasStableIds(true);
    }
}
