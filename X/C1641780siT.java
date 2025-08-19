package X;

import com.bytedance.android.livesdk.revenue.monitor.EventModule;
import com.bytedance.android.livesdk.revenue.monitor.EventType;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0siT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1641780siT {
    public final JSONObject LIZ;
    public final JSONObject LIZIZ;
    public String LIZJ;
    public String LIZLLL;

    public final void LIZ(EventModule eventModule) {
        Intrinsics.checkNotNullParameter(eventModule, "eventModule");
        this.LIZLLL = eventModule.getValue();
    }

    public final void LIZIZ(EventType eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZJ = eventType.getValue();
    }

    public final void LIZJ(int i) throws JSONException {
        this.LIZIZ.put("status", String.valueOf(i));
    }

    public C1641780siT(JSONObject extra, JSONObject metric) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(metric, "metric");
        this.LIZ = extra;
        this.LIZIZ = metric;
        this.LIZJ = "bussiness_api_call";
        this.LIZLLL = "revenue";
    }
}
