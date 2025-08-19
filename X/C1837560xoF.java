package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0xoF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1837560xoF extends AbstractC1565830qjy {
    public long a;

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "imActivityEmoticon";
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1837560xoF(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // X.AbstractC1565830qjy
    public final void LIZIZ(JSONObject params, C1565820qjx iReturn) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        this.a = System.currentTimeMillis();
        if (IMInternalProxy.get().getEmojiService().LJIJI(params.optString("resource_id"))) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", 1);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("resource_status", 1);
            jSONObject.put("data", jSONObject2);
            iReturn.onRawSuccess(jSONObject);
            C553401yz.LIZ(0, "imActivityEmoticon", System.currentTimeMillis() - this.a, String.valueOf(params), null, null);
            return;
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("code", 0);
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("resource_status", 0);
        jSONObject3.put("data", jSONObject4);
        iReturn.onRawSuccess(jSONObject3);
        C553401yz.LIZ(0, "imActivityEmoticon", System.currentTimeMillis() - this.a, String.valueOf(params), null, null);
    }
}
