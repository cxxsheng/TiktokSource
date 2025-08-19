package X;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.join.adapter.viewholder.GroupEntryLimitBaseViewHolder;
import com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.GroupEntryLimitUnReachBottomDialog;
import com.ss.android.ugc.aweme.im.service.model.EntryInfo;
import com.ss.android.ugc.aweme.im.service.model.EntryLimitExt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xn4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1836830xn4 extends RecyclerView.Adapter<C1836840xn5> {
    public List<EntryInfo> a;
    public final /* synthetic */ GroupEntryLimitUnReachBottomDialog b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        holder.getClass();
        EventBusWrapper.register(holder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        holder.getClass();
        EventBusWrapper.unregister(holder);
    }

    public C1836830xn4(GroupEntryLimitUnReachBottomDialog groupEntryLimitUnReachBottomDialog, List<EntryInfo> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.b = groupEntryLimitUnReachBottomDialog;
        this.a = data;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        GroupEntryLimitBaseViewHolder holder = (GroupEntryLimitBaseViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        EntryInfo entryInfo = this.a.get(i);
        GroupEntryLimitUnReachBottomDialog groupEntryLimitUnReachBottomDialog = this.b;
        holder.h2(entryInfo, groupEntryLimitUnReachBottomDialog.groupOwnerUid, groupEntryLimitUnReachBottomDialog.groupOwnerSecUid, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1907, parent, false);
        final GroupEntryLimitUnReachBottomDialog groupEntryLimitUnReachBottomDialog = this.b;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getRelation().LJJII();
        platformAbility.getRelation().LJJIJL();
        final int i2 = 19;
        final int i3 = 52;
        return new GroupEntryLimitBaseViewHolder(groupEntryLimitUnReachBottomDialog, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, i3, i2) { // from class: X.0xn5
            public final /* synthetic */ GroupEntryLimitUnReachBottomDialog k;

            @Override // com.ss.android.ugc.aweme.im.group.impl.business.join.adapter.viewholder.GroupEntryLimitBaseViewHolder
            public final void m2() throws Resources.NotFoundException {
                C1836830xn4 c1836830xn4;
                List<EntryInfo> list;
                C1836830xn4 c1836830xn42;
                List<EntryInfo> list2;
                EntryInfo entryInfo;
                EntryLimitExt entryLimitExt;
                Integer entryType;
                RecyclerView.Adapter adapter = ((RecyclerView) this.k._$_findCachedViewById(R.id.j_y_res_0x7f0a459b)).getAdapter();
                if ((adapter instanceof C1836830xn4) && (c1836830xn4 = (C1836830xn4) adapter) != null && (list = c1836830xn4.a) != null && list.size() == 1) {
                    RecyclerView.Adapter adapter2 = ((RecyclerView) this.k._$_findCachedViewById(R.id.j_y_res_0x7f0a459b)).getAdapter();
                    if ((adapter2 instanceof C1836830xn4) && (c1836830xn42 = (C1836830xn4) adapter2) != null && (list2 = c1836830xn42.a) != null && (entryInfo = list2.get(0)) != null && (entryLimitExt = entryInfo.getEntryLimitExt()) != null && (entryType = entryLimitExt.getEntryType()) != null && entryType.intValue() == 4) {
                        this.k.updateConfirmBtn(9);
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.im.group.impl.business.join.adapter.viewholder.GroupEntryLimitBaseViewHolder
            public final void j2(Integer num) throws Resources.NotFoundException {
                super.j2(num);
                if (num != null) {
                    GroupEntryLimitUnReachBottomDialog groupEntryLimitUnReachBottomDialog2 = this.k;
                    int iIntValue = num.intValue();
                    int i4 = groupEntryLimitUnReachBottomDialog2.statusCode;
                    if (iIntValue != 1 && iIntValue != 2) {
                        return;
                    }
                    if (i4 != 7821) {
                        if (i4 != 7840) {
                            return;
                        }
                        this.k.updateConfirmBtn(1);
                        return;
                    }
                    this.k.updateConfirmBtn(9);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "group_entry_limit_un_reach", i3, i2);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "view");
            }
        };
    }
}
