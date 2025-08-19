package X;

import android.app.ActivityManager;
import android.content.Context;
import com.ss.android.ugc.aweme.lancet.PerformanceLancet;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.0I1j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C464000I1j {
    public static final List<String> LIZ = Arrays.asList("REDMI 6A", "VIVO 1812", "MRD-LX1F", "VIVO 1908", "MRD-LX1", "AMN-LX9", "TECNO ID3K", "TECNO KB2", "TECNO KB3", "KSA-LX9", "INFINIX X627V");
    public static volatile int LIZIZ = 0;

    public static boolean LIZIZ() {
        if (PerformanceLancet.isBenchmarkPerformanceExperimentEnable()) {
            return PerformanceLancet.isBenchmarkPerformancePoor();
        }
        if (LIZIZ != -1 && LIZIZ != 1) {
            return false;
        }
        return true;
    }

    public static int LIZ(Context context) {
        char c;
        long jLIZJ = C462190Hxe.LIZJ();
        char c2 = 4;
        if (jLIZJ == -1) {
            c = 0;
        } else if (jLIZJ <= 528000) {
            c = 1;
        } else if (jLIZJ <= 620000) {
            c = 2;
        } else if (jLIZJ <= 1020000) {
            c = 3;
        } else if (jLIZJ <= 1220000) {
            c = 4;
        } else if (jLIZJ <= 1620000) {
            c = 5;
        } else if (jLIZJ <= 2020000) {
            c = 6;
        } else {
            c = 7;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        long j = memoryInfo.totalMem;
        if (j <= 0) {
            c2 = 0;
        } else if (j <= 201326592) {
            c2 = 1;
        } else if (j <= 304087040) {
            c2 = 2;
        } else if (j <= 536870912) {
            c2 = 3;
        } else if (j > 1073741824) {
            if (j <= 1610612736) {
                c2 = 5;
            } else if (j <= 2147483648L) {
                c2 = 6;
            } else {
                c2 = 7;
            }
        }
        if (c == 0 || c2 == 0) {
            return 0;
        }
        if (c > 5 && c2 > 6) {
            return 2;
        }
        return 1;
    }
}
