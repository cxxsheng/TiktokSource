package X;

import android.view.ViewGroup;
import com.ss.android.ugc.aweme.aggregation.ui.FeedStoryHorizontalListPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.antiaddiction.AntiAddictionViewHolder;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t39, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1654600t39 {
    public static final C1654600t39 LIZ = new C1654600t39();

    public static BaseFeedPlayerView LIZ(ViewGroup rootView, VideoViewHolder videoViewHolder, VideoViewHolderProducerParams params, InterfaceC20176913qO listener) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (params.LJIIJJI.LIZIZ) {
            MemoriesConfig memoriesConfig = params.LJIIZILJ;
            if (memoriesConfig != null && memoriesConfig.isMemoriesPlayer()) {
                Object memoriesPlayerView = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().launchService().getMemoriesPlayerView(rootView, params);
                Intrinsics.checkNotNull(memoriesPlayerView, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView");
                return (BaseFeedPlayerView) memoriesPlayerView;
            }
            FeedStoryHorizontalListPlayerView feedStoryHorizontalListPlayerViewLIZLLL = C1349370l6q.LIZ().LIZLLL(rootView, params, videoViewHolder);
            Intrinsics.checkNotNull(feedStoryHorizontalListPlayerViewLIZLLL);
            return feedStoryHorizontalListPlayerViewLIZLLL;
        }
        return new C1674120tYd(rootView, listener, params, videoViewHolder instanceof AntiAddictionViewHolder);
    }
}
