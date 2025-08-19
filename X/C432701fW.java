package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.01fW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C432701fW {
    public final Set<String> LIZ;
    public final Set<String> LIZIZ;
    public final Map<String, String> LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonEventConfig{sampledService=");
        sb.append(this.LIZ);
        sb.append(", sampledLogType=");
        sb.append(this.LIZIZ);
        sb.append(", sampledCustomLogType=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ(String str, JSONObject jSONObject) throws JSONException {
        Map<String, String> map;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        boolean zContains = this.LIZIZ.contains(str);
        if (zContains && (map = this.LIZJ) != null && jSONObject != null && map.containsKey(str)) {
            String str2 = this.LIZJ.get(str);
            if (TextUtils.isEmpty(str2)) {
                return true;
            }
            try {
                JSONObject jSONObject2 = new JSONObject(str2);
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object obj = jSONObject2.get(next);
                    if (next.startsWith("$.data.")) {
                        String[] strArrSplit = next.replace("$.data.", "").split("\\.");
                        Object objOpt = jSONObject;
                        int i = 0;
                        boolean z = false;
                        while (true) {
                            if (i < strArrSplit.length) {
                                if (objOpt != null) {
                                    if (objOpt instanceof JSONObject) {
                                        objOpt = ((JSONObject) objOpt).opt(strArrSplit[i]);
                                    } else {
                                        z = true;
                                    }
                                    i++;
                                }
                            } else if (!z && objOpt != null && (obj instanceof JSONObject) && ((JSONObject) obj).optInt(objOpt.toString(), 1) != 1) {
                                return false;
                            }
                        }
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.apm6.commonevent.con1.CommonEventConfig", "isSampledLogType", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return zContains;
    }

    public C432701fW(Set<String> set, Set<String> set2, Map<String, String> map) {
        this.LIZ = set;
        this.LIZIZ = set2;
        this.LIZJ = map;
    }
}
