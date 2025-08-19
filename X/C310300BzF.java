package X;

import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.IMessageBoardInfo;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.utils.PaidQueueUtilKt;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.circleinfo.ICircleInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BzF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C310300BzF implements InterfaceC310400BzP {
    public static final C310300BzF LIZ = new C310300BzF();
    public static C310340BzJ LIZIZ;

    public static boolean LJFF() {
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        if (currentScene != 5 && currentScene != 8 && currentScene != 12) {
            return false;
        }
        return true;
    }

    public static boolean LJI() {
        List<Integer> listEmptyList;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ == null || (value = interfaceC1702406epLLIIZ.getValue()) == null || (c0c5mLJJIII = value.LJJIII()) == null || (listEmptyList = c0c5mLJJIII.LIZIZ) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return listEmptyList.contains(4);
    }

    public static void LIZIZ() {
        String str;
        String str2;
        HashMap map = new HashMap();
        if (LJFF()) {
            str = "radio";
        } else {
            str = "audience";
        }
        map.put("function_type", str);
        map.put("connect_type", "apply");
        LJIIJ(map);
        String str3 = C0C58.LJIIL().LJJIIZI;
        if (str3 != null && str3.length() != 0) {
            str2 = "edit";
        } else {
            str2 = "null";
        }
        map.put("application_status", str2);
        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_application_add_click", map, IRoom.class, C274780Aj3.class);
    }

    public static void LJIIIIZZ() {
        HashMap map = new HashMap();
        map.put("live_type", "video_live");
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience()) {
            map.put("function_type", "new_audience");
            map.put("function_type2", "new_audience");
        } else {
            map.put("function_type", "audience");
            map.put("function_type2", "audience");
        }
        map.put("request_page", C0C58.LJIIL().LJJIFFI);
        TalkRoomLogUtils.LJLLLL(map);
        map.put("play_mode", C297540Bef.LIZIZ());
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_voice_room_show", map, IRoom.class, C274780Aj3.class, C1465640o8N.class);
    }

    public static void LJIILIIL() {
        String str;
        String str2;
        HashMap map = new HashMap();
        if (LJFF()) {
            str = "radio";
        } else {
            str = "audience";
        }
        map.put("function_type", str);
        map.put("connect_type", "apply");
        LJIIJ(map);
        String str3 = C0C58.LJIIL().LJJIIZI;
        if (str3 != null && str3.length() != 0) {
            str2 = "edit";
        } else {
            str2 = "null";
        }
        map.put("application_status", str2);
        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_application_add_show", map, IRoom.class, C274780Aj3.class);
    }

    public static void LJIIJ(HashMap map) {
        String str;
        if (LJFF()) {
            str = "live_chat";
        } else if (C0C7H.LJIIJ().LJI == 1) {
            str = UGCMonitor.TYPE_VIDEO;
        } else {
            str = "voice";
        }
        map.put("guest_connection_type", str);
    }

    public static void LIZJ(String type) {
        String str;
        Intrinsics.checkNotNullParameter(type, "type");
        HashMap map = new HashMap();
        if (LJFF()) {
            str = "radio";
        } else {
            str = "audience";
        }
        map.put("function_type", str);
        LJIIJ(map);
        map.put("selection", type);
        map.put("connect_type", "apply");
        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_application_edit_click", map, IRoom.class, C274780Aj3.class);
    }

    public static void LIZLLL(String reason) {
        String str;
        Intrinsics.checkNotNullParameter(reason, "reason");
        HashMap map = new HashMap();
        map.put("function_type", "audience");
        if (C0C7H.LJIIJ().LJI == 1) {
            str = UGCMonitor.TYPE_VIDEO;
        } else {
            str = "voice";
        }
        map.put("guest_connection_type", str);
        map.put("toast_reason", reason);
        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_application_toast_show", map, IRoom.class, C274780Aj3.class);
    }

    public static void LJ(String eventName) {
        IRoom value;
        String ownerUserIdString;
        String requestId;
        String string;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        IRoom value2 = null;
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        HashMap map = new HashMap();
        String str = "0";
        if (value == null || (ownerUserIdString = value.getOwnerUserIdString()) == null) {
            ownerUserIdString = "0";
        }
        map.put("anchor_id", ownerUserIdString);
        if (value != null && (string = Long.valueOf(value.getId()).toString()) != null) {
            str = string;
        }
        map.put("room_id", str);
        InterfaceC1162204Zt<IRoom> room2 = C309360Bxj.LJIIJ().getRoom();
        if (room2 != null) {
            value2 = room2.getValue();
        }
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        currentUserIdStr.toString();
        map.put("user_id", currentUserIdStr);
        if (value2 == null || (requestId = value2.getRequestId()) == null) {
            requestId = "";
        }
        map.put("request_id", requestId);
        MiddlewareLiveLogger.inst().sendLog(eventName, map, IRoom.class, C274780Aj3.class);
    }

    public static void LJIIL(String refuseType, IMessageBoardInfo iMessageBoardInfo) {
        Intrinsics.checkNotNullParameter(refuseType, "refuseType");
        HashMap map = new HashMap();
        map.put("function_type", "audience");
        map.put("refuse_type", refuseType);
        if (iMessageBoardInfo != null) {
            map.put("request_page", "gift_message_panel");
            map.put("message_text", iMessageBoardInfo.getMsgBoardContent());
        }
        TalkRoomLogUtils.LJLLLL(map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_refuse_chat_invited", map, IRoom.class, C274780Aj3.class);
    }

    public static void LIZ(HashMap map, C310340BzJ c310340BzJ) {
        String string;
        String str;
        IMessageBoardInfo iMessageBoardInfo;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserCenter;
        map.put("live_type", "video_live");
        InterfaceC307050Bu0.T3.getClass();
        InterfaceC307050Bu0 interfaceC307050Bu0LIZ = C307650Buy.LIZ();
        String str2 = "0";
        if (interfaceC307050Bu0LIZ == null || (linkUserCenter = interfaceC307050Bu0LIZ.getLinkUserCenter()) == null || (string = Integer.valueOf(C309430Bxq.LJIIIIZZ(linkUserCenter)).toString()) == null) {
            string = "0";
        }
        map.put("link_cnt", string);
        map.put("function_type", "audience");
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
        } else if (i == 114 || C0C58.LJIIL().LJJIJIL == 114) {
            map.put("request_page", "live_song");
        } else {
            map.put("request_page", "");
        }
        if (!c310340BzJ.LIZ) {
            str2 = ProfileManager.VERSION;
        }
        map.put("is_approve_needed", str2);
        InterfaceC307050Bu0.T3.getClass();
        InterfaceC307050Bu0 interfaceC307050Bu0LIZ2 = C307650Buy.LIZ();
        if (interfaceC307050Bu0LIZ2 != null && interfaceC307050Bu0LIZ2.isEngineOn()) {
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

    /* JADX WARN: Removed duplicated region for block: B:33:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIZ(com.bytedance.android.livesdkapi.depend.model.live.IRoom r12, X.C310340BzJ r13) {
        /*
            Method dump skipped, instructions count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C310300BzF.LJIIIZ(com.bytedance.android.livesdkapi.depend.model.live.IRoom, X.0BzJ):void");
    }

    public static void LJIIJJI(int i, int i2, HashMap map) {
        int i3;
        String strValueOf;
        C306950Btq c306950Btq = C306940Btp.LIZIZ;
        int i4 = c306950Btq.LJII;
        int i5 = c306950Btq.LJIIIIZZ;
        if (i2 != 1) {
            if (i2 != 2 && i2 != 3) {
                i3 = 0;
                strValueOf = String.valueOf(i3);
                map.put("pay_price", strValueOf);
            }
            i3 = i - i5;
        } else {
            i3 = i - i4;
        }
        if (i3 >= 0) {
            strValueOf = String.valueOf(i3);
        } else {
            strValueOf = "0";
        }
        map.put("pay_price", strValueOf);
    }

    public static void LJII(IRoom iRoom, String overType, C310340BzJ logParams, long j, long j2, Long l, Long l2) {
        Object obj;
        boolean z;
        Object obj2;
        Object obj3;
        String strValueOf;
        ICircleInfo circleInfo;
        String circleName;
        int iIntValue;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtZk1;
        Intrinsics.checkNotNullParameter(overType, "overType");
        Intrinsics.checkNotNullParameter(logParams, "logParams");
        long paidAmount = 0;
        if (j == 0) {
            return;
        }
        HashMap map = new HashMap();
        int iHashCode = overType.hashCode();
        String str = "";
        if (iHashCode != -874243895) {
            if (iHashCode != -863205931) {
                map.put("over_type", "anchor");
            } else {
                map.put("over_type", "anchor");
            }
        } else if (!overType.equals("limit_time_up")) {
            map.put("over_type", "audience");
            String str2 = C0C58.LJIIL().LJJIJ;
            if (str2 == null) {
                str2 = "";
            }
            map.put("break_page", str2);
        } else {
            map.put("over_type", "timeout");
        }
        long j3 = 1000;
        map.put("duration", String.valueOf((System.currentTimeMillis() - j) / j3));
        map.put("camera_duration", String.valueOf(j2 / j3));
        map.put("previous_page", C302890BnI.LIZJ());
        boolean zLJIIIIZZ = C294890BaO.LJIIIIZZ();
        String str3 = ProfileManager.VERSION;
        if (!zLJIIIIZZ || !C306940Btp.LIZIZ.LIZIZ) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_rechargeble", obj);
        map.put("talk_duration", String.valueOf(logParams.LJIIIIZZ));
        map.put("live_type", "video_live");
        if (C294890BaO.LJIIIIZZ()) {
            int iLIZLLL = C294920BaR.LIZLLL();
            C297730Bey.h.getClass();
            C297730Bey c297730BeyLIZ = C0BZ6.LIZ();
            if (c297730BeyLIZ != null && (interfaceC1162204ZtZk1 = c297730BeyLIZ.Zk1()) != null) {
                iIntValue = interfaceC1162204ZtZk1.getValue().intValue();
                if (iIntValue != 1) {
                    if (iIntValue != 2) {
                        if (iIntValue == 3) {
                            str = "strategy";
                        }
                    } else {
                        str = "activity";
                    }
                } else {
                    str = "vip";
                }
            } else {
                iIntValue = 0;
            }
            map.put("discount_type", str);
            LJIIJJI(iLIZLLL, iIntValue, map);
            if (C306940Btp.LIZIZ.LJI) {
                map.put("is_vip_recharge_privilege", ProfileManager.VERSION);
            }
        }
        TalkRoomLogUtils.LJLLILLLL(map);
        LIZ(map, logParams);
        if (iRoom != null && (circleInfo = iRoom.getCircleInfo()) != null && (circleName = circleInfo.getCircleName()) != null) {
            map.put("circle_name", circleName);
        }
        if (C0C7H.LJIIJ().LJI == 1) {
            z = true;
        } else {
            z = false;
        }
        if (LJI()) {
            obj2 = "on";
        } else {
            obj2 = "off";
        }
        map.put("seat_fit_status", obj2);
        if (C307240BuJ.LIZ(false, z)) {
            map.put("is_pre_link", ProfileManager.VERSION);
        } else {
            map.put("is_pre_link", "0");
        }
        if (C294890BaO.LJIIIIZZ()) {
            if (C294890BaO.LIZLLL()) {
                logParams.LJIIIZ.put("anonymous_switch", "on");
            } else {
                logParams.LJIIIZ.put("anonymous_switch", "off");
            }
        }
        if (!PaidQueueUtilKt.LIZIZ()) {
            obj3 = "0";
        } else {
            obj3 = ProfileManager.VERSION;
        }
        map.put("is_priority_queue", obj3);
        if (!PaidQueueUtilKt.LIZIZ()) {
            strValueOf = "0";
        } else {
            IWaitingListUser iWaitingListUser = C0C58.LJIIL().LJJJI;
            if (iWaitingListUser != null) {
                paidAmount = iWaitingListUser.getPaidAmount();
            }
            strValueOf = String.valueOf(paidAmount);
        }
        map.put("pay_amt", strValueOf);
        if (!C0C07.LLJJIJIIJIL.LIZ().booleanValue()) {
            str3 = "0";
        }
        map.put("is_invite_only", str3);
        if (l != null) {
            long jLongValue = l.longValue();
            if (!map.containsValue("invite_mutual")) {
                map.put("wait_time", String.valueOf(jLongValue));
            }
        }
        if (l2 != null) {
            map.put("watch_duration", String.valueOf(l2.longValue()));
        }
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience()) {
            map.put("function_type", "new_audience");
            map.put("function_type2", "new_audience");
        }
        C309290Bxc.LIZIZ(map);
        TalkRoomLogUtils.LJLLLL(map);
        C308500BwL.LJIIIIZZ(map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_over", map, iRoom, C274780Aj3.class, C1465640o8N.class);
    }
}
