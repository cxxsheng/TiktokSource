package X;

import O.O;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.JvmStatic;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Zv0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C919190Zv0 {
    @JvmStatic
    public static final Room LIZ(User user) throws JSONException {
        Room room;
        if (user == null) {
            return null;
        }
        String str = user.roomData;
        if (str != null && str.length() != 0) {
            try {
                room = (Room) C09E0.LIZ().fromJson(user.roomData, Room.class);
                if (room != null) {
                    try {
                        room.init();
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.ut.liv330", "exrod", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.catchException(e);
                        C1EWD.LIZJ(6, "LiveRoomConverter", O.C("extraRoomData exception, roomData: ", user.roomData));
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("msg", e.toString());
                            jSONObject.put("room_id", user.roomId);
                            jSONObject.put(Scene.SCENE_SERVICE, 1);
                            String str2 = user.roomData;
                            if (str2 == null) {
                                str2 = "";
                            }
                            jSONObject.put("room_data", str2);
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.ut.liv330", "exrod", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                        if (iLiveOuterServiceLLLLLLIL != null) {
                            iLiveOuterServiceLLLLLLIL.LJJIII();
                            C904940ZVh.LIZ.LJFF("LiveRoomConverter::extraRoomData", jSONObject);
                        }
                        return room;
                    }
                }
                long j = user.roomId;
                if (j != 0 && room != null) {
                    room.setId(j);
                    room.setIdStr(String.valueOf(user.roomId));
                    return room;
                }
            } catch (Exception e3) {
                e = e3;
                room = null;
            }
            return room;
        }
        if (user.getRoom() == null || !user.roomIsManualSet) {
            return null;
        }
        IRoom room2 = user.getRoom();
        if (!(room2 instanceof Room)) {
            return null;
        }
        return (Room) room2;
    }
}
