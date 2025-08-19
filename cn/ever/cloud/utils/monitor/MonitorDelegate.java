package cn.ever.cloud.utils.monitor;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public interface MonitorDelegate {
    void ensureNotNull(Object obj);

    void ensureNotReachHere(String str);

    void onEvent(String str, JSONObject jSONObject);

    void onSendMonitor(String str, JSONObject jSONObject, JSONObject jSONObject2);
}
