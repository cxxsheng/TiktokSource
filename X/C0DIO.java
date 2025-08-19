package X;

import android.content.Context;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.TopicItemInfo;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0DIO, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DIO extends RecyclerView.Adapter<C0DIR> {
    public final List<String> a;
    public final AnchorV3Param b;
    public final List<TopicItemInfo> c;
    public Set<String> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder.getAdapterPosition() >= 0 && holder.getAdapterPosition() < ((ArrayList) this.c).size()) {
            String id = ((TopicItemInfo) ((ArrayList) this.c).get(holder.getAdapterPosition())).getId();
            Set<String> set = this.d;
            if (set != null && set.contains(id)) {
                return;
            }
            Set<String> set2 = this.d;
            if (set2 != null) {
                set2.add(id);
            }
            FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
            Context context = holder.itemView.getContext();
            TopicItemInfo topicItemInfo = (TopicItemInfo) ((ArrayList) this.c).get(holder.getAdapterPosition());
            feedProductEventTracker.getClass();
            FeedProductEventTracker.LJJIJIIJIL(context, "label_show", topicItemInfo);
        }
    }

    public C0DIO(List<String> filterProductIds, AnchorV3Param anchorV3Param) {
        Intrinsics.checkNotNullParameter(filterProductIds, "filterProductIds");
        this.a = filterProductIds;
        this.b = anchorV3Param;
        this.c = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C0DIR(new C0DIP(context));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C0DIR holder = (C0DIR) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<TopicItemInfo> topicItemList = this.c;
        List<String> filterProductIds = this.a;
        AnchorV3Param anchorV3Param = this.b;
        holder.getClass();
        Intrinsics.checkNotNullParameter(topicItemList, "topicItemList");
        Intrinsics.checkNotNullParameter(filterProductIds, "filterProductIds");
        C0DIP c0dip = holder.a;
        ArrayList arrayList = (ArrayList) topicItemList;
        TopicItemInfo tagInfo = (TopicItemInfo) arrayList.get(i);
        c0dip.getClass();
        Intrinsics.checkNotNullParameter(tagInfo, "tagInfo");
        c0dip.d = tagInfo;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            TopicItemInfo topicItemInfo = (TopicItemInfo) it.next();
            if (Intrinsics.areEqual(topicItemInfo.getId(), tagInfo.getId())) {
                topicItemInfo.setSelected(ProfileManager.VERSION);
            } else {
                topicItemInfo.setSelected("0");
            }
        }
        c0dip.f = arrayList;
        c0dip.g = anchorV3Param;
        c0dip.e = filterProductIds;
        ECUrlModel icon = tagInfo.getIcon();
        if (icon != null) {
            ECFrescoHelper.bindImage(c0dip.a, icon);
        }
        TextView textView = c0dip.b;
        String name = tagInfo.getName();
        if (name == null) {
            name = "";
        }
        textView.setText(name);
        if (i < arrayList.size() - 1) {
            c0dip.setMarginRight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        } else {
            c0dip.setMarginRight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
    }
}
