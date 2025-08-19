package X;

import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.10lu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19384710lu {
    public final Map LIZ() {
        String str;
        HashMap map = new HashMap();
        map.put("card_partition", String.valueOf(0));
        if (C19362310iI.LIZIZ.LJIIIIZZ()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_hit_mate", str);
        map.put("card_style", String.valueOf(0));
        map.put("hit_ab_test", String.valueOf(1));
        map.put("btn_in_value", String.valueOf(0));
        map.put("use_profile_show_identify_auth_info", Boolean.TRUE.toString());
        if (C19274310Ly.LIZ()) {
            map.put("collection_tab_to_cards", String.valueOf(C19274310Ly.LIZIZ()));
        }
        return map;
    }
}
