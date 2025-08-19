package X;

import android.view.View;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedCoverModule;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t1g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1653690t1g implements InterfaceC1653560t1T {
    @Override // X.InterfaceC1653560t1T
    public final void LIZ(IFeedViewHolder viewHolder, VideoViewHolderProducerParams params, C1025120cfr feedItemFragment, FeedItemFragmentVM feedVM, C927860a8z pausedSate, C1653580t1V firstInstanceState, InterfaceC1653680t1f videoItemModel, View quickRootView) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(feedItemFragment, "feedItemFragment");
        Intrinsics.checkNotNullParameter(feedVM, "feedVM");
        Intrinsics.checkNotNullParameter(pausedSate, "pausedSate");
        Intrinsics.checkNotNullParameter(firstInstanceState, "firstInstanceState");
        Intrinsics.checkNotNullParameter(videoItemModel, "videoItemModel");
        Intrinsics.checkNotNullParameter(quickRootView, "quickRootView");
    }

    @Override // X.InterfaceC1653560t1T
    public final InterfaceC1653790t1q LIZIZ(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        return null;
    }

    @Override // X.InterfaceC1653560t1T
    public final FeedCoverModule LIZJ() {
        return null;
    }

    @Override // X.InterfaceC1653560t1T
    public View getCoverView() {
        return null;
    }

    @Override // X.InterfaceC1653560t1T
    public final void unBind() {
    }
}
