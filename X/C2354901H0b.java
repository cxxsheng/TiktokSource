package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.host.api.download.IDownloadListener;
import com.bytedance.android.ec.host.api.download.IECDownloadAppService;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1H0b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2354901H0b extends ECBaseBridgeMethod implements IDownloadListener {
    public final String a = "iesecUnsubscribeAppAd";

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return this.a;
    }

    static {
        new Object() { // from class: X.0CPd
        };
    }

    @Override // com.bytedance.android.ec.host.api.download.IDownloadListener
    public final void sendJsMsg(String str, JSONObject jSONObject) {
        if (str != null && jSONObject != null) {
            sendEvent(str, jSONObject);
        }
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) throws JSONException {
        IECDownloadAppService iECDownloadAppService;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        Context context = getContext();
        if (context == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("event_tag", params.opt("eventTag"));
            jSONObject2.put("pkg_name", params.opt("pkgName"));
            jSONObject2.put("download_url", params.opt("downloadURL"));
            jSONObject2.put("open_url", params.opt("openURL"));
            jSONObject.put("data", jSONObject2);
            IECHostService iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
            if (iECHostService != null && (iECDownloadAppService = iECHostService.getIECDownloadAppService()) != null) {
                iECDownloadAppService.unsubscribeApp(context, jSONObject, this);
            }
            iReturn.onSuccess(new JSONObject());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.hy.bri.ecu4", "h", "java/lang/Exception", ProfileManager.VERSION);
            iReturn.onFailed(-1, "unsubscribe failed");
        }
    }
}
