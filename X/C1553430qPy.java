package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qPy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1553430qPy extends AbstractC1506330pC0 {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "updateLynxViewWithHeight";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1553430qPy(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        String strOptString;
        String strOptString2;
        String strOptString3;
        Object objProvideInstance;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        IContextProvider provider = getContextProviderFactory().getProvider(BulletContainerView.class);
        int iHashCode = 0;
        if (provider != null && (objProvideInstance = provider.provideInstance()) != null) {
            iHashCode = objProvideInstance.hashCode();
        }
        C788480Upf c788480Upf = new C788480Upf((long) (params.optDouble("duration") * 1000), params.optString("enterMethod"), params.optDouble("height"));
        JSONObject jSONObjectOptJSONObject = params.optJSONObject("adExtraData");
        if (jSONObjectOptJSONObject != null) {
            strOptString = jSONObjectOptJSONObject.optString("enter_method");
            strOptString2 = jSONObjectOptJSONObject.optString("dislike_id");
            strOptString3 = jSONObjectOptJSONObject.optString("dislike_name");
        } else {
            strOptString = null;
            strOptString2 = null;
            strOptString3 = null;
        }
        EventBusWrapper.post(new C1556980qVh(c788480Upf, iHashCode, strOptString, strOptString2, strOptString3));
        iReturn.onSuccess(null);
    }
}
