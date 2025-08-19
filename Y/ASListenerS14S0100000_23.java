package Y;

import X.AbstractC1017770cU0;
import X.AbstractC1017850cU8;
import X.C018I;
import X.C0LRS;
import X.C1006000cB1;
import X.C1012670cLm;
import X.C1012750cLu;
import X.C1916850zs8;
import X.C1917040zsR;
import X.C423901e6;
import X.C934270aJK;
import X.C972830bJW;
import X.C979750bUg;
import X.C979890bUu;
import X.C981620bXh;
import X.C982670bZO;
import X.C982690bZQ;
import X.C982850bZg;
import X.C983110ba6;
import X.C983130ba8;
import X.C983150baA;
import X.C983270baM;
import X.C983280baN;
import X.C984560bcR;
import X.C984650bca;
import X.C984660bcb;
import X.C984690bce;
import X.C987510bhC;
import X.C988560bit;
import X.C991710bny;
import X.InterfaceC982860bZh;
import X.InterfaceC983120ba7;
import X.InterfaceC991700bnx;
import X.RunnableC991670bnu;
import X.ViewOnLayoutChangeListenerC1012680cLn;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.locallife.aweme.groupon.basic.session.SessionParamsType;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.backtop.backtopbutton.Direction;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.NearbyC2FeedPrerenderManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.UtilsKt;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.play.controller.NearbyC2RefreshPlayController;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHalfDialogManager;
import com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2FeedComponent;
import com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2HalfScreenComponent;
import com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2PageControlComponent;
import com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2SessionComponent;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.scroll_prerender.FeedPrerenderManager;
import com.bytedance.locallife.aweme.groupon.guesslike.view.feedlist.GuessLikeAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ai.presenter.ECAiSearchResultListPresenter;
import com.ss.android.ugc.aweme.ai.presenter.ECAiSearchResultListPresenter$startListenListScroll$1;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.DopSimpleScroller;
import com.ss.android.ugc.aweme.bizmodule.c2feed.monitor.NearbyFeedDurationMgr;
import com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component.GrouponFeedPlayStrategyComponent;
import com.ss.android.ugc.aweme.container.c2.NearbyC2Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.LiveAdSupportService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateManagerV2;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateRequest;
import com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.tab2.item_show.ScrollVisibleObserver;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public class ASListenerS14S0100000_23 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 0:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 1:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            case 2:
                onScrollStateChanged$2(this, recyclerView, i);
                break;
            case 3:
                onScrollStateChanged$3(this, recyclerView, i);
                break;
            case 4:
                onScrollStateChanged$4(this, recyclerView, i);
                break;
            case 5:
            case 8:
            case 13:
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
            case 6:
                onScrollStateChanged$5(this, recyclerView, i);
                break;
            case 7:
                onScrollStateChanged$6(this, recyclerView, i);
                break;
            case 9:
                onScrollStateChanged$7(this, recyclerView, i);
                break;
            case 10:
                onScrollStateChanged$8(this, recyclerView, i);
                break;
            case 11:
                onScrollStateChanged$9(this, recyclerView, i);
                break;
            case 12:
                onScrollStateChanged$10(this, recyclerView, i);
                break;
            case 14:
                onScrollStateChanged$11(this, recyclerView, i);
                break;
            case 15:
                onScrollStateChanged$12(this, recyclerView, i);
                break;
            case 16:
                onScrollStateChanged$13(this, recyclerView, i);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onScrollStateChanged$14(this, recyclerView, i);
                break;
            case 18:
                onScrollStateChanged$15(this, recyclerView, i);
                break;
            case 19:
                onScrollStateChanged$16(this, recyclerView, i);
                break;
            case 20:
                onScrollStateChanged$17(this, recyclerView, i);
                break;
            case 21:
                onScrollStateChanged$18(this, recyclerView, i);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                super.onScrollStateChanged(recyclerView, i);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onScrollStateChanged$20(this, recyclerView, i);
                break;
            case 24:
                onScrollStateChanged$21(this, recyclerView, i);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) throws NumberFormatException {
        switch (this.$t) {
            case 2:
                onScrolled$0(this, recyclerView, i, i2);
                break;
            case 3:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            case 4:
                onScrolled$2(this, recyclerView, i, i2);
                break;
            case 5:
                onScrolled$3(this, recyclerView, i, i2);
                break;
            case 6:
                onScrolled$4(this, recyclerView, i, i2);
                break;
            case 7:
                onScrolled$5(this, recyclerView, i, i2);
                break;
            case 8:
                onScrolled$6(this, recyclerView, i, i2);
                break;
            case 9:
            case 11:
            case 14:
            case 16:
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
            case 20:
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
            case 10:
                onScrolled$7(this, recyclerView, i, i2);
                break;
            case 12:
                onScrolled$8(this, recyclerView, i, i2);
                break;
            case 13:
                onScrolled$9(this, recyclerView, i, i2);
                break;
            case 15:
                onScrolled$10(this, recyclerView, i, i2);
                break;
            case 18:
                onScrolled$11(this, recyclerView, i, i2);
                break;
            case 19:
                onScrolled$12(this, recyclerView, i, i2);
                break;
            case 21:
                onScrolled$13(this, recyclerView, i, i2);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onScrolled$14(this, recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS14S0100000_23(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onScrollStateChanged$0(ASListenerS14S0100000_23 aSListenerS14S0100000_23, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        final NearbyC2FeedPrerenderManager nearbyC2FeedPrerenderManager = (NearbyC2FeedPrerenderManager) aSListenerS14S0100000_23.l0;
        nearbyC2FeedPrerenderManager.LJ = i;
        if (i == 0) {
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0beu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    nearbyC2FeedPrerenderManager.LIZLLL = false;
                }
            });
        }
    }

    public static final void onScrollStateChanged$1(ASListenerS14S0100000_23 aSListenerS14S0100000_23, RecyclerView recyclerView, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        C983270baM c983270baM = (C983270baM) aSListenerS14S0100000_23.l0;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        c983270baM.b = z;
    }

    public static final void onScrollStateChanged$11(ASListenerS14S0100000_23 aSListenerS14S0100000_23, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            NearbyC2RefreshPlayController nearbyC2RefreshPlayController = NearbyC2RefreshPlayController.LIZ;
            NearbyC2RefreshPlayController.LIZJ(NearbyC2RefreshPlayController.AffectScene.SCROLL);
            ((GrouponFeedPlayStrategyComponent) aSListenerS14S0100000_23.l0).e.LJII(false);
        }
    }

    public static final void onScrollStateChanged$16(ASListenerS14S0100000_23 aSListenerS14S0100000_23, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            ((ScrollVisibleObserver) aSListenerS14S0100000_23.l0).LIZ();
        }
    }

    public static final void onScrollStateChanged$5(ASListenerS14S0100000_23 aSListenerS14S0100000_23, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            ((NearbyC2PageControlComponent) aSListenerS14S0100000_23.l0).LJIJ();
        }
    }

    public static final void onScrollStateChanged$7(ASListenerS14S0100000_23 aSListenerS14S0100000_23, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        final FeedPrerenderManager feedPrerenderManager = (FeedPrerenderManager) aSListenerS14S0100000_23.l0;
        feedPrerenderManager.LJIJJ = i;
        if (i == 0) {
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0bev
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    feedPrerenderManager.LJFF = false;
                }
            });
        }
    }

    public static final void onScrollStateChanged$9(ASListenerS14S0100000_23 aSListenerS14S0100000_23, RecyclerView recyclerView, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        GuessLikeAdapter guessLikeAdapter = (GuessLikeAdapter) aSListenerS14S0100000_23.l0;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        guessLikeAdapter.h = z;
    }

    public static final void onScrollStateChanged$10(ASListenerS14S0100000_23 aSListenerS14S0100000_23, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 1) {
            ECAiSearchResultListPresenter eCAiSearchResultListPresenter = (ECAiSearchResultListPresenter) aSListenerS14S0100000_23.l0;
            eCAiSearchResultListPresenter.p = true;
            if (eCAiSearchResultListPresenter.f8546t == null) {
                eCAiSearchResultListPresenter.f8546t = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()), null, null, new ECAiSearchResultListPresenter$startListenListScroll$1(eCAiSearchResultListPresenter, null), 3, null);
                return;
            }
            return;
        }
        Job job = ((ECAiSearchResultListPresenter) aSListenerS14S0100000_23.l0).f8546t;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        ((ECAiSearchResultListPresenter) aSListenerS14S0100000_23.l0).f8546t = null;
    }

    public static final void onScrollStateChanged$12(ASListenerS14S0100000_23 aSListenerS14S0100000_23, RecyclerView recyclerView, int i) {
        C984690bce c984690bce;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        C984690bce c984690bce2 = ((C984660bcb) aSListenerS14S0100000_23.l0).a.LIZLLL;
        if (c984690bce2 != null) {
            c984690bce2.al1(i);
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if ((!(layoutManager instanceof StaggeredGridLayoutManager) || layoutManager == null) && (c984690bce = ((C984660bcb) aSListenerS14S0100000_23.l0).a.LIZLLL) != null) {
            c984690bce.bl1(0);
        }
    }

    public static final void onScrollStateChanged$14(ASListenerS14S0100000_23 aSListenerS14S0100000_23, RecyclerView recyclerView, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        C984560bcR c984560bcR = (C984560bcR) aSListenerS14S0100000_23.l0;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        c984560bcR.a.LJIIZILJ = z;
        C934270aJK c934270aJK = c984560bcR.j;
        if (c934270aJK != null) {
            c934270aJK.LIZ(recyclerView, i);
        }
        C983130ba8 c983130ba8 = ((C984560bcR) aSListenerS14S0100000_23.l0).a.LJIIIZ;
        if (c983130ba8 != null) {
            c983130ba8.g.setValue(Unit.INSTANCE);
        }
    }

    public static final void onScrollStateChanged$17(ASListenerS14S0100000_23 aSListenerS14S0100000_23, RecyclerView recyclerView, int i) {
        if (i == 0 && ((AbstractC1017770cU0) aSListenerS14S0100000_23.l0).f.getItemCount() > 1) {
            AbstractC1017770cU0 abstractC1017770cU0 = (AbstractC1017770cU0) aSListenerS14S0100000_23.l0;
            if (abstractC1017770cU0.h) {
                abstractC1017770cU0.f.notifyItemChanged(1);
                ((AbstractC1017770cU0) aSListenerS14S0100000_23.l0).h = false;
            }
        }
    }

    public static final void onScrollStateChanged$2(ASListenerS14S0100000_23 aSListenerS14S0100000_23, RecyclerView recyclerView, int i) {
        C983130ba8 c983130ba8;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        InterfaceC983120ba7 interfaceC983120ba7 = ((C983110ba6) aSListenerS14S0100000_23.l0).a.LIZIZ.LJIILJJIL;
        if (interfaceC983120ba7 != null) {
            interfaceC983120ba7.onScrollStateChanged(recyclerView, i);
        }
        C982690bZQ c982690bZQ = ((C983110ba6) aSListenerS14S0100000_23.l0).a;
        if (c982690bZQ != null && (c983130ba8 = c982690bZQ.LJIIIZ) != null) {
            c983130ba8.Yk1(c982690bZQ.LJI, i);
        }
    }

    public static final void onScrollStateChanged$20(ASListenerS14S0100000_23 aSListenerS14S0100000_23, RecyclerView recyclerView, int i) {
        if (i == 0 && ((RecyclerView.Adapter) ((AbstractC1017850cU8) aSListenerS14S0100000_23.l0).g).getItemCount() > 1) {
            AbstractC1017850cU8 abstractC1017850cU8 = (AbstractC1017850cU8) aSListenerS14S0100000_23.l0;
            if (abstractC1017850cU8.i) {
                abstractC1017850cU8.g.notifyItemChanged(1);
                ((AbstractC1017850cU8) aSListenerS14S0100000_23.l0).i = false;
            }
        }
    }

    public static final void onScrollStateChanged$3(ASListenerS14S0100000_23 aSListenerS14S0100000_23, RecyclerView recyclerView, int i) {
        C983130ba8 c983130ba8;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        C983150baA c983150baA = (C983150baA) aSListenerS14S0100000_23.l0;
        c983150baA.j = i;
        InterfaceC983120ba7 interfaceC983120ba7 = c983150baA.a.LIZ.LJIILJJIL;
        if (interfaceC983120ba7 != null) {
            interfaceC983120ba7.onScrollStateChanged(recyclerView, i);
        }
        C982670bZO c982670bZO = ((C983150baA) aSListenerS14S0100000_23.l0).a;
        if (c982670bZO != null && (c983130ba8 = c982670bZO.LJII) != null) {
            c983130ba8.Yk1(c982670bZO.LJFF, i);
        }
        C983130ba8 c983130ba82 = ((C983150baA) aSListenerS14S0100000_23.l0).a.LJII;
        if (c983130ba82 != null) {
            c983130ba82.g.setValue(Unit.INSTANCE);
        }
    }

    public static final void onScrollStateChanged$4(ASListenerS14S0100000_23 aSListenerS14S0100000_23, RecyclerView recyclerView, int i) {
        C984690bce c984690bce;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        C984690bce c984690bce2 = ((C984650bca) aSListenerS14S0100000_23.l0).a.LIZJ;
        if (c984690bce2 != null) {
            c984690bce2.al1(i);
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if ((!(layoutManager instanceof StaggeredGridLayoutManager) || layoutManager == null) && (c984690bce = ((C984650bca) aSListenerS14S0100000_23.l0).a.LIZJ) != null) {
            c984690bce.bl1(0);
        }
    }

    public static final void onScrollStateChanged$13(ASListenerS14S0100000_23 aSListenerS14S0100000_23, RecyclerView recyclerView, int i) {
        C0LRS c0lrsLJJJJL;
        InterfaceC982860bZh interfaceC982860bZhS0;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            InterfaceC982860bZh interfaceC982860bZhS02 = ((C982850bZg) aSListenerS14S0100000_23.l0).b.s0();
            if (interfaceC982860bZhS02 != null && (c0lrsLJJJJL = interfaceC982860bZhS02.LJJJJL()) != null && (interfaceC982860bZhS0 = ((C982850bZg) aSListenerS14S0100000_23.l0).b.s0()) != null) {
                interfaceC982860bZhS0.LJIILIIL(c0lrsLJJJJL.LIZ, c0lrsLJJJJL.LIZIZ, c0lrsLJJJJL.LIZJ);
            }
            C972830bJW<NearbyFeedDurationMgr> c972830bJW = NearbyFeedDurationMgr.LJIILL;
            NearbyFeedDurationMgr nearbyFeedDurationMgrLIZ = C979890bUu.LIZ(((C982850bZg) aSListenerS14S0100000_23.l0).f.getPageType());
            if (nearbyFeedDurationMgrLIZ != null) {
                nearbyFeedDurationMgrLIZ.LJI();
            }
        }
    }

    public static final void onScrollStateChanged$15(ASListenerS14S0100000_23 aSListenerS14S0100000_23, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        Iterator<C981620bXh> it = ((NearbyC2Fragment) aSListenerS14S0100000_23.l0).Q.iterator();
        while (it.hasNext()) {
            it.next().onScrollStateChanged(recyclerView, i);
        }
        if (i != 0) {
            if (i == 1) {
                ((NearbyC2Fragment) aSListenerS14S0100000_23.l0).getClass();
                NearbyC2Fragment nearbyC2Fragment = (NearbyC2Fragment) aSListenerS14S0100000_23.l0;
                C988560bit c988560bit = nearbyC2Fragment.b2;
                if (c988560bit != null) {
                    c988560bit.fl1(C979750bUg.LJIIJ(nearbyC2Fragment.f7938m), "scroll_state", "scroll", SessionParamsType.COMMON_PARAMS);
                    return;
                }
                return;
            }
            return;
        }
        Runnable runnable = ((NearbyC2Fragment) aSListenerS14S0100000_23.l0).G;
        if (runnable != null) {
            runnable.run();
        }
        ((NearbyC2Fragment) aSListenerS14S0100000_23.l0).G = null;
    }

    public static final void onScrollStateChanged$18(ASListenerS14S0100000_23 aSListenerS14S0100000_23, RecyclerView recyclerView, int i) {
        int spanCount;
        super.onScrollStateChanged(recyclerView, i);
        Iterator it = ((ArrayList) ((C1012670cLm) aSListenerS14S0100000_23.l0).C).iterator();
        while (it.hasNext()) {
            RecyclerView.OnScrollListener onScrollListener = (RecyclerView.OnScrollListener) it.next();
            if (onScrollListener != null) {
                onScrollListener.onScrollStateChanged(recyclerView, i);
            }
        }
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) ((C1012670cLm) aSListenerS14S0100000_23.l0).e.getLayoutManager();
        if (staggeredGridLayoutManager == null) {
            return;
        }
        C1012670cLm c1012670cLm = (C1012670cLm) aSListenerS14S0100000_23.l0;
        if ((!c1012670cLm.G && !c1012670cLm.H) || i != 0 || (spanCount = staggeredGridLayoutManager.getSpanCount()) <= 0) {
            return;
        }
        int[] iArr = new int[spanCount];
        staggeredGridLayoutManager.findFirstCompletelyVisibleItemPositions(iArr);
        if (iArr[0] == 0) {
            staggeredGridLayoutManager.invalidateSpanAssignments();
            C1012670cLm c1012670cLm2 = (C1012670cLm) aSListenerS14S0100000_23.l0;
            c1012670cLm2.G = false;
            c1012670cLm2.H = false;
        }
    }

    public static final void onScrollStateChanged$21(ASListenerS14S0100000_23 aSListenerS14S0100000_23, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i != 0) {
            if (i == 1) {
                C983280baN c983280baN = (C983280baN) aSListenerS14S0100000_23.l0;
                if (c983280baN.LIZIZ.LIZJ() == 1) {
                    C1916850zs8.LIZ("life_guess_like_feed_scroll");
                }
                if (c983280baN.LIZIZ.LIZLLL() == 1) {
                    C1917040zsR.LIZIZ(c983280baN.LIZIZ.LIZ());
                    return;
                }
                return;
            }
            return;
        }
        C983280baN c983280baN2 = (C983280baN) aSListenerS14S0100000_23.l0;
        if (c983280baN2.LIZIZ.LIZJ() == 1) {
            C1916850zs8.LIZIZ("life_guess_like_feed_scroll");
        }
        if (c983280baN2.LIZIZ.LIZLLL() != 1) {
            return;
        }
        C1917040zsR.LIZ();
    }

    public static final void onScrollStateChanged$6(ASListenerS14S0100000_23 aSListenerS14S0100000_23, RecyclerView recyclerView, int i) {
        NearbyC2SessionComponent nearbyC2SessionComponent;
        C988560bit c988560bit;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0) {
            if (i != 1) {
                if (i == 2 && (c988560bit = (nearbyC2SessionComponent = (NearbyC2SessionComponent) aSListenerS14S0100000_23.l0).j) != null) {
                    c988560bit.fl1(C979750bUg.LJIIJ(nearbyC2SessionComponent.a.getPageType()), "scroll_state", "scroll", SessionParamsType.COMMON_PARAMS);
                    return;
                }
                return;
            }
            NearbyC2SessionComponent nearbyC2SessionComponent2 = (NearbyC2SessionComponent) aSListenerS14S0100000_23.l0;
            C988560bit c988560bit2 = nearbyC2SessionComponent2.j;
            if (c988560bit2 == null) {
                return;
            }
            c988560bit2.fl1(C979750bUg.LJIIJ(nearbyC2SessionComponent2.a.getPageType()), "scroll_state", "scroll", SessionParamsType.COMMON_PARAMS);
            return;
        }
        NearbyC2SessionComponent nearbyC2SessionComponent3 = (NearbyC2SessionComponent) aSListenerS14S0100000_23.l0;
        C988560bit c988560bit3 = nearbyC2SessionComponent3.j;
        if (c988560bit3 == null) {
            return;
        }
        c988560bit3.fl1(C979750bUg.LJIIJ(nearbyC2SessionComponent3.a.getPageType()), "scroll_state", "idle", SessionParamsType.COMMON_PARAMS);
    }

    public static final void onScrollStateChanged$8(ASListenerS14S0100000_23 aSListenerS14S0100000_23, RecyclerView recyclerView, int i) {
        int top;
        View viewFindViewByPosition;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        C991710bny c991710bny = (C991710bny) aSListenerS14S0100000_23.l0;
        c991710bny.LJI = i;
        if (i != 0) {
            if (i == 1) {
                c991710bny.LJIIJJI = false;
                if (c991710bny.LJIIL == -1) {
                    c991710bny.LJIIL = UtilsKt.LIZLLL(recyclerView)[0];
                    C991710bny c991710bny2 = (C991710bny) aSListenerS14S0100000_23.l0;
                    RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                    if (layoutManager != null && (viewFindViewByPosition = layoutManager.findViewByPosition(((C991710bny) aSListenerS14S0100000_23.l0).LJIIL)) != null) {
                        top = viewFindViewByPosition.getTop();
                    } else {
                        top = 0;
                    }
                    c991710bny2.LJIILIIL = top;
                }
            }
        } else {
            c991710bny.LJIIJJI = true;
            c991710bny.LJIIL = -1;
        }
        C991710bny c991710bny3 = (C991710bny) aSListenerS14S0100000_23.l0;
        for (InterfaceC991700bnx interfaceC991700bnx : c991710bny3.LJFF) {
            interfaceC991700bnx.onScrollStateChanged(recyclerView, i);
            if (i != 0) {
                if (i == 1) {
                    c991710bny3.LJIIJJI = false;
                }
            } else {
                interfaceC991700bnx.LIZJ();
                c991710bny3.LJIIJJI = true;
            }
        }
    }

    public static final void onScrolled$12(ASListenerS14S0100000_23 aSListenerS14S0100000_23, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
    }

    public static final void onScrolled$4(ASListenerS14S0100000_23 aSListenerS14S0100000_23, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
    }

    public static final void onScrolled$5(ASListenerS14S0100000_23 aSListenerS14S0100000_23, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
    }

    public static final void onScrolled$9(ASListenerS14S0100000_23 aSListenerS14S0100000_23, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((DopSimpleScroller) aSListenerS14S0100000_23.l0).LJI(recyclerView);
    }

    public static final void onScrolled$6(ASListenerS14S0100000_23 aSListenerS14S0100000_23, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((NearbyC2FeedComponent) aSListenerS14S0100000_23.l0).LJIJ("feed_scroll");
    }

    public static final void onScrolled$14(ASListenerS14S0100000_23 aSListenerS14S0100000_23, RecyclerView recyclerView, int i, int i2) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        super.onScrolled(recyclerView, i, i2);
        if (i2 < 0 && i2 >= -20 && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(((C1006000cB1) aSListenerS14S0100000_23.l0).e, 0)) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ViewOnLayoutChangeListenerC1012680cLn)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, ((C1006000cB1) aSListenerS14S0100000_23.l0).I);
        }
    }

    public static final void onScrolled$3(ASListenerS14S0100000_23 aSListenerS14S0100000_23, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        NearbyHalfDialogManager nearbyHalfDialogManagerFj = ((NearbyC2HalfScreenComponent) aSListenerS14S0100000_23.l0).fj();
        if (nearbyHalfDialogManagerFj != null) {
            nearbyHalfDialogManagerFj.LJIIIIZZ(recyclerView.getHeight(), recyclerView.computeVerticalScrollOffset() + ((NearbyC2HalfScreenComponent) aSListenerS14S0100000_23.l0).f7945m);
        }
    }

    public static final void onScrolled$0(ASListenerS14S0100000_23 aSListenerS14S0100000_23, RecyclerView recyclerView, int i, int i2) {
        C983130ba8 c983130ba8;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        C983110ba6 c983110ba6 = (C983110ba6) aSListenerS14S0100000_23.l0;
        if (!c983110ba6.j && i2 > 0) {
            c983110ba6.j = true;
        }
        InterfaceC983120ba7 interfaceC983120ba7 = c983110ba6.a.LIZIZ.LJIILJJIL;
        if (interfaceC983120ba7 != null) {
            interfaceC983120ba7.onScrolled(recyclerView, i, i2);
        }
        C982690bZQ c982690bZQ = ((C983110ba6) aSListenerS14S0100000_23.l0).a;
        if (c982690bZQ != null && (c983130ba8 = c982690bZQ.LJIIIZ) != null) {
            c983130ba8.e.setValue(new Triple<>(Integer.valueOf(c982690bZQ.LJI), Integer.valueOf(i), Integer.valueOf(i2)));
        }
    }

    public static final void onScrolled$1(ASListenerS14S0100000_23 aSListenerS14S0100000_23, RecyclerView recyclerView, int i, int i2) {
        C983130ba8 c983130ba8;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        C983150baA c983150baA = (C983150baA) aSListenerS14S0100000_23.l0;
        if (!c983150baA.h && i2 > 0) {
            c983150baA.h = true;
        }
        InterfaceC983120ba7 interfaceC983120ba7 = c983150baA.a.LIZ.LJIILJJIL;
        if (interfaceC983120ba7 != null) {
            interfaceC983120ba7.onScrolled(recyclerView, i, i2);
        }
        C982670bZO c982670bZO = ((C983150baA) aSListenerS14S0100000_23.l0).a;
        if (c982670bZO != null && (c983130ba8 = c982670bZO.LJII) != null) {
            c983130ba8.e.setValue(new Triple<>(Integer.valueOf(c982670bZO.LJFF), Integer.valueOf(i), Integer.valueOf(i2)));
        }
    }

    public static final void onScrolled$10(ASListenerS14S0100000_23 aSListenerS14S0100000_23, RecyclerView recyclerView, int i, int i2) {
        Integer value;
        MutableLiveData<Integer> mutableLiveData;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        C984690bce c984690bce = ((C984660bcb) aSListenerS14S0100000_23.l0).a.LIZLLL;
        if (c984690bce != null) {
            c984690bce.Yk1(i2);
        }
        C984690bce c984690bce2 = ((C984660bcb) aSListenerS14S0100000_23.l0).a.LIZLLL;
        if (c984690bce2 != null) {
            c984690bce2.Zk1(recyclerView.getHeight());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onScrolled ");
        C984690bce c984690bce3 = ((C984660bcb) aSListenerS14S0100000_23.l0).a.LIZLLL;
        if (c984690bce3 != null && (mutableLiveData = c984690bce3.b) != null) {
            value = mutableLiveData.getValue();
        } else {
            value = null;
        }
        sb.append(value);
        StringBuilderCache.release(sb);
    }

    public static final void onScrolled$11(ASListenerS14S0100000_23 aSListenerS14S0100000_23, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        Iterator<C981620bXh> it = ((NearbyC2Fragment) aSListenerS14S0100000_23.l0).Q.iterator();
        while (it.hasNext()) {
            it.next().onScrolled(recyclerView, i, i2);
        }
        NearbyC2Fragment nearbyC2Fragment = (NearbyC2Fragment) aSListenerS14S0100000_23.l0;
        if (!nearbyC2Fragment.P1 && i2 > 0) {
            nearbyC2Fragment.P1 = true;
            int iPV = nearbyC2Fragment.PV();
            int[] iArr = new int[2];
            C987510bhC c987510bhC = nearbyC2Fragment.B;
            if (c987510bhC == null) {
                Intrinsics.throwUninitializedPropertyAccessException("c2Container");
                c987510bhC = null;
            }
            iArr[0] = c987510bhC.LJFF.getHeight();
            iArr[1] = iPV;
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iArr);
            valueAnimatorOfInt.setDuration(250L);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS208S0100000_23(nearbyC2Fragment, 11));
            valueAnimatorOfInt.start();
        }
        ((NearbyC2Fragment) aSListenerS14S0100000_23.l0).fj().LJIIIIZZ(recyclerView.getHeight(), recyclerView.computeVerticalScrollOffset());
    }

    public static final void onScrolled$2(ASListenerS14S0100000_23 aSListenerS14S0100000_23, RecyclerView recyclerView, int i, int i2) {
        Integer value;
        MutableLiveData<Integer> mutableLiveData;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        C984690bce c984690bce = ((C984650bca) aSListenerS14S0100000_23.l0).a.LIZJ;
        if (c984690bce != null) {
            c984690bce.Yk1(i2);
        }
        C984690bce c984690bce2 = ((C984650bca) aSListenerS14S0100000_23.l0).a.LIZJ;
        if (c984690bce2 != null) {
            c984690bce2.Zk1(recyclerView.getHeight());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onScrolled ");
        C984690bce c984690bce3 = ((C984650bca) aSListenerS14S0100000_23.l0).a.LIZJ;
        if (c984690bce3 != null && (mutableLiveData = c984690bce3.b) != null) {
            value = mutableLiveData.getValue();
        } else {
            value = null;
        }
        sb.append(value);
        StringBuilderCache.release(sb);
    }

    public static final void onScrolled$8(ASListenerS14S0100000_23 aSListenerS14S0100000_23, RecyclerView recyclerView, int i, int i2) {
        int childCount;
        View childAt;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((ECAiSearchResultListPresenter) aSListenerS14S0100000_23.l0).getClass();
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager != null && (childCount = layoutManager.getChildCount()) != 0 && (childAt = layoutManager.getChildAt(childCount - 1)) != null) {
            int decoratedBottom = layoutManager.getDecoratedBottom(childAt);
            int height = recyclerView.getHeight() - recyclerView.getPaddingBottom();
            int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
            int iComputeVerticalScrollRange = recyclerView.computeVerticalScrollRange();
            int iComputeVerticalScrollExtent = recyclerView.computeVerticalScrollExtent();
            if (decoratedBottom <= height || iComputeVerticalScrollOffset + iComputeVerticalScrollExtent >= iComputeVerticalScrollRange) {
                ((ECAiSearchResultListPresenter) aSListenerS14S0100000_23.l0).p = false;
            }
        }
    }

    public static final void onScrolled$7(ASListenerS14S0100000_23 aSListenerS14S0100000_23, RecyclerView recyclerView, int i, int i2) {
        Direction direction;
        View viewFindViewByPosition;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        C991710bny c991710bny = (C991710bny) aSListenerS14S0100000_23.l0;
        c991710bny.LJIIJ = i2;
        if (i2 != 0) {
            c991710bny.LJIIIIZZ = true;
        }
        Iterator it = ((ArrayList) c991710bny.LJFF).iterator();
        while (it.hasNext()) {
            ((InterfaceC991700bnx) it.next()).LIZ(recyclerView, i2);
        }
        C991710bny c991710bny2 = (C991710bny) aSListenerS14S0100000_23.l0;
        c991710bny2.LJII++;
        if (!C423901e6.LIZ(c991710bny2.LIZIZ.f2771m)) {
            C991710bny c991710bny3 = (C991710bny) aSListenerS14S0100000_23.l0;
            if (c991710bny3.LJI != 0 && c991710bny3.LJII % c991710bny3.LJIIIZ == 0) {
                TimonTransmit.android_view_View_post(c991710bny3.LIZ, new RunnableC991670bnu(c991710bny3));
            }
        }
        int top = 0;
        int i3 = UtilsKt.LIZLLL(recyclerView)[0];
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager != null && (viewFindViewByPosition = layoutManager.findViewByPosition(((C991710bny) aSListenerS14S0100000_23.l0).LJIIL)) != null) {
            top = viewFindViewByPosition.getTop();
        }
        C991710bny c991710bny4 = (C991710bny) aSListenerS14S0100000_23.l0;
        int i4 = c991710bny4.LJIIL;
        if (i3 > i4 || (i3 == i4 && top <= c991710bny4.LJIILIIL)) {
            direction = Direction.DOWN;
        } else {
            direction = Direction.UP;
        }
        c991710bny4.LJIILJJIL.setValue(direction);
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.bytedance.locallife.aweme.groupon.guesslike.view.feedlist.GuessLikeAdapter");
        ((GuessLikeAdapter) adapter).LLLLJI();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v2 */
    public static final void onScrolled$13(ASListenerS14S0100000_23 aSListenerS14S0100000_23, RecyclerView recyclerView, int i, int i2) throws NumberFormatException {
        final User author;
        super.onScrolled(recyclerView, i, i2);
        Iterator it = ((ArrayList) ((C1012670cLm) aSListenerS14S0100000_23.l0).C).iterator();
        while (it.hasNext()) {
            RecyclerView.OnScrollListener onScrollListener = (RecyclerView.OnScrollListener) it.next();
            if (onScrollListener != null) {
                onScrollListener.onScrolled(recyclerView, i, i2);
            }
        }
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) ((C1012670cLm) aSListenerS14S0100000_23.l0).e.getLayoutManager();
        int i3 = 0;
        if (((C1012670cLm) aSListenerS14S0100000_23.l0).B) {
            if (staggeredGridLayoutManager.findFirstVisibleItemPositions(new int[staggeredGridLayoutManager.getSpanCount()])[0] == 0) {
                ((C1012670cLm) aSListenerS14S0100000_23.l0).f.notifyDataSetChanged();
                ((C1012670cLm) aSListenerS14S0100000_23.l0).B = false;
            }
        } else if (staggeredGridLayoutManager == null) {
            return;
        }
        int[] iArrFindLastVisibleItemPositions = staggeredGridLayoutManager.findLastVisibleItemPositions(new int[staggeredGridLayoutManager.getSpanCount()]);
        final C1012670cLm c1012670cLm = (C1012670cLm) aSListenerS14S0100000_23.l0;
        if (iArrFindLastVisibleItemPositions != null) {
            if (c1012670cLm.f != null) {
                ?? r6 = 1;
                if (SettingsManager.getInstance().getBooleanValue("enable_feed_live_refresh", true)) {
                    Arrays.sort(iArrFindLastVisibleItemPositions);
                    int length = iArrFindLastVisibleItemPositions.length;
                    while (i3 < length) {
                        int i4 = iArrFindLastVisibleItemPositions[i3];
                        if (i4 > c1012670cLm.w) {
                            c1012670cLm.w = i4;
                            int i5 = i4 + 4;
                            List<T> list = c1012670cLm.f.mItems;
                            if (list != 0 && i5 < list.size()) {
                                final Aweme awemeLLLZLL = c1012670cLm.f.LLLZLL(i5);
                                if (awemeLLLZLL != null && awemeLLLZLL.isLive() && (author = awemeLLLZLL.getAuthor()) != null) {
                                    if (ABManager.getInstance().getIntValue(r6, "enable_new_live_room_id_api", 31744, r6) == 0) {
                                        BusinessComponentServiceUtils.getLiveStateManager().LIZ(author, new C1012750cLu(c1012670cLm, author, awemeLLLZLL));
                                    } else {
                                        final LiveStateManagerV2 liveStateManagerV2LLLIILIL = LiveOuterService.LLLLLLIL().LLLIILIL();
                                        LiveStateRequest.Builder builder = new LiveStateRequest.Builder();
                                        try {
                                            final long j = Long.parseLong(author.getUid());
                                            if (j != 0) {
                                                builder.LIZLLL(Collections.singletonList(Long.valueOf(j)));
                                                builder.LIZJ(Collections.singletonList(6));
                                                builder.LJIIIZ = new Function1() { // from class: X.0Udt
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj) {
                                                        UserLiveStatus userLiveStatus;
                                                        long jLIZJ;
                                                        C1012670cLm c1012670cLm2 = c1012670cLm;
                                                        long j2 = j;
                                                        Aweme aweme = awemeLLLZLL;
                                                        User user = author;
                                                        InterfaceC787010UnI interfaceC787010UnI = liveStateManagerV2LLLIILIL;
                                                        c1012670cLm2.getClass();
                                                        Map map = (Map) ((Map) obj).get(6);
                                                        if (map != null) {
                                                            userLiveStatus = (UserLiveStatus) map.get(Long.valueOf(j2));
                                                        } else {
                                                            userLiveStatus = null;
                                                        }
                                                        if (userLiveStatus != null) {
                                                            jLIZJ = userLiveStatus.LIZJ();
                                                        } else {
                                                            jLIZJ = 0;
                                                        }
                                                        if (aweme.isLive() && 0 == jLIZJ) {
                                                            c1012670cLm2.LLILLJJLI(user.getUid());
                                                            interfaceC787010UnI.LJIIJ(6, j2);
                                                        }
                                                        return Unit.INSTANCE;
                                                    }
                                                };
                                                liveStateManagerV2LLLIILIL.getClass();
                                                if (C018I.LIZ) {
                                                    builder.LIZ(Collections.singletonList(Integer.valueOf(LiveAdSupportService.LJIJ().LJIIIIZZ(awemeLLLZLL))));
                                                    builder.LIZIZ(Collections.singletonList(Integer.valueOf(LiveAdSupportService.LJIJ().LJIIL(awemeLLLZLL))));
                                                }
                                                liveStateManagerV2LLLIILIL.LIZLLL(new LiveStateRequest(builder));
                                            } else {
                                                return;
                                            }
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not1.sta9.f.pa.sta53", "ulivsta", "java/lang/Exception", ProfileManager.VERSION);
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                            return;
                                        }
                                    }
                                }
                            } else {
                                return;
                            }
                        }
                        i3++;
                        r6 = 1;
                    }
                    return;
                }
                return;
            }
            return;
        }
        c1012670cLm.getClass();
    }
}
