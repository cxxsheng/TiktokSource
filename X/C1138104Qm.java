package X;

import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionEntry;
import java.util.HashMap;

/* renamed from: X.04Qm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1138104Qm {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, ImageRecognitionEntry imageRecognitionEntry, String str) {
        Room value;
        String ownerUserIdString;
        String string;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        InterfaceC1162204Zt<Room> room;
        HashMap map = new HashMap();
        String currentUserIdStr = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
        }
        if (value == null || (ownerUserIdString = value.getOwnerUserIdString()) == null) {
            ownerUserIdString = "0";
        }
        map.put("anchor_id", ownerUserIdString);
        if (value == null || (string = Long.valueOf(value.getRoomId()).toString()) == null) {
            string = "0";
        }
        map.put("room_id", string);
        if (currentUserIdStr == null) {
            currentUserIdStr = "0";
        }
        map.put("user_id", currentUserIdStr);
        map.put("identify_object", String.valueOf(i));
        map.put("request_page", imageRecognitionEntry.getDesc());
        C2359291HGy.LIZLLL().sendLog(str, map, new Object[0]);
    }
}
