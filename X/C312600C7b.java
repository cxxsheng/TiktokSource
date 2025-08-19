package X;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.circleinfo.CircleInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C7b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C312600C7b {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZLLL() {
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience()) {
            return "new_audience";
        }
        return "";
    }

    public static HashMap LIZIZ() {
        String ownerUserIdString;
        int iLIZJ;
        InterfaceC317180COr pkLinkUserInfoCenter;
        String string;
        LiveData<AbstractC20956016sl> liveDataLIZIZ;
        AbstractC20956016sl value;
        InterfaceC1162204Zt<Room> room;
        Room value2 = null;
        long j = 0;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value2 = room.getValue();
        }
        HashMap map = new HashMap();
        C17I8.LIZ.getClass();
        C20991116yQ c20991116yQLIZ = C17I5.LIZ();
        if (c20991116yQLIZ != null && (liveDataLIZIZ = c20991116yQLIZ.LIZIZ()) != null && (value = liveDataLIZIZ.getValue()) != null) {
            j = value.LIZ;
        }
        map.put("channel_id", String.valueOf(j));
        LIZJ(map);
        String str = "0";
        if (value2 == null || (ownerUserIdString = value2.getOwnerUserIdString()) == null) {
            ownerUserIdString = "0";
        }
        map.put("anchor_id", ownerUserIdString);
        if (value2 != null && (string = Long.valueOf(value2.getId()).toString()) != null) {
            str = string;
        }
        map.put("room_id", str);
        IPkAudienceLinkOutService iPkAudienceLinkOutService = (IPkAudienceLinkOutService) ServiceManager.getService(IPkAudienceLinkOutService.class);
        if (iPkAudienceLinkOutService != null && (pkLinkUserInfoCenter = iPkAudienceLinkOutService.getPkLinkUserInfoCenter()) != null) {
            iLIZJ = pkLinkUserInfoCenter.LIZJ();
        } else {
            iLIZJ = 0;
        }
        map.put("audience_connect_cnt", String.valueOf(iLIZJ));
        return map;
    }

    public static void LIZ(HashMap map) {
        String strLJ;
        String str;
        if (C267220ASn.LIZLLL()) {
            strLJ = C267220ASn.LJ();
        } else {
            strLJ = "";
        }
        map.put("admin_id", strLJ);
        if (C267220ASn.LIZLLL()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_admin", str);
    }

    public static void LIZJ(Map map) {
        HashMap map2 = (HashMap) map;
        map2.put("pk_id", String.valueOf(((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getMultiDataHolder().LJJJJLL()));
        map2.put("is_in_pk", ProfileManager.VERSION);
    }

    public static void LJFF(String uid, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(uid, "uid");
        HashMap mapLIZIZ = LIZIZ();
        mapLIZIZ.put("user_id", uid);
        if (z) {
            str = "mute";
        } else {
            str = "cancel_mute";
        }
        mapLIZIZ.put("click", str);
        mapLIZIZ.put("function_type", "audience");
        mapLIZIZ.put("live_type", "video_live");
        LIZ(mapLIZIZ);
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_audience_connection_user_mute_click", mapLIZIZ, Room.class);
    }

    public static void LJ(DataCenter dataCenter, long j, int i, CircleInfo circleInfo, int i2) {
        Object actionModeStatus;
        Object obj;
        int i3;
        Object obj2;
        Object obj3;
        Object obj4;
        String str;
        Object obj5;
        String str2;
        String str3 = "off";
        if ((i2 & 32) != 0) {
            actionModeStatus = "off";
        } else {
            actionModeStatus = null;
        }
        Intrinsics.checkNotNullParameter(actionModeStatus, "actionModeStatus");
        HashMap map = new HashMap();
        map.put("live_type", "video_live");
        map.put("function_type", LIZLLL());
        map.put("function_type2", LIZLLL());
        map.put("shoot_way", "null");
        map.put("auction_mode_status", actionModeStatus);
        Integer numLIZ = C0C07.LJLJJL.LIZ();
        if (numLIZ != null && numLIZ.intValue() == 2) {
            obj = "off";
        } else {
            obj = "on";
        }
        map.put("reminder_type", obj);
        map.put("duration", String.valueOf((System.currentTimeMillis() - j) / 1000));
        if (i != 0) {
            i3 = i - 1;
        } else {
            i3 = 0;
        }
        map.put("connect_pcu", String.valueOf(i3));
        if (!C0C07.LLJJJIL.LIZ().booleanValue()) {
            obj2 = "off";
        } else {
            obj2 = "on";
        }
        map.put("admin_switch_type", obj2);
        if (!C0C07.LLJILJIL.LIZ().booleanValue()) {
            obj3 = "off";
        } else {
            obj3 = "on";
        }
        map.put("fans_apply_switch_type", obj3);
        if (!C0C07.LLFF.LIZ().booleanValue()) {
            obj4 = "off";
        } else {
            obj4 = "on";
        }
        map.put("apply_approve_switch_type", obj4);
        if (circleInfo != null && (str2 = circleInfo.circleName) != null) {
            map.put("circle_name", str2);
        }
        if (dataCenter == null || (str = (String) dataCenter.get("data_room_video_talk_log_over_for_over_path", "")) == null) {
            str = "";
        }
        if (!TextUtils.isEmpty(str)) {
            map.put("over_path", str);
            if (dataCenter != null) {
                dataCenter.lambda$put$1("data_room_video_talk_log_over_for_over_path", "");
            }
        } else {
            map.put("over_path", "live_over");
        }
        if (!LiveInfraPluginProperties.LINK_MIC_SUPPORT_CAMERA.LIZ().booleanValue()) {
            obj5 = "off";
        } else {
            obj5 = "on";
        }
        map.put("is_camera_allow", obj5);
        if (dataCenter != null && Intrinsics.areEqual(dataCenter.get("data_big_party_support_send_gift_to_linker", (String) Boolean.FALSE), Boolean.TRUE)) {
            str3 = "on";
        }
        map.put("gift_guest_switch_type", str3);
        LIZJ(map);
        C2359291HGy.LIZLLL().sendLog("anchor_audience_connection_over", map, Room.class, C274780Aj3.class);
    }
}
