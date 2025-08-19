package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedCoverModule;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t1h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1653700t1h implements InterfaceC1653560t1T {
    public FeedCoverModule LIZ;
    public final C1653760t1n LIZIZ = new InterfaceC1653790t1q() { // from class: X.0t1n
        @Override // X.InterfaceC1653790t1q
        public final void LIZIZ(QUIModule rootModule, List subModules) {
            Intrinsics.checkNotNullParameter(rootModule, "rootModule");
            Intrinsics.checkNotNullParameter(subModules, "subModules");
        }

        @Override // X.InterfaceC1653790t1q
        public final List<QUIModule> LIZ(QUIModule rootModule) {
            Intrinsics.checkNotNullParameter(rootModule, "rootModule");
            FeedCoverModule feedCoverModule = this.LIZ.LIZ;
            if (feedCoverModule == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFeedCoverModule");
                feedCoverModule = null;
            }
            return CollectionsKt__CollectionsJVMKt.listOf(feedCoverModule);
        }
    };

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
    public final void unBind() {
    }

    @Override // X.InterfaceC1653560t1T
    public final FeedCoverModule LIZJ() {
        FeedCoverModule feedCoverModule = this.LIZ;
        if (feedCoverModule == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFeedCoverModule");
            return null;
        }
        return feedCoverModule;
    }

    @Override // X.InterfaceC1653560t1T
    public final View getCoverView() {
        FeedCoverModule feedCoverModule = this.LIZ;
        if (feedCoverModule == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFeedCoverModule");
            feedCoverModule = null;
        }
        View view = feedCoverModule.getView();
        if (view == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cover);
    }

    @Override // X.InterfaceC1653560t1T
    public final InterfaceC1653790t1q LIZIZ(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LIZ = new FeedCoverModule(rootView, R.id.if4);
        return this.LIZIZ;
    }
}
