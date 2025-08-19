package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aOA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C937270aOA {
    public static String LJ(String str) {
        if (str != null && str.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("WebcastRedirect_");
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        return "WebcastRedirect";
    }

    @JvmStatic
    public static final void LIZ(String str, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        InterfaceC925620a5N interfaceC925620a5NLIZJ = C936980aNh.LIZJ();
        if (interfaceC925620a5NLIZJ != null) {
            interfaceC925620a5NLIZJ.d(LJ(str), msg);
        }
    }

    @JvmStatic
    public static final void LIZJ(String str, Throwable th) {
        InterfaceC925620a5N interfaceC925620a5NLIZJ = C936980aNh.LIZJ();
        if (interfaceC925620a5NLIZJ != null) {
            String strLJ = LJ(str);
            if (th == null) {
                th = new Exception();
            }
            interfaceC925620a5NLIZJ.e(strLJ, th);
        }
    }

    @JvmStatic
    public static final void LIZLLL(String str, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        InterfaceC925620a5N interfaceC925620a5NLIZJ = C936980aNh.LIZJ();
        if (interfaceC925620a5NLIZJ != null) {
            interfaceC925620a5NLIZJ.i(LJ(str), msg);
        }
    }

    @JvmStatic
    public static final void LIZIZ(String str, String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        InterfaceC925620a5N interfaceC925620a5NLIZJ = C936980aNh.LIZJ();
        if (interfaceC925620a5NLIZJ != null) {
            String strLJ = LJ(str);
            if (th == null) {
                th = new Exception();
            }
            interfaceC925620a5NLIZJ.e(strLJ, msg, th);
        }
    }
}
