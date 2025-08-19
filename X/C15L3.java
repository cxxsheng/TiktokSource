package X;

import com.ss.android.ugc.awemepushapi.settings.PushMediaGuideExperiment;
import java.util.HashMap;
import kotlin.random.Random;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.15L3, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15L3 {
    public static final String[] LIZ;
    public static final int LIZIZ;

    public static HashMap LIZIZ() {
        HashMap map = new HashMap();
        map.put("show_reason", "play_background");
        return map;
    }

    static {
        String[] strArr = {"更多精彩热门内容抢先看", "及时收到关注的作者更新", "及时收到点赞评论的提醒"};
        LIZ = strArr;
        LIZIZ = RangesKt___RangesKt.random(RangesKt___RangesKt.until(0, strArr.length), Random.Default);
    }

    public static boolean LIZ() {
        long jLIZLLL;
        int i = C0I1O.LIZ().getInt("media_guide_total_show_count", 0);
        long j = C0I1O.LIZ().getLong("media_guide_last_show_time", 0L);
        if (i < PushMediaGuideExperiment.LIZ().LJFF()) {
            jLIZLLL = PushMediaGuideExperiment.LIZ().LJ();
        } else {
            jLIZLLL = PushMediaGuideExperiment.LIZ().LIZLLL();
        }
        if (System.currentTimeMillis() - j <= jLIZLLL * 1000) {
            return false;
        }
        return true;
    }
}
