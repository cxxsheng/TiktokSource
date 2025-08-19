package X;

import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* renamed from: X.02AB, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02AB {
    public static String LIZ(int i) {
        StackTraceElement[] stackTrace = ThreadMethodProxy.currentThread().getStackTrace();
        StringBuilder sb = new StringBuilder();
        if (stackTrace != null) {
            for (int i2 = 2; i2 < Math.min(i, stackTrace.length); i2++) {
                sb.append(stackTrace[i2].toString());
                sb.append("\n");
            }
            return sb.toString();
        }
        return null;
    }
}
