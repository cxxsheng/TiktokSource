package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.ml.ab.SmartPerfLevelConfig;

@ABKey("smart_perf_level_service")
/* renamed from: X.1342, reason: invalid class name */
/* loaded from: classes36.dex */
public final class AnonymousClass1342 {
    public static SmartPerfLevelConfig LIZ;
    public static boolean LIZIZ;

    public static SmartPerfLevelConfig LIZ() {
        if (!LIZIZ) {
            LIZ = (SmartPerfLevelConfig) ABManager.getInstance().getValueSafely(true, "smart_perf_level_service", 31744, SmartPerfLevelConfig.class, null);
            LIZIZ = true;
        }
        return LIZ;
    }
}
