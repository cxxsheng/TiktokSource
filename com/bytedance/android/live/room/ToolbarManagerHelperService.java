package com.bytedance.android.live.room;

import X.C06RT;
import X.C078P;
import X.C078V;
import X.C1673506aA;
import X.C1673806aD;
import X.InterfaceC1673906aE;
import X.InterfaceC18534077p;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class ToolbarManagerHelperService implements IToolbarManagerHelper {
    @Override // com.bytedance.android.live.room.IToolbarManagerHelper
    public InterfaceC1673906aE both() {
        C1673806aD c1673806aDLIZ = C1673506aA.LIZ();
        Intrinsics.checkNotNullExpressionValue(c1673806aDLIZ, "both(...)");
        return c1673806aDLIZ;
    }

    @Override // com.bytedance.android.live.room.IToolbarManagerHelper
    public InterfaceC1673906aE folder() {
        C06RT c06rtLIZJ = C1673506aA.LIZJ();
        Intrinsics.checkNotNullExpressionValue(c06rtLIZJ, "folded(...)");
        return c06rtLIZJ;
    }

    @Override // com.bytedance.android.live.room.IToolbarManagerHelper
    public InterfaceC1673906aE unfolder() {
        C078V c078vLJFF = C1673506aA.LJFF();
        Intrinsics.checkNotNullExpressionValue(c078vLJFF, "unfolded(...)");
        return c078vLJFF;
    }

    @Override // com.bytedance.android.live.room.IToolbarManagerHelper
    public InterfaceC18534077p toolbarHelper(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return new C078P(dataCenter);
    }
}
