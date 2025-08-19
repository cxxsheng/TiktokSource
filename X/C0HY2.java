package X;

import com.bytedance.common.push.BaseJson;
import org.json.JSONObject;

/* renamed from: X.0HY2, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0HY2 extends BaseJson {
    public final long a;
    public boolean b;

    public C0HY2() {
    }

    public C0HY2(JSONObject jSONObject) {
        this.a = jSONObject.optLong("last_alive_time");
        this.b = jSONObject.optBoolean("last_is_fore_ground");
    }
}
