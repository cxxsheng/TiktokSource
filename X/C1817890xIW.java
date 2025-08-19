package X;

import com.bytedance.android.xferrari.livecore.api.v2.StreamOptType;
import com.bytedance.android.xr.business.manager.xr.device.XrCollectDeviceManager;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.business.rtcmanager.systemservice.AVNoticeManager;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant;
import com.bytedance.android.xr.fusion.XrAvCallManager;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.fusion.view.XrFusionTexturePresenter;
import com.bytedance.android.xr.fusion.view.XrFusionTextureViewController;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.business.IXrFeedShareAbility;
import com.bytedance.android.xr.xrsdk_api.business.IXrRTCMsgAbility;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import com.bytedance.android.xr.xrsdk_api.model.XrSceneEnum;
import com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xIW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1817890xIW implements IXrFeedShareAbility {
    public final /* synthetic */ XrAvCallManager LIZ;

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrFeedShareAbility
    public final void pauseIncomingRinging() {
        AVNoticeManager.LJFF("feedShareAbility");
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrFeedShareAbility
    public final void resumeIncomingRinging() {
        AVNoticeManager.LJII("feedShareAbility");
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrFeedShareAbility
    public final void fsFloatWindowCheckAndShowIMPage() {
        XrFusionTexturePresenter xrFusionTexturePresenter;
        XrFusionTextureViewController xrFusionTextureViewController = this.LIZ.f7370m;
        if (xrFusionTextureViewController != null && (xrFusionTexturePresenter = xrFusionTextureViewController.LIZJ) != null) {
            xrFusionTexturePresenter.LJI();
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrFeedShareAbility
    public final void fsFloatWindowClose() {
        XrFusionTexturePresenter xrFusionTexturePresenter;
        XrFusionTextureViewController xrFusionTextureViewController = this.LIZ.f7370m;
        if (xrFusionTextureViewController != null && (xrFusionTexturePresenter = xrFusionTextureViewController.LIZJ) != null) {
            xrFusionTexturePresenter.LJII();
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrFeedShareAbility
    public final void fsFloatWindowInviteMember() {
        XrFusionTexturePresenter xrFusionTexturePresenter;
        XrFusionTextureViewController xrFusionTextureViewController = this.LIZ.f7370m;
        if (xrFusionTextureViewController != null && (xrFusionTexturePresenter = xrFusionTextureViewController.LIZJ) != null) {
            xrFusionTexturePresenter.LJIIIIZZ();
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrFeedShareAbility
    public final void fsFloatWindowMuteAudio() {
        XrFusionTexturePresenter xrFusionTexturePresenter;
        XrFusionTextureViewController xrFusionTextureViewController = this.LIZ.f7370m;
        if (xrFusionTextureViewController != null && (xrFusionTexturePresenter = xrFusionTextureViewController.LIZJ) != null) {
            xrFusionTexturePresenter.LJIIIZ();
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrFeedShareAbility
    public final void fsFloatWindowRecoverFullScreen() {
        XrFusionTexturePresenter xrFusionTexturePresenter;
        XrFusionTextureViewController xrFusionTextureViewController = this.LIZ.f7370m;
        if (xrFusionTextureViewController != null && (xrFusionTexturePresenter = xrFusionTextureViewController.LIZJ) != null) {
            xrFusionTexturePresenter.LJIIJ();
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrFeedShareAbility
    public final long getAudioLongAddress() {
        IXRLiveCore iXRLiveCore = this.LIZ.e;
        if (iXRLiveCore != null) {
            return iXRLiveCore.getAudioLongAddress();
        }
        return 0L;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrFeedShareAbility
    public final IXrRTCMsgAbility getMessageAbility() {
        IXRLiveCore iXRLiveCore = this.LIZ.e;
        if (iXRLiveCore != null) {
            return iXRLiveCore.getMessageAbility();
        }
        return null;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrFeedShareAbility
    public final IXrtcHostFeedShareComponent.XrVoiceTraitListener getVoiceTrait() {
        IXRLiveCore iXRLiveCore = this.LIZ.e;
        if (iXRLiveCore != null) {
            return iXRLiveCore.getVoiceTrait();
        }
        return null;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrFeedShareAbility
    public final void onMediaTypeChanged() {
        C1817900xIX c1817900xIX = this.LIZ.Q;
        if (c1817900xIX != null) {
            c1817900xIX.onMediaTypeChanged();
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrFeedShareAbility
    public final void checkOutputDevice() {
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        AbstractC1814050xCK abstractC1814050xCK;
        XrRoomInfo xrRoomInfo = this.LIZ.c;
        if (xrRoomInfo != null && (xrCollectDeviceManagerLJIIIZ = xrRoomInfo.LJIIIZ()) != null && (abstractC1814050xCK = xrCollectDeviceManagerLJIIIZ.LIZJ) != null) {
            AVNoticeManager.LIZ(abstractC1814050xCK);
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrFeedShareAbility
    public final void checkSpeakerMode() {
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        XrRoomInfo xrRoomInfo = this.LIZ.c;
        if (xrRoomInfo != null && (xrCollectDeviceManagerLJIIIZ = xrRoomInfo.LJIIIZ()) != null && xrCollectDeviceManagerLJIIIZ.LJFF()) {
            AVNoticeManager.LIZIZ(true);
        } else {
            AVNoticeManager.LIZIZ(false);
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrFeedShareAbility
    public final void floatWindowPlayStatusChange() {
        XrFusionTexturePresenter xrFusionTexturePresenter;
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "XrFusionCallManager", "floatWindowPlayStatusChange", 1);
        XrFusionTextureViewController xrFusionTextureViewController = this.LIZ.f7370m;
        if (xrFusionTextureViewController != null && (xrFusionTexturePresenter = xrFusionTextureViewController.LIZJ) != null) {
            xrFusionTexturePresenter.LJFF();
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrFeedShareAbility
    public final boolean isFloatWindowCleanScreenStatus() {
        XrFusionTexturePresenter xrFusionTexturePresenter;
        XrFusionTextureViewController xrFusionTextureViewController = this.LIZ.f7370m;
        if (xrFusionTextureViewController != null && (xrFusionTexturePresenter = xrFusionTextureViewController.LIZJ) != null) {
            return xrFusionTexturePresenter.LJIILJJIL();
        }
        return false;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrFeedShareAbility
    public final void trySwitchCamera() {
        XrFusionTextureViewController xrFusionTextureViewController;
        Boolean boolValueOf;
        Integer numValueOf;
        AbstractC1814990xDq abstractC1814990xDq;
        XrEvnModel xrEvnModel;
        AbstractC1814990xDq abstractC1814990xDq2;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrFusionCallManager", "trySwitchCamera.", 1);
        XrRoomInfo xrRoomInfo = C1814770xDU.f3758Y.c;
        if (xrRoomInfo == null) {
            return;
        }
        boolean zLIZLLL = xrRoomInfo.LJIIIZ().LIZLLL();
        XrAvCallManager xrAvCallManager = this.LIZ;
        C1818490xJU c1818490xJU = xrAvCallManager.p;
        if (c1818490xJU != null) {
            IXRLiveCore iXRLiveCore = xrAvCallManager.e;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("trySwitchCamera cameraOn = ");
            sb.append(zLIZLLL);
            sb.append(", isOnCall = ");
            XrRoomInfo xrRoomInfo2 = c1818490xJU.LIZ;
            if (xrRoomInfo2 != null && (abstractC1814990xDq2 = xrRoomInfo2.LJJIIZ) != null) {
                boolValueOf = Boolean.valueOf(abstractC1814990xDq2.LJFF());
            } else {
                boolValueOf = null;
            }
            sb.append(boolValueOf);
            sb.append(",isFeedSharePageShow = ");
            XrFeedShareSceneManager.a.getClass();
            sb.append(XrFeedShareSceneManager.LJJI());
            sb.append(", caemraFacingL=");
            XrRoomInfo xrRoomInfo3 = c1818490xJU.LIZ;
            if (xrRoomInfo3 != null && (xrEvnModel = xrRoomInfo3.LJI) != null) {
                numValueOf = Integer.valueOf(xrEvnModel.getCameraFacing());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_feed] XrCameraOffStrategy", StringBuilderCache.release(sb), 1);
            if (zLIZLLL) {
                if (iXRLiveCore != null) {
                    iXRLiveCore.startVideoCapture("trySwitchCamera");
                }
                XrRoomInfo xrRoomInfo4 = c1818490xJU.LIZ;
                if (xrRoomInfo4 != null && (abstractC1814990xDq = xrRoomInfo4.LJJIIZ) != null && abstractC1814990xDq.LJFF() && iXRLiveCore != null) {
                    iXRLiveCore.muteLocalStreamOpt(false, StreamOptType.VIDEO, null);
                }
            } else if (iXRLiveCore != null) {
                iXRLiveCore.muteLocalStreamOpt(true, StreamOptType.VIDEO, null);
                iXRLiveCore.stopVideoCapture("trySwitchCamera");
            }
        }
        ServerRoomParticipant serverRoomParticipantLJIIJ = xrRoomInfo.LJIIJ();
        if (serverRoomParticipantLJIIJ != null && (xrFusionTextureViewController = this.LIZ.f7370m) != null) {
            xrFusionTextureViewController.LJFF(String.valueOf(serverRoomParticipantLJIIJ.getUserImUid()), !zLIZLLL);
        }
        List<ServerRoomParticipant> listLJIILLIIL = xrRoomInfo.LJIILLIIL(Long.valueOf(XrUserManager.LIZJ()));
        if (listLJIILLIIL != null) {
            XrAvCallManager xrAvCallManager2 = this.LIZ;
            for (ServerRoomParticipant serverRoomParticipant : listLJIILLIIL) {
                XrFusionTextureViewController xrFusionTextureViewController2 = xrAvCallManager2.f7370m;
                if (xrFusionTextureViewController2 != null) {
                    xrFusionTextureViewController2.LJFF(String.valueOf(serverRoomParticipant.getUserImUid()), serverRoomParticipant.isCameraOff());
                }
            }
        }
        xrRoomInfo.LJJJJJL(zLIZLLL);
    }

    public C1817890xIW(XrAvCallManager xrAvCallManager) {
        this.LIZ = xrAvCallManager;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrFeedShareAbility
    public final void changeFloatWindowControlStatus(Boolean bool) {
        XrFusionTexturePresenter xrFusionTexturePresenter;
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "XrFusionCallManager", "changeFloatWindowControlStatus", 1);
        XrFusionTextureViewController xrFusionTextureViewController = this.LIZ.f7370m;
        if (xrFusionTextureViewController != null && (xrFusionTexturePresenter = xrFusionTextureViewController.LIZJ) != null) {
            xrFusionTexturePresenter.LIZJ(bool);
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrFeedShareAbility
    public final void setBackgroundMusicVolume(float f) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setBackgroundMusicVolume ");
        sb.append(f);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_feed_audio] XrFusionCallManager", StringBuilderCache.release(sb), 1);
        IXRLiveCore iXRLiveCore = this.LIZ.e;
        if (iXRLiveCore != null) {
            iXRLiveCore.setBackgroundMusicVolume(f);
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrFeedShareAbility
    public final void setRemoteAudioPlaybackVolume(int i) {
        List<ServerRoomParticipant> listLJIILLIIL;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRemoteAudioPlaybackVolume ");
        sb.append(i);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_feed_audio] XrFusionCallManager", StringBuilderCache.release(sb), 1);
        XrRoomInfo xrRoomInfo = this.LIZ.c;
        if (xrRoomInfo != null && (listLJIILLIIL = xrRoomInfo.LJIILLIIL(Long.valueOf(XrUserManager.LIZJ()))) != null) {
            XrAvCallManager xrAvCallManager = this.LIZ;
            for (ServerRoomParticipant serverRoomParticipant : listLJIILLIIL) {
                IXRLiveCore iXRLiveCore = xrAvCallManager.e;
                if (iXRLiveCore != null) {
                    iXRLiveCore.setRemoteAudioPlaybackVolume(String.valueOf(serverRoomParticipant.getUserImUid()), i);
                }
            }
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrFeedShareAbility
    public final void tryEndCalling(String reason, boolean z) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.LIZ.LJJIIJZLJL(reason, "by_feedshare", z);
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrFeedShareAbility
    public final void switchScene(XrSceneEnum toScene, XrSceneEnum xrSceneEnum) {
        Intrinsics.checkNotNullParameter(toScene, "toScene");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchScene supposeCurrentScene = ");
        sb.append(xrSceneEnum);
        sb.append(", toScene = ");
        sb.append(toScene);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrFusionCallManager", StringBuilderCache.release(sb), 1);
        this.LIZ.LJJIZ(toScene, xrSceneEnum);
    }
}
