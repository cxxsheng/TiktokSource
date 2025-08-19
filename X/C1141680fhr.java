package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.bizlogic.discover.newfrienddot.ProfileAddFriendsDotConfigSettings;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0fhr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1141680fhr {
    public static final /* synthetic */ int LIZ = 0;

    public static Keva LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("profile_add_friends_number_notice_");
        sb.append(AccountProxyService.userService().getCurUserId());
        return Keva.getRepo(StringBuilderCache.release(sb));
    }

    public static long LIZ() {
        TimeManager timeManager = TimeManager.INSTANCE;
        timeManager.LIZ(AppContextManager.INSTANCE.getApplicationContext());
        long currentTime = timeManager.getCurrentTime();
        if (currentTime <= 0 || ABManager.getInstance().getBooleanValue(true, "profile_add_friends_dot_freq_debug", 31744, false)) {
            return System.currentTimeMillis();
        }
        return currentTime;
    }

    public static boolean LIZJ() {
        if (LIZIZ().getLong("last_click_timestamp", 0L) > 0 && LIZ() - LIZIZ().getLong("last_click_timestamp", 0L) <= TimeUnit.DAYS.toMillis(ProfileAddFriendsDotConfigSettings.LIZ().LIZ())) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL() {
        boolean z;
        boolean z2 = true;
        if (LIZIZ().getInt("show_number_notice_but_not_click_days", 0) > ProfileAddFriendsDotConfigSettings.LIZ().LIZIZ()) {
            z = true;
        } else {
            z = false;
        }
        if (!z && LIZJ() && !(!ComplianceServiceProvider.businessService().isPersonalRecommendOn())) {
            C1141670fhq c1141670fhq = C1141670fhq.LIZ;
            long j = 1000;
            long jLIZ = c1141670fhq.LIZ(-1, true) * j;
            long jLIZ2 = c1141670fhq.LIZ(0, true) * j;
            long j2 = LIZIZ().getLong("last_show_number_timestamp", 0L);
            if (jLIZ > j2 || j2 > jLIZ2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("record a day that not click. current days: ");
                sb.append(LIZIZ().getInt("show_number_notice_but_not_click_days", 0));
                sb.append(", lastShowTimestamp: ");
                sb.append(LIZ());
                sb.append(", timeManagerTimestamp: ");
                sb.append(TimeManager.INSTANCE.getCurrentTime());
                ALog.i("AddFriendsNumberExp", StringBuilderCache.release(sb));
                LIZIZ().storeInt("show_number_notice_but_not_click_days", LIZIZ().getInt("show_number_notice_but_not_click_days", 0) + 1);
            }
            LIZIZ().storeLong("last_show_number_timestamp", LIZ());
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isNotShowForever: ");
        if (LIZIZ().getInt("show_number_notice_but_not_click_days", 0) <= ProfileAddFriendsDotConfigSettings.LIZ().LIZIZ()) {
            z2 = false;
        }
        sb2.append(z2);
        sb2.append(", isLastClickIntervalOutOfSettingValue: ");
        sb2.append(LIZJ());
        ALog.i("AddFriendsNumberExp", StringBuilderCache.release(sb2));
        return false;
    }
}
