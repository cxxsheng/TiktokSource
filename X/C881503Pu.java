package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.operators.OperatorConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.provider.LogFeatureConfigProvider;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.provider.LogFeatureProviderConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.provider.LogSceneSelectorConfig;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.03Pu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C881503Pu implements LogFeatureConfigProvider {
    public static final List<String> LIZIZ;
    public static final Map<String, String> LIZJ;
    public static final List<LogFeatureProviderConfig> LIZLLL;

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.provider.LogFeatureConfigProvider
    public final List<LogFeatureProviderConfig> getConfigs() {
        return LIZLLL;
    }

    static {
        C886203Rp c886203Rp = C886203Rp.LIZ;
        List<String> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"global", "single-feed", "tab", "group_id", UGCMonitor.EVENT_COMMENT, "comment_id"});
        LIZIZ = listListOf;
        Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("tab", "enter_from"), TuplesKt.to("group_id", "group_id"), TuplesKt.to("comment_id", "comment_id"));
        LIZJ = mapMapOf;
        LogSceneSelectorConfig logSceneSelectorConfig = new LogSceneSelectorConfig(listListOf, mapMapOf);
        LogSceneSelectorConfig logSceneSelectorConfig2 = new LogSceneSelectorConfig(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"global", "single-feed", "tab", "group_id", UGCMonitor.EVENT_COMMENT, "."}), MapsKt__MapsKt.mapOf(TuplesKt.to("tab", "enter_from"), TuplesKt.to("group_id", "group_id")));
        LogSceneSelectorConfig logSceneSelectorConfig3 = new LogSceneSelectorConfig(listListOf, mapMapOf);
        LogSceneSelectorConfig logSceneSelectorConfig4 = new LogSceneSelectorConfig(listListOf, MapsKt__MapsKt.mapOf(TuplesKt.to("tab", "enter_from"), TuplesKt.to("group_id", "group_id"), TuplesKt.to("comment_id", "reply_to_comment_id")));
        LogSceneSelectorConfig logSceneSelectorConfig5 = new LogSceneSelectorConfig(listListOf, mapMapOf);
        LIZLLL = CollectionsKt__CollectionsKt.mutableListOf(new LogFeatureProviderConfig(logSceneSelectorConfig, "comment_id", "comment_duration", CollectionsKt__CollectionsJVMKt.listOf("comment_id"), "json", null), new LogFeatureProviderConfig(logSceneSelectorConfig, "position", "comment_duration", CollectionsKt__CollectionsJVMKt.listOf("parent_position"), "json", null), new LogFeatureProviderConfig(logSceneSelectorConfig, "group_id", "comment_duration", CollectionsKt__CollectionsJVMKt.listOf("group_id"), "json", null), new LogFeatureProviderConfig(logSceneSelectorConfig, "is_cold_start", "comment_duration", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"sort_tags", "cold_start"}), "json", null), new LogFeatureProviderConfig(logSceneSelectorConfig, "is_hot", "comment_duration", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"sort_tags", "top_list"}), "json", null), new LogFeatureProviderConfig(logSceneSelectorConfig, "comment_duration", "comment_duration", CollectionsKt__CollectionsJVMKt.listOf("duration"), "json", null), new LogFeatureProviderConfig(logSceneSelectorConfig, "content_type", "comment_duration", CollectionsKt__CollectionsJVMKt.listOf("content_type"), "json", null), new LogFeatureProviderConfig(logSceneSelectorConfig3, "comment_act", "like_comment", null, "json", CollectionsKt__CollectionsKt.listOf((Object[]) new OperatorConfig[]{new OperatorConfig("map", CollectionsKt__CollectionsJVMKt.listOf(ProfileManager.VERSION)), new OperatorConfig("or", null)})), new LogFeatureProviderConfig(logSceneSelectorConfig4, "comment_act", "post_comment", null, "json", CollectionsKt__CollectionsKt.listOf((Object[]) new OperatorConfig[]{new OperatorConfig("map", CollectionsKt__CollectionsJVMKt.listOf("2")), new OperatorConfig("or", null)})), new LogFeatureProviderConfig(new LogSceneSelectorConfig(listListOf, MapsKt__MapsKt.mapOf(TuplesKt.to("tab", "enter_from"), TuplesKt.to("group_id", "group_id"), TuplesKt.to("comment_id", "parent_comment_id"))), "comment_act", "show_more_reply", null, "json", CollectionsKt__CollectionsKt.listOf((Object[]) new OperatorConfig[]{new OperatorConfig("map", CollectionsKt__CollectionsJVMKt.listOf("4")), new OperatorConfig("or", null)})), new LogFeatureProviderConfig(logSceneSelectorConfig5, "comment_act", "dislike_comment", null, "json", CollectionsKt__CollectionsKt.listOf((Object[]) new OperatorConfig[]{new OperatorConfig("map", CollectionsKt__CollectionsJVMKt.listOf("8")), new OperatorConfig("or", null)})), new LogFeatureProviderConfig(new LogSceneSelectorConfig(listListOf, mapMapOf), "comment_act", "delete_comment", null, "json", CollectionsKt__CollectionsKt.listOf((Object[]) new OperatorConfig[]{new OperatorConfig("map", CollectionsKt__CollectionsJVMKt.listOf("16")), new OperatorConfig("or", null)})), new LogFeatureProviderConfig(new LogSceneSelectorConfig(listListOf, MapsKt__MapsKt.mapOf(TuplesKt.to("tab", "enter_from"), TuplesKt.to("group_id", "enter_group_id"), TuplesKt.to("comment_id", "comment_id"))), "comment_act", "trending_words_click", null, "json", CollectionsKt__CollectionsKt.listOf((Object[]) new OperatorConfig[]{new OperatorConfig("map", CollectionsKt__CollectionsJVMKt.listOf("32")), new OperatorConfig("or", null)})), new LogFeatureProviderConfig(new LogSceneSelectorConfig(listListOf, mapMapOf), "comment_act", "enter_personal_detail", null, "json", CollectionsKt__CollectionsKt.listOf((Object[]) new OperatorConfig[]{new OperatorConfig("map", CollectionsKt__CollectionsJVMKt.listOf("64")), new OperatorConfig("or", null)})), new LogFeatureProviderConfig(logSceneSelectorConfig2, "is_author", "close_comment", CollectionsKt__CollectionsJVMKt.listOf("is_author"), "json", null));
    }
}
