package X;

import Y.AObjectS115S0000000_21;
import Y.AObjectS501S0100000_21;
import Y.AObserverS251S0100000_21;
import Y.ARunnableS357S0100000_21;
import android.content.Context;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.method.MovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mob.ISearchContext;
import com.ss.android.ugc.aweme.discover.model.SearchAwemeFeed;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchObserver;
import com.ss.android.ugc.aweme.discover.model.SearchStateListener;
import com.ss.android.ugc.aweme.discover.model.SearchStateViewModel;
import com.ss.android.ugc.aweme.discover.preload.LightenImagePreLoadManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea;
import com.ss.android.ugc.aweme.flowfeed.utils.v;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.search.channelmob.ChannelLogData;
import com.ss.android.ugc.aweme.search.components.absettings.SearchAutoPlayAlgorithmExperiment;
import com.ss.android.ugc.aweme.search.components.media.SearchHittingArea;
import com.ss.android.ugc.aweme.search.delegates.SearchScrollStateManager;
import com.ss.android.ugc.aweme.search.filter.FilterOption;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.relatedword.SearchRecomWordModel;
import com.ss.android.ugc.aweme.search.viewholder.SearchGridRelatedWordsViewHolder;
import com.ss.android.ugc.aweme.utils.EmptySpannable;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YdH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C882720YdH extends AbstractC1331840keZ<SearchAwemeFeed> implements C0Y8V, InterfaceC1017870cUA {
    public final String B;
    public final InterfaceC1477705jg C;
    public final C1017840cU7 D;
    public final InterfaceC869940Xxl E;
    public final SearchScrollStateManager F;
    public final int G;
    public final InterfaceC872300Y3t H;
    public SearchResultParam I;

    /* renamed from: J, reason: collision with root package name */
    public final C882640Yd9 f2615J;
    public final C882710YdG K;
    public final C1017840cU7 L;
    public final SearchIntermediateViewModel M;
    public C882740YdJ<SearchAwemeFeed, C0YQN, C0YQO> N;

    /* renamed from: O, reason: collision with root package name */
    public final C0YQN f2616O = new C0YQN();
    public final SearchRecomWordModel P;
    public boolean Q;
    public final TransmitHandler R;
    public C884720YgV S;
    public C882800YdP T;
    public MutableLiveData<C1175280ga3> U;

    @Override // X.InterfaceC1017870cUA
    public final void LJJIJ() {
    }

    @Override // X.C0YJ2
    public void onStop() {
    }

    @Override // X.InterfaceC1017870cUA
    public final List LLJZ() {
        return this.mItems;
    }

    @Override // X.C0Y8V, X.C0YJ2
    public void onDestroy() {
        SearchScrollStateManager searchScrollStateManager = this.F;
        if (searchScrollStateManager != null) {
            searchScrollStateManager.LIZ();
        }
    }

    @Override // X.C0Y8V, X.C0YJ2
    public void onPause() {
        C882640Yd9 c882640Yd9 = this.f2615J;
        if (c882640Yd9 != null) {
            c882640Yd9.LJII();
        }
    }

    public final TabFeedModel LLLZI() {
        FragmentActivity activity = this.L.getFragment().getActivity();
        if (activity == null) {
            return null;
        }
        return C1163990gHq.LIZ(activity).w40(this.D.s);
    }

    public final void LLLZL() {
        if (this.mItems == null) {
            return;
        }
        ((HashSet) this.P.d).clear();
        for (int i = 0; i < this.mItems.size(); i++) {
            if (C0YQP.LIZ((BaseFlowFeed) this.mItems.get(i))) {
                ((HashSet) this.P.d).add(Integer.valueOf(i));
            }
        }
    }

    @Override // X.C0Y8V, X.C0YJ2
    public void onResume() {
        SearchIntermediateViewModel searchIntermediateViewModel = this.M;
        if (searchIntermediateViewModel != null && searchIntermediateViewModel.yl1() != null && this.M.yl1().getValue().intValue() != 0) {
            return;
        }
        LLLZIL(true);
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

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        super.onDetachedFromRecyclerView(recyclerView);
        C882710YdG c882710YdG = this.K;
        if (c882710YdG != null && recyclerView != null) {
            recyclerView.removeOnScrollListener(c882710YdG.LIZIZ);
        }
        this.N.LIZ(recyclerView);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0011  */
    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LLLLZI(java.util.List<com.ss.android.ugc.aweme.discover.model.SearchAwemeFeed> r5) {
        /*
            r4 = this;
            X.0YdP r1 = r4.T
            r3 = 0
            if (r1 == 0) goto L11
            boolean r0 = r5.isEmpty()
            if (r0 == 0) goto L21
            r2 = -1
        Lc:
            int r1 = r1.LJIIJ
            r0 = 1
            if (r1 < r2) goto L12
        L11:
            r0 = 0
        L12:
            super.LLLLZI(r5)
            if (r0 == 0) goto L1d
            X.0YdP r1 = r4.T
            r0 = 0
            r1.LIZ(r0, r3)
        L1d:
            r4.LLLZL()
            return
        L21:
            int r2 = r5.size()
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C882720YdH.LLLLZI(java.util.List):void");
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public int getBasicItemViewType(int i) {
        int basicItemViewType = super.getBasicItemViewType(i);
        C882740YdJ<SearchAwemeFeed, C0YQN, C0YQO> c882740YdJ = this.N;
        List<T> items = this.mItems;
        c882740YdJ.getClass();
        Intrinsics.checkNotNullParameter(items, "items");
        int size = c882740YdJ.LIZJ.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                break;
            }
            if (c882740YdJ.LIZJ.valueAt(i2).LIZ(items.get(i), items, i)) {
                int iKeyAt = c882740YdJ.LIZJ.keyAt(i2);
                if (iKeyAt != -1) {
                    return iKeyAt;
                }
            } else {
                i2++;
            }
        }
        return basicItemViewType;
    }

    @Override // X.InterfaceC1017870cUA
    public final int LJIJ(String str) {
        boolean z;
        List<T> list;
        MutableLiveData<C1175280ga3> mutableLiveData = this.U;
        if (mutableLiveData != null && mutableLiveData.getValue() != null && this.U.getValue().LIZ == LLLZI() && this.U.getValue().LIZIZ == 3) {
            z = true;
        } else {
            z = false;
        }
        if (z && (list = this.mItems) != 0 && !list.isEmpty() && !TextUtils.isEmpty(str)) {
            int size = this.mItems.size();
            for (int i = 0; i < size; i++) {
                Aweme aweme = ((BaseFlowFeed) this.mItems.get(i)).getAweme();
                if (aweme != null && StringUtils.equal(str, aweme.getAid())) {
                    if (this.x != null) {
                        return i + 1;
                    }
                    return i;
                }
            }
        }
        return -1;
    }

    public final void LLLZIL(boolean z) {
        SearchIntermediateViewModel searchIntermediateViewModel;
        boolean z2;
        C882640Yd9 c882640Yd9;
        boolean z3;
        C1017840cU7 c1017840cU7 = this.L;
        if (c1017840cU7 != null && c1017840cU7.getFragment() != null && this.L.f != null && (searchIntermediateViewModel = this.M) != null) {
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
            if (z && z2 && this.L.getFragment().getUserVisibleHint() && (c882640Yd9 = this.f2615J) != null) {
                c882640Yd9.LJIIL();
            }
        }
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        C1017840cU7 c1017840cU7;
        super.onAttachedToRecyclerView(recyclerView);
        recyclerView.getLayoutManager();
        C882710YdG c882710YdG = this.K;
        if (c882710YdG != null) {
            recyclerView.addOnScrollListener(c882710YdG.LIZIZ);
        }
        if (this.T == null && (c1017840cU7 = this.L) != null && c1017840cU7.getFragment() != null && recyclerView.getLayoutManager() != null && C882750YdK.LIZIZ.LIZ() != C882750YdK.LIZ.LIZ()) {
            C882800YdP c882800YdP = new C882800YdP(new AObjectS501S0100000_21(this, 0), recyclerView.getLayoutManager(), new LightenImagePreLoadManager(this.L.getFragment()), Integer.valueOf(C882750YdK.LIZJ));
            this.T = c882800YdP;
            recyclerView.addOnScrollListener((RecyclerView.OnScrollListener) c882800YdP.LJIIJJI.getValue());
            Integer num = C0MF9.LIZIZ(recyclerView).second;
            if (num != null) {
                this.T.LIZ(num, false);
            }
        }
        this.N.LIZ(recyclerView);
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public void onBindFooterViewHolder(RecyclerView.ViewHolder viewHolder) {
        CharSequence charSequenceLIZ;
        FilterOption filterOption;
        SearchResultParam searchResultParam = this.I;
        boolean z = !C2397761Imx.LIZIZ.isUserWithPlayHistory();
        boolean z2 = false;
        if ((searchResultParam == null || (filterOption = searchResultParam.getFilterOption()) == null || !filterOption.viewedRangeSelect()) && !C0YN2.LJII(searchResultParam)) {
            z2 = true;
        }
        boolean z3 = z | z2 | (!(viewHolder instanceof C1334180kiL));
        Context context = this.L.getContext();
        Fragment fragment = this.L.getFragment();
        if (context == null) {
            charSequenceLIZ = "";
        } else {
            charSequenceLIZ = EmptySpannable.Behavior.LIZ(context, fragment, searchResultParam, true);
        }
        if (z3 | TextUtils.isEmpty(charSequenceLIZ)) {
            super.onBindFooterViewHolder(viewHolder);
            return;
        }
        C1334180kiL c1334180kiL = (C1334180kiL) viewHolder;
        MovementMethod linkMovementMethod = LinkMovementMethod.getInstance();
        c1334180kiL.bind();
        View view = c1334180kiL.itemView;
        if (!(view instanceof DmtStatusView)) {
            return;
        }
        View statusView = ((DmtStatusView) view).getStatusView(c1334180kiL.c.a);
        if (!(statusView instanceof TextView)) {
            return;
        }
        TextView textView = (TextView) statusView;
        textView.setText(charSequenceLIZ);
        if (linkMovementMethod == null) {
            return;
        }
        textView.setMovementMethod(linkMovementMethod);
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewDetachedFromWindow(viewHolder);
        if (viewHolder instanceof InterfaceC869950Xxm) {
            C1184410gom.LIZJ(viewHolder.itemView);
        }
        if (viewHolder instanceof C0YBY) {
            ((C0YBY) viewHolder).onViewDetachedFromWindow();
        } else if (viewHolder instanceof ViewOnClickListenerC873870Y9u) {
            ((ViewOnClickListenerC873870Y9u) viewHolder).x = false;
        }
        C882640Yd9 c882640Yd9 = this.f2615J;
        if (c882640Yd9 != null && (viewHolder instanceof ViewOnClickListenerC873870Y9u)) {
            C874210YBc c874210YBc = ((ViewOnClickListenerC873870Y9u) viewHolder).C;
            if (c874210YBc != null) {
                c874210YBc.LJIIIZ();
                c874210YBc.h = null;
            }
            c882640Yd9.LIZIZ.remove(c874210YBc);
            c874210YBc.LJIIIZ();
        }
        C882740YdJ<SearchAwemeFeed, C0YQN, C0YQO> c882740YdJ = this.N;
        c882740YdJ.getClass();
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        C0YQQ<SearchAwemeFeed, C0YQN, C0YQO> c0yqq = c882740YdJ.LIZJ.get(viewHolder.getItemViewType());
        if (c0yqq != null) {
            c0yqq.LJI(viewHolder);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public void setData(List<SearchAwemeFeed> list) {
        this.Q = true;
        this.R.post(new ARunnableS357S0100000_21(this, 1));
        C882640Yd9 c882640Yd9 = this.f2615J;
        if (c882640Yd9 != null) {
            c882640Yd9.LJII = true;
            c882640Yd9.LJIIIIZZ = -1;
            c882640Yd9.LJIIJJI = -1;
        }
        super.setData(list);
        C882800YdP c882800YdP = this.T;
        if (c882800YdP != null) {
            c882800YdP.LJ = 3;
            c882800YdP.LJFF = 3;
            c882800YdP.LJIIJ = 0;
            c882800YdP.LIZ(3, false);
        }
        this.P.reset();
        LLLZL();
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        C1182980gmT.LJIIIIZZ(this.I).LJ();
        C884720YgV c884720YgV = this.S;
        if (c884720YgV != null) {
            c884720YgV.LJFF = Integer.MIN_VALUE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        C1017840cU7 c1017840cU7;
        InterfaceC869940Xxl interfaceC869940Xxl;
        super.onViewAttachedToWindow(viewHolder);
        if (viewHolder instanceof C1334180kiL) {
            C1183110gmg.LIZ.LIZIZ(this.I);
        }
        if (viewHolder instanceof InterfaceC869950Xxm) {
            C1184410gom.LIZIZ(viewHolder.itemView, ((InterfaceC869950Xxm) viewHolder).LJJJIL());
        }
        if (viewHolder.getItemViewType() == 0 && (c1017840cU7 = this.D) != null && c1017840cU7.getUserVisibleHint() && (interfaceC869940Xxl = this.E) != null) {
            interfaceC869940Xxl.LJFF(viewHolder);
        }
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
        }
        if (getItemViewType(viewHolder.getLayoutPosition()) == 10000 && this.G == 15) {
            ViewGroup.LayoutParams layoutParams = viewHolder.itemView.getLayoutParams();
            if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
                ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(true);
            }
        }
        C882640Yd9 c882640Yd9 = this.f2615J;
        if (c882640Yd9 != null && (viewHolder instanceof ViewOnClickListenerC873870Y9u)) {
            c882640Yd9.LJIIJJI(((ViewOnClickListenerC873870Y9u) viewHolder).C);
        }
        C882740YdJ<SearchAwemeFeed, C0YQN, C0YQO> c882740YdJ = this.N;
        c882740YdJ.getClass();
        C0YQQ<SearchAwemeFeed, C0YQN, C0YQO> c0yqq = c882740YdJ.LIZJ.get(viewHolder.getItemViewType());
        if (c0yqq != null) {
            c0yqq.LJFF(viewHolder);
        }
    }

    @Override // X.AbstractC1331840keZ
    public final RecyclerView.ViewHolder LLLLZLLIL(int i, ViewGroup parent) {
        RecyclerView.ViewHolder viewHolderLIZLLL;
        boolean z;
        try {
            C0Z8G.LJIIJJI(i, UGCMonitor.TYPE_VIDEO);
            C882740YdJ<SearchAwemeFeed, C0YQN, C0YQO> c882740YdJ = this.N;
            C0YQN c0yqn = this.f2616O;
            c882740YdJ.getClass();
            Intrinsics.checkNotNullParameter(parent, "parent");
            C0YQQ<SearchAwemeFeed, C0YQN, C0YQO> c0yqq = c882740YdJ.LIZJ.get(i);
            if (c0yqq != null) {
                viewHolderLIZLLL = c0yqq.LIZLLL(parent, i, c0yqn);
            } else {
                viewHolderLIZLLL = null;
            }
            if (viewHolderLIZLLL != null) {
                return viewHolderLIZLLL;
            }
            int i2 = this.G;
            if (i2 != 9 && i2 != 16) {
                if (i2 == 15) {
                    ViewOnClickListenerC873870Y9u viewOnClickListenerC873870Y9u = new ViewOnClickListenerC873870Y9u(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3057, parent, false), this.C);
                    if (!C015K.LIZ()) {
                        viewOnClickListenerC873870Y9u.v = false;
                    } else {
                        viewOnClickListenerC873870Y9u.v = true;
                        viewOnClickListenerC873870Y9u.A2(this.H);
                        viewOnClickListenerC873870Y9u.u = false;
                        viewOnClickListenerC873870Y9u.B = null;
                    }
                    return viewOnClickListenerC873870Y9u;
                }
                if (i2 != 28) {
                    return null;
                }
                int i3 = C0YBY.M;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d306f, parent, false);
                int i4 = this.G;
                C0YBY c0yby = new C0YBY(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.B, this.C, false, this.P);
                c0yby.w = i4;
                return c0yby;
            }
            View viewA2 = C0YBY.A2(parent);
            int i5 = this.G;
            if (i5 == 9) {
                z = true;
            } else {
                z = false;
            }
            C0YBY c0yby2 = new C0YBY(viewA2, this.B, this.C, z, this.P);
            c0yby2.w = i5;
            return c0yby2;
        } finally {
            C0Z8G.LJIIL(i, UGCMonitor.TYPE_VIDEO);
        }
    }

    /*  JADX ERROR: Types fix failed
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "changeArg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:439)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:232)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:212)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:183)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:112)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:83)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:56)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:183)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:242)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:221)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:91)
        */
    /* JADX WARN: Failed to calculate best type for var: r6v0 ??
    java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "changeArg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:439)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:232)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:212)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:183)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:112)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:83)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:56)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:156)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:133)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:238)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:221)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:91)
     */
    /* JADX WARN: Failed to calculate best type for var: r6v0 ??
    java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "changeArg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:439)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:232)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:212)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:183)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:112)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:83)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:56)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:145)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:123)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:101)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
     */
    /* JADX WARN: Not initialized variable reg: 0, insn: 0x014e: IGET (r2 I:X.0YgV) = (r0 I:X.0YdH) (LINE:34013518) X.0YdH.S X.0YgV, block:B:51:0x014e */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0156: INVOKE (r2v0 ?? I:X.0YgV), (r6 I:int), (r1 I:int) VIRTUAL call: X.0YgV.LIZ(int, int):void A[MD:(int, int):void (m)] (LINE:34013526), block:B:53:0x0152 */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x016b: MOVE (r12 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r6 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) (LINE:34013547), block:B:54:0x0159 */
    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public void onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r20, int r21) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C882720YdH.onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    public static ItemMobParam LLLZIIL(int i, BaseFlowFeed baseFlowFeed, Map map) {
        String str;
        String str2;
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
        int iLIZIZ = C1165780gKj.LIZIZ(UGCMonitor.TYPE_VIDEO);
        if (iSearchCommonMobParamProviderLIZ != null) {
            str = iSearchCommonMobParamProviderLIZ.LJII(iLIZIZ).LIZ;
            str2 = iSearchCommonMobParamProviderLIZ.LJII(iLIZIZ).LIZIZ;
        } else {
            str = "";
            str2 = "";
        }
        String requestId = baseFlowFeed.getRequestId();
        new LogPbBean().setImprId(requestId);
        String strLJFF = C1972707hK.LIZ.LJFF(requestId);
        C0Y5X.LIZ.getClass();
        String strLIZ = C0YEU.LIZ(4);
        ISearchContext.LIZ.getClass();
        String strLIZ2 = C0YET.LIZ(4);
        HashMap map2 = new HashMap();
        map2.put("search_id", str);
        ChannelLogData channelLogData = new ChannelLogData(map, map2);
        ItemMobParam.LJLIL.getClass();
        ItemMobParam itemMobParam = new ItemMobParam();
        itemMobParam.LJII = "search_result";
        itemMobParam.LIZ = false;
        itemMobParam.LJIIZILJ(str);
        itemMobParam.LJIIJ(requestId);
        itemMobParam.LJIILL(strLJFF);
        itemMobParam.LJIIZILJ = i;
        itemMobParam.LJIJ(str2);
        itemMobParam.LIZIZ = 4;
        itemMobParam.LJJ(strLIZ);
        itemMobParam.LJIJI(strLIZ2);
        itemMobParam.LJIL = new AObjectS115S0000000_21(0);
        itemMobParam.LJJJJI = channelLogData;
        return itemMobParam;
    }

    public C882720YdH(C1017840cU7 c1017840cU7, String str, InterfaceC1477705jg interfaceC1477705jg, InterfaceC869940Xxl interfaceC869940Xxl, int i, InterfaceC872300Y3t interfaceC872300Y3t, SearchResultParam searchResultParam) {
        IHittingArea vVar;
        ViewModelProvider viewModelProviderOf;
        C880430YZa c880430YZa;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SearchVideoMixFeedAdapter_<init>_handler");
        this.R = transmitHandler;
        C0YQQ<SearchAwemeFeed, C0YQN, C0YQO> c0yqq = new C0YQQ<SearchAwemeFeed, C0YQN, C0YQO>() { // from class: X.0YQL
            public static final /* synthetic */ int LIZ = 0;

            @Override // X.C0YQQ
            public final boolean LIZ(SearchAwemeFeed searchAwemeFeed, List<SearchAwemeFeed> items, int i2) {
                SearchAwemeFeed currentItem = searchAwemeFeed;
                Intrinsics.checkNotNullParameter(currentItem, "currentItem");
                Intrinsics.checkNotNullParameter(items, "items");
                return C0YQP.LIZ(currentItem);
            }

            @Override // X.C0YQQ
            public final RecyclerView.ViewHolder LIZLLL(ViewGroup parent, int i2, C0YQN createParam) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(createParam, "createParam");
                int i3 = SearchGridRelatedWordsViewHolder.o;
                return C882250YcW.LIZ(parent);
            }

            @Override // X.C0YQQ
            public final void LIZJ(SearchAwemeFeed searchAwemeFeed, List<SearchAwemeFeed> items, int i2, RecyclerView.ViewHolder holder, C0YQO c0yqo) throws Throwable {
                SearchAwemeFeed currentItem = searchAwemeFeed;
                C0YQO bindParam = c0yqo;
                Intrinsics.checkNotNullParameter(currentItem, "currentItem");
                Intrinsics.checkNotNullParameter(items, "items");
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(bindParam, "bindParam");
                ((SearchGridRelatedWordsViewHolder) holder).h2(bindParam.LIZ, currentItem.getRecommendWordMob(), currentItem.getRelatedWordList());
            }
        };
        this.B = str;
        this.C = interfaceC1477705jg;
        this.D = c1017840cU7;
        this.E = interfaceC869940Xxl;
        this.G = i;
        this.H = interfaceC872300Y3t;
        this.I = searchResultParam;
        SearchScrollStateManager searchScrollStateManager = new SearchScrollStateManager(c1017840cU7.f, null, null);
        this.F = searchScrollStateManager;
        if (SearchAutoPlayAlgorithmExperiment.LIZ()) {
            vVar = new SearchHittingArea(c1017840cU7.f, searchScrollStateManager);
        } else {
            vVar = new v(c1017840cU7.f, searchScrollStateManager);
        }
        searchScrollStateManager.LJII = vVar;
        this.L = c1017840cU7;
        FragmentActivity fragmentActivity = (FragmentActivity) c1017840cU7.getActivity();
        if (fragmentActivity != null && (viewModelProviderOf = ViewModelProviders.of(fragmentActivity)) != null && (c880430YZa = (C880430YZa) viewModelProviderOf.get(C880430YZa.class)) != null) {
            MutableLiveData<C1175280ga3> mutableLiveDataYk1 = c880430YZa.Yk1();
            this.U = mutableLiveDataYk1;
            if (mutableLiveDataYk1 != null) {
                mutableLiveDataYk1.observe(fragmentActivity, new AObserverS251S0100000_21(this, 7));
            }
        }
        if (C015K.LIZ()) {
            this.f2615J = new C882640Yd9(c1017840cU7.f);
            this.K = new C882710YdG();
            MutableLiveData<Integer> mutableLiveData = SearchStateViewModel.Yk1((FragmentActivity) c1017840cU7.getActivity()).searchState;
            Fragment fragment = c1017840cU7.getFragment();
            SearchObserver searchObserver = new SearchObserver();
            searchObserver.LIZ(new SearchStateListener() { // from class: X.0YdL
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
                    this.LIZ.LLLZIL(z);
                }
            });
            mutableLiveData.observe(fragment, searchObserver);
            this.M = SearchIntermediateViewModel.Yk1((FragmentActivity) c1017840cU7.getActivity());
        }
        C882740YdJ<SearchAwemeFeed, C0YQN, C0YQO> c882740YdJ = new C882740YdJ<>();
        this.N = c882740YdJ;
        int andIncrement = c882740YdJ.LIZ.getAndIncrement();
        do {
            if (c882740YdJ.LIZJ.get(andIncrement) == null) {
                if (!((HashSet) c882740YdJ.LIZIZ).contains(Integer.valueOf(andIncrement))) {
                    if (c882740YdJ.LIZJ.get(andIncrement) == null) {
                        c882740YdJ.LIZJ.put(andIncrement, c0yqq);
                        SearchRecomWordModel searchRecomWordModel = (SearchRecomWordModel) ViewModelProviders.of(c1017840cU7.getFragment()).get(SearchRecomWordModel.class);
                        this.P = searchRecomWordModel;
                        Fragment fragment2 = c1017840cU7.getFragment();
                        searchRecomWordModel.getClass();
                        Intrinsics.checkNotNullParameter(fragment2, "fragment");
                        searchRecomWordModel.a = new WeakReference<>(fragment2);
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("An AdapterDelegate is already registered for the viewType = ");
                    sb.append(andIncrement);
                    sb.append(". Already registered AdapterDelegate is ");
                    sb.append(c882740YdJ.LIZJ.get(andIncrement));
                    String strRelease = StringBuilderCache.release(sb);
                    strRelease.toString();
                    throw new IllegalArgumentException(strRelease);
                }
            }
            andIncrement = c882740YdJ.LIZ.getAndIncrement();
        } while (andIncrement < 16777216);
        "Oops, we are very close to Integer.MAX_VALUE. It seems that there are no more free and unused view type integers left to add another AdapterDelegate.".toString();
        throw new IllegalArgumentException("Oops, we are very close to Integer.MAX_VALUE. It seems that there are no more free and unused view type integers left to add another AdapterDelegate.");
    }
}
