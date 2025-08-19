package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.gamedetail.base.track.GameDetailTrackV2;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WPj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C826960WPj extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public List<C2457109dG> a = CollectionsKt__CollectionsKt.emptyList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        int adapterPosition = holder.getAdapterPosition();
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        int i = adapterPosition + 1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a.get(adapterPosition).a);
        sb.append(' ');
        sb.append(this.a.get(adapterPosition).b);
        GamecpTracker.LJIIZILJ(itemView, "game_honor", MapsKt__MapsKt.mapOf(TuplesKt.to("card_order", String.valueOf(i)), TuplesKt.to("award_content", StringBuilderCache.release(sb))), new TrackRegisterStrategy() { // from class: X.0WPl
            @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
            public final int getAutoReportStrategy() {
                return 3;
            }
        }, false, 48);
        String order = String.valueOf(i);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.a.get(adapterPosition).a);
        sb2.append(' ');
        sb2.append(this.a.get(adapterPosition).b);
        String awardContent = StringBuilderCache.release(sb2);
        Intrinsics.checkNotNullParameter(order, "order");
        Intrinsics.checkNotNullParameter(awardContent, "awardContent");
        GameDetailTrackV2.LJII("livesdk_game_promote_user_promote_detail_award_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("card_order", order), TuplesKt.to("award_content", awardContent)), null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d13c6, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C826970WPk(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C826970WPk) {
            ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (i != 0) {
                marginLayoutParams.leftMargin = C826900WPd.LIZIZ(16.0f);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(holder.itemView, marginLayoutParams);
            C2457109dG c2457109dG = this.a.get(i);
            C826970WPk c826970WPk = (C826970WPk) holder;
            c826970WPk.b.setText(c2457109dG.a);
            c826970WPk.c.setText(c2457109dG.b);
        }
    }
}
