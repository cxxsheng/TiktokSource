package X;

import android.content.SharedPreferences;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.0VMS, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VMS {
    public static SharedPreferences LIZ() {
        return KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "aweme-app", 0);
    }

    public static boolean LIZIZ() {
        return LIZ().getBoolean("is_accept_term_privacy_new", false);
    }

    public static void LIZJ() {
        AccountLog.LIZJ("spUtil", "sp save privacy enabled");
        LIZ().edit().putBoolean("is_accept_term_privacy_new", true).apply();
    }

    public static void LIZLLL(long j) {
        LIZ().edit().putLong("last_login_success_time", j).apply();
    }

    public static void LJ(int i) {
        LIZ().edit().putInt("sync_to_toutiao", i).apply();
    }
}
