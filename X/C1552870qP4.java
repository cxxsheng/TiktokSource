package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.landpage.IAdLandPageService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qP4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1552870qP4 extends AbstractC1506330pC0 {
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
    public C1552870qP4(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "openLightLandingPage";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        C1567870qnG c1567870qnG = (C1567870qnG) getContextProviderFactory().provideInstance(C1567870qnG.class);
        if (c1567870qnG != null && c1567870qnG.LIZ()) {
            IAdLandPageService.Companion.getClass();
            C1550160qKh.LIZ().adLightPageHandleJs(new C1552100qNp(this.a, params, null, null, iReturn));
        } else {
            EventBusWrapper.post(new C1552100qNp(this.a, params, null, null, iReturn));
        }
    }
}
