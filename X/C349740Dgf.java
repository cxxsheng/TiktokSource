package X;

import com.bytedance.android.ec.model.order.IOrderSchema;
import com.bytedance.android.shopping.buynow.starter.BuyNowStarterOpt;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dgf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C349740Dgf {
    public static BuyNowStarterOpt LIZ(IOrderSchema orderSchema, C349650DgW c349650DgW, String str, String str2, int i) {
        String string = str;
        if ((i & 4) != 0) {
            string = null;
        }
        Intrinsics.checkNotNullParameter(orderSchema, "orderSchema");
        if (string == null) {
            string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        return new BuyNowStarterOpt(string, orderSchema, c349650DgW, null, str2);
    }
}
