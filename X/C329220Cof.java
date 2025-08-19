package X;

import com.bytedance.android.ecom.arch.slice.template.JsonTemplate;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Cof, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C329220Cof {
    @JvmStatic
    public static String LIZIZ(JsonReader jsonReader) {
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        return jsonReader.nextString();
    }

    @JvmStatic
    public static void LIZ(HashMap map, HashMap map2) {
        if (map != null) {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                JsonTemplate.Companion companion = JsonTemplate.Companion;
                String str = (String) entry.getKey();
                companion.getClass();
                if (JsonTemplate.Companion.LIZIZ(str)) {
                    Object value = entry.getValue();
                    if (!(value instanceof String)) {
                        value = null;
                    }
                    String str2 = (String) value;
                    if (str2 != null && str2.length() != 0) {
                        map2.put(JsonTemplate.Companion.LJ((String) entry.getKey()), str2);
                    }
                    it.remove();
                }
            }
        }
    }
}
