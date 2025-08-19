package com.bytedance.android.gamecp.host_api.service;

import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public interface ILiveCloudGameTraceMonitor {
    void reportTraceEvent(String str, String str2, String str3, String str4, String str5, Map<String, Object> map, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3);
}
