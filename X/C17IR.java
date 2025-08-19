package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17IR, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17IR {
    public long LIZ;

    public static void LIZLLL(boolean z) {
        String str;
        HashMap map = new HashMap();
        if (z) {
            str = "host";
        } else {
            str = "guest";
        }
        map.put("anchor_type", str);
        LIZ(map);
        C2359291HGy.LIZLLL().sendLog("livesdk_comment_interflow_introduction_click", map, Room.class);
    }

    public final void LIZJ(boolean z) {
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.LIZ;
        if (j != 0 && Math.abs(j - jCurrentTimeMillis) <= 1200) {
            return;
        }
        this.LIZ = jCurrentTimeMillis;
        HashMap map = new HashMap();
        map.put("connection_scene", "connection");
        LIZ(map);
        map.put("channel_id", String.valueOf(C21047817Ib.LIZIZ()));
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        if (z) {
            str = "livesdk_comment_interflow_icon_show";
        } else {
            str = "livesdk_comment_interflow_icon_show_audience";
        }
        iLiveLoggerLIZLLL.sendLog(str, map, Room.class, C274780Aj3.class);
    }

    public static void LIZ(Map map) {
        C17JI linkUserCenter;
        List<AnchorLinkUser> onlineUserList;
        String idString;
        String string;
        String idString2;
        Object obj = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && roomContextLIZLLL.isMediaRoom()) {
            ((HashMap) map).put("is_media_room", ProfileManager.VERSION);
        }
        InterfaceC306520Bt9.Y2.getClass();
        InterfaceC306520Bt9 interfaceC306520Bt9LIZ = C306510Bt8.LIZ();
        if (interfaceC306520Bt9LIZ != null && (linkUserCenter = interfaceC306520Bt9LIZ.getLinkUserCenter()) != null && (onlineUserList = linkUserCenter.getOnlineUserList()) != null) {
            Iterator<T> it = onlineUserList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                User user = ((AnchorLinkUser) next).getUser();
                if (user != null) {
                    idString2 = user.getIdString();
                } else {
                    idString2 = null;
                }
                if (!Intrinsics.areEqual(idString2, C267270ASs.LIZIZ())) {
                    obj = next;
                    break;
                }
            }
            AnchorLinkUser anchorLinkUser = (AnchorLinkUser) obj;
            if (anchorLinkUser != null) {
                User user2 = anchorLinkUser.getUser();
                String str = "";
                if (user2 == null || (idString = user2.getIdString()) == null) {
                    idString = "";
                }
                HashMap map2 = (HashMap) map;
                map2.put("other_anchor_id", idString);
                User user3 = anchorLinkUser.getUser();
                if (user3 != null && (string = Long.valueOf(user3.getLiveRoomId()).toString()) != null) {
                    str = string;
                }
                map2.put("other_room_id", str);
            }
        }
    }

    public static void LIZIZ(int i, boolean z) {
        Object obj;
        String str;
        HashMap map = new HashMap();
        map.put("connection_scene", "connection");
        map.put("channel_id", String.valueOf(C21047817Ib.LIZIZ()));
        boolean zBooleanValue = LivePluginProperties.LIVE_MEDIA_INTER_COMMENT_INVITE_DIALOG_ENABLE.LIZ().booleanValue();
        String str2 = ProfileManager.VERSION;
        if (!zBooleanValue) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_remind_panel_show", obj);
        if (i != 4) {
            if (i != 1) {
                str2 = "0";
            } else {
                str2 = "2";
            }
        }
        map.put("is_interflowing", str2);
        LIZ(map);
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        if (z) {
            str = "livesdk_comment_interflow_icon_click";
        } else {
            str = "livesdk_comment_interflow_icon_click_audience";
        }
        iLiveLoggerLIZLLL.sendLog(str, map, Room.class, C274780Aj3.class);
    }

    public static void LJ(boolean z, boolean z2) {
        Object obj;
        HashMap map = new HashMap();
        map.put("connection_scene", "connection");
        map.put("channel_id", String.valueOf(C21047817Ib.LIZIZ()));
        String str = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_remind_panel_show", obj);
        if (!z) {
            str = "2";
        } else if (!z2) {
            str = "0";
        }
        map.put("is_no_more_remind_panel", str);
        LIZ(map);
        C2359291HGy.LIZLLL().sendLog("livesdk_comment_interflow_invite", map, Room.class);
    }
}
