package X;

import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ntu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1456670ntu {
    public static void LIZJ(String roomId, String anchorId, String userId, String gameId, String gameName, String gameCategory, String str, boolean z) {
        String str2;
        Map<String, String> mapLIZLLL;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        Intrinsics.checkNotNullParameter(gameCategory, "gameCategory");
        if (Intrinsics.areEqual(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentSwitchSceneSource(), "accepted_tool_invited")) {
            str2 = "invited";
        } else {
            str2 = "self_start";
        }
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Boolean boolValueOf = Boolean.valueOf(z);
        InterfaceC21058917Mi revLinkControlService = ((ILinkService) C1486650ogG.LIZJ(ILinkService.class)).getRevLinkControlService();
        if (revLinkControlService != null) {
            mapLIZLLL = revLinkControlService.LIZLLL();
        } else {
            mapLIZLLL = null;
        }
        iLiveLoggerLIZLLL.sendLog("livesdk_game_half_screen_show", LIZ(anchorId, userId, gameId, gameName, gameCategory, roomId, boolValueOf, str, str2, mapLIZLLL), C274780Aj3.class, Room.class);
    }

    public static Map LIZ(String str, String str2, String str3, String str4, String str5, String str6, Boolean bool, String str7, String str8, Map map) {
        String str9;
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("anchor_id", str), TuplesKt.to("user_id", str2), TuplesKt.to("game_id", str3), TuplesKt.to("game_name", str4), TuplesKt.to("game_category", str5));
        if (str6 != null) {
            mapMutableMapOf.put("room_id", str6);
        }
        if (bool != null) {
            if (bool.booleanValue()) {
                str9 = "anchor";
            } else {
                str9 = "audience";
            }
            mapMutableMapOf.put("user_type", str9);
        }
        if (str7 != null) {
            mapMutableMapOf.put("game_app_id", str7);
        }
        if (str8 != null) {
            mapMutableMapOf.put("game_anchor_type", str8);
        }
        if (map != null) {
            mapMutableMapOf.putAll(map);
        }
        return mapMutableMapOf;
    }
}
