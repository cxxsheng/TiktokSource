package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iO5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1244740iO5 {
    public static C1244730iO4 LIZJ;
    public static Function0<JsonObject> LIZLLL;
    public static Function0<JsonObject> LJ;
    public static final C963260b45 LIZ = new C963260b45(Long.MAX_VALUE, 0, 0.0f, CollectionsKt__CollectionsKt.emptyList());
    public static final C1244730iO4 LIZIZ = new C1244730iO4(32, MapsKt__MapsKt.emptyMap(), 30000);
    public static final ConcurrentHashMap<String, Integer> LJFF = new ConcurrentHashMap<>();

    public static JsonObject LIZ() {
        JsonObject jsonObjectInvoke;
        Function0<JsonObject> function0 = LIZLLL;
        if (function0 != null) {
            jsonObjectInvoke = function0.invoke();
            if (jsonObjectInvoke != null) {
                C1243720iMR.LJFF("从 ConfigProvider 中获取配置成功");
                return jsonObjectInvoke;
            }
        } else {
            jsonObjectInvoke = null;
        }
        C1243720iMR.LJFF("从 ConfigProvider 中获取配置失败");
        return jsonObjectInvoke;
    }

    public static JsonObject LIZIZ() {
        JsonObject asJsonObject;
        try {
            JsonObject jsonObjectLIZ = C1243460iM1.LIZ("cert_config");
            if (jsonObjectLIZ != null && (asJsonObject = jsonObjectLIZ.getAsJsonObject("pasteboard")) != null) {
                C1243720iMR.LJFF("从 TMConfig 中获取配置成功");
                return asJsonObject;
            }
            C1243720iMR.LJFF("从 TMConfig 中获取配置失败");
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.tim.cli7.suite.con1.CertConfigManager", "fetchFromTMConfig$clipboard_suite_release", "java/lang/Throwable", ProfileManager.VERSION);
            C1243720iMR.LJFF("parse config failed");
            return null;
        }
    }

    public static C963260b45 LIZJ(String str) {
        Map<String, C963260b45> map;
        C963260b45 c963260b45;
        C1244730iO4 c1244730iO4 = LIZJ;
        if (c1244730iO4 != null && (map = c1244730iO4.LIZIZ) != null && (c963260b45 = map.get(str)) != null) {
            return c963260b45;
        }
        return LIZ;
    }

    public static C963260b45 LIZLLL(String str) {
        Map<String, C963260b45> map;
        C1244730iO4 c1244730iO4 = LIZJ;
        if (c1244730iO4 != null && (map = c1244730iO4.LIZIZ) != null) {
            return map.get(str);
        }
        return null;
    }

    public static boolean LJI(String str) {
        C963260b45 c963260b45LIZJ = LIZJ(str);
        if (c963260b45LIZJ.LIZ() != 0 && System.currentTimeMillis() > c963260b45LIZJ.LIZ()) {
            return true;
        }
        return false;
    }

    public static boolean LJ(String str) {
        C1244730iO4 c1244730iO4 = LIZJ;
        if (c1244730iO4 == null) {
            c1244730iO4 = new C1244730iO4(0, MapsKt__MapsKt.emptyMap(), 30000);
        }
        int iLIZJ = c1244730iO4.LIZJ();
        C963260b45 c963260b45LIZLLL = LIZLLL(str);
        if (c963260b45LIZLLL != null && Integer.valueOf(c963260b45LIZLLL.LJ()) != null && c963260b45LIZLLL.LJ() != 0) {
            iLIZJ = c963260b45LIZLLL.LJ();
        }
        if ((iLIZJ & 512) != 0) {
            return true;
        }
        return false;
    }

    public static C1244730iO4 LJFF(JsonObject jsonObject) {
        int asInt;
        int asInt2;
        if (jsonObject != null) {
            try {
                JsonElement jsonElement = jsonObject.get("unit_disable");
                if (jsonElement != null) {
                    asInt = jsonElement.getAsInt();
                } else {
                    asInt = 0;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Set<Map.Entry<String, JsonElement>> setEntrySet = jsonObject.entrySet();
                Intrinsics.checkExpressionValueIsNotNull(setEntrySet, "jsonObject.entrySet()");
                Iterator<T> it = setEntrySet.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (!Intrinsics.areEqual((String) entry.getKey(), "unit_disable") && !Intrinsics.areEqual((String) entry.getKey(), "enter_background_duration_threshold")) {
                        Object key = entry.getKey();
                        Intrinsics.checkExpressionValueIsNotNull(key, "it.key");
                        Object objFromJson = new Gson().fromJson((JsonElement) entry.getValue(), (Class<Object>) C963260b45.class);
                        Intrinsics.checkExpressionValueIsNotNull(objFromJson, "Gson().fromJson(it.value, TokenConfig::class.java)");
                        linkedHashMap.put(key, objFromJson);
                    }
                }
                JsonElement jsonElement2 = jsonObject.get("enter_background_duration_threshold");
                if (jsonElement2 != null) {
                    asInt2 = jsonElement2.getAsInt();
                } else {
                    asInt2 = 30000;
                }
                return new C1244730iO4(asInt, linkedHashMap, asInt2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.tim.cli7.suite.con1.CertConfigManager", "parsecConfig$clipboard_suite_release", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }
}
