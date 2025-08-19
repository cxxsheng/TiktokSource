package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.commerce.sdk.mall.preload.MixedMallPreloadUtil;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NDf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C594480NDf {
    public static boolean LIZ;

    public static boolean LIZLLL() {
        C0NIQ.LIZ.getClass();
        return C0NIQ.LIZIZ();
    }

    public static String LIZ() {
        MixedMallPreloadUtil.LIZ.getClass();
        String str = MixedMallPreloadUtil.LJIILL;
        if (str != null) {
            MixedMallPreloadUtil.LJIILL = null;
            return str;
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static int LIZIZ(FragmentActivity fragmentActivity) {
        int i = C14HE.LJIIL;
        C920003bv.LIZ.getClass();
        return C14HE.LJIIIZ(fragmentActivity);
    }

    public static String LIZJ(String str) {
        if (str == null) {
            return "";
        }
        switch (str.hashCode()) {
            case -1382453013:
                if (!str.equals("NOTIFICATION")) {
                    return "";
                }
                return "message";
            case 2223327:
                if (!str.equals("HOME")) {
                    return "";
                }
                return "homepage_hot";
            case 2614219:
                if (!str.equals("USER")) {
                    return "";
                }
                return "personal_homepage";
            case 1496902551:
                if (!str.equals("SHOPPING_CART")) {
                    return "";
                }
                return "homepage_cart";
            default:
                return "";
        }
    }
}
