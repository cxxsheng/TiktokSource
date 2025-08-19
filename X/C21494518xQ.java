package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.loki_api.model.LokiComponentData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory;
import com.ss.android.mannor.api.download.IMannorDownloadHandler;
import com.ss.android.mannor_data.model.ComponentData;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18xQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21494518xQ extends AbstractC21494718xS {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "mannor.downloadAppAd";
    }

    @Override // X.AbstractC21494718xS, X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        C21505818zF c21505818zF;
        Context context;
        C21505818zF c21505818zF2;
        ComponentData componentData;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.LIZIZ(component, params, iReturn);
        MannorContextProviderFactory mannorContextProviderFactory = this.LIZ;
        String type = null;
        if (mannorContextProviderFactory != null && (c21505818zF = (C21505818zF) mannorContextProviderFactory.LIZIZ(C21505818zF.class)) != null && (context = c21505818zF.LIZ) != null) {
            IMannorDownloadHandler iMannorDownloadHandler = c21505818zF.LJIILIIL;
            if (iMannorDownloadHandler == null) {
                iReturn.onFailed(0, "jsdownload manager missing");
                return;
            }
            try {
                MannorContextProviderFactory mannorContextProviderFactory2 = this.LIZ;
                LokiComponentData lokiComponentDataLJIIIZ = component.LJIIIZ();
                if (lokiComponentDataLJIIIZ != null) {
                    type = lokiComponentDataLJIIIZ.getType();
                }
                String strLIZ = C927150a7q.LIZ(type);
                if (strLIZ != null && mannorContextProviderFactory2 != null && (c21505818zF2 = (C21505818zF) mannorContextProviderFactory2.LIZIZ(C21505818zF.class)) != null && (componentData = (ComponentData) ((LinkedHashMap) c21505818zF2.LJI).get(strLIZ)) != null) {
                    componentData.getId();
                }
                iMannorDownloadHandler.download(context, params);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.man1.met.do.MannorDownloadAppMethod", "h", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            iReturn.onSuccess(new JSONObject());
        }
    }
}
