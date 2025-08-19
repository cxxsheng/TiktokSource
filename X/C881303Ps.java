package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.operators.OperatorConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.provider.LogFeatureProviderConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.provider.LogSceneSelectorConfig;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.03Ps, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C881303Ps {
    public static final List<LogFeatureProviderConfig> LIZ;

    static {
        LogSceneSelectorConfig logSceneSelectorConfig = C8313036m.LIZJ;
        LIZ = CollectionsKt__CollectionsKt.mutableListOf(new LogFeatureProviderConfig(logSceneSelectorConfig, "labels", "video_play_finish", null, "json", CollectionsKt__CollectionsKt.listOf((Object[]) new OperatorConfig[]{new OperatorConfig("map", CollectionsKt__CollectionsJVMKt.listOf(ProfileManager.VERSION)), new OperatorConfig("or", null)})), new LogFeatureProviderConfig(logSceneSelectorConfig, "labels", "like", null, "json", CollectionsKt__CollectionsKt.listOf((Object[]) new OperatorConfig[]{new OperatorConfig("map", CollectionsKt__CollectionsJVMKt.listOf("2")), new OperatorConfig("or", null)})), new LogFeatureProviderConfig(logSceneSelectorConfig, "labels", "share_video_success", null, "json", CollectionsKt__CollectionsKt.listOf((Object[]) new OperatorConfig[]{new OperatorConfig("map", CollectionsKt__CollectionsJVMKt.listOf("4")), new OperatorConfig("or", null)})), new LogFeatureProviderConfig(logSceneSelectorConfig, "labels", "post_comment", null, "json", CollectionsKt__CollectionsKt.listOf((Object[]) new OperatorConfig[]{new OperatorConfig("map", CollectionsKt__CollectionsJVMKt.listOf("8")), new OperatorConfig("or", null)})), new LogFeatureProviderConfig(logSceneSelectorConfig, "labels", "follow", null, "json", CollectionsKt__CollectionsKt.listOf((Object[]) new OperatorConfig[]{new OperatorConfig("map", CollectionsKt__CollectionsJVMKt.listOf("16")), new OperatorConfig("or", null)})), new LogFeatureProviderConfig(logSceneSelectorConfig, "labels", "enter_personal_detail", null, "json", CollectionsKt__CollectionsKt.listOf((Object[]) new OperatorConfig[]{new OperatorConfig("map", CollectionsKt__CollectionsJVMKt.listOf("32")), new OperatorConfig("or", null)})), new LogFeatureProviderConfig(logSceneSelectorConfig, "labels", "dislike", null, "json", CollectionsKt__CollectionsKt.listOf((Object[]) new OperatorConfig[]{new OperatorConfig("map", CollectionsKt__CollectionsJVMKt.listOf("64")), new OperatorConfig("or", null)})), new LogFeatureProviderConfig(logSceneSelectorConfig, "labels", "favourite_video", null, "json", CollectionsKt__CollectionsKt.listOf((Object[]) new OperatorConfig[]{new OperatorConfig("map", CollectionsKt__CollectionsJVMKt.listOf("128")), new OperatorConfig("or", null)})), new LogFeatureProviderConfig(logSceneSelectorConfig, "labels", "play_time", null, "json", CollectionsKt__CollectionsJVMKt.listOf(new OperatorConfig("long_or", CollectionsKt__CollectionsJVMKt.listOf("4611686018427387904")))));
    }
}
