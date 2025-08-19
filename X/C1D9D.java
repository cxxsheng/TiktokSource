package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.im.quickshare.FeedGuideShareBtnBizPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;

/* renamed from: X.1D9D, reason: invalid class name */
/* loaded from: classes44.dex */
public interface C1D9D {
    void LIZ();

    void LIZIZ(QContext qContext, Fragment fragment, FeedItemFragmentVM feedItemFragmentVM);

    boolean LIZJ(VideoItemParams videoItemParams);

    void LIZLLL(FeedGuideShareBtnBizPresenter feedGuideShareBtnBizPresenter);

    boolean LJ();

    void LJFF();

    void reset();

    boolean shouldCreateModule(FeedParam feedParam);

    boolean shouldShow(VideoItemParams videoItemParams);
}
