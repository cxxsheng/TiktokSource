package X;

import com.bytedance.applog.util.DataObserverHolder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.19kl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21670819kl implements InterfaceC466530IBc {
    public final /* synthetic */ C21667719kG LIZ;

    public C21670819kl(C21667719kG c21667719kG) {
        this.LIZ = c21667719kG;
    }

    @Override // X.InterfaceC466530IBc
    public final void onIdLoaded(final String str, final String str2, final String str3) {
        C21667719kG c21667719kG = this.LIZ;
        c21667719kG.LJII = str;
        c21667719kG.LJIIIIZZ = str2;
        c21667719kG.LJIIIZ = str3;
        DataObserverHolder dataObserverHolder = c21667719kG.LIZLLL.LJIJ;
        if (dataObserverHolder != null) {
            dataObserverHolder.onIdLoaded(str, str2, str3);
        }
        this.LIZ.LIZLLL.LJJJJL.LJIILJJIL(str);
        if (!C21667519kE.LIZIZ()) {
            C21667519kE.LIZJ("local_did_load", new C0H2H() { // from class: X.19km
                @Override // X.C0H2H
                public final Object fetch() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("appId", this.LIZLLL.LIZ.LIZLLL.LJIIIIZZ);
                        jSONObject.put("did", str);
                        jSONObject.put("ssid", str3);
                        jSONObject.put("installId", str2);
                        return jSONObject;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.app1.bdinstall.BdInstallImpl$5$1", "fet", "java/lang/Throwable", ProfileManager.VERSION);
                        return jSONObject;
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC466530IBc
    public final void onRemoteIdGet(boolean z, String str, final String str2, String str3, final String str4, String str5, final String str6) {
        C21667719kG c21667719kG = this.LIZ;
        c21667719kG.LJII = str2;
        c21667719kG.LJIIIIZZ = str4;
        c21667719kG.LJIIIZ = str6;
        DataObserverHolder dataObserverHolder = c21667719kG.LIZLLL.LJIJ;
        if (dataObserverHolder != null) {
            dataObserverHolder.onRemoteIdGet(z, str, str2, str3, str4, str5, str6);
        }
        this.LIZ.LIZLLL.LJJJJL.LJIILJJIL(str2);
        if (!C21667519kE.LIZIZ()) {
            C21667519kE.LIZJ("device_register_end", new C0H2H() { // from class: X.19kn
                @Override // X.C0H2H
                public final Object fetch() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("appId", this.LIZLLL.LIZ.LIZLLL.LJIIIIZZ);
                        jSONObject.put("did", str2);
                        jSONObject.put("installId", str4);
                        jSONObject.put("ssid", str6);
                        return jSONObject;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.app1.bdinstall.BdInstallImpl$5$2", "fet", "java/lang/Throwable", ProfileManager.VERSION);
                        return jSONObject;
                    }
                }
            });
        }
    }
}
