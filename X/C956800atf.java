package X;

import com.GlobalProxyLancet;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0atf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C956800atf {
    public final Map<String, String> LIZ = new HashMap();

    public final void LIZ(JSONObject jSONObject) {
        ((HashMap) this.LIZ).put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
    }

    public final void LIZIZ(Map map) {
        if (map != null && !map.isEmpty()) {
            ((HashMap) this.LIZ).putAll(map);
        }
    }
}
