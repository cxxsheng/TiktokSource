package X;

import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.android.monitor.HybridMonitor;
import java.io.File;

/* renamed from: X.1GWE, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GWE {
    public static boolean LIZ;
    public static boolean LIZIZ;

    public static void LIZ(boolean z, boolean z2) {
        LIZ = z;
        Application application = HybridMonitor.getInstance().getApplication();
        if (z2 && application != null) {
            File file = new File(C1901290zT2.LIZ(application, "monitor_data_switch"), "is_debug");
            if (z) {
                C1901290zT2.LIZIZ(file);
            } else {
                if (!file.exists()) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                return;
            }
        } else if (!z) {
            return;
        }
        C1553440qPz.LIZ = true;
    }

    public static void LIZIZ(boolean z, boolean z2) {
        LIZIZ = z;
        Application application = HybridMonitor.getInstance().getApplication();
        if (z2 && application != null) {
            File file = new File(C1901290zT2.LIZ(application, "monitor_data_switch"), "is_output_file");
            if (z) {
                C1901290zT2.LIZIZ(file);
            } else {
                if (!file.exists()) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
        }
    }
}
