package X;

import com.bytedance.android.live.broadcastgame.xplay.IXplayCoreService;
import com.bytedance.android.live.broadcastgame.xplay.XplayScope;
import com.bytedance.android.scope.ScopeManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oAO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1466890oAO {
    public final C1464610o6i LIZ;
    public final C1466900oAP LIZIZ;

    public C1466890oAO(C1464610o6i newEnv) {
        Intrinsics.checkNotNullParameter(newEnv, "newEnv");
        this.LIZ = newEnv;
        this.LIZIZ = new C1466900oAP();
    }

    public final void LIZIZ(String stopReason) {
        Object objLJFF;
        Intrinsics.checkNotNullParameter(stopReason, "stopReason");
        XplayScope xplayScope = this.LIZIZ.LIZIZ;
        if (xplayScope != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(xplayScope, InterfaceC1467020oAb.class);
        } else {
            objLJFF = null;
        }
        InterfaceC1467020oAb interfaceC1467020oAb = (InterfaceC1467020oAb) objLJFF;
        if (interfaceC1467020oAb != null) {
            interfaceC1467020oAb.LIZ(stopReason);
        }
    }

    public final void LIZ(boolean z) {
        Object objLJFF = null;
        if (z) {
            XplayScope xplayScope = this.LIZIZ.LIZIZ;
            if (xplayScope != null) {
                ScopeManager.LIZ.getClass();
                objLJFF = ScopeManager.LJFF(xplayScope, IXplayCoreService.class);
            }
            IXplayCoreService iXplayCoreService = (IXplayCoreService) objLJFF;
            if (iXplayCoreService != null) {
                iXplayCoreService.pauseGame();
                return;
            }
            return;
        }
        XplayScope xplayScope2 = this.LIZIZ.LIZIZ;
        if (xplayScope2 != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(xplayScope2, IXplayCoreService.class);
        }
        IXplayCoreService iXplayCoreService2 = (IXplayCoreService) objLJFF;
        if (iXplayCoreService2 == null) {
            return;
        }
        iXplayCoreService2.resumeGame();
    }
}
