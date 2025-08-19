package X;

import androidx.lifecycle.LiveData;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.monitor.trace.TraceMonitor;
import com.bytedance.android.live.core.monitor.trace.base.TraceMonitorConfig;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.utils.DeviceScoreHelper;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.17Lz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21058017Lz {
    public static final C21058017Lz LIZ = new C21058017Lz();

    public static boolean LIZJ(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return new SSettingKey<List<? extends String>>() { // from class: X.0Q6t
            {
                new ArrayList();
                new ArrayList();
            }
        }.getValue().contains(tag);
    }

    public static void LIZ(JSONObject jSONObject) throws JSONException {
        String strLJIJ;
        C20933116p4 c20933116p4LJLJLJ;
        String strLJIIZILJ;
        C20933116p4 c20933116p4LJLJLJ2;
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IMiddleWareHostContext.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) iServiceLJIIJ;
        if (jSONObject != null) {
            jSONObject.put("update_version_code", iMiddleWareHostContext.getUpdateVersionCode());
            jSONObject.put("version_code", iMiddleWareHostContext.getVersionCode());
            jSONObject.put(Constants.APP_ID, iMiddleWareHostContext.appId());
        }
        String str = "";
        if (jSONObject != null) {
            C0CPA.LIZ.getClass();
            C0CPA c0cpaLIZ = C0CPB.LIZ();
            if (c0cpaLIZ == null || (c20933116p4LJLJLJ2 = c0cpaLIZ.LJLJLJ()) == null || (strLJIJ = c20933116p4LJLJLJ2.LJIJ()) == null) {
                strLJIJ = "";
            }
            jSONObject.put("rtc_channel_id", strLJIJ);
            C0CPA.LIZ.getClass();
            C0CPA c0cpaLIZ2 = C0CPB.LIZ();
            if (c0cpaLIZ2 != null && (c20933116p4LJLJLJ = c0cpaLIZ2.LJLJLJ()) != null && (strLJIIZILJ = c20933116p4LJLJLJ.LJIIZILJ()) != null) {
                str = strLJIIZILJ;
            }
            jSONObject.put("linker_session_id", str);
        }
    }

    public final void LJFF(LiveTracingMonitor.EventModule module, String event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(module, "module");
        if (!C0Q76.LIZ.getValue().booleanValue() || LIZJ(event)) {
            return;
        }
        LIZ(jSONObject);
        C914880Zo3.LIZIZ(LIZIZ(this, event, module, new HashMap(), 0, null, null, 0L, 120), jSONObject);
    }

    public static void LJ(String event, LiveTracingMonitor.EventModule module, Map index, JSONObject jSONObject) {
        C21058017Lz c21058017Lz = LIZ;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(index, "index");
        if (C0Q76.LIZ.getValue().booleanValue() && !LIZJ(event)) {
            LIZ(jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("device_radio", Float.valueOf(DeviceScoreHelper.getScore(true)));
            C2237351Cao traceMeta = LIZIZ(c21058017Lz, event, module, index, 0, null, null, 0L, 56);
            JSONObject jSONObject3 = new JSONObject();
            TraceMonitorConfig traceMonitorConfig = C914880Zo3.LIZ;
            Intrinsics.checkNotNullParameter(traceMeta, "traceMeta");
            TraceMonitor.LJI(traceMeta, jSONObject3, jSONObject2, jSONObject);
        }
    }

    public final void LIZLLL(String event, LiveTracingMonitor.EventModule module, int i, String str, Map<String, Object> index, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(index, "index");
        if (!C0Q76.LIZ.getValue().booleanValue() || LIZJ(event)) {
            return;
        }
        LIZ(jSONObject);
        C914880Zo3.LIZIZ(LIZIZ(this, event, module, index, i, str, null, 0L, 96), jSONObject);
    }

    public static C2237351Cao LIZIZ(C21058017Lz c21058017Lz, String str, LiveTracingMonitor.EventModule eventModule, Map index, int i, String str2, String str3, long j, int i2) {
        Room room;
        String strValueOf;
        String currentUserIdStr;
        String ownerUserIdString;
        Long lValueOf;
        LiveData<AbstractC20956016sl> liveDataLIZIZ;
        AbstractC20956016sl value;
        Room room2;
        String ownerUserIdString2;
        String str4;
        if ((i2 & 8) != 0) {
            i = 0;
        }
        if ((i2 & 16) != 0) {
            str2 = "";
        }
        if ((i2 & 32) != 0) {
            str3 = "";
        }
        if ((i2 & 64) != 0) {
            j = 0;
        }
        c21058017Lz.getClass();
        Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
        String idStr = null;
        if (currentRoom != null) {
            room = (Room) ModelXCastToKt.toModel(currentRoom);
        } else {
            room = null;
        }
        HashMap map = (HashMap) index;
        map.put(Constants.APP_ID, Integer.valueOf(C1606010rmm.LIZIZ.appContext().appId()));
        if (!map.containsKey("role_type")) {
            Room currentRoom2 = C309360Bxj.LJIIJ().getCurrentRoom();
            if (currentRoom2 != null) {
                room2 = (Room) ModelXCastToKt.toModel(currentRoom2);
            } else {
                room2 = null;
            }
            String currentUserIdStr2 = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
            if (room2 != null) {
                ownerUserIdString2 = room2.getOwnerUserIdString();
            } else {
                ownerUserIdString2 = null;
            }
            if (Intrinsics.areEqual(ownerUserIdString2, currentUserIdStr2)) {
                str4 = "2";
            } else {
                str4 = ProfileManager.VERSION;
            }
            map.put("role_type", str4);
        }
        String name = eventModule.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        C929660aBt c929660aBtLIZ = C929670aBu.LIZ(str, name);
        if (j == 0) {
            C17I8.LIZ.getClass();
            C20991116yQ c20991116yQLIZ = C17I5.LIZ();
            if (c20991116yQLIZ != null && (liveDataLIZIZ = c20991116yQLIZ.LIZIZ()) != null && (value = liveDataLIZIZ.getValue()) != null) {
                lValueOf = Long.valueOf(value.LIZ);
            } else {
                lValueOf = null;
            }
            strValueOf = String.valueOf(lValueOf);
        } else {
            strValueOf = String.valueOf(j);
        }
        c929660aBtLIZ.LIZJ = strValueOf;
        c929660aBtLIZ.LJ = "webcast_client_revenue_interact";
        IMiddlewareUserCenter iMiddlewareUserCenterUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user();
        if (iMiddlewareUserCenterUser != null) {
            currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        c929660aBtLIZ.LJIIIIZZ = currentUserIdStr;
        Intrinsics.checkNotNullParameter(index, "index");
        c929660aBtLIZ.LJIIJJI = index;
        c929660aBtLIZ.LJIIIZ = Integer.valueOf(i);
        c929660aBtLIZ.LJIIJ = str2;
        if (room != null) {
            ownerUserIdString = room.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        c929660aBtLIZ.LJII = ownerUserIdString;
        if (room != null) {
            idStr = room.getIdStr();
        }
        c929660aBtLIZ.LJI = idStr;
        c929660aBtLIZ.LIZLLL = str3;
        return c929660aBtLIZ.LIZ();
    }
}
