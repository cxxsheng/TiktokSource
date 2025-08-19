package X;

import android.net.Uri;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.live.settings.DebugLynxTool;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("live_local_life_settings")
/* renamed from: X.1Gfi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2342311Gfi {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ() {
        C2343671Ghu c2343671Ghu = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null);
        if (c2343671Ghu == null || c2343671Ghu.LIZJ() != 1) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ() {
        C2343671Ghu c2343671Ghu = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null);
        if (c2343671Ghu == null || c2343671Ghu.LIZLLL() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL() {
        C2343671Ghu c2343671Ghu = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null);
        if (c2343671Ghu == null || c2343671Ghu.LJFF() != 1) {
            return false;
        }
        return true;
    }

    public static boolean LJI() {
        C2343671Ghu c2343671Ghu = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null);
        if (c2343671Ghu == null || c2343671Ghu.LJIIL() == 0) {
            return false;
        }
        return true;
    }

    public static boolean LJIIIIZZ() {
        C2343671Ghu c2343671Ghu = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null);
        if (c2343671Ghu == null || c2343671Ghu.LJJIJL() == 1) {
            return true;
        }
        return false;
    }

    public static String LJIIIZ() {
        String strLJJIIJZLJL;
        C2343671Ghu c2343671Ghu = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null);
        if (c2343671Ghu == null || (strLJJIIJZLJL = c2343671Ghu.LJJIIJZLJL()) == null) {
            strLJJIIJZLJL = "aweme://lynxview?channel=live_local_life_shelf_components&bundle=shelf_processor%2Ftemplate.js&dynamic=1&bdhm_bid=live_local_life_shelf_components&bdhm_pid=shelf_data_processor&module_name=shelf_paging_processor";
        }
        return LIZ(strLJJIIJZLJL);
    }

    public static boolean LJIIL() {
        C2343671Ghu c2343671Ghu = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null);
        if (c2343671Ghu == null || c2343671Ghu.LJIIIIZZ() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LJIILIIL() {
        C2343671Ghu c2343671Ghu = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null);
        if (c2343671Ghu == null || c2343671Ghu.LJIILJJIL() != 1) {
            return false;
        }
        return true;
    }

    public static boolean LJIILJJIL() {
        C2343671Ghu c2343671Ghu = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null);
        if (c2343671Ghu == null || c2343671Ghu.LJIL() == 1) {
            return true;
        }
        return false;
    }

    public static Map LJIILLIIL() {
        C2343671Ghu c2343671Ghu = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null);
        if (c2343671Ghu == null) {
            return null;
        }
        return c2343671Ghu.LJIJJLI();
    }

    public static String LJ() {
        String strLJII;
        Lazy lazy = DebugLynxTool.LIZ;
        C2343671Ghu c2343671Ghu = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null);
        if (c2343671Ghu == null || (strLJII = c2343671Ghu.LJII()) == null || strLJII.length() == 0) {
            strLJII = "aweme://lynxview?channel=live_local_life_shelf_components&bundle=shelf_processor%2Ftemplate.js&dynamic=1&bdhm_bid=live_local_life_shelf_components&bdhm_pid=shelf_data_processor&module_name=shelf_data_processor";
        }
        return LIZ(strLJII);
    }

    public static String LJFF() {
        String strLJJIIJ;
        Lazy lazy = DebugLynxTool.LIZ;
        C2343671Ghu c2343671Ghu = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null);
        if (c2343671Ghu == null || (strLJJIIJ = c2343671Ghu.LJJIIJ()) == null || strLJJIIJ.length() == 0) {
            strLJJIIJ = "aweme://lynxview?channel=live_local_life_shelf_components&bundle=collect_coupon_toast%2Ftemplate.js&dynamic=1&pad_use_phone_size=1&height_percent=100&width_percent=100";
        }
        return LIZ(strLJJIIJ);
    }

    public static String LJII() {
        String strLJJIIZ;
        Lazy lazy = DebugLynxTool.LIZ;
        C2343671Ghu c2343671Ghu = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null);
        if (c2343671Ghu == null || (strLJJIIZ = c2343671Ghu.LJJIIZ()) == null || strLJJIIZ.length() == 0) {
            strLJJIIZ = "aweme://lynxview?channel=live_local_life_shelf_components&bundle=shelf_processor%2Ftemplate.js&dynamic=1";
        }
        return LIZ(strLJJIIZ);
    }

    public static int LJIIJ() {
        C2335221GMj c2335221GMjLJJJIL;
        Integer numLIZIZ;
        C2343671Ghu c2343671Ghu = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null);
        if (c2343671Ghu != null && (c2335221GMjLJJJIL = c2343671Ghu.LJJJIL()) != null && (numLIZIZ = c2335221GMjLJJJIL.LIZIZ()) != null) {
            return numLIZIZ.intValue();
        }
        return 26;
    }

    public static int LJIIJJI() {
        C2335221GMj c2335221GMjLJJJIL;
        Integer numLJ;
        C2343671Ghu c2343671Ghu = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null);
        if (c2343671Ghu != null && (c2335221GMjLJJJIL = c2343671Ghu.LJJJIL()) != null && (numLJ = c2335221GMjLJJJIL.LJ()) != null) {
            return numLJ.intValue();
        }
        return CameraPositionSearchWaitTime.DEFAULT;
    }

    public static boolean LJIILL() {
        C2343671Ghu c2343671Ghu = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null);
        if ((c2343671Ghu == null || c2343671Ghu.LJJIJLIJ() != 0) && C01JR.LIZ()) {
            return true;
        }
        return false;
    }

    public static String LJIIZILJ() {
        String strLJJI;
        Lazy lazy = DebugLynxTool.LIZ;
        C2343671Ghu c2343671Ghu = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null);
        if (c2343671Ghu == null || (strLJJI = c2343671Ghu.LJJI()) == null || strLJJI.length() == 0) {
            strLJJI = "aweme://lynxview?channel=live_local_life_shelf_components&bundle=shelf_cell%2Ftemplate.js&dynamic=1";
        }
        return LIZ(strLJJI);
    }

    public static String LJIJ() {
        String strLJJIIZI;
        Lazy lazy = DebugLynxTool.LIZ;
        C2343671Ghu c2343671Ghu = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null);
        if (c2343671Ghu == null || (strLJJIIZI = c2343671Ghu.LJJIIZI()) == null || strLJJIIZI.length() == 0) {
            strLJJIIZI = "aweme://lynxview?channel=live_local_life_shelf_components&bundle=top_atmosphere%2Ftemplate.js&dynamic=1";
        }
        return LIZ(strLJJIIZI);
    }

    public static String LJIJI() {
        String strLJJIJIIJI;
        Lazy lazy = DebugLynxTool.LIZ;
        C2343671Ghu c2343671Ghu = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null);
        if (c2343671Ghu == null || (strLJJIJIIJI = c2343671Ghu.LJJIJIIJI()) == null) {
            strLJJIJIIJI = "aweme://lynxview?channel=live_local_life_shelf_components&bundle=topbar%2Ftemplate.js&dynamic=1";
        }
        return LIZ(strLJJIJIIJI);
    }

    public static String LIZ(String str) {
        String string = Uri.parse(str).buildUpon().appendQueryParameter("enable_js_runtime", "false").toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
