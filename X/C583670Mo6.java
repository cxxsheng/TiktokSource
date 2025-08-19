package X;

import com.bytedance.android.shopping.api.mall.opt.ECMallPopupRenderOptConfig;
import java.util.List;

/* renamed from: X.0Mo6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C583670Mo6 {
    public static ECMallPopupRenderOptConfig LIZ() {
        return ECMallPopupRenderOptConfig.config$delegate.getValue();
    }

    public static int LIZIZ(String str) {
        List<String> enabledPages;
        if (str == null || str.length() == 0) {
            return 0;
        }
        List<String> enabledPages2 = LIZ().getEnabledPages();
        if (enabledPages2 != null && !enabledPages2.isEmpty() && ((enabledPages = LIZ().getEnabledPages()) == null || !enabledPages.contains(str))) {
            return 0;
        }
        return LIZ().getStrategy();
    }
}
