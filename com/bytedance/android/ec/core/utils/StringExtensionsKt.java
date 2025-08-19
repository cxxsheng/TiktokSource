package com.bytedance.android.ec.core.utils;

import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class StringExtensionsKt {
    public static final ArrayList<String> LIZJ(JSONArray jSONArray) {
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        ArrayList<String> arrayList = new ArrayList<>();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            arrayList.add(JSONArrayProtectorUtils.getString(jSONArray, i));
        }
        return arrayList;
    }

    public static final JSONArray toJSONArrayOrNull(String str) {
        try {
            if (StringUtilKt.isNotNullOrEmpty(str)) {
                return new JSONArray(str);
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.ut.StringExtensionsKt", "toJSONArrayOrNull", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e, "jsonArray_format_error");
            return null;
        }
    }

    public static final JSONObject toJSONObjectOrNull(String str) {
        try {
            if (StringUtilKt.isNotNullOrEmpty(str)) {
                return new JSONObject(str);
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.ut.StringExtensionsKt", "tjsonobornu", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e, "json_format_error");
            return null;
        }
    }

    public static final JSONObject LIZ(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        try {
            return new JSONObject(GsonHelper.get().toJson(obj));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.ut.StringExtensionsKt", "AnyToJSONObject", "java/lang/Exception", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    public static final List<Object> LIZLLL(JSONArray jSONArray) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object map = jSONArray.get(i);
            if (map instanceof JSONArray) {
                map = BtmExtKt.toList((JSONArray) map);
            } else if (map instanceof JSONObject) {
                map = toMap((JSONObject) map);
            }
            Intrinsics.checkNotNull(map);
            arrayList.add(map);
        }
        return arrayList;
    }

    public static final List<Object> LJ(JSONArray jSONArray) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object objLJFF = jSONArray.get(i);
            if (objLJFF instanceof JSONArray) {
                objLJFF = BtmExtKt.toList((JSONArray) objLJFF);
            } else if (objLJFF instanceof JSONObject) {
                objLJFF = LJFF((JSONObject) objLJFF);
            }
            Intrinsics.checkNotNull(objLJFF);
            arrayList.add(objLJFF);
        }
        return arrayList;
    }

    public static final JSONObject toJSONObject(String str) {
        try {
            if (StringUtilKt.isNotNullOrEmpty(str)) {
                return new JSONObject(str);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.ut.StringExtensionsKt", "tjsonob", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e, "json_format_error");
        }
        return new JSONObject();
    }

    public static final Map<String, String> toMap(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                linkedHashMap.put(next, jSONObject.optString(next));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.ut.StringExtensionsKt", "tma", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e.toString());
        }
        return linkedHashMap;
    }

    public static final Map<String, Object> LJFF(JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            try {
                String next = itKeys.next();
                Object objLJFF = jSONObject.get(next);
                if (objLJFF instanceof JSONArray) {
                    objLJFF = BtmExtKt.toList((JSONArray) objLJFF);
                } else if (objLJFF instanceof JSONObject) {
                    objLJFF = LJFF((JSONObject) objLJFF);
                }
                map.put(next, objLJFF);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ut.StringExtensionsKt", "tobma", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e.toString());
            }
        }
        return map;
    }

    public static final void LIZIZ(JSONObject jSONObject, JSONObject json) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(json, "json");
        Iterator<String> itKeys = json.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            jSONObject.put(next, json.opt(next));
        }
    }

    public static final JSONObject putJSONString(JSONObject jSONObject, String str) throws JSONException {
        JSONObject jSONObjectOrNull;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (str != null && (!StringsKt__StringsKt.isBlank(str)) && !StringsKt__StringsJVMKt.equals(str, "null", true) && (jSONObjectOrNull = toJSONObjectOrNull(str)) != null) {
            Iterator<String> itKeys = jSONObjectOrNull.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.put(next, jSONObjectOrNull.opt(next));
            }
        }
        return jSONObject;
    }

    public static final String putJSONValue(String str, Map<String, String> map) throws JSONException {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(map, "map");
        if (str == null || (jSONObject = toJSONObjectOrNull(str)) == null) {
            jSONObject = new JSONObject();
        }
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }
}
