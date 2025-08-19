package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0lwW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1381410lwW {
    public static final Keva LIZ = Keva.getRepo("Face2FaceEnterDao");
    public static final String LIZIZ = "is_first_for_f2f_setting";
    public static final String LIZJ = "save_dialog_show_times";
    public static final String LIZLLL = "save_dialog_show_date";
    public static final String LJ = "nearby_user_empty_times";

    public static String LIZJ() {
        String curUserId;
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService == null || (curUserId = iAccountUserServiceUserService.getCurUserId()) == null) {
            return "";
        }
        return curUserId;
    }

    public static void LIZ() {
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZJ());
        sb.append(LJ);
        keva.storeInt(StringBuilderCache.release(sb), 0);
    }

    public static boolean LIZIZ() {
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZJ());
        sb.append(LIZIZ);
        return keva.getBoolean(StringBuilderCache.release(sb), true);
    }

    public static boolean LJ() {
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZJ());
        String str = LJ;
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(LIZJ());
        sb2.append(str);
        keva.storeInt(strRelease, keva.getInt(StringBuilderCache.release(sb2), 0) + 1);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(LIZJ());
        sb3.append(str);
        if (keva.getInt(StringBuilderCache.release(sb3), 0) != SettingsManager.getInstance().getIntValue("f2f_empty_count", 3)) {
            return false;
        }
        return true;
    }

    public static boolean LJFF() {
        if (!SimpleLocationHelper.Companion.isLocationEnabled()) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZJ());
        String str = LIZLLL;
        sb.append(str);
        long days = timeUnit.toDays(jCurrentTimeMillis - keva.getLong(StringBuilderCache.release(sb), 0L));
        C1465205hf c1465205hf = C1465205hf.LIZLLL;
        Integer numLIZIZ = c1465205hf.LIZIZ(LIZJ());
        boolean zLIZ = c1465205hf.LIZ(LIZJ());
        if (numLIZIZ == null || numLIZIZ.intValue() != 0 || zLIZ || days < C356601Jx.LIZ().LIZLLL()) {
            return false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(LIZJ());
        String str2 = LIZJ;
        sb2.append(str2);
        if (keva.getInt(StringBuilderCache.release(sb2), 0) >= C356601Jx.LIZ().LJ()) {
            return false;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(LIZJ());
        sb3.append(str2);
        int i = keva.getInt(StringBuilderCache.release(sb3), 0) + 1;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(LIZJ());
        sb4.append(str2);
        keva.storeInt(StringBuilderCache.release(sb4), i);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(LIZJ());
        sb5.append(str);
        keva.storeLong(StringBuilderCache.release(sb5), jCurrentTimeMillis);
        return true;
    }

    public static void LIZLLL(boolean z) {
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZJ());
        sb.append(LIZIZ);
        keva.storeBoolean(StringBuilderCache.release(sb), z);
    }
}
