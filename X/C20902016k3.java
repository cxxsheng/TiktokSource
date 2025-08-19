package X;

import com.bytedance.android.live.revlink.impl.multianchor.ui.UILayout;
import com.bytedance.ies.sdk.widgets.NextLiveData;

/* renamed from: X.16k3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20902016k3 {
    public final InterfaceC20896516jA LIZ;
    public final InterfaceC20901816k1 LIZIZ;

    public final boolean LIZ() {
        boolean z;
        C20902216k5 c20902216k5A2;
        NextLiveData<Integer> cleanMode;
        Integer value;
        InterfaceC20896516jA interfaceC20896516jA = this.LIZ;
        if (interfaceC20896516jA != null && (cleanMode = interfaceC20896516jA.getCleanMode()) != null && (value = cleanMode.getValue()) != null && value.intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        boolean zZ11 = ((InterfaceC20902116k4) C658270Pl8.LIZ(InterfaceC20902116k4.class)).z11();
        if (z && zZ11) {
            InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
            UILayout uILayoutLIZIZ = null;
            if (interfaceC20901816k1 != null && (c20902216k5A2 = interfaceC20901816k1.A2()) != null) {
                uILayoutLIZIZ = c20902216k5A2.LIZIZ();
            }
            if (uILayoutLIZIZ != UILayout.FULL) {
                return true;
            }
            return false;
        }
        return false;
    }

    public C20902016k3(InterfaceC20896516jA interfaceC20896516jA, C20900616jp c20900616jp) {
        this.LIZ = interfaceC20896516jA;
        this.LIZIZ = c20900616jp;
    }
}
