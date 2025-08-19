package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.player.base.DefaultFeedPlayerAbilityProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t1D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1653400t1D extends DefaultFeedPlayerAbilityProvider {
    @Override // com.ss.android.ugc.aweme.player.base.DefaultFeedPlayerAbilityProvider, X.InterfaceC1653550t1S
    public final BaseFeedPlayerView LJIIIZ(ViewGroup rootView, VideoViewHolder videoViewHolder, VideoViewHolderProducerParams params, InterfaceC20176913qO listener) {
        String string;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(params, "params");
        BaseFeedPlayerView feedPlayerView = super.LJIIIZ(rootView, videoViewHolder, params, listener);
        long panelId = params.LIZLLL.feedPlayerContext().LIZIZ.getPanelId();
        String eventType = params.LJIIIIZZ;
        if (feedPlayerView == null || (string = Integer.valueOf(feedPlayerView.hashCode()).toString()) == null) {
            string = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        String pageTag = String.valueOf(panelId);
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(feedPlayerView, "feedPlayerView");
        Intrinsics.checkNotNullParameter(pageTag, "pageTag");
        View videoView = feedPlayerView.getVideoView();
        Intrinsics.checkNotNullExpressionValue(videoView, "getVideoView(...)");
        C08FO.LIZIZ(videoView, string, pageTag);
        return feedPlayerView;
    }
}
