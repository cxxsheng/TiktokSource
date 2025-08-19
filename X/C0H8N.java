package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0H8N, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H8N {
    public static long LIZIZ(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return Long.parseLong(str);
            }
            return 0L;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ja.exp2.met5.ut.StringUtils", "palon", "java/lang/Exception", ProfileManager.VERSION);
            return 0L;
        }
    }

    public static int LIZ(String str, int i) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return Integer.parseInt(str);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ja.exp2.met5.ut.StringUtils", "paint3", "java/lang/Exception", ProfileManager.VERSION);
        }
        return i;
    }
}
