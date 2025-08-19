package X;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vbO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1752710vbO {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String closeMethod, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(closeMethod, "closeMethod");
        HashMap map = new HashMap();
        map.put("close_method", closeMethod);
        if (z) {
            str = "search_result_ad";
        } else {
            str = "search_result_double_column_ad";
        }
        map.put("ad_type", str);
        C1866710yZG.LJFF("close", map);
    }
}
