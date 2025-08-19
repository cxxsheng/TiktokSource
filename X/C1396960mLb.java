package X;

import android.view.View;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;

/* renamed from: X.0mLb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1396960mLb extends MomentSyncPresenter {
    public C1396960mLb() {
        super(0);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        VideoItemParams videoItemParams;
        BaseFeedPlayerView feedPlayerView;
        View videoView;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && (feedPlayerView = videoItemParams.getFeedPlayerAbility().getFeedPlayerView()) != null && (videoView = feedPlayerView.getVideoView()) != null) {
            videoView.setAlpha(0.0f);
        }
    }
}
