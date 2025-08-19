package X;

import com.ss.android.ugc.aweme.discover.model.Coupon;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YNB, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YNB {
    public static boolean LIZ(Coupon couponInfo) {
        boolean z;
        Intrinsics.checkNotNullParameter(couponInfo, "couponInfo");
        String secondTag = couponInfo.getSecondTag();
        if (secondTag != null && secondTag.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }
}
