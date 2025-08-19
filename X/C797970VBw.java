package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.log.AccountLog;

/* renamed from: X.0VBw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C797970VBw {
    public static final Keva LIZ;
    public static final int LIZIZ;
    public static volatile boolean LIZJ;

    static {
        Keva repo = Keva.getRepo("account_app_boot_cnt");
        LIZ = repo;
        LIZIZ = repo.getInt("boot_cnt", 0);
    }

    public static void LIZ() {
        if (!LIZJ) {
            LIZJ = true;
            Keva keva = LIZ;
            int i = LIZIZ;
            keva.storeInt("boot_cnt", Math.min(10000, i + 1));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("boot_cnt: ");
            sb.append(i);
            AccountLog.LIZJ("account_boot_cnt", StringBuilderCache.release(sb));
        }
    }
}
