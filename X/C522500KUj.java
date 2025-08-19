package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0KUj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C522500KUj extends AbstractC1506330pC0 {
    public static String b;
    public static Pair<String, ? extends JSONObject> c;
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
    public C522500KUj(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "getAdFeedBackParams";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        String first;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("last_ad_cid", b);
        Pair<String, ? extends JSONObject> pair = c;
        if (pair != null && (first = pair.getFirst()) != null && Intrinsics.areEqual(first, b)) {
            Pair<String, ? extends JSONObject> pair2 = c;
            JSONObject second = null;
            if (pair2 != null && pair2.getSecond() != null) {
                Pair<String, ? extends JSONObject> pair3 = c;
                if (pair3 != null) {
                    second = pair3.getSecond();
                }
                jSONObject.put("last_ad_params", second);
            }
        }
        iReturn.onSuccess(jSONObject);
    }
}
