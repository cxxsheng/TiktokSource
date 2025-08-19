package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.following.group.FollowGroup;
import com.ss.android.ugc.aweme.following.group.viewHolder.BigAvatarGroupViewHolder;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XKf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C851100XKf extends BaseAdapter<FollowGroup> {
    public final String x;
    public String y;

    public C851100XKf(String groupType) {
        Intrinsics.checkNotNullParameter(groupType, "groupType");
        this.x = groupType;
        this.y = "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void setData(List<FollowGroup> list) {
        if (list != 0 && !list.isEmpty()) {
            List listEmptyList = this.mItems;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            this.mItems = list;
            if (listEmptyList != null && !listEmptyList.isEmpty()) {
                DiffUtil.calculateDiff(new AnonymousClass0965(listEmptyList, list)).dispatchUpdatesTo(this);
                return;
            } else {
                notifyDataSetChanged();
                return;
            }
        }
        List<T> list2 = this.mItems;
        if (list2 != 0) {
            list2.clear();
        }
        notifyDataSetChanged();
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof BigAvatarGroupViewHolder) {
            Map<Integer, String> map = C19460310y6.LIZ;
            String followGroupType = this.x;
            String name = ((FollowGroup) this.mItems.get(holder.getAdapterPosition())).getName();
            int adapterPosition = holder.getAdapterPosition() + 1;
            int memberCount = ((FollowGroup) this.mItems.get(holder.getAdapterPosition())).getMemberCount();
            Intrinsics.checkNotNullParameter(followGroupType, "followGroupType");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "all_follow_group");
            eventMapBuilderNewBuilder.appendParam("follow_group_type", followGroupType);
            eventMapBuilderNewBuilder.appendParam("follow_group_name", name);
            eventMapBuilderNewBuilder.appendParam("order", adapterPosition);
            eventMapBuilderNewBuilder.appendParam("user_num", memberCount);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_group_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "logFollowGroupShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2b0c, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new BigAvatarGroupViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.x, this.y);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        StringBuilder sb;
        char c;
        List<C851080XKd> mutableList;
        Intrinsics.checkNotNull(viewHolder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.following.group.viewHolder.BigAvatarGroupViewHolder");
        BigAvatarGroupViewHolder bigAvatarGroupViewHolder = (BigAvatarGroupViewHolder) viewHolder;
        Object obj = this.mItems.get(i);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        FollowGroup data = (FollowGroup) obj;
        bigAvatarGroupViewHolder.getClass();
        Intrinsics.checkNotNullParameter(data, "data");
        bigAvatarGroupViewHolder.f = data;
        bigAvatarGroupViewHolder.c.setText(data.getName());
        TextView textView = bigAvatarGroupViewHolder.d;
        if (data.getMemberCount() <= C851130XKi.LIZ) {
            sb = StringBuilderCache.get();
            sb.append(data.getMemberCount());
            c = 20154;
        } else {
            sb = StringBuilderCache.get();
            sb.append(C851130XKi.LIZ);
            c = '+';
        }
        sb.append(c);
        textView.setText(StringBuilderCache.release(sb));
        List<User> userList = data.getUserList();
        if (userList != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(userList, 10));
            Iterator<T> it = userList.iterator();
            while (it.hasNext()) {
                arrayList.add(new C851080XKd((User) it.next()));
            }
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        } else {
            mutableList = null;
        }
        if (Intrinsics.areEqual(bigAvatarGroupViewHolder.a, "custom") && mutableList != null) {
            C851080XKd c851080XKd = new C851080XKd(new User());
            c851080XKd.LIZIZ = 0;
            mutableList.add(0, c851080XKd);
        }
        RecyclerView.Adapter adapter = bigAvatarGroupViewHolder.e.getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.following.group.adapter.FollowingGroupBigAvatarListAdapter");
        C851060XKb c851060XKb = (C851060XKb) adapter;
        Intrinsics.checkNotNull(mutableList);
        c851060XKb.c = mutableList;
        c851060XKb.notifyDataSetChanged();
        c851060XKb.d = data.getName();
        c851060XKb.e = Long.valueOf(data.getGroupId());
        c851060XKb.f = C851110XKg.LIZ(Long.valueOf(data.getGroupId()), bigAvatarGroupViewHolder.a);
    }
}
