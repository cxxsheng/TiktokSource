package X;

import android.content.Context;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pX7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1519420pX7 {
    public final Map<String, Object> LIZ;
    public boolean LIZIZ;
    public final String LIZJ;
    public final Context LIZLLL;

    public final void LIZJ() {
        IAppLogDepend iAppLogDepend;
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : ((LinkedHashMap) this.LIZ).entrySet()) {
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
        IAppLogDepend iAppLogDepend2 = C1544500qBZ.LIZIZ;
        if (iAppLogDepend2 != null) {
            iAppLogDepend2.onEventV3Json(this.LIZJ, jSONObject);
        }
        if (this.LIZIZ && (iAppLogDepend = C1544500qBZ.LIZIZ) != null) {
            iAppLogDepend.onEventV1(this.LIZLLL, "loki_ad", null, this.LIZJ, null, 0L, jSONObject);
        }
    }

    public final void LIZIZ(Map map) {
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                LIZ(entry.getValue(), (String) entry.getKey());
            }
        }
    }

    public final void LIZ(Object value, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ.put(key, value);
    }

    public C1519420pX7(String eventName, Context context) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZJ = eventName;
        this.LIZLLL = context;
        this.LIZ = new LinkedHashMap();
    }
}
