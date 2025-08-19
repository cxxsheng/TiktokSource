package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pnH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1529440pnH {
    public JSONObject LIZ;

    public final void LIZ(Object obj, String str) throws JSONException {
        if (obj != null) {
            try {
                if (this.LIZ == null) {
                    this.LIZ = new JSONObject();
                }
                JSONObject jSONObject = this.LIZ;
                if (jSONObject != null) {
                    jSONObject.put(str, obj);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.int1.gam.ba.mon.par22", "kv", "org/json/JSONException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ParamsBuilder kv error:");
                sb.append(e.getMessage());
                C1501000p3P.LIZIZ("interactive_monitor", StringBuilderCache.release(sb), null);
            }
        }
    }
}
