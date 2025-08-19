package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.filter.ILiveChatChannelLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r4m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1578730r4m {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF() {
        /*
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.lang.Class<com.bytedance.android.live.user.IUserService> r0 = com.bytedance.android.live.user.IUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.user.IUserService r0 = (com.bytedance.android.live.user.IUserService) r0
            if (r0 == 0) goto L62
            X.0oe3 r0 = r0.user()
            if (r0 == 0) goto L62
            com.bytedance.android.live.base.model.user.IUser r3 = r0.getCurrentUser()
            if (r3 == 0) goto L62
            java.lang.String r1 = "invitee_user_id"
            java.lang.String r0 = r3.getIdString()
            r2.put(r1, r0)
            java.lang.String r1 = r3.getNickName()
            java.lang.String r3 = ""
            if (r1 != 0) goto L2d
            r1 = r3
        L2d:
            java.lang.String r0 = "nickname"
            r2.put(r0, r1)
            com.bytedance.android.livesdk.log.ILiveLogger r1 = X.C2359291HGy.LIZLLL()
            java.lang.Class<X.0Aj3> r0 = X.C274780Aj3.class
            com.bytedance.android.livesdk.log.filter.ILiveLogFilter r0 = r1.getFilter(r0)
            if (r0 == 0) goto L4f
            java.util.Map r1 = r0.getMap()
            if (r1 == 0) goto L4f
            java.lang.String r0 = "enter_from_merge"
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L4f
            r3 = r0
        L4f:
            int r0 = r3.hashCode()
            switch(r0) {
                case 3052376: goto L63;
                case 3452698: goto L6e;
                case 390174972: goto L79;
                case 823500643: goto L84;
                default: goto L56;
            }
        L56:
            java.lang.String r1 = "other"
        L58:
            java.lang.String r0 = "join_type"
            r2.put(r0, r1)
            java.lang.String r0 = "livesdk_match_chat_invitee_join"
            LJII(r0, r2)
        L62:
            return
        L63:
            java.lang.String r0 = "chat"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L56
            java.lang.String r1 = "mess"
            goto L58
        L6e:
            java.lang.String r0 = "push"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L56
            java.lang.String r1 = "out_push"
            goto L58
        L79:
            java.lang.String r0 = "share_alert"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L56
            java.lang.String r1 = "share_password"
            goto L58
        L84:
            java.lang.String r0 = "inner_push"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L56
            java.lang.String r1 = "in_push"
            goto L58
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1578730r4m.LJFF():void");
    }

    public static String LJIIIIZZ(Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public static void LIZLLL(String entranceType) {
        Intrinsics.checkNotNullParameter(entranceType, "entranceType");
        LJII("livesdk_match_chat_invite_icon_click", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("entrance_type", entranceType)));
    }

    public static void LJ(String entranceType) {
        Intrinsics.checkNotNullParameter(entranceType, "entranceType");
        LJII("livesdk_match_chat_invite_icon_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("entrance_type", entranceType)));
    }

    public static void LIZ(C1578720r4l logInfo) {
        Intrinsics.checkNotNullParameter(logInfo, "logInfo");
        HashMap map = new HashMap();
        String str = logInfo.LIZ;
        if (str != null) {
            map.put("enter_from", str);
        }
        map.put("is_group", LJIIIIZZ(Boolean.valueOf(logInfo.LIZIZ)));
        map.put("is_repeat", LJIIIIZZ(Boolean.valueOf(logInfo.LIZJ)));
        map.put("number", String.valueOf(logInfo.LIZLLL));
        String str2 = logInfo.LJ;
        if (str2 != null) {
            map.put("friend_list", str2);
        }
        LJII("livesdk_match_chat_channel_icon_click", map);
    }

    public static void LJII(String str, Map map) {
        C2359291HGy.LIZLLL().sendLog(str, map, C274780Aj3.class, Room.class, ILiveChatChannelLogger.class);
    }

    public static void LIZIZ(String enterFrom, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        HashMap map = new HashMap();
        if (z) {
            str = "chat_tab";
        } else {
            str = "create_icon";
        }
        map.put("entrance_type", str);
        map.put("enter_from", enterFrom);
        LJII("livesdk_match_chat_channel_entrance_show", map);
    }

    public static void LIZJ(String entranceType, List list, Map logMap, boolean z) {
        Intrinsics.checkNotNullParameter(entranceType, "entranceType");
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        logMap.put("entrance_type", entranceType);
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C1585380rFV c1585380rFV = (C1585380rFV) it.next();
                if (c1585380rFV.LIZLLL) {
                    String str = c1585380rFV.LJII;
                    Intrinsics.checkNotNullExpressionValue(str, "getUidString(...)");
                    arrayList.add(str);
                } else {
                    String str2 = c1585380rFV.LJII;
                    Intrinsics.checkNotNullExpressionValue(str2, "getUidString(...)");
                    arrayList2.add(str2);
                }
            }
            logMap.put("is_group", LJIIIIZZ(Boolean.valueOf(!arrayList2.isEmpty())));
            logMap.put("is_repeat", LJIIIIZZ(Boolean.valueOf(z)));
            logMap.put("number", String.valueOf(list.size()));
            logMap.put("friend_list", GsonProtectorUtils.toJson(GsonHelper.get(), arrayList));
            logMap.put("group_list", GsonProtectorUtils.toJson(GsonHelper.get(), arrayList2));
        }
        LJII("livesdk_match_chat_invite", logMap);
    }

    public static void LJI(String content, String type, String channelId, long j, long j2, boolean z, String createAppId) {
        String currentUserIdStr;
        String str;
        String str2;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        InterfaceC1162204Zt<Room> room;
        Room value;
        String anchorId;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        Intrinsics.checkNotNullParameter(createAppId, "createAppId");
        HashMap map = new HashMap();
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        String str3 = "";
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "";
        }
        map.put("user_id", currentUserIdStr);
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null && (anchorId = value.getAnchorId()) != null) {
            str3 = anchorId;
        }
        map.put("anchor_id", str3);
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL2.isAnchor()) != null && interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
            str = "anchor";
        } else {
            str = "user";
        }
        map.put("user_type", str);
        map.put("create_type", String.valueOf(j2));
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        map.put("is_creator", str2);
        map.put("channel_id", channelId);
        map.put("message", content);
        map.put(PushMessageHelper.MESSAGE_TYPE, type);
        if (j != 0) {
            map.put("emoji_id", String.valueOf(j));
        }
        map.put("create_app_id", createAppId);
        LJII("livesdk_match_chat_message_send", map);
    }
}
