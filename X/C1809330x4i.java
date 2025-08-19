package X;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.download.DownloadModel;
import com.bytedance.bdp.appbase.service.protocol.download.DownloadService;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionResult;
import com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0x4i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1809330x4i extends PermissionRequestAction {
    public final /* synthetic */ ApiInvokeInfo LIZ;
    public final /* synthetic */ DownloadService LIZIZ;
    public final /* synthetic */ DownloadModel LIZJ;
    public final /* synthetic */ C1809350x4k LIZLLL;

    @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
    public final void onGranted() {
        BdpPool.runOnAsyncIfMain(new Runnable() { // from class: X.0x4p
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1809330x4i c1809330x4i = this.a;
                C1809350x4k c1809350x4k = c1809330x4i.LIZLLL;
                ApiInvokeInfo apiInvokeInfo = c1809330x4i.LIZ;
                DownloadService downloadService = c1809330x4i.LIZIZ;
                DownloadModel downloadModel = c1809330x4i.LIZJ;
                c1809350x4k.getClass();
                downloadService.createDownloadTask(downloadModel, new C1809340x4j(c1809350x4k, apiInvokeInfo, downloadModel));
            }
        });
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
    public final void onDenied(List<BdpPermissionResult> list) throws JSONException {
        this.LIZLLL.callbackSystemAuthDeny();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errCode", "0");
            jSONObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "system auth deny");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.cp.im.ha.gam.dx.CreateDxppTaskApiHandler$1", "onDenied", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.LIZLLL.onDxppTaskStateChanged(this.LIZ, this.LIZJ.guid, "fail", jSONObject);
    }

    public C1809330x4i(C1809350x4k c1809350x4k, ApiInvokeInfo apiInvokeInfo, DownloadService downloadService, DownloadModel downloadModel) {
        this.LIZLLL = c1809350x4k;
        this.LIZ = apiInvokeInfo;
        this.LIZIZ = downloadService;
        this.LIZJ = downloadModel;
    }
}
