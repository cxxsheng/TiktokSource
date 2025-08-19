package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qTN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1555540qTN extends AbstractC1506330pC0 {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "startFeedButtonAnimation";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1555540qTN(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        int iHashCode;
        C1673830tYA<C194X> c1673830tYA;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        C194X c194x = (C194X) GsonUtil.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params), C194X.class);
        if (C1555550qTO.LIZ(this)) {
            C1567830qnC c1567830qnC = (C1567830qnC) C1555550qTO.LIZIZ(this, C1567830qnC.class);
            if (c1567830qnC != null && (c1673830tYA = c1567830qnC.f) != null) {
                c1673830tYA.setValue(c194x);
                return;
            }
            return;
        }
        Object objProvideInstance = getContextProviderFactory().provideInstance(IBulletContainer.class);
        if (objProvideInstance != null) {
            iHashCode = objProvideInstance.hashCode();
        } else {
            iHashCode = 0;
        }
        Intrinsics.checkNotNull(c194x);
        EventBusWrapper.post(new C1556990qVi(c194x, iHashCode));
    }
}
