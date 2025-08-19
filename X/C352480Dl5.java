package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dl5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C352480Dl5 {
    public static final String LIZ(C352460Dl3 c352460Dl3) {
        Intrinsics.checkNotNullParameter(c352460Dl3, "<this>");
        String str = c352460Dl3.LJI;
        if (Intrinsics.areEqual(str, "ultimateBuyNow")) {
            return "/order/component/createOrder/";
        }
        if (Intrinsics.areEqual(str, "continuePay")) {
            return "/order/yata/createPay";
        }
        return "/order/yata/createOrder";
    }

    public static final String LIZIZ(C352460Dl3 c352460Dl3) {
        Intrinsics.checkNotNullParameter(c352460Dl3, "<this>");
        String str = c352460Dl3.LJI;
        if (Intrinsics.areEqual(str, "ultimateBuyNow")) {
            return "/order/component/confirmOrderEdit/";
        }
        if (Intrinsics.areEqual(str, "continuePay")) {
            return "/order/yata/getPayMethodEdit";
        }
        return "/order/yata/confirmOrderEdit";
    }

    public static final String LIZJ(C352460Dl3 c352460Dl3) {
        Intrinsics.checkNotNullParameter(c352460Dl3, "<this>");
        String str = c352460Dl3.LJI;
        if (Intrinsics.areEqual(str, "ultimateBuyNow")) {
            return "/order/component/confirmOrder/";
        }
        if (Intrinsics.areEqual(str, "continuePay")) {
            return "/order/yata/getPayMethod";
        }
        return "/order/yata/confirmOrderRender";
    }
}
