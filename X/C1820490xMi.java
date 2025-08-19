package X;

import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xrtc.host.XrtcHostServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xMi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1820490xMi {
    public static String LIZ() {
        Set<String> setKeySet;
        String string;
        String strLJIIJJI;
        C1816900xGv roomMetaData;
        C1816900xGv roomMetaData2;
        C1816900xGv roomMetaData3;
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
        JsonObject jsonObject = null;
        strLJIIJJI = null;
        String strLJIIJJI2 = null;
        jsonObject = null;
        if (xrRoomInfoLIZJ != null && !xrRoomInfoLIZJ.LJJIIZ()) {
            ServerRoom serverRoom = xrRoomInfoLIZJ.LIZJ;
            if (serverRoom != null && (roomMetaData3 = serverRoom.getRoomMetaData()) != null) {
                strLJIIJJI = roomMetaData3.LJIIJJI();
            } else {
                strLJIIJJI = null;
            }
            if (strLJIIJJI != null) {
                try {
                    ServerRoom serverRoom2 = xrRoomInfoLIZJ.LIZJ;
                    if (serverRoom2 != null && (roomMetaData2 = serverRoom2.getRoomMetaData()) != null) {
                        roomMetaData2.LJIIJJI();
                    }
                    JsonParser jsonParser = new JsonParser();
                    ServerRoom serverRoom3 = xrRoomInfoLIZJ.LIZJ;
                    if (serverRoom3 != null && (roomMetaData = serverRoom3.getRoomMetaData()) != null) {
                        strLJIIJJI2 = roomMetaData.LJIIJJI();
                    }
                    jsonObject = jsonParser.parse(strLJIIJJI2).getAsJsonObject().get("rtc_room_ab").getAsJsonObject();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.x.bu.new6.xrr4", "grtablab", "java/lang/Throwable", ProfileManager.VERSION);
                    jsonObject = new JsonObject();
                }
            } else {
                jsonObject = new JsonObject();
            }
        }
        JsonObject jsonObjectLJII = XrtcHostServiceImpl.LJIJJLI().LJII();
        if (jsonObjectLJII == null) {
            if (jsonObject == null || (string = jsonObject.toString()) == null) {
                return "";
            }
            return string;
        }
        JsonObject jsonObjectDeepCopy = jsonObjectLJII.deepCopy();
        if (jsonObject != null && (setKeySet = jsonObject.keySet()) != null) {
            for (String str : setKeySet) {
                if (!jsonObjectLJII.has(str)) {
                    jsonObjectDeepCopy.add(str, jsonObject.get(str));
                }
            }
        }
        String string2 = jsonObjectDeepCopy.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }
}
