package X;

import com.bytedance.android.ad.sdk.api.video.IAdVideoStatusListener;
import com.ss.android.ad.lynx.api.ILynxVideoInitService;
import com.ss.android.ad.lynx.api.ILynxVideoInitServiceCreator;
import com.ss.android.excitingvideo.dynamicad.video.LynxVideoController;
import com.ss.android.excitingvideo.dynamicad.video.LynxVideoInitService;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.model.VideoCacheModel;
import com.ss.android.excitingvideo.video.AbsAdVideoAgent;
import com.ss.android.excitingvideo.video.BaseVideoView;
import com.ss.android.excitingvideo.video.RewardAdVideoAgent;
import com.ss.android.excitingvideo.video.VideoStatusListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.18sT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21463818sT implements ILynxVideoInitServiceCreator {
    public final /* synthetic */ C21462818sJ LIZ;

    @Override // com.ss.android.ad.lynx.api.ILynxVideoInitServiceCreator
    public final ILynxVideoInitService create() {
        C21462818sJ c21462818sJ = this.LIZ;
        LynxVideoInitService lynxVideoInitService = new LynxVideoInitService(c21462818sJ.d, c21462818sJ.f, 1, new C21466018sp(c21462818sJ.e, true));
        LynxVideoController videoController = lynxVideoInitService.getVideoController();
        this.LIZ.B = lynxVideoInitService.getVideoView();
        if (videoController != null) {
            this.LIZ.l = videoController;
            videoController.setCustomVideoStatusListener(new VideoStatusListener() { // from class: X.18sS
                @Override // com.ss.android.excitingvideo.video.VideoStatusListener
                public final void onPause() {
                }

                @Override // com.ss.android.excitingvideo.video.VideoStatusListener
                public final void onPlay() {
                }

                @Override // com.ss.android.excitingvideo.video.VideoStatusListener
                public final void onRenderFirstFrame(int i) {
                }

                @Override // com.ss.android.excitingvideo.video.VideoStatusListener
                public final void onStartPlay() {
                }

                @Override // com.ss.android.excitingvideo.video.VideoStatusListener
                public final void onComplete() {
                    C21462818sJ c21462818sJ2 = this.LIZ.LIZ;
                    c21462818sJ2.y = c21462818sJ2.e.isShowMask();
                }

                @Override // com.ss.android.excitingvideo.video.VideoStatusListener
                public final void onError(int i, String str) {
                    final C21462818sJ c21462818sJ2 = this.LIZ.LIZ;
                    BaseVideoView baseVideoView = c21462818sJ2.B;
                    if (baseVideoView != null) {
                        c21462818sJ2.C = 2;
                        baseVideoView.setRewardStateCallBack(c21462818sJ2.P);
                        TimonTransmit.android_view_View_post(c21462818sJ2.B, new Runnable() { // from class: X.18si
                            public CallbackRunnable _d_p;
                            public final /* synthetic */ int a = 2;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C21462818sJ c21462818sJ3 = c21462818sJ2;
                                if (c21462818sJ3.d == null) {
                                    return;
                                }
                                c21462818sJ3.B.initStateView(this.a);
                            }
                        });
                    }
                }

                @Override // com.ss.android.excitingvideo.video.VideoStatusListener
                public final void onPlayProgress(int i, int i2) {
                    VideoAd videoAd = this.LIZ.LIZ.e;
                    if (videoAd != null && i >= videoAd.getInspireTime() && !this.LIZ.LIZ.e.isLynxStageReward() && !this.LIZ.LIZ.e.isDisableNativeSendReward()) {
                        if (this.LIZ.LIZ.BV() || this.LIZ.LIZ.wV()) {
                            C21462818sJ c21462818sJ2 = this.LIZ.LIZ;
                            c21462818sJ2.zV(i, c21462818sJ2.e.getInspireTime(), this.LIZ.LIZ.e.getInspireTime());
                        }
                    }
                }
            });
        }
        return lynxVideoInitService;
    }

    @Override // com.ss.android.ad.lynx.api.ILynxVideoInitServiceCreator
    public final AbsAdVideoAgent getAgent() {
        VideoCacheModel videoCacheModel = this.LIZ.f;
        if (videoCacheModel == null) {
            return null;
        }
        if (videoCacheModel.getVideoAgent() == null) {
            this.LIZ.f.createVideoAgent();
        }
        RewardAdVideoAgent videoAgent = this.LIZ.f.getVideoAgent();
        if (videoAgent != null) {
            videoAgent.addListener(new IAdVideoStatusListener.Base() { // from class: X.18sb
                @Override // com.bytedance.android.ad.sdk.api.video.IAdVideoStatusListener.Base, com.bytedance.android.ad.sdk.api.video.IAdVideoStatusListener
                public final void onProgress(int i, int i2) {
                    int iCeil = (int) Math.ceil(i / 1000.0d);
                    VideoAd videoAd = this.LIZ.LIZ.e;
                    if (videoAd != null && iCeil >= videoAd.getInspireTime() && !this.LIZ.LIZ.e.isLynxStageReward() && !this.LIZ.LIZ.e.isDisableNativeSendReward()) {
                        if (this.LIZ.LIZ.BV() || this.LIZ.LIZ.wV()) {
                            C21462818sJ c21462818sJ = this.LIZ.LIZ;
                            c21462818sJ.zV(iCeil, c21462818sJ.e.getInspireTime(), this.LIZ.LIZ.e.getInspireTime());
                        }
                    }
                }
            });
        }
        return videoAgent;
    }

    public C21463818sT(C21462818sJ c21462818sJ) {
        this.LIZ = c21462818sJ;
    }
}
