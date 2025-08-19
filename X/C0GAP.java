package X;

import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GAP, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GAP {
    public static int LIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        int i = C0GAO.LIZ[pageType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return 2;
            }
            return 4;
        }
        return 3;
    }
}
