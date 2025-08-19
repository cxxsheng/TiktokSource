package X;

import android.text.format.DateUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10ZT, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10ZT {
    public static String LIZ;
    public static final Map<String, String> LIZIZ = new LinkedHashMap();
    public static final Set<String> LIZJ = new LinkedHashSet();
    public static final Keva LIZLLL;
    public static boolean LJ;
    public static boolean LJFF;

    public static void LJFF() {
        if (LJ) {
            LJFF = true;
            LIZLLL.erase("profile_local_familiar_rec_user_card_no_interaction");
        }
    }

    static {
        Keva repo = Keva.getRepo("keva_repo_profile_component");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZLLL = repo;
    }

    public static String LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("profile_local_familiar_rec_user_card_show_count");
        sb.append(AccountProxyService.userService().getCurUserId());
        return StringBuilderCache.release(sb);
    }

    public static boolean LIZIZ() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        Calendar calendar2 = Calendar.getInstance();
        Keva keva = LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("profile_local_familiar_rec_user_card_show_frequency_time");
        sb.append(AccountProxyService.userService().getCurUserId());
        calendar2.setTimeInMillis(keva.getLong(StringBuilderCache.release(sb), 0L));
        calendar2.add(5, SettingsManager.getInstance().getIntValue("auto_show_profile_recommend_card_frequency_day", 1));
        calendar2.set(11, 0);
        calendar2.set(12, 0);
        calendar2.set(13, 0);
        calendar2.set(14, 0);
        if (calendar.getTimeInMillis() < calendar2.getTimeInMillis()) {
            return false;
        }
        return true;
    }

    public static void LJ() {
        int i;
        LJFF = false;
        Keva keva = LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("profile_local_familiar_rec_user_card_show_start_time");
        sb.append(AccountProxyService.userService().getCurUserId());
        if (DateUtils.isToday(keva.getLong(StringBuilderCache.release(sb), 0L))) {
            i = keva.getInt(LIZLLL(), 0) + 1;
        } else {
            i = 1;
        }
        if (i >= SettingsManager.getInstance().getIntValue("auto_show_profile_recommend_card_max_show_count", 1)) {
            keva.erase(LIZLLL());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("profile_local_familiar_rec_user_card_show_frequency_time");
            sb2.append(AccountProxyService.userService().getCurUserId());
            keva.storeLong(StringBuilderCache.release(sb2), System.currentTimeMillis());
            return;
        }
        keva.storeInt(LIZLLL(), i);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("profile_local_familiar_rec_user_card_show_start_time");
        sb3.append(AccountProxyService.userService().getCurUserId());
        keva.storeLong(StringBuilderCache.release(sb3), System.currentTimeMillis());
    }

    public static void LIZJ(String str) {
        if (str != null && str.length() != 0) {
            LIZIZ.remove(str);
        }
    }

    public static void LJI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        if (LJ) {
            if (Intrinsics.areEqual(user.getUid(), LIZ) && !LJFF) {
                Keva keva = LIZLLL;
                keva.storeInt("profile_local_familiar_rec_user_card_no_interaction", keva.getInt("profile_local_familiar_rec_user_card_no_interaction", 0) + 1);
            }
            LJFF = false;
            LIZJ(user.getUid());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(X.C19348710g6 r7, com.ss.android.ugc.aweme.profile.model.User r8, boolean r9) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C10ZT.LIZ(X.10g6, com.ss.android.ugc.aweme.profile.model.User, boolean):boolean");
    }
}
