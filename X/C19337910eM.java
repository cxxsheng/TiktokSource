package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10eM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19337910eM implements InterfaceC19338610eT {
    public static final C19337910eM LIZ = new C19337910eM();
    public static final Set<String> LIZIZ = new LinkedHashSet();

    @Override // X.InterfaceC19338610eT
    public final int LIZ() {
        return ABManager.getInstance().getIntValue(true, "all_rec_card_max_impression_times_one_day", 31744, 3) - LJ();
    }

    public static Keva LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("feed_insert_recommend_user_card_common_");
        sb.append(AccountProxyService.userService().getCurUserId());
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }

    public static List LIZLLL() {
        if (System.currentTimeMillis() >= LIZJ().getLong("timestamp_of_clear_users", 0L)) {
            LIZJ().storeLong("timestamp_of_clear_users", System.currentTimeMillis() + 86400000);
            LIZJ().storeStringArray("recently_show_users", new String[0]);
        }
        String[] stringArray = LIZJ().getStringArray("recently_show_users", new String[0]);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        return ArraysKt___ArraysKt.toMutableList(stringArray);
    }

    public static int LJ() {
        String str = new SimpleDateFormat("yyyy-MM-dd").format(Calendar.getInstance().getTime());
        String string = LIZJ().getString("today_calendar", "");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tuijian页&朋友页统一频控：updateTodayCalendar: strNowData=");
        sb.append(str);
        sb.append(", strOldData=");
        sb.append(string);
        C192315105m.LIZLLL(StringBuilderCache.release(sb));
        if (!Intrinsics.areEqual(str, string)) {
            LIZJ().storeString("today_calendar", str);
            LIZJ().storeInt("today_show_times", 0);
        }
        return LIZJ().getInt("today_show_times", 0);
    }

    public static void LJI() {
        LIZJ().erase("click_reduce_recommend_times");
        int i = C19337810eL.LIZ;
        long j = C19337810eL.LIZ().getLong("timestamp_of_next_insert", 0L);
        C1141670fhq c1141670fhq = C1141670fhq.LIZ;
        if (j > C1141670fhq.LIZ.LIZ(0, false)) {
            C19337810eL.LIZ().erase("timestamp_of_next_insert");
            C19337810eL.LIZ().erase("show_counts_one_day");
        }
        C19338010eN c19338010eN = C19338010eN.LIZ;
        if (C19338010eN.LIZ().getLong("timestamp_of_next_insert", 0L) > C1141670fhq.LIZ.LIZ(C19338010eN.LIZIZ, false)) {
            C19338010eN.LIZ().erase("timestamp_of_next_insert");
        }
    }

    public static boolean LJFF(String str) {
        if (!C19381210lL.LIZJ() && !ABManager.getInstance().getBooleanValue(true, "big_rec_card_migrate_debug_mode", 31744, false) && !C786302vS.LIZ()) {
            List listLIZLLL = LIZLLL();
            if (str == null || listLIZLLL.contains(str)) {
                return false;
            }
        }
        return true;
    }

    public static void LJII(String str) {
        List listLIZLLL = LIZLLL();
        if (str != null && !listLIZLLL.contains(str)) {
            listLIZLLL.add(str);
            LIZJ().storeStringArray("recently_show_users", (String[]) listLIZLLL.toArray(new String[0]));
        }
    }

    @Override // X.InterfaceC19338610eT
    public final void LIZIZ(String str) {
        if (str != null) {
            Set<String> set = LIZIZ;
            if (!set.contains(str)) {
                int iLJ = LJ() + 1;
                LIZJ().storeInt("today_show_times", iLJ);
                set.add(str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tuijian页&朋友页统一频控：updateTodayShowTimes: 今日可以展示次数=");
                sb.append(ABManager.getInstance().getIntValue(true, "all_rec_card_max_impression_times_one_day", 31744, 3));
                sb.append(", 今日已展示次数=");
                sb.append(iLJ);
                C192315105m.LIZLLL(StringBuilderCache.release(sb));
                if (LIZ() <= 0) {
                    C19337810eL.LIZJ();
                    C19338010eN.LIZLLL(C19338010eN.LIZ);
                }
            }
        }
    }
}
