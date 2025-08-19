package X;

import android.text.TextUtils;
import android.util.ArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IhK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C477550IhK {
    public final JSONObject LIZ;
    public final Map<String, Object> LIZIZ;

    public final String toString() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LIZ());
    }

    public C477550IhK() {
        this.LIZIZ = new ArrayMap();
        this.LIZ = new JSONObject();
    }

    public final JSONObject LIZ() throws JSONException {
        try {
            for (Map.Entry<String, Object> entry : this.LIZIZ.entrySet()) {
                this.LIZ.put(entry.getKey(), entry.getValue());
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.uti.JsonBuilder", "bu", "org/json/JSONException", ProfileManager.VERSION);
            AppBrandLogger.stacktrace(6, "JsonBuilder", e.getStackTrace());
        }
        return this.LIZ;
    }

    public C477550IhK(JSONObject jSONObject) {
        this.LIZIZ = new ArrayMap();
        if (jSONObject == null) {
            this.LIZ = new JSONObject();
        } else {
            this.LIZ = jSONObject;
        }
    }

    public C477550IhK(String str) {
        this.LIZIZ = new ArrayMap();
        try {
            if (TextUtils.isEmpty(str)) {
                this.LIZ = new JSONObject();
            } else {
                this.LIZ = new JSONObject(str);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.uti.JsonBuilder", "<i", "org/json/JSONException", ProfileManager.VERSION);
            AppBrandLogger.stacktrace(6, "JsonBuilder", e.getStackTrace());
            this.LIZ = new JSONObject();
        }
    }

    public final void LIZIZ(Object obj, String str) {
        ((ArrayMap) this.LIZIZ).put(str, obj);
    }
}
