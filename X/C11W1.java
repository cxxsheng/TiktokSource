package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11W1, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11W1 {
    public static final C11W1 LIZ = new C11W1();
    public static C11W2 LIZIZ;
    public static C11XK LIZJ;

    public static boolean LIZ() {
        C11XK c11xkLIZ;
        C11XI.LIZ.getClass();
        String str = null;
        if (C11XI.LIZJ.get()) {
            C11XK c11xk = LIZJ;
            if (c11xk != null) {
                str = c11xk.LIZJ;
            }
            return TextUtils.equals(str, "local_test");
        }
        C11W3 c11w3 = C11XO.LJIJJ;
        if (c11w3 != null && (c11xkLIZ = c11w3.LIZ()) != null) {
            str = c11xkLIZ.LIZJ;
        }
        return TextUtils.equals(str, "local_test");
    }

    public static void LJI() {
        C11XK appUserInfo;
        if (LIZIZ == null) {
            LIZIZ = (C11W2) C19565611Zz.LIZIZ(C11W2.class);
        }
        if (LIZJ == null) {
            InterfaceC19555211Vz interfaceC19555211Vz = (InterfaceC19555211Vz) C19565611Zz.LIZIZ(InterfaceC19555211Vz.class);
            if (interfaceC19555211Vz != null) {
                appUserInfo = interfaceC19555211Vz.getAppUserInfo();
            } else {
                appUserInfo = null;
            }
            LIZJ = appUserInfo;
        }
    }

    public final void LIZJ(String msg) {
        String className = C19550011Tz.LJFF;
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(msg, "msg");
        LJI();
        if (LIZIZ != null) {
            LIZIZ(className, "action", null, msg);
            C11W2 c11w2 = LIZIZ;
            if (c11w2 != null) {
                c11w2.d();
            }
        }
    }

    public final void LIZLLL(String functionName, String msg) {
        String className = C19555011Vx.LIZ;
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(functionName, "functionName");
        Intrinsics.checkNotNullParameter(msg, "msg");
        LJI();
        if (LIZIZ != null) {
            LIZIZ(className, functionName, null, msg);
            C11W2 c11w2 = LIZIZ;
            if (c11w2 != null) {
                c11w2.e();
            }
        }
    }

    public static void LJ(String str, String str2, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LJI();
        if (!LIZ()) {
            return;
        }
        String strLIZIZ = LIZIZ(str, str2, null, msg);
        C11W2 c11w2 = LIZIZ;
        if (c11w2 != null) {
            c11w2.onSendLog(strLIZIZ, 3);
        }
    }

    public static void LJFF(String str, String str2, String str3) {
        LJI();
        if (!LIZ()) {
            return;
        }
        String strLIZIZ = LIZIZ(str, str2, null, str3);
        C11W2 c11w2 = LIZIZ;
        if (c11w2 != null) {
            c11w2.onSendLog(strLIZIZ, 6);
        }
    }

    public static String LIZIZ(String str, String str2, String str3, String str4) {
        boolean z;
        String str5;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && str2 != null && str2.length() != 0) {
            str5 = String.format("sdk:%s.%s:", Arrays.copyOf(new Object[]{str, str2}, 2));
            Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
        } else if (str != null && str.length() != 0 && (str2 == null || str2.length() == 0)) {
            str5 = String.format("sdk:%s:", Arrays.copyOf(new Object[]{str}, 1));
            Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
        } else {
            str5 = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str5);
        sb.append(str4);
        return StringBuilderCache.release(sb);
    }
}
