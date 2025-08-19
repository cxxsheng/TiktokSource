package X;

import com.bytedance.android.xr.business.ab.XrAudioOutputSwitch;
import com.bytedance.android.xr.business.ab.XrFixMediaModeExp;
import com.bytedance.android.xr.business.ab.XrKefuMediaModeExp;
import com.bytedance.android.xr.business.manager.xr.device.XrCollectDeviceManager;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.fusion.feedshare.FeedShareRoomABInfo;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.fusion.feedshare.model.XrFeedShareLocalInfo;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.statemachine.RoomState;
import com.bytedance.android.xr.xrsdk_api.business.IXrAudioScenarioTransfer;
import com.bytedance.android.xr.xrsdk_api.model.XrSceneEnum;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xIX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1817900xIX implements IXrAudioScenarioTransfer, InterfaceC1813980xCD, InterfaceC1823580xRh {
    public final XrRoomInfo a;
    public final InterfaceC1818900xK9 b;
    public final boolean c;
    public volatile boolean d;
    public final Lazy e;

    public static Integer LIZ() {
        FeedShareRoomABInfo feedShareRoomABInfo;
        XrFeedShareSceneManager.a.getClass();
        XrFeedShareLocalInfo xrFeedShareLocalInfo = XrFeedShareSceneManager.g;
        if (xrFeedShareLocalInfo != null && (feedShareRoomABInfo = xrFeedShareLocalInfo.LIZJ) != null) {
            return feedShareRoomABInfo.getMediaType();
        }
        return null;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrAudioScenarioTransfer
    public final void onCallEnd() {
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        XrRtcLogger.LIZ.LJI("XrAudioScenarioTransfer", "onCallEnd");
        this.b.setAudioScenario(3, true);
        XrRoomInfo xrRoomInfo = this.a;
        if (xrRoomInfo != null && (xrCollectDeviceManagerLJIIIZ = xrRoomInfo.LJIIIZ()) != null) {
            xrCollectDeviceManagerLJIIIZ.LJI(this);
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrAudioScenarioTransfer
    public final void onMediaTypeChanged() {
        Integer numLIZ;
        Integer numLIZ2;
        Integer numLIZ3;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMediaTypeChanged mediaType = ");
        sb.append(LIZ());
        xrRtcLogger.LJI("XrAudioScenarioTransfer", StringBuilderCache.release(sb));
        XrFeedShareSceneManager.a.getClass();
        if (XrFeedShareSceneManager.LJIILLIIL()) {
            Integer numLIZ4 = LIZ();
            if ((numLIZ4 != null && numLIZ4.intValue() == 1) || ((numLIZ = LIZ()) != null && numLIZ.intValue() == 2)) {
                if ((!this.d && (numLIZ3 = LIZ()) != null && numLIZ3.intValue() == 2) || ((numLIZ2 = LIZ()) != null && numLIZ2.intValue() == 1)) {
                    this.b.setRuntimeParameters("HighQualityFeedShare");
                    this.d = true;
                }
            }
        }
    }

    @Override // X.InterfaceC1823580xRh
    @Deprecated(message = "这一套还不成熟，不保证业务逻辑的正确性，慎用！")
    public final void LJIIIIZZ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrAudioScenarioTransfer
    public final void handleHeadsetStatusChange(boolean z) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleHeadsetStatusChange enableSpeaker = ");
        sb.append(z);
        xrRtcLogger.LJI("XrAudioScenarioTransfer", StringBuilderCache.release(sb));
        if (this.c) {
            return;
        }
        if (!z) {
            this.b.setAudioScenario(2, false);
        } else {
            this.b.setAudioScenario(3, false);
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrAudioScenarioTransfer
    public final void switchOnTheCall(XrSceneEnum currentScene) {
        Intrinsics.checkNotNullParameter(currentScene, "currentScene");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchOnTheCall, voipCallUseCommunicationMode=");
        sb.append(((Boolean) this.e.getValue()).booleanValue());
        sb.append(", currentScene=");
        sb.append(currentScene);
        xrRtcLogger.LJI("XrAudioScenarioTransfer", StringBuilderCache.release(sb));
        if (this.c) {
            this.b.setAudioScenario(3, true);
        } else if (!((Boolean) this.e.getValue()).booleanValue() || currentScene == XrSceneEnum.INTERACT) {
            this.b.setAudioScenario(1, true);
        } else {
            this.b.setAudioScenario(2, true);
        }
        this.b.setRuntimeParameters("");
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrAudioScenarioTransfer
    public final void switchScene(XrSceneEnum toScene) {
        Integer numLIZ;
        Integer numLIZ2;
        Intrinsics.checkNotNullParameter(toScene, "toScene");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchScene toScene = ");
        sb.append(toScene.getValue());
        sb.append(", mediaType = ");
        sb.append(LIZ());
        xrRtcLogger.LJI("XrAudioScenarioTransfer", StringBuilderCache.release(sb));
        Integer numLIZ3 = LIZ();
        if ((numLIZ3 == null || numLIZ3.intValue() != 1) && ((numLIZ = LIZ()) == null || numLIZ.intValue() != 2)) {
            return;
        }
        if (toScene != XrSceneEnum.INTERACT || ((numLIZ2 = LIZ()) != null && numLIZ2.intValue() == 2 && this.d)) {
            this.b.setRuntimeParameters("default");
            this.d = true;
        } else {
            this.b.setRuntimeParameters("HighQualityFeedShare");
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrAudioScenarioTransfer
    public final void onCallJoinChannel(XrSceneEnum currentScene) {
        Integer numLIZ;
        Integer numLIZ2;
        XrRoomInfo xrRoomInfo;
        XrEvnModel xrEvnModel;
        Intrinsics.checkNotNullParameter(currentScene, "currentScene");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCallJoinChannel currentScene = ");
        sb.append(currentScene);
        xrRtcLogger.LJI("XrAudioScenarioTransfer", StringBuilderCache.release(sb));
        if (!this.c && ((xrRoomInfo = this.a) == null || (xrEvnModel = xrRoomInfo.LJI) == null || !xrEvnModel.isKefuCallV2() ? ((Number) XrFixMediaModeExp.LIZ.getValue()).intValue() != 2 : ((Number) XrFixMediaModeExp.LIZ.getValue()).intValue() <= 0)) {
            if (XrAudioOutputSwitch.LIZ()) {
                this.b.setAudioScenario(2, true);
            } else {
                this.b.setAudioScenario(3, true);
            }
        }
        if (currentScene == XrSceneEnum.INTERACT && (((numLIZ = LIZ()) != null && numLIZ.intValue() == 1) || ((numLIZ2 = LIZ()) != null && numLIZ2.intValue() == 2))) {
            this.b.setRuntimeParameters("HighQualityFeedShare");
        } else {
            this.b.setRuntimeParameters("default");
            this.d = true;
        }
    }

    public C1817900xIX(XrRoomInfo xrRoomInfo, C1818310xJC rtcAudioScenarioInterface) {
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        Intrinsics.checkNotNullParameter(rtcAudioScenarioInterface, "rtcAudioScenarioInterface");
        this.a = xrRoomInfo;
        this.b = rtcAudioScenarioInterface;
        boolean zLIZ = XrKefuMediaModeExp.LIZ(xrRoomInfo);
        this.c = zLIZ;
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(119));
        if (xrRoomInfo != null && (xrCollectDeviceManagerLJIIIZ = xrRoomInfo.LJIIIZ()) != null) {
            xrCollectDeviceManagerLJIIIZ.LIZ(this, false);
        }
        if (zLIZ) {
            XrRtcLogger.LIZ.LJI("XrAudioScenarioTransfer", "kefu setAudioScenario->MEDIA when init.");
            rtcAudioScenarioInterface.setAudioScenario(3, true);
        }
    }

    @Override // X.InterfaceC1813980xCD
    public final void LJ(RoomState fromState, RoomState toState, Object obj) {
        XrSceneEnum xrSceneEnum;
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
        if (toState == RoomState.ONTHECALL) {
            if (C1814770xDU.f3758Y.c == null) {
                xrSceneEnum = XrSceneEnum.CALLING;
            } else {
                XrFeedShareSceneManager.a.getClass();
                if (XrFeedShareSceneManager.LJIILLIIL()) {
                    xrSceneEnum = XrSceneEnum.INTERACT;
                } else {
                    xrSceneEnum = XrSceneEnum.CALLING;
                }
            }
            switchOnTheCall(xrSceneEnum);
            return;
        }
        RoomState.Companion.getClass();
        if (!C1814930xDk.LIZ(toState)) {
            return;
        }
        onCallEnd();
    }

    @Override // X.InterfaceC1813980xCD
    public final void LJFF(XrRoomInfo xrRoomInfo, RoomState roomState, RoomState roomState2, Object obj) {
        C1442905e4.LIZ(xrRoomInfo, roomState, roomState2);
    }

    @Override // X.InterfaceC1823580xRh
    public final void LJIIZILJ(int i, Boolean bool, String source, boolean z) {
        Intrinsics.checkNotNullParameter(source, "source");
    }

    @Override // X.InterfaceC1823580xRh
    public final void LJIL(int i, Boolean bool, String source, boolean z) {
        Intrinsics.checkNotNullParameter(source, "source");
    }
}
