package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qTM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1555530qTM extends AbstractC1506330pC0 {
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
    public C1555530qTM(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "videoFollowStatus";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        Object objProvideInstance;
        C1673830tYA<C215209194a> c1673830tYA;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        C215209194a c215209194a = (C215209194a) GsonUtil.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params), C215209194a.class);
        if (C1555550qTO.LIZ(this)) {
            C1567830qnC c1567830qnC = (C1567830qnC) C1555550qTO.LIZIZ(this, C1567830qnC.class);
            if (c1567830qnC != null && (c1673830tYA = c1567830qnC.k) != null) {
                c1673830tYA.setValue(c215209194a);
                return;
            }
            return;
        }
        IContextProvider provider = getContextProviderFactory().getProvider(BulletContainerView.class);
        int iHashCode = 0;
        if (provider != null && (objProvideInstance = provider.provideInstance()) != null) {
            iHashCode = objProvideInstance.hashCode();
        }
        Intrinsics.checkNotNull(c215209194a);
        EventBusWrapper.post(new C1555570qTQ(iHashCode, c215209194a));
    }
}
