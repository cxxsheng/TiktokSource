package X;

import android.content.Context;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.host.perf.PerfStandard;

/* renamed from: X.0zZu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1905550zZu {
    public static int LIZ;
    public static boolean LIZIZ;

    static {
        int iLIZIZ;
        Dito dito = Dito.LIZ;
        InterfaceC1905620za1 interfaceC1905620za1LJIIIIZZ = C1912680zlP.LJIIIIZZ();
        if (interfaceC1905620za1LJIIIIZZ != null) {
            iLIZIZ = ((C1905570zZw) interfaceC1905620za1LJIIIIZZ).LIZIZ(PerfStandard.UNKNOWN);
        } else {
            iLIZIZ = 0;
        }
        LIZ = iLIZIZ;
    }

    public static int LIZ(Context context) {
        int iLIZ;
        if (!LIZIZ && context != null && !LIZIZ) {
            Dito dito = Dito.LIZ;
            InterfaceC1905620za1 interfaceC1905620za1LJIIIIZZ = C1912680zlP.LJIIIIZZ();
            if (interfaceC1905620za1LJIIIIZZ != null) {
                iLIZ = ((C1905570zZw) interfaceC1905620za1LJIIIIZZ).LIZ(context);
            } else {
                iLIZ = 0;
            }
            LIZ = iLIZ;
            LIZIZ = true;
        }
        return LIZ;
    }
}
