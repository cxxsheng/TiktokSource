package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.02Fp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C600202Fp {
    public static Map LIZJ(String str) {
        if (str == null) {
            return null;
        }
        try {
            return LIZIZ(new JSONObject(str));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ent3.mob.uti.sch12", "pajstr", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static List LIZ(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object objOpt = jSONArray.opt(i);
            if (objOpt instanceof Long) {
                arrayList.add(Long.valueOf(jSONArray.optLong(i)));
            } else if (objOpt instanceof Double) {
                arrayList.add(Double.valueOf(jSONArray.optDouble(i)));
            } else if (objOpt instanceof Integer) {
                arrayList.add(Integer.valueOf(JSONArrayProtectorUtils.getInt(jSONArray, i)));
            } else if (objOpt instanceof String) {
                arrayList.add(jSONArray.optString(i));
            } else if (objOpt instanceof JSONObject) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject, "optJSONObject(...)");
                arrayList.add(LIZIZ(jSONObjectOptJSONObject));
            } else if (objOpt instanceof JSONArray) {
                JSONArray jSONArrayOptJSONArray = jSONArray.optJSONArray(i);
                Intrinsics.checkNotNullExpressionValue(jSONArrayOptJSONArray, "optJSONArray(...)");
                arrayList.add(LIZ(jSONArrayOptJSONArray));
            } else if (objOpt instanceof Boolean) {
                arrayList.add(Boolean.valueOf(jSONArray.optBoolean(i)));
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public static Map LIZIZ(JSONObject jSONObject) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject.opt(next);
            if (objOpt instanceof Long) {
                Intrinsics.checkNotNull(next);
                linkedHashMap.put(next, Long.valueOf(jSONObject.optLong(next)));
            } else if (objOpt instanceof Double) {
                Intrinsics.checkNotNull(next);
                linkedHashMap.put(next, Double.valueOf(jSONObject.optDouble(next)));
            } else if (objOpt instanceof Integer) {
                Intrinsics.checkNotNull(next);
                linkedHashMap.put(next, Integer.valueOf(jSONObject.optInt(next)));
            } else if (objOpt instanceof String) {
                Intrinsics.checkNotNull(next);
                linkedHashMap.put(next, jSONObject.optString(next));
            } else {
                Object objLIZIZ = null;
                if (objOpt instanceof JSONObject) {
                    Intrinsics.checkNotNull(next);
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
                    if (jSONObjectOptJSONObject != null) {
                        objLIZIZ = LIZIZ(jSONObjectOptJSONObject);
                    }
                    linkedHashMap.put(next, objLIZIZ);
                } else if (objOpt instanceof JSONArray) {
                    Intrinsics.checkNotNull(next);
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(next);
                    if (jSONArrayOptJSONArray != null) {
                        objLIZIZ = LIZ(jSONArrayOptJSONArray);
                    }
                    linkedHashMap.put(next, objLIZIZ);
                } else if (objOpt instanceof Boolean) {
                    Intrinsics.checkNotNull(next);
                    linkedHashMap.put(next, Boolean.valueOf(jSONObject.optBoolean(next)));
                } else {
                    Intrinsics.checkNotNull(next);
                    linkedHashMap.put(next, null);
                }
            }
        }
        return linkedHashMap;
    }
}
