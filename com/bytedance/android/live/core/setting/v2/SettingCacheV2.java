package com.bytedance.android.live.core.setting.v2;

import O.O;
import X.C345750DaE;
import X.C937090aNs;
import X.C937280aOB;
import X.C937720aOt;
import X.C937730aOu;
import X.C937760aOx;
import X.C937780aOz;
import X.C937830aP4;
import com.bytedance.android.live.core.setting.v2.cache.ICacheManger$CacheType;
import com.bytedance.android.live.core.setting.v2.cache.ICacheManger$Operation;
import com.bytedance.android.live.core.setting.v2.update.SettingIncStrategy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class SettingCacheV2 {
    public static final SettingCacheV2 LIZ = new SettingCacheV2();

    public static Map LIZJ() {
        return SettingIncStrategy.LIZ.LIZ.LIZ.LJFF();
    }

    public final String getCacheRate() {
        C937760aOx c937760aOx = SettingIncStrategy.LIZ;
        return SettingIncStrategy.LIZ.LIZ.LJFF;
    }

    public final void stopCalculateCacheRate() {
        C937760aOx c937760aOx = SettingIncStrategy.LIZ;
        SettingIncStrategy.LIZ.LIZ.LIZIZ();
    }

    public static Object LJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (StringsKt__StringsJVMKt.startsWith$default(key, "__origin_Type__", false, 2, null)) {
            return SettingIncStrategy.LIZ.LIZ.LIZ.LJ().get(key);
        }
        return LIZJ().get(key);
    }

    public final void tryCalculateCacheRateInterval(long j) {
        C937780aOz c937780aOz = SettingIncStrategy.LIZ.LIZ;
        if (!c937780aOz.LIZJ) {
            if (c937780aOz.LIZLLL == null) {
                c937780aOz.LIZLLL = new PthreadHandlerThreadV2("LocalUpdateMangerThread", 0);
            }
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = c937780aOz.LIZLLL;
            if (pthreadHandlerThreadV2 != null) {
                ThreadMethodProxy.start(pthreadHandlerThreadV2);
                if (c937780aOz.LJ == null) {
                    TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
                    QmiHandler.setName2(transmitHandler, "LocalUpdateManger_tryCalculateCacheRateInterval_mWorkHandler");
                    c937780aOz.LJ = transmitHandler;
                }
            }
            TransmitHandler transmitHandler2 = c937780aOz.LJ;
            if (transmitHandler2 != null) {
                c937780aOz.LJI = true;
                if (j < 60000) {
                    j = 60000;
                }
                transmitHandler2.postDelayed(c937780aOz.LJII, j);
            }
            c937780aOz.LIZJ = true;
        }
    }

    public static boolean LIZ(String key, ICacheManger$CacheType valueCacheType) {
        C937760aOx c937760aOx = SettingIncStrategy.LIZ;
        c937760aOx.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(valueCacheType, "valueCacheType");
        int i = C937830aP4.LIZ[valueCacheType.ordinal()];
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        return false;
                    }
                    return c937760aOx.LJ.containsKey(key);
                }
                return c937760aOx.LIZLLL.containsKey(key);
            }
            return c937760aOx.LIZIZ.containsKey(key);
        }
        return c937760aOx.LIZJ.containsKey(key);
    }

    public static void LJIIJ(ICacheManger$CacheType iCacheManger$CacheType, ICacheManger$Operation iCacheManger$Operation, Map map) {
        SettingIncStrategy.LIZ.LIZIZ(iCacheManger$CacheType, iCacheManger$Operation, map);
    }

    public static boolean LIZIZ(String str, Type type, boolean z) {
        Object objLJIIIIZZ = LJIIIIZZ(str, Boolean.valueOf(z), type, ICacheManger$CacheType.LOCAL_CACHE);
        if (objLJIIIIZZ != null) {
            if (objLJIIIIZZ instanceof Unit) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SettingCacheV2 getBooleanError,value is kotlin.Unit,return defValue,key=");
                sb.append(str);
                sb.append(", defValue=");
                sb.append(z);
                C937280aOB.LIZJ(StringBuilderCache.release(sb));
            } else {
                return C937720aOt.LIZ(objLJIIIIZZ, z);
            }
        }
        return z;
    }

    public static String LJFF(Type type, String str, String str2) {
        Object objLJIIIIZZ = LJIIIIZZ(str, str2, type, ICacheManger$CacheType.LOCAL_CACHE);
        if (objLJIIIIZZ instanceof String) {
            return (String) objLJIIIIZZ;
        }
        if (objLJIIIIZZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SettingCacheV2 getStringError, value is not String，key=");
            sb.append(str);
            sb.append(", value=");
            sb.append(objLJIIIIZZ);
            C937280aOB.LIZLLL("_MAIN", StringBuilderCache.release(sb));
            str2 = GsonProtectorUtils.toJson(C345750DaE.LIZ, objLJIIIIZZ);
        }
        Intrinsics.checkNotNullExpressionValue(str2, "{\n                if (va…          }\n            }");
        return str2;
    }

    public static Object LJI(String key, Object obj, Type type) {
        Object objLJI;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            C937760aOx c937760aOx = SettingIncStrategy.LIZ;
            Object obj2 = null;
            if (c937760aOx.LIZ(key)) {
                C937780aOz c937780aOz = c937760aOx.LIZ;
                c937780aOz.LIZ();
                C937730aOu c937730aOu = c937780aOz.LIZIZ;
                if (c937730aOu != null) {
                    objLJI = c937730aOu.LJI(key, obj, type);
                } else {
                    objLJI = null;
                }
                if (objLJI != null) {
                    obj2 = objLJI;
                }
                if (obj2 == null) {
                    return obj;
                }
            }
            return obj2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.set.v2.SettingCacheV2", "getTestUpdateValue", "java/lang/Exception", ProfileManager.VERSION);
            C937280aOB.LIZJ(O.C("key = ", key, e.getLocalizedMessage()));
            return obj;
        }
    }

    public static Object LIZLLL(String str, Object obj, Type type) {
        Class<?> cls;
        ICacheManger$CacheType iCacheManger$CacheType = ICacheManger$CacheType.OBJECT;
        if (LIZ(str, iCacheManger$CacheType)) {
            Object objLJIIIIZZ = LJIIIIZZ(str, obj, type, iCacheManger$CacheType);
            if ((type instanceof Class) && (cls = (Class) type) != null && objLJIIIIZZ != null && objLJIIIIZZ.getClass().isAssignableFrom(cls)) {
                return objLJIIIIZZ;
            }
        }
        Object objLJIIIIZZ2 = LJIIIIZZ(str, obj, type, ICacheManger$CacheType.LOCAL_CACHE);
        if (objLJIIIIZZ2 == null) {
            if (obj == null) {
                ICacheManger$Operation iCacheManger$Operation = ICacheManger$Operation.MINUS;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(str, "");
                LJIIJ(iCacheManger$CacheType, iCacheManger$Operation, linkedHashMap);
                return obj;
            }
        } else {
            obj = objLJIIIIZZ2;
        }
        ICacheManger$Operation iCacheManger$Operation2 = ICacheManger$Operation.PLUS;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put(str, obj);
        LJIIJ(iCacheManger$CacheType, iCacheManger$Operation2, linkedHashMap2);
        return obj;
    }

    public static Object LJII(String key, Type type, boolean z) {
        Object obj;
        Intrinsics.checkNotNullParameter(key, "key");
        if (z && SettingIncStrategy.LIZ.LIZ(key)) {
            Object objLJI = LJI(key, null, type);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getValue 从test开始获取值，key=");
            sb.append(key);
            sb.append(", value = ");
            sb.append(objLJI);
            C937280aOB.LIZLLL("_TEST", StringBuilderCache.release(sb));
            if (objLJI == null) {
                return null;
            }
            return objLJI;
        }
        ICacheManger$CacheType iCacheManger$CacheType = ICacheManger$CacheType.TRANSIENT;
        if (LIZ(key, iCacheManger$CacheType)) {
            Object objLJIIIIZZ = LJIIIIZZ(key, null, type, iCacheManger$CacheType);
            if (objLJIIIIZZ == null) {
                return null;
            }
            return C345750DaE.LIZ(objLJIIIIZZ, type);
        }
        if (!LIZJ().containsKey(key) || (obj = LIZJ().get(key)) == null) {
            return null;
        }
        SettingCacheV2 settingCacheV2 = LIZ;
        ICacheManger$Operation iCacheManger$Operation = ICacheManger$Operation.PLUS;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(key, obj);
        settingCacheV2.getClass();
        LJIIJ(iCacheManger$CacheType, iCacheManger$Operation, linkedHashMap);
        return C345750DaE.LIZ(obj, type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0056  */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Float] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Long] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIIJJI(java.lang.reflect.Type r5, java.lang.String r6, java.lang.String r7) {
        /*
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            if (r7 == 0) goto L81
            int r0 = r7.length()
            if (r0 == 0) goto L81
            X.0aOx r4 = com.bytedance.android.live.core.setting.v2.update.SettingIncStrategy.LIZ
            com.bytedance.android.live.core.setting.v2.cache.ICacheManger$Operation r3 = com.bytedance.android.live.core.setting.v2.cache.ICacheManger$Operation.PLUS
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            java.lang.Class<java.lang.Boolean> r0 = java.lang.Boolean.class
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 != 0) goto L78
            java.lang.Class r0 = java.lang.Boolean.TYPE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 != 0) goto L78
            java.lang.Class<java.lang.Integer> r0 = java.lang.Integer.class
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 != 0) goto L6f
            java.lang.Class r0 = java.lang.Integer.TYPE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 != 0) goto L6f
            java.lang.Class<java.lang.Float> r0 = java.lang.Float.class
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 != 0) goto L66
            java.lang.Class r0 = java.lang.Float.TYPE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 != 0) goto L66
            java.lang.Class<java.lang.Long> r0 = java.lang.Long.class
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 != 0) goto L56
            java.lang.Class r0 = java.lang.Long.TYPE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto L5e
        L56:
            long r0 = java.lang.Long.parseLong(r7)
            java.lang.Long r7 = java.lang.Long.valueOf(r0)
        L5e:
            r2.put(r6, r7)
            boolean r0 = r4.LIZLLL(r3, r2)
            return r0
        L66:
            float r0 = java.lang.Float.parseFloat(r7)
            java.lang.Float r7 = java.lang.Float.valueOf(r0)
            goto L5e
        L6f:
            int r0 = java.lang.Integer.parseInt(r7)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
            goto L5e
        L78:
            boolean r0 = java.lang.Boolean.parseBoolean(r7)
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r0)
            goto L5e
        L81:
            X.0aOx r3 = com.bytedance.android.live.core.setting.v2.update.SettingIncStrategy.LIZ
            com.bytedance.android.live.core.setting.v2.cache.ICacheManger$Operation r2 = com.bytedance.android.live.core.setting.v2.cache.ICacheManger$Operation.MINUS
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            java.lang.String r0 = ""
            r1.put(r6, r0)
            boolean r0 = r3.LIZLLL(r2, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.core.setting.v2.SettingCacheV2.LJIIJJI(java.lang.reflect.Type, java.lang.String, java.lang.String):boolean");
    }

    public static Object LJIIIIZZ(String key, Object obj, Type type, ICacheManger$CacheType valueCacheType) {
        C937760aOx c937760aOx = SettingIncStrategy.LIZ;
        c937760aOx.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(valueCacheType, "valueCacheType");
        try {
            int i = C937830aP4.LIZ[valueCacheType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                return c937760aOx.LJ.get(key);
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        return c937760aOx.LIZLLL.get(key);
                    }
                    return c937760aOx.LIZIZ.get(key);
                }
                return c937760aOx.LIZJ.get(key);
            }
            C937780aOz c937780aOz = c937760aOx.LIZ;
            c937780aOz.getClass();
            return c937780aOz.LIZ.LJI(key, obj, type);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.set.v2.ca.CacheManger", "gva", "java/lang/Exception", ProfileManager.VERSION);
            C937280aOB.LIZLLL("_MAIN", "CacheManger getValue exception，key=" + key + " , error info = " + e.getStackTrace());
            return null;
        }
    }

    public static Object LJIIIZ(String key, Object obj, Type type, boolean z, boolean z2, boolean z3) throws JSONException {
        String string;
        String string2;
        String string3;
        Object objLIZLLL;
        Long l;
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj2 = null;
        if (z2) {
            try {
                if (SettingIncStrategy.LIZ.LIZ(key)) {
                    return LJI(key, obj, type);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.set.v2.SettingCacheV2", "gva", "java/lang/Exception", ProfileManager.VERSION);
                C937090aNs.LIZ("SettingCacheV2", e);
                if (type != null) {
                    string = type.toString();
                } else {
                    string = null;
                }
                if (obj != null) {
                    string2 = obj.toString();
                } else {
                    string2 = null;
                }
                Object objLJ = LJ(key);
                if (objLJ != null) {
                    string3 = objLJ.toString();
                } else {
                    string3 = null;
                }
                String message = e.getMessage();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("status_code", 1);
                jSONObject.put("key", key);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("default_value", string2);
                jSONObject2.put("origin_value", string3);
                jSONObject2.put("type", string);
                jSONObject2.put("msg", message);
                C937090aNs.LIZLLL("ttlive_setting_get_local_value_exception", jSONObject, null, jSONObject2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("statusCode = ");
                sb.append(1);
                sb.append(", key = ");
                sb.append(key);
                sb.append(", msg = ");
                sb.append(message);
                sb.append(", origin_value=");
                sb.append(string3);
                C937280aOB.LIZLLL("_SLADAR", StringBuilderCache.release(sb));
                return obj;
            }
        }
        if (obj == null) {
            return LJII(key, type, z2);
        }
        if (z) {
            ICacheManger$CacheType iCacheManger$CacheType = ICacheManger$CacheType.STICKY;
            if (LIZ(key, iCacheManger$CacheType)) {
                Object objLJIIIIZZ = LJIIIIZZ(key, obj, type, iCacheManger$CacheType);
                if (objLJIIIIZZ != null) {
                    obj2 = objLJIIIIZZ;
                }
                if (obj2 != null) {
                    return obj2;
                }
                return obj;
            }
        }
        if (z3) {
            ICacheManger$CacheType iCacheManger$CacheType2 = ICacheManger$CacheType.PRELOAD_CACHE;
            if (LIZ(key, iCacheManger$CacheType2)) {
                Object objLJIIIIZZ2 = LJIIIIZZ(key, obj, type, iCacheManger$CacheType2);
                if (objLJIIIIZZ2 != null) {
                    obj2 = objLJIIIIZZ2;
                }
                if (obj2 != null) {
                    return obj2;
                }
                return obj;
            }
        }
        if (Intrinsics.areEqual(type, Boolean.class)) {
            objLIZLLL = Boolean.valueOf(LIZIZ(key, type, ((Boolean) obj).booleanValue()));
        } else if (Intrinsics.areEqual(type, String.class)) {
            objLIZLLL = LJFF(type, key, (String) obj);
        } else if (Intrinsics.areEqual(type, Integer.class)) {
            objLIZLLL = LJIIIIZZ(key, obj, type, ICacheManger$CacheType.LOCAL_CACHE);
            if (objLIZLLL == null) {
                objLIZLLL = obj;
            }
            if (objLIZLLL instanceof Long) {
                l = (Long) objLIZLLL;
            } else {
                l = null;
            }
            if (l != null) {
                objLIZLLL = Integer.valueOf((int) l.longValue());
            }
        } else if (Intrinsics.areEqual(type, Float.class)) {
            Object objLJIIIIZZ3 = LJIIIIZZ(key, obj, type, ICacheManger$CacheType.LOCAL_CACHE);
            if (objLJIIIIZZ3 == null) {
                objLJIIIIZZ3 = obj;
            }
            objLIZLLL = Float.valueOf(C937720aOt.LIZJ(((Float) obj).floatValue(), objLJIIIIZZ3.toString()));
        } else if (Intrinsics.areEqual(type, Long.class)) {
            objLIZLLL = LJIIIIZZ(key, obj, type, ICacheManger$CacheType.LOCAL_CACHE);
            if (objLIZLLL == null) {
                objLIZLLL = obj;
            }
        } else {
            objLIZLLL = LIZLLL(key, obj, type);
        }
        if (objLIZLLL == null) {
            objLIZLLL = null;
        }
        if (z && objLIZLLL != null) {
            ICacheManger$CacheType iCacheManger$CacheType3 = ICacheManger$CacheType.STICKY;
            ICacheManger$Operation iCacheManger$Operation = ICacheManger$Operation.PLUS;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(key, objLIZLLL);
            LJIIJ(iCacheManger$CacheType3, iCacheManger$Operation, linkedHashMap);
        }
        if (z3 && objLIZLLL != null) {
            ICacheManger$CacheType iCacheManger$CacheType4 = ICacheManger$CacheType.PRELOAD_CACHE;
            ICacheManger$Operation iCacheManger$Operation2 = ICacheManger$Operation.PLUS;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put(key, objLIZLLL);
            LJIIJ(iCacheManger$CacheType4, iCacheManger$Operation2, linkedHashMap2);
        }
        if (objLIZLLL != null) {
            return objLIZLLL;
        }
        return obj;
    }
}
