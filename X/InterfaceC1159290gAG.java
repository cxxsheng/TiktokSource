package X;

import com.bytedance.ug.sdk.luckydog.service.ILuckyCatReportADLogResultCallback;
import com.bytedance.ug.sdk.luckydog.service.model.LuckyCatXReportADLogParams;
import org.json.JSONObject;

/* renamed from: X.0gAG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1159290gAG {
    void onALogEvent(int i, String str, String str2);

    void onAppLogEvent(String str, JSONObject jSONObject);

    void onMonitorEvent(C1158570g96 c1158570g96);

    void reportADLog(String str, LuckyCatXReportADLogParams luckyCatXReportADLogParams, ILuckyCatReportADLogResultCallback iLuckyCatReportADLogResultCallback);
}
