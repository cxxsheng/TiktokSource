package X;

import com.bytedance.android.xr.business.rtcmanager.systemservice.AVNoticeManager;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant;
import com.bytedance.android.xr.fusion.XrAvCallManager;
import com.bytedance.android.xr.fusion.view.XrFusionTextureViewController;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.business.IXrAudioPlayerAbility;
import com.bytedance.android.xr.xrsdk_api.business.IXrEffectGameRequiredAbility;
import com.bytedance.android.xr.xrsdk_api.business.IXrRTCMsgAbility;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import com.bytedance.android.xr.xrsdk_api.model.XrSceneEnum;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xIZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1817920xIZ implements IXrEffectGameRequiredAbility {
    public final /* synthetic */ XrAvCallManager LIZ;

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrEffectGameRequiredAbility
    public final void pauseIncomingRinging() {
        AVNoticeManager.LJFF("effectGameRequiredAbility");
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrEffectGameRequiredAbility
    public final void resumeIncomingRinging() {
        AVNoticeManager.LJII("effectGameRequiredAbility");
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrEffectGameRequiredAbility
    public final IXrAudioPlayerAbility getGameEffectAudioPlayer() {
        IXRLiveCore iXRLiveCore = this.LIZ.e;
        if (iXRLiveCore != null) {
            return iXRLiveCore.getAudioPlayerAbility();
        }
        return null;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrEffectGameRequiredAbility
    public final IXrRTCMsgAbility getMessageAbility() {
        IXRLiveCore iXRLiveCore = this.LIZ.e;
        if (iXRLiveCore != null) {
            return iXRLiveCore.getMessageAbility();
        }
        return null;
    }

    public C1817920xIZ(XrAvCallManager xrAvCallManager) {
        this.LIZ = xrAvCallManager;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrEffectGameRequiredAbility
    public final void getEffectHandler(Function1<? super Long, Unit> handlerCallback) {
        Intrinsics.checkNotNullParameter(handlerCallback, "handlerCallback");
        IXRLiveCore iXRLiveCore = this.LIZ.e;
        if (iXRLiveCore != null) {
            iXRLiveCore.getEffectHandler(handlerCallback);
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrEffectGameRequiredAbility
    public final void updateCaptureFps(int i) {
        IXRLiveCore iXRLiveCore = this.LIZ.e;
        if (iXRLiveCore != null) {
            iXRLiveCore.updateCaptureParams(null, null, Integer.valueOf(i));
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrEffectGameRequiredAbility
    public final void setRemoteAudioPlaybackVolume(int i) {
        List<ServerRoomParticipant> listLJIILLIIL;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRemoteAudioPlaybackVolume ");
        sb.append(i);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[effect_game] XrFusionCallManager", StringBuilderCache.release(sb), 1);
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

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrEffectGameRequiredAbility
    public final void switchScene(XrSceneEnum toScene, XrSceneEnum xrSceneEnum) {
        Intrinsics.checkNotNullParameter(toScene, "toScene");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("effectGameRequireAbility, switchScene toScene = ");
        sb.append(toScene);
        sb.append(", supposeCurrentScene = ");
        sb.append(xrSceneEnum);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrFusionCallManager_xrgame", StringBuilderCache.release(sb), 1);
        XrFusionTextureViewController xrFusionTextureViewController = this.LIZ.f7370m;
        if (xrFusionTextureViewController != null) {
            XrFusionTextureViewController.LJIIIIZZ(xrFusionTextureViewController, toScene, xrSceneEnum, false, 4);
        }
    }
}
