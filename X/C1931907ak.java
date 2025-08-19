package X;

import O.O;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.07ak, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1931907ak {
    public long LIZ;

    public final void LIZ(int i, int i2, String targetUid, String source, IRoom iRoom) throws JSONException {
        String idStr;
        String anchorId;
        Object obj;
        Object currentUserIdStr;
        Map<String, String> map;
        String str;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IRoom value = iRoom;
        Intrinsics.checkNotNullParameter(targetUid, "targetUid");
        Intrinsics.checkNotNullParameter(source, "source");
        if (value == null) {
            value = null;
            InterfaceC1162204Zt<IRoom> room = ((IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class)).getRoomDataContext(null, 0L).getRoom();
            if (room != null) {
                value = room.getValue();
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str2 = "";
        if (value == null || (idStr = value.getIdStr()) == null) {
            idStr = "";
        }
        linkedHashMap.put("room_id", idStr);
        if (value == null || (anchorId = value.getAnchorId()) == null) {
            anchorId = "";
        }
        linkedHashMap.put("anchor_id", anchorId);
        targetUid.toString();
        linkedHashMap.put("target_id", targetUid);
        linkedHashMap.put("final_host_status", String.valueOf(i));
        linkedHashMap.put("final_status", String.valueOf(i2));
        String str3 = "0";
        if (i2 == -1) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("find_in_db", obj);
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) {
            currentUserIdStr = 0;
        }
        linkedHashMap.put("user_id", currentUserIdStr.toString());
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ;
        linkedHashMap.put("duration", String.valueOf(jCurrentTimeMillis));
        linkedHashMap.put("source", source);
        MiddlewareLiveLogger.inst().sendLog("livesdk_follow_invalid_data", linkedHashMap, new Object[0]);
        C929660aBt c929660aBtLIZ = C929670aBu.LIZ("ttlive_follow_invalid_data", "live_follow");
        c929660aBtLIZ.LJ = "webcast_client_community";
        c929660aBtLIZ.LJI = (String) linkedHashMap.get("room_id");
        c929660aBtLIZ.LJII = (String) linkedHashMap.get("anchor_id");
        c929660aBtLIZ.LJIIIIZZ = (String) linkedHashMap.get("user_id");
        C2237351Cao c2237351CaoLIZ = c929660aBtLIZ.LIZ();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("message", linkedHashMap.toString());
            C914880Zo3.LIZIZ(c2237351CaoLIZ, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.r.api.fo.fol65", "rtra1", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("ttlive_follow_invalid_data", O.C("reportTrace error: ", e.getMessage()));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if (filter != null && (map = filter.getMap()) != null && (str = map.get("enter_from")) != null) {
            str2 = str;
        }
        linkedHashMap2.put("enter_from", str2);
        if (i2 != -1) {
            str3 = ProfileManager.VERSION;
        }
        linkedHashMap2.put("find_in_db", str3);
        linkedHashMap2.put("final_follow_status", String.valueOf(i));
        linkedHashMap2.put("uid", targetUid);
        linkedHashMap2.put("duration", String.valueOf(jCurrentTimeMillis));
        MiddlewareLiveLogger.inst().sendLogNoPrefix("follow_status_net_error", linkedHashMap2, new Object[0]);
    }
}
