package X;

import com.bytedance.android.shopping.store.home.entity.ECStoreDynamicTabDTO;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0NRi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C598150NRi {
    public static boolean LIZ(Integer num, ECStoreDynamicTabDTO eCStoreDynamicTabDTO) {
        if (num == null) {
            return false;
        }
        if ((num.intValue() != 2 && num.intValue() != 3) || eCStoreDynamicTabDTO == null) {
            return false;
        }
        String bundleUrl = eCStoreDynamicTabDTO.getBundleUrl();
        if ((bundleUrl == null || StringsKt__StringsKt.isBlank(bundleUrl)) && (eCStoreDynamicTabDTO == null || eCStoreDynamicTabDTO.getConfig() == null)) {
            return false;
        }
        return true;
    }
}
