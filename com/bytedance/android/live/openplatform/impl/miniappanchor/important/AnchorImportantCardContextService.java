package com.bytedance.android.live.openplatform.impl.miniappanchor.important;

import X.AbstractC1465370o7w;
import X.C1461930o2O;
import X.C1462200o2p;
import X.InterfaceC1162704Zy;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AnchorImportantCardContextService extends AbstractC1465370o7w {
    public ShelfInfo a;

    public final void LJI() {
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        C1462200o2p.o.getClass();
        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
        if (c1462200o2pLIZ != null && (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) != null) {
            DataContextExtensionKt.LIZIZ(interfaceC1162704ZyZk1, new ALambdaS914S0100000_30(this, 887));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorImportantCardContextService(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
    }
}
