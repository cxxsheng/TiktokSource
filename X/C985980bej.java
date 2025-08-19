package X;

import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.backtop.backtopbutton.Direction;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.Scene;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.UtilsKt;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.exp.LifeMallPreRenderExp;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.scroll_prerender.FeedPrerenderManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0bej, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C985980bej extends RecyclerView.OnScrollListener {
    public final LifeMallPreRenderExp a;
    public final C991710bny b;
    public final FeedPrerenderManager c;
    public int d;
    public final LifeMallPreRenderExp.Strategy e;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        final Direction value;
        C986330bfI c986330bfI;
        MutableLiveData<Direction> mutableLiveData;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (this.c == null) {
            return;
        }
        C991710bny c991710bny = this.b;
        if (c991710bny == null || (mutableLiveData = c991710bny.LJIILJJIL) == null || (value = mutableLiveData.getValue()) == null) {
            value = Direction.DOWN;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("当前策略为");
        sb.append(this.e);
        sb.append(",RecyclerView滚动方向为");
        sb.append(value);
        sb.append(",RecyclerView状态为");
        sb.append(i);
        C986020ben.LIZ(StringBuilderCache.release(sb));
        if (i != 0) {
            if (i == 1) {
                if (this.e != LifeMallPreRenderExp.Strategy.SCROLL_HIT) {
                    this.c.LJII = true;
                }
                FeedPrerenderManager feedPrerenderManager = this.c;
                feedPrerenderManager.LJIIIZ = true;
                if (feedPrerenderManager.LIZ()) {
                    RecyclerView recyclerView2 = feedPrerenderManager.LIZIZ;
                    RecyclerView.RecycledViewPool recycledViewPool = null;
                    if (recyclerView2 != null) {
                        recycledViewPool = recyclerView2.getRecycledViewPool();
                    }
                    if ((recycledViewPool instanceof C986330bfI) && (c986330bfI = (C986330bfI) recycledViewPool) != null) {
                        c986330bfI.LJFF = true;
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (!this.a.LJIIIZ || !this.c.LJFF) {
            return;
        }
        TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0bei
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.c.LIZJ(Scene.FEEDS_SCROLL_IDLE, value);
            }
        });
    }

    public C985980bej(LifeMallPreRenderExp config, C991710bny c991710bny, FeedPrerenderManager feedPrerenderManager) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        this.b = c991710bny;
        this.c = feedPrerenderManager;
        this.d = -1;
        this.e = (LifeMallPreRenderExp.Strategy) config.LJIIJJI.getValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (this.c != null && this.e == LifeMallPreRenderExp.Strategy.SCROLL_HIT && recyclerView.getScrollState() != 2 && this.d != (i3 = UtilsKt.LIZLLL(recyclerView)[0])) {
            this.d = i3;
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0bek
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Direction value;
                    MutableLiveData<Direction> mutableLiveData;
                    C991710bny c991710bny = this.a.b;
                    if (c991710bny == null || (mutableLiveData = c991710bny.LJIILJJIL) == null || (value = mutableLiveData.getValue()) == null) {
                        value = Direction.DOWN;
                    }
                    this.a.c.LIZJ(Scene.FEEDS_SCROLL_ING, value);
                }
            });
        }
    }
}
