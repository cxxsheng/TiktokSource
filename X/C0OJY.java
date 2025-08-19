package X;

import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.model.promotion.ECResourceConfig;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OJY, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OJY {
    public static Map<String, ECResourceConfig> LIZ;

    public static List LIZ(String viewId, String str) {
        boolean z;
        ECResourceConfig eCResourceConfig;
        Map<String, List<String>> colors;
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        if (LIZ == null) {
            try {
                String liveListTabSkinConfig = EComABUtils.getLiveListTabSkinConfig();
                if (!C620250OEi.LIZ(liveListTabSkinConfig)) {
                    liveListTabSkinConfig = null;
                }
                if (liveListTabSkinConfig == null) {
                    liveListTabSkinConfig = "{\"instant_retail_shop_merge_green\":{\"colors\":{\"live_list_tab_text_selected_color\":[\"#00BC35\"],\"live_list_tab_text_unselected_color\":[\"#80161823\"],\"live_list_tab_text_disabled_color\":[\"#40161823\"],\"live_list_tab_bg_selected_color\":[\"#1400C638\"],\"live_list_tab_bg_unselected_color\":[\"#08161823\"],\"live_list_tab_bg_disabled_color\":[\"#08161823\"]}}}";
                }
                LIZ = (Map) C19871112iA.LIZ.fromJson(liveListTabSkinConfig, new TypeToken<Map<String, ? extends ECResourceConfig>>() { // from class: X.0Fle
                }.getType());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.h.tab.ecl30", "indolcon", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
        }
        Map<String, ECResourceConfig> map = LIZ;
        if (map == null || (eCResourceConfig = map.get(str)) == null || (colors = eCResourceConfig.getColors()) == null) {
            return null;
        }
        return colors.get(viewId);
    }
}
