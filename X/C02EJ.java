package X;

import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ConfigItem;
import com.bytedance.ies.abmock.datacenter.plugin.BaseConfigPlugin;
import com.bytedance.ies.abmock.datacenter.storage.ConfigCacheManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.02EJ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02EJ {
    public static volatile InterfaceC611302Jw LIZ;

    public static boolean LIZIZ() {
        return LIZ().LIZ();
    }

    public static InterfaceC611302Jw LIZ() {
        if (LIZ == null) {
            synchronized (C02EJ.class) {
                if (LIZ == null) {
                    if (C02F1.LIZ()) {
                        LIZ = new InterfaceC611302Jw() { // from class: X.02EG
                            public static boolean LIZLLL;
                            public final Gson LIZ = C02F2.INSTANCE.getGson();
                            public final int LIZIZ = C02F1.LIZLLL();
                            public Map<String, Set<String>> LIZJ;

                            @Override // X.InterfaceC611302Jw
                            public final boolean LIZ() {
                                return LIZLLL;
                            }

                            @Override // X.InterfaceC611302Jw
                            public final void LIZLLL() {
                                LJIIJ(C02EM.LJ.LIZLLL());
                            }

                            @Override // X.InterfaceC611302Jw
                            public final void LIZIZ(JsonObject jsonObject) {
                                JsonObject jsonObjectDeepCopy = jsonObject.deepCopy();
                                Iterator<String> it = jsonObjectDeepCopy.keySet().iterator();
                                Map<String, ConfigItem> map = AnonymousClass0000.LIZ;
                                while (it.hasNext()) {
                                    String next = it.next();
                                    if (map != null && ((HashMap) map).containsKey(next)) {
                                        it.remove();
                                    }
                                }
                                C02EM c02em = C02EM.LJ;
                                synchronized (c02em) {
                                    C02EM.LIZIZ(c02em, jsonObjectDeepCopy);
                                }
                            }

                            public final void LJIIJ(JsonObject jsonObject) {
                                Map<String, ConfigItem> configMap;
                                Map<BaseConfigPlugin, Boolean> map = C02EI.LIZ().LIZ;
                                Map<String, ConfigItem> map2 = AnonymousClass0000.LIZ;
                                for (Map.Entry entry : ((ConcurrentHashMap) map).entrySet()) {
                                    if (!((Boolean) entry.getValue()).booleanValue() && (configMap = ((BaseConfigPlugin) entry.getKey()).getConfigMap()) != null) {
                                        for (Map.Entry<String, ConfigItem> entry2 : configMap.entrySet()) {
                                            String key = entry2.getKey();
                                            if (map2 == null || !((HashMap) map2).containsKey(key)) {
                                                boolean z = entry2.getValue().needCache;
                                                switch (C01SK.LIZ[entry2.getValue().type.ordinal()]) {
                                                    case 1:
                                                        LJI(jsonObject, key, z);
                                                        break;
                                                    case 2:
                                                        LJIIJJI(jsonObject, key, z);
                                                        break;
                                                    case 3:
                                                        LJIIL(jsonObject, key, z);
                                                        break;
                                                    case 4:
                                                        LJIIIIZZ(jsonObject, key, z);
                                                        break;
                                                    case 5:
                                                        LJIIIZ(jsonObject, key, z);
                                                        break;
                                                    case 6:
                                                        LJIILJJIL(jsonObject, key, z);
                                                        break;
                                                    case 7:
                                                        LJIILIIL(jsonObject, key, z);
                                                        break;
                                                    default:
                                                        LJII(jsonObject, key, z);
                                                        break;
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            @Override // X.InterfaceC611302Jw
                            public final void LIZJ(JsonObject jsonObject, JsonObject jsonObject2) {
                                if (C02F1.LIZIZ() && jsonObject2 != null) {
                                    Map map = (Map) GsonProtectorUtils.fromJson(this.LIZ, jsonObject2, new TypeToken<Map<String, List<Integer>>>() { // from class: X.01Sf
                                    }.getType());
                                    HashMap map2 = new HashMap();
                                    HashMap map3 = new HashMap();
                                    HashMap map4 = new HashMap();
                                    for (Map.Entry entry : map.entrySet()) {
                                        Object key = entry.getKey();
                                        List list = (List) entry.getValue();
                                        if (!map3.containsKey(key)) {
                                            map3.put(key, new HashSet());
                                        }
                                        for (Object obj : list) {
                                            if (!map2.containsKey(obj)) {
                                                map2.put(obj, new HashSet());
                                            }
                                            ((Set) map2.get(obj)).add(key);
                                        }
                                    }
                                    Iterator it = map2.values().iterator();
                                    while (it.hasNext()) {
                                        ArrayList arrayList = new ArrayList((Collection) it.next());
                                        int i = 0;
                                        while (i < arrayList.size()) {
                                            int i2 = i + 1;
                                            for (int i3 = i2; i3 < arrayList.size(); i3++) {
                                                Object obj2 = arrayList.get(i);
                                                Object obj3 = arrayList.get(i3);
                                                ((Set) map3.get(obj2)).add(obj3);
                                                ((Set) map3.get(obj3)).add(obj2);
                                            }
                                            i = i2;
                                        }
                                    }
                                    HashSet hashSet = new HashSet();
                                    for (String str : map3.keySet()) {
                                        if (!hashSet.contains(str)) {
                                            HashSet hashSet2 = new HashSet();
                                            LJ(str, map3, hashSet, hashSet2);
                                            Iterator it2 = hashSet2.iterator();
                                            while (it2.hasNext()) {
                                                Object next = it2.next();
                                                HashSet hashSet3 = new HashSet(hashSet2);
                                                hashSet3.remove(next);
                                                if (!hashSet3.isEmpty()) {
                                                    map4.put(next, hashSet3);
                                                }
                                            }
                                        }
                                    }
                                    this.LIZJ = map4;
                                } else {
                                    this.LIZJ = null;
                                }
                                Map<String, ConfigItem> map5 = AnonymousClass0000.LIZ;
                                Map<String, ConfigItem> map6 = AnonymousClass0000.LIZIZ;
                                for (Map.Entry entry2 : ((HashMap) map5).entrySet()) {
                                    String str2 = (String) entry2.getKey();
                                    if (!((HashMap) map6).containsKey(str2)) {
                                        ConfigItem configItem = (ConfigItem) entry2.getValue();
                                        boolean z = configItem.needCache;
                                        switch (C01SK.LIZ[configItem.type.ordinal()]) {
                                            case 1:
                                                LJI(jsonObject, str2, z);
                                                break;
                                            case 2:
                                                LJIIJJI(jsonObject, str2, z);
                                                break;
                                            case 3:
                                                LJIIL(jsonObject, str2, z);
                                                break;
                                            case 4:
                                                LJIIIIZZ(jsonObject, str2, z);
                                                break;
                                            case 5:
                                                LJIIIZ(jsonObject, str2, z);
                                                break;
                                            case 6:
                                                LJIILJJIL(jsonObject, str2, z);
                                                break;
                                            case 7:
                                                LJIILIIL(jsonObject, str2, z);
                                                break;
                                            default:
                                                LJII(jsonObject, str2, z);
                                                break;
                                        }
                                    }
                                }
                                LJIIJ(jsonObject);
                                LIZIZ(jsonObject);
                                try {
                                    LIZLLL = true;
                                    C02F2.INSTANCE.storeBooleanValue("config_center_saved", true);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.ie.abm.datacenter.sto1.SaveConfigValueV2", "saveSuccessful", "java/lang/Throwable", ProfileManager.VERSION);
                                    ExceptionMonitor.ensureNotReachHere(th);
                                }
                            }

                            public final boolean LJFF(String str, boolean z, boolean z2) {
                                Map<String, Set<String>> map;
                                Set set;
                                if (!z) {
                                    if (!z2 || this.LIZIZ < 0 || ConfigCacheManager.LIZIZ(str) != C02EL.LIZ) {
                                        return true;
                                    }
                                    return false;
                                }
                                if (((ConcurrentHashMap) ConfigCacheManager.LIZJ).containsKey(str)) {
                                    return false;
                                }
                                if (C02F1.LIZIZ() && (map = this.LIZJ) != null && (set = (Set) ((HashMap) map).get(str)) != null) {
                                    Iterator it = set.iterator();
                                    while (it.hasNext()) {
                                        if (((ConcurrentHashMap) ConfigCacheManager.LIZJ).containsKey(it.next())) {
                                            return false;
                                        }
                                    }
                                }
                                return true;
                            }

                            public final void LJI(JsonObject jsonObject, String str, boolean z) {
                                try {
                                    JsonElement jsonElement = jsonObject.get(str);
                                    boolean asBoolean = false;
                                    boolean zLJFF = LJFF(str, z, false);
                                    if (jsonElement != null) {
                                        Boolean bool = (Boolean) C02EL.LJFF().LJIIIZ().LIZ(str, jsonElement, Boolean.class);
                                        if (bool != null) {
                                            asBoolean = bool.booleanValue();
                                        } else {
                                            JsonPrimitive asJsonPrimitive = jsonElement.getAsJsonPrimitive();
                                            if (asJsonPrimitive.isNumber()) {
                                                if (asJsonPrimitive.getAsInt() != 0) {
                                                    asBoolean = true;
                                                }
                                            } else {
                                                asBoolean = asJsonPrimitive.getAsBoolean();
                                            }
                                        }
                                        if (asBoolean != C02F2.INSTANCE.getKeva().getBoolean(str, !asBoolean)) {
                                            C02F2.INSTANCE.storeBooleanValue(str, asBoolean);
                                            if (zLJFF) {
                                                Object obj = ConfigCacheManager.LIZ;
                                                ConfigCacheManager.LIZLLL(Boolean.valueOf(asBoolean), str);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    if (C02F2.INSTANCE.contains(str)) {
                                        C02F2.INSTANCE.erase(str);
                                    }
                                    if (zLJFF) {
                                        ConfigCacheManager.LIZJ(str);
                                    }
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.ie.abm.datacenter.sto1.SaveConfigValueV2", "saveBooleanValue", "java/lang/Throwable", ProfileManager.VERSION);
                                    ExceptionMonitor.ensureNotReachHere(th + "  , key: " + str);
                                }
                            }

                            public final void LJII(JsonObject jsonObject, String str, boolean z) {
                                try {
                                    JsonElement jsonElement = jsonObject.get(str);
                                    boolean zLJFF = LJFF(str, z, true);
                                    if (jsonElement != null) {
                                        String string = (String) C02EL.LJFF().LJIIIZ().LIZ(str, jsonElement, String.class);
                                        if (string == null) {
                                            string = jsonElement.toString();
                                        }
                                        String string2 = C02F2.INSTANCE.getKeva().getString(str, null);
                                        if ((string == null && string2 != null) || !Objects.equals(string, string2)) {
                                            C02F2.INSTANCE.storeStringValue(str, string);
                                            if (zLJFF) {
                                                ConfigCacheManager.LIZLLL(string, str);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    if (jsonObject.has(str)) {
                                        if (C02F2.INSTANCE.getKeva().getString(str, null) != null) {
                                            C02F2.INSTANCE.storeStringValue(str, null);
                                            if (zLJFF) {
                                                ConfigCacheManager.LIZLLL(null, str);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    if (C02F2.INSTANCE.contains(str)) {
                                        C02F2.INSTANCE.erase(str);
                                    }
                                    if (zLJFF) {
                                        ConfigCacheManager.LIZJ(str);
                                    }
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.ie.abm.datacenter.sto1.SaveConfigValueV2", "saveCustomTypeValue", "java/lang/Throwable", ProfileManager.VERSION);
                                    ExceptionMonitor.ensureNotReachHere(th + "  , key: " + str);
                                }
                            }

                            public final void LJIIIIZZ(JsonObject jsonObject, String str, boolean z) {
                                double asDouble;
                                try {
                                    JsonElement jsonElement = jsonObject.get(str);
                                    boolean zLJFF = LJFF(str, z, false);
                                    if (jsonElement != null) {
                                        Double d = (Double) C02EL.LJFF().LJIIIZ().LIZ(str, jsonElement, Double.class);
                                        if (d != null) {
                                            asDouble = d.doubleValue();
                                        } else {
                                            asDouble = jsonElement.getAsDouble();
                                        }
                                        if (asDouble != C02F2.INSTANCE.getKeva().getDouble(str, asDouble - 1.0d)) {
                                            C02F2.INSTANCE.storeDoubleValue(str, asDouble);
                                            if (zLJFF) {
                                                Object obj = ConfigCacheManager.LIZ;
                                                ConfigCacheManager.LIZLLL(Double.valueOf(asDouble), str);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    if (C02F2.INSTANCE.contains(str)) {
                                        C02F2.INSTANCE.erase(str);
                                    }
                                    if (zLJFF) {
                                        ConfigCacheManager.LIZJ(str);
                                    }
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.ie.abm.datacenter.sto1.SaveConfigValueV2", "saveDoubleValue", "java/lang/Throwable", ProfileManager.VERSION);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(th);
                                    sb.append("  , key: ");
                                    sb.append(str);
                                    ExceptionMonitor.ensureNotReachHere(StringBuilderCache.release(sb));
                                }
                            }

                            public final void LJIIIZ(JsonObject jsonObject, String str, boolean z) {
                                float asFloat;
                                try {
                                    JsonElement jsonElement = jsonObject.get(str);
                                    boolean zLJFF = LJFF(str, z, false);
                                    if (jsonElement != null) {
                                        Float f = (Float) C02EL.LJFF().LJIIIZ().LIZ(str, jsonElement, Float.class);
                                        if (f != null) {
                                            asFloat = f.floatValue();
                                        } else {
                                            asFloat = jsonElement.getAsFloat();
                                        }
                                        if (asFloat != C02F2.INSTANCE.getKeva().getFloat(str, asFloat - 1.0f)) {
                                            C02F2.INSTANCE.storeFloatValue(str, asFloat);
                                            if (zLJFF) {
                                                Object obj = ConfigCacheManager.LIZ;
                                                ConfigCacheManager.LIZLLL(Float.valueOf(asFloat), str);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    if (C02F2.INSTANCE.contains(str)) {
                                        C02F2.INSTANCE.erase(str);
                                    }
                                    if (zLJFF) {
                                        ConfigCacheManager.LIZJ(str);
                                    }
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.ie.abm.datacenter.sto1.SaveConfigValueV2", "saveFloatValue", "java/lang/Throwable", ProfileManager.VERSION);
                                    ExceptionMonitor.ensureNotReachHere(th + "  , key: " + str);
                                }
                            }

                            public final void LJIIJJI(JsonObject jsonObject, String str, boolean z) {
                                int asInt;
                                try {
                                    JsonElement jsonElement = jsonObject.get(str);
                                    boolean zLJFF = LJFF(str, z, false);
                                    if (jsonElement != null) {
                                        Integer num = (Integer) C02EL.LJFF().LJIIIZ().LIZ(str, jsonElement, Integer.class);
                                        if (num != null) {
                                            asInt = num.intValue();
                                        } else {
                                            JsonPrimitive asJsonPrimitive = jsonElement.getAsJsonPrimitive();
                                            if (asJsonPrimitive.isBoolean()) {
                                                asInt = asJsonPrimitive.getAsBoolean();
                                            } else {
                                                asInt = asJsonPrimitive.getAsInt();
                                            }
                                        }
                                        if (asInt != C02F2.INSTANCE.getKeva().getInt(str, asInt - 1)) {
                                            C02F2.INSTANCE.storeIntValue(str, asInt);
                                            if (zLJFF) {
                                                Object obj = ConfigCacheManager.LIZ;
                                                ConfigCacheManager.LIZLLL(Integer.valueOf(asInt), str);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    if (C02F2.INSTANCE.contains(str)) {
                                        C02F2.INSTANCE.erase(str);
                                    }
                                    if (zLJFF) {
                                        ConfigCacheManager.LIZJ(str);
                                    }
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.ie.abm.datacenter.sto1.SaveConfigValueV2", "saveIntValue", "java/lang/Throwable", ProfileManager.VERSION);
                                    ExceptionMonitor.ensureNotReachHere(th + "  , key: " + str);
                                }
                            }

                            public final void LJIIL(JsonObject jsonObject, String str, boolean z) {
                                long asLong;
                                try {
                                    JsonElement jsonElement = jsonObject.get(str);
                                    boolean zLJFF = LJFF(str, z, false);
                                    if (jsonElement != null) {
                                        Long l = (Long) C02EL.LJFF().LJIIIZ().LIZ(str, jsonElement, Long.class);
                                        if (l != null) {
                                            asLong = l.longValue();
                                        } else {
                                            asLong = jsonElement.getAsLong();
                                        }
                                        if (asLong != C02F2.INSTANCE.getKeva().getLong(str, asLong - 1)) {
                                            C02F2.INSTANCE.storeLongValue(str, asLong);
                                            if (zLJFF) {
                                                Object obj = ConfigCacheManager.LIZ;
                                                ConfigCacheManager.LIZLLL(Long.valueOf(asLong), str);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    if (C02F2.INSTANCE.contains(str)) {
                                        C02F2.INSTANCE.erase(str);
                                    }
                                    if (zLJFF) {
                                        ConfigCacheManager.LIZJ(str);
                                    }
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.ie.abm.datacenter.sto1.SaveConfigValueV2", "saveLongValue", "java/lang/Throwable", ProfileManager.VERSION);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(th);
                                    sb.append("  , key: ");
                                    sb.append(str);
                                    ExceptionMonitor.ensureNotReachHere(StringBuilderCache.release(sb));
                                }
                            }

                            public final void LJIILIIL(JsonObject jsonObject, String str, boolean z) {
                                try {
                                    JsonElement jsonElement = jsonObject.get(str);
                                    boolean zLJFF = LJFF(str, z, false);
                                    if (jsonElement != null) {
                                        String[] strArr = (String[]) C02EL.LJFF().LJIIIZ().LIZ(str, jsonElement, String[].class);
                                        if (strArr == null) {
                                            strArr = (String[]) C02F2.INSTANCE.getGson().fromJson(jsonElement, String[].class);
                                        }
                                        if (!Arrays.equals(strArr, C02F2.INSTANCE.getKeva().getStringArray(str, null))) {
                                            C02F2.INSTANCE.storeStringArrayValue(str, strArr);
                                            if (zLJFF) {
                                                ConfigCacheManager.LIZLLL(strArr, str);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    if (jsonObject.has(str)) {
                                        if (C02F2.INSTANCE.getKeva().getStringArray(str, null) != null) {
                                            C02F2.INSTANCE.storeStringArrayValue(str, null);
                                            if (zLJFF) {
                                                ConfigCacheManager.LIZLLL(null, str);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    if (C02F2.INSTANCE.contains(str)) {
                                        C02F2.INSTANCE.erase(str);
                                    }
                                    if (zLJFF) {
                                        ConfigCacheManager.LIZJ(str);
                                    }
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.ie.abm.datacenter.sto1.SaveConfigValueV2", "saveStringArrayValue", "java/lang/Throwable", ProfileManager.VERSION);
                                    ExceptionMonitor.ensureNotReachHere(th + "  , key: " + str);
                                }
                            }

                            public final void LJIILJJIL(JsonObject jsonObject, String str, boolean z) {
                                try {
                                    JsonElement jsonElement = jsonObject.get(str);
                                    boolean zLJFF = LJFF(str, z, true);
                                    if (jsonElement != null) {
                                        String asString = (String) C02EL.LJFF().LJIIIZ().LIZ(str, jsonElement, String.class);
                                        if (asString == null) {
                                            asString = jsonElement.getAsString();
                                        }
                                        String string = C02F2.INSTANCE.getKeva().getString(str, null);
                                        if ((asString == null && string != null) || !Objects.equals(asString, string)) {
                                            C02F2.INSTANCE.storeStringValue(str, asString);
                                            if (zLJFF) {
                                                ConfigCacheManager.LIZLLL(asString, str);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    if (jsonObject.has(str)) {
                                        if (C02F2.INSTANCE.getKeva().getString(str, null) != null) {
                                            C02F2.INSTANCE.storeStringValue(str, null);
                                            if (zLJFF) {
                                                ConfigCacheManager.LIZLLL(null, str);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    if (C02F2.INSTANCE.contains(str)) {
                                        C02F2.INSTANCE.erase(str);
                                    }
                                    if (zLJFF) {
                                        ConfigCacheManager.LIZJ(str);
                                    }
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.ie.abm.datacenter.sto1.SaveConfigValueV2", "saveStringValue", "java/lang/Throwable", ProfileManager.VERSION);
                                    ExceptionMonitor.ensureNotReachHere(th + "  , key: " + str);
                                }
                            }

                            public static void LJ(String str, Map map, Set set, Set set2) {
                                HashSet hashSet = (HashSet) set;
                                hashSet.add(str);
                                ((HashSet) set2).add(str);
                                for (String str2 : (Set) ((HashMap) map).get(str)) {
                                    if (!hashSet.contains(str2)) {
                                        LJ(str2, map, set, set2);
                                    }
                                }
                            }
                        };
                    } else {
                        LIZ = new C02EH();
                    }
                }
            }
        }
        return LIZ;
    }
}
