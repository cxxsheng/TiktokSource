package X;

import com.bytedance.locallife.aweme.groupon.bizmodule.feed.refresh.FeedEventAutoRefreshHelper;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bUJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C979520bUJ {
    @JvmStatic
    public static FeedEventAutoRefreshHelper LIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        return FeedEventAutoRefreshHelper.LJFF.LIZ(pageType, true);
    }
}
