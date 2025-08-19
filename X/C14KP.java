package X;

import com.bytedance.dataplatform.ExperimentManager;
import com.bytedance.dataplatform.IntegerExperiment;
import com.bytedance.dataplatform.client.ClientDataSource;
import com.bytedance.dataplatform.client.ClientGroup;

/* renamed from: X.14KP, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14KP {
    public static Integer LIZ() {
        IntegerExperiment integerExperiment = new IntegerExperiment() { // from class: X.0UHA
            @Override // com.bytedance.dataplatform.ExperimentConfig
            public final boolean isEnable() {
                return true;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.bytedance.dataplatform.IntegerExperiment, com.bytedance.dataplatform.ExperimentConfig
            public final Integer getDefault() {
                return 0;
            }

            @Override // com.bytedance.dataplatform.IntegerExperiment, com.bytedance.dataplatform.ExperimentConfig
            public final Integer getDefault() {
                return 0;
            }
        };
        return (Integer) ExperimentManager.getExperimentValue("did_feed_opt_reverse_1223", Integer.class, 0, true, integerExperiment.isSticky(), true, integerExperiment.isBind2User(), new ClientDataSource("com.ss.android.ugc.aweme.feed.experiment.DidFeedOptExperiment", 0.0d, "feed_common", new String[]{"did_feed_opt_reverse_1223", "location_feed_unread_opt", "nagative_feedback_feed_opt", "refresh_feed_unread_opt_v2", "search_feed_unread_opt", "user_applog_flush_opt_num"}, new ClientGroup("2963193", 0.025d, 1), new ClientGroup("2963194", 0.025d, 2)));
    }

    public static Integer LIZIZ() {
        IntegerExperiment integerExperiment = new IntegerExperiment() { // from class: X.0UH8
            @Override // com.bytedance.dataplatform.ExperimentConfig
            public final boolean isEnable() {
                return false;
            }

            @Override // com.bytedance.dataplatform.IntegerExperiment, com.bytedance.dataplatform.ExperimentConfig
            public final Integer getDefault() {
                return 0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.bytedance.dataplatform.IntegerExperiment, com.bytedance.dataplatform.ExperimentConfig
            public final Integer getDefault() {
                return 0;
            }
        };
        return (Integer) ExperimentManager.getExperimentValue("user_applog_flush_opt_num", Integer.class, 0, false, integerExperiment.isSticky(), true, integerExperiment.isBind2User(), new ClientDataSource("com.ss.android.ugc.aweme.feed.experiment.UserApplogFlushExperiment", 0.0d, "feed_common", new String[]{"did_feed_opt_reverse_1223", "location_feed_unread_opt", "nagative_feedback_feed_opt", "refresh_feed_unread_opt_v2", "search_feed_unread_opt", "user_applog_flush_opt_num"}, new ClientGroup("3269743", 0.25d, 1), new ClientGroup("3269744", 0.25d, 2), new ClientGroup("3269745", 0.25d, 3), new ClientGroup("3269746", 0.25d, 4)));
    }
}
