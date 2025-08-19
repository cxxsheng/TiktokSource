package X;

import androidx.lifecycle.LiveData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZWZ, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZWZ implements C0ZWO {
    public static final C905180ZWf LIZ = new InterfaceC905240ZWl() { // from class: X.0ZWf
        @Override // X.InterfaceC905240ZWl
        public final C0ZWO create() {
            return new C0ZWZ();
        }
    };

    @Override // X.C0ZWO
    public final void LIZ(C0ZWK params, C0ZWQ result) {
        LiveData factor$default;
        Integer num;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(result, "result");
        IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        int iIntValue = 0;
        if (iStrategyService != null && (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "unify_qos_constraint", 0, true, false, 8, null)) != null && (num = (Integer) factor$default.getValue()) != null) {
            iIntValue = num.intValue();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("intercept: qosConstraint：");
        sb.append(iIntValue);
        ALogger.i("RtmInterceptor", StringBuilderCache.release(sb));
        result.LIZIZ = iIntValue;
    }
}
