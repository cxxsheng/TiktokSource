package X;

import android.content.Context;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.core.BPEATransmit;
import com.bytedance.locallife.aweme.groupon.basic.utils.NearbyExtensionUtils;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshScene;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.backtop.backtopbutton.Direction;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.api.NearbyGroupBuyCardActionHandler;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.manager.GrouponFeedbackManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.NearbyC2FeedPrerenderManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.NearbyC2FeedPrerenderPoolManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.NearbyC2FeedScrollForPrerenderListener;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.Scene;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.play.NearbyC2FeedPlayStrategy;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.vh.NearbyDualFeedViewModel;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.view.DelegateLayoutManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyC2DialogHelper;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTab;
import com.bytedance.locallife.aweme.groupon.container.impl.viewmodel.NearbyC2HomepageRequestViewModel;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedJatoBoostExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedLynxImageOptManager;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedPreRenderExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedRefreshOptExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedSlideBoostCpuExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedSlowMethodExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.NearbyC2Feed;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.api.NearbyC2FeedRequestViewModel;
import com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2FeedPreloadManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* renamed from: X.0bcN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC984520bcN<ITEM extends C2Model, ReqParams> implements InterfaceC972370bIm, InterfaceC980900bWX, InterfaceC985870beY, InterfaceC991420bnV, InterfaceC1003420c6r {
    public final C985910bec A;
    public final GrouponFeedbackManager B;
    public final C984690bce C;
    public final List<ITEM> D;
    public NearbyC2FeedData<ITEM> E;
    public boolean F;
    public final C1003430c6s G;
    public final C934270aJK H;
    public final C981710bXq I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f2761J;
    public int K;
    public final NearbyC2FeedPrerenderPoolManager L;
    public final NearbyC2FeedPrerenderManager M;
    public final NearbyC2FeedScrollForPrerenderListener N;

    /* renamed from: O, reason: collision with root package name */
    public final C984930bd2 f2762O;
    public final C984790bco P;
    public final C1002760c5n Q;
    public final C984950bd4 R;
    public final C985240bdX S;
    public boolean T;
    public boolean U;
    public boolean V;
    public final NearbyPageType a;
    public final LifecycleOwner b;
    public final InterfaceC981130bWu c;
    public final List<InterfaceC972570bJ6> d;
    public final C989130bjo e;
    public final boolean f;
    public final InterfaceC973680bKt g;
    public final FeedSwipeRefreshLayout h;
    public final C1B2O i;
    public final NearbyContainerViewModel j;
    public final AbstractC976890bQ4 k;
    public final C985950beg l;

    /* renamed from: m, reason: collision with root package name */
    public final NearbyDualFeedViewModel f2763m;
    public final C980760bWJ n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final ArrayList<AbstractC988070bi6> s;

    /* renamed from: t, reason: collision with root package name */
    public final NearbyC2FmpManager f2764t;
    public final NearbyC2FeedPreloadManager u;
    public int v;
    public boolean w;
    public final C985670beE x;
    public final NearbyC2FeedPlayStrategy y;
    public final C2Feed z;

    @Override // X.InterfaceC1003420c6r
    public final boolean LIZ() {
        return false;
    }

    @Override // X.InterfaceC1003420c6r
    public final int LJ() {
        return 0;
    }

    @Override // X.InterfaceC983710bb4
    public final List<String> cG() {
        return null;
    }

    @Override // X.InterfaceC983710bb4
    public final boolean lh0(Integer num, String str) {
        return false;
    }

    @Override // X.InterfaceC980900bWX
    public final InterfaceC983250baK vi1(int i) {
        return null;
    }

    @Override // X.InterfaceC980900bWX
    public final boolean Nf() {
        return this.f2761J;
    }

    @Override // X.InterfaceC991420bnV
    public final void LJJJJLI() {
        this.Q.al1();
    }

    @Override // X.InterfaceC980900bWX
    public final RecyclerView gX() {
        return this.z.getRecyclerView();
    }

    @Override // X.InterfaceC983710bb4
    public final RecyclerView kp() {
        return this.z.getRecyclerView();
    }

    @Override // X.InterfaceC980900bWX
    public final int getScrollOffset() {
        RecyclerView recyclerView = this.z.getRecyclerView();
        if (recyclerView != null) {
            return recyclerView.computeVerticalScrollOffset();
        }
        return -1;
    }

    @Override // X.InterfaceC980900bWX
    public final String G7() {
        NearbyGroupBuyCardActionHandler nearbyGroupBuyCardActionHandler = (NearbyGroupBuyCardActionHandler) this.r.getValue();
        if (nearbyGroupBuyCardActionHandler != null) {
            return nearbyGroupBuyCardActionHandler.LIZIZ();
        }
        return null;
    }

    @Override // X.InterfaceC980900bWX
    public final Integer LJII() {
        RecyclerView recyclerView = this.z.getRecyclerView();
        if (recyclerView != null) {
            return Integer.valueOf(recyclerView.getScrollState());
        }
        return null;
    }

    public final void LJI() {
        C979490bUG.LIZ(new C973600bKl(RefreshScene.NOW, RefreshType.LOAD_MORE, null, null, null, null, false, null, 0, 508), this.g.getPageType());
        if (NearbyC2FeedSlowMethodExp.LIZ()) {
            ThreadPoolHelper.getIOExecutor().execute(new Runnable(this) { // from class: X.0bdG
                public CallbackRunnable _d_p;
                public final /* synthetic */ AbstractC984520bcN<ITEM, ReqParams> a;

                {
                    this.a = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIIIIZZ();
                }
            });
        } else {
            LJIIIIZZ();
        }
    }

    public final void LJIIIIZZ() {
        boolean zTransmitTokenInfo = BPEATransmit.transmitTokenInfo("bpea-nearby_fullscreen_loadmore_trytolocate_getcache_first", "");
        try {
            SimpleLocationHelper.Companion.getINSTANCE().tryToLocate(TokenCert.Companion.with("bpea-nearby_fullscreen_loadmore_trytolocate_getcache_first"), null);
        } finally {
            if (zTransmitTokenInfo) {
                BPEATransmit.restore();
            }
        }
    }

    @Override // X.InterfaceC980900bWX
    public final void showLoading() {
        C2Model c2Model;
        int i = 0;
        LJIIJ(false);
        C2Feed c2Feed = this.z;
        ArrayList arrayList = new ArrayList();
        C989130bjo c989130bjo = this.e;
        if (c989130bjo != null && (c2Model = c989130bjo.LIZJ) != null) {
            arrayList.add(c2Model);
        }
        ArrayList arrayList2 = new ArrayList();
        do {
            arrayList2.add(new C985050bdE());
            i++;
        } while (i < 6);
        arrayList.addAll(arrayList2);
        C2Feed.feed$default(c2Feed, arrayList, false, false, false, 0, 30, null);
    }

    @Override // X.InterfaceC983710bb4
    public final Pair<Integer, Integer> Ri() {
        RecyclerView.LayoutManager layoutManager;
        int iFindFirstVisibleItemPosition;
        int iFindLastVisibleItemPosition;
        RecyclerView recyclerView = this.z.getRecyclerView();
        if (recyclerView != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
            if (layoutManager instanceof LinearLayoutManager) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            } else if (layoutManager instanceof GridLayoutManager) {
                LinearLayoutManager linearLayoutManager2 = (LinearLayoutManager) layoutManager;
                iFindFirstVisibleItemPosition = linearLayoutManager2.findFirstVisibleItemPosition();
                iFindLastVisibleItemPosition = linearLayoutManager2.findLastVisibleItemPosition();
            } else if (layoutManager instanceof StaggeredGridLayoutManager) {
                StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
                int spanCount = staggeredGridLayoutManager.getSpanCount();
                int[] iArr = new int[spanCount];
                int spanCount2 = staggeredGridLayoutManager.getSpanCount();
                int[] iArr2 = new int[spanCount2];
                staggeredGridLayoutManager.findFirstVisibleItemPositions(iArr);
                staggeredGridLayoutManager.findLastVisibleItemPositions(iArr2);
                iFindFirstVisibleItemPosition = iArr[0];
                iFindLastVisibleItemPosition = iArr2[0];
                for (int i = 1; i < spanCount; i++) {
                    int i2 = iArr[i];
                    if (iFindFirstVisibleItemPosition > i2) {
                        iFindFirstVisibleItemPosition = i2;
                    }
                }
                for (int i3 = 1; i3 < spanCount2; i3++) {
                    int i4 = iArr2[i3];
                    if (iFindLastVisibleItemPosition < i4) {
                        iFindLastVisibleItemPosition = i4;
                    }
                }
            }
            return TuplesKt.to(Integer.valueOf(iFindFirstVisibleItemPosition), Integer.valueOf(iFindLastVisibleItemPosition));
        }
        return null;
    }

    @Override // X.InterfaceC983710bb4
    public final List<Object> Se1(Function1<Object, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final void LJIIJ(boolean z) {
        if (z) {
            C2Feed c2Feed = this.z;
            c2Feed.f11458t = true;
            c2Feed.u = true;
            SmartRefreshLayout smartRefreshLayout = c2Feed.f;
            if (smartRefreshLayout != null) {
                smartRefreshLayout.setEnabled(true);
                return;
            }
            return;
        }
        C2Feed c2Feed2 = this.z;
        c2Feed2.f11458t = false;
        c2Feed2.u = false;
        SmartRefreshLayout smartRefreshLayout2 = c2Feed2.f;
        if (smartRefreshLayout2 == null) {
            return;
        }
        smartRefreshLayout2.setEnabled(false);
    }

    @Override // X.InterfaceC980900bWX
    public final void LJLZ(RecyclerView.OnScrollListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        RecyclerView recyclerView = this.z.getRecyclerView();
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(listener);
        }
    }

    @Override // X.InterfaceC980900bWX
    public final void removeScrollListener(RecyclerView.OnScrollListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        RecyclerView recyclerView = this.z.getRecyclerView();
        if (recyclerView != null) {
            recyclerView.removeOnScrollListener(listener);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.Scene] */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.Scene] */
    public final void LJIIIZ(NearbyC2FeedData<ITEM> nearbyC2FeedData) {
        RecyclerView recyclerView;
        if (NearbyC2FeedPreRenderExp.LJIIIZ) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = Scene.FEEDS_LOADMORE;
            if (!nearbyC2FeedData.isLoadMore()) {
                objectRef.element = Scene.FEEDS_REFRESH;
            }
            if (!nearbyC2FeedData.isCache() && (recyclerView = this.z.getRecyclerView()) != null) {
                TimonTransmit.android_view_View_post(recyclerView, new Runnable(this) { // from class: X.0bcr
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ AbstractC984520bcN<ITEM, ReqParams> a;

                    {
                        this.a = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        NearbyC2FeedPrerenderManager nearbyC2FeedPrerenderManager = this.a.M;
                        if (nearbyC2FeedPrerenderManager != null) {
                            nearbyC2FeedPrerenderManager.LIZLLL(objectRef.element, Direction.DOWN);
                        }
                    }
                });
            }
        }
    }

    public final void LJIILIIL(boolean z, boolean z2) {
        OScrollStateHelper oScrollStateHelper;
        String aid;
        C2Model c2Model;
        boolean z3 = z2;
        int i = 0;
        if (!NearbyC2FeedRefreshOptExp.LIZ()) {
            z3 = false;
        }
        C2Feed c2Feed = this.z;
        ArrayList arrayList = new ArrayList();
        C989130bjo c989130bjo = this.e;
        if (c989130bjo != null && (c2Model = c989130bjo.LIZJ) != null) {
            arrayList.add(c2Model);
        }
        ArrayList arrayList2 = (ArrayList) this.D;
        Iterator it = arrayList2.iterator();
        int i2 = 0;
        while (true) {
            String desc = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            NearbyC2CardData data = (NearbyC2CardData) ((C2Model) next);
            Intrinsics.checkNotNullParameter(data, "data");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("index:");
            sb.append(i2);
            sb.append(", aweme id:");
            Aweme aweme = data.getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            sb.append(", des:");
            Aweme aweme2 = data.getAweme();
            if (aweme2 != null) {
                desc = aweme2.getDesc();
            }
            sb.append(desc);
            StringBuilderCache.release(sb);
            data.updatePositionInData(i2, Integer.valueOf(this.K));
            C547450LSi.LIZJ(i2, data);
            i2 = i3;
        }
        arrayList.addAll(arrayList2);
        C989130bjo c989130bjo2 = this.e;
        if (c989130bjo2 != null && c989130bjo2.LIZJ != null) {
            i = 1;
        }
        C2Feed.feed$default(c2Feed, arrayList, z, false, z3, i, 4, null);
        if (z3 && (oScrollStateHelper = this.z.o) != null) {
            oScrollStateHelper.LIZLLL(CardContextState.TriggerReason.DATA_CHANGE);
        }
    }

    @Override // X.InterfaceC980900bWX
    public final void TO0(Integer num, boolean z, int i, int i2) {
        RecyclerView.LayoutManager layoutManager;
        RecyclerView recyclerView;
        RecyclerView.LayoutManager layoutManager2;
        if (num != null) {
            num.intValue();
            if (i == 0) {
                if (num.intValue() == 0) {
                    ((NearbyC2Feed) this).j5(false);
                    return;
                } else {
                    if (num.intValue() <= 0 || (recyclerView = this.z.getRecyclerView()) == null || (layoutManager2 = recyclerView.getLayoutManager()) == null) {
                        return;
                    }
                    layoutManager2.smoothScrollToPosition(this.z.getRecyclerView(), new RecyclerView.State(), num.intValue());
                    return;
                }
            }
            RecyclerView recyclerView2 = this.z.getRecyclerView();
            RecyclerView.LayoutManager layoutManager3 = null;
            if (recyclerView2 != null) {
                layoutManager = recyclerView2.getLayoutManager();
            } else {
                layoutManager = null;
            }
            if (layoutManager instanceof DelegateLayoutManager) {
                layoutManager3 = layoutManager;
            }
            DelegateLayoutManager delegateLayoutManager = (DelegateLayoutManager) layoutManager3;
            if (delegateLayoutManager == null) {
                return;
            }
            RecyclerView recyclerView3 = this.z.getRecyclerView();
            new RecyclerView.State();
            delegateLayoutManager.LJIJ(recyclerView3, num.intValue(), i);
        }
    }

    @Override // X.InterfaceC980900bWX
    public final void AF(Integer num, Integer num2, boolean z, int i, int i2) {
        int iIntValue;
        RecyclerView.LayoutManager layoutManager;
        RecyclerView recyclerView;
        RecyclerView.LayoutManager layoutManager2;
        if (num != null) {
            iIntValue = num.intValue() + this.K;
        } else if (num2 == null) {
            return;
        } else {
            iIntValue = num2.intValue();
        }
        if (i == 0) {
            if (iIntValue == 0) {
                ((NearbyC2Feed) this).j5(false);
                return;
            } else {
                if (iIntValue <= 0 || (recyclerView = this.z.getRecyclerView()) == null || (layoutManager2 = recyclerView.getLayoutManager()) == null) {
                    return;
                }
                layoutManager2.smoothScrollToPosition(this.z.getRecyclerView(), new RecyclerView.State(), iIntValue);
                return;
            }
        }
        RecyclerView recyclerView2 = this.z.getRecyclerView();
        RecyclerView.LayoutManager layoutManager3 = null;
        if (recyclerView2 != null) {
            layoutManager = recyclerView2.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if (layoutManager instanceof DelegateLayoutManager) {
            layoutManager3 = layoutManager;
        }
        DelegateLayoutManager delegateLayoutManager = (DelegateLayoutManager) layoutManager3;
        if (delegateLayoutManager == null) {
            return;
        }
        RecyclerView recyclerView3 = this.z.getRecyclerView();
        new RecyclerView.State();
        delegateLayoutManager.LJIJ(recyclerView3, iIntValue, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v36, types: [X.0bd2] */
    public AbstractC984520bcN(NearbyPageType pageType, C990460blx lifecycleOwner, InterfaceC981130bWu c2Container, List playControllers, C989130bjo c989130bjo, boolean z, C986050beq c986050beq, C981140bWv c2Context, NearbyC2DialogHelper halfDialogHelper) {
        AbstractC976890bQ4 abstractC976890bQ4;
        C985950beg c985950beg;
        C985670beE c985670beE;
        FragmentActivity fragmentActivity;
        NearbyC2FeedPrerenderPoolManager nearbyC2FeedPrerenderPoolManager;
        NearbyC2FeedPrerenderManager nearbyC2FeedPrerenderManager;
        NearbyC2FeedScrollForPrerenderListener nearbyC2FeedScrollForPrerenderListener;
        C984790bco c984790bco;
        RecyclerView.RecycledViewPool recycledViewPool;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(c2Container, "c2Container");
        Intrinsics.checkNotNullParameter(playControllers, "playControllers");
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        Intrinsics.checkNotNullParameter(halfDialogHelper, "halfDialogHelper");
        this.a = pageType;
        this.b = lifecycleOwner;
        this.c = c2Container;
        this.d = playControllers;
        this.e = c989130bjo;
        this.f = z;
        this.g = c2Context;
        FeedSwipeRefreshLayout feedSwipeRefreshLayoutLJIIIIZZ = c2Container.LJIIIIZZ();
        this.h = feedSwipeRefreshLayoutLJIIIIZZ;
        C1B2O fragment = c2Context.getFragment();
        this.i = fragment;
        this.j = c2Context.LJII();
        NearbyPageType pageType2 = c2Context.getPageType();
        Intrinsics.checkNotNullParameter(pageType2, "pageType");
        C985240bdX c985240bdX = null;
        if (fragment != null && fragment.getActivity() != null) {
            NearbyExtensionUtils.LIZ.getClass();
            if (NearbyExtensionUtils.LJIILJJIL(pageType2)) {
                abstractC976890bQ4 = (AbstractC976890bQ4) ViewModelProviders.of(fragment, new C1007090cCm(pageType2)).get(NearbyC2HomepageRequestViewModel.class);
            } else {
                abstractC976890bQ4 = (AbstractC976890bQ4) ViewModelProviders.of(fragment, new C1007090cCm(pageType2)).get(NearbyC2FeedRequestViewModel.class);
            }
        } else {
            abstractC976890bQ4 = null;
        }
        Intrinsics.checkNotNull(abstractC976890bQ4);
        this.k = abstractC976890bQ4;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (fragment.getActivity() != null) {
            c985950beg = (C985950beg) ViewModelProviders.of(fragment).get("nearby_c2_feed_waiting_mob", C985950beg.class);
        } else {
            c985950beg = null;
        }
        this.l = c985950beg;
        NearbyDualFeedViewModel nearbyDualFeedViewModel = (NearbyDualFeedViewModel) ViewModelProviders.of(fragment).get(NearbyDualFeedViewModel.class);
        NearbyPageType pageType3 = c2Context.getPageType();
        nearbyDualFeedViewModel.getClass();
        Intrinsics.checkNotNullParameter(pageType3, "<set-?>");
        nearbyDualFeedViewModel.c = pageType3;
        this.f2763m = nearbyDualFeedViewModel;
        this.n = (C980760bWJ) c2Context.LIZJ(C980760bWJ.class);
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, (AbstractC984520bcN<C2Model, Object>) 204));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, (AbstractC984520bcN<C2Model, Object>) 201));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, (AbstractC984520bcN<C2Model, Object>) 203));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, (AbstractC984520bcN<C2Model, Object>) 202));
        this.r = lazy;
        ArrayList<AbstractC988070bi6> arrayList = new ArrayList<>();
        this.s = arrayList;
        C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
        this.f2764t = C973550bKg.LIZIZ(c2Context.getPageType());
        C972830bJW<NearbyC2FeedPreloadManager> c972830bJW2 = NearbyC2FeedPreloadManager.f8721O;
        this.u = C974770bMe.LIZ(c2Context.getPageType());
        if (c986050beq != null) {
            c985670beE = c986050beq.LIZJ();
        } else {
            c985670beE = new C985670beE(3, 3, 5, 5, 8, 8, 8, 21, 16);
        }
        this.x = c985670beE;
        NearbyC2FeedPlayStrategy nearbyC2FeedPlayStrategy = new NearbyC2FeedPlayStrategy(playControllers, halfDialogHelper);
        lifecycleOwner.c.addObserver(nearbyC2FeedPlayStrategy);
        this.y = nearbyC2FeedPlayStrategy;
        C2Feed c2FeedWithConfig = C2Feed.Companion.withConfig(feedSwipeRefreshLayoutLJIIIIZZ, new ALambdaS930S0100000_46(this, (AbstractC984520bcN<C2Model, Object>) 76));
        this.z = c2FeedWithConfig;
        final NearbyC2Feed nearbyC2Feed = (NearbyC2Feed) this;
        C985910bec c985910bec = new C985910bec(c2Context, (NearbyGroupBuyCardActionHandler) lazy.getValue(), nearbyC2FeedPlayStrategy, nearbyC2FeedPlayStrategy, c985670beE, arrayList, c2FeedWithConfig.getRecyclerView(), this, nearbyC2Feed, 2144);
        this.A = c985910bec;
        this.B = new GrouponFeedbackManager(c985910bec);
        Context context = feedSwipeRefreshLayoutLJIIIIZZ.getContext();
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        C984690bce c984690bceLIZ = C984980bd7.LIZ(fragmentActivity);
        this.C = c984690bceLIZ;
        this.D = new ArrayList();
        this.G = new C1003430c6s(ExtKt.LJ(c985670beE.LIZJ), ExtKt.LJ(c985670beE.LIZLLL), ExtKt.LJ(c985670beE.LJ), z, ContextCompat.getDrawable(feedSwipeRefreshLayoutLJIIIIZZ.getContext(), R.drawable.__res_0x7f084993), new InterfaceC1003420c6r() { // from class: X.0bd5
            @Override // X.InterfaceC1003420c6r
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1003420c6r
            public final int LJ() {
                return 0;
            }

            @Override // X.InterfaceC1003420c6r
            public final int LIZLLL() {
                return ((NearbyC2Feed) nearbyC2Feed).LIZLLL();
            }

            @Override // X.InterfaceC1003420c6r
            public final C1910480zhr LIZIZ(int i) {
                return ((NearbyC2Feed) nearbyC2Feed).LIZIZ(i);
            }

            @Override // X.InterfaceC1003420c6r
            public final String LIZJ(int i) {
                return ((NearbyC2Feed) nearbyC2Feed).LIZJ(i);
            }
        }, pageType);
        this.H = new C934270aJK();
        this.I = new C981710bXq(c2Context, c2FeedWithConfig);
        if (NearbyC2FeedPreRenderExp.LJIIIZ) {
            RecyclerView recyclerView = c2FeedWithConfig.getRecyclerView();
            if (recyclerView != null) {
                recycledViewPool = recyclerView.getRecycledViewPool();
            } else {
                recycledViewPool = null;
            }
            nearbyC2FeedPrerenderPoolManager = new NearbyC2FeedPrerenderPoolManager(recycledViewPool);
        } else {
            nearbyC2FeedPrerenderPoolManager = null;
        }
        this.L = nearbyC2FeedPrerenderPoolManager;
        if (NearbyC2FeedPreRenderExp.LJIIIZ) {
            nearbyC2FeedPrerenderManager = new NearbyC2FeedPrerenderManager(c2FeedWithConfig.getRecyclerView(), nearbyC2FeedPrerenderPoolManager, c2FeedWithConfig.getMDataList());
        } else {
            nearbyC2FeedPrerenderManager = null;
        }
        this.M = nearbyC2FeedPrerenderManager;
        if (NearbyC2FeedPreRenderExp.LJIIIZ) {
            nearbyC2FeedScrollForPrerenderListener = new NearbyC2FeedScrollForPrerenderListener(c984690bceLIZ, nearbyC2FeedPrerenderManager);
        } else {
            nearbyC2FeedScrollForPrerenderListener = null;
        }
        this.N = nearbyC2FeedScrollForPrerenderListener;
        this.f2762O = new InterfaceC987570bhI() { // from class: X.0bd2
            @Override // X.InterfaceC987570bhI
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC987570bhI
            public final void LJ(boolean z2) {
            }

            @Override // X.InterfaceC987570bhI
            public final void LJJIIJZLJL() {
            }

            @Override // X.InterfaceC987570bhI
            public final void LJJI() {
                MainThreadExecutor mainThreadExecutor = MainThreadExecutor.INSTANCE;
                final AbstractC984520bcN<C2Model, Object> abstractC984520bcN = nearbyC2Feed;
                mainThreadExecutor.execute(new Runnable() { // from class: X.0beG
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C972830bJW<NearbyC2FeedLynxImageOptManager> c972830bJW3 = NearbyC2FeedLynxImageOptManager.LIZIZ;
                        NearbyC2FeedLynxImageOptManager nearbyC2FeedLynxImageOptManagerLIZ = C985710beI.LIZ(abstractC984520bcN.a);
                        if (nearbyC2FeedLynxImageOptManagerLIZ != null) {
                            nearbyC2FeedLynxImageOptManagerLIZ.LIZ = true;
                        }
                        NearbyC2FeedPrerenderManager nearbyC2FeedPrerenderManager2 = abstractC984520bcN.M;
                        if (nearbyC2FeedPrerenderManager2 != null) {
                            nearbyC2FeedPrerenderManager2.LJII = true;
                            nearbyC2FeedPrerenderManager2.LIZLLL(Scene.FMP_COMPLETE, Direction.DOWN);
                        }
                        C985720beJ.LIZ();
                    }
                });
            }

            @Override // X.InterfaceC987570bhI
            public final void LJIIIIZZ(String area, boolean z2) {
                Intrinsics.checkNotNullParameter(area, "area");
            }
        };
        if (!NearbyC2FeedJatoBoostExp.LIZ() && !NearbyC2FeedSlideBoostCpuExp.LIZ()) {
            c984790bco = 0;
        } else {
            c984790bco = new RecyclerView.OnScrollListener() { // from class: X.0bco
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                    if (i != 0) {
                        if (i == 1) {
                            if (NearbyC2FeedJatoBoostExp.LIZ()) {
                                C1916850zs8.LIZ("life_groupon_feed_scroll");
                            }
                            if (NearbyC2FeedSlideBoostCpuExp.LIZ()) {
                                C1917040zsR.LIZIZ(((C2070207x3) NearbyC2FeedSlideBoostCpuExp.LIZIZ.getValue()).LIZ());
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (NearbyC2FeedJatoBoostExp.LIZ()) {
                        C1916850zs8.LIZIZ("life_groupon_feed_scroll");
                    }
                    if (!NearbyC2FeedSlideBoostCpuExp.LIZ()) {
                        return;
                    }
                    C1917040zsR.LIZ();
                }
            };
        }
        this.P = c984790bco;
        this.Q = (C1002760c5n) ViewModelProviders.of(c2Context.getLifecycleOwner().a).get(C1002760c5n.class);
        this.R = new C984950bd4();
        if (C985230bdW.LIZJ(pageType, false)) {
            c985240bdX = new C985240bdX(FeedTab.RECOMMEND.getTabId(), c2Context, c2FeedWithConfig);
            c985240bdX.LJII = nearbyC2FeedPrerenderManager;
            C985270bda c985270bda = c985240bdX.LJI;
            if (c985270bda != null) {
                c985270bda.LJIIIIZZ = nearbyC2FeedPrerenderManager;
            }
        }
        this.S = c985240bdX;
        this.T = true;
        this.U = true;
        this.V = true;
    }
}
