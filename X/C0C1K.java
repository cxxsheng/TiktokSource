package X;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.liveinteract.voicechat.emoji.panel.ChatRoomPanelItemNormalVH;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C1K, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C1K extends RecyclerView.Adapter<AbstractC311080C1f> {
    public final List<C0C1L> a;
    public final int b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.a.get(i).LIZIZ();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        AbstractC311080C1f holder = (AbstractC311080C1f) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        holder.i2(holder);
    }

    public C0C1K(List<C0C1L> panelItemList) {
        Intrinsics.checkNotNullParameter(panelItemList, "panelItemList");
        this.a = panelItemList;
        this.b = C1621630sBy.LIZJ(10.0f);
    }

    public final void LLLLIL(List<? extends C0C1L> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.a.clear();
        this.a.addAll(items);
        notifyDataSetChanged();
    }

    public final void LLLLJI(final List<C0C1L> newList) {
        Intrinsics.checkNotNullParameter(newList, "newList");
        final List<C0C1L> list = this.a;
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback(newList, list) { // from class: X.0C1M
            public final List<C0C1L> a;
            public final List<C0C1L> b;

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                return this.a.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                return this.b.size();
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(newList, "newList");
                Intrinsics.checkNotNullParameter(list, "oldList");
                this.a = newList;
                this.b = list;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                if (i == i2 && Intrinsics.areEqual(this.a.get(i2), this.b.get(i))) {
                    return true;
                }
                return false;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i, int i2) {
                C0C1L c0c1l = this.b.get(i);
                C0C1L c0c1l2 = this.a.get(i2);
                if (c0c1l.LJIIIIZZ() == c0c1l2.LJIIIIZZ() && TextUtils.equals(c0c1l.LJFF(), c0c1l2.LJFF()) && TextUtils.equals(c0c1l.LJIIIZ(), c0c1l2.LJIIIZ())) {
                    return true;
                }
                return false;
            }
        });
        Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
        this.a.clear();
        this.a.addAll(newList);
        diffResultCalculateDiff.dispatchUpdatesTo(this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AbstractC311080C1f holder = (AbstractC311080C1f) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.h2(this.a.get(i));
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        ViewGroup.LayoutParams layoutParams = itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.leftMargin = 0;
        marginLayoutParams.rightMargin = 0;
        if (i == 0) {
            marginLayoutParams.leftMargin = this.b;
        } else if (i == this.a.size() - 1) {
            marginLayoutParams.rightMargin = this.b;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemView, marginLayoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 1) {
            if (i != 2) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3cb7, parent, false);
                if ((this.a.size() * C1621630sBy.LIZJ(68.0f)) + this.b > C1621630sBy.LJJI() + C1621630sBy.LIZJ(40.0f)) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams().width = (int) ((C1621630sBy.LJJI() - this.b) / 5.33d);
                }
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new ChatRoomPanelItemNormalVH(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3cb6, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            return new C0C1N(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3cb5, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
        return new C310820C0f(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
    }
}
