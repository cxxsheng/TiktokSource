package X;

import Y.ASListenerS12S0100000_21;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.core.util.Pair;
import androidx.core.view.NestedScrollingChild;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.SearchMixNewLinearLayoutManager;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.FeedViewSignal;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.w;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.api.business.OnScrollListenerOnce;
import com.ss.android.ugc.aweme.search.model.card.ISearchData;
import com.ss.ugc.android.cachalot.api.DetailPageStatus;
import com.ss.ugc.android.cachalot.api.ICachalotCard;
import com.ss.ugc.android.cachalot.common.async.controller.AsyncVhManager;
import com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "没有地方在用了，后面删掉")
/* renamed from: X.0Yrz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C891840Yrz extends BaseModule implements InterfaceC891850Ys0<SearchMixFeed> {
    public C0ZED d;
    public C885710Yi6 e;
    public C878020YPt f;
    public View g;
    public RecyclerView h;

    public static void L0(BaseModule baseModule, View view, Bundle bundle) {
        boolean zPush = SceneContextTracker.push(baseModule, "onViewCreated", "business");
        super.onViewCreated(view, bundle);
        SceneContextTracker.pop(zPush);
    }

    @Override // X.InterfaceC891850Ys0
    public void A(String paramKey, Object obj) {
        Intrinsics.checkNotNullParameter(paramKey, "paramKey");
    }

    public void J0(boolean z) {
    }

    public boolean K0() {
        return true;
    }

    @Override // X.InterfaceC891850Ys0
    public int LIZIZ() {
        return -1;
    }

    @Override // X.InterfaceC891850Ys0
    public AbstractC887460Ykv<?> LIZJ(int i) {
        return null;
    }

    @Override // X.InterfaceC891850Ys0
    public int LIZLLL() {
        return -1;
    }

    @Override // X.InterfaceC891850Ys0
    public ICachalotCard LJIIL(Function1<? super FeedStructModel, Boolean> condition) {
        Intrinsics.checkNotNullParameter(condition, "condition");
        return null;
    }

    @Override // X.InterfaceC891850Ys0
    public ICachalotCard LJJIII(FeedStructModel node) {
        Intrinsics.checkNotNullParameter(node, "node");
        return null;
    }

    @Override // X.InterfaceC891850Ys0
    public void LJJIL() {
    }

    @Override // X.InterfaceC891850Ys0
    public void LJJJJJL(boolean z) {
    }

    @Override // X.InterfaceC891850Ys0
    public void LJJJJL() {
    }

    @Override // X.InterfaceC891850Ys0
    public void LLII(LifecycleOwner lifecycleOwner, Observer<FeedViewSignal> observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
    }

    @Override // X.InterfaceC891850Ys0
    public C898340Z5x LLIIJI() {
        return null;
    }

    @Override // X.InterfaceC891850Ys0
    public void LLIZLLLIL(int i, Function1<? super FeedModel, Unit> handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
    }

    @Override // X.InterfaceC891850Ys0
    public long LLLFZ() {
        return 0L;
    }

    @Override // X.InterfaceC891850Ys0
    public ISearchData LLLII(int i) {
        return null;
    }

    @Override // X.InterfaceC891850Ys0
    public void LLLLLLL() {
    }

    @Override // X.InterfaceC891850Ys0
    public C1183010gmW LLLLZLL(long j) {
        return null;
    }

    @Override // X.InterfaceC891850Ys0
    public void LLLLZLLLI(boolean z) {
    }

    @Override // X.InterfaceC891850Ys0
    public void LLZIL() {
    }

    @Override // X.InterfaceC891850Ys0
    public void LLZILL(InterfaceC1334190kiM loadMoreStatusViewCreator) {
        Intrinsics.checkNotNullParameter(loadMoreStatusViewCreator, "loadMoreStatusViewCreator");
    }

    @Override // X.InterfaceC891850Ys0
    public void LLZL(int i) {
    }

    @Override // X.InterfaceC891850Ys0
    public <T> T LLZLI(Class<T> providerClass) {
        Intrinsics.checkNotNullParameter(providerClass, "providerClass");
        return null;
    }

    @Override // X.InterfaceC891850Ys0
    public FeedStructModel LLZLL(int i) {
        return null;
    }

    @Override // X.InterfaceC891850Ys0
    public ICachalotCard LLZLLIL(FeedStructModel node) {
        Intrinsics.checkNotNullParameter(node, "node");
        return null;
    }

    @Override // X.InterfaceC891850Ys0
    public void LLZZLLIL(CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
    }

    @Override // X.InterfaceC891850Ys0
    public AsyncVhManager<FeedStructModel> LLZZZIL() {
        return null;
    }

    public void M0() {
    }

    public ViewGroup N0() {
        return null;
    }

    public CachalotCard<?> O0(Integer num) {
        return null;
    }

    @Override // X.InterfaceC891850Ys0
    public int P() {
        return 0;
    }

    public int P0() {
        return -1;
    }

    public String R0() {
        return "feed_view";
    }

    public IAsyncPrefetchStrategy S0() {
        return null;
    }

    public Pair<Integer, Integer> T0() {
        return null;
    }

    @Override // X.InterfaceC891850Ys0
    /* renamed from: U0, reason: merged with bridge method [inline-methods] */
    public void LJJIIJ(SearchMixFeed data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    /* renamed from: V0, reason: merged with bridge method [inline-methods] */
    public void W0(SearchMixFeed searchMixFeed) {
    }

    public void X0(long j) {
    }

    @Override // X.InterfaceC891850Ys0
    /* renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public void LLLF(SearchMixFeed data, C1184720gpH<SearchMixFeed> c1184720gpH) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.InterfaceC891850Ys0
    public void Z() {
    }

    public void Z0(boolean z) {
    }

    @Override // X.InterfaceC891850Ys0
    public InterfaceC896970Z0q a0() {
        return null;
    }

    @Override // X.InterfaceC891850Ys0
    public void b(boolean z) {
    }

    public void b1(int i) {
    }

    public void c1(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // X.InterfaceC891850Ys0
    public void clearData() {
    }

    public void d1() {
    }

    @Override // X.InterfaceC891850Ys0
    public int getFirstVisibleItemPosition() {
        return -1;
    }

    @Override // X.InterfaceC891850Ys0
    public int getItemCount() {
        return 0;
    }

    @Override // X.InterfaceC891850Ys0
    public Object getParam(String paramKey) {
        Intrinsics.checkNotNullParameter(paramKey, "paramKey");
        return null;
    }

    public final RecyclerView Q0() {
        return this.h;
    }

    @Override // X.InterfaceC891850Ys0
    public String LJJJI() {
        return DetailPageStatus.UN_KNOWN.getValue();
    }

    @Override // X.InterfaceC891850Ys0
    public List<CachalotCard<?>> LLZZZZ() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC891850Ys0
    public Integer getPaddingBottom() {
        return 0;
    }

    @Override // X.InterfaceC891850Ys0
    public InterfaceC893430YuY LJFF() {
        NestedScrollingChild nestedScrollingChild = this.h;
        if (nestedScrollingChild instanceof InterfaceC893430YuY) {
            return (InterfaceC893430YuY) nestedScrollingChild;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Yi6] */
    @Override // X.InterfaceC891850Ys0
    public InterfaceC884120YfX LJJLIIIJJIZ() {
        if (this.e == null) {
            this.e = new InterfaceC884120YfX() { // from class: X.0Yi6
                public final Map<Integer, InterfaceC885730Yi8> LIZ = new LinkedHashMap();

                @Override // X.InterfaceC884120YfX
                public final void LIZJ(C1205630hN0 listener) {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                }

                @Override // X.InterfaceC884120YfX
                public final void LJ(int i) {
                }

                @Override // X.InterfaceC884120YfX
                public final void LJIIIIZZ(C900590ZEo listener) {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                }

                @Override // X.InterfaceC884120YfX
                public final int a(int i) {
                    return -1;
                }

                @Override // X.InterfaceC884120YfX
                public final kotlin.Pair<Integer, Integer> LIZIZ() {
                    int top;
                    RecyclerView recyclerViewQ0 = this.LIZIZ.Q0();
                    int bottom = 0;
                    if (recyclerViewQ0 != null) {
                        top = recyclerViewQ0.getTop();
                    } else {
                        top = 0;
                    }
                    Integer numValueOf = Integer.valueOf(top);
                    RecyclerView recyclerViewQ02 = this.LIZIZ.Q0();
                    if (recyclerViewQ02 != null) {
                        bottom = recyclerViewQ02.getBottom();
                    }
                    return new kotlin.Pair<>(numValueOf, Integer.valueOf(bottom));
                }

                @Override // X.InterfaceC884120YfX
                public final int LJI(int i) {
                    return C0Z4P.LIZLLL(this.LIZIZ.Q0(), Integer.valueOf(i));
                }

                @Override // X.InterfaceC884120YfX
                public final void LJFF(ViewOnAttachStateChangeListenerC1220090hkK listener) {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    RecyclerView recyclerViewQ0 = this.LIZIZ.Q0();
                    if (recyclerViewQ0 != null) {
                        recyclerViewQ0.addOnAttachStateChangeListener(listener);
                    }
                }

                @Override // X.InterfaceC884120YfX
                public final void LIZLLL(Runnable runnable) {
                    SearchMixNewLinearLayoutManager searchMixNewLinearLayoutManager;
                    Intrinsics.checkNotNullParameter(runnable, "runnable");
                    InterfaceC885730Yi8 interfaceC885730Yi8Remove = this.LIZ.remove(Integer.valueOf(runnable.hashCode()));
                    if (interfaceC885730Yi8Remove != null) {
                        RecyclerView recyclerViewQ0 = this.LIZIZ.Q0();
                        RecyclerView.LayoutManager layoutManager = null;
                        if (recyclerViewQ0 != null) {
                            layoutManager = recyclerViewQ0.getLayoutManager();
                        }
                        if ((layoutManager instanceof SearchMixNewLinearLayoutManager) && (searchMixNewLinearLayoutManager = (SearchMixNewLinearLayoutManager) layoutManager) != null) {
                            searchMixNewLinearLayoutManager.c.LIZIZ().remove(interfaceC885730Yi8Remove);
                        }
                    }
                }

                @Override // X.InterfaceC884120YfX
                public final void LJII(final C0ZIR runnable) {
                    SearchMixNewLinearLayoutManager searchMixNewLinearLayoutManager;
                    Intrinsics.checkNotNullParameter(runnable, "runnable");
                    InterfaceC885730Yi8 interfaceC885730Yi8 = new InterfaceC885730Yi8() { // from class: X.0Yi7
                        @Override // X.InterfaceC885730Yi8
                        public final void LIZ() {
                            runnable.run();
                        }
                    };
                    this.LIZ.put(Integer.valueOf(runnable.hashCode()), interfaceC885730Yi8);
                    RecyclerView recyclerViewQ0 = this.LIZIZ.Q0();
                    RecyclerView.LayoutManager layoutManager = null;
                    if (recyclerViewQ0 != null) {
                        layoutManager = recyclerViewQ0.getLayoutManager();
                    }
                    if ((layoutManager instanceof SearchMixNewLinearLayoutManager) && (searchMixNewLinearLayoutManager = (SearchMixNewLinearLayoutManager) layoutManager) != null) {
                        searchMixNewLinearLayoutManager.c.LIZIZ().add(interfaceC885730Yi8);
                    }
                }

                @Override // X.InterfaceC884120YfX
                public final void LLZLI(FeedStructModel node, int i) {
                    Intrinsics.checkNotNullParameter(node, "node");
                }

                @Override // X.InterfaceC884120YfX
                public final void LIZ(int i, final int i2) {
                    RecyclerView recyclerViewQ0 = this.LIZIZ.Q0();
                    if (recyclerViewQ0 != null) {
                        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(recyclerViewQ0.getContext()) { // from class: X.0OHg
                            @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
                            public final void onTargetFound(View targetView, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
                                Intrinsics.checkNotNullParameter(targetView, "targetView");
                                Intrinsics.checkNotNullParameter(state, "state");
                                Intrinsics.checkNotNullParameter(action, "action");
                                super.onTargetFound(targetView, state, action);
                                int iCalculateDxToMakeVisible = calculateDxToMakeVisible(targetView, getHorizontalSnapPreference());
                                int iCalculateDyToMakeVisible = calculateDyToMakeVisible(targetView, -1);
                                int iCalculateTimeForDeceleration = calculateTimeForDeceleration((int) Math.sqrt((iCalculateDxToMakeVisible * iCalculateDxToMakeVisible) + (iCalculateDyToMakeVisible * iCalculateDyToMakeVisible)));
                                if (iCalculateTimeForDeceleration > 0) {
                                    action.update(-iCalculateDxToMakeVisible, (-iCalculateDyToMakeVisible) - i2, iCalculateTimeForDeceleration, this.mDecelerateInterpolator);
                                }
                            }
                        };
                        linearSmoothScroller.setTargetPosition(i);
                        RecyclerView.LayoutManager layoutManager = recyclerViewQ0.getLayoutManager();
                        if (layoutManager != null) {
                            layoutManager.startSmoothScroll(linearSmoothScroller);
                        }
                    }
                }

                @Override // X.InterfaceC884120YfX
                public final void scrollToPositionWithOffset(int i, int i2) {
                    RecyclerView recyclerViewQ0 = this.LIZIZ.Q0();
                    if (recyclerViewQ0 != null) {
                        if (recyclerViewQ0.getLayoutManager() instanceof LinearLayoutManager) {
                            RecyclerView.LayoutManager layoutManager = recyclerViewQ0.getLayoutManager();
                            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                            ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(i, i2);
                        } else {
                            if (!(recyclerViewQ0.getLayoutManager() instanceof StaggeredGridLayoutManager)) {
                                return;
                            }
                            RecyclerView.LayoutManager layoutManager2 = recyclerViewQ0.getLayoutManager();
                            Intrinsics.checkNotNull(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager");
                            ((StaggeredGridLayoutManager) layoutManager2).scrollToPositionWithOffset(i, i2);
                        }
                    }
                }
            };
        }
        return this.e;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0YPt] */
    @Override // X.InterfaceC891850Ys0
    public C0YR8 LLJJIJIIJIL() {
        if (this.f == null) {
            this.f = new C0YR8() { // from class: X.0YPt
                @Override // X.C0YR8
                public final List<Object> LIZIZ() {
                    RecyclerView.LayoutManager layoutManager;
                    LinearLayoutManager linearLayoutManager;
                    int iFindFirstVisibleItemPosition;
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
                    ArrayList arrayList = new ArrayList();
                    RecyclerView recyclerViewQ0 = this.LIZ.Q0();
                    if (recyclerViewQ0 != null) {
                        layoutManager = recyclerViewQ0.getLayoutManager();
                    } else {
                        layoutManager = null;
                    }
                    if (layoutManager instanceof LinearLayoutManager) {
                        linearLayoutManager = (LinearLayoutManager) layoutManager;
                    } else {
                        linearLayoutManager = null;
                    }
                    int iFindLastVisibleItemPosition = 0;
                    if (linearLayoutManager != null) {
                        iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                        iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition != -1 && iFindLastVisibleItemPosition != -1) {
                            if (iFindFirstVisibleItemPosition <= iFindLastVisibleItemPosition) {
                            }
                            return arrayList;
                        }
                        return CollectionsKt__CollectionsKt.emptyList();
                    }
                    iFindFirstVisibleItemPosition = 0;
                    while (true) {
                        RecyclerView recyclerViewQ02 = this.LIZ.Q0();
                        if (recyclerViewQ02 != null && (viewHolderFindViewHolderForAdapterPosition = recyclerViewQ02.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition)) != null) {
                            arrayList.add(viewHolderFindViewHolderForAdapterPosition);
                        }
                        if (iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
                            break;
                        }
                        iFindFirstVisibleItemPosition++;
                    }
                    return arrayList;
                }

                @Override // X.C0YR8
                public final Integer LIZ(Aweme aweme) {
                    C874120YAt c874120YAt;
                    Object next;
                    List<CachalotCard<?>> listLLZZZZ;
                    BusinessDataItem businessDataItem;
                    Object data;
                    Aweme awemeLLLZLZ;
                    String aid;
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    C0ZHL c0zhlB0 = this.LIZ.B0();
                    if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
                        Iterator<T> it = c874120YAt.LIZIZ().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (next instanceof InterfaceC891850Ys0) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        if (!(next instanceof InterfaceC891850Ys0)) {
                            next = null;
                        }
                        InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next;
                        if (interfaceC891850Ys0 != null && (listLLZZZZ = interfaceC891850Ys0.LLZZZZ()) != null) {
                            Iterator<T> it2 = listLLZZZZ.iterator();
                            while (it2.hasNext()) {
                                CachalotCard cachalotCard = (CachalotCard) it2.next();
                                FeedStructModel model = cachalotCard.getModel();
                                if (model != null && (businessDataItem = model.getBusinessDataItem()) != null && (data = businessDataItem.getData()) != null) {
                                    ISearchService.LIZ.getClass();
                                    ISearchService iSearchServiceLIZIZ = ISearchService.Companion.LIZIZ();
                                    if (iSearchServiceLIZIZ != null && (awemeLLLZLZ = iSearchServiceLIZIZ.LLLZLZ(data)) != null && (aid = awemeLLLZLZ.getAid()) != null && Intrinsics.areEqual(aweme.getAid(), aid)) {
                                        return Integer.valueOf(cachalotCard.getBindPosition());
                                    }
                                }
                            }
                        }
                    }
                    return null;
                }
            };
        }
        return this.f;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0ZED] */
    @Override // X.InterfaceC891850Ys0
    public RecyclerViewAbstract e() {
        if (this.d == null) {
            this.d = new RecyclerViewAbstract() { // from class: X.0ZED
                public final int LIZ;

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final int LIZIZ() {
                    return -1;
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final int LIZLLL() {
                    return -1;
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final int LJII() {
                    return 0;
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final int LJIIIIZZ(int i) {
                    return 0;
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final int LJIILL() {
                    return 0;
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final int LJIIZILJ(int i) {
                    return 0;
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final boolean LJIJ() {
                    return false;
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final void LJIJI(Runnable runnable) {
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final boolean canScrollVertically() {
                    return false;
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final int computeVerticalScrollOffset() {
                    return 0;
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final int getFirstVisibleItemPosition() {
                    return -1;
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final int getPaddingTop() {
                    return 0;
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final RecyclerView getRecyclerView() {
                    return null;
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final int getOrientation() {
                    return this.LIZ;
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final int LJIIJJI() {
                    return RecyclerViewAbstract.DefaultImpls.getLastCompletelyVisibleItemPosition(this);
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final Context getContext() {
                    return RecyclerViewAbstract.DefaultImpls.getContext(this);
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final void LJI(OnScrollListenerOnce onScrollListenerOnce) {
                    RecyclerViewAbstract.DefaultImpls.addOnScrollListenerOnce(this, onScrollListenerOnce);
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final void LJIIL(w listener) {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final void LJ(Runnable runnable) {
                    Intrinsics.checkNotNullParameter(runnable, "runnable");
                    runnable.run();
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final void LJIIJ(View.OnLayoutChangeListener listener) {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    RecyclerView recyclerViewQ0 = this.LIZIZ.Q0();
                    if (recyclerViewQ0 != null) {
                        recyclerViewQ0.removeOnLayoutChangeListener(listener);
                    }
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final void LJIILIIL(C0ZIV listener) {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    RecyclerView recyclerViewQ0 = this.LIZIZ.Q0();
                    if (recyclerViewQ0 != null) {
                        recyclerViewQ0.addOnLayoutChangeListener(listener);
                    }
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final void LJIILLIIL(w listener) {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    RecyclerView recyclerViewQ0 = this.LIZIZ.Q0();
                    if (recyclerViewQ0 != null) {
                        recyclerViewQ0.addOnScrollListener(new ASListenerS12S0100000_21(listener, 7));
                    }
                }

                {
                    RecyclerView.LayoutManager layoutManager;
                    RecyclerView recyclerViewQ0 = this.LIZIZ.Q0();
                    if (recyclerViewQ0 != null) {
                        layoutManager = recyclerViewQ0.getLayoutManager();
                    } else {
                        layoutManager = null;
                    }
                    int i = 0;
                    if (layoutManager instanceof LinearLayoutManager) {
                        RecyclerView recyclerViewQ02 = this.LIZIZ.Q0();
                        RecyclerView.LayoutManager layoutManager2 = recyclerViewQ02 != null ? recyclerViewQ02.getLayoutManager() : null;
                        Intrinsics.checkNotNull(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                        if (((LinearLayoutManager) layoutManager2).getOrientation() == 0) {
                            i = 1;
                        }
                    }
                    this.LIZ = i;
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final void LJIIIZ(final a0.b runnable) {
                    RecyclerView.ItemAnimator itemAnimator;
                    Intrinsics.checkNotNullParameter(runnable, "runnable");
                    RecyclerView recyclerViewQ0 = this.LIZIZ.Q0();
                    if (recyclerViewQ0 != null && recyclerViewQ0.getItemAnimator() != null) {
                        RecyclerView recyclerViewQ02 = this.LIZIZ.Q0();
                        if (recyclerViewQ02 != null && (itemAnimator = recyclerViewQ02.getItemAnimator()) != null) {
                            itemAnimator.isRunning(new InterfaceC1362310lRi() { // from class: X.0ZEt
                                @Override // X.InterfaceC1362310lRi
                                public final void LIZ() {
                                    runnable.run();
                                }
                            });
                            return;
                        }
                        return;
                    }
                    runnable.run();
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final void LJIILJJIL(HashMap<Integer, Integer> map, Function0<Unit> function0) {
                    RecyclerViewAbstract.DefaultImpls.LIZ(map, function0);
                }
            };
        }
        return this.d;
    }

    @Override // X.InterfaceC891850Ys0
    public View LJJIJL() {
        Context context;
        View view = this.h;
        if (view == null) {
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 != null) {
                context = c0zhlB0.LIZ;
            } else {
                context = null;
            }
            view = new View(context);
        }
        return view;
    }

    @Override // X.InterfaceC891850Ys0
    public View getFeedView() {
        Context context;
        View view = this.g;
        if (view == null) {
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 != null) {
                context = c0zhlB0.LIZ;
            } else {
                context = null;
            }
            view = new View(context);
        }
        return view;
    }

    public final void a1(RecyclerView recyclerView) {
        this.h = recyclerView;
    }

    public void I0(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // X.InterfaceC891850Ys0
    public String LJJ(FeedStructModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return null;
    }

    @Override // X.InterfaceC891850Ys0
    public void LJJJJLI(InterfaceC893530Yui DetailPageStatusListener) {
        Intrinsics.checkNotNullParameter(DetailPageStatusListener, "DetailPageStatusListener");
    }

    @Override // X.InterfaceC891850Ys0
    public void LJLI(C0ZFY observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
    }

    @Override // X.InterfaceC891850Ys0
    public void LJLLLLLL(InterfaceC893530Yui DetailPageStatusListener) {
        Intrinsics.checkNotNullParameter(DetailPageStatusListener, "DetailPageStatusListener");
    }

    @Override // X.InterfaceC891850Ys0
    public void LLJLIL(C0ZFY observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
    }

    @Override // X.InterfaceC891850Ys0
    public Integer LLZZJLIL(FeedStructModel structModel) {
        Intrinsics.checkNotNullParameter(structModel, "structModel");
        return null;
    }

    public void f1(ViewTreeObserver.OnGlobalLayoutListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    public void g1(Function1<? super Integer, Unit> fetchCardInfo) {
        Intrinsics.checkNotNullParameter(fetchCardInfo, "fetchCardInfo");
    }

    public void h1(ViewTreeObserver.OnGlobalLayoutListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    public void i1(FeedModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.InterfaceC891850Ys0
    public Integer o(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public void u(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
    }

    @Override // X.InterfaceC891850Ys0
    public void I(AbstractC887460Ykv<?> card, int i) {
        Intrinsics.checkNotNullParameter(card, "card");
    }

    @Override // X.InterfaceC891850Ys0
    public void LLILL(AbstractC887460Ykv<?> card, int i) {
        Intrinsics.checkNotNullParameter(card, "card");
    }

    @Override // X.InterfaceC891850Ys0
    public FeedStructModel LLZLLLL(Function2<Object, ? super Long, Boolean> condition, long j) {
        Intrinsics.checkNotNullParameter(condition, "condition");
        return null;
    }

    public void e1(int i, Function1<? super Integer, Unit> fetchCardInfo) {
        Intrinsics.checkNotNullParameter(fetchCardInfo, "fetchCardInfo");
    }

    @Override // X.InterfaceC891850Ys0
    public <T> void f(Class<T> clazz, Function0<? extends T> provider) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(provider, "provider");
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        L0(this, view, bundle);
        this.g = view;
        this.h = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cj);
    }
}
