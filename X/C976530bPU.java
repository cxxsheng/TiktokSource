package X;

import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.opt.cache.NearbyFeedColdCacheManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bPU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C976530bPU {
    @JvmStatic
    public static NearbyFeedColdCacheManager LIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        return NearbyFeedColdCacheManager.LJIIJJI.LIZ(pageType, true);
    }
}
