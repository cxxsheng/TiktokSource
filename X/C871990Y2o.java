package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.discover.mixfeed.helper.deduplication.GeneralSearchVideoWatchedMonitorConfig;

@ABKey("general_search_video_watched_monitor_config")
/* renamed from: X.0Y2o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C871990Y2o {
    public static final GeneralSearchVideoWatchedMonitorConfig LIZ;

    static {
        GeneralSearchVideoWatchedMonitorConfig generalSearchVideoWatchedMonitorConfig = new GeneralSearchVideoWatchedMonitorConfig();
        GeneralSearchVideoWatchedMonitorConfig generalSearchVideoWatchedMonitorConfig2 = (GeneralSearchVideoWatchedMonitorConfig) ABManager.getInstance().getValueSafely(true, "general_search_video_watched_monitor_config", 31744, GeneralSearchVideoWatchedMonitorConfig.class, generalSearchVideoWatchedMonitorConfig);
        if (generalSearchVideoWatchedMonitorConfig2 != null) {
            generalSearchVideoWatchedMonitorConfig = generalSearchVideoWatchedMonitorConfig2;
        }
        LIZ = generalSearchVideoWatchedMonitorConfig;
    }
}
