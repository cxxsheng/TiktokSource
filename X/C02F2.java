package X;

import com.GlobalProxyLancet;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.datacenter.storage.ConfigCacheManager;
import com.bytedance.ies.abmock.datacenter.storage.ConfigCenterRepoV1;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.lancet.ConfigCenterRepoLancet;
import java.util.Map;

/* renamed from: X.02F2, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C02F2 {
    public static volatile C02F2 INSTANCE = getInstance();
    public Gson gson;

    public abstract Map<String, Object> buildNewMap(Map<String, Object> map);

    public abstract boolean contains(String str);

    public abstract void erase(String str);

    public abstract boolean getBooleanValue(String str, boolean z);

    public abstract double getDoubleValue(String str, double d);

    public abstract float getFloatValue(String str, float f);

    public abstract int getIntValue(String str, int i);

    public abstract Keva getKeva();

    public abstract long getLongValue(String str, long j);

    public abstract String[] getStringArrayValue(String str);

    public abstract String getStringValue(String str, String str2);

    public abstract String getStringValue(String str, String str2, boolean z);

    public abstract Object getValue(String str, Class cls);

    public abstract Object getValue(String str, Class cls, boolean z);

    public abstract void load();

    public abstract void storeBooleanValue(String str, boolean z);

    public abstract void storeDoubleValue(String str, double d);

    public abstract void storeFloatValue(String str, float f);

    public abstract void storeIntValue(String str, int i);

    public abstract void storeLongValue(String str, long j);

    public abstract void storeStringArrayValue(String str, String[] strArr);

    public abstract void storeStringValue(String str, String str2);

    public Gson getGson() {
        if (this.gson == null) {
            this.gson = new Gson();
        }
        return this.gson;
    }

    public static C02F2 getInstance() {
        if (INSTANCE == null) {
            synchronized (C02F2.class) {
                if (INSTANCE == null) {
                    if (C02F1.LIZ()) {
                        INSTANCE = new C02F2() { // from class: X.02F4
                            public final Keva LIZ;

                            @Override // X.C02F2
                            public final Keva getKeva() {
                                return this.LIZ;
                            }

                            @Override // X.C02F2
                            public final void load() {
                                this.LIZ.name();
                            }

                            {
                                System.nanoTime();
                                this.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("config_center_repo", 1);
                            }

                            @Override // X.C02F2
                            public final Map<String, Object> buildNewMap(Map<String, Object> map) {
                                return this.LIZ.buildNewMap(map);
                            }

                            @Override // X.C02F2
                            public final boolean contains(String str) {
                                return ConfigCacheManager.LIZIZ.containsKey((Object) str);
                            }

                            @Override // X.C02F2
                            public final void erase(String str) {
                                C1259150ilK.LIZ(str, true);
                                this.LIZ.erase(str);
                            }

                            @Override // X.C02F2
                            public final String[] getStringArrayValue(String str) {
                                Object objLIZIZ = ConfigCacheManager.LIZIZ(str);
                                if (objLIZIZ instanceof String[]) {
                                    return (String[]) objLIZIZ;
                                }
                                return null;
                            }

                            @Override // X.C02F2
                            public final String getStringValue(String str, String str2) {
                                return getStringValue(str, str2, false);
                            }

                            @Override // X.C02F2
                            public final Object getValue(String str, Class cls) {
                                return getValue(str, cls, false);
                            }

                            @Override // X.C02F2
                            public final void storeBooleanValue(String str, boolean z) {
                                this.LIZ.storeBoolean(str, z);
                            }

                            @Override // X.C02F2
                            public final void storeDoubleValue(String str, double d) {
                                this.LIZ.storeDouble(str, d);
                            }

                            @Override // X.C02F2
                            public final void storeFloatValue(String str, float f) {
                                this.LIZ.storeFloat(str, f);
                            }

                            @Override // X.C02F2
                            public final void storeIntValue(String str, int i) {
                                this.LIZ.storeInt(str, i);
                            }

                            @Override // X.C02F2
                            public final void storeLongValue(String str, long j) {
                                this.LIZ.storeLong(str, j);
                            }

                            @Override // X.C02F2
                            public final void storeStringArrayValue(String str, String[] strArr) {
                                this.LIZ.storeStringArray(str, strArr);
                            }

                            @Override // X.C02F2
                            public final boolean getBooleanValue(String str, boolean z) {
                                Object objLIZIZ = ConfigCacheManager.LIZIZ(str);
                                if (objLIZIZ instanceof Boolean) {
                                    return ((Boolean) objLIZIZ).booleanValue();
                                }
                                return z;
                            }

                            @Override // X.C02F2
                            public final double getDoubleValue(String str, double d) {
                                Object objLIZIZ = ConfigCacheManager.LIZIZ(str);
                                if (objLIZIZ instanceof Double) {
                                    return ((Double) objLIZIZ).doubleValue();
                                }
                                return d;
                            }

                            @Override // X.C02F2
                            public final float getFloatValue(String str, float f) {
                                Object objLIZIZ = ConfigCacheManager.LIZIZ(str);
                                if (objLIZIZ instanceof Float) {
                                    return ((Float) objLIZIZ).floatValue();
                                }
                                return f;
                            }

                            @Override // X.C02F2
                            public final int getIntValue(String str, int i) {
                                Object objLIZIZ = ConfigCacheManager.LIZIZ(str);
                                if (objLIZIZ instanceof Integer) {
                                    return ((Integer) objLIZIZ).intValue();
                                }
                                return i;
                            }

                            @Override // X.C02F2
                            public final long getLongValue(String str, long j) {
                                Object objLIZIZ = ConfigCacheManager.LIZIZ(str);
                                if (objLIZIZ instanceof Long) {
                                    return ((Long) objLIZIZ).longValue();
                                }
                                return j;
                            }

                            @Override // X.C02F2
                            public final void storeStringValue(String str, String str2) {
                                C1259150ilK.LIZ(str, false);
                                this.LIZ.storeString(str, str2);
                            }

                            @Override // X.C02F2
                            public final String getStringValue(String str, String str2, boolean z) {
                                Object objLIZIZ = ConfigCacheManager.LIZIZ(str);
                                if (objLIZIZ == C02EL.LIZ) {
                                    objLIZIZ = this.LIZ.getString(str, str2);
                                    if (z) {
                                        ConfigCacheManager.LIZLLL(objLIZIZ, str);
                                    }
                                }
                                if (objLIZIZ instanceof String) {
                                    return (String) objLIZIZ;
                                }
                                return this.LIZ.getString(str, str2);
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // X.C02F2
                            public final Object getValue(String str, Class cls, boolean z) {
                                C1259150ilK.LJI(cls, str);
                                if (!C1259150ilK.LIZJ && C1259150ilK.LIZIZ) {
                                    ConfigCenterRepoLancet.AbObjectInfo abObjectInfo = ConfigCenterRepoLancet.sInfo.get();
                                    try {
                                        abObjectInfo.key = str;
                                        abObjectInfo.type = cls;
                                        return LIZ(cls, str, z);
                                    } finally {
                                        abObjectInfo.key = null;
                                        abObjectInfo.type = null;
                                    }
                                }
                                return LIZ(cls, str, z);
                            }

                            public final Object LIZ(Class cls, String str, boolean z) {
                                boolean z2;
                                Object objCom_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson;
                                Object objCom_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson2 = null;
                                try {
                                    Object objLIZIZ = ConfigCacheManager.LIZIZ(str);
                                    if (objLIZIZ != null) {
                                        if (objLIZIZ == C02EL.LIZ) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        if (z2) {
                                            objLIZIZ = this.LIZ.getString(str, null);
                                        }
                                        if (objLIZIZ instanceof String) {
                                            objCom_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson(getGson(), (String) objLIZIZ, cls);
                                            if (!z2 || z) {
                                                ConfigCacheManager.LIZLLL(objCom_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson2, str);
                                                return objCom_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson2;
                                            }
                                        } else {
                                            if (cls.isInstance(objLIZIZ)) {
                                                return objLIZIZ;
                                            }
                                            try {
                                                objCom_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson(getGson(), getGson().toJson(objLIZIZ), cls);
                                                try {
                                                    ConfigCacheManager.LIZLLL(objCom_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson, str);
                                                    return objCom_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson;
                                                } catch (Throwable th) {
                                                    th = th;
                                                    try {
                                                        CatcherTrace.reportThrowable(th, "c.b.ie.abm.datacenter.sto1.ConfigCenterRepoV2", "com_bytedance_ies_abmock_datacenter_storage_ConfigCenterRepoV2__getValue$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                                                        ExceptionMonitor.ensureNotReachHere("throwable1" + th + "  , key = " + str);
                                                        Object objCom_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson(getGson(), this.LIZ.getString(str, null), cls);
                                                        ConfigCacheManager.LIZLLL(objCom_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson3, str);
                                                        return objCom_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson3;
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        objCom_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson2 = objCom_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson;
                                                        CatcherTrace.reportThrowable(th, "c.b.ie.abm.datacenter.sto1.ConfigCenterRepoV2", "com_bytedance_ies_abmock_datacenter_storage_ConfigCenterRepoV2__getValue$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                                                        ExceptionMonitor.ensureNotReachHere("throwable" + th + "  , key = " + str);
                                                        return objCom_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson2;
                                                    }
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                objCom_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson = null;
                                            }
                                        }
                                    }
                                    return objCom_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson2;
                                } catch (Throwable th4) {
                                    th = th4;
                                }
                            }
                        };
                    } else {
                        INSTANCE = new ConfigCenterRepoV1();
                    }
                }
            }
        }
        return INSTANCE;
    }
}
