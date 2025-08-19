package X;

import androidx.lifecycle.LiveData;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a2X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C923860a2X implements C07VH, InterfaceC1640850sgy {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1640850sgy
    public final Object Ve0(Object obj) {
        LiveData liveDataOi = oi(obj, "revlink_opt_type");
        if (liveDataOi != null) {
            return liveDataOi.getValue();
        }
        return null;
    }

    @Override // X.InterfaceC1640850sgy
    public final LiveData oi(Object obj, String faName) {
        Intrinsics.checkNotNullParameter(faName, "faName");
        IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        if (iStrategyService != null) {
            return IStrategyService.DefaultImpls.getFactor$default(iStrategyService, faName, obj, false, false, 12, null);
        }
        return null;
    }
}
