package com.bytedance.android.live.core.monitor;

import X.C1606010rmm;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.utils.NetworkUtils;
import com.bytedance.bpea.cert.token.TokenCert;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class BroadcastFullLink {
    public static final BroadcastFullLink INSTANCE = new BroadcastFullLink();
    public static final TokenCert LIZ = TokenCert.Companion.with("bpea-broadcastfulllink_get_network_type");
    public static final Map<String, Object> LIZIZ = new LinkedHashMap();

    public final Map<String, Object> getCommonArgs() {
        return LIZIZ;
    }

    public final void biz(LiveTracingMonitor.EventModule scene, JSONObject args) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(args, "args");
        LiveTracingMonitor.LIZJ("ttlive_anchor_bussiness_api_call", scene, LiveTracingMonitor.EventType.BUSSINESS_API_CALL, args);
    }

    public final void callSdk(LiveTracingMonitor.EventModule scene, JSONObject args) throws JSONException {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(args, "args");
        LiveTracingMonitor.LIZJ("ttlive_anchor_sdk_api_call", scene, LiveTracingMonitor.EventType.SDK_INTERFACE_CALL, args);
    }

    public final void callServer(LiveTracingMonitor.EventModule scene, JSONObject args) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(args, "args");
        LiveTracingMonitor.LIZJ("ttlive_anchor_server_api_call", scene, LiveTracingMonitor.EventType.SERVER_API_CALL, args);
    }

    public final void sdkCallback(LiveTracingMonitor.EventModule scene, JSONObject args) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(args, "args");
        LiveTracingMonitor.LIZJ("ttlive_anchor_sdk_callback", scene, LiveTracingMonitor.EventType.SDK_CALLBACK, args);
    }

    public final JSONObject asArgs(Map<String, ?> map, int i) throws JSONException {
        Intrinsics.checkNotNullParameter(map, "<this>");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, ?> entry : map.entrySet()) {
            jSONObject.putOpt(entry.getKey(), String.valueOf(entry.getValue()));
        }
        for (Map.Entry entry2 : ((LinkedHashMap) LIZIZ).entrySet()) {
            jSONObject.putOpt((String) entry2.getKey(), String.valueOf(entry2.getValue()));
        }
        if (i != Integer.MIN_VALUE) {
            jSONObject.put("status_code", String.valueOf(i));
        }
        jSONObject.put("network_status", NetworkUtils.LIZ(C1606010rmm.LIZIZ.appContext().context(), LIZ));
        jSONObject.put("role_type", 2);
        return jSONObject;
    }
}
