package X;

import bytekn.foundation.logger.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c1M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1000010c1M {
    public static NearbyPageType LIZ;

    public static void LIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPageState = ");
        sb.append(pageType);
        log.d("NearbyPageStateManager", StringBuilderCache.release(sb));
        LIZ = pageType;
    }
}
