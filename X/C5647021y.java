package X;

import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.021y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5647021y {
    public static final List<Object> LIZ(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            try {
                Object objLIZIZ = jSONArray.get(i);
                if (objLIZIZ instanceof JSONArray) {
                    objLIZIZ = LIZ((JSONArray) objLIZIZ);
                } else if (objLIZIZ instanceof JSONObject) {
                    objLIZIZ = LIZIZ((JSONObject) objLIZIZ);
                } else if (jSONArray.isNull(i)) {
                    objLIZIZ = null;
                }
                arrayList.add(objLIZIZ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sk.par2.sc.sku4", "toblifosku", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e.toString());
            }
        }
        return arrayList;
    }

    public static final Map<String, Object> LIZIZ(JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            try {
                String next = itKeys.next();
                Object objLIZIZ = jSONObject.get(next);
                if (objLIZIZ instanceof JSONArray) {
                    objLIZIZ = LIZ((JSONArray) objLIZIZ);
                } else if (objLIZIZ instanceof JSONObject) {
                    objLIZIZ = LIZIZ((JSONObject) objLIZIZ);
                } else if (jSONObject.isNull(next)) {
                    objLIZIZ = null;
                }
                map.put(next, objLIZIZ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sk.par2.sc.sku4", "tobmafosku", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e.toString());
            }
        }
        return map;
    }
}
