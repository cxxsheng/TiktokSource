package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.host.api.im.IECSharePanelToShareImageService;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.sdk.ECSdk;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0DTJ, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DTJ extends ECBaseBridgeMethod {
    public final String a = "ecSharePanelToShareImage";

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) throws JSONException {
        IECHostService iECHostService;
        IECSharePanelToShareImageService iECShareImageService;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String strOptString = params.optString("imagePath", "");
        String strOptString2 = params.optString("ecParams", "");
        if (strOptString != null && strOptString.length() != 0) {
            Context context = getContext();
            if (context != null && (iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class)) != null && (iECShareImageService = iECHostService.getIECShareImageService()) != null) {
                iECShareImageService.sharePanelToShareImage(context, strOptString, strOptString2);
                return;
            }
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", 0);
        iReturn.onRawSuccess(jSONObject);
    }
}
