package X;

import android.os.Bundle;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Calendar;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10oO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19400110oO {
    public static final /* synthetic */ int LIZ = 0;

    public static long LIZJ() {
        long j = Keva.getRepo("keva_repo_profile_component").getLong(C08RA.LIZ("remind_user_complete_profile_last_show_time"), 0L);
        String str = C10TL.LIZIZ;
        return Math.max(j, C10TK.LIZ().LIZ.getLong("profile_guide_last_shown_timestamp", 0L));
    }

    @JvmStatic
    public static final void LJ() {
        String str = C10TL.LIZIZ;
        C10TL c10tlLIZ = C10TK.LIZ();
        c10tlLIZ.LIZ.storeInt("profile_guide_times", c10tlLIZ.LIZ.getInt("profile_guide_times", 0) + 1);
        Keva keva = c10tlLIZ.LIZ;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        keva.storeLong("profile_guide_last_shown_timestamp", calendar.getTimeInMillis());
    }

    @JvmStatic
    public static final boolean LIZ() {
        User curUser;
        String str = C10TL.LIZIZ;
        if (C10TK.LIZ().LIZ.getInt("profile_guide_times", 0) >= 7) {
            return false;
        }
        C10TK.LIZ().getClass();
        long jLIZJ = LIZJ() + TimeUnit.DAYS.toMillis(7L);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        if (calendar.getTimeInMillis() < jLIZJ || (curUser = AccountProxyService.userService().getCurUser()) == null) {
            return false;
        }
        if (!curUser.nicknameUpdateReminder() && !curUser.avatarUpdateReminder()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZIZ(Bundle bundle) {
        boolean z;
        String string;
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser == null) {
            return false;
        }
        String str = C10TL.LIZIZ;
        if (C10TK.LIZ().LIZ.getInt("profile_guide_fill_unique_id_times_v2", 0) >= 1) {
            z = true;
        } else {
            z = false;
        }
        if (!curUser.uniqueIdUpdateReminder() || z) {
            return false;
        }
        if (bundle != null) {
            string = bundle.getString("enter_from");
        } else {
            string = null;
        }
        if (!Intrinsics.areEqual(string, "personal_homepage")) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00cb A[PHI: r1
      0x00cb: PHI (r1v9 java.lang.String) = (r1v7 java.lang.String), (r1v10 java.lang.String) binds: [B:55:0x00c9, B:53:0x00c6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00f2 A[PHI: r1
      0x00f2: PHI (r1v5 java.lang.String) = (r1v3 java.lang.String), (r1v6 java.lang.String) binds: [B:68:0x00f0, B:66:0x00ed] A[DONT_GENERATE, DONT_INLINE]] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZLLL(androidx.fragment.app.FragmentManager r8, android.os.Bundle r9) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19400110oO.LIZLLL(androidx.fragment.app.FragmentManager, android.os.Bundle):boolean");
    }
}
