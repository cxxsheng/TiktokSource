package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.strategy.C2UnRegisterConfigHelper;
import com.ss.android.ugc.aweme.lancet.UnRegisterConfigUpdateJsonOpt;
import com.ss.android.ugc.aweme.lancet.rig.UnRegisterConfigUpdateLancet;

/* renamed from: X.02EM, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02EM {
    public static final C02EM LJ = new C02EM();
    public final Keva LIZ;
    public Gson LIZIZ;
    public JsonObject LIZJ;
    public JsonObject LIZLLL;

    public final synchronized JsonObject LIZLLL() {
        return LIZ(this);
    }

    public C02EM() {
        System.nanoTime();
        this.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("unregistered_config", 1);
    }

    public final synchronized JsonObject LIZJ() {
        if (this.LIZLLL == null) {
            try {
                String string = this.LIZ.getString("key_precise_exposure_unregistered_config", "{}");
                if (this.LIZIZ == null) {
                    this.LIZIZ = new Gson();
                }
                this.LIZLLL = (JsonObject) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson(this.LIZIZ, string, JsonObject.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.abm.datacenter.sto1.UnregisteredConfigCenterRepo", "getPreciseExposureUnregisterJsonObject", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return this.LIZLLL;
    }

    public final JsonElement LJ(String str) {
        JsonObject jsonObjectLIZLLL = LIZLLL();
        if (jsonObjectLIZLLL != null) {
            return jsonObjectLIZLLL.get(str);
        }
        return null;
    }

    public static JsonObject LIZ(C02EM c02em) {
        JsonObject jsonObject = UnRegisterConfigUpdateLancet.unregisterJson;
        if (jsonObject == null) {
            synchronized (c02em) {
                if (c02em.LIZJ == null) {
                    try {
                        String string = c02em.LIZ.getString("key_unregistered_config", "{}");
                        if (c02em.LIZIZ == null) {
                            c02em.LIZIZ = new Gson();
                        }
                        c02em.LIZJ = (JsonObject) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_fromJson(c02em.LIZIZ, string, JsonObject.class);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.abm.datacenter.sto1.UnregisteredConfigCenterRepo", "com_bytedance_ies_abmock_datacenter_storage_UnregisteredConfigCenterRepo__getUnregisteredJsonObject$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                jsonObject = c02em.LIZJ;
            }
        }
        C2UnRegisterConfigHelper.LIZIZ = true;
        return jsonObject;
    }

    public static void LIZIZ(C02EM c02em, JsonObject jsonObject) {
        if (UnRegisterConfigUpdateJsonOpt.isEnableStoreJson()) {
            UnRegisterConfigUpdateLancet.unregisterJson = jsonObject;
        }
        if (UnRegisterConfigUpdateJsonOpt.isEnableKevaAsync()) {
            UnRegisterConfigUpdateLancet.storeJsonAsync(jsonObject);
        } else {
            synchronized (c02em) {
                try {
                    c02em.LIZ.storeString("key_unregistered_config", jsonObject.toString());
                    c02em.LIZJ = null;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.abm.datacenter.sto1.UnregisteredConfigCenterRepo", "com_bytedance_ies_abmock_datacenter_storage_UnregisteredConfigCenterRepo__storeJsonObject$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        UnRegisterConfigUpdateLancet.storeC2UnRegisterConfig(jsonObject);
    }
}
