package X;

import com.bytedance.android.ec.core.utils.StringUtilsKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0NtP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C612440NtP {
    @JvmStatic
    public static C1886380z4z LIZJ() {
        String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty("mall_infeed_product_image");
        if (strTakeIfNotEmpty == null) {
            strTakeIfNotEmpty = "unknown";
        }
        return new C1886380z4z("ec_mall_infeed", strTakeIfNotEmpty);
    }

    @JvmStatic
    public static C1886380z4z LIZ(String str) {
        String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(str);
        if (strTakeIfNotEmpty == null) {
            strTakeIfNotEmpty = "unknown";
        }
        return new C1886380z4z("ec_detail", strTakeIfNotEmpty);
    }

    @JvmStatic
    public static C1886380z4z LIZIZ(String str) {
        String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(str);
        if (strTakeIfNotEmpty == null) {
            strTakeIfNotEmpty = "unknown";
        }
        return new C1886380z4z("ec_live", strTakeIfNotEmpty);
    }

    @JvmStatic
    public static C1886380z4z LIZLLL(String str) {
        String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(str);
        if (strTakeIfNotEmpty == null) {
            strTakeIfNotEmpty = "unknown";
        }
        return new C1886380z4z("ec_shop", strTakeIfNotEmpty);
    }

    @JvmStatic
    public static C1886380z4z LJ(String str) {
        String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(str);
        if (strTakeIfNotEmpty == null) {
            strTakeIfNotEmpty = "unknown";
        }
        return new C1886380z4z("ec_window", strTakeIfNotEmpty);
    }
}
