package X;

import android.net.Uri;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.live.settings.DebugLynxTool;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gfh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2342301Gfh {
    public static WeakReference<C2343681Ghv> LIZ;

    public static boolean LIZIZ() {
        C2343681Ghv c2343681GhvLJFF = LJFF();
        if (c2343681GhvLJFF == null || c2343681GhvLJFF.LJFF() != 1) {
            return false;
        }
        return true;
    }

    public static boolean LJ() {
        C2343681Ghv c2343681GhvLJFF = LJFF();
        if (c2343681GhvLJFF == null || c2343681GhvLJFF.LJIIL() == 0) {
            return false;
        }
        return true;
    }

    public static boolean LJIIIIZZ() {
        C2343681Ghv c2343681GhvLJFF = LJFF();
        if (c2343681GhvLJFF == null || c2343681GhvLJFF.LJIIIIZZ() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LJIIIZ() {
        C2343681Ghv c2343681GhvLJFF = LJFF();
        if (c2343681GhvLJFF == null || c2343681GhvLJFF.LJIILJJIL() != 1) {
            return false;
        }
        return true;
    }

    public static Map LJIIJ() {
        C2343681Ghv c2343681GhvLJFF = LJFF();
        if (c2343681GhvLJFF != null) {
            return c2343681GhvLJFF.LJIJJLI();
        }
        return null;
    }

    public static String LJII() {
        String strLJJIIJZLJL;
        C2343681Ghv c2343681GhvLJFF = LJFF();
        if (c2343681GhvLJFF == null || (strLJJIIJZLJL = c2343681GhvLJFF.LJJIIJZLJL()) == null) {
            strLJJIIJZLJL = "aweme://lynxview?channel=live_local_life_shelf_components&bundle=shelf_processor%2Ftemplate.js&dynamic=1&bdhm_bid=live_local_life_shelf_components&bdhm_pid=shelf_data_processor&module_name=shelf_paging_processor";
        }
        return LIZ(strLJJIIJZLJL);
    }

    public static String LIZJ() {
        String strLJII;
        String str = "aweme://lynxview?channel=live_local_life_shelf_components&bundle=shelf_processor%2Ftemplate.js&dynamic=1&bdhm_bid=live_local_life_shelf_components&bdhm_pid=shelf_data_processor&module_name=shelf_data_processor";
        if (DebugLynxTool.LIZIZ()) {
            return LIZ(DebugLynxTool.LIZ("aweme://lynxview?channel=live_local_life_shelf_components&bundle=shelf_processor%2Ftemplate.js&dynamic=1&bdhm_bid=live_local_life_shelf_components&bdhm_pid=shelf_data_processor&module_name=shelf_data_processor"));
        }
        C2343681Ghv c2343681GhvLJFF = LJFF();
        if (c2343681GhvLJFF != null && (strLJII = c2343681GhvLJFF.LJII()) != null && strLJII.length() != 0) {
            str = strLJII;
        }
        return LIZ(str);
    }

    public static String LIZLLL() {
        String strLJJIIJ;
        String str = "aweme://lynxview?channel=live_local_life_shelf_components&bundle=collect_coupon_toast%2Ftemplate.js&dynamic=1&pad_use_phone_size=1&height_percent=100&width_percent=100";
        if (DebugLynxTool.LIZIZ()) {
            return LIZ(DebugLynxTool.LIZ("aweme://lynxview?channel=live_local_life_shelf_components&bundle=collect_coupon_toast%2Ftemplate.js&dynamic=1&pad_use_phone_size=1&height_percent=100&width_percent=100"));
        }
        C2343681Ghv c2343681GhvLJFF = LJFF();
        if (c2343681GhvLJFF != null && (strLJJIIJ = c2343681GhvLJFF.LJJIIJ()) != null && strLJJIIJ.length() != 0) {
            str = strLJJIIJ;
        }
        return LIZ(str);
    }

    public static C2343681Ghv LJFF() {
        C2343681Ghv c2343681Ghv;
        WeakReference<C2343681Ghv> weakReference = LIZ;
        if (weakReference != null && (c2343681Ghv = weakReference.get()) != null) {
            return c2343681Ghv;
        }
        C2343681Ghv c2343681Ghv2 = (C2343681Ghv) HostServiceUtilsKt.LJJJJLI().LIZ(C2343681Ghv.class, null, "live_local_life_settings");
        LIZ = new WeakReference<>(c2343681Ghv2);
        return c2343681Ghv2;
    }

    public static String LJI() {
        String strLJJIIZ;
        String str = "aweme://lynxview?channel=live_local_life_shelf_components&bundle=shelf_processor%2Ftemplate.js&dynamic=1";
        if (DebugLynxTool.LIZIZ()) {
            return LIZ(DebugLynxTool.LIZ("aweme://lynxview?channel=live_local_life_shelf_components&bundle=shelf_processor%2Ftemplate.js&dynamic=1"));
        }
        C2343681Ghv c2343681GhvLJFF = LJFF();
        if (c2343681GhvLJFF != null && (strLJJIIZ = c2343681GhvLJFF.LJJIIZ()) != null && strLJJIIZ.length() != 0) {
            str = strLJJIIZ;
        }
        return LIZ(str);
    }

    public static String LJIIJJI() {
        String strLJJI;
        String str = "aweme://lynxview?channel=live_local_life_shelf_components&bundle=shelf_cell%2Ftemplate.js&dynamic=1";
        if (DebugLynxTool.LIZIZ()) {
            return LIZ(DebugLynxTool.LIZ("aweme://lynxview?channel=live_local_life_shelf_components&bundle=shelf_cell%2Ftemplate.js&dynamic=1"));
        }
        C2343681Ghv c2343681GhvLJFF = LJFF();
        if (c2343681GhvLJFF != null && (strLJJI = c2343681GhvLJFF.LJJI()) != null && strLJJI.length() != 0) {
            str = strLJJI;
        }
        return LIZ(str);
    }

    public static String LJIIL() {
        String strLJJIIZI;
        String str = "aweme://lynxview?channel=live_local_life_shelf_components&bundle=top_atmosphere%2Ftemplate.js&dynamic=1";
        if (DebugLynxTool.LIZIZ()) {
            return LIZ(DebugLynxTool.LIZ("aweme://lynxview?channel=live_local_life_shelf_components&bundle=top_atmosphere%2Ftemplate.js&dynamic=1"));
        }
        C2343681Ghv c2343681GhvLJFF = LJFF();
        if (c2343681GhvLJFF != null && (strLJJIIZI = c2343681GhvLJFF.LJJIIZI()) != null && strLJJIIZI.length() != 0) {
            str = strLJJIIZI;
        }
        return LIZ(str);
    }

    public static String LJIILIIL() {
        String strLJJIJIIJI;
        String str = "aweme://lynxview?channel=live_local_life_shelf_components&bundle=topbar%2Ftemplate.js&dynamic=1";
        if (DebugLynxTool.LIZIZ()) {
            return LIZ(DebugLynxTool.LIZ("aweme://lynxview?channel=live_local_life_shelf_components&bundle=topbar%2Ftemplate.js&dynamic=1"));
        }
        C2343681Ghv c2343681GhvLJFF = LJFF();
        if (c2343681GhvLJFF != null && (strLJJIJIIJI = c2343681GhvLJFF.LJJIJIIJI()) != null) {
            str = strLJJIJIIJI;
        }
        return LIZ(str);
    }

    public static String LIZ(String str) {
        String string = Uri.parse(str).buildUpon().appendQueryParameter("enable_js_runtime", "false").toString();
        Intrinsics.checkNotNullExpressionValue(string, "parse(schema).buildUpon(…              .toString()");
        return string;
    }
}
