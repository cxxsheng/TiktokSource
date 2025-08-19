package X;

import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.ies.utility.SharedPrefHelper;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0AeW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C271970AeW {
    public static String LIZ = "live.pref.SHOW_SCROLL_TIPS";
    public static int LIZIZ;
    public static boolean LIZJ;
    public static final List<String> LIZLLL;

    static {
        ArrayList arrayList = new ArrayList();
        LIZLLL = arrayList;
        arrayList.add("tv_broadcast_feed_card");
        arrayList.add("tv_broadcast_task");
    }

    public static boolean LIZ() {
        if (new SSettingKey<Integer>() { // from class: X.04UV
        }.getValue().intValue() == 1) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(String str, AbstractC272200Aet abstractC272200Aet, boolean z, InterfaceC273310Agg interfaceC273310Agg) {
        if (LiveFlavorUtils.isDouyin) {
            if (!LIZ() && !((ArrayList) LIZLLL).contains(str)) {
                return;
            }
            LIZJ = false;
            LIZ = "live.pref.SHOW_SCROLL_TIPS";
            LIZIZ = 0;
            if (abstractC272200Aet != null && abstractC272200Aet.size() > 1 && interfaceC273310Agg != null) {
                if (z) {
                    LIZIZ = 1;
                    return;
                }
                SharedPrefHelper sharedPrefHelperLIZIZ = SharedPrefHelper.LIZIZ(C1621630sBy.LJI());
                if (!sharedPrefHelperLIZIZ.LJ("live.pref.SHOW_SCROLL_TIPS", true)) {
                    interfaceC273310Agg.LIZ(false);
                    return;
                }
                sharedPrefHelperLIZIZ.LJIIIZ(Boolean.FALSE, "live.pref.SHOW_SCROLL_TIPS");
                sharedPrefHelperLIZIZ.LIZ();
                interfaceC273310Agg.LIZ(true);
                LIZIZ = 2;
                return;
            }
            LIZIZ = 1;
            if (!SharedPrefHelper.LIZIZ(C1621630sBy.LJI()).LJ("live.pref.SHOW_SCROLL_TIPS", true) || abstractC272200Aet == null || abstractC272200Aet.size() > 1) {
                return;
            }
            LIZJ = true;
        }
    }
}
