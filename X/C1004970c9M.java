package X;

import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.utils.DateUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c9M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1004970c9M {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (DateUtils.isSameDay(C1002590c5W.LIZJ(pageType, "nearby_festival_bubble").getLong("festival_bubble_last_show_time", 0L) * 1000)) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (DateUtils.isSameDay(C1002590c5W.LIZJ(pageType, "nearby_festival_bubble").getLong("weekend_bubble_last_show_time", 0L) * 1000)) {
            return true;
        }
        return false;
    }
}
