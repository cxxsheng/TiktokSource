package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D1J, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D1J extends BaseAdapter<Object> {
    public final InterfaceC789210Uqq A;
    public final InterfaceC1103540eiL B;
    public final C2253121D0p x;
    public int y;
    public int z;

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        List<T> list = this.mItems;
        if (list != 0) {
            return list.size();
        }
        return 0;
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup viewGroup) {
        RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder = super.onCreateFooterViewHolder(viewGroup);
        Intrinsics.checkNotNull(viewHolderOnCreateFooterViewHolder);
        return viewHolderOnCreateFooterViewHolder;
    }

    @Override // X.AbstractC1334170kiK
    public final int LLLLIL(View view) {
        int i = this.y;
        if (i == 0) {
            return super.LLLLIL(view);
        }
        return i;
    }

    @Override // X.AbstractC1334170kiK
    public final void LLLLLLLLL(DmtStatusView dmtStatusView) {
        int i = this.z;
        if (i != -1) {
            dmtStatusView.setPadding(i, i, i, i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        int iHashCode;
        List<T> list = this.mItems;
        Intrinsics.checkNotNullExpressionValue(list, "getData(...)");
        Object orNull = CollectionsKt___CollectionsKt.getOrNull(list, i);
        if (orNull == null) {
            iHashCode = 0;
        } else {
            iHashCode = this.A.LIZIZ(orNull).LIZ(orNull).hashCode();
        }
        return iHashCode;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        final RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (!(layoutManager instanceof GridLayoutManager)) {
            super.onAttachedToRecyclerView(recyclerView);
        } else {
            this.p = new GridLayoutManager.SpanSizeLookup() { // from class: X.1D1K
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i) {
                    C1D1U c1d1uLIZ = this.LIZ.A.LIZ(this.LIZ.A.types()[this.LIZ.getItemViewType(i)]);
                    C2253121D0p c2253121D0p = this.LIZ.x;
                    int spanCount = ((GridLayoutManager) layoutManager).getSpanCount();
                    Object obj = this.LIZ.mItems.get(i);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    Integer numLIZIZ = c1d1uLIZ.LIZIZ(c2253121D0p, spanCount, obj);
                    if (numLIZIZ != null) {
                        return numLIZIZ.intValue();
                    }
                    C1D1J c1d1j = this.LIZ;
                    InterfaceC1103540eiL interfaceC1103540eiL = c1d1j.B;
                    if (interfaceC1103540eiL != null) {
                        C2253121D0p c2253121D0p2 = c1d1j.x;
                        int spanCount2 = ((GridLayoutManager) layoutManager).getSpanCount();
                        List<T> list = this.LIZ.mItems;
                        Intrinsics.checkNotNullExpressionValue(list, "access$getMItems$p$s949701991(...)");
                        Integer numValueOf = Integer.valueOf(interfaceC1103540eiL.LIZLLL(c2253121D0p2, spanCount2, i, list));
                        if (numValueOf != null) {
                            return numValueOf.intValue();
                        }
                        return 1;
                    }
                    return 1;
                }
            };
            super.onAttachedToRecyclerView(recyclerView);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        InterfaceC2253341D1l interfaceC2253341D1l;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if ((holder instanceof InterfaceC2253341D1l) && (interfaceC2253341D1l = (InterfaceC2253341D1l) holder) != null) {
            interfaceC2253341D1l.onAttachedToWindow();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        InterfaceC2253341D1l interfaceC2253341D1l;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if ((holder instanceof InterfaceC2253341D1l) && (interfaceC2253341D1l = (InterfaceC2253341D1l) holder) != null) {
            interfaceC2253341D1l.LJLJJL();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1D1J(C2253121D0p socialTabContext) {
        super(true);
        Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
        this.x = socialTabContext;
        this.y = socialTabContext.LJIIIZ.getResources().getDimensionPixelSize(R.dimen.default_list_loadmore_height);
        this.z = -1;
        C1D11 c1d11 = socialTabContext.LJFF;
        this.A = c1d11.LJ;
        this.B = c1d11.LIZLLL.LIZ(socialTabContext).LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i < this.mItems.size() && i >= 0) {
            Object obj = this.mItems.get(i);
            Enum<?>[] enumArrTypes = this.A.types();
            InterfaceC789210Uqq interfaceC789210Uqq = this.A;
            Intrinsics.checkNotNull(obj);
            return ArraysKt___ArraysKt.indexOf(enumArrTypes, interfaceC789210Uqq.LIZIZ(obj).type());
        }
        return super.getItemViewType(i);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        List<T> list;
        Object obj;
        InterfaceC2253341D1l interfaceC2253341D1l;
        if (viewHolder != null && (list = this.mItems) != 0 && (obj = list.get(i)) != null) {
            Object tag = viewHolder.itemView.getTag();
            if ((tag instanceof InterfaceC2253341D1l) && (interfaceC2253341D1l = (InterfaceC2253341D1l) tag) != null) {
                interfaceC2253341D1l.LLFFF(i, obj);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        InterfaceC2253341D1l interfaceC2253341D1l = (InterfaceC2253341D1l) this.A.LIZ(this.A.types()[i]).LIZJ(parent, this.x).invoke();
        RecyclerView.ViewHolder viewHolderLLZZJLIL = interfaceC2253341D1l.LLZZJLIL();
        viewHolderLLZZJLIL.itemView.setTag(interfaceC2253341D1l);
        return viewHolderLLZZJLIL;
    }
}
