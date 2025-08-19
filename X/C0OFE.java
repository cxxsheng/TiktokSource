package X;

import android.os.Bundle;
import android.os.SystemClock;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OFE, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OFE {
    public static C0OFM LIZ(Bundle bundle) {
        C0OFM c0ofm = new C0OFM();
        c0ofm.setArguments(bundle);
        C0E5M c0e5m = C0E5M.LIZ;
        String strCreate = c0e5m.create("ec_perf_duration_b3390");
        Intrinsics.checkNotNullParameter(strCreate, "<set-?>");
        C0OFM.k = strCreate;
        if (!C0OFF.LJ && C0OFF.LIZ.length() > 0) {
            C0OFF.LIZJ();
            InterfaceC338530D8u interfaceC338530D8u = c0e5m.get(C0OFF.LIZ);
            if (interfaceC338530D8u != null) {
                interfaceC338530D8u.LIZIZ("other", "not_complete_load_reason");
            }
            C0OFF.LJ(false);
        }
        String strCreate2 = c0e5m.create("ec_perf_duration_replay");
        C0OFF.LIZ = strCreate2;
        InterfaceC338530D8u interfaceC338530D8u2 = c0e5m.get(strCreate2);
        if (interfaceC338530D8u2 != null) {
            interfaceC338530D8u2.LIZ("initial");
        }
        InterfaceC338530D8u interfaceC338530D8u3 = c0e5m.get(C0OFF.LIZ);
        if (interfaceC338530D8u3 != null) {
            interfaceC338530D8u3.LIZIZ(C0OFF.LIZ, "monitor_key");
        }
        C0OFF.LJFF("0");
        C0OFF.LIZIZ = SystemClock.elapsedRealtime();
        C0OFF.LIZJ = false;
        C0OFF.LIZLLL = false;
        C0OFF.LJ = false;
        C0OFF.LJFF = false;
        return c0ofm;
    }
}
