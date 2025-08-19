package X;

import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.presenter.QIMust;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kMY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1320670kMY extends QAsyncPresenter implements QIMust {
    public Aweme g;
    public String h;
    public VideoItemParams i;
    public String j = "";
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f3164m;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final QModel LJJIIJZLJL(QModel qModel) {
        return qModel;
    }

    public void LJJIJIL(QModel qModel) {
    }

    public void LJJIJL() {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final void LJJIII() {
        if (this.f3164m) {
            this.f3164m = false;
        }
    }

    public final Context LJJIJ() {
        return getQContext().context();
    }

    public final void LJJIJIIJIL(QModel qModel) {
        if (qModel == null) {
            return;
        }
        VideoItemParams videoItemParams = (VideoItemParams) qModel;
        this.i = videoItemParams;
        this.g = videoItemParams.getAweme();
        this.h = videoItemParams.getEventType();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final void LJJIIZ(QModel qModel) {
        C1025120cfr c1025120cfr;
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.VideoItemParams");
        VideoItemParams videoItemParams = (VideoItemParams) qModel;
        this.i = videoItemParams;
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && c1025120cfr.getActivity() != null && !this.l) {
            this.l = true;
            if (videoItemParams.LJIILIIL() == null && videoItemParams.LJJIII() == null) {
                QContext qContext = getQContext();
                C1025120cfr feedItemFragment = videoItemParams.feedItemFragment;
                Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
                FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) qContext.asyncVmOfFragment(FeedItemFragmentVM.class, feedItemFragment);
                if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
                    C1025120cfr feedItemFragment2 = videoItemParams.feedItemFragment;
                    Intrinsics.checkNotNullExpressionValue(feedItemFragment2, "feedItemFragment");
                    qLiveData.observe(feedItemFragment2, new AbstractC1321470kNq<Boolean>() { // from class: X.0kMa
                        @Override // X.AbstractC1321470kNq
                        public final void LIZ(Boolean bool) {
                            if (bool.booleanValue()) {
                                this.a.LJJIJL();
                            } else {
                                this.a.getClass();
                            }
                        }
                    });
                }
                VideoItemParams videoItemParams2 = this.i;
                Intrinsics.checkNotNull(videoItemParams2);
                Intrinsics.checkNotNullExpressionValue(videoItemParams2.feedItemFragment, "feedItemFragment");
            }
        }
        LJJIJIIJIL(qModel);
        LJJIJIL(qModel);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(final QModel qModel, QUIManager qUIManager) {
        QExecutor.INSTANCE.LIZIZ().post(new Runnable() { // from class: X.0kMZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJJIJIIJIL(qModel);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final void LJJII(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.VideoItemParams");
        C1025120cfr c1025120cfr = ((VideoItemParams) qModel).feedItemFragment;
        if (c1025120cfr != null && c1025120cfr.getActivity() == null) {
            return;
        }
        this.f3164m = true;
        if (!this.k) {
            this.k = true;
        }
        LJJIJIIJIL(qModel);
    }
}
