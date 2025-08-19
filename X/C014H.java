package X;

import com.bytedance.ies.abmock.ABManager;
import java.util.Map;

/* renamed from: X.014H, reason: invalid class name */
/* loaded from: classes.dex */
public final class C014H {
    public static final /* synthetic */ int LIZ = 0;

    public static int LJFF() {
        return ABManager.getInstance().getIntValue(true, "ec_search_prefetch_tab_data", 31744, 0);
    }

    public static boolean LIZIZ() {
        if (ABManager.getInstance().getIntValue(true, "ecom_search_saas_recreate", 31744, 0) != 0) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        if (ABManager.getInstance().getIntValue(true, "ec_search_job_post", 31744, 0) == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL() {
        if (ABManager.getInstance().getIntValue(true, "ec_search_refresh_keep_list", 31744, 0) == 1) {
            return true;
        }
        return false;
    }

    public static boolean LJ() {
        if (ABManager.getInstance().getIntValue(true, "ec_search_use_mini_pack", 31744, 0) == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZ(String str) {
        Map map;
        if ((str != null && (map = (Map) ABManager.getInstance().getValueSafely(true, "ec_search_chunk_block_list", 31744, Map.class, C014G.LIZ)) != null && map.containsKey(str)) || ABManager.getInstance().getIntValue(true, "ecom_search_chunk_enable", 31744, 0) == 0) {
            return false;
        }
        return true;
    }
}
