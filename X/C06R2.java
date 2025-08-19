package X;

import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.ILoggerDepend;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.06R2, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06R2 implements ILoggerDepend {
    @Override // com.bytedance.android.livesdk.api.ILoggerDepend
    public final boolean isAlogOpt() {
        return true;
    }

    @Override // com.bytedance.android.livesdk.api.ILoggerDepend
    public final boolean isUIPhysicalLandscapeInResConfiguration() {
        return OrientationUtils.LJIIL();
    }

    @Override // com.bytedance.android.livesdk.api.ILoggerDepend
    public final String isDeviceTypePad() {
        if (PadConfigUtils.LIZ()) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    @Override // com.bytedance.android.livesdk.api.ILoggerDepend
    public final String getFuntionType() {
        String currentFunctionType = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentFunctionType();
        Intrinsics.checkNotNullExpressionValue(currentFunctionType, "getCurrentFunctionType(...)");
        return currentFunctionType;
    }

    @Override // com.bytedance.android.livesdk.api.ILoggerDepend
    public final boolean isEnableSwitchLandscape() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null) {
            return roomContextLIZLLL.f9;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.api.ILoggerDepend
    public final String getEventLiveType(C17NH streamType) {
        Intrinsics.checkNotNullParameter(streamType, "streamType");
        return C0C7G.LIZ(streamType);
    }

    @Override // com.bytedance.android.livesdk.api.ILoggerDepend
    public final void putSjbUgcExtraRenderParams(String str, Map<String, String> map) {
        Long longOrNull;
        ILivePlayerClient iLivePlayerClientPlayer;
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController;
        Intrinsics.checkNotNullParameter(map, "map");
        if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null && (iLivePlayerClientPlayer = LivePlatformPlayerManager.curRoomPlayer(longOrNull.longValue(), false).player()) != null && (iLivePlayerExtraRenderControllerExtraRenderController = iLivePlayerClientPlayer.extraRenderController()) != null) {
            iLivePlayerExtraRenderControllerExtraRenderController.LJIIZILJ(map);
        }
    }
}
