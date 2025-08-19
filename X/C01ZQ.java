package X;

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

/* renamed from: X.01ZQ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01ZQ {
    public static final List<Object> LIZ(JSONArray toList) throws JSONException {
        Intrinsics.checkNotNullParameter(toList, "$this$toList");
        ArrayList arrayList = new ArrayList();
        int length = toList.length();
        for (int i = 0; i < length; i++) {
            try {
                Object value = toList.get(i);
                if (value instanceof JSONArray) {
                    value = LIZ((JSONArray) value);
                } else if (value instanceof JSONObject) {
                    value = LIZIZ((JSONObject) value);
                }
                Intrinsics.checkNotNullExpressionValue(value, "value");
                arrayList.add(value);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.a.loki_api.ut.JSONUtilsKt", "tli", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return arrayList;
    }

    public static final Map<String, Object> LIZIZ(JSONObject toMap) throws JSONException {
        Intrinsics.checkNotNullParameter(toMap, "$this$toMap");
        HashMap map = new HashMap();
        Iterator<String> itKeys = toMap.keys();
        while (itKeys.hasNext()) {
            try {
                String key = itKeys.next();
                Object value = toMap.get(key);
                if (value instanceof JSONArray) {
                    value = LIZ((JSONArray) value);
                } else if (value instanceof JSONObject) {
                    value = LIZIZ((JSONObject) value);
                }
                Intrinsics.checkNotNullExpressionValue(key, "key");
                Intrinsics.checkNotNullExpressionValue(value, "value");
                map.put(key, value);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.a.loki_api.ut.JSONUtilsKt", "tma", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return map;
    }
}
