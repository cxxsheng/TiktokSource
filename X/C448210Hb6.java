package X;

import com.bytedance.common.push.BaseJson;
import org.json.JSONObject;

/* renamed from: X.0Hb6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C448210Hb6 extends BaseJson {
    public final boolean a;
    public final int b;
    public final int c;

    public C448210Hb6() {
        this.b = 5;
        this.c = 5000;
    }

    public C448210Hb6(JSONObject jSONObject) {
        if (jSONObject == null) {
            this.a = false;
            this.b = 5;
            this.c = 5000;
        } else {
            this.a = jSONObject.optBoolean("enable_client_intelligence_local_push", false);
            this.b = jSONObject.optInt("max_try_pull_times", 5);
            this.c = jSONObject.optInt("check_client_feature_interval_in_mill", 5000);
        }
    }
}
