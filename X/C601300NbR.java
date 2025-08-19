package X;

import com.bytedance.android.shopping.store.home.entity.ToolType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NbR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C601300NbR {
    public static final String LIZ(ToolType toolType) {
        Intrinsics.checkNotNullParameter(toolType, "<this>");
        int i = C601280NbP.LIZ[toolType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return "unknown";
                        }
                        return "coupon_entrance";
                    }
                    return "order";
                }
                return "cart";
            }
            return "share";
        }
        return "service";
    }
}
