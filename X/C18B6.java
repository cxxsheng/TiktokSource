package X;

import com.bytedance.aweme.smart_client_api.SmartClientManager;
import org.json.JSONObject;

/* renamed from: X.18B6, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18B6 {
    public static final C18B6 LIZ = new C18B6();

    public final void onAppLogEvent(String str, JSONObject jSONObject) {
        SmartClientManager.INSTANCE.onAppLogEvent(str, jSONObject);
    }
}
