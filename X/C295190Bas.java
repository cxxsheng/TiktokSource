package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.link.IMultiLinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.circleinfo.ICircleInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Bas, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C295190Bas {
    public static final /* synthetic */ int LIZ = 0;

    public static HashMap LIZIZ() {
        IRoom value;
        String ownerUserIdString;
        String string;
        boolean z = true;
        if (((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getPkServiceExternal().LJFF() != 1) {
            z = false;
        }
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        HashMap map = new HashMap();
        if (z) {
            map.put("channel_id", String.valueOf(((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getMultiDataHolderExternal().getChannelId()));
            LIZJ(map);
        }
        String str = "0";
        if (value == null || (ownerUserIdString = value.getOwnerUserIdString()) == null) {
            ownerUserIdString = "0";
        }
        map.put("anchor_id", ownerUserIdString);
        if (value != null && (string = Long.valueOf(value.getId()).toString()) != null) {
            str = string;
        }
        map.put("room_id", str);
        return map;
    }

    public static void LIZ(HashMap map) {
        String strLJJJJZI;
        String str;
        if (C309430Bxq.LJJJJLI()) {
            strLJJJJZI = C309430Bxq.LJJJJZI();
            strLJJJJZI.toString();
        } else {
            strLJJJJZI = "";
        }
        map.put("admin_id", strLJJJJZI);
        if (C309430Bxq.LJJJJLI()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_admin", str);
    }

    public static void LIZJ(Map map) {
        if (((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getPkServiceExternal().LJFF() == 1) {
            HashMap map2 = (HashMap) map;
            map2.put("pk_id", String.valueOf(((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getMultiDataHolderExternal().LJJJJLL()));
            map2.put("is_in_pk", ProfileManager.VERSION);
        }
    }

    public static void LJI(boolean z) {
        String str;
        HashMap mapLIZIZ = LIZIZ();
        if (z) {
            str = "open";
        } else {
            str = "shut";
        }
        mapLIZIZ.put("choice", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_switch", mapLIZIZ, IRoom.class);
    }

    public static void LJIIIZ(String eventName) {
        boolean z;
        IRoom value;
        String strValueOf;
        String str;
        String ownerUserIdString;
        String string;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getPkServiceExternal().LJFF() == 1) {
            z = true;
        } else {
            z = false;
        }
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        HashMap map = new HashMap();
        if (z) {
            map.put("channel_id", String.valueOf(((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getMultiDataHolderExternal().getChannelId()));
            strValueOf = String.valueOf(((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getMultiDataHolderExternal().LJJJJLL());
        } else {
            strValueOf = "";
        }
        map.put("pk_id", strValueOf);
        String str2 = "0";
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        map.put("is_in_pk", str);
        if (value == null || (ownerUserIdString = value.getOwnerUserIdString()) == null) {
            ownerUserIdString = "0";
        }
        map.put("anchor_id", ownerUserIdString);
        if (value != null && (string = Long.valueOf(value.getId()).toString()) != null) {
            str2 = string;
        }
        map.put("room_id", str2);
        LIZ(map);
        MiddlewareLiveLogger.inst().sendLog(eventName, map, IRoom.class);
    }

    public static void LJFF(String str, String closeType) {
        Intrinsics.checkNotNullParameter(closeType, "closeType");
        HashMap map = new HashMap();
        map.put("live_type", "video_live");
        map.put("function_type", "audience");
        if (str == null) {
            str = "";
        }
        map.put("applicant_id", str);
        map.put("close_type", closeType);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_application_close", map, IRoom.class);
    }

    public static void LJII(String connectType, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(connectType, "connectType");
        HashMap mapLIZIZ = LIZIZ();
        mapLIZIZ.put("apply_choice", connectType);
        if (z) {
            str = "open";
        } else {
            str = "shut";
        }
        mapLIZIZ.put("choice", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_apply_setup_click", mapLIZIZ, IRoom.class);
    }

    public static void LJ(String requestPage, boolean z) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        HashMap map = new HashMap();
        map.put("live_type", "video_live");
        if (z) {
            map.put("function_type", "new_audience");
            map.put("function_type2", "new_audience");
        } else {
            map.put("function_type", "audience");
        }
        map.put("request_page", requestPage);
        TalkRoomLogUtils.LLFF(map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_open", map, C274780Aj3.class, IRoom.class);
    }

    public static void LJIIJ(String requestPage, ICircleInfo iCircleInfo) {
        String str;
        String str2;
        String circleName;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        HashMap map = new HashMap();
        map.put("live_type", "video_live");
        map.put("function_type", "audience");
        map.put("shoot_way", "null");
        map.put("request_page", requestPage);
        if (iCircleInfo != null && (circleName = iCircleInfo.getCircleName()) != null) {
            map.put("circle_name", circleName);
        }
        if (C0C07.LLIIIILZ.LIZ().booleanValue()) {
            str = "on";
        } else {
            str = "off";
        }
        map.put("is_camera_allow", str);
        LIZJ(map);
        String str3 = TalkRoomLogUtils.LJ;
        if (str3 != null) {
            map.put("source", str3);
        }
        if (C0C07.LLJJIJIIJIL.LIZ().booleanValue()) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        map.put("is_invite_only", str2);
        TalkRoomLogUtils.LJLJLJ(map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_open_success", map, C274780Aj3.class, IRoom.class);
    }

    public static void LJIIIIZZ(String page, JSONObject json, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(json, "json");
        HashMap map = new HashMap();
        map.put("live_type", "video_live");
        map.put("function_type", "audience");
        map.put("enter_from", "icon");
        map.put("request_page", page);
        if (z) {
            str = "anchor";
        } else {
            str = "admin";
        }
        map.put("user_type", str);
        map.put("show_num", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(json));
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_invite_page_show", map, IRoom.class);
    }

    public static void LIZLLL(String str, String page, boolean z) {
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(page, "page");
        HashMap map = new HashMap();
        map.put("live_type", "video_live");
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience()) {
            map.put("function_type", "new_audience");
            map.put("function_type2", "new_audience");
        } else {
            map.put("function_type", "audience");
        }
        if (str == null) {
            str = "";
        }
        map.put("invitee_id", str);
        map.put("request_page", page);
        if (z) {
            str2 = "anchor";
        } else {
            str2 = "administrator";
        }
        map.put("invite_type", str2);
        map.put("play_mode", C297540Bef.LIZIZ());
        if (C0C07.LLJJIJIIJIL.LIZ().booleanValue()) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        map.put("is_invite_only", str3);
        TalkRoomLogUtils.LLFF(map);
        LIZ(map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_invite", map, C274780Aj3.class, IRoom.class);
    }

    public static void LJIIJJI(String str, boolean z, String str2, String page, boolean z2, String str3, String str4, String str5, int i) {
        Object fanTicket;
        Object relationship;
        Object topPos;
        Object userLevel;
        String str6;
        Object obj;
        String str7;
        String str8 = "";
        if ((i & 32) != 0) {
            fanTicket = "";
        } else {
            fanTicket = null;
        }
        if ((i & 64) != 0) {
            relationship = "";
        } else {
            relationship = null;
        }
        if ((i & 128) != 0) {
            topPos = "";
        } else {
            topPos = null;
        }
        if ((i & 256) != 0) {
            userLevel = "";
        } else {
            userLevel = null;
        }
        if ((i & 1024) != 0) {
            str3 = "";
        }
        if ((i & 2048) != 0) {
            str4 = "";
        }
        if ((i & 4096) != 0) {
            str5 = "";
        }
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(fanTicket, "fanTicket");
        Intrinsics.checkNotNullParameter(relationship, "relationship");
        Intrinsics.checkNotNullParameter(topPos, "topPos");
        Intrinsics.checkNotNullParameter(userLevel, "userLevel");
        HashMap map = new HashMap();
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        if (currentScene != 5 && currentScene != 9) {
            str6 = "video_live";
        } else {
            str6 = "voice_live";
        }
        map.put("live_type", str6);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()), null, map);
        if (str == null) {
            str = "";
        }
        map.put("applicant_id", str);
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_application_valid", obj);
        if (z2) {
            str7 = "anchor";
        } else {
            str7 = "administrator";
        }
        map.put("pass_type", str7);
        if (TextUtils.isEmpty(str2)) {
            map.put("is_application", "0");
        } else {
            map.put("is_application", ProfileManager.VERSION);
            if (str2 != null) {
                str8 = str2;
            }
            map.put("application_message", str8);
        }
        map.put("request_page", page);
        String strLIZIZ = C308500BwL.LIZIZ();
        if (strLIZIZ != null) {
            map.put("grouppk_stage", strLIZIZ);
        }
        if ((z2 || C309430Bxq.LJJJJLI()) && C0Q6W.LJIJ() == 1) {
            TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
            map.put("ordering_mode", TalkRoomLogUtils.LJIJJLI());
            map.put("money", fanTicket);
            map.put("relationship", relationship);
            map.put("top_r", topPos);
            map.put("contribution_level", userLevel);
        }
        LIZ(map);
        map.put("label_name_live", String.valueOf(str3));
        if (str4 != null && str4.length() > 0) {
            map.put("interactive_info", String.valueOf(str4));
        }
        map.put("module_type", String.valueOf(str5));
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_pass_show", map, IRoom.class, C274780Aj3.class);
    }
}
