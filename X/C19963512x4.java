package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.ml.feature.producer.time_series.TimeSeriesFeatureTrackerConfig;

@ABKey("time_series_feature_tracker")
/* renamed from: X.12x4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19963512x4 {
    public static TimeSeriesFeatureTrackerConfig LIZ;
    public static boolean LIZIZ;

    public static TimeSeriesFeatureTrackerConfig LIZ() {
        if (!LIZIZ) {
            TimeSeriesFeatureTrackerConfig timeSeriesFeatureTrackerConfig = (TimeSeriesFeatureTrackerConfig) ABManager.getInstance().getValueSafely(true, "time_series_feature_tracker", 31744, TimeSeriesFeatureTrackerConfig.class, null);
            LIZ = timeSeriesFeatureTrackerConfig;
            LIZIZ = true;
            if (timeSeriesFeatureTrackerConfig != null && timeSeriesFeatureTrackerConfig.getFeatureTrackerEnable()) {
                timeSeriesFeatureTrackerConfig.buildTotalFeatureList$client_ai_impl_release();
            }
        }
        return LIZ;
    }
}
