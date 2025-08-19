package X;

import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.recharge.model.RechargeVerifyTraceStep;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import java.security.SecureRandom;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0aBv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C929680aBv {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(RechargeVerifyTraceStep step, int i, String str, String str2, String str3, Map map) {
        Room currentRoom;
        IUser currentUser;
        String userId;
        String userId2;
        String idString;
        User owner;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUser currentUser2;
        InterfaceC1485280oe3 interfaceC1485280oe3User2;
        Intrinsics.checkNotNullParameter(step, "step");
        JSONObject jSONObject = new JSONObject();
        C460901k4.LIZ(jSONObject, "error_code", Integer.valueOf(i));
        C460901k4.LIZ(jSONObject, Scene.SCENE_SERVICE, String.valueOf(str));
        C460901k4.LIZ(jSONObject, "flow", String.valueOf(str2));
        C460901k4.LIZ(jSONObject, "url", String.valueOf(str3));
        C460901k4.LIZ(jSONObject, "is_v3", C929690aBw.LIZ.getValue().toString());
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                C460901k4.LIZ(jSONObject, (String) entry.getKey(), entry.getValue());
            }
        }
        String value = step.getValue();
        Boolean value2 = LiveInfraSettingKeys.LIVE_RECHARGE_VERIFY_TRACE_ENABLE.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        if (!value2.booleanValue()) {
            ALogger.e("RechargeVerifyTraceMonitor", "disable report trace. due to setting disabled");
            return;
        }
        LiveTracingMonitor.EventModule eventModule = LiveTracingMonitor.EventModule.RECHARGE;
        ILiveRoomService iLiveRoomService = (ILiveRoomService) ServiceManager.getService(ILiveRoomService.class);
        String idStr = null;
        if (iLiveRoomService != null) {
            currentRoom = iLiveRoomService.getCurrentRoom();
        } else {
            currentRoom = null;
        }
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User2 = iUserService.user()) != null) {
            currentUser = interfaceC1485280oe3User2.getCurrentUser();
        } else {
            currentUser = null;
        }
        String name = eventModule.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        C929660aBt c929660aBtLIZ = C929670aBu.LIZ("recharge_verify", name);
        IUserService iUserService2 = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService2 != null && (interfaceC1485280oe3User = iUserService2.user()) != null && (currentUser2 = interfaceC1485280oe3User.getCurrentUser()) != null) {
            userId = currentUser2.getUserId();
        } else {
            userId = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iNextInt = new SecureRandom().nextInt(1000);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(userId);
        sb.append(jCurrentTimeMillis);
        sb.append(iNextInt);
        c929660aBtLIZ.LIZJ = StringBuilderCache.release(sb);
        c929660aBtLIZ.LJ = "webcast_client_recharge_verify";
        c929660aBtLIZ.LJIIIZ = Integer.valueOf(i);
        if (currentUser != null) {
            userId2 = currentUser.getUserId();
        } else {
            userId2 = null;
        }
        c929660aBtLIZ.LJIIIIZZ = userId2;
        c929660aBtLIZ.LJIIIZ = Integer.valueOf(i);
        c929660aBtLIZ.LJIIJ = "";
        c929660aBtLIZ.LJFF = value;
        if (currentRoom != null && (owner = currentRoom.getOwner()) != null) {
            idString = owner.getIdString();
        } else {
            idString = null;
        }
        c929660aBtLIZ.LJII = String.valueOf(idString);
        if (currentRoom != null) {
            idStr = currentRoom.getIdStr();
        }
        c929660aBtLIZ.LJI = idStr;
        c929660aBtLIZ.LIZLLL = "";
        C914880Zo3.LIZIZ(c929660aBtLIZ.LIZ(), jSONObject);
    }
}
