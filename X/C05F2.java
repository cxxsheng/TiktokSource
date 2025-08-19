package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.livepkaudience.emoji.panel.LinkPKAudienceInteractPanelItemNormalVH;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05F2, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05F2 extends RecyclerView.Adapter<C05F0> {
    public final List<C05F4> a;
    public final int b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.a.get(i).LIZ();
    }

    public C05F2(List<C05F4> panelItemList) {
        Intrinsics.checkNotNullParameter(panelItemList, "panelItemList");
        this.a = panelItemList;
        this.b = C1621630sBy.LIZJ(10.0f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C05F0 holder = (C05F0) viewHolder;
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
        if (i == 1) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3f06, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C1363005Ez(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3ce2, parent, false);
        if ((this.a.size() * C1621630sBy.LIZJ(68.0f)) + this.b > C1621630sBy.LJJI() + C1621630sBy.LIZJ(40.0f)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2.getLayoutParams().width = (int) ((C1621630sBy.LJJI() - this.b) / 5.33d);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        return new LinkPKAudienceInteractPanelItemNormalVH(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
    }
}
