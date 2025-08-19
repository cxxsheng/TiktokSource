package X;

import android.text.TextUtils;
import android.util.ArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Ayq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C284570Ayq {
    public final JSONObject LIZ;
    public final Map<String, Object> LIZIZ;

    public final String toString() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LIZ());
    }

    public C284570Ayq() {
        this.LIZIZ = new ArrayMap();
        this.LIZ = new JSONObject();
    }

    public final JSONObject LIZ() {
        try {
            for (Map.Entry<String, Object> entry : this.LIZIZ.entrySet()) {
                this.LIZ.put(entry.getKey(), entry.getValue());
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.lot3.ut.JsonBuilder", "bu", "org/json/JSONException", ProfileManager.VERSION);
        }
        return this.LIZ;
    }

    public C284570Ayq(JSONObject jSONObject) {
        this.LIZIZ = new ArrayMap();
        if (jSONObject == null) {
            this.LIZ = new JSONObject();
        } else {
            this.LIZ = jSONObject;
        }
    }

    public C284570Ayq(String str) {
        this.LIZIZ = new ArrayMap();
        try {
            if (TextUtils.isEmpty(str)) {
                this.LIZ = new JSONObject();
            } else {
                this.LIZ = new JSONObject(str);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.lot3.ut.JsonBuilder", "<i", "org/json/JSONException", ProfileManager.VERSION);
            this.LIZ = new JSONObject();
        }
    }
}
