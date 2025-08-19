package X;

import android.content.SharedPreferences;
import com.bytedance.android.live.core.setting.v2.cache.ICacheManger$CacheType;
import com.bytedance.android.live.core.setting.v2.cache.ICacheManger$Operation;
import com.bytedance.android.live.core.setting.v2.update.SettingIncStrategy;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aOy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public class C937770aOy implements InterfaceC937880aP9 {
    public void LIZIZ(Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
    }

    @Override // X.InterfaceC937880aP9
    public final boolean LIZ(JsonObject jsonObject, JsonObject jsonObject2) {
        String asString;
        LinkedHashMap linkedHashMap;
        boolean zLIZIZ;
        boolean zLIZIZ2;
        String string;
        SharedPreferences.Editor editorClear;
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorClear2;
        JsonElement jsonElement;
        C937280aOB.LJ("ColdStrategy_gson");
        LinkedHashMap linkedHashMap2 = null;
        if (jsonObject2 != null && (jsonElement = jsonObject2.get("setting_update_mode")) != null) {
            asString = jsonElement.getAsString();
        } else {
            asString = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(asString, "full");
        C937280aOB.LJ("full_clear");
        if (zAreEqual) {
            C937760aOx c937760aOx = SettingIncStrategy.LIZ;
            c937760aOx.LIZIZ.clear();
            c937760aOx.LIZLLL.clear();
            c937760aOx.LJ.clear();
            C937780aOz c937780aOz = c937760aOx.LIZ;
            c937780aOz.LIZIZ();
            C937730aOu c937730aOu = c937780aOz.LIZ;
            c937730aOu.LJII();
            if (C937100aNt.LIZJ.LIZIZ && (sharedPreferences = c937730aOu.LIZJ) != null && (editorEdit = sharedPreferences.edit()) != null && (editorClear2 = editorEdit.clear()) != null) {
                editorClear2.commit();
            }
            SharedPreferences.Editor editorLIZJ = c937730aOu.LIZJ();
            if (editorLIZJ != null && (editorClear = editorLIZJ.clear()) != null) {
                editorClear.commit();
            }
        }
        C937280aOB.LIZ("full_clear");
        Object linkedHashMap3 = new LinkedHashMap();
        Object linkedHashMap4 = new LinkedHashMap();
        if (jsonObject != null) {
            if (C937100aNt.LIZJ.LJI) {
                linkedHashMap3 = GsonProtectorUtils.fromJson(C345750DaE.LIZ, jsonObject, new TypeToken<HashMap<String, Object>>() { // from class: X.01j0
                }.getType());
                Intrinsics.checkNotNullExpressionValue(linkedHashMap3, "SettingGsonHelper.mGson.…<String, Any>>() {}.type)");
            } else {
                linkedHashMap3 = GsonProtectorUtils.fromJson(C345750DaE.LIZ, jsonObject.toString(), new TypeToken<HashMap<String, Object>>() { // from class: X.01j1
                }.getType());
                Intrinsics.checkNotNullExpressionValue(linkedHashMap3, "SettingGsonHelper.mGson.…<String, Any>>() {}.type)");
            }
            ((Map) linkedHashMap3).remove("_setting_extra");
        }
        if (jsonObject2 != null) {
            if (C937100aNt.LIZJ.LJI) {
                JsonElement jsonElement2 = jsonObject2.get("to_delete_keys");
                if (jsonElement2 != null) {
                    linkedHashMap4 = GsonProtectorUtils.fromJson(C345750DaE.LIZ, jsonElement2, new TypeToken<HashMap<String, Object>>() { // from class: X.01j2
                    }.getType());
                    Intrinsics.checkNotNullExpressionValue(linkedHashMap4, "SettingGsonHelper.mGson.…<String, Any>>() {}.type)");
                }
            } else {
                JsonObject asJsonObject = jsonObject2.getAsJsonObject("to_delete_keys");
                if (asJsonObject != null && (string = asJsonObject.toString()) != null) {
                    linkedHashMap4 = GsonProtectorUtils.fromJson(C345750DaE.LIZ, string, new TypeToken<HashMap<String, Object>>() { // from class: X.01j3
                    }.getType());
                    Intrinsics.checkNotNullExpressionValue(linkedHashMap4, "SettingGsonHelper.mGson.…<String, Any>>() {}.type)");
                }
            }
        }
        C937280aOB.LIZ("ColdStrategy_gson");
        Map<String, ? extends Object> map = (Map) linkedHashMap4;
        Map<String, ? extends Object> map2 = (Map) linkedHashMap3;
        C937280aOB.LJ("ColdStrategy_update_sp");
        LIZIZ(map, map2);
        boolean z = true;
        if (map != null) {
            linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                if (entry.getKey() != null && entry.getValue() != null) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        } else {
            linkedHashMap = null;
        }
        if (map2 != null) {
            linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry<String, ? extends Object> entry2 : map2.entrySet()) {
                if (entry2.getKey() != null && entry2.getValue() != null) {
                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                }
            }
        }
        if (linkedHashMap != null) {
            zLIZIZ = SettingIncStrategy.LIZ.LIZIZ(ICacheManger$CacheType.LOCAL_CACHE, ICacheManger$Operation.MINUS, linkedHashMap);
        } else {
            zLIZIZ = true;
        }
        if (linkedHashMap2 != null) {
            zLIZIZ2 = SettingIncStrategy.LIZ.LIZIZ(ICacheManger$CacheType.LOCAL_CACHE, ICacheManger$Operation.PLUS, linkedHashMap2);
        } else {
            zLIZIZ2 = true;
        }
        C937280aOB.LIZ("ColdStrategy_update_sp");
        C937280aOB.LJ("ColdStrategy_clear_not_sp_cache");
        if (linkedHashMap2 != null) {
            C937760aOx c937760aOx2 = SettingIncStrategy.LIZ;
            ICacheManger$CacheType iCacheManger$CacheType = ICacheManger$CacheType.OBJECT;
            ICacheManger$Operation iCacheManger$Operation = ICacheManger$Operation.MINUS;
            c937760aOx2.LIZIZ(iCacheManger$CacheType, iCacheManger$Operation, linkedHashMap2);
            c937760aOx2.LIZIZ(ICacheManger$CacheType.TRANSIENT, iCacheManger$Operation, linkedHashMap2);
            c937760aOx2.LIZIZ(ICacheManger$CacheType.PRELOAD_CACHE, iCacheManger$Operation, linkedHashMap2);
        }
        if (linkedHashMap != null) {
            C937760aOx c937760aOx3 = SettingIncStrategy.LIZ;
            ICacheManger$CacheType iCacheManger$CacheType2 = ICacheManger$CacheType.OBJECT;
            ICacheManger$Operation iCacheManger$Operation2 = ICacheManger$Operation.MINUS;
            c937760aOx3.LIZIZ(iCacheManger$CacheType2, iCacheManger$Operation2, linkedHashMap);
            c937760aOx3.LIZIZ(ICacheManger$CacheType.TRANSIENT, iCacheManger$Operation2, linkedHashMap);
            c937760aOx3.LIZIZ(ICacheManger$CacheType.PRELOAD_CACHE, iCacheManger$Operation2, linkedHashMap);
        }
        C937280aOB.LIZ("ColdStrategy_clear_not_sp_cache");
        if (!zLIZIZ2 || !zLIZIZ) {
            z = false;
        }
        LIZJ(z, zAreEqual, map, map2);
        return z;
    }

    public void LIZJ(boolean z, boolean z2, Map<String, ? extends Object> deleteMap, Map<String, ? extends Object> updateOrAdd) {
        String str;
        Intrinsics.checkNotNullParameter(deleteMap, "deleteMap");
        Intrinsics.checkNotNullParameter(updateOrAdd, "updateOrAdd");
        int i = !z ? 1 : 0;
        if (z2) {
            str = "full";
        } else {
            str = "incr";
        }
        C937820aP3.LIZ(i, str, "clod", C937280aOB.LIZIZ(), updateOrAdd.size(), deleteMap.size(), "update数据");
    }
}
