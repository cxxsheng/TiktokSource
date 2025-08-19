package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.utils.DeviceInfo;

/* renamed from: X.134V, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C134V {
    public static long LIZ;
    public static double LIZIZ;
    public static long LIZJ;

    public static long LIZ() {
        LIZJ();
        return LIZ;
    }

    public static double LIZIZ() {
        LIZJ();
        return LIZIZ;
    }

    public static void LIZJ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LIZJ > 20000) {
            C468540IIv c468540IIvLJIIL = DeviceInfo.LJIIL(AppContextManager.INSTANCE.getApplicationContext());
            long j = 1024;
            long j2 = c468540IIvLJIIL.LIZ / j;
            long j3 = c468540IIvLJIIL.LIZIZ / j;
            if (j2 > 0 && j3 > 0) {
                long j4 = j2 - j3;
                LIZ = j4;
                LIZIZ = (j4 * 1.0d) / j2;
            }
            LIZJ = jCurrentTimeMillis;
        }
    }
}
