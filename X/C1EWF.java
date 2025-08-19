package X;

import android.text.TextUtils;
import com.ss.alog.middleware.ALogService;

/* renamed from: X.1EWF, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EWF {
    public static void LIZ(String str, Throwable th) {
        LIZJ(str, null, th);
    }

    public static void LIZJ(String str, String str2, Throwable th) {
        if (TextUtils.isEmpty(str2)) {
            ALogService.LIZJ(str, th);
        } else {
            ALogService.LIZIZ(str, str2, th);
        }
    }

    public static void LIZIZ(int i, String str, String str2) {
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        if (i == 6) {
                            ALogService.LIZ(str, str2);
                            return;
                        }
                        return;
                    }
                    ALogService.LJI(str, str2);
                    return;
                }
                ALogService.LIZLLL(str, str2);
                return;
            }
            ALogService.dSafely(str, str2);
            return;
        }
        ALogService.LJFF(str, str2);
    }
}
