package X;

import com.bytedance.sdk.account.log.internal.LogWrapper;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0VYC, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VYC {
    public static volatile LogWrapper LIZ = new LogWrapper(new C0VYI(), true);
    public static boolean LIZIZ;

    @JvmStatic
    public static final void LIZ(String str, String str2) {
        LIZ.LIZ(3, str, str2, null);
    }

    @JvmStatic
    public static final void LIZIZ(String str, String str2) {
        LIZ.LIZ(6, str, str2, null);
    }

    @JvmStatic
    public static final void LIZLLL(String str, String str2) {
        LIZ.LIZ(4, str, str2, null);
    }

    @JvmStatic
    public static final void LJ(String str, String str2) {
        LIZ.LIZ(5, str, str2, null);
    }

    @JvmStatic
    public static final void LIZJ(String str, String str2, Throwable th) {
        LIZ.LIZ(6, str, str2, th);
    }
}
