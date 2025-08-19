package X;

import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.internal.ALambdaS900S0100000_16;

/* renamed from: X.0Qrf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C687800Qrf {
    public static final C687800Qrf LIZ = new C687800Qrf();
    public static C687810Qrg LIZIZ;
    public static String LIZJ;

    public final void LIZ() {
        synchronized (this) {
            C687810Qrg c687810Qrg = LIZIZ;
            if (c687810Qrg != null && LIZJ != null) {
                CreativeMonitorExperiment.LJII("qr_code_scan_enter_visual", new ALambdaS900S0100000_16(c687810Qrg, 552));
                CreativeMonitorExperiment.LJII("qr_code_scan_enter", new ALambdaS900S0100000_16(c687810Qrg, 553));
                LIZIZ = null;
                LIZJ = null;
            }
        }
    }
}
