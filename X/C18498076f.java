package X;

import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.076f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18498076f {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(long j, String str, String str2, String str3, String str4) {
        Room value;
        String anchorId;
        boolean z;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        InterfaceC1162204Zt<Room> room;
        String currentUserIdStr = null;
        long roomId = 0;
        int i = 3;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
            if (value != null) {
                roomId = value.getRoomId();
            }
        } else {
            value = null;
        }
        if (value == null || (anchorId = value.getAnchorId()) == null) {
            anchorId = "";
        }
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
        }
        if ((!StringsKt__StringsKt.isBlank(anchorId)) && Intrinsics.areEqual(anchorId, currentUserIdStr)) {
            z = true;
        } else {
            z = false;
        }
        boolean zInLivingRoom = ((ILiveRoomService) ServiceManager.LJIIJ(ILiveRoomService.class)).inLivingRoom();
        if (z) {
            if (zInLivingRoom) {
                i = 1;
            } else {
                i = 2;
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("from_source", String.valueOf(i));
        linkedHashMap.put("anchor_id", anchorId);
        linkedHashMap.put("room_id", String.valueOf(roomId));
        if (str == null) {
            str = "";
        }
        linkedHashMap.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str);
        linkedHashMap.put("err_no", str2);
        if (str3 == null) {
            str3 = "";
        }
        linkedHashMap.put("err_msg", str3);
        if (str4 == null) {
            str4 = "";
        }
        linkedHashMap.put(Constants.APP_ID, str4);
        linkedHashMap.put("duration", String.valueOf(j));
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.putAll(linkedHashMap);
        iLiveLoggerLIZLLL.sendLogWithPrefixCheck("mp_live_req_result", false, linkedHashMap2, new Object[0]);
    }
}
