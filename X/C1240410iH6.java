package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.feed.cache.experiment.FeedCacheConfigItem;
import com.ss.android.ugc.aweme.feed.cache.experiment.FeedMultistageConfig;
import kotlin.collections.CollectionsKt__CollectionsKt;

@ABKey("feed_cache_multistage_config")
/* renamed from: X.0iH6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1240410iH6 {

    @Group(isDefault = true, value = "默认状态")
    public static final FeedMultistageConfig LIZ;
    public static volatile FeedMultistageConfig LIZIZ;

    static {
        FeedMultistageConfig feedMultistageConfig = new FeedMultistageConfig(CollectionsKt__CollectionsKt.listOf((Object[]) new FeedCacheConfigItem[]{new FeedCacheConfigItem("layer1", 1, 24L, "sati"), new FeedCacheConfigItem("layer2", 2, 24L, "sati"), new FeedCacheConfigItem("backup", 1, 24L, "sati_stand_by")}));
        LIZ = feedMultistageConfig;
        LIZIZ = feedMultistageConfig;
    }
}
