package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.notification.ab.GeneralNoticeMigrationSetting;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dqt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1070400dqt {
    public static final int LIZ;
    public static final int LIZIZ;
    public static final Keva LIZJ;

    static {
        int iIntValue;
        int iIntValue2;
        Lazy lazy = GeneralNoticeMigrationSetting.LIZIZ;
        Integer numLIZ = ((C1070410dqu) lazy.getValue()).LIZ();
        if (numLIZ != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 3;
        }
        LIZ = iIntValue;
        Integer numLIZIZ = ((C1070410dqu) lazy.getValue()).LIZIZ();
        if (numLIZIZ != null) {
            iIntValue2 = numLIZIZ.intValue();
        } else {
            iIntValue2 = 86400;
        }
        LIZIZ = iIntValue2 * 1000;
        LIZJ = Keva.getRepo("general_notice_migration");
    }

    public static int LIZJ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Keva keva = LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C1857550yKU.LIZIZ());
        sb2.append("_close_count_");
        sb.append(StringBuilderCache.release(sb2));
        sb.append(id);
        return keva.getInt(StringBuilderCache.release(sb), 0);
    }

    public static boolean LIZ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Keva keva = LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C1857550yKU.LIZIZ());
        sb2.append("_last_close_time_");
        sb.append(StringBuilderCache.release(sb2));
        sb.append(id);
        if (System.currentTimeMillis() - keva.getLong(StringBuilderCache.release(sb), 0L) > LIZIZ && LIZJ(id) < LIZ) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        int iLIZJ = LIZJ(id);
        if (iLIZJ >= LIZ) {
            return;
        }
        Keva keva = LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C1857550yKU.LIZIZ());
        sb2.append("_close_count_");
        sb.append(StringBuilderCache.release(sb2));
        sb.append(id);
        keva.storeInt(StringBuilderCache.release(sb), iLIZJ + 1);
        StringBuilder sb3 = StringBuilderCache.get();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(C1857550yKU.LIZIZ());
        sb4.append("_last_close_time_");
        sb3.append(StringBuilderCache.release(sb4));
        sb3.append(id);
        keva.storeLong(StringBuilderCache.release(sb3), System.currentTimeMillis());
    }
}
