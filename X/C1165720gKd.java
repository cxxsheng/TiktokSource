package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.adapter.viewholder.SearchHistoryLinesViewHolder;
import com.ss.android.ugc.aweme.discover.model.SearchHistory;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gKd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1165720gKd extends AbstractC1018040cUR<List<? extends Object>> {
    public C0BCT LIZ;

    @Override // X.AbstractC1018040cUR
    public final RecyclerView.ViewHolder LIZJ(ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i = SearchHistoryLinesViewHolder.d;
        C0BCT c0bct = this.LIZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d30f6, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new SearchHistoryLinesViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c0bct);
    }

    @Override // X.AbstractC1018040cUR
    public final boolean LIZ(int i, Object obj) {
        List list;
        List items = (List) obj;
        Intrinsics.checkNotNullParameter(items, "items");
        Object obj2 = items.get(i);
        if (obj2 instanceof List) {
            list = (List) obj2;
        } else {
            list = null;
        }
        if (list == null || CollectionUtils.isEmpty(list) || !(list.get(0) instanceof SearchHistory)) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1018040cUR
    public final void LIZIZ(int i, RecyclerView.ViewHolder holder, Object obj, List payloads) {
        List items = (List) obj;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Object obj2 = items.get(i);
        SearchHistoryLinesViewHolder searchHistoryLinesViewHolder = (SearchHistoryLinesViewHolder) holder;
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.List<com.ss.android.ugc.aweme.discover.model.SearchHistory>");
        List<? extends SearchHistory> list = (List) obj2;
        searchHistoryLinesViewHolder.getClass();
        Intrinsics.checkNotNullParameter(list, "list");
        searchHistoryLinesViewHolder.b = list;
        searchHistoryLinesViewHolder.c.setVisibility(8);
        searchHistoryLinesViewHolder.a.notifyDataSetChanged();
    }
}
