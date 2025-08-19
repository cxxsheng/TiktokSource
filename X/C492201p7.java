package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.01p7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C492201p7 {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZIZ(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object value = jSONArray.get(i);
            if (value instanceof JSONObject) {
                Intrinsics.checkNotNullExpressionValue(value, "value");
                value = LIZJ((JSONObject) value);
            } else if (value instanceof JSONArray) {
                Intrinsics.checkNotNullExpressionValue(value, "value");
                value = LIZIZ((JSONArray) value);
            }
            Intrinsics.checkNotNullExpressionValue(value, "when (value) {\n         …se -> value\n            }");
            arrayList.add(value);
        }
        return arrayList;
    }

    public static Map LIZJ(JSONObject jSONObject) throws JSONException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            Object value = jSONObject.get(key);
            Intrinsics.checkNotNullExpressionValue(key, "key");
            if (value instanceof JSONObject) {
                Intrinsics.checkNotNullExpressionValue(value, "value");
                value = LIZJ((JSONObject) value);
            } else if (value instanceof JSONArray) {
                Intrinsics.checkNotNullExpressionValue(value, "value");
                value = LIZIZ((JSONArray) value);
            }
            Intrinsics.checkNotNullExpressionValue(value, "when (value) {\n         …se -> value\n            }");
            linkedHashMap.put(key, value);
        }
        return linkedHashMap;
    }

    public static Long LIZ(String key, JSONObject jsonObj) {
        long j;
        Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
        Intrinsics.checkNotNullParameter(key, "key");
        Object objOpt = jsonObj.opt(key);
        if (objOpt instanceof Boolean) {
            if (((Boolean) objOpt).booleanValue()) {
                j = 1;
            } else {
                j = 0;
            }
            return Long.valueOf(j);
        }
        try {
            return Long.valueOf(JSONObjectProtectorUtils.getLong(jsonObj, key));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sal1.bdfoundation.JSONImpl", "glon", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
