package X;

import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.plantform.model.IMessageBoardInfo;
import com.bytedance.android.live.liveinteract.plantform.model.MessageBoardInfo;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.circleinfo.CircleInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BzG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C310310BzG {
    public static long LIZ;
    public static final /* synthetic */ int LIZIZ = 0;

    public static String LJ() {
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience()) {
            return "new_audience";
        }
        return "audience";
    }

    public static void LIZIZ(HashMap map) {
        long jLJJJJLL;
        InterfaceC316780CNd multiDataHolderExternal = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getMultiDataHolderExternal();
        if (multiDataHolderExternal.LJJJJLL() == 0) {
            jLJJJJLL = LIZ;
        } else {
            jLJJJJLL = multiDataHolderExternal.LJJJJLL();
        }
        map.put("pk_id", String.valueOf(jLJJJJLL));
        map.put("is_in_pk", ProfileManager.VERSION);
    }

    public static void LIZJ(String requestPage) {
        String str;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        HashMap map = new HashMap();
        map.put("function_type", LJ());
        map.put("request_page", requestPage);
        if (C0C7H.LJIIJ().LJI == 1) {
            str = UGCMonitor.TYPE_VIDEO;
        } else {
            str = "audio";
        }
        map.put("guest_connection_type", str);
        LIZIZ(map);
        C2359291HGy.LIZLLL().sendLog("livesdk_guest_connection_break_click", map, Room.class, C274780Aj3.class);
    }

    public static void LJIIIIZZ(String refuseType, MessageBoardInfo messageBoardInfo) {
        Intrinsics.checkNotNullParameter(refuseType, "refuseType");
        HashMap map = new HashMap();
        map.put("function_type", LJ());
        map.put("refuse_type", refuseType);
        if (messageBoardInfo != null) {
            map.put("request_page", "gift_message_panel");
            map.put("message_text", messageBoardInfo.getMsgBoardContent());
        }
        LIZIZ(map);
        C2359291HGy.LIZLLL().sendLog("livesdk_guest_refuse_chat_invited", map, Room.class, C274780Aj3.class);
    }

    public static void LJFF(long j, CircleInfo circleInfo) {
        RoomContext roomContextLIZLLL;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1162304Zu interfaceC1162304Zu2;
        String str;
        HashMap map = new HashMap();
        map.put("live_type", "video_live");
        map.put("function_type", LJ());
        map.put("function_type2", LJ());
        map.put("duration", String.valueOf((System.currentTimeMillis() - j) / 1000));
        if (circleInfo != null && (str = circleInfo.circleName) != null) {
            map.put("circle_name", str);
        }
        String str2 = "off";
        map.put("seat_fit_status", "off");
        map.put("is_pre_link", "0");
        LIZIZ(map);
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if ((roomContextLIZLLL2 != null && (interfaceC1162304Zu2 = (InterfaceC1162304Zu) roomContextLIZLLL2.B4.LIZ(roomContextLIZLLL2, MiddlewareRoomContext.z8[96])) != null && ((Boolean) interfaceC1162304Zu2.getValue()).booleanValue()) || ((roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3)) != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) roomContextLIZLLL.D4.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[98])) != null && ((Boolean) interfaceC1162304Zu.getValue()).booleanValue())) {
            str2 = "on";
        }
        map.put("earphone_status", str2);
        C2359291HGy.LIZLLL().sendLog("livesdk_voice_room_watch_duration", map, Room.class, C274780Aj3.class, C1465640o8N.class);
    }

    public static void LIZ(HashMap map, C310340BzJ c310340BzJ) {
        String string;
        String str;
        IMessageBoardInfo iMessageBoardInfo;
        LinkPkUserInfoCenter linkUserCenter;
        map.put("live_type", "video_live");
        InterfaceC316610CMm.t2.getClass();
        InterfaceC316610CMm interfaceC316610CMmLIZ = C316600CMl.LIZ();
        String str2 = "0";
        if (interfaceC316610CMmLIZ == null || (linkUserCenter = interfaceC316610CMmLIZ.getLinkUserCenter()) == null || (string = Integer.valueOf(C0AZ9.LIZ(linkUserCenter)).toString()) == null) {
            string = "0";
        }
        map.put("link_cnt", string);
        map.put("function_type", LJ());
        map.put("function_type2", LJ());
        if (Intrinsics.areEqual(c310340BzJ.LIZIZ, "invite") || Intrinsics.areEqual(c310340BzJ.LIZIZ, "gift_message_invite")) {
            c310340BzJ.LIZLLL = 100;
        }
        Map<String, String> map2 = c310340BzJ.LJIIIZ;
        if (map2 != null) {
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
        int i = c310340BzJ.LIZLLL;
        if (i == 101) {
            map.put("request_page", "seat");
        } else if (i == 102) {
            map.put("request_page", "bottom");
        } else if (i == 103) {
            map.put("request_page", "popup");
        } else if (i == 107) {
            map.put("request_page", "link_user_invite");
        } else if (i == 113) {
            map.put("request_page", "card");
        } else {
            map.put("request_page", "");
        }
        if (!c310340BzJ.LIZ) {
            str2 = ProfileManager.VERSION;
        }
        map.put("is_approve_needed", str2);
        InterfaceC316610CMm.t2.getClass();
        InterfaceC316610CMm interfaceC316610CMmLIZ2 = C316600CMl.LIZ();
        if (interfaceC316610CMmLIZ2 != null && interfaceC316610CMmLIZ2.isEngineOn()) {
            map.put("connect_type", c310340BzJ.LIZIZ);
            if (Intrinsics.areEqual(c310340BzJ.LIZIZ, "invite") || Intrinsics.areEqual(c310340BzJ.LIZIZ, "gift_message_invite")) {
                map.put("from_user_id", c310340BzJ.LIZJ);
                if (Intrinsics.areEqual(c310340BzJ.LIZJ, c310340BzJ.LJFF)) {
                    map.put("from_user_type", "anchor");
                } else {
                    map.put("from_user_type", "admin");
                }
            }
            if (Intrinsics.areEqual(c310340BzJ.LIZIZ, "gift_message_invite") && (iMessageBoardInfo = c310340BzJ.LJIIJ) != null) {
                map.put("message_text", iMessageBoardInfo.getMsgBoardContent());
            }
        }
        if (C0C7H.LJIIJ().LJI == 1) {
            str = UGCMonitor.TYPE_VIDEO;
        } else {
            str = "voice";
        }
        map.put("guest_connection_type", str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZLLL(long j, String userType, String str) {
        Intrinsics.checkNotNullParameter(userType, "userType");
        HashMap map = new HashMap();
        map.put("function_type", LJ());
        map.put("user_type", userType);
        String str2 = "0";
        if (str == null) {
            str = "0";
        }
        map.put("user_id", str);
        if (j > 0) {
            map.put("tag_type", String.valueOf(j));
        }
        map.put("channel_id", String.valueOf(C294070BXu.LIZ().getChannelId()));
        LIZIZ(map);
        Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num != null && num.intValue() == 2) {
            str2 = ProfileManager.VERSION;
        }
        map.put("is_user_guest", str2);
        C2359291HGy.LIZLLL().sendLog("livesdk_seat_head_click", map, Room.class, C274780Aj3.class);
    }

    public static void LJII(Room room, C310340BzJ logParams, boolean z) {
        boolean z2;
        Object obj;
        String str;
        String string;
        LinkPkUserInfoCenter linkUserCenter;
        LinkPkUserInfoCenter linkUserCenter2;
        String string2;
        CircleInfo circleInfo;
        String str2;
        C274770Aj2 c274770Aj2;
        String str3;
        Intrinsics.checkNotNullParameter(logParams, "logParams");
        HashMap map = new HashMap();
        LIZ(map, logParams);
        if (C0C7H.LJIIJ().LJI == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        String str4 = ProfileManager.VERSION;
        String str5 = "0";
        if (!z2) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_camera_open", obj);
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        if (filter == null || !(filter instanceof C274770Aj2) || (str3 = (c274770Aj2 = (C274770Aj2) filter).LIZIZ) == null || str3.length() == 0 || (str = c274770Aj2.LIZIZ) == null) {
            str = "";
        }
        map.put("previous_page", str);
        map.put("is_rechargeble", "0");
        map.put("is_full", ProfileManager.VERSION);
        if (room != null && (circleInfo = room.circleInfo) != null && (str2 = circleInfo.circleName) != null) {
            map.put("circle_name", str2);
        }
        map.put("seat_fit_status", "off");
        map.put("is_pre_link", "0");
        LIZIZ(map);
        if (!map.containsValue("invite_mutual")) {
            map.put("wait_time", String.valueOf(logParams.LJIIJJI));
        }
        HashMap map2 = new HashMap();
        if (Intrinsics.areEqual(logParams.LIZIZ, "invite") || Intrinsics.areEqual(logParams.LIZIZ, "gift_message_invite")) {
            map2.put("from_user_id", logParams.LIZJ);
            if (Intrinsics.areEqual(logParams.LIZJ, logParams.LJFF)) {
                map2.put("from_user_type", "anchor");
            } else {
                map2.put("from_user_type", "admin");
            }
        }
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience()) {
            if (z) {
                ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getTalkRoomLogUtils().getClass();
                C310320BzH c310320BzH = TalkRoomLogUtils.LJIIL;
                if (c310320BzH != null) {
                    C0BS4 talkRoomLogUtils = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getTalkRoomLogUtils();
                    String str6 = c310320BzH.LIZ;
                    int i = c310320BzH.LIZIZ;
                    boolean z3 = c310320BzH.LIZJ;
                    InterfaceC316610CMm.t2.getClass();
                    InterfaceC316610CMm interfaceC316610CMmLIZ = C316600CMl.LIZ();
                    if (interfaceC316610CMmLIZ != null && (linkUserCenter2 = interfaceC316610CMmLIZ.getLinkUserCenter()) != null && (string2 = Integer.valueOf(C0AZ9.LIZ(linkUserCenter2)).toString()) != null) {
                        str5 = string2;
                    }
                    C310320BzH c310320BzH2 = new C310320BzH(str6, i, z3, str5, c310320BzH.LJ, z2, c310320BzH.LJI, c310320BzH.LJII, c310320BzH.LJIIIIZZ, c310320BzH.LJIIIZ, map2, 15360);
                    talkRoomLogUtils.getClass();
                    TalkRoomLogUtils.LJIIL = c310320BzH2;
                }
            } else {
                C0BS4 talkRoomLogUtils2 = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getTalkRoomLogUtils();
                String str7 = logParams.LIZIZ;
                int i2 = logParams.LIZLLL;
                boolean z4 = logParams.LIZ;
                InterfaceC316610CMm.t2.getClass();
                InterfaceC316610CMm interfaceC316610CMmLIZ2 = C316600CMl.LIZ();
                if (interfaceC316610CMmLIZ2 == null || (linkUserCenter = interfaceC316610CMmLIZ2.getLinkUserCenter()) == null || (string = Integer.valueOf(C0AZ9.LIZ(linkUserCenter)).toString()) == null) {
                    string = "0";
                }
                if (!logParams.LJII) {
                    str4 = "0";
                }
                C310320BzH c310320BzH3 = new C310320BzH(str7, i2, z4, string, false, z2, str4, room, LJ(), Long.valueOf(logParams.LJIIJJI), map2, 15360);
                talkRoomLogUtils2.getClass();
                TalkRoomLogUtils.LJIIL = c310320BzH3;
            }
            ((TalkRoomLogUtils) ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getTalkRoomLogUtils()).LJJLIIIIJ();
            return;
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_guest_connection_success", map, room, C274780Aj3.class, C1465640o8N.class);
    }

    public static void LJI(Room room, String overType, C310340BzJ logParams, long j, long j2, boolean z, Long l) {
        String str;
        String str2;
        String string;
        LinkPkUserInfoCenter linkUserCenter;
        CircleInfo circleInfo;
        String str3;
        Intrinsics.checkNotNullParameter(overType, "overType");
        Intrinsics.checkNotNullParameter(logParams, "logParams");
        HashMap map = new HashMap();
        int iHashCode = overType.hashCode();
        String str4 = "";
        if (iHashCode != -874243895) {
            if (iHashCode != -863205931) {
                map.put("over_type", "anchor");
                str = "anchor";
            } else {
                map.put("over_type", "anchor");
                str = "anchor";
            }
        } else if (!overType.equals("limit_time_up")) {
            str = "audience";
            map.put("over_type", "audience");
            String str5 = C0C58.LJIIL().LJJIJ;
            if (str5 == null) {
                str5 = "";
            }
            map.put("break_page", str5);
        } else {
            str = "timeout";
            map.put("over_type", "timeout");
        }
        if (!z) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        map.put("is_camera_open", str2);
        long j3 = 1000;
        map.put("duration", String.valueOf((System.currentTimeMillis() - j) / j3));
        long j4 = j2 / j3;
        map.put("camera_duration", String.valueOf(j4));
        map.put("is_rechargeble", "0");
        map.put("talk_duration", String.valueOf(logParams.LJIIIIZZ));
        map.put("live_type", "video_live");
        LIZ(map, logParams);
        if (room != null && (circleInfo = room.circleInfo) != null && (str3 = circleInfo.circleName) != null) {
            map.put("circle_name", str3);
        }
        map.put("seat_fit_status", "off");
        map.put("is_pre_link", "0");
        if (l != null) {
            long jLongValue = l.longValue();
            if (!map.containsValue("invite_mutual")) {
                map.put("wait_time", String.valueOf(jLongValue));
            }
        }
        LIZIZ(map);
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience()) {
            HashMap map2 = new HashMap();
            if (Intrinsics.areEqual(logParams.LIZIZ, "invite") || Intrinsics.areEqual(logParams.LIZIZ, "gift_message_invite")) {
                map2.put("from_user_id", logParams.LIZJ);
                if (Intrinsics.areEqual(logParams.LIZJ, logParams.LJFF)) {
                    map2.put("from_user_type", "anchor");
                } else {
                    map2.put("from_user_type", "admin");
                }
            }
            LIZIZ(map2);
            ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getTalkRoomLogUtils().getClass();
            C310320BzH c310320BzH = TalkRoomLogUtils.LJIIL;
            if (c310320BzH != null) {
                C0BS4 talkRoomLogUtils = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getTalkRoomLogUtils();
                String str6 = c310320BzH.LIZ;
                int i = c310320BzH.LIZIZ;
                boolean z2 = c310320BzH.LIZJ;
                InterfaceC316610CMm.t2.getClass();
                InterfaceC316610CMm interfaceC316610CMmLIZ = C316600CMl.LIZ();
                if (interfaceC316610CMmLIZ == null || (linkUserCenter = interfaceC316610CMmLIZ.getLinkUserCenter()) == null || (string = Integer.valueOf(C0AZ9.LIZ(linkUserCenter)).toString()) == null) {
                    string = "0";
                }
                boolean z3 = c310320BzH.LJ;
                String str7 = c310320BzH.LJI;
                IRoom iRoom = c310320BzH.LJII;
                String str8 = c310320BzH.LJIIIIZZ;
                Long l2 = c310320BzH.LJIIIZ;
                String str9 = C0C58.LJIIL().LJJIJ;
                if (str9 == null) {
                    str9 = "";
                }
                C310320BzH c310320BzH2 = new C310320BzH(str6, i, z2, string, z3, z, str7, iRoom, str8, l2, str, str9, Long.valueOf((System.currentTimeMillis() - j) / j3), String.valueOf(j4), map2);
                talkRoomLogUtils.getClass();
                TalkRoomLogUtils.LJIIL = c310320BzH2;
            }
            ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getTalkRoomLogUtils().getClass();
            C310320BzH c310320BzH3 = TalkRoomLogUtils.LJIIL;
            if (c310320BzH3 != null) {
                String str10 = c310320BzH3.LIZ;
                Long l3 = c310320BzH3.LJIIL;
                Long l4 = c310320BzH3.LJIIIZ;
                int i2 = c310320BzH3.LIZIZ;
                LinkApplyType linkApplyType = LinkApplyType.NORMAL;
                boolean z4 = c310320BzH3.LIZJ;
                String str11 = c310320BzH3.LIZLLL;
                IRoom iRoom2 = c310320BzH3.LJII;
                String str12 = c310320BzH3.LJIIJ;
                if (str12 != null) {
                    str4 = str12;
                }
                TalkRoomLogUtils.LJJJJZ(str10, l3, l4, null, i2, linkApplyType, z4, str11, iRoom2, str4, c310320BzH3.LJIIJJI, c310320BzH3.LJIIIIZZ, null, null, null, c310320BzH3.LJFF, "", null, null, null, null, null, new C310360BzL(), c310320BzH3.LJIILJJIL, null, null);
                return;
            }
            return;
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_guest_connection_over", map, room, C274780Aj3.class, C1465640o8N.class);
    }
}
