package X;

import com.bytedance.android.gamecp.base.core.service.IDownloadOuterService;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.depend.InstalledFinishData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11MS, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11MS extends C11MT {
    public final JSONObject a;
    public boolean b;
    public boolean c;
    public boolean d;

    @Override // X.C11QV
    public final void onDownloadStart() throws JSONException {
        if (!this.b) {
            LIZ(0);
            C11MV.LIZ("onDownloadStart");
            this.b = true;
        }
    }

    public C11MS(JSONObject reportParams) {
        Intrinsics.checkNotNullParameter(reportParams, "reportParams");
        this.a = reportParams;
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void LJJI(String str) throws JSONException {
        if (!this.c) {
            LIZ(1);
            C11MV.LIZ("onDownloadFinished");
            this.c = true;
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void onInstalled(InstalledFinishData installedFinishData) throws JSONException {
        Intrinsics.checkNotNullParameter(installedFinishData, "installedFinishData");
        if (!this.d) {
            LIZ(2);
            C11MV.LIZ("onInstalled");
            this.d = true;
        }
    }

    public final void LIZ(int i) throws JSONException {
        IDownloadOuterService iDownloadOuterServiceP;
        try {
            IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
            if (iGameCPService != null && (iDownloadOuterServiceP = iGameCPService.p()) != null) {
                JSONObject jSONObject = this.a;
                jSONObject.putOpt("status", Integer.valueOf(i));
                iDownloadOuterServiceP.updateDownloadStatus(jSONObject);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.orderdownload.ord.im.GameOrderDownloadListener", "rdowsta", "java/lang/Exception", ProfileManager.VERSION);
            C11MV.LIZ("reportDownloadStatus exception = " + e);
        }
    }
}
