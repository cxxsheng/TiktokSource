package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1F6D, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F6D {
    public static JSONObject LIZLLL() {
        return new JSONObject();
    }

    public static boolean LJIIJJI(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        return obj instanceof JSONObject;
    }

    public static String LIZ(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jsonObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "jsonObject.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public static Map LIZIZ(JSONObject jsonObj) {
        Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
        return C492201p7.LIZJ(jsonObj);
    }

    public static String LIZJ(Map jsonMap) {
        Intrinsics.checkNotNullParameter(jsonMap, "jsonMap");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(MapsKt__MapsKt.toMap(jsonMap)));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject(jsonMap.toMap()).toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public static JSONObject LJ(String jsonString) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        try {
            return new JSONObject(jsonString);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sal1.bdfoundation.JSONImpl", "cjsonob", "java/lang/Exception", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    public static ArrayList LJIIIIZZ(JSONObject jsonObj) {
        Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
        ArrayList arrayList = new ArrayList();
        Iterator<String> itKeys = jsonObj.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "jsonObj.keys()");
        while (itKeys.hasNext()) {
            String it = itKeys.next();
            Intrinsics.checkNotNullExpressionValue(it, "it");
            arrayList.add(it);
        }
        return arrayList;
    }

    public static JSONObject LJII(JSONObject jsonObj, String key) {
        Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
        Intrinsics.checkNotNullParameter(key, "key");
        return jsonObj.optJSONObject(key);
    }

    public static String LJIIJ(JSONObject jsonObj, String key) {
        Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
        Intrinsics.checkNotNullParameter(key, "key");
        String strOptString = jsonObj.optString(key, "");
        Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObj.optString(key, defaultValue)");
        return strOptString;
    }

    public static JSONObject LJI(String key, JSONObject jsonObj, JSONObject defaultValue) {
        Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        JSONObject jSONObjectOptJSONObject = jsonObj.optJSONObject(key);
        if (jSONObjectOptJSONObject != null) {
            return jSONObjectOptJSONObject;
        }
        return defaultValue;
    }

    public static long LJIIIZ(long j, String key, JSONObject jsonObj) {
        Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
        Intrinsics.checkNotNullParameter(key, "key");
        Long lLIZ = C492201p7.LIZ(key, jsonObj);
        if (lLIZ != null) {
            return lLIZ.longValue();
        }
        return j;
    }

    public static void LJIIL(String key, Object value, JSONObject jsonObj) {
        Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        jsonObj.put(key, value);
    }

    public static int LJFF(JSONObject jsonObj, String key, int i) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
        Intrinsics.checkNotNullParameter(key, "key");
        Object objOpt = jsonObj.opt(key);
        if (objOpt instanceof Boolean) {
            numValueOf = Integer.valueOf(((Boolean) objOpt).booleanValue() ? 1 : 0);
        } else {
            try {
                numValueOf = Integer.valueOf(JSONObjectProtectorUtils.getInt(jsonObj, key));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sal1.bdfoundation.JSONImpl", "gint3", "java/lang/Exception", ProfileManager.VERSION);
                return i;
            }
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return i;
    }
}
