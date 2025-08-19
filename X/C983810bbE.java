package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bbE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C983810bbE {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(NearbyPageType pageType, String grouponBtmDValue) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(grouponBtmDValue, "grouponBtmDValue");
        if (pageType == NearbyPageType.TAB_NEARBY) {
            return "c064298.d674334";
        }
        if (grouponBtmDValue.length() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("c50067.");
            sb.append(grouponBtmDValue);
            return StringBuilderCache.release(sb);
        }
        return "c50067.d733002";
    }
}
