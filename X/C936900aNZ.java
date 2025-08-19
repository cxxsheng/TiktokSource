package X;

import com.bytedance.android.live.core.monitor.LiveEventMonitorUtils;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0aNZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C936900aNZ implements InterfaceC919900Zw9 {
    @Override // X.InterfaceC919900Zw9
    public final void wi(JSONObject jSONObject) throws JSONException {
        C936910aNa.LJIIJJI("ttlive_audience_enter_room_all", 1, null, jSONObject);
    }

    @Override // X.InterfaceC919900Zw9
    public final void monitorCommonLog(String str, JSONObject jSONObject) throws JSONException {
        C936910aNa.LJ(str, null, jSONObject);
    }

    @Override // X.InterfaceC919900Zw9
    public final void monitorStatus(String str, int i, JSONObject jSONObject) throws JSONException {
        C936910aNa.LJIIIIZZ(str, i, jSONObject);
    }

    @Override // X.InterfaceC919900Zw9
    public final void xi(int i, long j, JSONObject jSONObject) throws JSONException {
        C936910aNa.LJIIJ("ttlive_audience_enter_room_all", i, j, jSONObject);
    }

    @Override // X.InterfaceC919900Zw9
    public final void zi(String serviceName, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        LiveTracingMonitor.LJII(serviceName, jSONObject, jSONObject2, jSONObject3);
    }

    @Override // X.InterfaceC919900Zw9
    public final void yi(int i, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, String str) throws JSONException {
        if (!LiveEventMonitorUtils.LIZ("ttlive_schema_process_error")) {
            LiveTracingMonitor.LJIIJJI(jSONObject3, "status_code", String.valueOf(i));
            LiveTracingMonitor.LJIIJJI(jSONObject3, "status_msg", String.valueOf(str));
            LiveTracingMonitor.LJFF("ttlive_schema_process_error", "ACTIVITY", jSONObject, jSONObject2, jSONObject3, "BUSSINESS_API_CALL");
        }
    }

    @Override // X.InterfaceC919900Zw9
    public final void vi(String serviceName, String eventModule, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, String eventType) throws JSONException {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(eventModule, "eventModule");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        LiveTracingMonitor.LJFF(serviceName, eventModule, jSONObject, jSONObject2, jSONObject3, eventType);
    }
}
