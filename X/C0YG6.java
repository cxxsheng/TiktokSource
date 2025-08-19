package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.super_brand.holder.SearchAdCommodityBrandGoodListViewHolder;
import com.ss.android.ugc.aweme.super_brand.holder.SearchAdCommodityBrandVideoViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YG6, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YG6 implements InterfaceC876950YLq {
    public RecyclerView.ViewHolder LIZ;

    @Override // X.InterfaceC876950YLq
    public final void LIZJ(AbstractC1023460cdB<?, ?> awemeModel) {
        SearchAdCommodityBrandVideoViewHolder searchAdCommodityBrandVideoViewHolder;
        Intrinsics.checkNotNullParameter(awemeModel, "awemeModel");
        RecyclerView.ViewHolder viewHolder = this.LIZ;
        if ((viewHolder instanceof SearchAdCommodityBrandVideoViewHolder) && (viewHolder instanceof SearchAdCommodityBrandVideoViewHolder) && (searchAdCommodityBrandVideoViewHolder = (SearchAdCommodityBrandVideoViewHolder) viewHolder) != null) {
            searchAdCommodityBrandVideoViewHolder.f = awemeModel;
        }
    }

    @Override // X.InterfaceC876950YLq
    public final RecyclerView.ViewHolder LIZ(final ViewGroup parent, InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, AbstractC1023460cdB baseListModel) throws Throwable {
        RecyclerView.ViewHolder searchAdCommodityBrandVideoViewHolder;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(baseListModel, "baseListModel");
        int i = SearchAdCommodityBrandVideoViewHolder.k;
        if (!(interfaceC872300Y3t instanceof InterfaceC872300Y3t)) {
            interfaceC872300Y3t = null;
        }
        if (!(a0Var instanceof a0)) {
            a0Var = null;
        }
        if (interfaceC872300Y3t == null) {
            searchAdCommodityBrandVideoViewHolder = new RecyclerView.ViewHolder(parent) { // from class: X.0YG7
            };
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0604, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            searchAdCommodityBrandVideoViewHolder = new SearchAdCommodityBrandVideoViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, interfaceC872300Y3t, a0Var, baseListModel);
        }
        this.LIZ = searchAdCommodityBrandVideoViewHolder;
        Intrinsics.checkNotNull(searchAdCommodityBrandVideoViewHolder);
        return searchAdCommodityBrandVideoViewHolder;
    }

    @Override // X.InterfaceC876950YLq
    public final C0Y6Z LIZIZ(ViewGroup parent, int i, boolean z, String searchEnterFrom) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(searchEnterFrom, "searchEnterFrom");
        if (i != 17) {
            if (i != 23) {
                int i2 = SearchAdCommodityBrandGoodListViewHolder.k;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0600, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new SearchAdCommodityBrandGoodListViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, z);
            }
            int i3 = C0YGD.f;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0603, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
            return new C0YGD(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, z);
        }
        int i4 = C0YGG.q;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0605, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
        return new C0YGG(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, searchEnterFrom);
    }
}
