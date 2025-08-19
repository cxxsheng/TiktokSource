package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.02JM, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02JM {
    public static final HashMap<String, String> LIZIZ(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        C02JN c02jn = new C02JN(jSONObject);
        HashMap<String, String> map = new HashMap<>();
        Iterator<String> it = c02jn.iterator();
        while (it.hasNext()) {
            String next = it.next();
            map.put(next, String.valueOf(jSONObject.opt(next)));
        }
        return map;
    }

    public static final Map<String, String> LIZ(String str) {
        JsonElement jsonElement;
        JsonObject asJsonObject;
        JsonElement value;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str == null) {
            return linkedHashMap;
        }
        try {
            jsonElement = new JsonParser().parse(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.DataUtilsKt", "json2StringMap", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (jsonElement == null || (asJsonObject = jsonElement.getAsJsonObject()) == null) {
            return linkedHashMap;
        }
        for (Map.Entry<String, JsonElement> entry : asJsonObject.entrySet()) {
            String key = entry.getKey();
            if (key != null && (value = entry.getValue()) != null) {
                if (value.isJsonPrimitive()) {
                    linkedHashMap.put(key, value.getAsString());
                } else {
                    linkedHashMap.put(key, value.toString());
                }
            }
        }
        return linkedHashMap;
    }
}
