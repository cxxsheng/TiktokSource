package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.tab2.batch_manage.BatchManageVideoViewHolder;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10JD, reason: invalid class name */
/* loaded from: classes33.dex */
public class C10JD extends C10JF {
    public final InterfaceC1477705jg D;
    public final int E;
    public final String F = "personal_homepage";

    @Override // X.C10JF
    public final void LLLZZ(List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(new C10JB((Aweme) obj, LLLZIL(i)));
            i = i2;
        }
        LLLLZI(arrayList);
        C10J9 c10j9 = this.B;
        if (c10j9 != null) {
            c10j9.LIZ(LLLZIIL());
        }
    }

    @Override // X.C10JF
    public final void submitList(List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(new C10JB((Aweme) obj, false));
            i = i2;
        }
        setData(arrayList);
        C10J9 c10j9 = this.B;
        if (c10j9 != null) {
            c10j9.LIZ(LLLZIIL());
        }
    }

    @Override // X.C10JF
    public final void LLLZLZ(List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        final ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(new C10JB((Aweme) obj, false));
            i = i2;
        }
        final List listEmptyList = this.mItems;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        this.mItems = arrayList;
        DiffUtil.calculateDiff(new DiffUtil.Callback(listEmptyList, arrayList) { // from class: X.10JC
            public final List<C10JB> a;
            public final List<C10JB> b;

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                return this.b.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                return this.a.size();
            }

            {
                Intrinsics.checkNotNullParameter(listEmptyList, "oldList");
                Intrinsics.checkNotNullParameter(arrayList, "newList");
                this.a = listEmptyList;
                this.b = arrayList;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i3, int i4) {
                return Intrinsics.areEqual(this.a.get(i3), this.b.get(i4));
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i3, int i4) {
                if (StringUtilKt.isNotNullOrEmpty(this.a.get(i3).LIZ.getAid()) && StringUtilKt.isNotNullOrEmpty(this.b.get(i4).LIZ.getAid()) && Intrinsics.areEqual(this.a.get(i3).LIZ.getAid(), this.b.get(i4).LIZ.getAid()) && this.a.get(i3).LIZIZ == this.b.get(i4).LIZIZ) {
                    return true;
                }
                return false;
            }
        }).dispatchUpdatesTo(this);
        C10J9 c10j9 = this.B;
        if (c10j9 != null) {
            c10j9.LIZ(LLLZIIL());
        }
    }

    public C10JD(int i, InterfaceC1477705jg interfaceC1477705jg) {
        this.D = interfaceC1477705jg;
        this.E = i;
    }

    @Override // X.C10JF
    /* renamed from: LLZ, reason: merged with bridge method [inline-methods] */
    public BatchManageVideoViewHolder LLLZL(int i, ViewGroup parent) {
        View viewInflate;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (this.C) {
            viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.__res_0x7f0d2a9d, (ViewGroup) null);
        } else {
            viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.__res_0x7f0d2a9c, (ViewGroup) null);
        }
        Intrinsics.checkNotNull(viewInflate);
        BatchManageVideoViewHolder batchManageVideoViewHolder = new BatchManageVideoViewHolder(viewInflate, this.F, this.D);
        batchManageVideoViewHolder.H1 = this.C;
        return batchManageVideoViewHolder;
    }

    @Override // X.C10JF, X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        BatchManageVideoViewHolder batchManageVideoViewHolder;
        super.onBindBasicViewHolder(viewHolder, i);
        if ((viewHolder instanceof BatchManageVideoViewHolder) && (batchManageVideoViewHolder = (BatchManageVideoViewHolder) viewHolder) != null) {
            batchManageVideoViewHolder.H2(i, this.E, ((C10JB) this.mItems.get(i)).LIZ, this.F, ((C10JB) this.mItems.get(i)).LIZIZ);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        C1DXP c1dxp;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i);
            return;
        }
        Object obj = payloads.get(0);
        if ((obj instanceof Integer) && Intrinsics.areEqual(obj, (Object) 101) && getItemViewType(i) == 0 && (holder instanceof BatchManageVideoViewHolder) && (c1dxp = (C1DXP) holder) != null) {
            c1dxp.F2(((C10JB) this.mItems.get(i)).LIZ);
        }
    }
}
