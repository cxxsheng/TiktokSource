package X;

import com.ss.android.ugc.aweme.bizmodule.diamond.cache.NearbyDiamondCacheManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bji, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C989070bji {
    @JvmStatic
    public static NearbyDiamondCacheManager LIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        return NearbyDiamondCacheManager.LJ.LIZ(pageType, true);
    }
}
