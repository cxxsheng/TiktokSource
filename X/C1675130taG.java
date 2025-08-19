package X;

import Y.AObjectS170S0100000_33;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.unslidablevideo.presenter.BlockSwipeUpProcedure;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0taG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1675130taG extends C818150VwQ {
    public static final AtomicInteger d;
    public final ViewGroup a;
    public AObjectS170S0100000_33 b;
    public BlockSwipeUpProcedure c;

    static {
        new Object() { // from class: X.0taH
        };
        d = new AtomicInteger();
    }

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        QLiveData<Boolean> qLiveData;
        super.unBindSafe();
        Aweme aweme = this.videoItemParams.getAweme();
        if (aweme == null || !aweme.isRelieve()) {
            return;
        }
        QContext qContext = getQContext();
        C1025120cfr feedItemFragment = this.videoItemParams.feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) qContext.asyncVmOfFragment(FeedItemFragmentVM.class, feedItemFragment);
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
            AObjectS170S0100000_33 aObjectS170S0100000_33 = this.b;
            if (aObjectS170S0100000_33 != null) {
                qLiveData.removeObserver(aObjectS170S0100000_33);
                this.b = null;
            }
        } else {
            this.b = null;
        }
        BlockSwipeUpProcedure blockSwipeUpProcedure = this.c;
        if (blockSwipeUpProcedure != null && ((Boolean) blockSwipeUpProcedure.LJIILL.getValue()).booleanValue()) {
            blockSwipeUpProcedure.LIZIZ();
        }
        this.c = null;
    }

    public C1675130taG(ViewGroup root) {
        Intrinsics.checkNotNullParameter(root, "root");
        this.a = root;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AntiAddictionPresenter:");
        sb.append(d.getAndIncrement());
        StringBuilderCache.release(sb);
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) throws IOException {
        BlockSwipeUpProcedure blockSwipeUpProcedure;
        super.onBindSafe(qModel);
        Aweme aweme = this.videoItemParams.getAweme();
        if (aweme == null || !aweme.isRelieve()) {
            return;
        }
        QContext qContext = getQContext();
        C1025120cfr feedItemFragment = this.videoItemParams.feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) qContext.asyncVmOfFragment(FeedItemFragmentVM.class, feedItemFragment);
        InterfaceC2351001Gtj interfaceC2351001GtjFeedOverScroller = this.videoItemParams.mFeedContext.feedOverScroller();
        QContext qContext2 = getQContext();
        VideoItemParams videoItemParams = this.videoItemParams;
        Intrinsics.checkNotNullExpressionValue(videoItemParams, "videoItemParams");
        this.c = new BlockSwipeUpProcedure(qContext2, videoItemParams, this.a, interfaceC2351001GtjFeedOverScroller);
        if (feedItemFragmentVM != null) {
            QArchLiveData<Boolean> qArchLiveData = feedItemFragmentVM.C3;
            if (qArchLiveData != null) {
                if (Intrinsics.areEqual(qArchLiveData.getValue(), Boolean.TRUE) && (blockSwipeUpProcedure = this.c) != null) {
                    blockSwipeUpProcedure.LIZJ();
                }
                if (feedItemFragmentVM == null) {
                    return;
                }
            }
            QArchLiveData<Boolean> qArchLiveData2 = feedItemFragmentVM.C3;
            if (qArchLiveData2 != null) {
                C1025120cfr c1025120cfr = this.videoItemParams.feedItemFragment;
                AObjectS170S0100000_33 aObjectS170S0100000_33 = new AObjectS170S0100000_33(this, 203);
                this.b = aObjectS170S0100000_33;
                qArchLiveData2.observe(c1025120cfr, aObjectS170S0100000_33);
            }
        }
    }
}
