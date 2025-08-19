package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0IUo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471590IUo {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZ(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        try {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                if (!(jSONArray.get(i) instanceof Float) && !(jSONArray.get(i) instanceof Double)) {
                    if (jSONArray.get(i) instanceof Number) {
                        arrayList.add(jSONArray.get(i));
                    } else if (jSONArray.get(i) instanceof String) {
                        arrayList.add(jSONArray.get(i));
                    } else if (jSONArray.get(i) instanceof Boolean) {
                        arrayList.add(jSONArray.get(i));
                    } else if (jSONArray.get(i) instanceof JSONObject) {
                        JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                        Intrinsics.checkNotNullExpressionValue(jSONObject, "jsonArray.getJSONObject(i)");
                        arrayList.add(LIZIZ(jSONObject));
                    } else if (jSONArray.get(i) instanceof JSONArray) {
                        JSONArray jSONArray2 = JSONArrayProtectorUtils.getJSONArray(jSONArray, i);
                        Intrinsics.checkNotNullExpressionValue(jSONArray2, "jsonArray.getJSONArray(i)");
                        arrayList.add(LIZ(jSONArray2));
                    } else {
                        arrayList.add(null);
                    }
                } else {
                    arrayList.add(jSONArray.get(i));
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.bdl1.uti.JSONMapUtil", "jsonToArray", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return arrayList;
    }

    public static Map LIZIZ(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            Iterator<String> itKeys = jsonObject.keys();
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                if (!(jsonObject.get(key) instanceof Float) && !(jsonObject.get(key) instanceof Double)) {
                    if (jsonObject.get(key) instanceof Number) {
                        Intrinsics.checkNotNullExpressionValue(key, "key");
                        linkedHashMap.put(key, jsonObject.get(key));
                    } else if (jsonObject.get(key) instanceof String) {
                        Intrinsics.checkNotNullExpressionValue(key, "key");
                        linkedHashMap.put(key, jsonObject.get(key));
                    } else if (jsonObject.get(key) instanceof Boolean) {
                        Intrinsics.checkNotNullExpressionValue(key, "key");
                        linkedHashMap.put(key, jsonObject.get(key));
                    } else if (jsonObject.get(key) instanceof JSONObject) {
                        Intrinsics.checkNotNullExpressionValue(key, "key");
                        JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(jsonObject, key);
                        Intrinsics.checkNotNullExpressionValue(jSONObject, "jsonObject.getJSONObject(key)");
                        linkedHashMap.put(key, LIZIZ(jSONObject));
                    } else if (jsonObject.get(key) instanceof JSONArray) {
                        Intrinsics.checkNotNullExpressionValue(key, "key");
                        JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jsonObject, key);
                        Intrinsics.checkNotNullExpressionValue(jSONArray, "jsonObject.getJSONArray(key)");
                        linkedHashMap.put(key, LIZ(jSONArray));
                    } else {
                        Intrinsics.checkNotNullExpressionValue(key, "key");
                        linkedHashMap.put(key, null);
                    }
                } else {
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    linkedHashMap.put(key, jsonObject.get(key));
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.bdl1.uti.JSONMapUtil", "jtma", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return linkedHashMap;
    }
}
