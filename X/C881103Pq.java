package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.operators.OperatorConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.provider.LogFeatureConfigProvider;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.provider.LogFeatureProviderConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.provider.LogSceneSelectorConfig;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.03Pq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C881103Pq implements LogFeatureConfigProvider {
    public static final List<LogFeatureProviderConfig> LIZIZ;

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.provider.LogFeatureConfigProvider
    public final List<LogFeatureProviderConfig> getConfigs() {
        return LIZIZ;
    }

    static {
        LogSceneSelectorConfig logSceneSelectorConfig = C8313036m.LIZJ;
        List<LogFeatureProviderConfig> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new LogFeatureProviderConfig(logSceneSelectorConfig, "click_comment_button", "click_comment_button", null, "json", null), new LogFeatureProviderConfig(logSceneSelectorConfig, "favourite_video", "favourite_video", null, "json", null), new LogFeatureProviderConfig(logSceneSelectorConfig, "user_act", "video_play_finish", null, "json", CollectionsKt__CollectionsKt.listOf((Object[]) new OperatorConfig[]{new OperatorConfig("map", CollectionsKt__CollectionsJVMKt.listOf(ProfileManager.VERSION)), new OperatorConfig("or", null)})), new LogFeatureProviderConfig(logSceneSelectorConfig, "user_act", "like", null, "json", CollectionsKt__CollectionsKt.listOf((Object[]) new OperatorConfig[]{new OperatorConfig("map", CollectionsKt__CollectionsJVMKt.listOf("2")), new OperatorConfig("or", null)})), new LogFeatureProviderConfig(logSceneSelectorConfig, "user_act", "post_comment", null, "json", CollectionsKt__CollectionsKt.listOf((Object[]) new OperatorConfig[]{new OperatorConfig("map", CollectionsKt__CollectionsJVMKt.listOf("4")), new OperatorConfig("or", null)})), new LogFeatureProviderConfig(logSceneSelectorConfig, "user_act", "share_video", null, "json", CollectionsKt__CollectionsKt.listOf((Object[]) new OperatorConfig[]{new OperatorConfig("map", CollectionsKt__CollectionsJVMKt.listOf("8")), new OperatorConfig("or", null)})), new LogFeatureProviderConfig(logSceneSelectorConfig, "user_act", "follow", null, "json", CollectionsKt__CollectionsKt.listOf((Object[]) new OperatorConfig[]{new OperatorConfig("map", CollectionsKt__CollectionsJVMKt.listOf("16")), new OperatorConfig("or", null)})), new LogFeatureProviderConfig(logSceneSelectorConfig, "user_act", "enter_music_detail", null, "json", CollectionsKt__CollectionsKt.listOf((Object[]) new OperatorConfig[]{new OperatorConfig("map", CollectionsKt__CollectionsJVMKt.listOf("64")), new OperatorConfig("or", null)})), new LogFeatureProviderConfig(logSceneSelectorConfig, "user_act", "click_comment_button", null, "json", CollectionsKt__CollectionsKt.listOf((Object[]) new OperatorConfig[]{new OperatorConfig("map", CollectionsKt__CollectionsJVMKt.listOf("256")), new OperatorConfig("or", null)})), new LogFeatureProviderConfig(logSceneSelectorConfig, "user_act", "click_more_button", null, "json", CollectionsKt__CollectionsKt.listOf((Object[]) new OperatorConfig[]{new OperatorConfig("map", CollectionsKt__CollectionsJVMKt.listOf("512")), new OperatorConfig("or", null)})), new LogFeatureProviderConfig(logSceneSelectorConfig, "user_act", "enter_tag_detail", null, "json", CollectionsKt__CollectionsKt.listOf((Object[]) new OperatorConfig[]{new OperatorConfig("map", CollectionsKt__CollectionsJVMKt.listOf("1024")), new OperatorConfig("or", null)})), new LogFeatureProviderConfig(logSceneSelectorConfig, "user_act", "real_time_play", null, "json", CollectionsKt__CollectionsKt.listOf((Object[]) new OperatorConfig[]{new OperatorConfig("map", CollectionsKt__CollectionsJVMKt.listOf("2048")), new OperatorConfig("or", null)})), new LogFeatureProviderConfig(logSceneSelectorConfig, "comment_staytime", "close_comment", CollectionsKt__CollectionsJVMKt.listOf("duration"), "json", CollectionsKt__CollectionsJVMKt.listOf(new OperatorConfig("plus", null))));
        LIZIZ = listMutableListOf;
        listMutableListOf.addAll(C881203Pr.LIZ);
        listMutableListOf.addAll(C881403Pt.LIZ);
        listMutableListOf.addAll(C8320036t.LIZ);
        listMutableListOf.addAll(C881303Ps.LIZ);
    }
}
