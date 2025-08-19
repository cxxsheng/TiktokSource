package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kVg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1326330kVg extends AbstractC1326320kVf {
    public final boolean x;
    public C0B92 y;
    public InterfaceC1512505pI z;

    public C1326330kVg(boolean z) {
        this.x = z;
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindFooterViewHolder(RecyclerView.ViewHolder viewHolder) {
        InterfaceC1512505pI interfaceC1512505pI;
        if ((viewHolder instanceof C1334180kiL) && viewHolder != null && (interfaceC1512505pI = this.z) != null) {
            interfaceC1512505pI.loadMore();
        }
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup viewGroup) {
        RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder = super.onCreateFooterViewHolder(viewGroup);
        Intrinsics.checkNotNullExpressionValue(viewHolderOnCreateFooterViewHolder, "onCreateFooterViewHolder(...)");
        return viewHolderOnCreateFooterViewHolder;
    }

    @Override // X.AbstractC1326320kVf, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1326260kVZ c1326260kVZ;
        super.onBindBasicViewHolder(viewHolder, i);
        if ((viewHolder instanceof C1326260kVZ) && (c1326260kVZ = (C1326260kVZ) viewHolder) != null) {
            c1326260kVZ.k = this.y;
        }
    }

    @Override // X.AbstractC1326320kVf, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return super.onCreateBasicViewHolder(parent, i);
    }
}
