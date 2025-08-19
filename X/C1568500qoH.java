package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qoH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1568500qoH extends AbstractC1568480qoF {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "download_order";
    }

    @Override // X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, final InterfaceC1565110qio iReturn) {
        IJsAppDownloadManager iJsAppDownloadManager;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        C1567810qnA c1567810qnA = this.LIZ;
        if (c1567810qnA != null && (iJsAppDownloadManager = c1567810qnA.LJII) != null) {
            try {
                iJsAppDownloadManager.LJII(params, new C11UZ() { // from class: X.0qoI
                    @Override // X.C11UZ
                    public final void onSuccess() {
                        iReturn.onSuccess(null);
                    }

                    @Override // X.C11UZ
                    public final void onFailed() {
                        iReturn.onFailed(0, "empty");
                    }

                    @Override // X.C11UZ
                    public final void onRawSuccess(JSONObject jSONObject) {
                        iReturn.onRawSuccess(jSONObject);
                    }
                });
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.lok.bri.do.lok25", "h", "java/lang/Throwable", ProfileManager.VERSION);
                AdALogHelper.LIZJ("Loki_Bridge-download_order", String.valueOf(th.getMessage()));
                return;
            }
        }
        iReturn.onFailed(0, "jsdownload manager missing");
    }
}
