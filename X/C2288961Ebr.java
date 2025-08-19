package X;

import androidx.recyclerview.widget.RecyclerView;
import com.lynx.tasm.behavior.ui.list.AppearEventCourier;
import com.lynx.tasm.behavior.ui.list.ListViewHolder;
import com.lynx.tasm.behavior.ui.list.UIList;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.xsearch.searchlist.SearchListAdapter;
import com.ss.android.ugc.aweme.xsearch.searchlist.SearchListData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ebr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2288961Ebr extends SearchListAdapter {
    @Override // com.lynx.tasm.behavior.ui.list.UIListAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return UserPublishActiveness.INVALID_VALUE;
    }

    public final int getRealItemCount() {
        return super.getItemCount();
    }

    @Override // com.lynx.tasm.behavior.ui.list.UIListAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (super.getItemCount() == 0) {
            return super.getItemViewType(i);
        }
        return super.getItemViewType(i % super.getItemCount());
    }

    @Override // X.AbstractC2288921Ebn, com.lynx.tasm.behavior.ui.list.UIListAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        onBindViewHolder((ListViewHolder) viewHolder, i);
    }

    @Override // com.ss.android.ugc.aweme.xsearch.searchlist.SearchListAdapter, com.lynx.tasm.behavior.ui.list.UIListAdapter
    public final void bindViewHolderOnNewArch(ListViewHolder listViewHolder, int i) {
        if (super.getItemCount() == 0) {
            super.bindViewHolderOnNewArch(listViewHolder, i);
        } else {
            super.bindViewHolderOnNewArch(listViewHolder, i % super.getItemCount());
        }
    }

    @Override // com.ss.android.ugc.aweme.xsearch.searchlist.SearchListAdapter, com.lynx.tasm.behavior.ui.list.UIListAdapter
    public final void onBindViewHolder(ListViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (super.getItemCount() == 0) {
            super.onBindViewHolder(holder, i);
        } else {
            super.onBindViewHolder(holder, i % super.getItemCount());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2288961Ebr(UIList listUI, AppearEventCourier manager, SearchListData data) {
        super(listUI, manager, data);
        Intrinsics.checkNotNullParameter(listUI, "listUI");
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.lynx.tasm.behavior.ui.list.UIListAdapter
    public final void onBindViewHolder(ListViewHolder holder, int i, List<Object> payload) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payload, "payload");
        if (super.getItemCount() == 0) {
            super.onBindViewHolder(holder, i, payload);
        } else {
            super.onBindViewHolder(holder, i % super.getItemCount(), payload);
        }
    }
}
