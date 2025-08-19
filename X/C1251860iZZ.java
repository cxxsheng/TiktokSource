package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Array;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0iZZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1251860iZZ {
    public Map<String, int[][]> LIZ = new HashMap();
    public String LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v3, types: [int[][]] */
    public static C1251860iZZ LIZ(String str) throws IllegalArgumentException, NegativeArraySizeException {
        JSONObject jSONObject;
        JSONArray jSONArrayOptJSONArray;
        C1251860iZZ c1251860iZZ = new C1251860iZZ();
        if (!TextUtils.isEmpty(str)) {
            try {
                jSONObject = new JSONObject(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.mo.TimePeriodFirstShowModel", "fj", "java/lang/Exception", ProfileManager.VERSION);
                jSONObject = new JSONObject();
            }
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!TextUtils.isEmpty(next) && (jSONArrayOptJSONArray = jSONObject.optJSONArray(next)) != null) {
                    Class cls = Integer.TYPE;
                    ?? NewInstance = Array.newInstance((Class<?>) cls, 0, 0);
                    if (jSONArrayOptJSONArray.length() > 0) {
                        NewInstance = (int[][]) Array.newInstance((Class<?>) cls, jSONArrayOptJSONArray.length(), 2);
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            JSONArray jSONArrayOptJSONArray2 = jSONArrayOptJSONArray.optJSONArray(i);
                            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() >= 2) {
                                int i2 = 0;
                                do {
                                    NewInstance[i][i2] = jSONArrayOptJSONArray2.optInt(i2);
                                    i2++;
                                } while (i2 < 2);
                            }
                        }
                    }
                    map.put(next, NewInstance);
                }
            }
            c1251860iZZ.LIZ = map;
            c1251860iZZ.LIZIZ = str;
        }
        return c1251860iZZ;
    }
}
