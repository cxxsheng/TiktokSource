package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jDR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1276580jDR extends AbstractC1268480j0N implements InterfaceC1280200jJH {
    public final String a = "PowerAbnormalScenario";

    @Override // X.InterfaceC1268310j06
    public final String name() {
        return this.a;
    }

    @Override // X.InterfaceC1280200jJH
    public final void LJJIIJ(int i, C20156813n9 info) {
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(info, "info");
        C1280190jJG c1280190jJG = InterfaceC1280200jJH.E3;
        c1280190jJG.getClass();
        if ((i & 4) > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str = "on_power_current_abnormal";
        } else {
            c1280190jJG.getClass();
            if ((i & 1) > 0) {
                str = "on_power_cpu_abnormal";
            } else {
                c1280190jJG.getClass();
                if (0 == 0) {
                    str = "on_power_no_abnormal";
                } else {
                    c1280190jJG.getClass();
                    if ((i & 2) <= 0) {
                        str = "Unknown";
                    } else {
                        str = "on_power_thermal_abnormal";
                    }
                }
            }
        }
        if (!Intrinsics.areEqual(str, "Unknown")) {
            C1268490j0O.LIZ.getClass();
            C1268490j0O.LIZIZ.LJ(str, null);
            onEvent(this.a, 0, str, null);
        }
    }
}
