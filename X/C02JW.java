package X;

import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.datacenter.interceptor.PreABMockInterceptor;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.lancet.LaunchABMonitorLancet;
import com.ss.android.ugc.aweme.launcher.config.impl.ABMockInitConfigImpl;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.02JW, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02JW extends C02EL {
    public static final Object LJIIIIZZ = new Object();
    public final Map<String, Object> LIZJ = new ConcurrentHashMap();
    public final Map<String, Object> LIZLLL = new ConcurrentHashMap();
    public final C02JX LJ = new C609202Jb<InterfaceC610202Jl>() { // from class: X.02JX
        @Override // X.C609202Jb
        public final InterfaceC610202Jl LIZIZ() {
            C02EK c02ekLIZ = LIZ();
            if (c02ekLIZ != null && c02ekLIZ.LIZJ() != null) {
                if (c02ekLIZ.LJ()) {
                    c02ekLIZ.LIZJ().init(ABMockInitConfigImpl.LJIIIIZZ().getApplication());
                }
                return c02ekLIZ.LIZJ();
            }
            return null;
        }
    };
    public final C609502Je LJFF = new C609202Jb<C02EK>() { // from class: X.02Je
        @Override // X.C609202Jb
        public final C02EK LIZIZ() {
            return C02F1.LJ();
        }
    };
    public final C609602Jf LJI = new C609202Jb<C610302Jm>() { // from class: X.02Jf
        @Override // X.C609202Jb
        public final C610302Jm LIZIZ() {
            return new C610302Jm(ServiceManager.get().getServices(PreABMockInterceptor.class));
        }
    };
    public final Gson LJII = new Gson();

    @Override // X.C02EL
    public final C610302Jm LJIIIZ() {
        return LIZ();
    }

    @Override // X.C02EL
    public final C02EK LJIIJ() {
        return LIZ();
    }

    @Override // X.C02EL
    public final void LJIILLIIL() {
        C02F2.INSTANCE.load();
        C02EM.LJ.LIZ.name();
    }

    @Override // X.C02EL
    public final void LIZ() {
        ((ConcurrentHashMap) this.LIZLLL).clear();
        for (Map.Entry entry : ((ConcurrentHashMap) this.LIZJ).entrySet()) {
            if (entry != null && entry.getValue() == LJIIIIZZ && entry.getKey() != null) {
                ((ConcurrentHashMap) this.LIZJ).remove(entry.getKey());
            }
        }
    }

    @Override // X.C02EL
    public final boolean LJIILL(String str) {
        return C02F2.INSTANCE.contains(str);
    }

    @Override // X.C02EL
    public final void LJIJ(String str) {
        if (str != null) {
            ((ConcurrentHashMap) this.LIZJ).remove(str);
            ((ConcurrentHashMap) this.LIZLLL).remove(str);
        }
    }

    @Override // X.C02EL
    public final void LJIILJJIL(C02EK c02ek, InterfaceC610202Jl interfaceC610202Jl) {
        LIZJ(c02ek);
        LIZJ(interfaceC610202Jl);
        Task.delay(2000L).continueWith(new Continuation<Void, Void>() { // from class: X.02JZ
            @Override // bolts.Continuation
            public final Void then(Task<Void> task) {
                C02EF.LJIIIIZZ.getClass();
                C02EF.LIZ();
                C02EF.LIZIZ(null);
                return null;
            }
        });
    }

    @Override // X.C02EL
    public final String[] LJIIJJI(String str, boolean z) {
        Object objLJIJI = LJIJI(str, String[].class);
        Object obj = LJIIIIZZ;
        if (objLJIJI == obj) {
            return null;
        }
        if (objLJIJI != null) {
            return (String[]) objLJIJI;
        }
        String[] stringArrayValue = C02F2.INSTANCE.getStringArrayValue(str);
        if (stringArrayValue == null) {
            LJIJJLI(str, obj, z, false);
            return stringArrayValue;
        }
        LJIJJLI(str, stringArrayValue, z, false);
        return stringArrayValue;
    }

    public final Object LJIJI(String str, Class cls) {
        Object objCom_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson;
        if (LaunchABMonitorLancet.isRecord()) {
            LaunchABMonitorLancet.addEventBody(str);
        }
        if (LIZ().enable() && (objCom_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson = LIZ().get(str)) != null) {
            if (cls != null) {
                if (!objCom_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson.getClass().isAssignableFrom(cls) && (objCom_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson instanceof JsonObject)) {
                    objCom_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson = GsonProtectorUtils.fromJson(this.LJII, (JsonElement) objCom_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson, (Class<Object>) cls);
                }
                if (!cls.isAssignableFrom(objCom_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson.getClass())) {
                    try {
                        objCom_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson(this.LJII, this.LJII.toJson(objCom_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson), cls);
                        return objCom_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.abm.datacenter.DataProviderV1", "com_bytedance_ies_abmock_datacenter_DataProviderV1__getValueFromMockOrCache$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        } else {
            objCom_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson = ((ConcurrentHashMap) this.LIZJ).get(str);
            if (objCom_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson == null) {
                return ((ConcurrentHashMap) this.LIZLLL).get(str);
            }
        }
        return objCom_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson;
    }

    @Override // X.C02EL
    public final void LJIIZILJ(Object obj, String str, boolean z) {
        LJIJJLI(str, obj, z, false);
    }

    @Override // X.C02EL
    public final String LJIIL(String str, String str2, boolean z) {
        Object objLJIJI = LJIJI(str, null);
        if (objLJIJI != null) {
            return (String) objLJIJI;
        }
        String strCom_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getStringValue = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getStringValue(C02F2.INSTANCE, str, str2);
        if (strCom_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getStringValue != null) {
            str2 = strCom_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getStringValue;
        }
        LJIJJLI(str, str2, z, false);
        return str2;
    }

    @Override // X.C02EL
    public final boolean LIZIZ(String str, boolean z, boolean z2) {
        Object objLJIJI = LJIJI(str, null);
        if (objLJIJI != null) {
            return ((Boolean) objLJIJI).booleanValue();
        }
        Boolean boolValueOf = Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getBooleanValue(C02F2.INSTANCE, str, z));
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(z);
        }
        LJIJJLI(str, boolValueOf, z2, false);
        return boolValueOf.booleanValue();
    }

    @Override // X.C02EL
    public final double LIZLLL(String str, double d, boolean z) {
        Object objLJIJI = LJIJI(str, null);
        if (objLJIJI != null) {
            return ((Double) objLJIJI).doubleValue();
        }
        Double dValueOf = Double.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getDoubleValue(C02F2.INSTANCE, str, d));
        if (dValueOf == null) {
            dValueOf = Double.valueOf(d);
        }
        LJIJJLI(str, dValueOf, z, false);
        return dValueOf.doubleValue();
    }

    @Override // X.C02EL
    public final float LJ(String str, float f, boolean z) {
        Object objLJIJI = LJIJI(str, null);
        if (objLJIJI != null) {
            return ((Float) objLJIJI).floatValue();
        }
        Float fValueOf = Float.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getFloatValue(C02F2.INSTANCE, str, f));
        if (fValueOf == null) {
            fValueOf = Float.valueOf(f);
        }
        LJIJJLI(str, fValueOf, z, false);
        return fValueOf.floatValue();
    }

    @Override // X.C02EL
    public final int LJI(String str, int i, boolean z) {
        Object objLJIJI = LJIJI(str, null);
        if (objLJIJI != null) {
            return ((Integer) objLJIJI).intValue();
        }
        Integer numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getIntValue(C02F2.INSTANCE, str, i));
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(i);
        }
        LJIJJLI(str, numValueOf, z, false);
        return numValueOf.intValue();
    }

    @Override // X.C02EL
    public final long LJII(String str, long j, boolean z) {
        Object objLJIJI = LJIJI(str, null);
        if (objLJIJI != null) {
            return ((Long) objLJIJI).longValue();
        }
        Long lValueOf = Long.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getLongValue(C02F2.INSTANCE, str, j));
        if (lValueOf == null) {
            lValueOf = Long.valueOf(j);
        }
        LJIJJLI(str, lValueOf, z, false);
        return lValueOf.longValue();
    }

    public final Object LJIJJ(String str, Class cls, Object obj) {
        String name = cls.getName();
        if (!name.equals("double")) {
            if (!name.equals("int")) {
                if (!name.equals("long")) {
                    if (!name.equals("boolean")) {
                        if (!name.equals("float")) {
                            if (!name.equals("[Ljava.lang.String;")) {
                                if (!name.equals("java.lang.String")) {
                                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getValue(C02F2.INSTANCE, str, cls);
                                }
                                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getStringValue(C02F2.INSTANCE, str, (String) obj);
                            }
                            return C02F2.INSTANCE.getStringArrayValue(str);
                        }
                        return Float.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getFloatValue(C02F2.INSTANCE, str, ((Float) obj).floatValue()));
                    }
                    return Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getBooleanValue(C02F2.INSTANCE, str, ((Boolean) obj).booleanValue()));
                }
                return Long.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getLongValue(C02F2.INSTANCE, str, ((Long) obj).longValue()));
            }
            return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getIntValue(C02F2.INSTANCE, str, ((Integer) obj).intValue()));
        }
        return Double.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getDoubleValue(C02F2.INSTANCE, str, ((Double) obj).doubleValue()));
    }

    @Override // X.C02EL
    public final Object LJIILIIL(String str, boolean z, boolean z2, Class cls) {
        Object objLJIJI = LJIJI(str, cls);
        Object obj = LJIIIIZZ;
        if (objLJIJI == obj) {
            return null;
        }
        if (objLJIJI != null) {
            return objLJIJI;
        }
        Object objCom_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getValue = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getValue(C02F2.INSTANCE, str, cls);
        if (objCom_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getValue == null) {
            LJIJJLI(str, obj, z, z2);
            return objCom_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getValue;
        }
        LJIJJLI(str, objCom_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getValue, z, z2);
        return objCom_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getValue;
    }

    public final void LJIJJLI(String str, Object obj, boolean z, boolean z2) {
        C02EF.LJIIIIZZ.getClass();
        C02EF.LJIIIZ(str);
        if (!z2 && obj != null) {
            if (z) {
                ((ConcurrentHashMap) this.LIZJ).put(str, obj);
            } else {
                ((ConcurrentHashMap) this.LIZLLL).put(str, obj);
            }
        }
    }

    @Override // X.C02EL
    public final Object LJIIIIZZ(Class cls, Object obj, String str, boolean z, boolean z2) {
        Object obj2 = ((ConcurrentHashMap) this.LIZJ).get(str);
        if (obj2 == null) {
            obj2 = ((ConcurrentHashMap) this.LIZLLL).get(str);
        }
        if (obj2 == LJIIIIZZ) {
            return null;
        }
        if (obj2 != null) {
            return obj2;
        }
        Object objLJIJJ = LJIJJ(str, cls, obj);
        if (objLJIJJ != null) {
            obj = objLJIJJ;
        }
        LJIJJLI(str, obj, z, false);
        return obj;
    }

    @Override // X.C02EL
    public final Object LIZJ(String str, Object obj, boolean z, Class cls, boolean z2, boolean z3, Object obj2) {
        Object obj3;
        if (z3) {
            if (LIZ().enable() && (obj3 = LIZ().get(str)) != null) {
                obj2 = obj3;
            }
        } else {
            obj2 = LJIJI(str, null);
        }
        if (obj2 == LJIIIIZZ) {
            return null;
        }
        if (obj2 != null) {
            return obj2;
        }
        Object objLJIJJ = LJIJJ(str, cls, obj);
        if (objLJIJJ != null) {
            obj = objLJIJJ;
        }
        LJIJJLI(str, obj, z, false);
        return obj;
    }
}
