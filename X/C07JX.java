package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.07JX, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07JX {
    public static final InterfaceC1784806s7 LIZ(DataCenter dataCenter) {
        ViewModel value;
        InterfaceC1702406ep<ViewModel> interfaceC1702406epLJIIIIZZ;
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(dataCenter, null);
        if (c07jvLJIJI != null && (interfaceC1702406epLJIIIIZZ = c07jvLJIJI.LJIIIIZZ()) != null) {
            value = interfaceC1702406epLJIIIIZZ.getValue();
        } else {
            value = null;
        }
        if (!(value instanceof InterfaceC1784806s7)) {
            return null;
        }
        return (InterfaceC1784806s7) value;
    }
}
