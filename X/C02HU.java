package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.ml.feature.producer.time_window.TimeWindowFeatureTrackerConfig;

@ABKey("time_window_feature_tracker")
/* renamed from: X.02HU, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02HU {
    public static TimeWindowFeatureTrackerConfig LIZ;
    public static boolean LIZIZ;

    public static TimeWindowFeatureTrackerConfig LIZ() {
        if (!LIZIZ) {
            TimeWindowFeatureTrackerConfig timeWindowFeatureTrackerConfig = (TimeWindowFeatureTrackerConfig) ABManager.getInstance().getValueSafely(true, "time_window_feature_tracker", 31744, TimeWindowFeatureTrackerConfig.class, null);
            LIZ = timeWindowFeatureTrackerConfig;
            LIZIZ = true;
            if (timeWindowFeatureTrackerConfig != null && timeWindowFeatureTrackerConfig.getWindowEnable()) {
                timeWindowFeatureTrackerConfig.buildTotalFeatureList$client_ai_impl_release();
            }
        }
        return LIZ;
    }
}
