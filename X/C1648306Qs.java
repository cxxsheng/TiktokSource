package X;

import com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIManager;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.06Qs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1648306Qs {
    public static final boolean LIZ(DataCenter dataCenter) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        C1641006Nx.h.getClass();
        C1641006Nx c1641006NxLIZIZ = C06HH.LIZIZ(dataCenter);
        if (c1641006NxLIZIZ != null && (interfaceC1162204ZtZk1 = c1641006NxLIZIZ.Zk1()) != null && interfaceC1162204ZtZk1.getValue().booleanValue()) {
            return true;
        }
        return false;
    }

    public static final void LIZIZ(DataCenter dataCenter, boolean z) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        C1641006Nx.h.getClass();
        C1641006Nx c1641006NxLIZIZ = C06HH.LIZIZ(dataCenter);
        if (c1641006NxLIZIZ != null && (interfaceC1162204ZtZk1 = c1641006NxLIZIZ.Zk1()) != null) {
            interfaceC1162204ZtZk1.setValue(Boolean.valueOf(z));
        }
        if (z) {
            String str = LiveByteCastUIManager.LIZ;
            LiveByteCastUIManager.LIZ = "linking";
        } else {
            String str2 = LiveByteCastUIManager.LIZ;
            LiveByteCastUIManager.LIZ = "not_in_casting";
        }
    }
}
