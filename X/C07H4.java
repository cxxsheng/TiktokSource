package X;

import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager;
import com.bytedance.android.livesdk.chatroom.resolution.tips.TipsScene;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.07H4, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07H4 {
    public static TipsScene LIZ(DataCenter dataCenter, boolean z, boolean z2) {
        C06YA c06yaLJI;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        Room room = null;
        if (dataCenter != null) {
            room = (Room) dataCenter.get("data_room", (String) null);
        }
        if (roomContextLIZLLL != null && room != null) {
            if (room.isMergeVSRoom() && !roomContextLIZLLL.LLJJIJIIJIL()) {
                return TipsScene.VS;
            }
            if (!room.isVrRoom() && !room.isMediaRoom()) {
                if (C06FR.LIZ(room) && !PadConfigUtils.LIZJ()) {
                    AudienceVideoResolutionManager.LIZ.getClass();
                    if (!AudienceVideoResolutionManager.LJIILIIL()) {
                        MatchRoomLandScapeAnimUtil.LIZ.getClass();
                        if (MatchRoomLandScapeAnimUtil.LIZLLL == 0 && (c06yaLJI = C06HF.LJI(dataCenter)) != null && !c06yaLJI.al1()) {
                            if (z) {
                                ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                                Map<String, String> mapEmptyMap = MapsKt__MapsKt.emptyMap();
                                C274780Aj3 c274780Aj3 = new C274780Aj3();
                                c274780Aj3.LIZIZ = "live_detail";
                                c274780Aj3.LIZ = "live";
                                c274780Aj3.LJFF = "other";
                                iLiveLoggerLIZLLL.sendLog("livesdk_landscape_game_frozen", mapEmptyMap, Room.class, c274780Aj3);
                                if (z2) {
                                    return TipsScene.GAME;
                                }
                            } else {
                                return TipsScene.GAME;
                            }
                        }
                    }
                }
                return TipsScene.NONE;
            }
            return TipsScene.NONE;
        }
        return TipsScene.NONE;
    }
}
