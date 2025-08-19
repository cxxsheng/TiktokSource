package X;

import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xMg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1820470xMg {
    public static boolean LIZ() {
        C1816900xGv roomMetaData;
        String strLJIIJJI;
        C1816900xGv roomMetaData2;
        C1816900xGv roomMetaData3;
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
        boolean zAreEqual = false;
        String strLJIIJJI2 = null;
        if (xrRoomInfoLIZJ != null) {
            try {
                ServerRoom serverRoom = xrRoomInfoLIZJ.LIZJ;
                if (serverRoom != null && (roomMetaData = serverRoom.getRoomMetaData()) != null && roomMetaData.LJIIJJI() != null) {
                    JsonParser jsonParser = new JsonParser();
                    ServerRoom serverRoom2 = xrRoomInfoLIZJ.LIZJ;
                    if (serverRoom2 != null && (roomMetaData3 = serverRoom2.getRoomMetaData()) != null) {
                        strLJIIJJI = roomMetaData3.LJIIJJI();
                    } else {
                        strLJIIJJI = null;
                    }
                    JsonObject asJsonObject = jsonParser.parse(strLJIIJJI).getAsJsonObject();
                    if (asJsonObject.get("voip_room_ab") == null) {
                        return false;
                    }
                    JsonElement jsonElement = asJsonObject.get("voip_room_ab").getAsJsonObject().get("xr_callee_pre_start_video_capture");
                    ServerRoom serverRoom3 = xrRoomInfoLIZJ.LIZJ;
                    if (serverRoom3 != null && (roomMetaData2 = serverRoom3.getRoomMetaData()) != null) {
                        strLJIIJJI2 = roomMetaData2.LJIIJJI();
                    }
                    String.valueOf(jsonParser.parse(strLJIIJJI2).getAsJsonObject().get("voip_room_ab").getAsJsonObject());
                    zAreEqual = Intrinsics.areEqual(jsonElement.toString(), String.valueOf(1));
                    return zAreEqual;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.x.im.set1.not27", "roabena", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return zAreEqual;
    }
}
