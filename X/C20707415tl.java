package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ug.UGClipboardKevaUtil;
import com.bytedance.android.ug.UGClipboardUtils;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.15tl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20707415tl extends AbstractC1506330pC0 {
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20707415tl(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "readClipboardSwitch";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        int iOptInt = params.optInt("operation");
        if (iOptInt != 1) {
            if (iOptInt != 2) {
                if (iOptInt == 3) {
                    ShareProxyService.extService().LIZ(-1, "unlogin_settings", new ALambdaS896S0100000_12(iReturn, 503));
                    return;
                }
                return;
            } else {
                boolean zCanReadClipboard = UGClipboardUtils.INSTANCE.canReadClipboard();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("isOpen", zCanReadClipboard);
                iReturn.onSuccess(jSONObject);
                return;
            }
        }
        UGClipboardKevaUtil.LIZIZ(params.optBoolean("isOpen"));
        iReturn.onSuccess("");
    }
}
