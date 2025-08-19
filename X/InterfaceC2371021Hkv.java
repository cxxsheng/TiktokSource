package X;

import com.google.gson.JsonObject;
import org.json.JSONObject;

/* renamed from: X.1Hkv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public interface InterfaceC2371021Hkv {
    void clearData(String[] strArr);

    String getDid();

    String getUid();

    boolean isAppForeground();

    void loge(String str, String str2, int i);

    void loge(String str, String str2, Throwable th, int i);

    void logi(String str, String str2, int i);

    void report(String str, JSONObject jSONObject);

    void reportException(int i, Throwable th);

    void reportStack(String str, String str2, String str3, String str4);

    void rollBackABAndSettings(JsonObject jsonObject, long j, boolean z);
}
