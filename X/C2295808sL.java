package X;

import Y.AObjectS144S0100000_4;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter;
import com.ss.android.ugc.aweme.longvideo.CleanModeProxyManager;
import com.ss.android.ugc.aweme.longvideo.vm.LongVideoFeedItemFragmentVM;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08sL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2295808sL extends AbsLVFeedPresenter {
    public final CleanModeProxyManager b = new CleanModeProxyManager();
    public final AObjectS144S0100000_4 c = new AObjectS144S0100000_4(this, 185);

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        String aid;
        super.onUnBind();
        InterfaceC1659530tB6 mFeedContext = this.videoItemParams.mFeedContext;
        Intrinsics.checkNotNullExpressionValue(mFeedContext, "mFeedContext");
        Aweme aweme = this.videoItemParams.getAweme();
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        LongVideoFeedItemFragmentVM longVideoFeedItemFragmentVMLIZIZ = C2297908sg.LIZIZ(mFeedContext, aid);
        longVideoFeedItemFragmentVMLIZIZ.Zk1().removeObserver(this.b.LJFF);
        longVideoFeedItemFragmentVMLIZIZ.Yk1().removeObserver(this.b.LJI);
    }

    @Override // com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter
    public final void bind(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        CleanModeProxyManager cleanModeProxyManager = this.b;
        QUIManager uiManager = getQContext().getUiManager();
        cleanModeProxyManager.getClass();
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        cleanModeProxyManager.LJIIIZ = videoItemParams;
        cleanModeProxyManager.LJIIIIZZ = uiManager;
        cleanModeProxyManager.LJII = C2145808Mb.LIZ(videoItemParams.feedItemFragment);
    }

    @Override // com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        String aid;
        super.observeVM(fragment);
        if (fragment != null) {
            ((FeedItemFragmentVM) ViewModelProviders.of(fragment).get(FeedItemFragmentVM.class)).getDoAdaptation().observe(fragment, this.c);
            InterfaceC1659530tB6 mFeedContext = this.videoItemParams.mFeedContext;
            Intrinsics.checkNotNullExpressionValue(mFeedContext, "mFeedContext");
            Aweme aweme = this.videoItemParams.getAweme();
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            LongVideoFeedItemFragmentVM longVideoFeedItemFragmentVMLIZIZ = C2297908sg.LIZIZ(mFeedContext, aid);
            longVideoFeedItemFragmentVMLIZIZ.Zk1().observe(fragment, this.b.LJFF);
            longVideoFeedItemFragmentVMLIZIZ.Yk1().observe(fragment, this.b.LJI);
        }
    }
}
