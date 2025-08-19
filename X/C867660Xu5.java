package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commercialize.search.SearchAdMixStaggerVideoViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchStaggerRecommendQuickExp;
import com.ss.android.ugc.aweme.discover.mixfeed.mob.SearchCardMobHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.module.StaggerCardRecommendForUnQuickCardModule;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.recommend.StaggerRecommendWordsBlock;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.vh.SearchStaggerBaseStaggerQuickViewHolder;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixItemInteractListener;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.helper.ambient.TabInfo;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.FeedCardHost;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0Xu5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C867660Xu5 extends MixBaseViewHolderCard implements InterfaceC880970YaS, C0Y3P {

    /* renamed from: O, reason: collision with root package name */
    public static final /* synthetic */ int f2479O = 0;
    public final InterfaceC866970Xsy E;
    public final boolean F;
    public boolean G;
    public long H;
    public long I;

    /* renamed from: J, reason: collision with root package name */
    public long f2480J;
    public long K;
    public long L;
    public boolean M;
    public boolean N;

    @Override // X.InterfaceC880970YaS
    public final void LJIJ() {
    }

    @Override // X.C0Y3P
    public final long LJI() {
        return this.H;
    }

    @Override // X.C0Y3P
    public final long LJIIL() {
        return this.K;
    }

    @Override // X.C0Y3P
    public final long LJIILL() {
        return this.L;
    }

    @Override // X.C0Y3P
    public final boolean LJIJI() {
        return this.M;
    }

    @Override // X.C0Y3P
    public final long LJJ() {
        return this.I;
    }

    @Override // X.C0Y3P
    public final long LJJIFFI() {
        return this.f2480J;
    }

    @Override // X.C0Y3P
    public final boolean LJJJJJ() {
        return this.N;
    }

    @Override // X.C0Y3P
    public final boolean LJJJJJL() {
        return this.G;
    }

    @Override // X.InterfaceC880970YaS
    public final int LJIIJ() {
        return getBindPosition();
    }

    @Override // X.C0Y3P
    public final String Hg() {
        return C897930Z4i.LJIIJ(LJJLJ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0Y3P
    public final Aweme getAweme() {
        BaseFlowFeed baseFlowFeed = (BaseFlowFeed) this.r;
        if (baseFlowFeed != null) {
            return baseFlowFeed.getAweme();
        }
        return null;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void afterPreBind() {
        FeedCardHost host;
        super.afterPreBind();
        boolean z = C860170Xi0.LIZ;
        if (C860170Xi0.LIZ && (host = getHost()) != null) {
            getHolder().itemView.measure(View.MeasureSpec.makeMeasureSpec(host.getColumnWidth(), 1073741824), 0);
            getHolder().itemView.layout(0, 0, 0, 0);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard, X.AbstractC887460Ykv, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onViewRecycled() throws JSONException {
        SearchStaggerBaseStaggerQuickViewHolder searchStaggerBaseStaggerQuickViewHolder;
        SearchBaseVideoStaggerViewHolder searchBaseVideoStaggerViewHolder;
        QUIManager qUIManager;
        super.onViewRecycled();
        if (SearchStaggerRecommendQuickExp.LIZ()) {
            RecyclerView.ViewHolder holder = getHolder();
            if ((holder instanceof SearchBaseVideoStaggerViewHolder) && (searchBaseVideoStaggerViewHolder = (SearchBaseVideoStaggerViewHolder) holder) != null && SearchStaggerRecommendQuickExp.LIZ() && (qUIManager = searchBaseVideoStaggerViewHolder.f9470O) != null) {
                qUIManager.unbind(StaggerCardRecommendForUnQuickCardModule.class);
            }
        }
        RecyclerView.ViewHolder holder2 = getHolder();
        if ((holder2 instanceof SearchStaggerBaseStaggerQuickViewHolder) && (searchStaggerBaseStaggerQuickViewHolder = (SearchStaggerBaseStaggerQuickViewHolder) holder2) != null) {
            searchStaggerBaseStaggerQuickViewHolder.l2();
            searchStaggerBaseStaggerQuickViewHolder.s.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0Y3P
    public final String getTokenType() {
        Aweme aweme;
        BaseFlowFeed baseFlowFeed = (BaseFlowFeed) this.r;
        if (baseFlowFeed != null) {
            aweme = baseFlowFeed.getAweme();
        } else {
            aweme = null;
        }
        if (getHolder() instanceof ViewOnAttachStateChangeListenerC868360XvD) {
            if (aweme != null) {
                if (aweme.isAwemeFromXiGua()) {
                    return "xigua_mp";
                }
                if (aweme.isMultiImage()) {
                    return SearchCardMobHelper.LIZLLL(aweme);
                }
            }
            if (getHolder() instanceof SearchMixVideoViewHolder) {
                if (!(getHolder() instanceof InterfaceC862670Xm2)) {
                    return null;
                }
                Object holder = getHolder();
                Intrinsics.checkNotNull(holder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.helper.HolderMob");
                return ((InterfaceC862670Xm2) holder).getTokenType();
            }
            return "";
        }
        return SearchCardMobHelper.LIZLLL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard, com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onDetachedFromWindow() {
        String desc;
        Object next;
        super.onDetachedFromWindow();
        Iterator<T> it = LJJLL().LIZIZ().iterator();
        while (true) {
            desc = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C0Y3O) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C0Y3O)) {
            next = null;
        }
        C0Y3O c0y3o = (C0Y3O) next;
        if (c0y3o != null && !C0Y3O.J0()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDetachedFromWindow : ");
            Aweme aweme = getAweme();
            if (aweme != null) {
                desc = aweme.getDesc();
            }
            sb.append(desc);
            sb.append("  startSlideTime");
            sb.append(this.I);
            sb.append(" totalStayTime");
            sb.append(this.L);
            StringBuilderCache.release(sb);
            C0Y3Q.LIZJ(this);
            ((ArrayList) c0y3o.g).remove(this);
            ((ArrayList) c0y3o.h).remove(this);
            ((ArrayList) c0y3o.i).remove(this);
            C0Y3Q.LIZ(this);
            C0Y3Q.LIZIZ(this, getAweme());
        }
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onListScrollStart() {
        String desc;
        Object next;
        super.onListScrollStart();
        Iterator<T> it = LJJLL().LIZIZ().iterator();
        while (true) {
            desc = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C0Y3O) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if ((next instanceof C0Y3O) && next != null && !C0Y3O.J0()) {
            this.N = true;
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onListScrollStart : ");
            Aweme aweme = getAweme();
            if (aweme != null) {
                desc = aweme.getDesc();
            }
            sb.append(desc);
            sb.append("  startSlideTime");
            sb.append(this.I);
            sb.append(" totalStayTime");
            sb.append(this.L);
            StringBuilderCache.release(sb);
            this.I = jCurrentTimeMillis;
            long j = this.f2480J;
            if (j != 0) {
                this.L += jCurrentTimeMillis - j;
            }
        }
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onListScrollStop() {
        String desc;
        Object next;
        super.onListScrollStop();
        Iterator<T> it = LJJLL().LIZIZ().iterator();
        while (true) {
            desc = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C0Y3O) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if ((next instanceof C0Y3O) && next != null && !C0Y3O.J0()) {
            this.N = false;
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onListScrollStop : ");
            Aweme aweme = getAweme();
            if (aweme != null) {
                desc = aweme.getDesc();
            }
            sb.append(desc);
            sb.append("  startSlideTime");
            sb.append(this.I);
            sb.append(" totalStayTime");
            sb.append(this.L);
            StringBuilderCache.release(sb);
            long j = this.I;
            if (j != 0) {
                this.K += jCurrentTimeMillis - j;
            }
            this.f2480J = jCurrentTimeMillis;
        }
    }

    @Override // X.C0Y3P
    public final void LJ(long j) {
        this.K = j;
    }

    @Override // X.C0Y3P
    public final void LJIILJJIL(long j) {
        this.f2480J = j;
    }

    @Override // X.C0Y3P
    public final void LJJIJIIJI(long j) {
        this.I = j;
    }

    @Override // X.C0Y3P
    public final void LJJIJIIJIL(boolean z) {
        this.G = z;
    }

    @Override // X.C0Y3P
    public final void LJJJI(long j) {
        this.H = j;
    }

    @Override // X.C0Y3P
    public final void LJJJJL(long j) {
        this.L = j;
    }

    @Override // X.C0Y3P
    public final void LJJJJZ(boolean z) {
        this.N = z;
    }

    @Override // X.C0Y3P
    public final void LJJJZ(boolean z) {
        this.M = z;
    }

    @Override // X.C0Y3P
    public final String LJIILLIIL(TabInfo t2) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(t2, "t");
        Context context = getContext().LIZJ;
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            return null;
        }
        TabFeedModel tabFeedModelAl1 = C1163990gHq.LIZ(fragmentActivity).al1(t2.LIZ);
        if (tabFeedModelAl1 == null) {
            return null;
        }
        return tabFeedModelAl1.tabType;
    }

    @Override // X.InterfaceC880970YaS
    public final void LIZJ(int i) {
        SearchStaggerBaseStaggerQuickViewHolder searchStaggerBaseStaggerQuickViewHolder;
        QLiveData<Integer> qLiveData;
        QLiveData<C867370Xtc> qLiveData2;
        SearchBaseVideoStaggerViewHolder searchBaseVideoStaggerViewHolder;
        QLiveData<C867370Xtc> qLiveData3;
        RecyclerView.ViewHolder holder = getHolder();
        if ((holder instanceof SearchBaseVideoStaggerViewHolder) && (searchBaseVideoStaggerViewHolder = (SearchBaseVideoStaggerViewHolder) holder) != null) {
            if (SearchStaggerRecommendQuickExp.LIZ()) {
                C867320XtX c867320XtX = searchBaseVideoStaggerViewHolder.P;
                if (c867320XtX != null && (qLiveData3 = c867320XtX.a) != null) {
                    qLiveData3.postValue(new C867370Xtc(i, 14));
                }
            } else {
                StaggerRecommendWordsBlock staggerRecommendWordsBlock = searchBaseVideoStaggerViewHolder.C;
                if (staggerRecommendWordsBlock != null) {
                    staggerRecommendWordsBlock.LJIIJJI(i, null, null, false);
                }
            }
        }
        RecyclerView.ViewHolder holder2 = getHolder();
        if ((holder2 instanceof SearchStaggerBaseStaggerQuickViewHolder) && (searchStaggerBaseStaggerQuickViewHolder = (SearchStaggerBaseStaggerQuickViewHolder) holder2) != null) {
            if (SearchStaggerRecommendQuickExp.LIZ()) {
                C867320XtX c867320XtX2 = (C867320XtX) searchStaggerBaseStaggerQuickViewHolder.x.getValue();
                if (c867320XtX2 != null && (qLiveData2 = c867320XtX2.a) != null) {
                    qLiveData2.postValue(new C867370Xtc(i, 8));
                    return;
                }
                return;
            }
            C866170Xrg c866170Xrg = (C866170Xrg) searchStaggerBaseStaggerQuickViewHolder.u.getValue();
            if (c866170Xrg == null || (qLiveData = c866170Xrg.d) == null) {
                return;
            }
            qLiveData.postValue(Integer.valueOf(i));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard
    public void LJLJJL(SearchMixFeed searchMixFeed) {
        SearchAdMixStaggerVideoViewHolder searchAdMixStaggerVideoViewHolder;
        SearchBaseVideoStaggerViewHolder searchBaseVideoStaggerViewHolder;
        SearchStaggerBaseStaggerQuickViewHolder searchStaggerBaseStaggerQuickViewHolder;
        Aweme aweme;
        RecyclerView.ViewHolder holder = getHolder();
        Aweme aweme2 = null;
        if ((holder instanceof SearchStaggerBaseStaggerQuickViewHolder) && (searchStaggerBaseStaggerQuickViewHolder = (SearchStaggerBaseStaggerQuickViewHolder) holder) != null) {
            MixItemInteractListener mixItemInteractListener = this.l;
            SearchResultParam searchResultParamLJLJL = LJLJL();
            int bindPosition = getBindPosition();
            searchStaggerBaseStaggerQuickViewHolder.r = searchMixFeed;
            if (searchMixFeed != null) {
                aweme = searchMixFeed.getAweme();
            } else {
                aweme = null;
            }
            searchStaggerBaseStaggerQuickViewHolder.i2(aweme, mixItemInteractListener, searchResultParamLJLJL, bindPosition);
        }
        RecyclerView.ViewHolder holder2 = getHolder();
        if ((holder2 instanceof SearchBaseVideoStaggerViewHolder) && (searchBaseVideoStaggerViewHolder = (SearchBaseVideoStaggerViewHolder) holder2) != null) {
            MixItemInteractListener mixItemInteractListener2 = this.l;
            SearchResultParam searchResultParamLJLJL2 = LJLJL();
            int bindPosition2 = getBindPosition();
            searchBaseVideoStaggerViewHolder.A = searchMixFeed;
            if (searchMixFeed != null) {
                aweme2 = searchMixFeed.getAweme();
            }
            searchBaseVideoStaggerViewHolder.j2(aweme2, mixItemInteractListener2, searchResultParamLJLJL2, bindPosition2);
        }
        if (searchMixFeed != null) {
            RecyclerView.ViewHolder holder3 = getHolder();
            if ((holder3 instanceof SearchAdMixStaggerVideoViewHolder) && (searchAdMixStaggerVideoViewHolder = (SearchAdMixStaggerVideoViewHolder) holder3) != null) {
                C869160XwV.LIZ(searchMixFeed);
                searchAdMixStaggerVideoViewHolder.K2(searchMixFeed, this.l, LJLJL(), getBindPosition());
            }
        }
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard, com.ss.ugc.android.cachalot.core.renderpipeline.ItemEffectiveExposureListener
    public final void onEffectiveShow(float f, int i) {
        Object next;
        super.onEffectiveShow(f, i);
        Iterator<T> it = LJJLL().LIZIZ().iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            } else {
                next = it.next();
            }
        } while (!(next instanceof C0Y3O));
        if ((next instanceof C0Y3O) && next != null) {
            C0Y3O.I0(i, this);
        }
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard, com.ss.ugc.android.cachalot.core.renderpipeline.ItemEffectiveExposureListener
    public final void onEffectiveHide(float f, int i) {
        String desc;
        Object next;
        boolean z;
        super.onEffectiveHide(f, i);
        Iterator<T> it = LJJLL().LIZIZ().iterator();
        while (true) {
            desc = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C0Y3O) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C0Y3O)) {
            next = null;
        }
        C0Y3O c0y3o = (C0Y3O) next;
        if (c0y3o != null && !C0Y3O.J0()) {
            ((ArrayList) c0y3o.g).remove(this);
            ((ArrayList) c0y3o.h).remove(this);
            ((ArrayList) c0y3o.i).remove(this);
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onEffectiveHide : ");
            Aweme aweme = getAweme();
            if (aweme != null) {
                desc = aweme.getDesc();
            }
            sb.append(desc);
            sb.append("  isScroll");
            sb.append(z);
            StringBuilderCache.release(sb);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (z) {
                long j = this.I;
                if (j != 0) {
                    this.K += jCurrentTimeMillis - j;
                }
            } else {
                long j2 = this.f2480J;
                if (j2 != 0) {
                    this.L += jCurrentTimeMillis - j2;
                }
            }
            C0Y3Q.LIZIZ(this, getAweme());
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard
    public final void LJLIL(SearchRecomWordModel searchRecomWordModel, int i, boolean z) {
        Intrinsics.checkNotNullParameter(searchRecomWordModel, "searchRecomWordModel");
        searchRecomWordModel.dl1(i, z);
    }

    public /* synthetic */ C867660Xu5(ViewGroup viewGroup, CachalotContext cachalotContext, InterfaceC866970Xsy interfaceC866970Xsy, boolean z, int i) {
        this(viewGroup, cachalotContext, interfaceC866970Xsy, (i & 8) != 0 ? false : z, (String) null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C867660Xu5(ViewGroup parent, CachalotContext context, InterfaceC866970Xsy factory, boolean z, String str) {
        super(context, parent, str);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.E = factory;
        this.F = z;
        this.H = 0L;
        this.I = 0L;
        this.f2480J = 0L;
        this.K = 0L;
        this.L = 0L;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard
    public RecyclerView.ViewHolder LJLJJLL(InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, C1074360dxH c1074360dxH, SearchRecomWordModel searchRecomWordModel, C0ZHL c0zhl, Function0 positionProvider) {
        Intrinsics.checkNotNullParameter(positionProvider, "positionProvider");
        C0ZHL c0zhlLJJLJ = LJJLJ();
        InterfaceC866970Xsy interfaceC866970Xsy = this.E;
        Fragment fragment = c0zhlLJJLJ.LIZIZ;
        Lazy lazy = SearchPerformanceHelper.LIZ;
        View viewLIZJ = SearchPerformanceHelper.LIZJ(C867160XtH.LIZ(C897930Z4i.LJIIJ(c0zhlLJJLJ), this.F), this.z);
        InterfaceC872300Y3t interfaceC872300Y3t2 = this.i;
        C0Y11 c0y11 = this.k;
        String strLJI = C897930Z4i.LJI(c0zhl);
        if (strLJI == null) {
            strLJI = "general_search";
        }
        return interfaceC866970Xsy.LIZ(viewLIZJ, fragment, searchRecomWordModel, c0zhl, c1074360dxH, interfaceC872300Y3t2, c0y11, a0Var, strLJI);
    }
}
