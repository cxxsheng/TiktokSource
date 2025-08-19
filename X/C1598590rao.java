package X;

import com.bytedance.android.livesdk.interactivity.barrage.widget.BarrageWidgetContext;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.0rao, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1598590rao {
    public static final BarrageWidgetContext LIZ(DataCenter dataCenter, C1627510sLS c1627510sLS) {
        InterfaceC1599400rc7 value;
        InterfaceC1702406ep<InterfaceC1599400rc7> interfaceC1702406epU00;
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(dataCenter, c1627510sLS);
        if (interfaceC1583400rCJLIZ != null && (interfaceC1702406epU00 = interfaceC1583400rCJLIZ.U00()) != null) {
            value = interfaceC1702406epU00.getValue();
        } else {
            value = null;
        }
        if (!(value instanceof BarrageWidgetContext)) {
            return null;
        }
        return (BarrageWidgetContext) value;
    }
}
