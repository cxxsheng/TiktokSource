package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.atlas.PhotoSaveBottomPanel;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter;

/* renamed from: X.0t6Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1656720t6Z implements InterfaceC1072160dtj {
    public final /* synthetic */ CommonHorizonPresenter LIZ;

    @Override // X.InterfaceC1072160dtj
    public final int LIZJ() {
        return this.LIZ.videoItemParams.LJI();
    }

    @Override // X.InterfaceC1072160dtj
    public final boolean LIZLLL() {
        return this.LIZ.videoItemParams.LJJJLIIL();
    }

    @Override // X.InterfaceC1072160dtj
    public final void LIZ() {
        FragmentActivity activity;
        Fragment fragment = this.LIZ.c;
        if (fragment != null && (activity = fragment.getActivity()) != null) {
            CommonHorizonPresenter commonHorizonPresenter = this.LIZ;
            PhotoSaveBottomPanel photoSaveBottomPanel = new PhotoSaveBottomPanel(activity, 0, commonHorizonPresenter.j, commonHorizonPresenter.H, "pinch_view");
            photoSaveBottomPanel.setEnterFrom(commonHorizonPresenter.h);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(photoSaveBottomPanel);
        }
    }

    public C1656720t6Z(CommonHorizonPresenter commonHorizonPresenter) {
        this.LIZ = commonHorizonPresenter;
    }

    @Override // X.InterfaceC1072160dtj
    public final void LIZIZ(boolean z) {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        VideoItemParams videoItemParams = this.LIZ.d;
        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.LJIILLIIL(this.LIZ.j, false, true);
        }
        if (z) {
            this.LIZ.a0().pauseLoop();
        } else {
            this.LIZ.w0();
        }
    }
}
