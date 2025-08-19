package X;

import androidx.lifecycle.LiveData;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZWD, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZWD implements C0ZWO {
    public static final C0ZWE LIZ = new InterfaceC905240ZWl() { // from class: X.0ZWE
        @Override // X.InterfaceC905240ZWl
        public final C0ZWO create() {
            return new C0ZWD();
        }
    };

    @Override // X.C0ZWO
    public final void LIZ(C0ZWK params, C0ZWQ result) {
        int iIntValue;
        int iIntValue2;
        C904920ZVf c904920ZVf;
        LiveData factor$default;
        Integer num;
        int iIntValue3;
        LiveData factor$default2;
        Integer num2;
        LiveData factor$default3;
        Integer num3;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(result, "result");
        IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        boolean z = false;
        if (iStrategyService != null && (factor$default3 = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "sr_scale_init_value", 0, false, false, 8, null)) != null && (num3 = (Integer) factor$default3.getValue()) != null) {
            iIntValue = num3.intValue();
        } else {
            iIntValue = 0;
        }
        IStrategyService iStrategyService2 = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        if (iStrategyService2 != null && (factor$default2 = IStrategyService.DefaultImpls.getFactor$default(iStrategyService2, "sr_scale_start_value", 0, true, false, 8, null)) != null && (num2 = (Integer) factor$default2.getValue()) != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = 0;
        }
        C0ZWF c0zwf = null;
        if (iIntValue <= 0 && iIntValue2 <= 0) {
            c904920ZVf = null;
        } else {
            c904920ZVf = new C904920ZVf();
            c904920ZVf.LIZ = iIntValue;
            c904920ZVf.LIZIZ = iIntValue2;
        }
        result.LJII = c904920ZVf;
        IStrategyService iStrategyService3 = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        if (iStrategyService3 != null && (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService3, "sr_state", -1, false, false, 8, null)) != null && (num = (Integer) factor$default.getValue()) != null && ((iIntValue3 = num.intValue()) == 0 || iIntValue3 == 1)) {
            if (iIntValue3 == 1) {
                z = true;
            }
            c0zwf = new C0ZWF(z);
        }
        result.LJIIIIZZ = c0zwf;
    }
}
