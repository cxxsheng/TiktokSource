package X;

import com.bytedance.keva.Keva;

/* renamed from: X.03Au, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C842503Au {
    public static final int LIZ;

    static {
        Keva repo = Keva.getRepo("userDialogRepo");
        int i = repo.getInt("user_dialog_cold_launch_times_today", 0);
        long j = repo.getLong("user_dialog_last_cold_launch_days", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis() / 86400000;
        if (jCurrentTimeMillis == j) {
            int i2 = i + 1;
            LIZ = i2;
            repo.storeInt("user_dialog_cold_launch_times_today", i2);
        } else {
            LIZ = 1;
            repo.storeInt("user_dialog_cold_launch_times_today", 1);
            repo.storeLong("user_dialog_last_cold_launch_days", jCurrentTimeMillis);
        }
    }
}
