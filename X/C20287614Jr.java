package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.14Jr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20287614Jr extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public RecyclerView.Adapter<RecyclerView.ViewHolder> a;
    public final List<C20287914Ju> b;
    public final List<C20287914Ju> c;
    public RecyclerView d;

    public final int LLLLIL() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int itemCount;
        int iLLLLIL = LLLLIL() + this.c.size();
        RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = this.a;
        if (adapter != null) {
            itemCount = adapter.getItemCount();
        } else {
            itemCount = 0;
        }
        return iLLLLIL + itemCount;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        this.d = recyclerView;
        super.onAttachedToRecyclerView(recyclerView);
        RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = this.a;
        if (adapter != null) {
            adapter.onAttachedToRecyclerView(recyclerView);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        this.d = null;
        super.onDetachedFromRecyclerView(recyclerView);
        RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = this.a;
        if (adapter != null) {
            adapter.onDetachedFromRecyclerView(recyclerView);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        int iLLLLIL = LLLLIL();
        RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = this.a;
        if (adapter != null) {
            return adapter.getItemId(i + iLLLLIL);
        }
        return super.getItemId(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final boolean onFailedToRecycleView(RecyclerView.ViewHolder viewHolder) {
        if (!C20287814Jt.class.isInstance(viewHolder)) {
            RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = this.a;
            if (adapter != null && adapter.onFailedToRecycleView(viewHolder)) {
                return true;
            }
            return false;
        }
        return super.onFailedToRecycleView(viewHolder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        if (!C20287814Jt.class.isInstance(viewHolder)) {
            RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = this.a;
            if (adapter != null) {
                adapter.onViewAttachedToWindow(viewHolder);
                return;
            }
            return;
        }
        super.onViewAttachedToWindow(viewHolder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        if (!C20287814Jt.class.isInstance(viewHolder)) {
            RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = this.a;
            if (adapter != null) {
                adapter.onViewDetachedFromWindow(viewHolder);
                return;
            }
            return;
        }
        super.onViewDetachedFromWindow(viewHolder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        if (!C20287814Jt.class.isInstance(viewHolder)) {
            RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = this.a;
            if (adapter != null) {
                adapter.onViewRecycled(viewHolder);
                return;
            }
            return;
        }
        super.onViewRecycled(viewHolder);
    }

    public final View LLLLJI(View view) {
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
        RecyclerView recyclerView = this.d;
        if (recyclerView != null && recyclerView.getLayoutManager() != null) {
            layoutParams = this.d.getLayoutManager().generateLayoutParams(layoutParams);
        }
        UIUtils.detachFromParent(view);
        FrameLayout frameLayout = new FrameLayout(view.getContext());
        frameLayout.addView(view);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
        return frameLayout;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        int itemCount;
        RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = this.a;
        if (adapter != null) {
            itemCount = adapter.getItemCount();
        } else {
            itemCount = 0;
        }
        int iLLLLIL = LLLLIL();
        if (i < iLLLLIL) {
            return i - 1000;
        }
        if (iLLLLIL <= i && i < iLLLLIL + itemCount) {
            int itemViewType = this.a.getItemViewType(i - iLLLLIL);
            if (itemViewType >= 0) {
                return itemViewType;
            }
            throw new IllegalArgumentException("Your adapter's itemViewType must >= 0");
        }
        return ((i - 2000) - iLLLLIL) - itemCount;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (this.a == null) {
            return;
        }
        int iLLLLIL = LLLLIL();
        if (i >= iLLLLIL && i < this.a.getItemCount() + iLLLLIL) {
            this.a.onBindViewHolder(viewHolder, i - iLLLLIL);
            return;
        }
        ViewGroup.LayoutParams layoutParams = viewHolder.itemView.getLayoutParams();
        if (!(layoutParams instanceof StaggeredGridLayoutManager.LayoutParams)) {
            return;
        }
        ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        RecyclerView.RecycledViewPool recycledViewPool;
        RecyclerView.RecycledViewPool recycledViewPool2;
        if (i < this.c.size() - 2000) {
            RecyclerView recyclerView = this.d;
            if (recyclerView != null && (recycledViewPool2 = recyclerView.getRecycledViewPool()) != null) {
                recycledViewPool2.setMaxRecycledViews(i, 0);
            }
            final View viewLLLLJI = LLLLJI(this.c.get(i + Constants.ASSEMBLE_PUSH_RETRY_INTERVAL).LIZ);
            return new RecyclerView.ViewHolder(viewLLLLJI) { // from class: X.14Jt
            };
        }
        if (i < LLLLIL() - 1000) {
            RecyclerView recyclerView2 = this.d;
            if (recyclerView2 != null && (recycledViewPool = recyclerView2.getRecycledViewPool()) != null) {
                recycledViewPool.setMaxRecycledViews(i, 0);
            }
            final View viewLLLLJI2 = LLLLJI(this.b.get(i + 1000).LIZ);
            return new RecyclerView.ViewHolder(viewLLLLJI2) { // from class: X.14Jt
            };
        }
        RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = this.a;
        if (adapter != null) {
            return adapter.onCreateViewHolder(viewGroup, i);
        }
        return null;
    }

    public C20287614Jr(RecyclerView.Adapter adapter, List list, List list2) {
        RecyclerView.AdapterDataObserver adapterDataObserver = new RecyclerView.AdapterDataObserver() { // from class: X.14Js
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                this.LIZ.notifyDataSetChanged();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2) {
                C20287614Jr c20287614Jr = this.LIZ;
                c20287614Jr.notifyItemRangeChanged(i + c20287614Jr.LLLLIL(), i2);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeInserted(int i, int i2) {
                C20287614Jr c20287614Jr = this.LIZ;
                c20287614Jr.notifyItemRangeInserted(i + c20287614Jr.LLLLIL(), i2);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeRemoved(int i, int i2) {
                C20287614Jr c20287614Jr = this.LIZ;
                c20287614Jr.notifyItemRangeRemoved(i + c20287614Jr.LLLLIL(), i2);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2, Object obj) {
                C20287614Jr c20287614Jr = this.LIZ;
                c20287614Jr.notifyItemRangeChanged(i + c20287614Jr.LLLLIL(), i2, obj);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeMoved(int i, int i2, int i3) {
                int iLLLLIL = this.LIZ.LLLLIL();
                if (i != i2 && i3 == 1) {
                    this.LIZ.notifyItemMoved(i + iLLLLIL, i2 + iLLLLIL);
                } else {
                    this.LIZ.notifyItemRangeChanged(i + iLLLLIL, i2 + iLLLLIL + i3);
                }
            }
        };
        if (list == null) {
            this.b = new ArrayList();
        } else {
            this.b = list;
        }
        if (list2 == null) {
            this.c = new ArrayList();
        } else {
            this.c = list2;
        }
        RecyclerView.Adapter<RecyclerView.ViewHolder> adapter2 = this.a;
        if (adapter2 != null) {
            adapter2.unregisterAdapterDataObserver(adapterDataObserver);
        }
        this.a = adapter;
        if (adapter != null) {
            adapter.registerAdapterDataObserver(adapterDataObserver);
        }
        notifyDataSetChanged();
    }
}
