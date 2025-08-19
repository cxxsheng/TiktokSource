package X;

import O.O;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogALog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.model.AppExtraConfig;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.impl.SettingsCacheType;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.151g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C204945151g {
    public static volatile boolean LIZ;
    public static volatile boolean LIZIZ;
    public static List<String> LIZJ;
    public static SharedPreferences LIZLLL;
    public static volatile boolean LJFF;
    public static volatile boolean LJI;
    public static Set<String> LJII;
    public static final Map<String, Object> LJ = new ConcurrentHashMap();
    public static final Set<String> LJIIIIZZ = new CopyOnWriteArraySet();

    public static SharedPreferences.Editor LIZ() {
        LJIIIIZZ();
        SharedPreferences sharedPreferences = LIZLLL;
        if (sharedPreferences != null) {
            return sharedPreferences.edit();
        }
        return null;
    }

    public static void LJIIIIZZ() {
        SharedPreferences sharedPreferences;
        if (LIZLLL == null) {
            C204946151h.LJ("static_settings_snapshot_parse_duration");
            Context appContext = LuckyDogApiConfigManager.INSTANCE.getAppContext();
            if (appContext != null) {
                sharedPreferences = KevaSpAopHook.getSharedPreferences(appContext, "static_settings_snapshot", 0);
            } else {
                sharedPreferences = null;
            }
            LIZLLL = sharedPreferences;
            C204946151h.LIZLLL("static_settings_snapshot_parse_duration");
        }
    }

    public static void LJI() {
        List<String> list;
        if (!LIZIZ) {
            if (C204946151h.LJIIJJI) {
                list = C204946151h.LJIIJ;
            } else if (C204946151h.LJIIJ != null) {
                C204946151h.LJIIJJI = true;
                list = C204946151h.LJIIJ;
            } else {
                C204946151h.LJFF(SharePrefHelper.getInstance().getPref("static_settings_cache_snapshot_keys", ""), false);
                list = C204946151h.LJIIJ;
            }
            LIZJ = list;
            LIZIZ = true;
        }
    }

    public static void LIZLLL() {
        Object objLJIIIZ;
        String string;
        if (!LuckyDogApiConfigManager.INSTANCE.isDebug()) {
            return;
        }
        try {
            LuckyDogALog.i("launch_optimize LuckyDogStaticSettingsCache", "============= print settings begin =================");
            Iterator it = ((CopyOnWriteArraySet) LJIIIIZZ).iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (str != null) {
                    C151U c151u = C151N.LIZ;
                    C151S c151sLIZIZ = C151N.LIZIZ(ILuckyDogCommonSettingsService.Channel.STATIC);
                    if (c151sLIZIZ != null) {
                        objLJIIIZ = c151sLIZIZ.LJIIIZ(str);
                    } else {
                        objLJIIIZ = null;
                    }
                    new StringBuilder();
                    if (objLJIIIZ == null || (string = objLJIIIZ.toString()) == null) {
                        string = "value is null";
                    }
                    LuckyDogALog.i("launch_optimize LuckyDogStaticSettingsCache", O.C("key: ", str, " value: ", string));
                }
            }
            LuckyDogALog.i("launch_optimize LuckyDogStaticSettingsCache", "============= print settings end   =================");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.set1.commonsettings.im.LuckyDogStaticSettingsCache", "printUsedSettingsBeforeFeedShow", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LJFF() {
        int i;
        SharedPreferences.Editor editorClear;
        LuckyDogALog.i("launch_optimize LuckyDogStaticSettingsCache", "tryCleanSnapshotValue");
        LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
        AppExtraConfig appExtraConfig = luckyDogApiConfigManager.getAppExtraConfig();
        if (appExtraConfig != null && appExtraConfig.isEnableCleanSnapshot()) {
            int pref = SharePrefHelper.getInstance().getPref("static_settings_snapshot_show_num", 0);
            if (luckyDogApiConfigManager.isDebug()) {
                i = 5;
            } else {
                i = 10;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryCleanSnapshotValue clean, lastShowNum = ");
            sb.append(pref);
            sb.append(", maxNum = ");
            sb.append(i);
            LuckyDogALog.i("launch_optimize LuckyDogStaticSettingsCache", StringBuilderCache.release(sb));
            if (pref >= i) {
                if (LIZ) {
                    LuckyDogALog.i("launch_optimize LuckyDogStaticSettingsCache", "tryCleanSnapshotValue clean , isHadCleanSnapshot = true");
                    return;
                }
                SharedPreferences.Editor editorLIZ = LIZ();
                if (editorLIZ != null && (editorClear = editorLIZ.clear()) != null) {
                    editorClear.apply();
                }
                SharePrefHelper.getInstance().setPref("static_settings_snapshot_show_num", 0);
                LuckyDogAppLog.onAppLogEvent("static_settings_snapshot_clean", new JSONObject());
                LIZ = true;
            }
        }
    }

    public static void LJII() {
        SharedPreferences sharedPreferences;
        int size;
        if (!C204946151h.LIZIZ() || LJFF) {
            return;
        }
        LJIIIIZZ();
        if (!LJI && (sharedPreferences = LIZLLL) != null) {
            Set<String> set = null;
            Set<String> stringSet = sharedPreferences.getStringSet("static_settings_snapshot_keys", null);
            if (stringSet != null) {
                set = stringSet;
            }
            LJII = set;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get cached settings key form sp, size : ");
            List<String> list = LIZJ;
            if (list != null) {
                size = list.size();
            } else {
                size = -1;
            }
            sb.append(size);
            LuckyDogALog.i("launch_optimize LuckyDogStaticSettingsCache", StringBuilderCache.release(sb));
            LJI = true;
        }
    }

    public static boolean LIZJ(String str) {
        Integer numValueOf;
        Set<String> set;
        LJI();
        LJII();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("settingKeys size is ");
        List<String> list = LIZJ;
        Integer numValueOf2 = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" cachedSettingsKeysFromSP size is ");
        Set<String> set2 = LJII;
        if (set2 != null) {
            numValueOf2 = Integer.valueOf(set2.size());
        }
        sb.append(numValueOf2);
        LuckyDogALog.i("launch_optimize LuckyDogStaticSettingsCache", StringBuilderCache.release(sb));
        List<String> list2 = LIZJ;
        if ((list2 == null || !list2.contains(str)) && ((set = LJII) == null || !set.contains(str) || LJFF)) {
            return false;
        }
        return true;
    }

    public static Object LIZIZ(String str) {
        Boolean boolValueOf;
        JSONObject jSONObject;
        LJI();
        LJII();
        if (!LIZJ(str)) {
            LuckyDogALog.i("launch_optimize LuckyDogStaticSettingsCache", str + " is not a cached key");
            return null;
        }
        Map<String, Object> map = LJ;
        if (map != null) {
            boolValueOf = Boolean.valueOf(((ConcurrentHashMap) map).containsKey(str));
        } else {
            boolValueOf = null;
        }
        if (boolValueOf.booleanValue()) {
            Object obj = ((ConcurrentHashMap) map).get(str);
            LuckyDogALog.i("launch_optimize LuckyDogStaticSettingsCache", "get key: " + str + " from snapshot map cache, value: " + obj);
            return obj;
        }
        LJIIIIZZ();
        SharedPreferences sharedPreferences = LIZLLL;
        if (sharedPreferences == null) {
            LuckyDogALog.i("launch_optimize LuckyDogStaticSettingsCache", "sharePreHelper is null");
            return null;
        }
        String string = sharedPreferences.getString(str, null);
        if (string == null) {
            string = null;
        }
        if (string == null) {
            LuckyDogALog.i("launch_optimize LuckyDogStaticSettingsCache", "the wrapValueStr of " + str + " is null");
            return null;
        }
        try {
            jSONObject = new JSONObject(string);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.set1.commonsettings.im.LuckyDogStaticSettingsCache", "gset1", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogALog.e("launch_optimize LuckyDogStaticSettingsCache", Log.getStackTraceString(th));
            jSONObject = null;
        }
        if (jSONObject == null) {
            LuckyDogALog.i("launch_optimize LuckyDogStaticSettingsCache", "thw wrapValue of " + str + " is null");
            return null;
        }
        SettingsCacheType settingsCacheType = SettingsCacheType.UNKNOWN;
        String strOptString = jSONObject.optString("type", settingsCacheType.getValue());
        String valueStr = jSONObject.optString("value", "");
        LuckyDogALog.i("launch_optimize", "valueType: " + strOptString + ", valueStr: " + valueStr);
        if (TextUtils.isEmpty(valueStr)) {
            return null;
        }
        try {
            if (Intrinsics.areEqual(strOptString, SettingsCacheType.STRING.getValue())) {
                return valueStr;
            }
            if (Intrinsics.areEqual(strOptString, SettingsCacheType.DOUBLE.getValue())) {
                Intrinsics.checkExpressionValueIsNotNull(valueStr, "valueStr");
                return Double.valueOf(Double.parseDouble(valueStr));
            }
            if (Intrinsics.areEqual(strOptString, SettingsCacheType.INT.getValue())) {
                Intrinsics.checkExpressionValueIsNotNull(valueStr, "valueStr");
                return Integer.valueOf(Integer.parseInt(valueStr));
            }
            if (Intrinsics.areEqual(strOptString, SettingsCacheType.LONG.getValue())) {
                Intrinsics.checkExpressionValueIsNotNull(valueStr, "valueStr");
                return Long.valueOf(Long.parseLong(valueStr));
            }
            if (Intrinsics.areEqual(strOptString, SettingsCacheType.BOOLEAN.getValue())) {
                Intrinsics.checkExpressionValueIsNotNull(valueStr, "valueStr");
                return Boolean.valueOf(Boolean.parseBoolean(valueStr));
            }
            if (Intrinsics.areEqual(strOptString, SettingsCacheType.JSON_ARRAY.getValue())) {
                return new JSONArray(valueStr);
            }
            if (Intrinsics.areEqual(strOptString, SettingsCacheType.JSON_OBJECT.getValue())) {
                return new JSONObject(valueStr);
            }
            if (Intrinsics.areEqual(strOptString, SettingsCacheType.NULL.getValue())) {
                return new C204942151d();
            }
            Intrinsics.areEqual(strOptString, settingsCacheType.getValue());
            return null;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ug.sd.luc.api.set1.commonsettings.im.LuckyDogStaticSettingsCache", "gset1", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogALog.e("launch_optimize LuckyDogStaticSettingsCache", Log.getStackTraceString(th2));
            Unit unit = Unit.INSTANCE;
            ((ConcurrentHashMap) LJ).put(str, unit);
            return unit;
        }
    }

    public static void LJ(Object obj, String str) {
        SettingsCacheType settingsCacheType;
        SharedPreferences.Editor editorPutString;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("save cached settings key: ");
        sb.append(str);
        sb.append(", value ");
        sb.append(obj);
        LuckyDogALog.i("launch_optimize LuckyDogStaticSettingsCache", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        if (obj instanceof JSONObject) {
            settingsCacheType = SettingsCacheType.JSON_OBJECT;
        } else if (obj instanceof JSONArray) {
            settingsCacheType = SettingsCacheType.JSON_ARRAY;
        } else if (obj instanceof Boolean) {
            settingsCacheType = SettingsCacheType.BOOLEAN;
        } else if (obj instanceof Integer) {
            settingsCacheType = SettingsCacheType.INT;
        } else if (obj instanceof String) {
            settingsCacheType = SettingsCacheType.STRING;
        } else if (obj instanceof Double) {
            settingsCacheType = SettingsCacheType.DOUBLE;
        } else if (obj instanceof Long) {
            settingsCacheType = SettingsCacheType.LONG;
        } else if (obj == null) {
            settingsCacheType = SettingsCacheType.NULL;
        } else {
            settingsCacheType = SettingsCacheType.UNKNOWN;
        }
        SettingsCacheType settingsCacheType2 = SettingsCacheType.UNKNOWN;
        if (settingsCacheType == settingsCacheType2) {
            return;
        }
        jSONObject.put("type", settingsCacheType.getValue());
        jSONObject.put("value", String.valueOf(obj));
        SharedPreferences.Editor editorLIZ = LIZ();
        if (editorLIZ != null && (editorPutString = editorLIZ.putString(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject))) != null) {
            editorPutString.apply();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("put type to snapshot map, type: ");
        sb2.append(settingsCacheType);
        sb2.append(", value: ");
        sb2.append(obj);
        LuckyDogALog.i("launch_optimize LuckyDogStaticSettingsCache", StringBuilderCache.release(sb2));
        if (settingsCacheType == SettingsCacheType.NULL) {
            ((ConcurrentHashMap) LJ).put(str, new C204942151d());
        } else {
            if (settingsCacheType == settingsCacheType2 || obj == null) {
                return;
            }
            ((ConcurrentHashMap) LJ).put(str, obj);
        }
    }
}
