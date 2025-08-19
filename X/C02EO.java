package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

/* renamed from: X.02EO, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02EO {
    public static final C02EO LJ = new C02EO();
    public final Keva LIZ;
    public Gson LIZIZ;
    public JsonObject LIZJ;
    public JsonObject LIZLLL;

    public C02EO() {
        System.nanoTime();
        this.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("unregistered_config", 1);
    }

    public final synchronized JsonObject LIZ() {
        if (this.LIZLLL == null) {
            try {
                String string = this.LIZ.getString("key_precise_exposure_unregistered_config", "{}");
                if (this.LIZIZ == null) {
                    this.LIZIZ = new Gson();
                }
                this.LIZLLL = (JsonObject) this.LIZIZ.fromJson(string, JsonObject.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.hu.t.UnregisteredConfigCenterRepo", "getPreciseExposureUnregisterJsonObject", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return this.LIZLLL;
    }
}
