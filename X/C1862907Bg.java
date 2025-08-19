package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IFollowInfo;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.LIVE_FOLLOW_LOG_ENABLE;
import com.bytedance.android.livesdk.event.FollowStatusDataErrorEvent;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.07Bg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1862907Bg implements InterfaceC947030adu {
    public static final C1862907Bg LIZ = new C1862907Bg();
    public static final Boolean LIZIZ = LIVE_FOLLOW_LOG_ENABLE.INSTANCE.getValue();

    @Override // X.InterfaceC947030adu
    public final String LIZIZ(IFollowInfo iFollowInfo) {
        if (iFollowInfo == null) {
            return "data is null";
        }
        StringBuilder sb = new StringBuilder();
        if (TextUtils.isEmpty(iFollowInfo.getFollowerCountStr())) {
            sb.append("follower_count_str is null");
        }
        if (TextUtils.isEmpty(iFollowInfo.getFollowingCountStr())) {
            sb.append("following_count_str is null");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static void LJ(JSONObject jSONObject, String key, String value) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            if (!jSONObject.has(key)) {
                jSONObject.put(key, value);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.us.uti.fol9", "safpu", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("TabTraceMonitor", e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZJ(int i, String eventType, String statusMsg, Map map) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            String str = "";
            if (key == null) {
                key = "";
            }
            Object value = entry.getValue();
            if (value != 0) {
                str = value;
            }
            try {
                if (!map2.containsKey(key)) {
                    map2.put(key, str);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.us.uti.fol9", "safpu", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("FollowLogMonitor", e);
            }
        }
        map2.put("status_code", String.valueOf(i));
        map2.put("status_msg", statusMsg);
        C2359291HGy.LIZLLL().sendLog(eventType, map2, C274780Aj3.class, Room.class);
    }

    public static void LIZLLL(String eventType, int i, String statusMsg, Map map) throws JSONException {
        Room value;
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        InterfaceC1162204Zt<Room> room;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        if (!LIZIZ.booleanValue()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            LJ(jSONObject, (String) entry.getKey(), (String) entry.getValue());
            arrayList.add(Unit.INSTANCE);
        }
        LJ(jSONObject, "status_code", String.valueOf(i));
        LJ(jSONObject, "status_msg", statusMsg);
        Room room2 = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        if (Room.isValid(value)) {
            room2 = value;
        }
        if (room2 != null) {
            LJ(jSONObject, "room_id", String.valueOf(room2.getId()));
        }
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "0";
        }
        LJ(jSONObject, "user_id", currentUserIdStr);
        LJ(jSONObject, "trace_id", currentUserIdStr);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IHostContext iHostContext = (IHostContext) ServiceManager.getService(IHostContext.class);
        if (iHostContext != null) {
            linkedHashMap.put("aid", String.valueOf(iHostContext.appId()));
        }
        C929660aBt c929660aBtLIZ = C929670aBu.LIZ(eventType, "live_follow");
        c929660aBtLIZ.LJ = "webcast_client_community";
        c929660aBtLIZ.LJIIIZ = Integer.valueOf(i);
        c929660aBtLIZ.LJIIJ = statusMsg;
        c929660aBtLIZ.LJI = jSONObject.optString("room_id");
        c929660aBtLIZ.LJII = jSONObject.optString("anchor_id");
        c929660aBtLIZ.LJIIIIZZ = jSONObject.optString("user_id");
        c929660aBtLIZ.LIZJ = jSONObject.optString("trace_id");
        c929660aBtLIZ.LIZLLL = jSONObject.optString("log_id");
        c929660aBtLIZ.LJIIJJI = linkedHashMap;
        C914880Zo3.LIZIZ(c929660aBtLIZ.LIZ(), jSONObject);
    }

    @Override // X.InterfaceC947030adu
    public final void LIZ(String str, FollowStatusDataErrorEvent.FollowDataSource enterRoomFollow, String str2, String str3, String str4, IFollowInfo iFollowInfo, String str5) {
        String str6;
        String string;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        String currentUserIdStr;
        Intrinsics.checkNotNullParameter(enterRoomFollow, "enterRoomFollow");
        try {
            HashMap map = new HashMap();
            map.put("data_status", str);
            map.put("api", enterRoomFollow.getSource());
            if (str2 == null) {
                str6 = "";
            } else {
                str6 = str2;
            }
            map.put("data", str6);
            if (str3 == null) {
                str3 = "";
            }
            map.put("log_id", str3);
            Object obj = str5;
            if (str5 == null) {
                obj = 0L;
            }
            map.put("adopter_id", obj.toString());
            String str7 = "0";
            if (str4 == null) {
                str4 = "0";
            }
            map.put("anchor_id", str4);
            IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
            if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) != null) {
                str7 = currentUserIdStr;
            }
            map.put("uid", str7);
            if (iFollowInfo == null || (string = iFollowInfo.toString()) == null) {
                string = "";
            }
            map.put("follow_info", string);
            LIZJ(0, "ttlive_follow_data", "", map);
            if (!TextUtils.isEmpty(str2)) {
                LIZLLL("ttlive_follow_data", 0, "", map);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.us.uti.fol9", "rfolid", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
