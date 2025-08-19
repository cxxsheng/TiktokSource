package X;

import com.bytedance.android.ec.core.monitor.ECMonitorService;
import com.bytedance.android.window.shop.home.ECWindowParam;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0DvU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C358930DvU {
    public final ConcurrentHashMap<String, String> LIZ;

    public C358930DvU(ConcurrentHashMap<String, String> commonParams) {
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        this.LIZ = commonParams;
    }

    public final void LIZIZ(JSONObject jSONObject) {
        for (Map.Entry<String, String> entry : this.LIZ.entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
    }

    public final void LIZ(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ.put(key, value);
    }

    public static void LIZJ(C358930DvU c358930DvU, String eventName, ECWindowParam eCWindowParam, JSONObject jSONObject, JSONObject jSONObject2, int i) {
        if ((i & 4) != 0) {
            jSONObject = null;
        }
        if ((i & 8) != 0) {
            jSONObject2 = null;
        }
        c358930DvU.getClass();
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        ECMonitorService.Companion companion = ECMonitorService.Companion;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        c358930DvU.LIZIZ(jSONObject);
        companion.monitorEvent(eventName, jSONObject, jSONObject2, null);
    }
}
