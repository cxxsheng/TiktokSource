package X;

import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.announce.AnnouncementTimeHelper;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.189F, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C189F {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJI(String eventName, Map map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(map, "map");
        LJIIJ(eventName, map);
    }

    public static void LIZ(Map map, C212785188u labelInfo) {
        String str;
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(labelInfo, "labelInfo");
        int i = labelInfo.LJ;
        if (i == 2) {
            str = "disable";
        } else if (i == 1) {
            str = "warning";
        } else {
            str = LiveAudienceAvatarConfig.DEFAULT;
        }
        map.put("status", str);
    }

    public static void LIZIZ(Map map, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(map, "<this>");
        if (z) {
            str = "first_create";
        } else {
            str = "second_edit";
        }
        map.put("edit_status", str);
    }

    public static void LIZJ(int i, Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        map.put("enter_from_merge", C189H.LIZ(Integer.valueOf(i)));
    }

    public static void LIZLLL(int i, Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        map.put("enter_from", C189H.LIZ(Integer.valueOf(i)));
    }

    public static void LJ(Map map, C182W dateInfo) {
        String str;
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(dateInfo, "dateInfo");
        if (!AnnouncementTimeHelper.LIZ.getScheduledWeekdays(dateInfo, false).isEmpty()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_cycle", str);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(int r3, java.util.Map r4) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            com.bytedance.android.livesdkapi.announcement.OpenAnnounceBaseConfig$Companion r2 = com.bytedance.android.livesdkapi.announcement.OpenAnnounceBaseConfig.LIZLLL
            int r1 = r2.getLiveStartPage()
            if (r3 == 0) goto L17
            int r0 = r3.intValue()
            if (r0 == r1) goto L23
        L17:
            int r1 = r2.getLiveMore()
            if (r3 == 0) goto L2b
            int r0 = r3.intValue()
            if (r0 != r1) goto L2b
        L23:
            java.lang.String r1 = "more_function"
        L25:
            java.lang.String r0 = "panel_from"
            r4.put(r0, r1)
            return
        L2b:
            java.lang.String r1 = X.C189H.LIZ(r3)
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C189F.LJFF(int, java.util.Map):void");
    }

    public static void LJIIJ(String str, Map map) {
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNull(currentUserIdStr);
        map.put("anchor_id", currentUserIdStr);
        C2359291HGy.LIZLLL().sendLog(str, map, Room.class, C274780Aj3.class);
    }

    public static void LJIIIZ(int i, Map logMap, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        logMap.put("panel_type", "red_envelope_operate");
        if (z) {
            str = "red_envelope";
        } else {
            str = "cancel_red_envelope";
        }
        logMap.put("show_type", str);
        LIZJ(i, logMap);
        LJIIJ("livesdk_live_announce_setting_panel_click", logMap);
    }

    public static void LJIIIIZZ(int i, String toStatus, Map map) {
        String str;
        InterfaceC1162204Zt<Room> room;
        Room value;
        Intrinsics.checkNotNullParameter(toStatus, "toStatus");
        if (C189G.LJ(Integer.valueOf(i))) {
            str = "live_take_page";
        } else if (C189G.LIZJ(Integer.valueOf(i))) {
            str = "fans_group";
        } else if (C189G.LIZLLL(Integer.valueOf(i))) {
            str = "live_take_detail";
        } else {
            str = "";
        }
        Long lValueOf = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            lValueOf = Long.valueOf(value.getRoomId());
        }
        String strValueOf = String.valueOf(lValueOf);
        HashMap map2 = new HashMap();
        map2.put("room_id", strValueOf);
        map2.put("to_status", toStatus);
        map2.put("event_page", str);
        map2.putAll(map);
        LJIIJ("livesdk_live_announce_preview_card_click", map2);
    }

    public static void LJII(int i, String id, String buttonType, boolean z, Boolean bool) {
        Object obj;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        HashMap map = new HashMap();
        map.put("button_type", buttonType);
        map.put("link_status", "not_link");
        String str = "0";
        if (bool != null) {
            if (!bool.booleanValue()) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map.put("red_envelope_status", obj);
        }
        LIZJ(i, map);
        map.put("appointment_id", id);
        if (!z) {
            str = ProfileManager.VERSION;
        }
        map.put("is_cycle", str);
        LJIIJ("livesdk_live_announce_list_click", map);
    }
}
