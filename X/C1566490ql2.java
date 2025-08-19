package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.live_ad.ILiveAdOuterService;
import com.ss.android.ugc.aweme.live_ad.LiveAdOuterService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ql2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1566490ql2 extends AbstractC1506330pC0 {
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
    public C1566490ql2(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "getStarAtlasDownloadInfo";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        JSONObject jSONObjectLIZIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        ILiveAdOuterService iLiveAdOuterServiceLJIIL = LiveAdOuterService.LJIIL();
        if (iLiveAdOuterServiceLJIIL != null && (jSONObjectLIZIZ = iLiveAdOuterServiceLJIIL.LIZIZ()) != null) {
            iReturn.onSuccess(jSONObjectLIZIZ);
        } else {
            iReturn.onFailed(-1, "error");
        }
    }
}
