package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.follow.experiment.data.FollowFeedColdStartOptConfig;

@SettingsKey("follow_feed_cold_start_settings")
/* renamed from: X.13wr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20217013wr {
    public static final FollowFeedColdStartOptConfig LIZ = (FollowFeedColdStartOptConfig) SettingsManager.getInstance().getValueSafely("follow_feed_cold_start_settings", FollowFeedColdStartOptConfig.class, new FollowFeedColdStartOptConfig(6, 1.5f));
}
