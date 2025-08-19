package X;

import com.ss.android.ugc.aweme.shortvideo.monitor.downgrade.CreativeMonitorDowngradeConfig;
import kotlin.Lazy;

/* renamed from: X.1FiP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2318501FiP {
    public static final boolean LIZ(float f) {
        if (f <= 0.0f) {
            return false;
        }
        if (f >= 1.0f) {
            return true;
        }
        Lazy lazy = CreativeMonitorDowngradeConfig.LIZ;
        Long l = CreativeMonitorDowngradeConfig.LIZIZ;
        if (l == null) {
            C1DSY.LIZJ("not_init_didTeaHash");
            return false;
        }
        if (l.longValue() % ((long) (1 / f)) != 0) {
            return false;
        }
        return true;
    }
}
