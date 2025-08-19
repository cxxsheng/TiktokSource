package X;

import android.text.TextUtils;
import com.ss.alog.middleware.ALogService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EWE, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EWE {
    public static void LIZ(String str, Throwable th) {
        LIZLLL(str, null, th);
    }

    public static void LIZIZ(int i, String tag, String info) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(info, "info");
        LIZJ(i, tag, info);
    }

    public static void LIZLLL(String str, String str2, Throwable th) {
        if (TextUtils.isEmpty(str2)) {
            ALogService.LIZJ(str, th);
        } else {
            ALogService.LIZIZ(str, str2, th);
        }
    }

    public static void LIZJ(int i, String str, String str2) {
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
