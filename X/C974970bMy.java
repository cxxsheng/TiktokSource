package X;

import com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2FeedCacheManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bMy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C974970bMy {
    public static NearbyC2FeedCacheManager LIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        return NearbyC2FeedCacheManager.LJIJ.LIZ(pageType, true);
    }
}
