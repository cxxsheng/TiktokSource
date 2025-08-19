package X;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.operators.OperatorConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.process.ProcessedFeatureProviderConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.process.SceneSelectConfig;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.03QI, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03QI {
    public static final List<ProcessedFeatureProviderConfig> LIZ = CollectionsKt__CollectionsKt.mutableListOf(new ProcessedFeatureProviderConfig("comment_duration", "user_act2", new SceneSelectConfig(null, null, CollectionsKt__CollectionsKt.emptyList()), CollectionsKt__CollectionsJVMKt.listOf(new OperatorConfig("or", null)), CollectionsKt__CollectionsKt.listOf((Object[]) new OperatorConfig[]{new OperatorConfig("scope_larger", CollectionsKt__CollectionsJVMKt.listOf("0")), new OperatorConfig("map", CollectionsKt__CollectionsJVMKt.listOf("8192"))})), new ProcessedFeatureProviderConfig("comment_duration", "user_act2", new SceneSelectConfig(null, null, CollectionsKt__CollectionsKt.emptyList()), CollectionsKt__CollectionsJVMKt.listOf(new OperatorConfig("or", null)), CollectionsKt__CollectionsKt.listOf((Object[]) new OperatorConfig[]{new OperatorConfig("scope_larger", CollectionsKt__CollectionsJVMKt.listOf("3000")), new OperatorConfig("map", CollectionsKt__CollectionsJVMKt.listOf("16384"))})), new ProcessedFeatureProviderConfig("comment_duration", "user_act2", new SceneSelectConfig(null, null, CollectionsKt__CollectionsKt.emptyList()), CollectionsKt__CollectionsJVMKt.listOf(new OperatorConfig("or", null)), CollectionsKt__CollectionsKt.listOf((Object[]) new OperatorConfig[]{new OperatorConfig("scope_larger", CollectionsKt__CollectionsJVMKt.listOf("7000")), new OperatorConfig("map", CollectionsKt__CollectionsJVMKt.listOf("32768"))})), new ProcessedFeatureProviderConfig("p_t_a", "p_t_a_2s", new SceneSelectConfig(null, null, CollectionsKt__CollectionsKt.emptyList()), null, CollectionsKt__CollectionsKt.listOf((Object[]) new OperatorConfig[]{new OperatorConfig("scope_larger", CollectionsKt__CollectionsJVMKt.listOf("2000")), new OperatorConfig("map", CollectionsKt__CollectionsJVMKt.listOf("true"))})));
}
