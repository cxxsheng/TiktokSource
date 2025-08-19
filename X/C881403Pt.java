package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.operators.OperatorConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.provider.LogFeatureProviderConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.provider.LogSceneSelectorConfig;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.03Pt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C881403Pt {
    public static final List<LogFeatureProviderConfig> LIZ;

    static {
        LogSceneSelectorConfig logSceneSelectorConfig = C8313036m.LIZJ;
        LIZ = CollectionsKt__CollectionsKt.mutableListOf(new LogFeatureProviderConfig(logSceneSelectorConfig, "tuji_st", "graphic_detail_playtime", CollectionsKt__CollectionsJVMKt.listOf("duration"), "json", CollectionsKt__CollectionsJVMKt.listOf(new OperatorConfig("plus", null))), new LogFeatureProviderConfig(logSceneSelectorConfig, "tuji_act", "multi_photo_slide", null, "json", CollectionsKt__CollectionsKt.listOf((Object[]) new OperatorConfig[]{new OperatorConfig("map", CollectionsKt__CollectionsJVMKt.listOf(ProfileManager.VERSION)), new OperatorConfig("or", null)})), new LogFeatureProviderConfig(logSceneSelectorConfig, "tuji_act", "enter_graphic_detail", null, "json", CollectionsKt__CollectionsKt.listOf((Object[]) new OperatorConfig[]{new OperatorConfig("map", CollectionsKt__CollectionsJVMKt.listOf("2")), new OperatorConfig("or", null)})));
    }
}
