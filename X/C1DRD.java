package X;

import Y.ACListenerS567S0100000_48;
import android.content.DialogInterface;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DRD, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DRD {
    public final C2260271DSc LIZ = new C2260271DSc(0);

    public final void LIZJ(InterfaceC2260331DSi controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.LIZ.LJIILIIL = controller;
    }

    public final void LIZ(String str, DialogInterface.OnClickListener onClickListener) {
        C2260271DSc c2260271DSc = this.LIZ;
        c2260271DSc.LJI = str;
        c2260271DSc.LJII = new ACListenerS567S0100000_48(onClickListener, 17);
    }

    public final void LIZIZ(String str, DialogInterface.OnClickListener onClickListener) {
        C2260271DSc c2260271DSc = this.LIZ;
        c2260271DSc.LIZLLL = str;
        c2260271DSc.LJ = new ACListenerS567S0100000_48(onClickListener, 18);
    }
}
