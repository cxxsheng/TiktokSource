package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.service.RelationService;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10eL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19337810eL {
    public static final int LIZ = C1682440tm3.LIZ.LIZIZ();
    public static final Set<String> LIZIZ = new LinkedHashSet();

    public static Keva LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("familiar_feed_recommend_user_card_keva_");
        sb.append(AccountProxyService.userService().getCurUserId());
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }

    public static void LIZJ() {
        C1141670fhq c1141670fhq = C1141670fhq.LIZ;
        long jLIZ = C1141670fhq.LIZ.LIZ(0, false);
        if (LIZ().getLong("timestamp_of_next_insert", 0L) <= jLIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("朋友页频控：updateNextInsertTime: 更新下次插入推人卡片时间=");
            sb.append(jLIZ);
            C192315105m.LIZLLL(StringBuilderCache.release(sb));
            LIZ().storeLong("timestamp_of_next_insert", jLIZ);
        }
    }

    public static void LIZLLL() {
        String str = new SimpleDateFormat("yyyy-MM-dd").format(Calendar.getInstance().getTime());
        String string = LIZ().getString("key_today_calendar", "");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("朋友页频控：updateTodayCalendar: strNowData=");
        sb.append(str);
        sb.append(", strOldData=");
        sb.append(string);
        C192315105m.LIZLLL(StringBuilderCache.release(sb));
        if (!Intrinsics.areEqual(str, string)) {
            LIZ().storeString("key_today_calendar", str);
            LIZ().storeInt("show_counts_one_day", LIZ);
        }
    }

    public static boolean LIZIZ() {
        LIZLLL();
        long j = LIZ().getLong("timestamp_of_next_insert", 0L) * 1000;
        if (System.currentTimeMillis() < j) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IMGreetCard 朋友页频控：isItTimeToInsert: 还未到下次展示时间=");
            sb.append(C192315105m.LIZ(j));
            C192315105m.LIZLLL(StringBuilderCache.release(sb));
            return false;
        }
        int i = LIZ().getInt("show_counts_one_day", LIZ);
        RelationService relationService = RelationService.INSTANCE;
        int iLIZ = relationService.getFeedRecUserCardCommonKeva().LIZ();
        int iLIZ2 = FamiliarTabService.INSTANCE.getFamiliarFeedNonVideoContentControlManager().LIZ(relationService.getRecUserBigCardTypeKey("homepage_familiar"));
        Set<String> set = LIZIZ;
        int size = iLIZ2 - set.size();
        if (i - size <= 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("IMGreetCard 朋友页频控：isItTimeToInsert：朋友页今日还剩展示次数=");
            sb2.append(i);
            sb2.append(",已插入个数=");
            sb2.append(iLIZ2);
            sb2.append(", 已展示个数=");
            sb2.append(set.size());
            C192315105m.LIZLLL(StringBuilderCache.release(sb2));
            return false;
        }
        if (iLIZ - size <= 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("IMGreetCard 朋友页频控：isItTimeToInsert：朋友页&tuijian页共用今日还剩展示次数=");
            sb3.append(iLIZ);
            sb3.append(",已插入个数=");
            sb3.append(iLIZ2);
            sb3.append(", 已展示个数=");
            sb3.append(set.size());
            C192315105m.LIZLLL(StringBuilderCache.release(sb3));
            return false;
        }
        return true;
    }
}
