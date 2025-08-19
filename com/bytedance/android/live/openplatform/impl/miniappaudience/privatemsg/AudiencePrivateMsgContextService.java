package com.bytedance.android.live.openplatform.impl.miniappaudience.privatemsg;

import X.AbstractC1465370o7w;
import X.C1469750oF0;
import X.C1469760oF1;
import X.C23532093v;
import X.InterfaceC1162704Zy;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AudiencePrivateMsgContextService extends AbstractC1465370o7w {
    public String a;

    public static void LJI() {
        InterfaceC1162704Zy<C23532093v> interfaceC1162704ZyAl1;
        C1469760oF1.j.getClass();
        C1469760oF1 c1469760oF1LIZ = C1469750oF0.LIZ();
        if (c1469760oF1LIZ != null && (interfaceC1162704ZyAl1 = c1469760oF1LIZ.al1()) != null) {
            interfaceC1162704ZyAl1.setValue(null);
        }
    }

    public final void LJII() {
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        C1469760oF1.j.getClass();
        C1469760oF1 c1469760oF1LIZ = C1469750oF0.LIZ();
        if (c1469760oF1LIZ != null && (interfaceC1162704ZyZk1 = c1469760oF1LIZ.Zk1()) != null) {
            DataContextExtensionKt.LIZIZ(interfaceC1162704ZyZk1, new ALambdaS914S0100000_30(this, 950));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudiencePrivateMsgContextService(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
    }
}
