package com.bytedance.android.gamecp.host_api.service;

import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public interface IHostLogService extends IBaseHostService {
    void LJJL();

    void LJJLIIIJJI(String str, String str2, String str3, String str4, String str5, Map map);

    Map<String, String> LJLI(String str);

    void LJLLJ(String str);

    void LLFFF();

    void dataMapping(String str, String str2, Map<String, String> map);

    Map<String, Object> getAdLogExtra();

    void logV3(String str, Map<String, String> map);

    void logV3NoPrefix(String str, Map<String, String> map);

    void sendLiveAdLog(String str, String str2, Long l, JSONObject jSONObject, boolean z);
}
