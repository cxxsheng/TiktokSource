package X;

import com.bytedance.android.live.revlink.api.scope.LinkScope;
import com.bytedance.android.scope.ScopeManager;

/* renamed from: X.16jM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20897716jM implements InterfaceC20897016jF, C07VH {
    public static InterfaceC1487320ohL a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC20897016jF
    public final InterfaceC20963116tu LJLLLLLL() {
        InterfaceC20897816jN interfaceC20897816jNLIZ = LIZ();
        if (interfaceC20897816jNLIZ != null) {
            return interfaceC20897816jNLIZ.getPkService();
        }
        return null;
    }

    @Override // X.InterfaceC20897016jF
    public final InterfaceC20902616k9 W90() {
        InterfaceC20897816jN interfaceC20897816jNLIZ = LIZ();
        if (interfaceC20897816jNLIZ != null) {
            return interfaceC20897816jNLIZ.Yi1();
        }
        return null;
    }

    @Override // X.InterfaceC20897016jF
    public final InterfaceC20897216jH kf0() {
        InterfaceC20897816jN interfaceC20897816jNLIZ = LIZ();
        if (interfaceC20897816jNLIZ != null) {
            return interfaceC20897816jNLIZ.YF0();
        }
        return null;
    }

    public static InterfaceC20897816jN LIZ() {
        LinkScope linkScope;
        InterfaceC15980067j.LJJLIL.getClass();
        C20971316vE c20971316vE = (C20971316vE) C1486800ogV.LJ(C15979067i.LIZ(), C20971316vE.class);
        if (c20971316vE != null && (linkScope = c20971316vE.d) != null) {
            ScopeManager.LIZ.getClass();
            return (InterfaceC20897816jN) ((C07VH) ScopeManager.LJFF(linkScope, InterfaceC20897816jN.class));
        }
        return null;
    }
}
