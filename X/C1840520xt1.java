package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xt1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1840520xt1 {
    public static long LIZ;
    public static long LIZIZ;
    public static long LIZJ;
    public static final HashMap<String, String> LIZLLL = new HashMap<>();

    public static void LIZIZ() {
        if (LIZ > 0) {
            LIZLLL.put("first_frame_duration", String.valueOf(System.currentTimeMillis() - LIZ));
        }
        C1726030uuM c1726030uuM = C1726030uuM.LIZIZ;
        HashMap<String, String> param = LIZLLL;
        c1726030uuM.getClass();
        Intrinsics.checkNotNullParameter(param, "param");
        C1866710yZG.LJFF("im_group_monitor_create_group_panel_show", param);
        LIZ = 0L;
        LIZJ = 0L;
    }

    public static void LIZ(int i, Boolean bool, boolean z) {
        String str;
        if (LIZIZ <= 0 || LIZJ > 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LIZJ = jCurrentTimeMillis;
        HashMap<String, String> map = LIZLLL;
        map.put("data_load_time", String.valueOf(jCurrentTimeMillis - LIZIZ));
        map.put("data_count", String.valueOf(i));
        if (bool != null) {
            if (bool.booleanValue()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            map.put("data_from_fast_show", str);
        } else {
            map.put("data_from_fast_show", GeckoXAdapter.INVALID_BUCKET_ID);
        }
        if (z) {
            map.put("data_from_page", ProfileManager.VERSION);
        }
        LIZIZ = 0L;
    }
}
