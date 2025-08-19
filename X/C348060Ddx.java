package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ddx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C348060Ddx {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static String LIZ(Integer num, String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        switch (eventName.hashCode()) {
            case -1341549256:
                if (eventName.equals("click_product_detail")) {
                    if (num == null) {
                        return "click_product_detail";
                    }
                    if (num.intValue() != 2 && num.intValue() != 3) {
                        if (num.intValue() != 1) {
                            return "click_product_detail";
                        }
                        return "vs_livesdk_click_product_detail";
                    }
                    return "vs_video_click_product_detail";
                }
                return eventName;
            case -1263773160:
                if (eventName.equals("show_product_params_detail")) {
                    if (num == null) {
                        return "show_product_params_detail";
                    }
                    if (num.intValue() != 2 && num.intValue() != 3) {
                        if (num.intValue() != 1) {
                            return "show_product_params_detail";
                        }
                        return "vs_livesdk_show_product_params_detail";
                    }
                    return "vs_video_show_product_params_detail";
                }
                return eventName;
            case -547242443:
                if (eventName.equals("confirm_product_params")) {
                    if (num == null) {
                        return "confirm_product_params";
                    }
                    if (num.intValue() != 2 && num.intValue() != 3) {
                        if (num.intValue() != 1) {
                            return "confirm_product_params";
                        }
                        return "vs_livesdk_confirm_product_params";
                    }
                    return "vs_video_confirm_product_params";
                }
                return eventName;
            case 611778703:
                if (eventName.equals("click_add_to_cart")) {
                    if (num == null) {
                        return "click_add_to_cart";
                    }
                    if (num.intValue() != 2 && num.intValue() != 3) {
                        if (num.intValue() != 1) {
                            return "click_add_to_cart";
                        }
                        return "vs_livesdk_click_add_to_cart";
                    }
                    return "vs_video_click_add_to_cart";
                }
                return eventName;
            default:
                return eventName;
        }
    }
}
