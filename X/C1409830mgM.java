package X;

import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.scope.BroadcastGlobalScope;
import com.bytedance.android.livesdk.config.setting.NewBroadcastSharedConfig;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mgM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1409830mgM extends AbstractC1409820mgL<C1409840mgN, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C1409840mgN params = (C1409840mgN) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZJ = params.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        String strLIZIZ = params.LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        String strLIZ = params.LIZ();
        if (strLIZ == null) {
            strLIZ = "";
        }
        String strLJI = params.LJI();
        if (strLJI == null) {
            strLJI = "";
        }
        String strLJFF = params.LJFF();
        if (strLJFF == null) {
            strLJFF = "";
        }
        String strLJ = params.LJ();
        if (strLJ == null) {
            strLJ = "";
        }
        String strLIZLLL = params.LIZLLL();
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        C1410530mhU c1410530mhU = new C1410530mhU(strLIZJ, strLIZIZ, strLIZ, strLJI, strLJFF, strLJ, strLIZLLL);
        if (NewBroadcastSharedConfig.LIZ()) {
            BroadcastGlobalScope.Companion companion = BroadcastGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            InterfaceC1409230mfO interfaceC1409230mfO = (InterfaceC1409230mfO) ScopeManager.LJFF(companion, InterfaceC1409230mfO.class);
            if (interfaceC1409230mfO != null) {
                interfaceC1409230mfO.openPosterGenerateDialog(context.getContext(), c1410530mhU);
            }
        } else {
            ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).openPosterGenerateDialog(context.getContext(), c1410530mhU);
        }
        finishWithSuccess();
    }
}
