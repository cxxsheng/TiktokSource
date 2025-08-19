package X;

import androidx.lifecycle.LiveData;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.model.P2PSuggestInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZWa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C905130ZWa implements C0ZWO {
    public static final C905160ZWd LIZ = new InterfaceC905240ZWl() { // from class: X.0ZWd
        @Override // X.InterfaceC905240ZWl
        public final C0ZWO create() {
            return new C905130ZWa();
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
        if (iStrategyService != null && (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "p2p_suggest_strategy", 0, false, false, 8, null)) != null && (num = (Integer) factor$default.getValue()) != null) {
            iIntValue = num.intValue();
        }
        result.LJI = new P2PSuggestInfo(iIntValue);
    }
}
