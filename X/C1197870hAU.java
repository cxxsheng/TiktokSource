package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchAnnieXCardRenderExperiment;

@ABKey("enable_ecom_search_goods_image_lynx_preload_android")
/* renamed from: X.0hAU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1197870hAU {
    public static boolean LIZ() {
        if (!C1193820h3x.LIZ() || ABManager.getInstance().getIntValue(true, "enable_ecom_search_goods_image_lynx_preload_android", 31744, 0) != 1 || ((Number) PhotoSearchAnnieXCardRenderExperiment.LIZ.getValue()).intValue() == 1) {
            return false;
        }
        return true;
    }
}
