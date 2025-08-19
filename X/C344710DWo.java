package X;

import com.bytedance.android.ec.sdk.helper.ECSPService;

/* renamed from: X.0DWo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C344710DWo {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis() + 2592000000L;
        if (i == 0) {
            ECSPService.INSTANCE.setLong("key_comment_list_expired_time", jCurrentTimeMillis);
        } else {
            ECSPService.INSTANCE.setLong("key_consumer_show_expired_time", jCurrentTimeMillis);
        }
    }

    public static boolean LIZ(int i) {
        if (i != 0) {
            if (i == 1) {
                if (System.currentTimeMillis() > ECSPService.INSTANCE.getLong("key_consumer_show_expired_time", 0L)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        if (System.currentTimeMillis() > ECSPService.INSTANCE.getLong("key_comment_list_expired_time", 0L)) {
            return true;
        }
        return false;
    }
}
