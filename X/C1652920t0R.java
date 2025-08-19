package X;

import android.text.TextUtils;
import android.view.View;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.feed.model.TopViewLiveInfo;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;

/* renamed from: X.0t0R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1652920t0R implements InterfaceC2195308c8 {
    public final /* synthetic */ VideoViewHolder LIZ;

    @Override // X.InterfaceC2195308c8
    public final /* synthetic */ void LIZJ() {
    }

    @Override // X.InterfaceC2195308c8
    public final /* synthetic */ void LJIIIZ() {
    }

    @Override // X.InterfaceC2195308c8
    public final View LJIIIIZZ() {
        return this.LIZ.F;
    }

    @Override // X.InterfaceC2195308c8
    public final View getRootView() {
        return this.LIZ.C;
    }

    @Override // X.InterfaceC2195308c8
    public final void LIZ() {
        FeedItemFragmentVM feedItemFragmentVM = this.LIZ.H0;
        if (feedItemFragmentVM != null) {
            feedItemFragmentVM.z5.postValue(1);
        }
        if (this.LIZ.s.getCurrentViewHolder() != null && this.LIZ.s.getCurrentViewHolder().getFeedUGView() != null) {
            this.LIZ.s.getCurrentViewHolder().getFeedUGView().LIZ();
        }
    }

    @Override // X.InterfaceC2195308c8
    public final void LIZIZ() {
        if (this.LIZ.s.getCurrentViewHolder() != null && this.LIZ.s.getCurrentViewHolder().getFeedUGView() != null) {
            this.LIZ.s.getCurrentViewHolder().getFeedUGView().LIZIZ();
        }
    }

    @Override // X.InterfaceC2195308c8
    public final void LIZLLL() {
        this.LIZ.LJLIIL();
        this.LIZ.getClass();
        FeedItemFragmentVM feedItemFragmentVM = this.LIZ.H0;
        if (feedItemFragmentVM != null) {
            feedItemFragmentVM.V0.postValue(Boolean.TRUE);
        }
        if (this.LIZ.s.getCurrentViewHolder() != null && this.LIZ.s.getCurrentViewHolder().getFeedUGView() != null) {
            this.LIZ.s.getCurrentViewHolder().getFeedUGView().LIZLLL();
        }
    }

    @Override // X.InterfaceC2195308c8
    public final void LJ() {
        FeedItemFragmentVM feedItemFragmentVM = this.LIZ.H0;
        if (feedItemFragmentVM != null) {
            feedItemFragmentVM.A5.postValue(1);
        }
        if (this.LIZ.s.getCurrentViewHolder() != null && this.LIZ.s.getCurrentViewHolder().getFeedUGView() != null) {
            this.LIZ.s.getCurrentViewHolder().getFeedUGView().LJ();
        }
    }

    @Override // X.InterfaceC2195308c8
    public final void tryDismissInteractStickerPop() {
        FeedItemFragmentVM feedItemFragmentVM = this.LIZ.H0;
        if (feedItemFragmentVM != null) {
            feedItemFragmentVM.B5.postValue(1);
        }
        if (this.LIZ.s.getCurrentViewHolder() != null && this.LIZ.s.getCurrentViewHolder().getFeedUGView() != null) {
            this.LIZ.s.getCurrentViewHolder().getFeedUGView().tryDismissInteractStickerPop();
        }
    }

    public C1652920t0R(VideoViewHolder videoViewHolder) {
        this.LIZ = videoViewHolder;
    }

    @Override // X.InterfaceC2195308c8
    public final void LJFF(int i) {
        this.LIZ.a.bl1(Integer.valueOf(i), "video_show_share_guide_animation");
        this.LIZ.H0.P.setValue(Integer.valueOf(i));
        if (this.LIZ.s.getCurrentViewHolder() != null && this.LIZ.s.getCurrentViewHolder().getFeedUGView() != null) {
            this.LIZ.s.getCurrentViewHolder().getFeedUGView().LJFF(i);
        }
    }

    @Override // X.InterfaceC2195308c8
    public final void LJI(TopViewLiveInfo topViewLiveInfo) {
        AwemeSplashInfo awemeSplashInfoLJIILLIIL;
        if (!CommonAdDataBaseUtils.LJJLJ(this.LIZ.mAweme) || (awemeSplashInfoLJIILLIIL = CommonAdDataBaseUtils.LJIILLIIL(this.LIZ.mAweme)) == null) {
            return;
        }
        awemeSplashInfoLJIILLIIL.topViewLiveInfo = topViewLiveInfo;
        VideoViewHolder videoViewHolder = this.LIZ;
        videoViewHolder.a.bl1(videoViewHolder.H2, "top_view_live_tray_update");
        VideoViewHolder videoViewHolder2 = this.LIZ;
        videoViewHolder2.V0.a.setValue(videoViewHolder2.H2);
        if (this.LIZ.s.getCurrentViewHolder() != null && this.LIZ.s.getCurrentViewHolder().getFeedUGView() != null) {
            this.LIZ.s.getCurrentViewHolder().getFeedUGView().LJI(topViewLiveInfo);
        }
    }

    @Override // X.InterfaceC2195308c8
    public final void LJII(Aweme aweme) {
        Aweme aweme2 = this.LIZ.mAweme;
        if (aweme2 == null || !TextUtils.equals(aweme2.getAid(), aweme.getAid())) {
            return;
        }
        VideoViewHolder videoViewHolder = this.LIZ;
        if (videoViewHolder.a == null) {
            return;
        }
        videoViewHolder.mAweme.setStatistics(aweme.getStatistics());
        VideoViewHolder videoViewHolder2 = this.LIZ;
        videoViewHolder2.a.bl1(videoViewHolder2.H2, "awesome_update_data");
        this.LIZ.H0.y.postValue(aweme);
        if (this.LIZ.s.getCurrentViewHolder() != null && this.LIZ.s.getCurrentViewHolder().getFeedUGView() != null) {
            this.LIZ.s.getCurrentViewHolder().getFeedUGView().LJII(aweme);
        }
    }
}
