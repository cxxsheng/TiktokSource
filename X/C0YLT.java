package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.search.experiment.SearchAdCommodityBrandExperiment;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment;
import com.ss.android.ugc.aweme.discover.commodity.holder.SearchCommodityCouponIndustryViewHolder;
import com.ss.android.ugc.aweme.discover.commodity.holder.SearchCommodityCouponViewHolder;
import com.ss.android.ugc.aweme.discover.commodity.holder.SearchCommodityFeedBoxBannerViewHolder;
import com.ss.android.ugc.aweme.discover.commodity.holder.SearchCommodityRelatedWordsViewHolder;
import com.ss.android.ugc.aweme.discover.commodity.holder.commercialize.SearchAdCommodityBrandGoodListViewHolder;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.SearchLiveCommodityDoubleViewHolder;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.SearchLiveCommoditySingleCardViewHolder;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.SearchLiveCommoditySingleViewHolder;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.user.common.SearchCommodityUserViewHolder;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.filter.FilterViewHolder;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YLT, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YLT {
    public static final C0YLT LIZ = new C0YLT();

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(RecyclerView.ViewHolder holder, C0YM0 c0ym0) {
        StaggeredGridLayoutManager.LayoutParams layoutParams;
        StaggeredGridLayoutManager.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C879820YWr) {
            ViewGroup.LayoutParams layoutParams3 = holder.itemView.getLayoutParams();
            if ((layoutParams3 instanceof StaggeredGridLayoutManager.LayoutParams) && (layoutParams2 = (StaggeredGridLayoutManager.LayoutParams) layoutParams3) != null) {
                layoutParams2.setFullSpan(true);
            }
        }
        if (holder instanceof InterfaceC877010YLw) {
            if (c0ym0 != null) {
                if (!c0ym0.LIZ()) {
                    c0ym0.reportMobPosition(holder.getAdapterPosition());
                    ((InterfaceC877010YLw) holder).LJJIL();
                }
            } else {
                ((InterfaceC877010YLw) holder).LJJIL();
            }
        }
        if (holder instanceof InterfaceC872890Y6a) {
            ViewGroup.LayoutParams layoutParams4 = holder.itemView.getLayoutParams();
            if ((layoutParams4 instanceof StaggeredGridLayoutManager.LayoutParams) && (layoutParams = (StaggeredGridLayoutManager.LayoutParams) layoutParams4) != null) {
                layoutParams.setFullSpan(true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LIZ(RecyclerView.ViewHolder holder, int i, List mItems, SearchGridCommodityFragment fragment, Function2 newItemMobParam, SearchResultParam mSearchResultParam, Function1 getRealPosition, boolean z) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(mItems, "mItems");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(newItemMobParam, "newItemMobParam");
        Intrinsics.checkNotNullParameter(mSearchResultParam, "mSearchResultParam");
        Intrinsics.checkNotNullParameter(getRealPosition, "getRealPosition");
        if (holder instanceof FilterViewHolder) {
            SearchAggregateCommodity searchAggregateCommodity = (SearchAggregateCommodity) mItems.get(i);
            if (searchAggregateCommodity != null) {
                C1187770guC.LIZIZ(fragment).o.put(ItemMobParam.class, newItemMobParam.invoke(searchAggregateCommodity, getRealPosition.invoke(Integer.valueOf(i))));
                C0YJO c0yjo = (C0YJO) holder;
                c0yjo.LJJII((ItemMobParam) newItemMobParam.invoke(searchAggregateCommodity, getRealPosition.invoke(Integer.valueOf(i))));
                c0yjo.v = mSearchResultParam;
                c0yjo.s2(searchAggregateCommodity, i);
                return true;
            }
            return true;
        }
        if (holder instanceof InterfaceC877010YLw) {
            if (holder instanceof InterfaceC869950Xxm) {
                ((InterfaceC869950Xxm) holder).LJJII((ItemMobParam) newItemMobParam.invoke(mItems.get(i), getRealPosition.invoke(Integer.valueOf(i))));
            }
            InterfaceC877010YLw interfaceC877010YLw = (InterfaceC877010YLw) holder;
            interfaceC877010YLw.LLIILII(mSearchResultParam);
            interfaceC877010YLw.LJLZ("ec_result", ((Number) getRealPosition.invoke(Integer.valueOf(i))).intValue(), (SearchAggregateCommodity) mItems.get(i));
            return true;
        }
        if (holder instanceof C879820YWr) {
            if (holder instanceof InterfaceC869950Xxm) {
                ((AbsSearchViewHolder) holder).LJJII((ItemMobParam) newItemMobParam.invoke(mItems.get(i), getRealPosition.invoke(Integer.valueOf(i))));
            }
            ((C879820YWr) holder).s2((SearchAggregateCommodity) mItems.get(i));
            return true;
        }
        return false;
    }

    public final AbsSearchViewHolder LIZIZ(RecyclerView parent, int i, InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, InterfaceC2295641Emd interfaceC2295641Emd, Function2 function2, SearchGridCommodityFragment fragment, String searchEnterFrom, InterfaceC876570YKe adapter) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(searchEnterFrom, "searchEnterFrom");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        if (!(interfaceC872300Y3t instanceof InterfaceC872300Y3t) || !(a0Var instanceof a0) || !(interfaceC2295641Emd instanceof C0Y11)) {
            return null;
        }
        if (i != 903) {
            if (i != 910) {
                if (i != 940) {
                    if (i != 942) {
                        if (i != 950) {
                            if (i != 9999) {
                                if (i != 906) {
                                    if (i != 907) {
                                        switch (i) {
                                            case 920:
                                                int i2 = C879820YWr.y;
                                                return C876930YLo.LIZ(parent, fragment, null);
                                            case 921:
                                                int i3 = C876810YLc.L;
                                                return C876850YLg.LIZ(parent, fragment, interfaceC872300Y3t, (C0Y11) interfaceC2295641Emd, a0Var, adapter.getBtmPageId(), function2);
                                            case 922:
                                                int i4 = C0YJT.T;
                                                return C0YLN.LIZ(parent, fragment, interfaceC872300Y3t, (C0Y11) interfaceC2295641Emd, a0Var, adapter.getBtmPageId(), function2);
                                            case 923:
                                                int i5 = SearchCommodityRelatedWordsViewHolder.E;
                                                return C984603mL.LIZ(parent);
                                            case 924:
                                                int i6 = C877360YNf.C;
                                                return C978203lJ.LIZ(parent);
                                            default:
                                                switch (i) {
                                                    case 934:
                                                        int i7 = SearchLiveCommoditySingleViewHolder.R;
                                                        return C0YLJ.LIZ(parent, interfaceC872300Y3t, (C0Y11) interfaceC2295641Emd, a0Var, function2, fragment, Boolean.FALSE, adapter.getBtmPageId());
                                                    case 935:
                                                        int i8 = C0YK9.I;
                                                        return C0YKK.LIZ(parent, fragment, interfaceC872300Y3t, (C0Y11) interfaceC2295641Emd, a0Var, adapter.getBtmPageId(), function2);
                                                    case 936:
                                                        int i9 = C0YK8.Z;
                                                        return C0YKH.LIZ(parent, null, null, null, null, null, fragment.getLifecycle(), fragment, adapter.getBtmPageId(), 62);
                                                    case 937:
                                                        int i10 = SearchLiveCommoditySingleCardViewHolder.u;
                                                        return C876490YJw.LIZ(parent, interfaceC872300Y3t, (C0Y11) interfaceC2295641Emd, a0Var, function2);
                                                    default:
                                                        switch (i) {
                                                            case 953:
                                                                if (!SearchAdCommodityBrandExperiment.LIZ()) {
                                                                    int i11 = C0YGF.z;
                                                                    return C0YLQ.LIZ(parent, interfaceC872300Y3t, "", function2);
                                                                }
                                                                break;
                                                            case 954:
                                                                int i12 = C875450YFw.x;
                                                                return C0YLP.LIZ(parent, interfaceC872300Y3t, (C0Y11) interfaceC2295641Emd, a0Var, function2);
                                                            case 955:
                                                                int i13 = C877370YNg.f2595J;
                                                                return C978403lL.LIZ(parent);
                                                            case 956:
                                                                int i14 = C877380YNh.B;
                                                                return C978003lH.LIZ(parent);
                                                            case 957:
                                                                int i15 = SearchCommodityCouponViewHolder.S;
                                                                Lifecycle lifecycle = fragment.getLifecycle();
                                                                Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                                                                return SearchCommodityCouponViewHolder.Companion.LIZ(parent, lifecycle);
                                                            case 958:
                                                                int i16 = SearchCommodityCouponIndustryViewHolder.K;
                                                                return SearchCommodityCouponIndustryViewHolder.Companion.LIZ(parent, fragment);
                                                            case 959:
                                                                int i17 = C876390YJm.D;
                                                                String btmPageId = adapter.getBtmPageId();
                                                                ISearchBusinessService.LIZ.getClass();
                                                                return new C876390YJm(null, btmPageId, C877210YMq.LIZ().LJJJJJ(R.layout.__res_0x7f0d3163, parent));
                                                            case 960:
                                                                int i18 = C876800YLb.M;
                                                                return C876790YLa.LIZ(parent, fragment, interfaceC872300Y3t, (C0Y11) interfaceC2295641Emd, a0Var, adapter.getBtmPageId(), function2);
                                                            case 961:
                                                                int i19 = C0YJY.U;
                                                                return C0YLK.LIZ(parent, fragment, interfaceC872300Y3t, (C0Y11) interfaceC2295641Emd, a0Var, adapter.getBtmPageId(), function2);
                                                            case 962:
                                                                int i20 = C0YG0.f2571J;
                                                                return C0YLY.LIZ(parent, interfaceC872300Y3t);
                                                            case 963:
                                                                int i21 = C0YGZ.H;
                                                                return C0YLW.LIZ(parent, interfaceC872300Y3t, searchEnterFrom);
                                                            default:
                                                                switch (i) {
                                                                    case 965:
                                                                        int i22 = C875420YFt.x;
                                                                        return C0YLO.LIZ(parent, interfaceC872300Y3t, (C0Y11) interfaceC2295641Emd, a0Var, function2);
                                                                    case 966:
                                                                        int i23 = C0YK7.V0;
                                                                        return C0YL2.LIZ(parent, interfaceC872300Y3t, a0Var, (C0Y11) interfaceC2295641Emd, function2, adapter, null, fragment, adapter.getBtmPageId(), 64);
                                                                    case 967:
                                                                        int i24 = C0YK8.Z;
                                                                        return C0YKH.LIZ(parent, interfaceC872300Y3t, a0Var, (C0Y11) interfaceC2295641Emd, function2, adapter, null, fragment, adapter.getBtmPageId(), 64);
                                                                    case 968:
                                                                        int i25 = C876960YLr.W;
                                                                        int i26 = SearchCommodityFeedBoxBannerViewHolder.V;
                                                                        return new C876960YLr(C828360WUt.LIZ(parent), fragment, null);
                                                                    case 969:
                                                                        int i27 = C876980YLt.W;
                                                                        int i28 = SearchCommodityFeedBoxBannerViewHolder.V;
                                                                        return new C876980YLt(C828360WUt.LIZ(parent), fragment, null);
                                                                    case 970:
                                                                        int i29 = C876970YLs.W;
                                                                        int i30 = SearchCommodityFeedBoxBannerViewHolder.V;
                                                                        return new C876970YLs(fragment, C828360WUt.LIZ(parent));
                                                                    case 971:
                                                                        int i31 = C876990YLu.W;
                                                                        int i32 = SearchCommodityFeedBoxBannerViewHolder.V;
                                                                        return new C876990YLu(fragment, C828360WUt.LIZ(parent));
                                                                    default:
                                                                        switch (i) {
                                                                            case 974:
                                                                                int i33 = C0ZAJ.i;
                                                                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2f52, parent, false);
                                                                                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                                                                                break;
                                                                            case 975:
                                                                                int i34 = C0YKB.P;
                                                                                C0Y11 c0y11 = (C0Y11) interfaceC2295641Emd;
                                                                                String btmPageId2 = adapter.getBtmPageId();
                                                                                ISearchBusinessService.LIZ.getClass();
                                                                                ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
                                                                                if (iSearchBusinessServiceLIZIZ == null || (view = iSearchBusinessServiceLIZIZ.LJJJJJ(R.layout.__res_0x7f0d2f5a, parent)) == null) {
                                                                                    View view = new View(parent.getContext());
                                                                                }
                                                                                break;
                                                                            case 976:
                                                                                int i35 = C0YKA.Q;
                                                                                String btmPageId3 = adapter.getBtmPageId();
                                                                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2f48, parent, false);
                                                                                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
                                                                                break;
                                                                            case 977:
                                                                                int i36 = SearchLiveCommoditySingleViewHolder.R;
                                                                                break;
                                                                            case 978:
                                                                                int i37 = SearchLiveCommodityDoubleViewHolder.Q;
                                                                                break;
                                                                        }
                                                                        return null;
                                                                }
                                                        }
                                                }
                                        }
                                    } else {
                                        int i38 = SearchLiveCommodityDoubleViewHolder.Q;
                                        return C0YLI.LIZ(parent, interfaceC872300Y3t, (C0Y11) interfaceC2295641Emd, a0Var, function2, fragment, Boolean.FALSE, adapter.getBtmPageId());
                                    }
                                } else {
                                    int i39 = C0YKC.H;
                                    return C0YL1.LIZ(parent, fragment, interfaceC872300Y3t, (C0Y11) interfaceC2295641Emd, a0Var, adapter.getBtmPageId(), function2);
                                }
                            } else {
                                return new FilterViewHolder(fragment);
                            }
                        }
                    } else if (!SearchAdCommodityBrandExperiment.LIZ()) {
                        int i40 = SearchAdCommodityBrandGoodListViewHolder.E;
                        return C0YLX.LIZ(parent, interfaceC872300Y3t, function2);
                    }
                } else if (!SearchAdCommodityBrandExperiment.LIZ()) {
                    int i41 = C0YGP.K;
                    return C0YLV.LIZ(parent, interfaceC872300Y3t, searchEnterFrom, function2);
                }
                return null;
            }
            int i42 = SearchCommodityUserViewHolder.N;
            return C0YLM.LIZ(parent, a0Var, interfaceC872300Y3t, (C0Y11) interfaceC2295641Emd, function2, adapter.getBtmPageId());
        }
        int i43 = C0YK7.V0;
        return C0YL2.LIZ(parent, null, null, null, null, null, fragment.getLifecycle(), fragment, adapter.getBtmPageId(), 62);
    }
}
