package com.bytedance.android.live.openplatform.impl.miniappanchor.eventlisteners;

import X.AbstractC1468760oDP;
import X.C1468710oDK;
import X.C1470080oFX;
import X.C1470590oGM;
import X.C1473370oKq;
import android.os.Bundle;
import com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.AnchorShelfContextService;
import com.bytedance.android.live.openplatform.impl.miniappcommon.context.MiniAppContext;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class OnLiveShelfSaveEventListener extends AbstractC1468760oDP {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnLiveShelfSaveEventListener(MiniAppContext miniAppContext) {
        super(miniAppContext);
        Intrinsics.checkNotNullParameter(miniAppContext, "miniAppContext");
    }

    @Override // X.InterfaceC2350361Gsh
    public final Bundle LIZ(Bundle bundle) {
        if (C1470590oGM.LIZ.getValue().LJI()) {
            ((AnchorShelfContextService) this.LIZ.LIZIZ(AnchorShelfContextService.class)).saveShelf(new ALambdaS503S0200000_30(this, bundle, 94));
            return null;
        }
        if (this.LIZ.LJ()) {
            ((AnchorShelfContextService) this.LIZ.LIZIZ(AnchorShelfContextService.class)).saveShelf(new ALambdaS503S0200000_30(this, bundle, 95));
            return null;
        }
        C1470080oFX c1470080oFXLIZIZ = C1473370oKq.LIZIZ(PerformanceScene.SHELF_MANAGEMENT_PAGE);
        c1470080oFXLIZIZ.LJIILL();
        C1473370oKq.LIZ(c1470080oFXLIZIZ, "finish");
        AnchorShelfContextService.openShelfManagementPage$default((AnchorShelfContextService) this.LIZ.LIZIZ(AnchorShelfContextService.class), null, null, 3, null);
        C1468710oDK.LJII((C1468710oDK) this.LIZ.LIZIZ(C1468710oDK.class), "kill_miniapp");
        return null;
    }
}
