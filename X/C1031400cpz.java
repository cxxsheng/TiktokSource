package X;

import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.host.api.core.api.IECBulletService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.ECSdkExtensionsKt;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0cpz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1031400cpz extends AbstractC1506330pC0 {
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
    public C1031400cpz(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "closePanel";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        int i;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String strOptString = params.optString("container_id");
        if (!TextUtils.isEmpty(strOptString)) {
            IECBulletService iECBulletService = ECSdkExtensionsKt.getIECBulletService(ECSdk.INSTANCE);
            if (iECBulletService != null) {
                Intrinsics.checkNotNull(strOptString);
                iECBulletService.closeBulletPanel(strOptString);
            }
            i = 1;
        } else {
            i = -1;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", i);
        iReturn.onRawSuccess(jSONObject);
    }
}
