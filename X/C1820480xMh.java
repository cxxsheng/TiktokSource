package X;

import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xrtc.host.XrtcHostServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.im.sdk.IMFlavorServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xMh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1820480xMh {
    public static Boolean LIZ;

    public static boolean LIZ(XrRoomInfo xrRoomInfo) {
        JsonObject jsonObject;
        C1816900xGv roomMetaData;
        String strLJIIJJI;
        C1816900xGv roomMetaData2;
        C1816900xGv roomMetaData3;
        if (!IMFlavorServiceImpl.LIZLLL().isGameEnable() || !(xrRoomInfo instanceof XrRoomInfo)) {
            return false;
        }
        Boolean bool = LIZ;
        if (bool != null) {
            Intrinsics.checkNotNull(bool);
            return bool.booleanValue();
        }
        JsonElement jsonElement = null;
        if (xrRoomInfo.LJJIIZ()) {
            jsonObject = XrtcHostServiceImpl.LJIJJLI().LJIIL();
        } else {
            ServerRoom serverRoom = xrRoomInfo.LIZJ;
            if (serverRoom != null && (roomMetaData = serverRoom.getRoomMetaData()) != null && roomMetaData.LJIIJJI() != null) {
                try {
                    ServerRoom serverRoom2 = xrRoomInfo.LIZJ;
                    if (serverRoom2 != null && (roomMetaData3 = serverRoom2.getRoomMetaData()) != null) {
                        roomMetaData3.LJIIJJI();
                    }
                    JsonParser jsonParser = new JsonParser();
                    ServerRoom serverRoom3 = xrRoomInfo.LIZJ;
                    if (serverRoom3 != null && (roomMetaData2 = serverRoom3.getRoomMetaData()) != null) {
                        strLJIIJJI = roomMetaData2.LJIIJJI();
                    } else {
                        strLJIIJJI = null;
                    }
                    jsonObject = jsonParser.parse(strLJIIJJI).getAsJsonObject().get("voip_room_ab").getAsJsonObject();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.x.xrs1.ba.set.xrf7", "isena", "java/lang/Throwable", ProfileManager.VERSION);
                    jsonObject = new JsonObject();
                }
            } else {
                jsonObject = new JsonObject();
            }
            jsonElement = jsonObject.get("xrtc_feedshare_game_fuse");
            Boolean boolValueOf = Boolean.valueOf(String.valueOf(jsonElement).equals(ProfileManager.VERSION));
            LIZ = boolValueOf;
            Intrinsics.checkNotNull(boolValueOf);
            return boolValueOf.booleanValue();
        }
        if (jsonObject != null) {
            jsonElement = jsonObject.get("xrtc_feedshare_game_fuse");
        }
        Boolean boolValueOf2 = Boolean.valueOf(String.valueOf(jsonElement).equals(ProfileManager.VERSION));
        LIZ = boolValueOf2;
        Intrinsics.checkNotNull(boolValueOf2);
        return boolValueOf2.booleanValue();
    }
}
