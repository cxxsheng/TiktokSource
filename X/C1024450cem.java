package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.main.landing.boot.BootLandingServiceImpl;
import com.ss.android.ugc.aweme.main.landing.boot.IBootLandingService;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0cem, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1024450cem {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static int LIZJ = -1;
    public static int LIZLLL = -1;
    public static int LJ = -1;
    public static int LJFF = -1;
    public static final List<String> LJI = new ArrayList();
    public static int LJII = -1;
    public static String LJIIIIZZ = "";

    public static void LIZ(int i) {
        if (LIZ) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("filterAwemeCount = ");
        sb.append(LJ);
        sb.append(", count = ");
        sb.append(i);
        C700290RSe.LIZ(StringBuilderCache.release(sb), "increaseFilterAwemeCount");
        if (LJ == -1) {
            LJ = 0;
        }
        LJ += i;
    }

    public static void LIZIZ(int i) {
        if (LIZ) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("originAwemeCount = ");
        sb.append(LIZJ);
        sb.append(", count = ");
        sb.append(i);
        C700290RSe.LIZ(StringBuilderCache.release(sb), "increaseOriginAwemeCount");
        if (LIZJ == -1) {
            LIZJ = 0;
        }
        LIZJ += i;
    }

    public static void LIZJ(int i) {
        if (LIZ) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("originNewAwemeCount = ");
        sb.append(LIZLLL);
        sb.append(", count = ");
        sb.append(i);
        C700290RSe.LIZ(StringBuilderCache.release(sb), "increaseOriginNewAwemeCount");
        if (LIZLLL == -1) {
            LIZLLL = 0;
        }
        LIZLLL += i;
    }

    public static void LIZLLL(int i, int i2) {
        String str;
        if (LIZ) {
            return;
        }
        BootLandingServiceImpl.LJIIIZ();
        IBootLandingService.LIZ.getClass();
        if (C1024480cep.LIZ()) {
            str = "cold_launch";
        } else if (!C1024470ceo.LIZ) {
            str = "";
        } else {
            str = "cold_launch_error";
        }
        C1024460cen c1024460cen = new C1024460cen();
        c1024460cen.LIZ = str;
        c1024460cen.LIZIZ = "first_refresh";
        c1024460cen.LIZJ = LIZJ;
        c1024460cen.LIZLLL = LIZLLL;
        c1024460cen.LJ = LJ;
        c1024460cen.LJFF = LJFF;
        c1024460cen.LJI = i;
        c1024460cen.LJII = i2;
        c1024460cen.LJIIIIZZ = CollectionsKt___CollectionsKt.joinToString$default(LJI, null, null, null, 0, null, null, 63, null);
        c1024460cen.LJIIIZ = LJII;
        c1024460cen.LJIIJ = LJIIIIZZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", c1024460cen.LIZ);
        eventMapBuilderNewBuilder.appendParam("type", c1024460cen.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("origin_aweme_count", c1024460cen.LIZJ);
        eventMapBuilderNewBuilder.appendParam("origin_new_aweme_count", c1024460cen.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("filter_aweme_count", c1024460cen.LJ);
        eventMapBuilderNewBuilder.appendParam("deduplicate_aweme_count", c1024460cen.LJFF);
        eventMapBuilderNewBuilder.appendParam("aweme_count", c1024460cen.LJI);
        eventMapBuilderNewBuilder.appendParam("new_aweme_count", c1024460cen.LJII);
        eventMapBuilderNewBuilder.appendParam("log_id", c1024460cen.LJIIIIZZ);
        eventMapBuilderNewBuilder.appendParam("dot_number", c1024460cen.LJIIIZ);
        eventMapBuilderNewBuilder.appendParam("dot_log_id", c1024460cen.LJIIJ);
        eventMapBuilderNewBuilder.appendParam("last_dot_number", -1L);
        eventMapBuilderNewBuilder.appendParam("last_dot_log_id", "");
        C1D4M.LIZ.getClass();
        eventMapBuilderNewBuilder.appendParam("yellow_point_pull_type", C1D4M.LIZ());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("friends_feed_load", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.statistics.FamiliarTabLandingMobHelper", "com.ss.android.ugc.aweme.feed.statistics.FamiliarTabLandingMobHelper", "mobFriendsFeedLoad", "(Lcom/ss/android/ugc/aweme/feed/bean/FirstRefreshParam;)V", "0");
        LIZ = true;
        LIZJ = -1;
        LIZLLL = -1;
        LJ = -1;
        LJFF = -1;
    }
}
