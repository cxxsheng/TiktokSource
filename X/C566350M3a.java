package X;

import android.os.Bundle;
import android.view.View;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.widget.LoadMoreFrameLayout;
import com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedFeedParam;
import com.ss.android.ugc.aweme.utils.IUnwatchStateMachine;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M3a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C566350M3a extends AbsDetailFeedComponent<HPFreqVisitedFeedParam> implements C140W<String> {
    public long b;
    public boolean c;

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onActivityStop() {
        if (getDetailFeedContext().getActivity().isFinishing()) {
            ((ConcurrentHashMap) C140R.b.a.c).clear();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", getDetailFeedContext().LJJIL().getEnterFrom());
            eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - this.b);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("stay_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedUnreadFeedComponent", "com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedUnreadFeedComponent", "onActivityStop", "()V", "0");
        }
    }

    @Override // X.C140W
    public final void LJJIII(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C566350M3a(IDetailFeedContext<HPFreqVisitedFeedParam> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onActivityCreate(Bundle bundle) {
        super.onActivityCreate(bundle);
        this.b = System.currentTimeMillis();
    }

    @Override // X.C140W
    public final void LJJIL(String str, Collection<C19470910zo<String>> collection) {
        C566360M3b.LIZ(str, collection);
    }

    @Override // X.C140W
    public final void LJJJJL(IUnwatchStateMachine.WatchedScene watchedScene, String str) {
        C566360M3b.LIZIZ(watchedScene, str);
    }

    @Override // X.C140W
    public final void LJJLIIIJLJLI(String str, Collection<C19470910zo<String>> collection) {
        C566360M3b.LIZJ(str, collection);
    }

    @Override // X.C140W
    public final void LJJJJI(IUnwatchStateMachine.WatchedScene scene, C19470910zo<String> item) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(item, "item");
        if (scene != IUnwatchStateMachine.WatchedScene.FrequentVisitedUnreadFeed) {
            return;
        }
        Event event = new Event("onItemWatched", System.currentTimeMillis(), null);
        event.setMapParams(MapsKt__MapsKt.mapOf(TuplesKt.to("aid", item.LIZ), TuplesKt.to("uid", item.LIZIZ)));
        EventCenter.enqueueEvent(event);
        C566450M3k.LIZIZ.LIZIZ(item.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void afterOnViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.afterOnViewCreated(view, bundle);
        getDetailFeedContext().getFeedContext().feedPlayerContext().observer(getDetailFeedContext().getActivity(), new AbstractC1397200mLz() { // from class: X.0M3r
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.z0;
            }

            @Override // X.AbstractC1397200mLz, com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LLLJ(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                C140R.b.onPlayEvent(IUnwatchStateMachine.WatchedScene.FrequentVisitedUnreadFeed, param.getId());
            }
        });
        C140R.b.LIZ(getDetailFeedContext().getActivity(), this);
        final LoadMoreFrameLayout loadMoreFrameLayout = (LoadMoreFrameLayout) getDetailFeedContext().LIZIZ().LIZIZ(C566310M2w.LIZ);
        if (loadMoreFrameLayout != null) {
            loadMoreFrameLayout.LIZIZ(new InterfaceC1700890uFo() { // from class: X.0M2p
                @Override // X.InterfaceC1700890uFo
                public final void onHide() {
                    this.a.c = false;
                }

                @Override // X.InterfaceC1700890uFo
                public final void onShow() {
                    DmtStatusView dmtStatusViewLJI;
                    C566350M3a c566350M3a = this.a;
                    if (!c566350M3a.c && !c566350M3a.getDetailFeedContext().getFeedContext().feedDataContext().hasMore() && (dmtStatusViewLJI = loadMoreFrameLayout.LJI(false)) != null && dmtStatusViewLJI.isShowingEmpty()) {
                        C566350M3a c566350M3a2 = this.a;
                        c566350M3a2.c = true;
                        DuxToast.showText(c566350M3a2.getDetailFeedContext().getActivity(), "没有更多视频了");
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from", this.a.getDetailFeedContext().LJJIL().getEnterFrom());
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("no_more_notice", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedUnreadFeedComponent", "com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedUnreadFeedComponent$afterOnViewCreated$2", "onShow", "()V", "0");
                    }
                }
            });
        }
    }
}
