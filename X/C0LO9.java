package X;

import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0LO9, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LO9 {
    public static final NearbyPageType LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (StringsKt__StringsJVMKt.startsWith$default(str, "homepage_fresh", false, 2, null)) {
            return NearbyPageType.TAB_NEARBY;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(str, "homepage_life", false, 2, null)) {
            return NearbyPageType.TAB_GROUP_BUY;
        }
        if (!StringsKt__StringsJVMKt.startsWith$default(str, "life_dual_idpt", false, 2, null)) {
            return null;
        }
        return NearbyPageType.PAGE_GROUP_BUY;
    }
}
