package X;

import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.lvideo.EntEntityBlockType;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.09Hh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2388209Hh {
    public static final C2388209Hh LIZ = new C2388209Hh();

    public static boolean LIZJ(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                return jSONObject.optBoolean("has_more");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.new5.ut.JsonUtils", "gboo", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return false;
            }
        }
        return false;
    }

    public static JSONObject LIZ(JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        try {
            String string = jsonObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return new JSONObject(string);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.new5.ut.JsonUtils", "con1tjsonob", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return new JSONObject();
        }
    }

    public static boolean LJII(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        try {
            if (JSONObjectProtectorUtils.getInt(jSONObject, "block_type") == EntEntityBlockType.GUIDE.getValue()) {
                return true;
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.new5.ut.JsonUtils", "isGuideBlockData", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean LJIIIIZZ(JSONObject jSONObject) {
        List<Object> list;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (LIZLLL(jSONObject, "block_type") == EntEntityBlockType.HISTORY.getValue()) {
            JSONArray jSONArrayLJ = LJ(jSONObject, "item_list");
            if (jSONArrayLJ != null) {
                list = BtmExtKt.toList(jSONArrayLJ);
            } else {
                list = null;
            }
            if (!C410370FwG.LIZ(list)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static int LIZLLL(JSONObject jSONObject, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (jSONObject != null) {
            try {
                return jSONObject.optInt(key);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.new5.ut.JsonUtils", "gint3", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return 0;
            }
        }
        return 0;
    }

    public static JSONArray LJ(JSONObject jSONObject, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (jSONObject != null) {
            try {
                return jSONObject.optJSONArray(key);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.new5.ut.JsonUtils", "gjsonar", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    public static JSONObject LJFF(JSONObject jSONObject, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (jSONObject != null) {
            try {
                return jSONObject.optJSONObject(key);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.new5.ut.JsonUtils", "gjsonob", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    public static String LJI(JSONObject jSONObject, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (jSONObject != null) {
            try {
                return jSONObject.optString(key);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.new5.ut.JsonUtils", "gstr", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    public static void LIZIZ(JSONArray jSONArray, Function1 predicate) {
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        JSONArray jSONArray2 = new JSONArray();
        try {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                Object obj = jSONArray.get(i);
                Intrinsics.checkNotNull(obj);
                if (!((Boolean) predicate.invoke(obj)).booleanValue()) {
                    jSONArray2.put(obj);
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.new5.ut.JsonUtils", "filterNot", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        jSONArray2.length();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v5, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r7v7 */
    public static String LJIIIZ(int i, List list, JSONObject jSONObject) {
        Object next;
        List<Map> list2;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((Map) next).get(Integer.valueOf(i)) != null) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Map map = (Map) next;
            if (map != null && (list2 = (List) map.get(Integer.valueOf(i))) != null) {
                for (Map map2 : list2) {
                    if (Intrinsics.areEqual(CollectionsKt___CollectionsKt.first(map2.values()), "map")) {
                        C2388209Hh c2388209Hh = LIZ;
                        if (jSONObject instanceof JSONObject) {
                            jSONObject2 = (JSONObject) jSONObject;
                        } else {
                            jSONObject2 = null;
                        }
                        String str = (String) CollectionsKt___CollectionsKt.first(map2.keySet());
                        c2388209Hh.getClass();
                        jSONObject = LJFF(jSONObject2, str);
                    } else {
                        C2388209Hh c2388209Hh2 = LIZ;
                        if (jSONObject instanceof JSONObject) {
                            jSONObject3 = (JSONObject) jSONObject;
                        } else {
                            jSONObject3 = null;
                        }
                        String str2 = (String) CollectionsKt___CollectionsKt.first(map2.keySet());
                        c2388209Hh2.getClass();
                        jSONObject = LJI(jSONObject3, str2);
                    }
                }
            }
        }
        return String.valueOf((Object) jSONObject);
    }
}
