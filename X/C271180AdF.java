package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.setting.SwitchItemType;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AdF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C271180AdF {
    public static int LIZ;

    public static void LJIILIIL(Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        map.put("live_type", C270760AcZ.LIZLLL());
    }

    public static void LIZ(String clickType) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJIIIZ(linkedHashMap);
        LJIIL(linkedHashMap);
        LJIIJJI(linkedHashMap);
        LJIIJ(linkedHashMap);
        linkedHashMap.put("click_type", clickType);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_ksong_popup_click", linkedHashMap, IRoom.class);
    }

    public static void LJIIIIZZ(String requestPage) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJIIIZ(linkedHashMap);
        LJIILL(linkedHashMap);
        linkedHashMap.put("request_page", requestPage);
        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_pre_apply", linkedHashMap, IRoom.class);
    }

    public static void LJIIJ(Map map) {
        InterfaceC649050PRc value;
        String enterFrom;
        Intrinsics.checkNotNullParameter(map, "<this>");
        KtvContext.L1.getClass();
        InterfaceC1162704Zy<InterfaceC649050PRc> interfaceC1162704ZyTl1 = C0PWP.LJI().tl1();
        if (interfaceC1162704ZyTl1 != null && (value = interfaceC1162704ZyTl1.getValue()) != null && (enterFrom = value.getEnterFrom()) != null && enterFrom.length() > 0) {
            map.put("enter_from", enterFrom);
        }
    }

    public static void LJIIJJI(Map map) {
        InterfaceC649050PRc value;
        String strLIZ;
        Intrinsics.checkNotNullParameter(map, "<this>");
        KtvContext.L1.getClass();
        InterfaceC1162704Zy<InterfaceC649050PRc> interfaceC1162704ZyTl1 = C0PWP.LJI().tl1();
        if (interfaceC1162704ZyTl1 != null && (value = interfaceC1162704ZyTl1.getValue()) != null && (strLIZ = value.LIZ()) != null && strLIZ.length() > 0) {
            map.put("element_open_method", strLIZ);
        }
    }

    public static void LJIIL(Map map) {
        InterfaceC649050PRc value;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(map, "<this>");
        KtvContext.L1.getClass();
        InterfaceC1162704Zy<InterfaceC649050PRc> interfaceC1162704ZyTl1 = C0PWP.LJI().tl1();
        if (interfaceC1162704ZyTl1 != null && (value = interfaceC1162704ZyTl1.getValue()) != null && (strLIZIZ = value.LIZIZ()) != null && strLIZIZ.length() > 0) {
            map.put("ksong_element_source", strLIZIZ);
        }
    }

    public static void LJIILJJIL(Map map) {
        InterfaceC1162704Zy<Boolean> interfaceC1162704ZyJl1;
        Boolean value;
        String str;
        Intrinsics.checkNotNullParameter(map, "<this>");
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162704ZyJl1 = c650330PWaLIZ.jl1()) != null && (value = interfaceC1162704ZyJl1.getValue()) != null) {
            if (value.booleanValue()) {
                str = "on";
            } else {
                str = "off";
            }
            map.put("order_status", str);
        }
    }

    public static void LJIILL(Map map) {
        String str;
        Intrinsics.checkNotNullParameter(map, "<this>");
        if (C270760AcZ.LJIIIIZZ()) {
            str = "anchor";
        } else if (C0C7H.LJIIJ().LJIIL()) {
            str = "guest";
        } else {
            str = "user";
        }
        map.put("user_type", str);
    }

    public static void LJIIIZ(Map map) {
        String string;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        String ownerUserIdString;
        InterfaceC1162204Zt<IRoom> room2;
        IRoom value2;
        Intrinsics.checkNotNullParameter(map, "<this>");
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        String str = "";
        if (interfaceC1591810rPsLJIIJ == null || (room2 = interfaceC1591810rPsLJIIJ.getRoom()) == null || (value2 = room2.getValue()) == null || (string = Long.valueOf(value2.getRoomId()).toString()) == null) {
            string = "";
        }
        map.put("room_id", string);
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ2 = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ2 != null && (room = interfaceC1591810rPsLJIIJ2.getRoom()) != null && (value = room.getValue()) != null && (ownerUserIdString = value.getOwnerUserIdString()) != null) {
            str = ownerUserIdString;
        }
        map.put("anchor_id", str);
        LJIILIIL(map);
    }

    public static void LIZIZ(String actionType, SwitchItemType buttonType) {
        String str;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJIIIZ(linkedHashMap);
        LJIIL(linkedHashMap);
        LJIIJJI(linkedHashMap);
        LJIIJ(linkedHashMap);
        if (buttonType == SwitchItemType.AUDIENCE_SING) {
            str = "order";
        } else if (buttonType == SwitchItemType.MULTI_CHORUS) {
            str = "chorus";
        } else if (buttonType == SwitchItemType.KTV_CHALLENGE) {
            str = "sing_challenge";
        } else if (buttonType == SwitchItemType.HIDE_LYRICS_FOR_SUBTITLE) {
            str = "hide";
        } else {
            str = "";
        }
        linkedHashMap.put("button_type", str);
        linkedHashMap.put("action_result", actionType);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_ksong_allow_button_click", linkedHashMap, IRoom.class);
    }

    public static void LJ(String iconType, boolean z) {
        Object obj;
        Object obj2;
        Object obj3;
        C0PVZ curState;
        Object obj4;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value2;
        Intrinsics.checkNotNullParameter(iconType, "iconType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJIIIZ(linkedHashMap);
        LJIILL(linkedHashMap);
        LJIILJJIL(linkedHashMap);
        LJIIL(linkedHashMap);
        linkedHashMap.put("lrc_action", "open");
        KtvContext.L1.getClass();
        boolean zFl1 = C0PWP.LJI().Fl1();
        String str = ProfileManager.VERSION;
        if (zFl1) {
            C650330PWa.n.getClass();
            C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
            if (c650330PWaLIZ == null || (interfaceC1162704ZyEl1 = c650330PWaLIZ.el1()) == null || (value = interfaceC1162704ZyEl1.getValue()) == null || (mutableLiveData = value.n) == null || (value2 = mutableLiveData.getValue()) == null || !value2.booleanValue()) {
                obj4 = "0";
            } else {
                obj4 = ProfileManager.VERSION;
            }
            linkedHashMap.put("is_score", obj4);
        } else {
            if (!Intrinsics.areEqual(iconType, "score")) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            linkedHashMap.put("is_score", obj);
        }
        linkedHashMap.put("icon_type", iconType);
        if (!z) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_notification", obj2);
        linkedHashMap.put("is_get_order_info", String.valueOf(LIZ));
        if (!C0PWP.LJII()) {
            obj3 = "0";
        } else {
            obj3 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_resource_info", obj3);
        InterfaceC649360PSh value3 = C0PWP.LJI().ol1().getValue();
        if (value3 != null && (curState = value3.getCurState()) != null) {
            if (!(curState instanceof C0PW9)) {
                str = "0";
            }
            linkedHashMap.put("is_sing", str);
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_ksong_icon_show", linkedHashMap, IRoom.class);
    }

    public static void LJI(String str, String str2, String str3) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJIIIZ(linkedHashMap);
        LJIIL(linkedHashMap);
        KtvLoggerHelper.LJJLIIIJLLLLLLLZ(linkedHashMap);
        KtvLoggerHelper.LJJLIIIJJI(linkedHashMap);
        linkedHashMap.put("play_mode", "music");
        if (str != null) {
            linkedHashMap.put("function_type", str);
        }
        if (str2 != null) {
            linkedHashMap.put("function_type2", str2);
        }
        if (str3 != null) {
            linkedHashMap.put("source", str3);
        }
        C269520AaZ.LIZ(linkedHashMap);
        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
        TalkRoomLogUtils.LLIFFJFJJ(linkedHashMap);
        C308540BwP.LIZIZ(linkedHashMap, false);
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_playmode_room_watch", linkedHashMap, IRoom.class, C274780Aj3.class);
    }

    public static void LJFF(String str, String orderStatus, String str2, String str3) {
        Intrinsics.checkNotNullParameter(orderStatus, "orderStatus");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJIIIZ(linkedHashMap);
        LJIIL(linkedHashMap);
        KtvLoggerHelper.LJJLIIIJLLLLLLLZ(linkedHashMap);
        KtvLoggerHelper.LJJLIIIJJI(linkedHashMap);
        linkedHashMap.put("play_mode", "music");
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("source", str);
        linkedHashMap.put("order_status", orderStatus);
        C271170AdE.LIZ(linkedHashMap);
        if (str2 != null) {
            linkedHashMap.put("function_type", str2);
        }
        if (str3 != null) {
            linkedHashMap.put("function_type2", str3);
        }
        C269520AaZ.LIZ(linkedHashMap);
        C308540BwP.LIZIZ(linkedHashMap, false);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_playmode_open_success", linkedHashMap, IRoom.class);
    }

    public static void LJII(int i, long j, String str, String str2, String str3) {
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            str2 = null;
        }
        if ((i & 32) != 0) {
            str3 = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJIIIZ(linkedHashMap);
        LJIIL(linkedHashMap);
        KtvLoggerHelper.LJJLIIIJLLLLLLLZ(linkedHashMap);
        KtvLoggerHelper.LJJLIIIJJI(linkedHashMap);
        linkedHashMap.put("play_mode", "music");
        if (str != null) {
            linkedHashMap.put("function_type", str);
        }
        if (str2 != null) {
            linkedHashMap.put("function_type2", str2);
        }
        linkedHashMap.put("duration", String.valueOf(j));
        if (str3 != null) {
            linkedHashMap.put("source", str3);
        }
        C269520AaZ.LIZ(linkedHashMap);
        C308540BwP.LIZIZ(linkedHashMap, false);
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_playmode_room_watch_duration", linkedHashMap, IRoom.class, C274780Aj3.class);
    }

    public static void LIZLLL(String iconType, boolean z, Long l, Integer num, int i) {
        Object obj;
        Object obj2;
        if ((i & 8) != 0) {
            l = null;
        }
        if ((i & 16) != 0) {
            num = null;
        }
        Intrinsics.checkNotNullParameter(iconType, "iconType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJIIIZ(linkedHashMap);
        LJIILL(linkedHashMap);
        LJIILJJIL(linkedHashMap);
        LJIIL(linkedHashMap);
        linkedHashMap.put("lrc_action", "open");
        String str = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_score", obj);
        linkedHashMap.put("icon_type", iconType);
        if (num != null) {
            linkedHashMap.put("song_cnt", String.valueOf(num.intValue()));
        }
        if (l != null) {
            linkedHashMap.put("order_cnt", String.valueOf(l.longValue()));
        }
        KtvContext.L1.getClass();
        InterfaceC649360PSh value = C0PWP.LJI().ol1().getValue();
        if (value != null && value.getCurState() != null) {
            if (!C0PWP.LJI().Fl1()) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            linkedHashMap.put("is_sing", obj2);
        }
        if (!C0PWP.LJII()) {
            str = "0";
        }
        linkedHashMap.put("is_resource_info", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_ksong_icon_click", linkedHashMap, IRoom.class);
    }

    public static void LIZJ(long j, String str, String orderStatus, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(orderStatus, "orderStatus");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJIIIZ(linkedHashMap);
        LJIIL(linkedHashMap);
        KtvLoggerHelper.LJJLIIIJLLLLLLLZ(linkedHashMap);
        KtvLoggerHelper.LJJLIIIJJI(linkedHashMap);
        linkedHashMap.put("play_mode", "music");
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("over_type", str);
        linkedHashMap.put("order_status", orderStatus);
        C271170AdE.LIZ(linkedHashMap);
        if (str2 != null) {
            linkedHashMap.put("function_type", str2);
        }
        if (str3 != null) {
            linkedHashMap.put("function_type2", str3);
        }
        if (str4 != null) {
            linkedHashMap.put("ksong_element_source", str4);
        }
        linkedHashMap.put("duration", String.valueOf(j));
        C269520AaZ.LIZ(linkedHashMap);
        C308540BwP.LIZIZ(linkedHashMap, false);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_playmode_over", linkedHashMap, IRoom.class);
    }
}
