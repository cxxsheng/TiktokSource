package X;

import O.O;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.trace.TraceMonitor;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.deviceregister.DeviceRegisterManager;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0ock, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1484470ock {
    public static final /* synthetic */ int LIZIZ = 0;
    public final Map<String, String> LIZ;

    public C1484470ock(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("type", str);
        this.LIZ = linkedHashMap;
    }

    public final void LIZIZ(IUser iUser) {
        String idString;
        Map<String, String> map = this.LIZ;
        if (iUser == null || (idString = iUser.getIdString()) == null) {
            idString = "";
        }
        map.put("new_host_uid", idString);
    }

    public final void LIZJ(IUser iUser) {
        String idString;
        Map<String, String> map = this.LIZ;
        if (iUser == null || (idString = iUser.getIdString()) == null) {
            idString = "";
        }
        map.put("new_live_uid", idString);
    }

    public final void LIZLLL(Throwable th) {
        String message;
        CustomApiServerException customApiServerException;
        String xTtLogId;
        this.LIZ.put("is_request_error", ProfileManager.VERSION);
        Map<String, String> map = this.LIZ;
        String str = "";
        if (th == null || (message = th.getMessage()) == null) {
            message = "";
        }
        map.put("error_msg", message);
        Map<String, String> map2 = this.LIZ;
        if ((th instanceof CustomApiServerException) && (customApiServerException = (CustomApiServerException) th) != null && (xTtLogId = customApiServerException.getXTtLogId()) != null) {
            str = xTtLogId;
        }
        map2.put("error_logid", str);
    }

    public final void LIZ(boolean z) {
        Map<String, String> map = this.LIZ;
        String deviceId = DeviceRegisterManager.getDeviceId();
        if (deviceId == null) {
            deviceId = "";
        }
        map.put("did", deviceId);
        this.LIZ.put("report_timestamp", String.valueOf(System.currentTimeMillis()));
        C929660aBt c929660aBtLIZ = C929670aBu.LIZ("livesdk_usercenter_account_change_monitor", "live_user");
        c929660aBtLIZ.LJ = "webcast_client_community";
        c929660aBtLIZ.LJIIIIZZ = (String) ((LinkedHashMap) this.LIZ).get("new_live_uid");
        c929660aBtLIZ.LIZIZ(((LinkedHashMap) this.LIZ).get("did"), "did");
        c929660aBtLIZ.LIZIZ(((LinkedHashMap) this.LIZ).get("old_uid"), "old_uid");
        c929660aBtLIZ.LIZIZ(((LinkedHashMap) this.LIZ).get("new_host_uid"), "new_host_uid");
        c929660aBtLIZ.LIZIZ(((LinkedHashMap) this.LIZ).get("new_live_uid"), "new_live_uid");
        c929660aBtLIZ.LIZIZ(((LinkedHashMap) this.LIZ).get("type"), "type");
        C2237351Cao c2237351CaoLIZ = c929660aBtLIZ.LIZ();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("message", this.LIZ.toString());
            TraceMonitor.INSTANCE.monitorEventOrCache(c2237351CaoLIZ, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.us.uti.use54", "rtra1", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("livesdk_usercenter_account_change_monitor", O.C("reportTrace error: ", e.getMessage()));
        }
        if (!z) {
            C2359291HGy.LIZLLL().sendLog("livesdk_usercenter_account_change_monitor", this.LIZ, new Object[0]);
        }
    }
}
