package X;

import java.util.List;

/* renamed from: X.0CgQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C324110CgQ {
    public static String LIZ(long j, List list) {
        if (list != null && j < list.size()) {
            return (String) list.get((int) j);
        }
        if (j == 0) {
            return "product_detail_coupon";
        }
        if (j == 1) {
            return "product_detail_discount";
        }
        if (j != 2) {
            if (j == 3) {
                return "product_detail_point";
            }
            if (j == 4) {
                return "product_detail_activity";
            }
            return "product_detail";
        }
        return "product_detail";
    }
}
