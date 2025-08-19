package X;

import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Dvr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C359160Dvr {
    public static final String LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_bff_comment_list_expired_time");
        ECUserService eCUserService = ECUserService.INSTANCE;
        sb.append(eCUserService.getCurrentUserId());
        LIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("key_comment_bff_list_expired_time_2");
        sb2.append(eCUserService.getCurrentUserId());
        LIZIZ = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("key_consumer_show_expired_time_v2");
        sb3.append(eCUserService.getCurrentUserId());
        LIZJ = StringBuilderCache.release(sb3);
    }

    public static void LIZIZ(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis() + C359170Dvs.LIZ();
        if (i == 0) {
            ECSPService.INSTANCE.setLong(LIZ, jCurrentTimeMillis);
        } else {
            ECSPService.INSTANCE.setLong(LIZJ, jCurrentTimeMillis);
        }
    }

    public static boolean LIZ(int i) {
        if (i != 0) {
            if (i == 1) {
                if (System.currentTimeMillis() > ECSPService.INSTANCE.getLong(LIZJ, 0L)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        if (System.currentTimeMillis() > ECSPService.INSTANCE.getLong(LIZ, 0L)) {
            return true;
        }
        return false;
    }
}
