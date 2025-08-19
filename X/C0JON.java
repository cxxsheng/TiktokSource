package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;

/* renamed from: X.0JON, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JON {
    public static String LIZ(String str) {
        return String.format("param:%s illegal", str);
    }

    public static String LIZIZ(Throwable th) {
        if (th == null) {
            return "null throwable";
        }
        if (BdpLogger.isLocalTest()) {
            BdpLogger.e("ApiCallResultHelper", "generateThrowableExtraInfo", th);
        }
        return String.format("native exception %s stack:%s", th, LIZJ(th, 0));
    }

    public static String LIZJ(Throwable th, int i) {
        StackTraceElement[] stackTrace = th.getStackTrace();
        StringBuilder sb = new StringBuilder();
        int length = i + 5;
        if (length > stackTrace.length) {
            length = stackTrace.length;
        }
        if (i < length) {
            sb.append(stackTrace[i]);
            while (true) {
                i++;
                if (i >= length) {
                    break;
                }
                sb.append(" ");
                sb.append(stackTrace[i]);
            }
        }
        return sb.toString();
    }
}
