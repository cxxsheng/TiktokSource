package X;

import com.GlobalProxyLancet;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ConfigItem;
import com.bytedance.ies.abmock.datacenter.plugin.BaseConfigPlugin;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.02EH, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02EH implements InterfaceC611302Jw {
    public static boolean LIZ;
    public static JsonObject LIZIZ;

    @Override // X.InterfaceC611302Jw
    public final boolean LIZ() {
        return LIZ;
    }

    @Override // X.InterfaceC611302Jw
    public final void LIZLLL() {
        if (C461700Hwr.LIZJ() && C461700Hwr.LIZJ != null) {
            C461700Hwr.LJ(this);
            return;
        }
        JsonObject jsonObject = LIZIZ;
        if (jsonObject == null) {
            return;
        }
        saveForPlugins(jsonObject);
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

    private void saveForPlugins(JsonObject jsonObject) {
        Map<String, ConfigItem> configMap;
        Map<BaseConfigPlugin, Boolean> map = C02EI.LIZ().LIZ;
        Map<String, ConfigItem> map2 = AnonymousClass0000.LIZ;
        for (Map.Entry entry : ((ConcurrentHashMap) map).entrySet()) {
            if (!((Boolean) entry.getValue()).booleanValue() && (configMap = ((BaseConfigPlugin) entry.getKey()).getConfigMap()) != null) {
                for (Map.Entry<String, ConfigItem> entry2 : configMap.entrySet()) {
                    String key = entry2.getKey();
                    if (map2 == null || !((HashMap) map2).containsKey(key)) {
                        switch (C01SM.LIZ[entry2.getValue().type.ordinal()]) {
                            case 1:
                                LJ(jsonObject, key);
                                break;
                            case 2:
                                LJIIIIZZ(jsonObject, key);
                                break;
                            case 3:
                                LJIIIZ(jsonObject, key);
                                break;
                            case 4:
                                LJI(jsonObject, key);
                                break;
                            case 5:
                                LJII(jsonObject, key);
                                break;
                            case 6:
                                LJIIJJI(jsonObject, key);
                                break;
                            case 7:
                                LJIIJ(jsonObject, key);
                                break;
                            default:
                                LJFF(jsonObject, key);
                                break;
                        }
                    }
                }
            }
        }
    }

    public static void LJ(JsonObject jsonObject, String str) {
        boolean asBoolean;
        try {
            JsonElement jsonElement = jsonObject.get(str);
            if (jsonElement != null) {
                Boolean bool = (Boolean) C02EL.LJFF().LJIIIZ().LIZ(str, jsonElement, Boolean.class);
                boolean z = true;
                if (bool != null) {
                    asBoolean = bool.booleanValue();
                } else {
                    JsonPrimitive asJsonPrimitive = jsonElement.getAsJsonPrimitive();
                    if (asJsonPrimitive.isNumber()) {
                        if (asJsonPrimitive.getAsInt() != 0) {
                            asBoolean = true;
                        } else {
                            asBoolean = false;
                        }
                    } else {
                        asBoolean = asJsonPrimitive.getAsBoolean();
                    }
                }
                C02F2 c02f2 = C02F2.INSTANCE;
                if (asBoolean) {
                    z = false;
                }
                if (asBoolean != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getBooleanValue(c02f2, str, z)) {
                    C02F2.INSTANCE.storeBooleanValue(str, asBoolean);
                    return;
                }
                return;
            }
            if (C02F2.INSTANCE.contains(str)) {
                C02F2.INSTANCE.erase(str);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.abm.datacenter.sto1.SaveConfigValueV1", "saveBooleanValue", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionMonitor.ensureNotReachHere(th + "  , key: " + str);
        }
    }

    public static void LJFF(JsonObject jsonObject, String str) {
        try {
            JsonElement jsonElement = jsonObject.get(str);
            if (jsonElement != null) {
                String string = (String) C02EL.LJFF().LJIIIZ().LIZ(str, jsonElement, String.class);
                if (string == null) {
                    string = jsonElement.toString();
                }
                String strCom_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getStringValue = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getStringValue(C02F2.INSTANCE, str, null);
                if ((string == null && strCom_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getStringValue != null) || !Objects.equals(string, strCom_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getStringValue)) {
                    C02F2.INSTANCE.storeStringValue(str, string);
                    return;
                }
                return;
            }
            if (jsonObject.has(str)) {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getStringValue(C02F2.INSTANCE, str, null) != null) {
                    C02F2.INSTANCE.storeStringValue(str, null);
                }
            } else if (C02F2.INSTANCE.contains(str)) {
                C02F2.INSTANCE.erase(str);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.abm.datacenter.sto1.SaveConfigValueV1", "saveCustomTypeValue", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionMonitor.ensureNotReachHere(th + "  , key: " + str);
        }
    }

    public static void LJI(JsonObject jsonObject, String str) {
        double asDouble;
        try {
            JsonElement jsonElement = jsonObject.get(str);
            if (jsonElement != null) {
                Double d = (Double) C02EL.LJFF().LJIIIZ().LIZ(str, jsonElement, Double.class);
                if (d != null) {
                    asDouble = d.doubleValue();
                } else {
                    asDouble = jsonElement.getAsDouble();
                }
                if (asDouble != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getDoubleValue(C02F2.INSTANCE, str, asDouble - 1.0d)) {
                    C02F2.INSTANCE.storeDoubleValue(str, asDouble);
                    return;
                }
                return;
            }
            if (C02F2.INSTANCE.contains(str)) {
                C02F2.INSTANCE.erase(str);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.abm.datacenter.sto1.SaveConfigValueV1", "saveDoubleValue", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(th);
            sb.append("  , key: ");
            sb.append(str);
            ExceptionMonitor.ensureNotReachHere(StringBuilderCache.release(sb));
        }
    }

    public static void LJII(JsonObject jsonObject, String str) {
        float asFloat;
        try {
            JsonElement jsonElement = jsonObject.get(str);
            if (jsonElement != null) {
                Float f = (Float) C02EL.LJFF().LJIIIZ().LIZ(str, jsonElement, Float.class);
                if (f != null) {
                    asFloat = f.floatValue();
                } else {
                    asFloat = jsonElement.getAsFloat();
                }
                if (asFloat != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getFloatValue(C02F2.INSTANCE, str, asFloat - 1.0f)) {
                    C02F2.INSTANCE.storeFloatValue(str, asFloat);
                    return;
                }
                return;
            }
            if (C02F2.INSTANCE.contains(str)) {
                C02F2.INSTANCE.erase(str);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.abm.datacenter.sto1.SaveConfigValueV1", "saveFloatValue", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionMonitor.ensureNotReachHere(th + "  , key: " + str);
        }
    }

    public static void LJIIIIZZ(JsonObject jsonObject, String str) {
        int asInt;
        try {
            JsonElement jsonElement = jsonObject.get(str);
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
                if (asInt != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getIntValue(C02F2.INSTANCE, str, asInt - 1)) {
                    C02F2.INSTANCE.storeIntValue(str, asInt);
                    return;
                }
                return;
            }
            if (C02F2.INSTANCE.contains(str)) {
                C02F2.INSTANCE.erase(str);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.abm.datacenter.sto1.SaveConfigValueV1", "saveIntValue", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionMonitor.ensureNotReachHere(th + "  , key: " + str);
        }
    }

    public static void LJIIIZ(JsonObject jsonObject, String str) {
        long asLong;
        try {
            JsonElement jsonElement = jsonObject.get(str);
            if (jsonElement != null) {
                Long l = (Long) C02EL.LJFF().LJIIIZ().LIZ(str, jsonElement, Long.class);
                if (l != null) {
                    asLong = l.longValue();
                } else {
                    asLong = jsonElement.getAsLong();
                }
                if (asLong != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getLongValue(C02F2.INSTANCE, str, asLong - 1)) {
                    C02F2.INSTANCE.storeLongValue(str, asLong);
                    return;
                }
                return;
            }
            if (C02F2.INSTANCE.contains(str)) {
                C02F2.INSTANCE.erase(str);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.abm.datacenter.sto1.SaveConfigValueV1", "saveLongValue", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(th);
            sb.append("  , key: ");
            sb.append(str);
            ExceptionMonitor.ensureNotReachHere(StringBuilderCache.release(sb));
        }
    }

    public static void LJIIJ(JsonObject jsonObject, String str) {
        try {
            JsonElement jsonElement = jsonObject.get(str);
            if (jsonElement != null) {
                String[] strArr = (String[]) C02EL.LJFF().LJIIIZ().LIZ(str, jsonElement, String[].class);
                if (strArr == null) {
                    strArr = (String[]) C02F2.INSTANCE.getGson().fromJson(jsonElement, String[].class);
                }
                if (!Arrays.equals(strArr, C02F2.INSTANCE.getStringArrayValue(str))) {
                    C02F2.INSTANCE.storeStringArrayValue(str, strArr);
                    return;
                }
                return;
            }
            if (jsonObject.has(str)) {
                if (C02F2.INSTANCE.getStringArrayValue(str) != null) {
                    C02F2.INSTANCE.storeStringArrayValue(str, null);
                }
            } else if (C02F2.INSTANCE.contains(str)) {
                C02F2.INSTANCE.erase(str);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.abm.datacenter.sto1.SaveConfigValueV1", "saveStringArrayValue", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionMonitor.ensureNotReachHere(th + "  , key: " + str);
        }
    }

    public static void LJIIJJI(JsonObject jsonObject, String str) {
        try {
            JsonElement jsonElement = jsonObject.get(str);
            if (jsonElement != null) {
                String asString = (String) C02EL.LJFF().LJIIIZ().LIZ(str, jsonElement, String.class);
                if (asString == null) {
                    asString = jsonElement.getAsString();
                }
                String strCom_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getStringValue = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getStringValue(C02F2.INSTANCE, str, null);
                if ((asString == null && strCom_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getStringValue != null) || !Objects.equals(asString, strCom_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getStringValue)) {
                    C02F2.INSTANCE.storeStringValue(str, asString);
                    return;
                }
                return;
            }
            if (jsonObject.has(str)) {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getStringValue(C02F2.INSTANCE, str, null) != null) {
                    C02F2.INSTANCE.storeStringValue(str, null);
                }
            } else if (C02F2.INSTANCE.contains(str)) {
                C02F2.INSTANCE.erase(str);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.abm.datacenter.sto1.SaveConfigValueV1", "saveStringValue", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionMonitor.ensureNotReachHere(th + "  , key: " + str);
        }
    }

    @Override // X.InterfaceC611302Jw
    public final void LIZJ(JsonObject jsonObject, JsonObject jsonObject2) {
        LIZIZ = jsonObject;
        Map<String, ConfigItem> map = AnonymousClass0000.LIZ;
        Map<String, ConfigItem> map2 = AnonymousClass0000.LIZIZ;
        for (Map.Entry entry : ((HashMap) map).entrySet()) {
            String str = (String) entry.getKey();
            if (!((HashMap) map2).containsKey(str)) {
                switch (C01SM.LIZ[((ConfigItem) entry.getValue()).type.ordinal()]) {
                    case 1:
                        LJ(jsonObject, str);
                        break;
                    case 2:
                        LJIIIIZZ(jsonObject, str);
                        break;
                    case 3:
                        LJIIIZ(jsonObject, str);
                        break;
                    case 4:
                        LJI(jsonObject, str);
                        break;
                    case 5:
                        LJII(jsonObject, str);
                        break;
                    case 6:
                        LJIIJJI(jsonObject, str);
                        break;
                    case 7:
                        LJIIJ(jsonObject, str);
                        break;
                    default:
                        LJFF(jsonObject, str);
                        break;
                }
            }
        }
        saveForPlugins(jsonObject);
        LIZIZ(jsonObject);
        try {
            LIZ = true;
            C02F2.INSTANCE.storeBooleanValue("config_center_saved", true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.abm.datacenter.sto1.SaveConfigValueV1", "saveSuccessful", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionMonitor.ensureNotReachHere(th);
        }
    }
}
