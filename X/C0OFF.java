package X;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OFF, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OFF {
    public static String LIZ = "";
    public static long LIZIZ = -1;
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;
    public static boolean LJFF;

    public static void LIZJ() {
        InterfaceC338530D8u interfaceC338530D8u = C0E5M.LIZ.get(LIZ);
        if (interfaceC338530D8u != null) {
            interfaceC338530D8u.LIZ("render_end");
        }
    }

    public static void LJFF(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        InterfaceC338530D8u interfaceC338530D8u = C0E5M.LIZ.get(LIZ);
        if (interfaceC338530D8u != null) {
            interfaceC338530D8u.LIZIZ(status, "video_preload_status");
        }
    }

    public static void LJ(boolean z) {
        InterfaceC338530D8u interfaceC338530D8u;
        String str;
        LJ = true;
        C0E5M c0e5m = C0E5M.LIZ;
        InterfaceC338530D8u interfaceC338530D8u2 = c0e5m.get(LIZ);
        if (interfaceC338530D8u2 != null) {
            if (z) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            interfaceC338530D8u2.LIZIZ(str, "is_complete_load");
        }
        if (LIZIZ > 0 && (interfaceC338530D8u = c0e5m.get(LIZ)) != null) {
            interfaceC338530D8u.LIZIZ(Long.valueOf(SystemClock.elapsedRealtime() - LIZIZ), "stay_duration");
        }
        InterfaceC338530D8u interfaceC338530D8u3 = c0e5m.get(LIZ);
        if (interfaceC338530D8u3 != null) {
            interfaceC338530D8u3.report();
        }
        LIZ = "";
        LIZIZ = -1L;
    }

    public static void LIZ(Object value, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC338530D8u interfaceC338530D8u = C0E5M.LIZ.get(LIZ);
        if (interfaceC338530D8u != null) {
            interfaceC338530D8u.LIZIZ(value, key);
        }
    }

    public static void LIZLLL(String str, String str2) {
        InterfaceC338530D8u interfaceC338530D8u;
        C0E5M c0e5m = C0E5M.LIZ;
        InterfaceC338530D8u interfaceC338530D8u2 = c0e5m.get(LIZ);
        if (interfaceC338530D8u2 != null) {
            interfaceC338530D8u2.LIZ("request_end");
        }
        InterfaceC338530D8u interfaceC338530D8u3 = c0e5m.get(LIZ);
        if (interfaceC338530D8u3 != null) {
            if (str == null) {
                str = "";
            }
            interfaceC338530D8u3.LIZIZ(str, "video_url");
        }
        InterfaceC338530D8u interfaceC338530D8u4 = c0e5m.get(LIZ);
        if (interfaceC338530D8u4 != null) {
            if (str2 == null) {
                str2 = "";
            }
            interfaceC338530D8u4.LIZIZ(str2, "video_id");
        }
        if (LIZIZ > 0 && (interfaceC338530D8u = c0e5m.get(LIZ)) != null) {
            interfaceC338530D8u.LIZIZ(Long.valueOf(SystemClock.elapsedRealtime() - LIZIZ), "init_to_request_duration");
        }
    }

    public static void LIZIZ(Integer num, String failedType, String str) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(failedType, "failedType");
        LJFF("2");
        C0E5M c0e5m = C0E5M.LIZ;
        InterfaceC338530D8u interfaceC338530D8u = c0e5m.get(LIZ);
        if (interfaceC338530D8u != null) {
            interfaceC338530D8u.LIZIZ(failedType, "video_preload_failed_type");
        }
        InterfaceC338530D8u interfaceC338530D8u2 = c0e5m.get(LIZ);
        if (interfaceC338530D8u2 != null) {
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            interfaceC338530D8u2.LIZIZ(Integer.valueOf(iIntValue), "video_preload_error_code");
        }
        InterfaceC338530D8u interfaceC338530D8u3 = c0e5m.get(LIZ);
        if (interfaceC338530D8u3 != null) {
            if (str == null) {
                str = "";
            }
            interfaceC338530D8u3.LIZIZ(str, "video_preload_error_msg");
        }
    }
}
