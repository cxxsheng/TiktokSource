package X;

import Y.ACListenerS16S0200000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.photopage.model.TabInfo;
import com.ss.android.ugc.aweme.poi.photopage.view.PoiAlbumHorizontalTag;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05An, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1351405An extends RecyclerView.Adapter<PoiAlbumHorizontalTag.PoiAlbumHorizontalTagViewHolder> {
    public final RecyclerView a;
    public List<TabInfo> b;
    public int c;
    public Function1<? super Integer, Unit> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<TabInfo> list = this.b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public C1351405An(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.a = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2913, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        PoiAlbumHorizontalTag.PoiAlbumHorizontalTagViewHolder poiAlbumHorizontalTagViewHolder = new PoiAlbumHorizontalTag.PoiAlbumHorizontalTagViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS16S0200000_2(poiAlbumHorizontalTagViewHolder, this, 878));
        return poiAlbumHorizontalTagViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        TabInfo tabInfo;
        PoiAlbumHorizontalTag.PoiAlbumHorizontalTagViewHolder holder = (PoiAlbumHorizontalTag.PoiAlbumHorizontalTagViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<TabInfo> list = this.b;
        if (list != null && (tabInfo = list.get(i)) != null) {
            int i2 = this.c;
            holder.getClass();
            DmtTextView dmtTextView = holder.a;
            if (dmtTextView != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(tabInfo.getTabName());
                sb.append('(');
                sb.append(tabInfo.getTabCount());
                sb.append(')');
                dmtTextView.setText(StringBuilderCache.release(sb));
            }
            if (i == i2) {
                DmtTextView dmtTextView2 = holder.a;
                if (dmtTextView2 != null) {
                    dmtTextView2.setBackground(holder.b);
                }
                DmtTextView dmtTextView3 = holder.a;
                if (dmtTextView3 != null) {
                    dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(holder.itemView.getContext(), R.color.__res_0x7f06023a));
                    return;
                }
                return;
            }
            DmtTextView dmtTextView4 = holder.a;
            if (dmtTextView4 != null) {
                dmtTextView4.setBackground(holder.c);
            }
            DmtTextView dmtTextView5 = holder.a;
            if (dmtTextView5 == null) {
                return;
            }
            dmtTextView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(holder.itemView.getContext(), R.color.__res_0x7f06023b));
        }
    }
}
