package X;

import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.utils.DeviceInfo;

/* renamed from: X.0IIz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C468580IIz {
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
        long totalInternalStorageSize;
        long availableInternalStorageSize;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LIZJ > 600000) {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            if (DeviceInfo.LJIL(applicationContext) > 0) {
                long j = 1024;
                totalInternalStorageSize = DeviceInfo.LJIIZILJ(applicationContext) / j;
                availableInternalStorageSize = DeviceInfo.LJI(applicationContext) / j;
            } else {
                long j2 = 1024;
                totalInternalStorageSize = DeviceInfo.getTotalInternalStorageSize() / j2;
                availableInternalStorageSize = DeviceInfo.getAvailableInternalStorageSize() / j2;
            }
            if (totalInternalStorageSize > 0 && availableInternalStorageSize > 0) {
                long j3 = totalInternalStorageSize - availableInternalStorageSize;
                LIZ = j3;
                LIZIZ = (j3 * 1.0d) / totalInternalStorageSize;
            }
            LIZJ = jCurrentTimeMillis;
        }
    }
}
