package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rww, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1612310rww {
    public static final InterfaceC1612340rwz LIZ(DataCenter dataCenter) {
        ViewModel value;
        InterfaceC1702406ep<ViewModel> interfaceC1702406epLJIILLIIL;
        Intrinsics.checkNotNullParameter(dataCenter, "<this>");
        InterfaceC1613830rzO interfaceC1613830rzOLIZJ = C1689206ch.LIZJ(0L, dataCenter);
        if (interfaceC1613830rzOLIZJ != null && (interfaceC1702406epLJIILLIIL = interfaceC1613830rzOLIZJ.LJIILLIIL()) != null) {
            value = interfaceC1702406epLJIILLIIL.getValue();
        } else {
            value = null;
        }
        if (!(value instanceof InterfaceC1612340rwz)) {
            return null;
        }
        return (InterfaceC1612340rwz) value;
    }
}
