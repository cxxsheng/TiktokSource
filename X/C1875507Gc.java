package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerScene;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;

/* renamed from: X.07Gc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1875507Gc {
    public static int LIZ;
    public static boolean LIZIZ = true;
    public static boolean LIZJ = true;
    public static float LIZLLL = 1.0f;
    public static boolean LJ;
    public static C2485309ho LJFF;

    public static float LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LandscapePicTypeSettingManager getInitScaleValue ");
        sb.append(LIZLLL);
        ALogger.d("SandwichBorderInfo", StringBuilderCache.release(sb));
        return LIZLLL;
    }

    public static boolean LIZJ() {
        boolean z;
        ILivePlayerClient iLivePlayerClientPlayer;
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController;
        InterfaceC1162204Zt<Room> room;
        Room value = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        }
        ILivePlatformPlayer iLivePlatformPlayerCurRoomPlayer = LivePlatformPlayerManager.INSTANCE.curRoomPlayer();
        if (iLivePlatformPlayerCurRoomPlayer != null && (iLivePlayerClientPlayer = iLivePlatformPlayerCurRoomPlayer.player()) != null && (iLivePlayerExtraRenderControllerExtraRenderController = iLivePlayerClientPlayer.extraRenderController()) != null && iLivePlayerExtraRenderControllerExtraRenderController.LJIJJ()) {
            z = true;
        } else {
            z = false;
        }
        if (new SSettingKey<Boolean>() { // from class: X.07Gd
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && value != null && !value.isMediaRoom() && !value.isMergeVSRoom() && !z) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL() {
        boolean z;
        InterfaceC1162204Zt<Room> room;
        Room value;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null && !value.isMergeVSRoom() && !value.isMediaRoom() && !value.isCompoundScene()) {
            z = true;
        } else {
            z = false;
        }
        if (C077K.LIZ.getValue().booleanValue() && z) {
            return true;
        }
        return false;
    }

    public static boolean LJ() {
        InterfaceC1162204Zt<Room> room;
        Room value;
        RoomAuthStatus roomAuthStatus;
        InterfaceC1725406iX interfaceC1725406iXLIZLLL;
        InterfaceC1162704Zy<Episode> episode;
        Episode value2;
        IRoomAuthStatus roomAuthStatus2;
        if (PadConfigUtils.LIZJ()) {
            return false;
        }
        InterfaceC1753706n6 interfaceC1753706n6LIZJ = C1756906nc.LIZJ();
        if (interfaceC1753706n6LIZJ != null && interfaceC1753706n6LIZJ.LIZJ(null) && (interfaceC1725406iXLIZLLL = C1756906nc.LIZLLL(null)) != null && (episode = ((ReplayDataContext) interfaceC1725406iXLIZLLL).getEpisode()) != null && (value2 = episode.getValue()) != null && (roomAuthStatus2 = value2.getRoomAuthStatus()) != null && roomAuthStatus2.getVideoAmplificationType() == 1) {
            return true;
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null || (room = roomContextLIZLLL.getRoom()) == null || (value = room.getValue()) == null || !value.isVsLive() || (roomAuthStatus = value.getRoomAuthStatus()) == null || roomAuthStatus.videoAmplificationType != 1) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJFF() {
        boolean z;
        InterfaceC903120ZOh interfaceC903120ZOhMultiRenderController;
        InterfaceC1162304Zu interfaceC1162304Zu;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) roomContextLIZLLL.c8.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[283])) != null && ((Boolean) interfaceC1162304Zu.getValue()).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ALogger.d("SandwichBorderInfo", "LandscapePicTypeSettingManager isSandwich false isRestoreSandwich true");
            return false;
        }
        C183O c183oLJFF = C1HOV.LIZ.LJFF(GameStickerScene.ENTER);
        if (c183oLJFF != null && c183oLJFF.al1() != null) {
            ALogger.d("SandwichBorderInfo", "in game sticker layout return false");
            return false;
        }
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient != null && (interfaceC903120ZOhMultiRenderController = currentClient.multiRenderController()) != null && interfaceC903120ZOhMultiRenderController.isEnable()) {
            return false;
        }
        if (LIZ == 0 && LJFF != null) {
            ALogger.d("SandwichBorderInfo", "LandscapePicTypeSettingManager isSandwich true");
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LandscapePicTypeSettingManager isSandwich false cur pic ");
        sb.append(LIZ);
        sb.append(" info:");
        sb.append(LJFF);
        ALogger.d("SandwichBorderInfo", StringBuilderCache.release(sb));
        return false;
    }

    @JvmStatic
    public static final void LJI(C2485309ho c2485309ho) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LandscapePicTypeSettingManager setSandwichInfo:");
        sb.append(c2485309ho);
        ALogger.d("SandwichBorderInfo", StringBuilderCache.release(sb));
        LJFF = c2485309ho;
    }

    public static String LIZIZ(Integer num) {
        int iIntValue;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = LIZ;
        }
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    if (iIntValue != 3) {
                        return "";
                    }
                    return "cut";
                }
                return "big";
            }
            return "draw";
        }
        return "auto";
    }
}
