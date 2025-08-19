package com.bytedance.android.live.openplatform.impl.miniappaudience.shelf;

import X.AbstractC1470360oFz;
import X.AbstractC1478870oTi;
import X.AbstractC1478900oTl;
import X.C909600ZfX;
import X.InterfaceC1478920oTn;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class EnterRoomShelfInfoStateMachine {
    public final OpenPlatformContext LIZ;
    public final StateMachine<AbstractC1478900oTl, AbstractC1470360oFz, AbstractC1478870oTi> LIZIZ;
    public InterfaceC1478920oTn LIZJ;

    public EnterRoomShelfInfoStateMachine(OpenPlatformContext openPlatformContext) {
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        this.LIZ = openPlatformContext;
        this.LIZIZ = C909600ZfX.LIZ(new ALambdaS914S0100000_30(this, 956));
    }
}
