package X;

import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.live.room.IMiddlewareMicRoomService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.OfficialChannelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.06gZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1713206gZ extends BaseStatelessMethod<Object, JSONObject> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    public final JSONObject LJIIIIZZ() throws JSONException {
        int i;
        int i2;
        int i3;
        Room currentRoom;
        ?? IsMicRoom;
        int iWillNext;
        JSONObject jSONObject = new JSONObject();
        ILiveRoomService iLiveRoomService = (ILiveRoomService) ServiceManager.getService(IRoomService.class);
        int i4 = 0;
        int iIsLoyalAudience = 0;
        if (iLiveRoomService != null && (currentRoom = iLiveRoomService.getCurrentRoom()) != null) {
            IMiddlewareMicRoomService iMiddlewareMicRoomService = (IMiddlewareMicRoomService) ServiceManager.getService(IMicRoomService.class);
            if (iMiddlewareMicRoomService == null) {
                IsMicRoom = false;
            } else {
                IsMicRoom = iMiddlewareMicRoomService.isMicRoom(currentRoom);
            }
            IMicRoomService iMicRoomService = (IMicRoomService) ServiceManager.getService(IMicRoomService.class);
            if (iMicRoomService == null) {
                iWillNext = 0;
            } else {
                iWillNext = iMicRoomService.willNext(currentRoom);
            }
            OfficialChannelInfo officialChannelInfo = currentRoom.officialChannelInfo;
            if (officialChannelInfo != null && officialChannelInfo.backupRoomId == currentRoom.getId()) {
                i = 1;
            } else {
                i = 0;
            }
            IMiddlewareMicRoomService iMiddlewareMicRoomService2 = (IMiddlewareMicRoomService) ServiceManager.getService(IMicRoomService.class);
            if (iMiddlewareMicRoomService2 != null) {
                iIsLoyalAudience = iMiddlewareMicRoomService2.isLoyalAudience();
            }
            i2 = iIsLoyalAudience;
            i4 = IsMicRoom;
            i3 = iWillNext;
        } else {
            i = 0;
            i2 = 0;
            i3 = 0;
        }
        jSONObject.put("isInMaixuRoom", i4);
        jSONObject.put("iswillNext", i3);
        jSONObject.put("isBackupRoom", i);
        jSONObject.put("isLoyalAudience", i2);
        return jSONObject;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final /* bridge */ /* synthetic */ JSONObject invoke(Object obj, CallContext callContext) {
        return LJIIIIZZ();
    }
}
