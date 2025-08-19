package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.01xZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C544601xZ {
    public static List LIZIZ(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object obj = jSONArray.get(i);
            if (obj instanceof JSONArray) {
                arrayList.add(LIZIZ((JSONArray) obj));
            } else if (obj instanceof JSONObject) {
                arrayList.add(LIZJ((JSONObject) obj));
            } else {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static Map LIZJ(JSONObject jSONObject) throws JSONException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject.get(next);
            if (obj instanceof JSONArray) {
                linkedHashMap.put(next, LIZIZ((JSONArray) obj));
            } else if (obj instanceof JSONObject) {
                linkedHashMap.put(next, LIZJ((JSONObject) obj));
            } else {
                linkedHashMap.put(next, obj);
            }
        }
        return linkedHashMap;
    }

    @JvmStatic
    public static final void LIZ(String str, EventMapBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            try {
                String strDecode = Uri.decode(str);
                Intrinsics.checkNotNullExpressionValue(strDecode, "decode(...)");
                str = strDecode;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pa.fee102", "aptra8p", "java/lang/Exception", ProfileManager.VERSION);
            }
            try {
                for (Map.Entry entry : ((LinkedHashMap) LIZJ(new JSONObject(str))).entrySet()) {
                    String str2 = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (value != null) {
                        if (value instanceof String) {
                            builder.appendParam(str2, (String) value);
                        } else {
                            builder.appendParam(str2, value);
                        }
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pa.fee102", "aptra8p", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
