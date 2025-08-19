package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.im.IMProxy;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tm0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1682410tm0 {
    public static final int LIZ;
    public static final int LIZIZ;
    public static final Set<String> LIZJ;
    public static final Keva LIZLLL;

    public static int LIZ() {
        int iMax = Math.max(LIZ - LIZIZ(), 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FamiliarFeedNonVideoContentControlKeva.getTodayLeftShowTimes: leftTimes=");
        sb.append(iMax);
        C1023800cdj.LIZ(StringBuilderCache.release(sb));
        return iMax;
    }

    public static int LIZIZ() {
        String str = new SimpleDateFormat("yyyy-MM-dd").format(Calendar.getInstance().getTime());
        Keva keva = LIZLLL;
        if (!Intrinsics.areEqual(str, keva.getString("today_calendar", ""))) {
            return 0;
        }
        return keva.getInt("today_show_times", 0);
    }

    static {
        int iLJFF;
        int iLIZLLL;
        if (IMProxy.get().getExperimentService().LIZ()) {
            iLJFF = IMProxy.get().getMiscService().LJIILJJIL();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" IMGreetCard 非视频内容在 feed 流中（包括未读和历史内容）一天最多出现 ");
            sb.append(iLJFF);
            sb.append(" 条非视频内容");
            C1023800cdj.LIZ(StringBuilderCache.release(sb));
        } else {
            iLJFF = C1682440tm3.LIZ.LJFF();
        }
        LIZ = iLJFF;
        if (IMProxy.get().getExperimentService().LIZ()) {
            iLIZLLL = IMProxy.get().getMiscService().LJFF();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" IMGreetCard 一次进入朋友页浏览中最多出现 ");
            sb2.append(iLIZLLL);
            sb2.append(" 条非视频内容");
            C1023800cdj.LIZ(StringBuilderCache.release(sb2));
        } else {
            iLIZLLL = C1682440tm3.LIZ.LIZLLL();
        }
        LIZIZ = iLIZLLL;
        LIZJ = new LinkedHashSet();
        String curUserId = AccountProxyService.userService().getCurUserId();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("familiar_feed_none_video_content_control_");
        sb3.append(curUserId);
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb3));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZLLL = repo;
    }
}
