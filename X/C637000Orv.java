package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Orv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C637000Orv {
    public static long LIZ;
    public static boolean LIZIZ;
    public static int LIZJ;
    public static boolean LIZLLL;
    public static long LJ;
    public static int LJFF;

    public static int LIZ() {
        int i;
        int i2;
        if (new SSettingKey<Boolean>() { // from class: X.0Op6
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            return 0;
        }
        if (LIZ > 0 && System.currentTimeMillis() - LIZ > 1800000) {
            i = 1;
        } else {
            i = 0;
        }
        if (LIZIZ || LIZJ < 20) {
            i++;
        }
        if (LIZLLL) {
            i++;
        }
        if (LJ > 100) {
            i++;
        }
        if (LJFF > 900) {
            i++;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("perf risk evaluate finish: ");
        if (i >= 2) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        sb.append(i2);
        ALogger.e("wujl", StringBuilderCache.release(sb));
        if (i < 2) {
            return 0;
        }
        return 1;
    }
}
