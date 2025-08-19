package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qTI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1555490qTI extends AbstractC1506330pC0 {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "playerTriggerTime";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1555490qTI(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        Object objProvideInstance;
        C1673830tYA<Integer> c1673830tYA;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        int iOptInt = params.optInt("time");
        if (C1555550qTO.LIZ(this)) {
            C1567830qnC c1567830qnC = (C1567830qnC) C1555550qTO.LIZIZ(this, C1567830qnC.class);
            if (c1567830qnC != null && (c1673830tYA = c1567830qnC.g) != null) {
                c1673830tYA.setValue(Integer.valueOf(iOptInt));
                return;
            }
            return;
        }
        IContextProvider provider = getContextProviderFactory().getProvider(BulletContainerView.class);
        int iHashCode = 0;
        if (provider != null && (objProvideInstance = provider.provideInstance()) != null) {
            iHashCode = objProvideInstance.hashCode();
        }
        EventBusWrapper.post(new C1555580qTR(iOptInt, iHashCode));
    }
}
