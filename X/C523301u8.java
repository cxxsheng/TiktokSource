package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.ExperimentManager;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.ies.abmock.ConfigItem;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.01u8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C523301u8 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ() {
        Set<String> setKeySet;
        Map<String, Object> map;
        Map<String, ConfigItem> mapLJIL = AnonymousClass0000.LJIL();
        Intrinsics.checkNotNullExpressionValue(mapLJIL, "getConfigWithOutPrecise(...)");
        JsonObject jsonObject = new JsonObject();
        for (Map.Entry entry : ((HashMap) mapLJIL).entrySet()) {
            LJFF(jsonObject, (String) entry.getKey(), LIZ((String) entry.getKey()));
        }
        if (ExperimentManager.LJ && (map = C2405081Iyl.LIZ) != null) {
            for (Map.Entry<String, Object> entry2 : map.entrySet()) {
                String key = entry2.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                LJFF(jsonObject, key, entry2.getValue());
            }
        }
        JsonObject jsonObjectLIZLLL = C02EM.LJ.LIZLLL();
        if (jsonObjectLIZLLL != null && (setKeySet = jsonObjectLIZLLL.keySet()) != null) {
            for (String str : setKeySet) {
                Intrinsics.checkNotNull(str);
                LJFF(jsonObject, str, C02EM.LJ.LJ(str));
            }
        }
        String string = jsonObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static Map LIZJ() {
        Set<String> setKeySet;
        Map<String, Object> map;
        Map<String, ConfigItem> mapLJIL = AnonymousClass0000.LJIL();
        Intrinsics.checkNotNullExpressionValue(mapLJIL, "getConfigWithOutPrecise(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((HashMap) mapLJIL).entrySet()) {
            linkedHashMap.put(entry.getKey(), LIZ((String) entry.getKey()));
        }
        if (ExperimentManager.LJ && (map = C2405081Iyl.LIZ) != null) {
            for (Map.Entry<String, Object> entry2 : map.entrySet()) {
                linkedHashMap.put(entry2.getKey(), entry2.getValue());
            }
        }
        JsonObject jsonObjectLIZLLL = C02EM.LJ.LIZLLL();
        if (jsonObjectLIZLLL != null && (setKeySet = jsonObjectLIZLLL.keySet()) != null) {
            for (String str : setKeySet) {
                linkedHashMap.put(str, C02EM.LJ.LJ(str));
            }
        }
        return linkedHashMap;
    }

    public static Object LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ConfigCenter.getInstance().getValueByKey(key, false);
    }

    public static Map LIZLLL(List keys) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        try {
            if (keys.isEmpty()) {
                return LIZJ();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = keys.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                linkedHashMap.put(str, LIZ(str));
            }
            return linkedHashMap;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.get17", "gset1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return new LinkedHashMap();
        }
    }

    public static void LJ(JSONObject jSONObject, Function1 onSuccess, Function1 onFail) throws JSONException {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        if (jSONObject != null) {
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ab_test_names");
                if (jSONArrayOptJSONArray != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    int length = jSONArrayOptJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        String strOptString = jSONArrayOptJSONArray.optString(i);
                        Intrinsics.checkNotNull(strOptString);
                        jSONObject2.put(strOptString, LIZ(strOptString));
                    }
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    onSuccess.invoke(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    return;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.get17", "h", "java/lang/Exception", ProfileManager.VERSION);
                onFail.invoke(e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        onSuccess.invoke(LIZIZ());
    }

    public static void LJFF(JsonObject jsonObject, String key, Object obj) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj instanceof Number) {
            jsonObject.addProperty(key, (Number) obj);
            return;
        }
        if (obj instanceof Boolean) {
            jsonObject.addProperty(key, (Boolean) obj);
            return;
        }
        if (obj instanceof String) {
            jsonObject.addProperty(key, (String) obj);
            return;
        }
        if (obj instanceof Character) {
            jsonObject.addProperty(key, (Character) obj);
        } else if (obj instanceof JsonElement) {
            jsonObject.add(key, (JsonElement) obj);
        } else {
            if (obj != null) {
                return;
            }
            jsonObject.add(key, null);
        }
    }
}
