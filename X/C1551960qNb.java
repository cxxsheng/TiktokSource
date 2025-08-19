package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qNb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1551960qNb extends AbstractC1506330pC0 {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "getAdConvertInfo";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1551960qNb(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        C1551970qNc c1551970qNc;
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        IContextProvider provider = getContextProviderFactory().getProvider(C1551970qNc.class);
        String str4 = null;
        if (provider != null) {
            c1551970qNc = (C1551970qNc) provider.provideInstance();
        } else {
            c1551970qNc = null;
        }
        JSONObject jSONObject = new JSONObject();
        if (c1551970qNc != null) {
            str = c1551970qNc.LIZ;
        } else {
            str = null;
        }
        jSONObject.put("ad_id", str);
        if (c1551970qNc != null) {
            str2 = c1551970qNc.LIZIZ;
        } else {
            str2 = null;
        }
        jSONObject.put("cid", str2);
        if (c1551970qNc != null) {
            str3 = c1551970qNc.LIZJ;
        } else {
            str3 = null;
        }
        jSONObject.put("lynx_raw_data", str3);
        if (c1551970qNc != null) {
            str4 = c1551970qNc.LIZLLL;
        }
        jSONObject.put("log_extra", str4);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("code", 1);
        jSONObject2.put("data", jSONObject);
        iReturn.onRawSuccess(jSONObject2);
    }
}
