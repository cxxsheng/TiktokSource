package X;

import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.xrsdk_api.model.BizInfo;
import com.bytedance.android.xr.xrsdk_api.model.ItemSharingParam;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0xDc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1814850xDc implements InterfaceC1818630xJi {
    public static String LIZIZ(XrRoomInfo xrRoomInfo) {
        String roomId;
        Integer version;
        C1816900xGv roomMetaData;
        BizInfo bizInfoLIZJ;
        ItemSharingParam item_sharing;
        C1816900xGv roomMetaData2;
        BizInfo bizInfoLIZJ2;
        ItemSharingParam item_sharing2;
        StringBuilder sb = StringBuilderCache.get();
        ServerRoom serverRoom = xrRoomInfo.LIZJ;
        Long sharing_user = null;
        if (serverRoom != null) {
            roomId = serverRoom.getRoomId();
        } else {
            roomId = null;
        }
        sb.append(roomId);
        ServerRoom serverRoom2 = xrRoomInfo.LIZJ;
        if (serverRoom2 != null && (roomMetaData2 = serverRoom2.getRoomMetaData()) != null && (bizInfoLIZJ2 = roomMetaData2.LIZJ()) != null && (item_sharing2 = bizInfoLIZJ2.getItem_sharing()) != null) {
            version = item_sharing2.getVersion();
        } else {
            version = null;
        }
        sb.append(version);
        ServerRoom serverRoom3 = xrRoomInfo.LIZJ;
        if (serverRoom3 != null && (roomMetaData = serverRoom3.getRoomMetaData()) != null && (bizInfoLIZJ = roomMetaData.LIZJ()) != null && (item_sharing = bizInfoLIZJ.getItem_sharing()) != null) {
            sharing_user = item_sharing.getSharing_user();
        }
        sb.append(sharing_user);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00d4  */
    @Override // X.InterfaceC1818630xJi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r10, org.json.JSONObject r11, com.bytedance.android.xr.group.room.XrRoomInfo r12) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1814850xDc.LIZ(java.lang.String, org.json.JSONObject, com.bytedance.android.xr.group.room.XrRoomInfo):void");
    }
}
