package X;

import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.following.recent.RecentUpdateFeedParam;
import com.ss.android.ugc.aweme.utils.IUnwatchStateMachine;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M3c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C566370M3c extends AbsDetailFeedComponent<RecentUpdateFeedParam> implements C140W<String> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onActivityDestroy() {
        ((ConcurrentHashMap) C140Q.b.a.c).clear();
    }

    @Override // X.C140W
    public final void LJJIII(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C566370M3c(IDetailFeedContext<RecentUpdateFeedParam> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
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
        C378110ElK.a.LIZJ(1, item.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void afterOnViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.afterOnViewCreated(view, bundle);
        getDetailFeedContext().getFeedContext().feedPlayerContext().observer(getDetailFeedContext().getActivity(), new AbstractC1397200mLz() { // from class: X.0M3n
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.z0;
            }

            @Override // X.AbstractC1397200mLz, com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LLLJ(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                if (((RecentUpdateFeedParam) this.a.getDetailFeedContext().LJJIL()).getFromScene() == 5) {
                    C140Q.b.onPlayEvent(IUnwatchStateMachine.WatchedScene.SkyLightHighValueRecentUpdateUnreadFeed, param.getId());
                } else {
                    C140Q.b.onPlayEvent(IUnwatchStateMachine.WatchedScene.RecentUpdateUnreadFeed, param.getId());
                }
            }
        });
        C140Q.b.LIZ(getDetailFeedContext().getActivity(), this);
    }
}
