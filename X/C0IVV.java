package X;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0IVV, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IVV {
    public final Map<String, JSONObject> LIZ = new ConcurrentHashMap();
    public volatile JSONArray LIZIZ;
    public volatile JSONObject LIZJ;

    public final void LIZ(JSONArray jSONArray) {
        if (jSONArray == null) {
            BdpLogger.w("_MG_Data.options", "initLaunchOptions null appLaunchOptions. ");
            return;
        }
        if (String.valueOf(jSONArray).equals(String.valueOf(this.LIZIZ))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initLaunchOptions needn't update: ");
            sb.append(jSONArray);
            BdpLogger.i("_MG_Data.options", StringBuilderCache.release(sb));
            return;
        }
        this.LIZIZ = jSONArray;
        ((ConcurrentHashMap) this.LIZ).clear();
        if (jSONArray.length() == 0) {
            BdpLogger.i("_MG_Data.options", "initLaunchOptions clear appLaunchOptions. ");
            return;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null && !TextUtils.isEmpty(jSONObjectOptJSONObject.optString("appId"))) {
                ((ConcurrentHashMap) this.LIZ).put(jSONObjectOptJSONObject.optString("appId"), jSONObjectOptJSONObject);
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("initLaunchOptions updated appLaunchOptions: ");
        sb2.append(this.LIZIZ);
        BdpLogger.i("_MG_Data.options", StringBuilderCache.release(sb2));
    }
}
