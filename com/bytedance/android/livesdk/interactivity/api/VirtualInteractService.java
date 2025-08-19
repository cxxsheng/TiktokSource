package com.bytedance.android.livesdk.interactivity.api;

import X.C1419320mvf;
import X.C1419340mvh;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;

/* loaded from: classes25.dex */
public class VirtualInteractService implements IVirtualInteractService {
    @Override // com.bytedance.android.livesdk.interactivity.api.IVirtualInteractService
    public BaseStatefulMethod<?, ?> getCreateActorMethod() {
        return new C1419320mvf();
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IVirtualInteractService
    public BaseStatefulMethod<?, ?> getInteractionCommandMethod() {
        return new C1419340mvh();
    }
}
