package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.mob.SearchResultDualDurationMob;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y3Q, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y3Q {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(C0Y3P reporter) {
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        reporter.LJJJI(0L);
        reporter.LJJIJIIJI(0L);
        reporter.LJIILJJIL(0L);
        reporter.LJ(0L);
        reporter.LJJJJL(0L);
        reporter.LJJIJIIJIL(false);
        reporter.LJJJJZ(false);
    }

    public static void LIZ(C0Y3P reporter) {
        String desc;
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("calculateSlideAndStayTime: desc");
        Aweme aweme = reporter.getAweme();
        if (aweme != null) {
            desc = aweme.getDesc();
        } else {
            desc = null;
        }
        sb.append(desc);
        sb.append(" isScroll");
        sb.append(reporter.LJJJJJ());
        sb.append(" startSlideTime");
        sb.append(reporter.LJJ());
        sb.append(" startStayTime");
        sb.append(reporter.LJJIFFI());
        StringBuilderCache.release(sb);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (reporter.LJJJJJ() && reporter.LJJ() != 0) {
            reporter.LJ(reporter.LJIIL() + (jCurrentTimeMillis - reporter.LJJ()));
        }
        if (!reporter.LJJJJJ() && reporter.LJJIFFI() != 0) {
            reporter.LJJJJL(reporter.LJIILL() + (jCurrentTimeMillis - reporter.LJJIFFI()));
        }
    }

    public static void LIZIZ(C0Y3P reporter, Aweme aweme) {
        String desc;
        Map<String, String> mapLIZLLL;
        String uid;
        String aid;
        User author;
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("postResultDualDurationMob: desc");
        String desc2 = null;
        if (aweme != null) {
            desc = aweme.getDesc();
        } else {
            desc = null;
        }
        sb.append(desc);
        sb.append(" isPost");
        sb.append(reporter.LJIJI());
        sb.append(" isOnScreenAtRatio");
        sb.append(reporter.LJJJJJL());
        sb.append(" startShowTime");
        sb.append(reporter.LJI());
        StringBuilderCache.release(sb);
        long jCurrentTimeMillis = System.currentTimeMillis() - reporter.LJI();
        if (reporter.LJIJI()) {
            LIZJ(reporter);
            return;
        }
        if (!reporter.LJJJJJL()) {
            LIZJ(reporter);
            return;
        }
        String tokenType = reporter.getTokenType();
        SearchResultDualDurationMob searchResultDualDurationMob = new SearchResultDualDurationMob();
        if (aweme != null) {
            mapLIZLLL = C0YR2.LIZLLL(aweme, "search_result_dual_duration", reporter.LJJI());
        } else {
            mapLIZLLL = null;
        }
        searchResultDualDurationMob.appendExtraParams(mapLIZLLL);
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        searchResultDualDurationMob.getClass();
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        searchResultDualDurationMob.LJ("author_id", uid, c8398039t);
        searchResultDualDurationMob.LJ("column_type", "dual", c8398039t);
        searchResultDualDurationMob.LJ("duration", String.valueOf(jCurrentTimeMillis), c8398039t);
        searchResultDualDurationMob.LJ("enter_from", reporter.LJJI(), c8398039t);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        searchResultDualDurationMob.LJ("group_id", aid, c8398039t);
        searchResultDualDurationMob.LJ("slide_duration", String.valueOf(reporter.LJIIL()), c8398039t);
        searchResultDualDurationMob.LJ("stay_duration", String.valueOf(reporter.LJIILL()), c8398039t);
        searchResultDualDurationMob.LJ("rank", String.valueOf(reporter.getBindPosition()), c8398039t);
        searchResultDualDurationMob.LJ("token_type", tokenType, c8398039t);
        if (aweme != null) {
            desc2 = aweme.getDesc();
        }
        searchResultDualDurationMob.LJ("desc", desc2, c8398039t);
        searchResultDualDurationMob.post();
        LIZJ(reporter);
        reporter.LJJJZ(true);
    }
}
