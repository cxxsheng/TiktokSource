package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.ugc.aweme.photos.ab.Config;
import kotlin.collections.CollectionsKt__CollectionsKt;

@ABKey("AWEPhotoBackgroundColorExperiments")
/* renamed from: X.01M3, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01M3 {
    public static final Config LIZ;
    public static final float LIZIZ;
    public static final float LIZJ;
    public static final float LIZLLL;

    static {
        Config config = new Config(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_hot", "general_search", "homepage_fresh", "others_homepage", "homepage_familiar", "homepage_follow", "message", "personal_homepage_notification_page", "personal_homepage"}));
        Config config2 = (Config) ABManager.getInstance().getValueSafely(true, "AWEPhotoBackgroundColorExperiments", 31744, Config.class, config);
        if (config2 != null) {
            config = config2;
        }
        LIZ = config;
        LIZIZ = 0.2f;
        LIZJ = 0.1f;
        LIZLLL = 0.2f;
    }
}
