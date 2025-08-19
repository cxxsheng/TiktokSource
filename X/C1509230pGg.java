package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pGg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1509230pGg extends BaseBridgeMethod {
    public final String a;

    @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    public C1509230pGg(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        this.a = "showToast";
    }

    @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod
    public final void handle(JSONObject jSONObject, final BaseBridgeMethod.IReturn iReturn) {
        final Context context = getContext();
        final String strOptString = jSONObject.optString("message");
        if (context != null) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "ShowToastMethod_handle");
            transmitHandler.post(new Runnable() { // from class: X.0pGh
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    Context context2 = context;
                    String message = strOptString;
                    Intrinsics.checkExpressionValueIsNotNull(message, "message");
                    C1543300q9d.LJ(context2, message, 0);
                    BaseBridgeMethod.IReturn iReturn2 = iReturn;
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", 1);
                    iReturn2.onRawSuccess(jSONObject2);
                }
            });
            return;
        }
        iReturn.onFailed(0, "");
    }
}
