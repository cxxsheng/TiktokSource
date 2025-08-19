package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10eN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19338010eN {
    public static final C19338010eN LIZ = new C19338010eN();
    public static final int LIZIZ = C19381210lL.LIZ();
    public static final int LIZJ;
    public static final Set<String> LIZLLL;

    static {
        int intValue;
        if (C19381210lL.LIZJ()) {
            intValue = 3;
        } else {
            intValue = ABManager.getInstance().getIntValue(true, "feed_rec_card_max_impression_times_one_day", 31744, 1);
        }
        LIZJ = intValue;
        LIZLLL = new LinkedHashSet();
    }

    public static Keva LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("insert_rec_user_card_into_rec_feed_");
        sb.append(AccountProxyService.userService().getCurUserId());
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }

    public static void LJ() {
        String str = new SimpleDateFormat("yyyy-MM-dd").format(Calendar.getInstance().getTime());
        if (!Intrinsics.areEqual(str, LIZ().getString("key_today_calendar", ""))) {
            LIZ().storeString("key_today_calendar", str);
            LIZ().storeInt("key_today_show_times", 0);
        }
    }

    public static boolean LIZIZ() {
        LJ();
        long j = LIZ().getLong("timestamp_of_next_insert", 0L) * 1000;
        if (System.currentTimeMillis() < j) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IMGreetCard feed InsertRecUserCardIntoRecFeedKeva.isItTimeToInsert: 未到插入时间=");
            sb.append(C192315105m.LIZ(j));
            sb.append(", return");
            C192315105m.LIZLLL(StringBuilderCache.release(sb));
            return false;
        }
        int i = LIZ().getInt("key_today_show_times", 0);
        int i2 = LIZJ;
        if (i >= i2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("IMGreetCard feed InsertRecUserCardIntoRecFeedKeva.isItTimeToInsert: 今日已展示次数=");
            sb2.append(i);
            sb2.append(" >= ");
            sb2.append(i2);
            sb2.append(", return false");
            C192315105m.LIZLLL(StringBuilderCache.release(sb2));
            return false;
        }
        return true;
    }

    public static void LIZLLL(C19338010eN c19338010eN) {
        int i = LIZIZ;
        c19338010eN.getClass();
        C1141670fhq c1141670fhq = C1141670fhq.LIZ;
        long jLIZ = C1141670fhq.LIZ.LIZ(i, false);
        if (LIZ().getLong("timestamp_of_next_insert", 0L) <= jLIZ) {
            LIZ().storeLong("timestamp_of_next_insert", jLIZ);
        }
    }

    public final void LIZJ(String str) {
        if (str != null) {
            Set<String> set = LIZLLL;
            if (!set.contains(str)) {
                set.add(str);
                int i = LIZ().getInt("key_today_show_times", 0) + 1;
                LIZ().storeInt("key_today_show_times", i);
                if (i >= LIZJ) {
                    LIZLLL(this);
                }
                C19337910eM.LIZ.LIZIZ(str);
            }
        }
    }
}
