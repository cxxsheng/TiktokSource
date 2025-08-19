package X;

import com.bytedance.bdp.appbase.service.protocol.inner.InnerService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.extraWeb.control.ModalWebViewControl;
import com.minigame.merge.miniapp.inner.InnerServiceImpl;
import com.tt.miniapphost.AppBrandLogger;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0J4D, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0J4D implements C0J4E {
    public final /* synthetic */ InnerService.ICallbackResult LIZ;
    public final /* synthetic */ ModalWebViewControl LIZIZ;
    public final /* synthetic */ InnerServiceImpl LIZJ;

    public C0J4D(InnerServiceImpl innerServiceImpl, InnerService.ICallbackResult iCallbackResult, ModalWebViewControl modalWebViewControl) {
        this.LIZJ = innerServiceImpl;
        this.LIZ = iCallbackResult;
        this.LIZIZ = modalWebViewControl;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void LIZ(boolean z, int i, String str, int i2) throws JSONException {
        if (z) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("id", String.valueOf(i2));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.inn1.InnerServiceImpl$2", "onOpenModalWebView", "org/json/JSONException", ProfileManager.VERSION);
                AppBrandLogger.e("ApiOpenModalWebViewCtrl", e);
                this.LIZ.onFail(0, e.toString());
            }
            this.LIZ.onSuccess(jSONObject);
            C486640Ivz.LIZJ(this.LIZJ.getAppContext(), null, null, "mp_modal_webview_load", 0, null);
            return;
        }
        this.LIZIZ.closeModalWebView(i2);
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errCode", i);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.mi.me.m.inn1.InnerServiceImpl$2", "onOpenModalWebView", "org/json/JSONException", ProfileManager.VERSION);
            AppBrandLogger.e("ApiOpenModalWebViewCtrl", e2);
            this.LIZ.onFail(0, e2.toString());
        }
        this.LIZ.onFail(Integer.valueOf(i), str);
        C486640Ivz.LIZJ(this.LIZJ.getAppContext(), null, null, "mp_modal_webview_load", 9300, jSONObject2);
    }
}
