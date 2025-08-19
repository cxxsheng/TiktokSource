package X;

import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bWy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C981170bWy {
    public static InterfaceC983780bbB LIZ(NearbyPageType nearbyPageType) {
        Intrinsics.checkNotNullParameter(nearbyPageType, "<this>");
        return C981160bWx.LJI.get(nearbyPageType.getServerCode());
    }
}
