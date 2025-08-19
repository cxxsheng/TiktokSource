package X;

import android.app.Application;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import org.json.JSONObject;

/* renamed from: X.1EQF, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EQF extends C1606010rmm {
    public static volatile boolean LIZJ;
    public static volatile boolean LIZLLL;
    public static volatile boolean LJ;
    public static volatile boolean LJFF;

    public static synchronized boolean LIZ() {
        if (!LIZJ) {
            C624702Pa.LIZJ("com.bytedance.android.livesdk.TTLiveSDKContext", "delayInit", new Object[0]);
            LIZJ = true;
        }
        return LIZJ;
    }

    public static void LIZIZ(InterfaceC1486140ofR interfaceC1486140ofR) {
        if (!LJ) {
            synchronized (C1EQF.class) {
                if (LJ) {
                    return;
                }
                C1606010rmm.LIZIZ = new C1486130ofQ(interfaceC1486140ofR);
                C1606010rmm.LIZ = C1606010rmm.LIZIZ.appContext().context();
                C442650HHg.LIZ = (Application) C1606010rmm.LIZ.getApplicationContext();
                LJ = true;
                C468020IGv.LIZ(C1606010rmm.LIZ);
            }
        }
    }

    public static void LIZJ(InterfaceC1486140ofR interfaceC1486140ofR) throws Exception {
        try {
            LIZIZ(interfaceC1486140ofR);
            C624702Pa.LIZJ("com.bytedance.android.livesdk.TTLiveSDKContext", "tryInitialize", C1606010rmm.LIZIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv33.ttl4", "ini", "java/lang/Exception", ProfileManager.VERSION);
            if (interfaceC1486140ofR != null && interfaceC1486140ofR.monitor() != null && (interfaceC1486140ofR.monitor() instanceof InterfaceC936960aNf)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.liv33.ttl4", "ini", "java/lang/Exception", ProfileManager.VERSION);
                }
                interfaceC1486140ofR.monitor().monitorEvent("ttlive_sdk_init_error", jSONObject, null, null);
            }
            throw e;
        }
    }
}
