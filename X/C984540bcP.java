package X;

import android.content.res.Configuration;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.locallife.aweme.groupon.basic.data.NearbyC2CardState;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.backtop.backtopbutton.Direction;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.viewmodel.NearbyC2BridgeViewModel;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.NearbyC2FeedPrerenderManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.NearbyC2FeedPrerenderPoolManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.NearbyC2FeedScrollForPrerenderListener;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.Scene;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.helper.GrouponLynxEventTaskHelper;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTab;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.common.AppStatusManager;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.parser.DslParser;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedConfigChangesNotify;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedLynxHolderReleaseExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedPreRenderExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.NearbyC2Feed;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.card.NearbyC2AnchorMob;
import com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2FeedPreloadManager;
import com.ss.android.ugc.aweme.bizmodule.c2feed.viewmodel.NearbyC2PartlyRefreshViewModel;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Adapter;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = " Use Component")
/* renamed from: X.0bcP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C984540bcP implements InterfaceC989020bjd {
    public final NearbyC2Feed LIZ;

    @Override // X.InterfaceC989020bjd
    public final void LIZ(C987560bhH event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // X.InterfaceC989020bjd
    public final void onInitEnd() {
    }

    @Override // X.InterfaceC989020bjd
    public final void LIZIZ() {
        AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0bd8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (AppStatusManager.getInstance().isAppBackground()) {
                    this.a.LIZ.LJIJJLI(true);
                } else {
                    this.a.LIZ.LJIJJLI(false);
                }
            }
        }, 1000L, TimeUnit.MILLISECONDS);
    }

    @Override // X.InterfaceC989020bjd
    public final void onDestroy() {
        String str;
        MutableLiveData<Boolean> mutableLiveData;
        C2Adapter c2Adapter;
        FpsRecyclerView fpsRecyclerView;
        NearbyC2Feed nearbyC2Feed = this.LIZ;
        NearbyC2FeedScrollForPrerenderListener nearbyC2FeedScrollForPrerenderListener = nearbyC2Feed.N;
        if (nearbyC2FeedScrollForPrerenderListener != null) {
            nearbyC2Feed.z.LJJ(nearbyC2FeedScrollForPrerenderListener);
        }
        C984790bco c984790bco = nearbyC2Feed.P;
        if (c984790bco != null) {
            nearbyC2Feed.z.LJJ(c984790bco);
        }
        C981710bXq c981710bXq = nearbyC2Feed.I;
        c981710bXq.a.LJJ(c981710bXq);
        NearbyC2FmpManager nearbyC2FmpManager = nearbyC2Feed.f2764t;
        if (nearbyC2FmpManager != null) {
            nearbyC2FmpManager.LJJJLL(nearbyC2Feed.f2762O);
        }
        RecyclerView recyclerView = nearbyC2Feed.z.getRecyclerView();
        if ((recyclerView instanceof FpsRecyclerView) && (fpsRecyclerView = (FpsRecyclerView) recyclerView) != null) {
            ((CopyOnWriteArrayList) fpsRecyclerView.a).remove(nearbyC2Feed);
        }
        nearbyC2Feed.Q.destroy();
        NearbyC2FeedPrerenderManager nearbyC2FeedPrerenderManager = nearbyC2Feed.M;
        if (nearbyC2FeedPrerenderManager != null) {
            AppContextManager.INSTANCE.getApplicationContext().unregisterComponentCallbacks(nearbyC2FeedPrerenderManager.LJIJ);
            Future<?> future = nearbyC2FeedPrerenderManager.LJIIIZ;
            if (future != null) {
                future.cancel(false);
            }
        }
        C985240bdX c985240bdX = nearbyC2Feed.S;
        if (c985240bdX != null) {
            c985240bdX.LJII = null;
            c985240bdX.LJFF.clear();
            C985270bda c985270bda = c985240bdX.LJI;
            if (c985270bda != null) {
                C2Feed c2Feed = c985270bda.LIZIZ;
                if (c2Feed != null && (c2Adapter = c2Feed.n) != null) {
                    c2Adapter.LLLLLLL(c985270bda);
                }
                c985270bda.LJI = null;
            }
        }
        nearbyC2Feed.z.LJJ(nearbyC2Feed.R);
        NearbyC2BridgeViewModel nearbyC2BridgeViewModel = nearbyC2Feed.p1;
        if (nearbyC2BridgeViewModel != null && (mutableLiveData = nearbyC2BridgeViewModel.n) != null) {
            mutableLiveData.postValue(Boolean.TRUE);
        }
        EventBusWrapper.unregister(nearbyC2Feed);
        C972830bJW<NearbyC2AnchorMob> c972830bJW = NearbyC2AnchorMob.LIZJ;
        NearbyC2AnchorMob nearbyC2AnchorMobLIZ = C985040bdD.LIZ(nearbyC2Feed.g.getPageType());
        if (nearbyC2AnchorMobLIZ != null) {
            ((HashSet) nearbyC2AnchorMobLIZ.LIZIZ).clear();
        }
        NearbyC2FeedPreloadManager nearbyC2FeedPreloadManager = nearbyC2Feed.u;
        if (nearbyC2FeedPreloadManager != null) {
            nearbyC2FeedPreloadManager.LIZ();
        }
        C972830bJW<GrouponLynxEventTaskHelper> c972830bJW2 = GrouponLynxEventTaskHelper.LIZLLL;
        GrouponLynxEventTaskHelper grouponLynxEventTaskHelperLIZIZ = C985190bdS.LIZIZ(nearbyC2Feed.g.getPageType());
        if (grouponLynxEventTaskHelperLIZIZ != null) {
            ((ArrayList) grouponLynxEventTaskHelperLIZIZ.LIZIZ).clear();
        }
        int i = C980470bVq.LIZ[nearbyC2Feed.g.getPageType().ordinal()];
        if (i != 1) {
            if (i != 2) {
                str = "dual";
            } else {
                str = "dual_page";
            }
        } else {
            str = "dual_tab";
        }
        DslParser.LIZ.getClass();
        List list = (List) ((LinkedHashMap) DslParser.LIZIZ).get(str);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((AbstractC992620bpR) it.next()).LIZIZ();
            }
        }
        C982310bYo c982310bYoLJFF = nearbyC2Feed.y.LJFF();
        if (c982310bYoLJFF != null) {
            Function0<Unit> listener = nearbyC2Feed.x1;
            Intrinsics.checkNotNullParameter(listener, "listener");
            ((ArrayList) c982310bYoLJFF.LIZLLL).remove(listener);
        }
        C1017960cUJ.LIZLLL = null;
        C1017960cUJ.LJ = null;
        C1002590c5W.LIZ(nearbyC2Feed.g.getPageType()).unregister(nearbyC2Feed);
        InterfaceC975600bNz interfaceC975600bNzLJIIIIZZ = nearbyC2Feed.g.LJIIIIZZ();
        if (interfaceC975600bNzLJIIIIZZ != null) {
            interfaceC975600bNzLJIIIIZZ.LIZIZ(nearbyC2Feed);
        }
        NearbyC2PartlyRefreshViewModel nearbyC2PartlyRefreshViewModelLIZ = C976300bP7.LIZ(nearbyC2Feed.g.getFragment());
        if (nearbyC2PartlyRefreshViewModelLIZ != null) {
            nearbyC2PartlyRefreshViewModelLIZ.c.remove(Integer.valueOf(FeedTab.RECOMMEND.getTabId()));
        }
    }

    public C984540bcP(NearbyC2Feed feed) {
        Intrinsics.checkNotNullParameter(feed, "feed");
        this.LIZ = feed;
    }

    @Override // X.InterfaceC989020bjd
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        final NearbyC2Feed nearbyC2Feed = this.LIZ;
        nearbyC2Feed.getClass();
        if (((Boolean) NearbyC2FeedConfigChangesNotify.LIZ.getValue()).booleanValue() && IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "NearbyC2Feed_onConfigurationChanged");
            transmitHandler.post(new Runnable() { // from class: X.0M5i
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RecyclerView.Adapter adapter;
                    try {
                        RecyclerView recyclerView = nearbyC2Feed.z.getRecyclerView();
                        if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
                            adapter.notifyItemRangeChanged(1, adapter.getItemCount() - 1);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.c2.f.NearbyC2Feed$onConfigurationChanged$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC989020bjd
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        int i;
        if (c1690660tzJ != null && c1690660tzJ.LIZ == 1) {
            if (AppStatusManager.getInstance().isAppBackground()) {
                this.LIZ.LJIJJLI(true);
                this.LIZ.LJJIFFI(true);
                return;
            } else {
                this.LIZ.LJIJJLI(false);
                this.LIZ.LJJIFFI(false);
                return;
            }
        }
        NearbyC2Feed nearbyC2Feed = this.LIZ;
        nearbyC2Feed.V0.clear();
        nearbyC2Feed.b1.clear();
        Iterator<AbstractC988070bi6> it = nearbyC2Feed.s.iterator();
        while (it.hasNext()) {
            AbstractC988070bi6 next = it.next();
            if (next.i) {
                next.i = false;
                next.o.LIZJ(next.j2(), NearbyC2CardState.HANDLE_PAGE);
            }
        }
        if (NearbyC2FeedPreRenderExp.LJIIIZ && !Intrinsics.areEqual(c1690660tzJ, new C1690660tzJ(1, 2, 0))) {
            nearbyC2Feed.H1 = false;
            NearbyC2FeedPrerenderPoolManager nearbyC2FeedPrerenderPoolManager = nearbyC2Feed.L;
            if (nearbyC2FeedPrerenderPoolManager != null) {
                nearbyC2FeedPrerenderPoolManager.LIZIZ();
            }
        }
        C985240bdX c985240bdX = nearbyC2Feed.S;
        if (c985240bdX != null) {
            C984830bcs c984830bcs = NearbyC2FeedLynxHolderReleaseExp.LIZ;
            InterfaceC973680bKt interfaceC973680bKt = c985240bdX.LIZIZ;
            NearbyPageType pageType = null;
            if (interfaceC973680bKt != null) {
                pageType = interfaceC973680bKt.getPageType();
            }
            if (NearbyC2FeedLynxHolderReleaseExp.LIZ(pageType) && c1690660tzJ != null && Integer.valueOf(c1690660tzJ.LIZ) != null && (i = c1690660tzJ.LIZ) != 1 && i != -1) {
                CrashlyticsWrapper.log("NearbyC2FeedMemory", "handlePauseP: release when change tab");
                c985240bdX.LIZJ("change_tab");
            }
        }
        nearbyC2Feed.LJIIZILJ();
    }

    @Override // X.InterfaceC989020bjd
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        NearbyPageType pageType;
        NearbyC2FeedPrerenderManager nearbyC2FeedPrerenderManager;
        NearbyC2Feed nearbyC2Feed = this.LIZ;
        C985950beg c985950beg = nearbyC2Feed.l;
        if (c985950beg != null) {
            c985950beg.Yk1();
        }
        Iterator<AbstractC988070bi6> it = nearbyC2Feed.s.iterator();
        while (it.hasNext()) {
            AbstractC988070bi6 next = it.next();
            if (!next.i && next.j) {
                next.i = true;
                next.k = System.currentTimeMillis();
                next.o.LIZ(NearbyC2CardState.HANDLE_PAGE);
            }
            next.j = false;
        }
        C0LRS c0lrs = nearbyC2Feed.T1;
        if (c0lrs != null) {
            nearbyC2Feed.LJJIJIL(c0lrs.LIZ, c0lrs.LIZIZ, c0lrs.LIZJ);
        }
        if (!nearbyC2Feed.V0.isEmpty()) {
            nearbyC2Feed.LJJIL(nearbyC2Feed.V0);
        }
        nearbyC2Feed.V0.clear();
        if (!nearbyC2Feed.b1.isEmpty()) {
            nearbyC2Feed.LJJIZ(nearbyC2Feed.b1);
        }
        nearbyC2Feed.b1.clear();
        if (NearbyC2FeedPreRenderExp.LJIIIZ && !nearbyC2Feed.H1 && !Intrinsics.areEqual(c1690660tzJ, new C1690660tzJ(1, 2, 0)) && (nearbyC2FeedPrerenderManager = nearbyC2Feed.M) != null) {
            nearbyC2FeedPrerenderManager.LIZLLL(Scene.RETURN_BACK, Direction.DOWN);
        }
        C983290baO c983290baO = nearbyC2Feed.L1;
        if (c983290baO != null) {
            c983290baO.LIZIZ();
        }
        C985240bdX c985240bdX = nearbyC2Feed.S;
        if (c985240bdX != null) {
            C984830bcs c984830bcs = NearbyC2FeedLynxHolderReleaseExp.LIZ;
            InterfaceC973680bKt interfaceC973680bKt = c985240bdX.LIZIZ;
            if (interfaceC973680bKt != null) {
                pageType = interfaceC973680bKt.getPageType();
            } else {
                pageType = null;
            }
            if (NearbyC2FeedLynxHolderReleaseExp.LIZ(pageType) && ((C984830bcs) NearbyC2FeedLynxHolderReleaseExp.LIZIZ.getValue()).LIZ() == 1) {
                if (c985240bdX.LIZLLL > 0) {
                    CrashlyticsWrapper.log("NearbyC2FeedMemory", "handleResumeP: prerender when back");
                    InterfaceC985130bdM interfaceC985130bdM = c985240bdX.LJII;
                    if (interfaceC985130bdM != null) {
                        interfaceC985130bdM.LIZLLL(Scene.RELEASE_BACK_TO_FEED, Direction.DOWN);
                    }
                }
                c985240bdX.LIZLLL = 0;
            }
        }
    }
}
