package X;

import com.ss.android.cert.manager.BytedCertSdkInitParam;
import org.json.JSONObject;

/* renamed from: X.0VRh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C801980VRh implements BytedCertSdkInitParam.PluginParams.PluginPreloadCallback {
    public final /* synthetic */ C801150VOc LIZ;
    public final /* synthetic */ BytedCertSdkInitParam.PluginParams LIZIZ;
    public final /* synthetic */ int LIZJ;
    public final /* synthetic */ JSONObject LIZLLL;
    public final /* synthetic */ InterfaceC801160VOd LJ;

    public C801980VRh(C801150VOc c801150VOc, BytedCertSdkInitParam.PluginParams pluginParams, int i, JSONObject jSONObject, C801140VOb c801140VOb) {
        this.LIZ = c801150VOc;
        this.LIZIZ = pluginParams;
        this.LIZJ = i;
        this.LIZLLL = jSONObject;
        this.LJ = c801140VOb;
    }

    @Override // com.ss.android.cert.manager.BytedCertSdkInitParam.PluginParams.PluginPreloadCallback
    public final void onFinish(boolean z, boolean z2) {
        BytedCertSdkInitParam.PluginParams.PluginPreloadCallback pluginPreloadCallback = new BytedCertSdkInitParam.PluginParams.PluginPreloadCallback() { // from class: X.0VRg
            @Override // com.ss.android.cert.manager.BytedCertSdkInitParam.PluginParams.PluginPreloadCallback
            public final void onFinish(boolean z3, boolean z4) {
                if (this.LIZ.LIZIZ.isCertPluginLoaded() && this.LIZ.LIZIZ.isAliyunPluginLoaded()) {
                    C801980VRh c801980VRh = this.LIZ;
                    C801150VOc c801150VOc = c801980VRh.LIZ;
                    int i = c801980VRh.LIZJ;
                    JSONObject jSONObject = c801980VRh.LIZLLL;
                    InterfaceC801160VOd interfaceC801160VOd = c801980VRh.LJ;
                    c801150VOc.getClass();
                    C801150VOc.LIZJ(i, jSONObject, interfaceC801160VOd);
                    return;
                }
                C0VYC.LIZIZ("CertErrorHandler", "load cert plugin failed");
                this.LIZ.LJ.onError(-10000, "plugin not install");
            }
        };
        if (this.LIZIZ.isAliyunPluginLoaded()) {
            pluginPreloadCallback.onFinish(true, false);
        } else {
            this.LIZIZ.tryPreloadAliyunPlugin(pluginPreloadCallback);
        }
    }
}
