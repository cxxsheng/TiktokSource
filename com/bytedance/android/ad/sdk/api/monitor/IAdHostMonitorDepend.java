package com.bytedance.android.ad.sdk.api.monitor;

import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public interface IAdHostMonitorDepend {
    void ensureNotReachHere(Throwable th, String str, Map<String, String> map);

    void monitorCommonLog(String str, JSONObject jSONObject);

    void monitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3);

    void monitorStatusAndDuration(String str, int i, JSONObject jSONObject, JSONObject jSONObject2);

    void monitorStatusRate(String str, int i, JSONObject jSONObject);
}
