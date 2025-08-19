package X;

import android.os.SystemClock;
import com.bytedance.android.ec.core.monitor.ECMonitorService;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0z1G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1884070z1G {
    public static void LIZ(boolean z) throws JSONException {
        int i;
        JSONObject jSONObject = new JSONObject();
        if (z) {
            i = CameraPositionSearchWaitTime.DEFAULT;
        } else {
            i = 100;
        }
        jSONObject.put("status", i);
        JSONObject jSONObject2 = new JSONObject();
        if (C1884080z1H.LIZIZ != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Long l = C1884080z1H.LIZIZ;
            Intrinsics.checkNotNull(l);
            jSONObject2.put("duration", jElapsedRealtime - l.longValue());
            C1884080z1H.LIZIZ = null;
        }
        ECMonitorService.Companion.monitorEvent("ec_ws_connection", jSONObject, jSONObject2, null);
        C1884080z1H.LIZ = false;
    }
}
