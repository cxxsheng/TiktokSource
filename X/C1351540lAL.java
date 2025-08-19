package X;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lAL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1351540lAL {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String errorType, String str, String str2) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("errType", errorType);
        if (str == null) {
            str = "";
        }
        pairArr[1] = TuplesKt.to("enter_from", str);
        if (str2 == null) {
            str2 = "";
        }
        pairArr[2] = TuplesKt.to("enter_method", str2);
        C1866710yZG.LJFF("im_mango_card_error_report", MapsKt__MapsKt.mapOf(pairArr));
    }
}
