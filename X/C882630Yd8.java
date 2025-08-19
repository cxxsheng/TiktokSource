package X;

import Y.ACListenerS58S0100000_21;
import Y.AObjectS115S0000000_21;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.discover.mob.ISearchContext;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchObserver;
import com.ss.android.ugc.aweme.discover.model.SearchStateListener;
import com.ss.android.ugc.aweme.discover.model.SearchStateViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea;
import com.ss.android.ugc.aweme.flowfeed.utils.v;
import com.ss.android.ugc.aweme.search.components.absettings.SearchAutoPlayAlgorithmExperiment;
import com.ss.android.ugc.aweme.search.components.media.SearchHittingArea;
import com.ss.android.ugc.aweme.search.delegates.SearchScrollStateManager;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yd8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C882630Yd8 extends AbstractC1328450kZ6 implements C0Y8V, InterfaceC1017870cUA {
    public final String B;
    public final InterfaceC1477705jg C;
    public final C1017830cU6 D;
    public final InterfaceC869940Xxl E;
    public final SearchScrollStateManager F;
    public final int G;
    public final InterfaceC872300Y3t H;
    public SearchResultParam I;

    /* renamed from: J, reason: collision with root package name */
    public final C882640Yd9 f2614J;
    public final C882710YdG K;
    public final C1017830cU6 L;
    public final SearchIntermediateViewModel M;
    public C884720YgV N;

    @Override // X.InterfaceC1017870cUA
    public final void LJJIJ() {
    }

    @Override // X.C0YJ2
    public final void onStop() {
    }

    @Override // X.InterfaceC1017870cUA
    public final List LLJZ() {
        return this.mItems;
    }

    @Override // X.C0Y8V, X.C0YJ2
    public final void onDestroy() {
        SearchScrollStateManager searchScrollStateManager = this.F;
        if (searchScrollStateManager != null) {
            searchScrollStateManager.LIZ();
        }
    }

    @Override // X.C0Y8V, X.C0YJ2
    public final void onPause() {
        C882640Yd9 c882640Yd9 = this.f2614J;
        if (c882640Yd9 != null) {
            c882640Yd9.LJII();
        }
    }

    @Override // X.C0Y8V, X.C0YJ2
    public final void onResume() {
        SearchIntermediateViewModel searchIntermediateViewModel = this.M;
        if (searchIntermediateViewModel != null && searchIntermediateViewModel.yl1() != null && this.M.yl1().getValue().intValue() != 0) {
            return;
        }
        LLLZL(true);
    }

    @Override // X.AbstractC1334170kiK
    public final int LLLLIL(View view) {
        super.LLLLIL(view);
        return (int) UIUtils.dip2Px(view.getContext(), 95.0f);
    }

    @Override // X.AbstractC1334170kiK
    public final void LLLLLLLLL(DmtStatusView dmtStatusView) {
        dmtStatusView.setPadding(0, 0, 0, (int) UIUtils.dip2Px(dmtStatusView.getContext(), 40.5f));
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        recyclerView.getLayoutManager();
        C882710YdG c882710YdG = this.K;
        if (c882710YdG != null) {
            recyclerView.addOnScrollListener(c882710YdG.LIZIZ);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        super.onDetachedFromRecyclerView(recyclerView);
        C882710YdG c882710YdG = this.K;
        if (c882710YdG != null && recyclerView != null) {
            recyclerView.removeOnScrollListener(c882710YdG.LIZIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void setData(List<Aweme> list) {
        C884720YgV c884720YgV = this.N;
        if (c884720YgV != null) {
            c884720YgV.LJFF = Integer.MIN_VALUE;
        }
        C882640Yd9 c882640Yd9 = this.f2614J;
        if (c882640Yd9 != null) {
            c882640Yd9.LJII = true;
            c882640Yd9.LJIIIIZZ = -1;
            c882640Yd9.LJIIJJI = -1;
        }
        super.setData(list);
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        List<T> list;
        int basicItemViewType = super.getBasicItemViewType(i);
        if (basicItemViewType == 0 && (list = this.mItems) != 0) {
            if (this.x != null) {
                i--;
            }
            int awemeType = ((Aweme) list.get(i)).getAwemeType();
            if (awemeType == -10) {
                return -10;
            }
            if (awemeType == -11) {
                return -11;
            }
        }
        return basicItemViewType;
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup viewGroup) {
        RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder = super.onCreateFooterViewHolder(viewGroup);
        if (this.G == 28) {
            DmtStatusView dmtStatusView = (DmtStatusView) viewHolderOnCreateFooterViewHolder.itemView;
            DmtStatusView.Builder builderNewBuilder = dmtStatusView.newBuilder();
            builderNewBuilder.setEmptyView(new View(dmtStatusView.getContext()));
            dmtStatusView.setBuilder(builderNewBuilder);
        }
        return viewHolderOnCreateFooterViewHolder;
    }

    @Override // X.AbstractC1328450kZ6, X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewDetachedFromWindow(viewHolder);
        if (viewHolder instanceof InterfaceC869950Xxm) {
            C1184410gom.LIZJ(viewHolder.itemView);
        }
        if (viewHolder instanceof C0YBY) {
            ((C0YBY) viewHolder).onViewDetachedFromWindow();
        } else if (viewHolder instanceof ViewOnClickListenerC873870Y9u) {
            ((ViewOnClickListenerC873870Y9u) viewHolder).x = false;
        }
        C882640Yd9 c882640Yd9 = this.f2614J;
        if (c882640Yd9 != null && (viewHolder instanceof ViewOnClickListenerC873870Y9u)) {
            C874210YBc c874210YBc = ((ViewOnClickListenerC873870Y9u) viewHolder).C;
            if (c874210YBc != null) {
                c874210YBc.LJIIIZ();
                c874210YBc.h = null;
            }
            c882640Yd9.LIZIZ.remove(c874210YBc);
            c874210YBc.LJIIIZ();
        }
    }

    public final void LLLZL(boolean z) {
        SearchIntermediateViewModel searchIntermediateViewModel;
        boolean z2;
        C882640Yd9 c882640Yd9;
        boolean z3;
        C1017830cU6 c1017830cU6 = this.L;
        if (c1017830cU6 != null && c1017830cU6.getFragment() != null && this.L.f != null && (searchIntermediateViewModel = this.M) != null) {
            Integer value = searchIntermediateViewModel.tl1().getValue();
            if (value != null && value.intValue() == C1165780gKj.LIZJ) {
                z2 = true;
            } else {
                z2 = false;
            }
            int itemCount = getItemCount();
            for (int i = 0; i < itemCount; i++) {
                Object objFindViewHolderForAdapterPosition = this.L.f.findViewHolderForAdapterPosition(i);
                if (objFindViewHolderForAdapterPosition != null && (objFindViewHolderForAdapterPosition instanceof InterfaceC880830YaE)) {
                    InterfaceC880830YaE interfaceC880830YaE = (InterfaceC880830YaE) objFindViewHolderForAdapterPosition;
                    if (z && z2) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    interfaceC880830YaE.LLLII(z3);
                }
            }
            if (z && z2 && this.L.getFragment().getUserVisibleHint() && (c882640Yd9 = this.f2614J) != null) {
                c882640Yd9.LJIIL();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1328450kZ6, X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        C1017830cU6 c1017830cU6;
        InterfaceC869940Xxl interfaceC869940Xxl;
        super.onViewAttachedToWindow(viewHolder);
        if (viewHolder instanceof InterfaceC869950Xxm) {
            C1184410gom.LIZIZ(viewHolder.itemView, ((InterfaceC869950Xxm) viewHolder).LJJJIL());
        }
        if (viewHolder.getItemViewType() == 0 && (c1017830cU6 = this.D) != null && c1017830cU6.getUserVisibleHint() && (interfaceC869940Xxl = this.E) != null) {
            interfaceC869940Xxl.LJFF(viewHolder);
        }
        boolean z = true;
        if (viewHolder instanceof C0YBY) {
            C0YBY c0yby = (C0YBY) viewHolder;
            c0yby.LJJIL();
            c0yby.onViewAttachedToWindow();
        } else if (viewHolder instanceof ViewOnClickListenerC873870Y9u) {
            ViewOnClickListenerC873870Y9u viewOnClickListenerC873870Y9u = (ViewOnClickListenerC873870Y9u) viewHolder;
            if (viewOnClickListenerC873870Y9u.f2552t) {
                Task.callInBackground(new C0Y15(viewOnClickListenerC873870Y9u, viewOnClickListenerC873870Y9u.getAdapterPosition()));
            }
            viewOnClickListenerC873870Y9u.onViewAttachedToWindow();
        } else if (viewHolder instanceof C882690YdE) {
            Task.callInBackground(new C0YC2(this, z));
        }
        if (getItemViewType(viewHolder.getLayoutPosition()) == 10000 && this.G == 15) {
            ViewGroup.LayoutParams layoutParams = viewHolder.itemView.getLayoutParams();
            if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
                ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(true);
            }
        }
        C882640Yd9 c882640Yd9 = this.f2614J;
        if (c882640Yd9 != null && (viewHolder instanceof ViewOnClickListenerC873870Y9u)) {
            c882640Yd9.LJIIJJI(((ViewOnClickListenerC873870Y9u) viewHolder).C);
        }
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String str;
        int i2;
        C10702040j c10702040j;
        int itemViewType = getItemViewType(i);
        if (itemViewType == -10) {
            String keyword = this.I.getKeyword();
            viewHolder.getClass();
            Intrinsics.checkNotNullParameter(keyword, "keyword");
            View view = viewHolder.itemView;
            if ((view instanceof C10702040j) && (c10702040j = (C10702040j) view) != null) {
                c10702040j.LIZ(keyword);
                return;
            }
            return;
        }
        if (itemViewType == -11) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder.itemView, R.id.b0w);
            if (C0Z8X.LIZ(viewHolder.itemView.getContext())) {
                str = C888050Yls.LIZ;
            } else {
                str = C888060Ylt.LIZ;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(C887680YlH.LIZ(str));
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder.itemView, R.id.vm3);
            if (ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
                i2 = R.string.__res_0x7f11790a;
            } else {
                i2 = R.string.__res_0x7f11790b;
            }
            textView.setText(i2);
            return;
        }
        super.onBindBasicViewHolder(viewHolder, i);
    }

    public static ItemMobParam LLLZIL(int i, Aweme aweme) {
        String str;
        String str2;
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
        String str3 = "";
        if (iSearchCommonMobParamProviderLIZ == null) {
            str = "";
            str2 = "";
        } else {
            str = iSearchCommonMobParamProviderLIZ.LIZ().LIZ;
            str2 = iSearchCommonMobParamProviderLIZ.LIZ().LIZIZ;
            iSearchCommonMobParamProviderLIZ.LJJIJIIJIL();
        }
        String requestId = aweme.getRequestId();
        if (TextUtils.isEmpty(requestId)) {
            HashMap map = new HashMap();
            map.put("position", String.valueOf(i));
            map.put("searchid", str);
            Ensure.ensureNotReachHere("SearchCellFeedAdapter newItemMobParam implid null", map);
        } else {
            str3 = requestId;
        }
        new LogPbBean().setImprId(str3);
        String strLJFF = C1972707hK.LIZ.LJFF(str3);
        C0Y5X.LIZ.getClass();
        String strLIZ = C0YEU.LIZ(4);
        ISearchContext.LIZ.getClass();
        String strLIZ2 = C0YET.LIZ(4);
        ItemMobParam.LJLIL.getClass();
        ItemMobParam itemMobParam = new ItemMobParam();
        itemMobParam.LJII = "search_result";
        itemMobParam.LIZ = false;
        itemMobParam.LJIIZILJ(str);
        itemMobParam.LJIIJ(str3);
        itemMobParam.LJIILL(strLJFF);
        itemMobParam.LJIIZILJ = i;
        itemMobParam.LJIJ(str2);
        itemMobParam.LIZIZ = 4;
        itemMobParam.LJJ(strLIZ);
        itemMobParam.LJIJI(strLIZ2);
        itemMobParam.LJIL = new AObjectS115S0000000_21(1);
        return itemMobParam;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1331840keZ
    public final void LLLLZLL(int i, RecyclerView.ViewHolder viewHolder) {
        C884720YgV c884720YgV;
        try {
            List<T> list = this.mItems;
            if (list == 0) {
                if (c884720YgV != null) {
                    return;
                } else {
                    return;
                }
            }
            if (viewHolder instanceof InterfaceC869950Xxm) {
                ((InterfaceC869950Xxm) viewHolder).LJJII(LLLZIL(i, (Aweme) list.get(i)));
            }
            int i2 = this.G;
            boolean z = false;
            if (i2 != 9 && i2 != 16) {
                if (i2 == 15) {
                    ((ViewOnClickListenerC873870Y9u) viewHolder).w = this.I;
                    ((ViewOnClickListenerC873870Y9u) viewHolder).x2(i, (Aweme) list.get(i), true);
                } else if (i2 == 28) {
                    C0YBY c0yby = (C0YBY) viewHolder;
                    SearchResultParam searchResultParam = this.I;
                    Aweme aweme = (Aweme) list.get(i);
                    C1017830cU6 c1017830cU6 = this.D;
                    if (c1017830cU6 == null || c1017830cU6.getUserVisibleHint()) {
                        z = true;
                    }
                    c0yby.x2(searchResultParam, aweme, i, z);
                }
            } else {
                C0YBY c0yby2 = (C0YBY) viewHolder;
                SearchResultParam searchResultParam2 = this.I;
                Aweme aweme2 = (Aweme) list.get(i);
                C1017830cU6 c1017830cU62 = this.D;
                if (c1017830cU62 == null || c1017830cU62.getUserVisibleHint()) {
                    z = true;
                }
                c0yby2.x2(searchResultParam2, aweme2, i, z);
            }
            C884720YgV c884720YgV2 = this.N;
            if (c884720YgV2 != null) {
                c884720YgV2.LIZ(i, getBasicItemCount());
            }
        } finally {
            c884720YgV = this.N;
            if (c884720YgV != null) {
                c884720YgV.LIZ(i, getBasicItemCount());
            }
        }
    }

    @Override // X.AbstractC1331840keZ
    public final RecyclerView.ViewHolder LLLLZLLIL(int i, ViewGroup viewGroup) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        boolean z;
        int i2 = this.G;
        if (i2 != 9 && i2 != 16) {
            if (i2 == 15) {
                ViewOnClickListenerC873870Y9u viewOnClickListenerC873870Y9u = new ViewOnClickListenerC873870Y9u(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d3057, viewGroup, false), this.C);
                if (!C015K.LIZ()) {
                    viewOnClickListenerC873870Y9u.v = false;
                    return viewOnClickListenerC873870Y9u;
                }
                viewOnClickListenerC873870Y9u.v = true;
                viewOnClickListenerC873870Y9u.A2(this.H);
                viewOnClickListenerC873870Y9u.u = false;
                viewOnClickListenerC873870Y9u.B = null;
                return viewOnClickListenerC873870Y9u;
            }
            if (i2 != 28) {
                return null;
            }
            if (i == -10) {
                final C10702040j c10702040j = new C10702040j(viewGroup.getContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c10702040j, new ACListenerS58S0100000_21(this, 15));
                return new RecyclerView.ViewHolder(c10702040j) { // from class: X.0YdE
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(c10702040j);
                        Intrinsics.checkNotNullParameter(c10702040j, "itemView");
                    }
                };
            }
            if (i == -11) {
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d30c4, viewGroup, false);
                return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2) { // from class: X.0YdF
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "itemView");
                    }
                };
            }
            C0YBY c0yby = new C0YBY(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d306f, viewGroup, false), this.B, this.C, false, null);
            c0yby.w = this.G;
            return c0yby;
        }
        if (ABManager.getInstance().getIntValue(true, "video_search_show_style", 31744, 0) == 1) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d3071, viewGroup, false);
        } else if (ABManager.getInstance().getIntValue(true, "video_search_show_style", 31744, 0) == 2) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d3072, viewGroup, false);
        } else if (ABManager.getInstance().getIntValue(true, "video_search_show_style", 31744, 0) == 4) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d3073, viewGroup, false);
        } else if (ABManager.getInstance().getIntValue(true, "video_search_show_style", 31744, 0) == 5) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d3074, viewGroup, false);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d306f, viewGroup, false);
        }
        if (this.G == 9) {
            z = true;
        } else {
            z = false;
        }
        C0YBY c0yby2 = new C0YBY(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.B, this.C, z, null);
        c0yby2.w = this.G;
        return c0yby2;
    }

    public C882630Yd8(C1017830cU6 c1017830cU6, String str, InterfaceC1477705jg interfaceC1477705jg, InterfaceC869940Xxl interfaceC869940Xxl, int i, InterfaceC872300Y3t interfaceC872300Y3t, SearchResultParam searchResultParam) {
        IHittingArea vVar;
        this.B = str;
        this.C = interfaceC1477705jg;
        this.D = c1017830cU6;
        this.E = interfaceC869940Xxl;
        this.G = i;
        this.H = interfaceC872300Y3t;
        this.I = searchResultParam;
        SearchScrollStateManager searchScrollStateManager = new SearchScrollStateManager(c1017830cU6.f, null, null);
        this.F = searchScrollStateManager;
        if (SearchAutoPlayAlgorithmExperiment.LIZ()) {
            vVar = new SearchHittingArea(c1017830cU6.f, searchScrollStateManager);
        } else {
            vVar = new v(c1017830cU6.f, searchScrollStateManager);
        }
        searchScrollStateManager.LJII = vVar;
        this.L = c1017830cU6;
        if (C015K.LIZ()) {
            this.f2614J = new C882640Yd9(c1017830cU6.f);
            this.K = new C882710YdG();
            MutableLiveData<Integer> mutableLiveData = SearchStateViewModel.Yk1((FragmentActivity) c1017830cU6.getActivity()).searchState;
            Fragment fragment = c1017830cU6.getFragment();
            SearchObserver searchObserver = new SearchObserver();
            searchObserver.LIZ(new SearchStateListener() { // from class: X.0YdB
                @Override // com.ss.android.ugc.aweme.discover.model.SearchStateListener
                public final /* synthetic */ void LIZIZ() {
                    SearchStateListener.CC.$default$onPageHidden(this);
                }

                @Override // com.ss.android.ugc.aweme.discover.model.SearchStateListener
                public final /* synthetic */ void onPageResume() {
                    SearchStateListener.CC.$default$onPageResume(this);
                }

                @Override // com.ss.android.ugc.aweme.discover.model.SearchStateListener
                public final void LIZ(boolean z) {
                    this.LIZ.LLLZL(z);
                }
            });
            mutableLiveData.observe(fragment, searchObserver);
            this.M = SearchIntermediateViewModel.Yk1((FragmentActivity) c1017830cU6.getActivity());
        }
        this.z = new GridLayoutManager.SpanSizeLookup() { // from class: X.0YdD
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i2) {
                int itemViewType = this.LIZ.getItemViewType(i2);
                if (itemViewType != -10 && itemViewType != -11) {
                    return 1;
                }
                return 2;
            }
        };
    }
}
