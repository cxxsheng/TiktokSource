package X;

import com.bytedance.android.ec.sdk.helper.ECEventService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0O65, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O65 {
    public static void LIZ(String eventName, Map map) throws JSONException {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        ECEventService eCEventService = ECEventService.INSTANCE;
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
        }
        eCEventService.logV3(eventName, jSONObject);
    }
}
