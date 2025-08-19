package X;

import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.model.FollowLog;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.log.model.LiveEndPageLog;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.log.model.RecommendSourceLog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17IY, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17IY {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(Map map) {
        C17JI linkUserCenter;
        List<AnchorLinkUser> onlineUserList;
        C306500Bt7 c306500Bt7;
        InterfaceC1702306eo<C293650BWe> interfaceC1702306eoZk1;
        C293650BWe value;
        String str;
        map.put("from_media", ProfileManager.VERSION);
        map.put("invitee_list", "mutual_follow");
        map.put("connection_type", "manual_link");
        C306500Bt7.d.getClass();
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C306500Bt7.class);
        if ((c1627510sLSLJFF instanceof C306500Bt7) && (c306500Bt7 = (C306500Bt7) c1627510sLSLJFF) != null && (interfaceC1702306eoZk1 = c306500Bt7.Zk1()) != null && (value = interfaceC1702306eoZk1.getValue()) != null && (str = value.LIZ) != null) {
            map.put("request_id", str);
        }
        InterfaceC306520Bt9.Y2.getClass();
        InterfaceC306520Bt9 interfaceC306520Bt9LIZ = C306510Bt8.LIZ();
        if (interfaceC306520Bt9LIZ != null && (linkUserCenter = interfaceC306520Bt9LIZ.getLinkUserCenter()) != null && (onlineUserList = linkUserCenter.getOnlineUserList()) != null) {
            int size = onlineUserList.size();
            map.put("anchor_connect_status", String.valueOf(size));
            if (size > 1) {
                map.put("connection_sub_type", "manual_link");
            }
        }
    }

    @JvmStatic
    public static final void LJ(C20990216yH params, Room targetRoom) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(targetRoom, "targetRoom");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("invitee_id", targetRoom.getOwnerUserIdString());
        linkedHashMap.put("invitee_status", "0");
        linkedHashMap.put("channel_id", String.valueOf(C21047817Ib.LIZIZ()));
        if (params.LIZLLL == 13) {
            linkedHashMap.put("source", "bigevent");
        }
        LIZJ(linkedHashMap);
        C2359291HGy.LIZLLL().sendLog("livesdk_connection_invite", linkedHashMap, Room.class);
    }

    @JvmStatic
    public static final void LIZ(long j, String result, String inviteUserId) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(inviteUserId, "inviteUserId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        inviteUserId.toString();
        linkedHashMap.put("inviter_id", inviteUserId);
        linkedHashMap.put("selection", result);
        linkedHashMap.put("channel_id", String.valueOf(j));
        LIZJ(linkedHashMap);
        C2359291HGy.LIZLLL().sendLog("livesdk_connection_invited", linkedHashMap, Room.class);
    }

    @JvmStatic
    public static final void LIZLLL(int i, long j, long j2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("connection_time", String.valueOf((System.currentTimeMillis() - j) / 1000));
        linkedHashMap.put("connection_anchor_cnt", String.valueOf(i));
        linkedHashMap.put("channel_id", String.valueOf(j2));
        linkedHashMap.put("from_media", ProfileManager.VERSION);
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live";
        c274780Aj3.LJFF = "other";
        iLiveLoggerLIZLLL.sendLog("livesdk_connection_over", linkedHashMap, c274780Aj3, Room.class);
    }

    public static void LIZIZ(String userID, String requestPage, boolean z) {
        String str;
        String str2;
        String str3;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        Intrinsics.checkNotNullParameter(userID, "userID");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        HashMap map = new HashMap();
        if (!C21047817Ib.LJFF()) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        map.put("is_anchor", str);
        userID.toString();
        map.put("to_user_id", userID);
        map.put("connection_type", "manual_link");
        map.put("request_page", requestPage);
        if (z) {
            str2 = "livesdk_follow";
        } else {
            str2 = "livesdk_unfollow";
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null && interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
            str3 = "anchor_to_anchor";
        } else {
            str3 = "audience_to_anchor";
        }
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        FollowLog followLog = new FollowLog(1);
        followLog.setFollowScene(FollowLog.Scene.MULTI_ANCHOR, str3, "0");
        iLiveLoggerLIZLLL.sendLog(str2, map, Room.class, followLog, C274780Aj3.class, LiveShareLog.class, RecommendSourceLog.class, LiveAdLog.inst(), LiveEndPageLog.class);
    }
}
