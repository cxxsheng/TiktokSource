package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.backtop.backtopbutton.Direction;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.NearbyC2FeedPrerenderManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.NearbyC2FeedPrerenderPoolManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.NearbyC2FeedScrollForPrerenderListener;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.NearbyC2ViewCacheExtension;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.Scene;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedLynxImageOptManager;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedPreRenderExp;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.concurrent.Future;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* renamed from: X.0bcQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C984550bcQ extends AbstractC982700bZR implements InterfaceC987570bhI {
    public boolean j;
    public final C984670bcc k;
    public final NearbyC2FeedPrerenderPoolManager l;

    /* renamed from: m, reason: collision with root package name */
    public final NearbyC2FeedPrerenderManager f2766m;
    public final NearbyC2FeedScrollForPrerenderListener n;

    @Override // X.InterfaceC987570bhI
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC987570bhI
    public final void LJ(boolean z) {
    }

    @Override // X.InterfaceC987570bhI
    public final void LJJIIJZLJL() {
    }

    @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
    public final InterfaceC985210bdU LJIJI() {
        return this.k;
    }

    @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
    public final void onPause() {
        NearbyC2FeedPrerenderPoolManager nearbyC2FeedPrerenderPoolManager = this.l;
        if (nearbyC2FeedPrerenderPoolManager != null) {
            nearbyC2FeedPrerenderPoolManager.LIZIZ();
        }
    }

    @Override // X.InterfaceC987570bhI
    public final void LJJI() {
        MainThreadExecutor.INSTANCE.execute(new Runnable() { // from class: X.0beF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C972830bJW<NearbyC2FeedLynxImageOptManager> c972830bJW = NearbyC2FeedLynxImageOptManager.LIZIZ;
                NearbyC2FeedLynxImageOptManager nearbyC2FeedLynxImageOptManagerLIZ = C985710beI.LIZ(this.a.g);
                if (nearbyC2FeedLynxImageOptManagerLIZ != null) {
                    nearbyC2FeedLynxImageOptManagerLIZ.LIZ = true;
                }
                NearbyC2FeedPrerenderManager nearbyC2FeedPrerenderManager = this.a.f2766m;
                if (nearbyC2FeedPrerenderManager != null) {
                    nearbyC2FeedPrerenderManager.LJII = true;
                    nearbyC2FeedPrerenderManager.LIZLLL(Scene.FMP_COMPLETE, Direction.DOWN);
                }
                C985720beJ.LIZ();
            }
        });
    }

    @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
    public final void onDestroy() {
        NearbyC2FeedPrerenderManager nearbyC2FeedPrerenderManager = this.f2766m;
        if (nearbyC2FeedPrerenderManager != null) {
            AppContextManager.INSTANCE.getApplicationContext().unregisterComponentCallbacks(nearbyC2FeedPrerenderManager.LJIJ);
            Future<?> future = nearbyC2FeedPrerenderManager.LJIIIZ;
            if (future != null) {
                future.cancel(false);
            }
        }
        NearbyC2FmpManager nearbyC2FmpManager = this.i;
        if (nearbyC2FmpManager != null) {
            nearbyC2FmpManager.LJJJLL(this);
        }
        this.a.LJIILIIL.uD().LIZJ(InterfaceC985130bdM.class);
    }

    @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
    public final void LJJJJLL() {
        C2Feed c2Feed;
        RecyclerView recyclerView;
        List<C2Model> mDataList;
        C2Feed c2Feed2;
        C2Feed c2Feed3;
        if (NearbyC2FeedPreRenderExp.LJIIIZ && (c2Feed = this.a.LJIILJJIL) != null && (recyclerView = c2Feed.getRecyclerView()) != null) {
            C982690bZQ c982690bZQ = this.a;
            C984690bce c984690bce = c982690bZQ.LIZLLL;
            if (c984690bce != null && (c2Feed3 = c982690bZQ.LJIILJJIL) != null) {
                c2Feed3.LIZIZ(new C985380bdl(c984690bce));
            }
            recyclerView.setItemViewCacheSize(((Number) NearbyC2FeedPreRenderExp.LJ.getValue()).intValue());
            NearbyC2FeedPrerenderManager nearbyC2FeedPrerenderManager = this.f2766m;
            C982690bZQ c982690bZQ2 = this.a;
            C984690bce c984690bce2 = c982690bZQ2.LIZLLL;
            NearbyC2FeedPrerenderPoolManager nearbyC2FeedPrerenderPoolManager = this.l;
            C2Feed c2Feed4 = c982690bZQ2.LJIILJJIL;
            if (c2Feed4 != null) {
                mDataList = c2Feed4.getMDataList();
            } else {
                mDataList = null;
            }
            recyclerView.setViewCacheExtension(new NearbyC2ViewCacheExtension(nearbyC2FeedPrerenderManager, c984690bce2, nearbyC2FeedPrerenderPoolManager, mDataList));
            NearbyC2FeedScrollForPrerenderListener nearbyC2FeedScrollForPrerenderListener = this.n;
            if (nearbyC2FeedScrollForPrerenderListener != null && (c2Feed2 = this.a.LJIILJJIL) != null) {
                c2Feed2.LIZIZ(nearbyC2FeedScrollForPrerenderListener);
            }
        }
        NearbyC2FmpManager nearbyC2FmpManager = this.i;
        if (nearbyC2FmpManager != null) {
            nearbyC2FmpManager.LIZIZ(this);
        }
    }

    @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
    public final void LIZLLL(NearbyC2FeedData<?> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.getRefreshType() == RefreshType.PULL_DOWN) {
            InterfaceC983730bb6 interfaceC983730bb6O4 = this.b.o4();
            if (interfaceC983730bb6O4 != null && !interfaceC983730bb6O4.Si()) {
                LJJLIIIJILLIZJL(data);
            }
        } else {
            LJJLIIIJILLIZJL(data);
        }
        NearbyC2FeedPrerenderManager nearbyC2FeedPrerenderManager = this.f2766m;
        if (nearbyC2FeedPrerenderManager != null) {
            nearbyC2FeedPrerenderManager.LJFF();
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.Scene] */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.Scene] */
    public final void LJJLIIIJILLIZJL(NearbyC2FeedData<?> nearbyC2FeedData) {
        C2Feed c2Feed;
        RecyclerView recyclerView;
        if (NearbyC2FeedPreRenderExp.LJIIIZ) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = Scene.FEEDS_LOADMORE;
            if (!nearbyC2FeedData.isLoadMore()) {
                objectRef.element = Scene.FEEDS_REFRESH;
            }
            if (!nearbyC2FeedData.isCache() && (c2Feed = this.a.LJIILJJIL) != null && (recyclerView = c2Feed.getRecyclerView()) != null) {
                TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0bct
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        NearbyC2FeedPrerenderManager nearbyC2FeedPrerenderManager = this.a.f2766m;
                        if (nearbyC2FeedPrerenderManager != null) {
                            nearbyC2FeedPrerenderManager.LIZLLL(objectRef.element, Direction.DOWN);
                        }
                    }
                });
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0bcc] */
    public C984550bcQ(final C982690bZQ feedContext) {
        Fragment fragment;
        NearbyC2FeedPrerenderPoolManager nearbyC2FeedPrerenderPoolManagerYk1;
        NearbyC2FeedPrerenderManager nearbyC2FeedPrerenderManager;
        RecyclerView recyclerView;
        List<C2Model> mDataList;
        RecyclerView.RecycledViewPool recycledViewPool;
        RecyclerView recyclerView2;
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = true;
        this.k = new InterfaceC985210bdU() { // from class: X.0bcc
            @Override // X.InterfaceC985210bdU
            public final void handlePauseP(C1690660tzJ c1690660tzJ) {
                if (NearbyC2FeedPreRenderExp.LJIIIZ && !Intrinsics.areEqual(c1690660tzJ, new C1690660tzJ(1, 2, 0))) {
                    C984550bcQ c984550bcQ = this.a;
                    c984550bcQ.j = false;
                    NearbyC2FeedPrerenderPoolManager nearbyC2FeedPrerenderPoolManager = c984550bcQ.l;
                    if (nearbyC2FeedPrerenderPoolManager != null) {
                        nearbyC2FeedPrerenderPoolManager.LIZIZ();
                    }
                }
            }

            @Override // X.InterfaceC985210bdU
            public final void handleResumeP(C1690660tzJ c1690660tzJ) {
                MutableLiveData<Boolean> mutableLiveData;
                NearbyC2FeedPrerenderManager nearbyC2FeedPrerenderManager2;
                if (NearbyC2FeedPreRenderExp.LJIIIZ && !this.a.j && !Intrinsics.areEqual(c1690660tzJ, new C1690660tzJ(1, 2, 0)) && (mutableLiveData = feedContext.LIZIZ.LJI) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE) && (nearbyC2FeedPrerenderManager2 = this.a.f2766m) != null) {
                    nearbyC2FeedPrerenderManager2.LIZLLL(Scene.RETURN_BACK, Direction.DOWN);
                }
            }
        };
        if (NearbyC2FeedPreRenderExp.LJIIJ) {
            fragment = feedContext.LIZJ.getFragment();
        } else {
            fragment = feedContext.LIZ;
        }
        C984610bcW c984610bcWLIZ = C976310bP8.LIZ(fragment);
        if (c984610bcWLIZ != null) {
            C2Feed c2Feed = this.a.LJIILJJIL;
            if (c2Feed != null && (recyclerView2 = c2Feed.getRecyclerView()) != null) {
                recycledViewPool = recyclerView2.getRecycledViewPool();
            } else {
                recycledViewPool = null;
            }
            nearbyC2FeedPrerenderPoolManagerYk1 = c984610bcWLIZ.Yk1(recycledViewPool);
        } else {
            nearbyC2FeedPrerenderPoolManagerYk1 = null;
        }
        this.l = nearbyC2FeedPrerenderPoolManagerYk1;
        if (NearbyC2FeedPreRenderExp.LJIIIZ) {
            C2Feed c2Feed2 = this.a.LJIILJJIL;
            if (c2Feed2 != null) {
                recyclerView = c2Feed2.getRecyclerView();
            } else {
                recyclerView = null;
            }
            C2Feed c2Feed3 = this.a.LJIILJJIL;
            if (c2Feed3 != null) {
                mDataList = c2Feed3.getMDataList();
            } else {
                mDataList = null;
            }
            nearbyC2FeedPrerenderManager = new NearbyC2FeedPrerenderManager(recyclerView, nearbyC2FeedPrerenderPoolManagerYk1, mDataList);
        } else {
            nearbyC2FeedPrerenderManager = null;
        }
        this.f2766m = nearbyC2FeedPrerenderManager;
        this.n = NearbyC2FeedPreRenderExp.LJIIIZ ? new NearbyC2FeedScrollForPrerenderListener(this.a.LIZLLL, nearbyC2FeedPrerenderManager) : null;
        if (nearbyC2FeedPrerenderManager != null) {
            feedContext.LJIILIIL.uD().LIZIZ(InterfaceC985130bdM.class, nearbyC2FeedPrerenderManager);
        }
    }

    @Override // X.InterfaceC987570bhI
    public final void LJIIIIZZ(String area, boolean z) {
        Intrinsics.checkNotNullParameter(area, "area");
    }
}
