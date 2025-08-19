package X;

import com.bytedance.android.shopping.feed.photofindsimilar.enums.InflowMainCardLocationType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DCg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C339430DCg {
    public static boolean LIZ(String str) {
        if (!Intrinsics.areEqual(str, InflowMainCardLocationType.FULL_TOP_BIG.getType()) && !Intrinsics.areEqual(str, InflowMainCardLocationType.FULL_TOP_SMALL.getType())) {
            return false;
        }
        return true;
    }
}
