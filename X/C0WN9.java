package X;

import java.util.Map;

/* renamed from: X.0WN9, reason: invalid class name */
/* loaded from: classes14.dex */
public interface C0WN9 {
    Map<String, String> frameSign(String str, int i);

    Map<String, String> getFeatureHash(String str, byte[] bArr);

    Map<String, String> getReportRaw(String str, int i, Map<String, String> map);

    String getToken();

    void postEventMessage(C442320HFz c442320HFz);

    void report(String str, String str2);

    void setBDDeviceID(String str);

    void setCollectMode(int i);

    void setCustomInfo(Map<String, String> map, boolean z);

    void setDeviceID(String str);

    void setInstallID(String str);

    void setMsSettingConfig(String str);

    void setSessionID(String str);
}
