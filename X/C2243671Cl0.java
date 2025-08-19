package X;

import com.ss.android.ugc.aweme.popview.pizza.IPizzaPopViewExtendService;
import com.ss.android.ugc.aweme.popview.pizza.PopViewCloseType;
import com.ss.android.ugc.aweme.service.PizzaPopViewExtendService;

/* renamed from: X.1Cl0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2243671Cl0 implements InterfaceC1377050lpU {
    public final /* synthetic */ C856600XcF LIZ;

    @Override // X.InterfaceC1377050lpU
    public final void onShow() {
        this.LIZ.LJ();
    }

    @Override // X.InterfaceC1377050lpU
    public final void onDismiss() {
        this.LIZ.LIZIZ();
        IPizzaPopViewExtendService iPizzaPopViewExtendServiceLJI = PizzaPopViewExtendService.LJI();
        if (iPizzaPopViewExtendServiceLJI != null) {
            String str = this.LIZ.LIZIZ;
            if (str == null) {
                str = "";
            }
            iPizzaPopViewExtendServiceLJI.LIZ(str, PopViewCloseType.CLOSE_BY_AUTO_DISMISS);
        }
    }

    public C2243671Cl0(C856600XcF c856600XcF) {
        this.LIZ = c856600XcF;
    }
}
