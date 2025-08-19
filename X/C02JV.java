package X;

import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.datacenter.interceptor.PreABMockInterceptor;
import com.bytedance.ies.abmock.datacenter.storage.ConfigCacheManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.lancet.LaunchABMonitorLancet;
import com.ss.android.ugc.aweme.launcher.config.impl.ABMockInitConfigImpl;
import kotlin.TypeCastException;

/* renamed from: X.02JV, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02JV extends C02EL {
    public final C02JY LIZJ = new C609202Jb<InterfaceC610202Jl>() { // from class: X.02JY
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
    public final C609802Jh LIZLLL = new C609202Jb<C02EK>() { // from class: X.02Jh
        @Override // X.C609202Jb
        public final C02EK LIZIZ() {
            return C02F1.LJ();
        }
    };
    public final C609702Jg LJ = new C609202Jb<C610302Jm>() { // from class: X.02Jg
        @Override // X.C609202Jb
        public final C610302Jm LIZIZ() {
            return new C610302Jm(ServiceManager.get().getServices(PreABMockInterceptor.class));
        }
    };
    public final Gson LJFF = C02F2.INSTANCE.getGson();

    @Override // X.C02EL
    public final void LIZ() {
    }

    @Override // X.C02EL
    public final void LJIIZILJ(Object obj, String str, boolean z) {
    }

    @Override // X.C02EL
    public final void LJIJ(String str) {
    }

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
    public final boolean LJIILL(String str) {
        return C02F2.INSTANCE.contains(str);
    }

    @Override // X.C02EL
    public final String[] LJIIJJI(String str, boolean z) {
        Object objLJIJI = LJIJI(str, String[].class);
        if (objLJIJI == null) {
            objLJIJI = C02F2.INSTANCE.getStringArrayValue(str);
        }
        ConfigCacheManager.LIZ(str);
        C02EF.LJIIIIZZ.getClass();
        C02EF.LJIIIZ(str);
        return (String[]) objLJIJI;
    }

    @Override // X.C02EL
    public final void LJIILJJIL(C02EK c02ek, InterfaceC610202Jl interfaceC610202Jl) {
        LIZJ(c02ek);
        LIZJ(interfaceC610202Jl);
        Task.delay(2000L).continueWith(new Continuation<Void, Void>() { // from class: X.02Ja
            @Override // bolts.Continuation
            public final Void then(Task<Void> task) {
                C02EF.LJIIIIZZ.getClass();
                C02EF.LIZ();
                C02EF.LIZIZ(null);
                return null;
            }
        });
    }

    public final Object LJIJI(String str, Class cls) {
        if (LaunchABMonitorLancet.isRecord()) {
            LaunchABMonitorLancet.addEventBody(str);
        }
        if (LIZ().enable()) {
            Object objCom_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson = LIZ().get(str);
            if (objCom_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson != null && cls != null) {
                if (!objCom_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson.getClass().isAssignableFrom(cls) && (objCom_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson instanceof JsonObject)) {
                    objCom_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson = GsonProtectorUtils.fromJson(this.LJFF, (JsonElement) objCom_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson, (Class<Object>) cls);
                }
                if (!cls.isAssignableFrom(objCom_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson.getClass())) {
                    try {
                        objCom_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson(this.LJFF, this.LJFF.toJson(objCom_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson), cls);
                        return objCom_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.abm.datacenter.DataProviderV2", "getValueFromMock", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
            return objCom_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson;
        }
        return null;
    }

    @Override // X.C02EL
    public final String LJIIL(String str, String str2, boolean z) {
        Object objLJIJI = LJIJI(str, null);
        if (objLJIJI == null) {
            objLJIJI = C02F2.INSTANCE.getStringValue(str, str2, z);
        }
        ConfigCacheManager.LIZ(str);
        C02EF.LJIIIIZZ.getClass();
        C02EF.LJIIIZ(str);
        return (String) objLJIJI;
    }

    @Override // X.C02EL
    public final boolean LIZIZ(String str, boolean z, boolean z2) {
        Object objLJIJI = LJIJI(str, null);
        if (objLJIJI == null) {
            objLJIJI = Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getBooleanValue(C02F2.INSTANCE, str, z));
        }
        ConfigCacheManager.LIZ(str);
        C02EF.LJIIIIZZ.getClass();
        C02EF.LJIIIZ(str);
        return ((Boolean) objLJIJI).booleanValue();
    }

    @Override // X.C02EL
    public final double LIZLLL(String str, double d, boolean z) {
        Object objLJIJI = LJIJI(str, null);
        if (objLJIJI == null) {
            objLJIJI = Double.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getDoubleValue(C02F2.INSTANCE, str, d));
        }
        ConfigCacheManager.LIZ(str);
        C02EF.LJIIIIZZ.getClass();
        C02EF.LJIIIZ(str);
        return ((Double) objLJIJI).doubleValue();
    }

    @Override // X.C02EL
    public final float LJ(String str, float f, boolean z) {
        Object objLJIJI = LJIJI(str, null);
        if (objLJIJI == null) {
            objLJIJI = Float.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getFloatValue(C02F2.INSTANCE, str, f));
        }
        ConfigCacheManager.LIZ(str);
        C02EF.LJIIIIZZ.getClass();
        C02EF.LJIIIZ(str);
        return ((Float) objLJIJI).floatValue();
    }

    @Override // X.C02EL
    public final int LJI(String str, int i, boolean z) {
        Object objLJIJI = LJIJI(str, null);
        if (objLJIJI == null) {
            objLJIJI = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getIntValue(C02F2.INSTANCE, str, i));
        }
        ConfigCacheManager.LIZ(str);
        C02EF.LJIIIIZZ.getClass();
        C02EF.LJIIIZ(str);
        return ((Integer) objLJIJI).intValue();
    }

    @Override // X.C02EL
    public final long LJII(String str, long j, boolean z) {
        Object objLJIJI = LJIJI(str, null);
        if (objLJIJI == null) {
            objLJIJI = Long.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getLongValue(C02F2.INSTANCE, str, j));
        }
        ConfigCacheManager.LIZ(str);
        C02EF.LJIIIIZZ.getClass();
        C02EF.LJIIIZ(str);
        return ((Long) objLJIJI).longValue();
    }

    public final Object LJIJJ(String str, Class cls, Object obj) {
        boolean z;
        Object objLIZIZ = ConfigCacheManager.LIZIZ(str);
        String name = cls.getName();
        if (!name.equals("double") && !name.equals("int") && !name.equals("long") && !name.equals("boolean") && !name.equals("float") && !name.equals("[Ljava.lang.String;") && !name.equals("java.lang.String")) {
            z = true;
        } else {
            z = false;
        }
        if (z && objLIZIZ != null) {
            try {
                if (objLIZIZ instanceof String) {
                    objLIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson(this.LJFF, (String) objLIZIZ, cls);
                    ConfigCacheManager.LIZLLL(objLIZIZ, str);
                } else if (!cls.isInstance(objLIZIZ)) {
                    throw new TypeCastException("key = " + str + ", cacheType = " + objLIZIZ.getClass() + ", targetClass = " + cls);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.abm.datacenter.DataProviderV2", "getValueFromTargetClass", "java/lang/Throwable", ProfileManager.VERSION);
                ExceptionMonitor.ensureNotReachHere("throwable" + th + "  , key = " + str);
            }
        }
        if (objLIZIZ != null) {
            return objLIZIZ;
        }
        return obj;
    }

    @Override // X.C02EL
    public final Object LJIILIIL(String str, boolean z, boolean z2, Class cls) {
        Object objLJIJI = LJIJI(str, cls);
        if (objLJIJI == null) {
            objLJIJI = C02F2.INSTANCE.getValue(str, cls, z);
        }
        ConfigCacheManager.LIZ(str);
        C02EF.LJIIIIZZ.getClass();
        C02EF.LJIIIZ(str);
        return objLJIJI;
    }

    @Override // X.C02EL
    public final Object LJIIIIZZ(Class cls, Object obj, String str, boolean z, boolean z2) {
        Object objLJIJJ = LJIJJ(str, cls, obj);
        ConfigCacheManager.LIZ(str);
        C02EF.LJIIIIZZ.getClass();
        C02EF.LJIIIZ(str);
        return objLJIJJ;
    }

    @Override // X.C02EL
    public final Object LIZJ(String str, Object obj, boolean z, Class cls, boolean z2, boolean z3, Object obj2) {
        Object obj3;
        if (z3) {
            if (LIZ().enable() && (obj3 = LIZ().get(str)) != null) {
                obj2 = obj3;
            }
            ConfigCacheManager.LIZ(str);
            C02EF.LJIIIIZZ.getClass();
            C02EF.LJIIIZ(str);
            return obj2;
        }
        obj2 = LJIJI(str, null);
        if (obj2 == null) {
            obj2 = LJIJJ(str, cls, obj);
        }
        ConfigCacheManager.LIZ(str);
        C02EF.LJIIIIZZ.getClass();
        C02EF.LJIIIZ(str);
        return obj2;
    }
}
