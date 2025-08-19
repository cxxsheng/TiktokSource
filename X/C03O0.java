package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.DateUtils;

/* renamed from: X.03O0, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03O0 {
    public static final Keva LIZ;
    public static final int LIZIZ;
    public static int LIZJ;
    public static int LIZLLL;
    public static int LJ;
    public static long LJFF;

    static {
        Keva repo = Keva.getRepo("search_feed_long_bar");
        LIZ = repo;
        LIZIZ = repo.getInt("enable_v2", 0);
        LIZJ = repo.getInt("max_show_cnt", 1);
        LIZLLL = repo.getInt("switch_aweme_cnt", 10);
        LJ = repo.getInt("show_times_today", 0);
        LJFF = repo.getLong("show_timestamp", 0L);
    }

    public static boolean LIZ() {
        if (!DateUtils.isSameDay(LJFF)) {
            LJFF = System.currentTimeMillis();
            LJ = 0;
            Keva keva = LIZ;
            keva.storeInt("show_times_today", 0);
            keva.storeLong("show_timestamp", LJFF);
        }
        if (LJ >= LIZJ) {
            return false;
        }
        return true;
    }

    public static void LIZIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("has hit: ");
        sb.append(i);
        CrashlyticsWrapper.log(4, "SearchLongBarComponent", StringBuilderCache.release(sb));
        LIZ.storeInt("enable_v2", i);
    }
}
