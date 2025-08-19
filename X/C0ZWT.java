package X;

import androidx.lifecycle.LiveData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZWT, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZWT implements C0ZWO {
    public static final C0ZWU LIZ = new InterfaceC905240ZWl() { // from class: X.0ZWU
        @Override // X.InterfaceC905240ZWl
        public final C0ZWO create() {
            return new C0ZWT();
        }
    };

    @Override // X.C0ZWO
    public final void LIZ(C0ZWK params, C0ZWQ result) {
        int iIntValue;
        String str;
        IStrategyService iStrategyService;
        LiveData factor$default;
        Integer num;
        LiveData factor$default2;
        Integer num2;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(result, "result");
        IStrategyService iStrategyService2 = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        int iIntValue2 = -1;
        if (iStrategyService2 != null && (factor$default2 = IStrategyService.DefaultImpls.getFactor$default(iStrategyService2, "sharpen_state", -1, true, false, 8, null)) != null && (num2 = (Integer) factor$default2.getValue()) != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = -1;
        }
        result.LJIIIZ = iIntValue;
        String str2 = params.LIZLLL;
        if (Intrinsics.areEqual(str2, "inner_draw")) {
            str = "sharpen_level";
        } else if (Intrinsics.areEqual(str2, "feed_preview")) {
            str = "preview_sharpen_level";
        } else {
            str = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("new client created callback, faName:");
        sb.append(str);
        ALogger.i("SharpenState", StringBuilderCache.release(sb));
        if (str.length() != 0 && (iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class)) != null && (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, str, -1, true, false, 8, null)) != null && (num = (Integer) factor$default.getValue()) != null) {
            iIntValue2 = num.intValue();
        }
        result.LJIIJ = iIntValue2;
    }
}
