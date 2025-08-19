package X;

import com.ss.android.ugc.aweme.feed.api.FeedModuleServiceImpl;
import com.ss.android.ugc.aweme.feed.api.IFeedModuleService;

/* renamed from: X.0362, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0362 {
    public static volatile IFeedModuleService LIZ;

    public static IFeedModuleService LIZ() {
        if (LIZ == null) {
            LIZ = FeedModuleServiceImpl.LIZ();
        }
        return LIZ;
    }
}
