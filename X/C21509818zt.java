package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory;
import com.ss.android.mannor.api.download.IMannorDownloadHandler;
import com.ss.android.mannor.method.download.MannorSubscribeDownloadAppAdMethod;
import com.ss.android.mannor_data.model.styletemplatemodel.TemplateData;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18zt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21509818zt {
    public String LIZ = "";
    public final JSONObject LIZIZ = new JSONObject();
    public final MannorSubscribeDownloadAppAdMethod LIZJ = new MannorSubscribeDownloadAppAdMethod();
    public final C21496018xf LIZLLL = new AbstractC21494718xS() { // from class: X.18xf
        @Override // X.InterfaceC1519340pWz
        public final String getName() {
            return "mannor.unsubscribeAppAd";
        }

        @Override // X.AbstractC21494718xS, X.InterfaceC1519340pWz
        public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
            C21505818zF c21505818zF;
            IMannorDownloadHandler iMannorDownloadHandler;
            Intrinsics.checkNotNullParameter(component, "component");
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(iReturn, "iReturn");
            super.LIZIZ(component, params, iReturn);
            MannorContextProviderFactory mannorContextProviderFactory = this.LIZ;
            if (mannorContextProviderFactory != null && (c21505818zF = (C21505818zF) mannorContextProviderFactory.LIZIZ(C21505818zF.class)) != null && (iMannorDownloadHandler = c21505818zF.LJIILIIL) != null) {
                try {
                    iMannorDownloadHandler.unSubscribe(params);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.man1.met.do.MannorUnsubscribeDownloadMethod", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
                iReturn.onSuccess(new JSONObject());
                return;
            }
            iReturn.onFailed(0, "jsdownload manager missing");
        }
    };
    public final C21494518xQ LJ = new C21494518xQ();
    public MannorContextProviderFactory LJFF;
    public TemplateData LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;

    public final boolean LIZ() {
        if (!Intrinsics.areEqual(this.LIZ, "download_finished") && !Intrinsics.areEqual(this.LIZ, "installed") && !Intrinsics.areEqual(this.LIZ, "download_failed") && !Intrinsics.areEqual(this.LIZ, "download_paused")) {
            return false;
        }
        return true;
    }
}
