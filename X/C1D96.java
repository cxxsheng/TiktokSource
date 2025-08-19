package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMFeedShareGuideBarExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.Calendar;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D96, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D96 {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(long j) {
        Date date = new Date(j);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return calendar.get(5);
    }

    public static void LIZJ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        c1754050vdYLJ.LIZ.storeInt("key_feed_share_guide_bar_show_count", C1754050vdY.LJ().LJIILIIL() + 1);
        IMModuleTag iMModuleTag = IMModuleTag.QUICK_SHARE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedGuideShareFrequencyHelper: increase show count");
        sb.append(C1754050vdY.LJ().LJIILIIL());
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("底部弹窗显示第");
        sb2.append(C1754050vdY.LJ().LJIILIIL());
        sb2.append((char) 27425);
        String text = StringBuilderCache.release(sb2);
        videoItemParams.getClass();
        Intrinsics.checkNotNullParameter(text, "text");
    }

    public static boolean LIZIZ(Aweme aweme, long j, long j2) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (j2 > 0 && NetworkUtils.getServerTime() - j < j2) {
            return false;
        }
        int iLJIILIIL = C1754050vdY.LJ().LJIILIIL();
        IMModuleTag iMModuleTag = IMModuleTag.QUICK_SHARE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedGuideShareFrequencyHelper: isCanShowInFrequencyControl currentShowCount ");
        sb.append(iLJIILIIL);
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        if (iLJIILIIL >= IMFeedShareGuideBarExperiment.LIZIZ().LJII()) {
            double d = 60;
            long jLIZLLL = (long) (IMFeedShareGuideBarExperiment.LIZIZ().LIZLLL() * d * d);
            if (jLIZLLL > 0) {
                long serverTime = NetworkUtils.getServerTime() - C1754050vdY.LJ().LIZ.getLong("key_feed_share_guide_bar_last_show_time", 0L);
                if (serverTime < jLIZLLL) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("老的时间间隔不满足，还剩");
                    long j3 = jLIZLLL - serverTime;
                    sb2.append((j3 / 60.0f) / 60.0f);
                    sb2.append('h');
                    String text = StringBuilderCache.release(sb2);
                    Intrinsics.checkNotNullParameter(text, "text");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("FeedGuideShareFrequencyHelper: shouldShowInternal exitHours 退场,left=");
                    sb3.append(j3);
                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb3));
                    return false;
                }
            }
        }
        return true;
    }
}
