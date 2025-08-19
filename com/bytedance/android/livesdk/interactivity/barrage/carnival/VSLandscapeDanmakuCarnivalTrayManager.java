package com.bytedance.android.livesdk.interactivity.barrage.carnival;

import X.C1598590rao;
import X.InterfaceC1599330rc0;
import X.InterfaceC1702406ep;
import com.bytedance.android.livesdk.interactivity.barrage.widget.BarrageWidgetContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class VSLandscapeDanmakuCarnivalTrayManager {
    public final DataCenter LIZ;
    public InterfaceC1599330rc0 LIZIZ;

    public VSLandscapeDanmakuCarnivalTrayManager(DataCenter dataCenter) {
        InterfaceC1702406ep<InterfaceC1599330rc0> interfaceC1702406epUw0;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = dataCenter;
        BarrageWidgetContext barrageWidgetContextLIZ = C1598590rao.LIZ(dataCenter, null);
        if (barrageWidgetContextLIZ != null && (interfaceC1702406epUw0 = barrageWidgetContextLIZ.uw0()) != null) {
            interfaceC1702406epUw0.LIZ(new ALambdaS916S0100000_32(this, 518));
        }
    }
}
