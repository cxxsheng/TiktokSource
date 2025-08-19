package com.bytedance.android.gamecp.host_api.service;

import android.view.Window;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public interface IHostMonitorService extends IBaseHostService {
    void LJJIJLIJ();

    void LJJJJI(String str, String str2, Throwable th);

    void LJJLIIIJLJLI();

    void LJJLJLI();

    void LLD(String str, JSONObject jSONObject);

    void LLIIIILZ(String str);

    void LLIIIZ();

    void LLIIJLIL(Window window, String str);

    void clear();

    void monitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3);

    void startMonitorFluency(String str, Map<String, Object> map);

    void stopMonitorFluency(String str, Map<String, Object> map);

    void updatePowerReportExtra(String str, String str2);
}
