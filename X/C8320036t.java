package X;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.provider.LogFeatureProviderConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.provider.LogSceneSelectorConfig;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.036t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8320036t {
    public static final List<LogFeatureProviderConfig> LIZ;

    static {
        LogSceneSelectorConfig logSceneSelectorConfig = C8313036m.LIZJ;
        LIZ = CollectionsKt__CollectionsKt.mutableListOf(new LogFeatureProviderConfig(logSceneSelectorConfig, "favourite_video", "favourite_video", null, "json", null), new LogFeatureProviderConfig(logSceneSelectorConfig, "like", "like", null, "json", null), new LogFeatureProviderConfig(logSceneSelectorConfig, "post_comment", "post_comment", null, "json", null), new LogFeatureProviderConfig(logSceneSelectorConfig, "share_video", "share_video", null, "json", null), new LogFeatureProviderConfig(logSceneSelectorConfig, "follow", "follow", null, "json", null));
    }
}
