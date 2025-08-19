package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0oiH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1487900oiH {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZLLL() {
        Map<String, String> map;
        String str;
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        if (filter == null || (map = filter.getMap()) == null || map.get("enter_from_merge") == null || (str = filter.getMap().get("enter_from_merge")) == null) {
            return "live_detail";
        }
        return str;
    }

    public static void LIZIZ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        HashMap map = new HashMap();
        map.put("anchor_id", currentUserIdStr);
        map.put("enter_from", enterFrom);
        C2359291HGy.LIZLLL().sendLog("calendar_dialog_click", map, new Object[0]);
    }

    public static void LJIILIIL(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Intrinsics.checkNotNull(currentUserIdStr);
        linkedHashMap.put("anchor_id", currentUserIdStr);
        linkedHashMap.put("enter_from_merge", enterFrom);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_announce_entrance_click", linkedHashMap, new Object[0]);
    }

    public static void LJFF(String status) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        Intrinsics.checkNotNullParameter(status, "status");
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        Long lValueOf = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            lValueOf = Long.valueOf(value.getRoomId());
        }
        String strValueOf = String.valueOf(lValueOf);
        HashMap map = new HashMap();
        map.put("anchor_id", currentUserIdStr);
        map.put("room_id", strValueOf);
        map.put("status", status);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_announce_preview_card_show", map, new Object[0]);
    }

    public static void LJIIIZ(C264100AGn c264100AGn) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        String ownerUserIdString = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            ownerUserIdString = value.getOwnerUserIdString();
        }
        HashMap mapLJ = LJ(c264100AGn, false, false);
        try {
            mapLJ.put("__need_pass_other_fields__", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("int64_features", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("event_author_id", UserIdCompat.Companion.toUserIdCompatibleType(ownerUserIdString))))));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ann3.ann80", "lann2hig1widsub1su", "java/lang/Exception", ProfileManager.VERSION);
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_live_announce_card_click_success", mapLJ, new Object[0]);
    }

    public static void LJIIJJI(boolean z) {
        StringBuffer stringBuffer = new StringBuffer("live_room_show_preview_sticker");
        if (z) {
            stringBuffer.append("_on");
        } else {
            stringBuffer.append("_off");
        }
        stringBuffer.append("|personal_cover_preview_set_order_default");
        C2359291HGy.LIZLLL().sendLog("livesdk_live_more_show_set_panel_exit", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from_merge", LIZLLL()), TuplesKt.to("enter_method", "live_room"), TuplesKt.to("module_status", stringBuffer.toString())), new Object[0]);
    }

    public static void LJIIL(String toStatus) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        Intrinsics.checkNotNullParameter(toStatus, "toStatus");
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        Long lValueOf = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            lValueOf = Long.valueOf(value.getRoomId());
        }
        String strValueOf = String.valueOf(lValueOf);
        HashMap map = new HashMap();
        map.put("anchor_id", currentUserIdStr);
        map.put("room_id", strValueOf);
        map.put("to_status", toStatus);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_announce_preview_card_click", map, new Object[0]);
    }

    public static void LIZ(int i, Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        map.put("enter_from_merge", C189H.LIZ(Integer.valueOf(i)));
    }

    public static void LIZJ(String requestPage, String liveType) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        HashMap map = new HashMap();
        map.put("request_page", requestPage);
        if (liveType.length() > 0) {
            map.put("live_type", liveType);
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_live_announce_editor_show", map, new Object[0]);
    }

    public static void LJI(String eventName, Map map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(map, "map");
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNull(currentUserIdStr);
        map.put("author_id", currentUserIdStr);
        C2359291HGy.LIZLLL().sendLog(eventName, map, Room.class, C274780Aj3.class);
    }

    public static void LJIILL(String requestPage, String liveType) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        HashMap map = new HashMap();
        map.put("request_page", requestPage);
        if (liveType.length() > 0) {
            map.put("live_type", liveType);
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_live_announce_editor_change", map, new Object[0]);
    }

    public static void LJII(C264100AGn c264100AGn, boolean z) {
        Long lValueOf;
        Boolean boolValueOf;
        String str;
        String str2;
        List<Integer> list;
        InterfaceC1162204Zt<Room> room;
        Room value;
        User owner;
        InterfaceC1162204Zt<Room> room2;
        Room value2;
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        C04YG c04yg = RoomContext.R9;
        Long lValueOf2 = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (room2 = roomContextLIZLLL.getRoom()) != null && (value2 = room2.getValue()) != null) {
            lValueOf = Long.valueOf(value2.getRoomId());
        } else {
            lValueOf = null;
        }
        String strValueOf = String.valueOf(lValueOf);
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (room = roomContextLIZLLL2.getRoom()) != null && (value = room.getValue()) != null && (owner = value.getOwner()) != null) {
            boolValueOf = Boolean.valueOf(owner.isFollowing());
        } else {
            boolValueOf = null;
        }
        String strValueOf2 = String.valueOf(boolValueOf);
        HashMap map = new HashMap();
        map.put("anchor_id", currentUserIdStr);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_anchor", str);
        map.put("room_id", strValueOf);
        map.put("is_fans", strValueOf2);
        if (c264100AGn != null) {
            lValueOf2 = Long.valueOf(c264100AGn.LJI);
        }
        map.put("appointment_id", String.valueOf(lValueOf2));
        map.put("enter_from_merge", LIZLLL());
        if (c264100AGn != null && (list = c264100AGn.LJIIIZ) != null && (!list.isEmpty())) {
            str2 = "multiple";
        } else {
            str2 = "single";
        }
        map.put("announce_type", str2);
        map.put("enter_method", "live_room");
        C2359291HGy.LIZLLL().sendLog("livesdk_live_announce_card_canel", map, new Object[0]);
    }

    public static void LJIIJ(C264100AGn c264100AGn, boolean z, boolean z2) {
        String str;
        HashMap mapLJ = LJ(c264100AGn, false, z);
        if (z2) {
            str = "booking";
        } else {
            str = "not_booking";
        }
        mapLJ.put("booking_status", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_announce_card_click", mapLJ, new Object[0]);
    }

    public static HashMap LJ(C264100AGn c264100AGn, boolean z, boolean z2) {
        String ownerUserIdString;
        String str;
        Object obj;
        Object obj2;
        String str2;
        String string;
        Pair<Integer, String> livePushOpenType;
        String second;
        List<Integer> list;
        InterfaceC1162204Zt<Room> room;
        Room value;
        InterfaceC1162204Zt<Room> room2;
        Room value2;
        C04YG c04yg = RoomContext.R9;
        Long lValueOf = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (room2 = roomContextLIZLLL.getRoom()) != null && (value2 = room2.getValue()) != null) {
            ownerUserIdString = value2.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (room = roomContextLIZLLL2.getRoom()) != null && (value = room.getValue()) != null) {
            lValueOf = Long.valueOf(value.getRoomId());
        }
        String strValueOf = String.valueOf(lValueOf);
        if (c264100AGn != null && (list = c264100AGn.LJIIIZ) != null && (!list.isEmpty())) {
            str = "multiple";
        } else {
            str = "single";
        }
        String str3 = ProfileManager.VERSION;
        if (!z2) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        HashMap map = new HashMap();
        if (c264100AGn == null || !Intrinsics.areEqual(c264100AGn.LJIILIIL, Boolean.TRUE)) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        map.put("is_red_envelope_live_preview", obj2);
        if (!z) {
            str3 = "0";
        }
        map.put("is_anchor", str3);
        String strLIZLLL = "live_take_detail";
        if (z) {
            str2 = "live_take_detail";
        } else {
            str2 = "live_detail";
        }
        map.put("event_page", str2);
        if (!z) {
            strLIZLLL = LIZLLL();
        }
        map.put("enter_from_merge", strLIZLLL);
        String str4 = "";
        if (ownerUserIdString == null) {
            ownerUserIdString = "";
        }
        map.put("anchor_id", ownerUserIdString);
        map.put("is_able_click", obj);
        map.put("room_id", strValueOf);
        map.put("enter_method", "live_room");
        if (c264100AGn == null || (string = Long.valueOf(c264100AGn.LJI).toString()) == null) {
            string = "";
        }
        map.put("appointment_id", string);
        map.put("announce_type", str);
        IMiddlewareHostBusiness iMiddlewareHostBusiness = (IMiddlewareHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iMiddlewareHostBusiness != null && (livePushOpenType = iMiddlewareHostBusiness.getLivePushOpenType()) != null && (second = livePushOpenType.getSecond()) != null) {
            str4 = second;
        }
        map.put("push_open_type", str4);
        return map;
    }

    public static void LJIIIIZZ(boolean z, C264100AGn c264100AGn, boolean z2, boolean z3) {
        String str;
        HashMap mapLJ = LJ(c264100AGn, z, z2);
        if (z3) {
            str = "booking";
        } else {
            str = "not_booking";
        }
        mapLJ.put("booking_status", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_announce_card_show", mapLJ, new Object[0]);
    }

    public static void LJIILJJIL(boolean z, boolean z2, int i, Integer num, String enterFrom, String str) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("announce_success", String.valueOf(z ? 1 : 0)));
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNull(currentUserIdStr);
        mapMutableMapOf.put("anchor_id", currentUserIdStr);
        mapMutableMapOf.put("enter_from_merge", enterFrom);
        if (str == null) {
            str = "";
        }
        mapMutableMapOf.put("notice_text", str);
        if (z) {
            mapMutableMapOf.put("fan_status", String.valueOf(z2 ? 1 : 0));
            mapMutableMapOf.put("fan_count", String.valueOf(i));
        } else if (num != null) {
            mapMutableMapOf.put("fail_reason", String.valueOf(num.intValue()));
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_livenoticesave_click", mapMutableMapOf, new Object[0]);
    }
}
