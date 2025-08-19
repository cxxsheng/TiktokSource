package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.PackConfigProvider;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.SequenceConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.SequenceFilter;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.SequenceItemConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.TimingConfig;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.SetsKt__SetsJVMKt;

/* renamed from: X.03ST, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03ST implements PackConfigProvider {
    public static final List<SequenceConfig> LIZIZ;

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.PackConfigProvider
    public final List<SequenceConfig> getConfigs() {
        return LIZIZ;
    }

    static {
        SequenceConfig sequenceConfig = new SequenceConfig("comment_list", 5, new SequenceItemConfig(2, CollectionsKt__CollectionsJVMKt.listOf(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{UGCMonitor.EVENT_COMMENT, "."})), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"comment_id", "position", "group_id", "is_cold_start", "is_hot", "is_author", "comment_duration", "content_type", "comment_staytime", "comment_act"}), null, null, null, null, null), null, 0, false, false);
        SequenceConfig sequenceConfig2 = new SequenceConfig("custom", 1, new SequenceItemConfig(3, CollectionsKt__CollectionsJVMKt.listOf(CollectionsKt__CollectionsKt.emptyList()), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"live_preview_time_sum", "live_first_inner_time_sum", "live_inner_time_sum", "live_dislike", "live_user_report", "live_follow", "live_gift_diamond", "live_draw_to_next", "comment_act_for_item", "live_content_his_cluster_5k", "live_content_his_cluster_20w", "live_content_cluster_500", "live_content_cluster_5w", "live_content_cluster_2k", "live_content_abslot0", "live_content_abslot2", "live_content_abslot1", "live_preview_enter_duration", "live_preview_is_no_stream", "live_inner_first_room_duration", "live_inner_first_room_is_no_stream", "live_download_speed"}), null, null, null, null, null), null, 0, false, false);
        C886203Rp c886203Rp = C886203Rp.LIZ;
        LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new SequenceConfig[]{new SequenceConfig("long_feed_feature_sequence", 50, new SequenceItemConfig(1, CollectionsKt__CollectionsJVMKt.listOf(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"global", "single-feed", "homepage_hot", "."})), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"s_ts", "p_t_a", "v_t", "user_act", "is_dup", "type", "score_infos", "aid", "mid", "biz", "social_status", "comment_num", "comment_staytime", "tag_level2_id", "play_count", "digg_count", "challenge_id", "is_ads"}), null, new SequenceFilter(null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_current_feed", SetsKt__SetsJVMKt.setOf(ProfileManager.VERSION))), null), CollectionsKt__CollectionsKt.listOf((Object[]) new SequenceConfig[]{sequenceConfig, sequenceConfig2}), null, null), new TimingConfig(CollectionsKt__CollectionsJVMKt.listOf(4), null), 0, false, false), new SequenceConfig("click_comment_specific_feed_feature_sequence", 30, new SequenceItemConfig(1, CollectionsKt__CollectionsJVMKt.listOf(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"global", "single-feed", "homepage_hot", "."})), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"s_ts", "p_t_a", "v_t", "user_act", "is_dup", "type", "score_infos", "aid", "mid", "biz", "social_status", "comment_num", "comment_staytime", "tag_level2_id", "play_count", "digg_count", "challenge_id", "is_ads"}), null, new SequenceFilter(SetsKt__SetsJVMKt.setOf("click_comment_button"), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_current_feed", SetsKt__SetsJVMKt.setOf(ProfileManager.VERSION))), null), CollectionsKt__CollectionsKt.listOf((Object[]) new SequenceConfig[]{sequenceConfig, sequenceConfig2}), null, null), new TimingConfig(CollectionsKt__CollectionsJVMKt.listOf(4), null), 0, false, false)});
    }
}
