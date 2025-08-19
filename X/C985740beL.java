package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.locallife.aweme.groupon.basic.utils.ThreadUtils;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.backtop.backtopbutton.Direction;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.Scene;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.UtilsKt;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeRecyclerView;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.exp.LifeMallPreRenderExp;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.scroll_prerender.FeedPrerenderManager;
import com.bytedance.locallife.aweme.groupon.guesslike.view.feedlist.GuessLikeAdapter;
import com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.GuessLikePageViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2RecyclerViewPoolReleaseOptExp;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* renamed from: X.0beL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C985740beL extends AbstractC977140bQT {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final LifeMallPreRenderExp LIZIZ;
    public FeedPrerenderManager LIZJ;
    public C986140bez LIZLLL;
    public C985980bej LJ;
    public boolean LJFF;
    public boolean LJI;
    public GuessLikeRecyclerView LJII;

    @Override // X.AbstractC977140bQT
    public final void LJII() {
        ThreadUtils.LIZ(new Runnable() { // from class: X.0beH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FeedPrerenderManager feedPrerenderManager = this.a.LIZJ;
                if (feedPrerenderManager != null) {
                    feedPrerenderManager.LJIIIIZZ = true;
                    feedPrerenderManager.LIZJ(Scene.FMP_COMPLETE, Direction.DOWN);
                }
                C985720beJ.LIZ();
            }
        });
    }

    @Override // X.AbstractC977140bQT
    public final void LJFF() {
        if (this.LIZIZ.LJIIIZ) {
            this.LJFF = false;
            C986140bez c986140bez = this.LIZLLL;
            if (c986140bez != null) {
                c986140bez.LIZIZ();
            }
        }
    }

    @Override // X.AbstractC977140bQT
    public final void LJIIJ() {
        FeedPrerenderManager feedPrerenderManager;
        Integer num;
        if (NearbyC2RecyclerViewPoolReleaseOptExp.LIZ() && (feedPrerenderManager = this.LIZJ) != null && (num = feedPrerenderManager.LJ) != null) {
            int iIntValue = num.intValue();
            RecyclerView recyclerView = feedPrerenderManager.LIZIZ;
            if (recyclerView != null) {
                recyclerView.setItemViewCacheSize(iIntValue);
            }
            feedPrerenderManager.LJ = null;
        }
    }

    @Override // X.AbstractC977140bQT
    public final void LJI() {
        C991430bnW c991430bnW;
        InterfaceC985750beM interfaceC985750beM;
        FeedPrerenderManager feedPrerenderManager;
        if (this.LIZIZ.LJIIIZ && !this.LJFF && (c991430bnW = this.LIZ.LJ) != null && (interfaceC985750beM = c991430bnW.h) != null && Intrinsics.areEqual(interfaceC985750beM.hl(), Boolean.TRUE) && (feedPrerenderManager = this.LIZJ) != null) {
            feedPrerenderManager.LIZJ(Scene.RETURN_BACK, Direction.DOWN);
        }
    }

    @Override // X.AbstractC977140bQT
    public final void LJIIIIZZ() {
        GuessLikeRecyclerView guessLikeRecyclerView;
        C985980bej c985980bej = this.LJ;
        if (c985980bej != null && (guessLikeRecyclerView = this.LIZ.LIZLLL) != null) {
            guessLikeRecyclerView.removeOnScrollListener(c985980bej);
        }
        FeedPrerenderManager feedPrerenderManager = this.LIZJ;
        if (feedPrerenderManager != null) {
            AppContextManager.INSTANCE.getApplicationContext().unregisterComponentCallbacks(feedPrerenderManager.LJIJI);
            Future<?> future = feedPrerenderManager.LJIIJ;
            if (future != null) {
                future.cancel(false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC977140bQT
    public final void LJIIIZ() {
        FeedPrerenderManager feedPrerenderManager;
        Integer num;
        Object obj;
        Integer num2;
        C986140bez c986140bez = this.LIZLLL;
        if (c986140bez != null) {
            c986140bez.LIZIZ();
        }
        if (NearbyC2RecyclerViewPoolReleaseOptExp.LIZ() && (feedPrerenderManager = this.LIZJ) != null) {
            Integer num3 = feedPrerenderManager.LJ;
            if (num3 == null) {
                RecyclerView.Recycler recycler = feedPrerenderManager.LJIIL;
                Lazy lazy = UtilsKt.LIZ;
                num3 = null;
                if (recycler != null) {
                    try {
                        Field field = (Field) UtilsKt.LIZJ.getValue();
                        if (field != null) {
                            obj = field.get(recycler);
                        } else {
                            obj = null;
                        }
                        if (obj instanceof Integer) {
                            num2 = (Integer) obj;
                        } else {
                            num2 = null;
                        }
                        Result.m1866constructorimpl(num2);
                        num = num2;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.f.op.ca.UtilsKt", "getRequestedCacheMax", "java/lang/Throwable", ProfileManager.VERSION);
                        Object objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                        num = objCreateFailure;
                    }
                    if (!Result.m1872isFailureimpl(num)) {
                        num3 = num;
                    }
                    num3 = num3;
                }
            }
            feedPrerenderManager.LJ = num3;
            if (num3 != null) {
                num3.intValue();
                RecyclerView recyclerView = feedPrerenderManager.LIZIZ;
                if (recyclerView != null) {
                    recyclerView.setItemViewCacheSize(0);
                }
            }
        }
    }

    @Override // X.AbstractC977140bQT
    public final void LJIIJJI(boolean z) {
        GuessLikePageViewModel guessLikePageViewModel;
        List<C992170boi> list;
        InterfaceC985750beM interfaceC985750beM;
        C991430bnW c991430bnW = this.LIZ.LJ;
        if (c991430bnW != null && (guessLikePageViewModel = c991430bnW.c) != null && (list = guessLikePageViewModel.f) != null) {
            if (!z || (interfaceC985750beM = c991430bnW.h) == null || !interfaceC985750beM.Si()) {
                LJIIL(list, z);
            }
            final FeedPrerenderManager feedPrerenderManager = this.LIZJ;
            if (feedPrerenderManager != null && !feedPrerenderManager.LIZ() && feedPrerenderManager.LJIIJ == null) {
                feedPrerenderManager.LJIIJ = ThreadPoolHelper.getScheduledExecutor().schedule(new Runnable() { // from class: X.0beP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        feedPrerenderManager.LJIIIIZZ = true;
                    }
                }, 10L, TimeUnit.SECONDS);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C985740beL(C977370bQq containerPerfContext, LifeMallPreRenderExp config) {
        super(containerPerfContext);
        Intrinsics.checkNotNullParameter(containerPerfContext, "containerPerfContext");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZIZ = config;
        this.LJFF = true;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [T, com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.Scene] */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.Scene] */
    public final void LJIIL(List list, boolean z) {
        GuessLikeRecyclerView guessLikeRecyclerView;
        if (this.LIZIZ.LJIIIZ) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = Scene.FEEDS_LOADMORE;
            if (z) {
                objectRef.element = Scene.FEEDS_REFRESH;
            }
            if ((!list.isEmpty()) && !((C992170boi) ((ArrayList) list).get(0)).LJIIJJI && (guessLikeRecyclerView = this.LJII) != null) {
                TimonTransmit.android_view_View_post(guessLikeRecyclerView, new Runnable() { // from class: X.0beK
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        FeedPrerenderManager feedPrerenderManager = this.a.LIZJ;
                        if (feedPrerenderManager != null) {
                            feedPrerenderManager.LIZJ(objectRef.element, Direction.DOWN);
                        }
                    }
                });
            }
        }
    }

    @Override // X.AbstractC977140bQT
    public final void LJ(C991430bnW guessLikeContext, final GuessLikeRecyclerView guessLikeRecyclerView) {
        Intrinsics.checkNotNullParameter(guessLikeContext, "guessLikeContext");
        if (!this.LIZIZ.LJIIIZ) {
            this.LJI = false;
            return;
        }
        this.LJII = guessLikeRecyclerView;
        if (guessLikeRecyclerView != null) {
            C986330bfI c986330bfI = new C986330bfI(guessLikeRecyclerView.getRecycledViewPool(), null, new InterfaceC985790beQ() { // from class: X.0beO
                @Override // X.InterfaceC985790beQ
                public final RecyclerView.LayoutManager getLayoutManager() {
                    return guessLikeRecyclerView.getLayoutManager();
                }
            });
            C986140bez c986140bez = new C986140bez(this.LIZIZ, c986330bfI);
            c986330bfI.LIZ = c986140bez;
            this.LIZLLL = c986140bez;
            guessLikeRecyclerView.setRecycledViewPool(c986330bfI);
            this.LJI = true;
            LifeMallPreRenderExp lifeMallPreRenderExp = this.LIZIZ;
            C986140bez c986140bez2 = this.LIZLLL;
            RecyclerView.Adapter adapter = guessLikeRecyclerView.getAdapter();
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.bytedance.locallife.aweme.groupon.guesslike.view.feedlist.GuessLikeAdapter");
            this.LIZJ = new FeedPrerenderManager(lifeMallPreRenderExp, guessLikeRecyclerView, c986140bez2, ((GuessLikeAdapter) adapter).c);
            guessLikeRecyclerView.setItemViewCacheSize(((Number) this.LIZIZ.LJFF.getValue()).intValue());
            LifeMallPreRenderExp lifeMallPreRenderExp2 = this.LIZIZ;
            FeedPrerenderManager feedPrerenderManager = this.LIZJ;
            C991710bny c991710bny = guessLikeContext.g;
            C986140bez c986140bez3 = this.LIZLLL;
            RecyclerView.Adapter adapter2 = guessLikeRecyclerView.getAdapter();
            Intrinsics.checkNotNull(adapter2, "null cannot be cast to non-null type com.bytedance.locallife.aweme.groupon.guesslike.view.feedlist.GuessLikeAdapter");
            guessLikeRecyclerView.setViewCacheExtension(new C986120bex(lifeMallPreRenderExp2, feedPrerenderManager, c991710bny, c986140bez3, ((GuessLikeAdapter) adapter2).c));
            C985980bej c985980bej = new C985980bej(this.LIZIZ, guessLikeContext.g, this.LIZJ);
            guessLikeRecyclerView.addOnScrollListener(c985980bej);
            this.LJ = c985980bej;
        }
    }
}
