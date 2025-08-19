package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0hh6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1218090hh6 extends AbstractC1506330pC0 {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "openLynxDialog";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1218090hh6(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        Object objProvideInstance;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        IContextProvider provider = getContextProviderFactory().getProvider(BulletContainerView.class);
        int iHashCode = 0;
        if (provider != null && (objProvideInstance = provider.provideInstance()) != null) {
            iHashCode = objProvideInstance.hashCode();
        }
        String strOptString = params.optString("schema");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        EventBusWrapper.post(new C1218100hh7(new C1218110hh8(strOptString, params.optDouble("height")), iHashCode));
        iReturn.onSuccess(null);
    }
}
