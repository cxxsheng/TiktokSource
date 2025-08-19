package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;

/* renamed from: X.0HQY, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HQY {
    static {
        new Object() { // from class: X.0HQZ
        };
    }

    public static boolean LJ() {
        String channel;
        C0I4Y c0i4y = C0I50.LIZ().LJIIIIZZ;
        if (c0i4y != null) {
            channel = c0i4y.getChannel();
        } else {
            channel = "";
        }
        return "local_test".equals(channel);
    }

    public static void LIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[kite] ");
        sb.append(str);
        sb.append(str2);
        ALog.d("[kite] ", StringBuilderCache.release(sb));
    }

    public static void LIZIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[kite] ");
        sb.append(str);
        sb.append(str2);
        ALog.e("[kite] ", StringBuilderCache.release(sb), null);
    }

    public static void LIZJ(String str, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[kite] ");
        sb.append(str);
        ALog.e("[kite] ", StringBuilderCache.release(sb), th);
    }

    public static void LIZLLL(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[kite] ");
        sb.append(str);
        sb.append(str2);
        ALog.i("[kite] ", StringBuilderCache.release(sb));
    }

    public static void LJFF(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[kite] ");
        sb.append(str);
        sb.append(str2);
        ALog.w("[kite] ", StringBuilderCache.release(sb));
    }
}
