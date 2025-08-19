package com.bytedance.android.live.openplatform.api.model.datacontext;

import X.C0C2S;
import X.C0C2V;
import X.C1469750oF0;
import X.C1469760oF1;
import X.InterfaceC1162704Zy;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;

/* loaded from: classes25.dex */
public class AudienceMiniAppDataService implements C0C2S {
    @Override // X.C0C2S
    public C0C2V getSelfInfo() {
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        C1469760oF1.j.getClass();
        C1469760oF1 c1469760oF1LIZ = C1469750oF0.LIZ();
        if (c1469760oF1LIZ != null && (interfaceC1162704ZyZk1 = c1469760oF1LIZ.Zk1()) != null) {
            return interfaceC1162704ZyZk1.getValue();
        }
        return null;
    }
}
