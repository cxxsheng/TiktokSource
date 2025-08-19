package X;

import com.ss.android.ugc.aweme.bizmodule.guide.NearbyTripGuideManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bXL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C981400bXL {
    @JvmStatic
    public static NearbyTripGuideManager LIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        return NearbyTripGuideManager.LJIIIZ.LIZ(pageType, true);
    }
}
