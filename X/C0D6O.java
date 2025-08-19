package X;

import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0D6O, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D6O {
    public static final Map<String, Object> LIZ(JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            try {
                String next = itKeys.next();
                Object objLIZ = jSONObject.get(next);
                if (objLIZ instanceof JSONArray) {
                    objLIZ = BtmExtKt.toList((JSONArray) objLIZ);
                } else if (objLIZ instanceof JSONObject) {
                    objLIZ = LIZ((JSONObject) objLIZ);
                }
                map.put(next, objLIZ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ord1.com.ut.ord35", "tobma", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e.toString());
            }
        }
        return map;
    }
}
