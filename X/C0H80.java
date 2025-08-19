package X;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.UnknownHostException;

/* renamed from: X.0H80, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H80 {
    public static String LIZ(Throwable th) {
        if (th == null) {
            return "";
        }
        Throwable cause = th;
        while (!(cause instanceof UnknownHostException)) {
            cause = cause.getCause();
            if (cause == null) {
                StringWriter stringWriter = new StringWriter();
                PrintWriter printWriter = new PrintWriter(stringWriter);
                th.printStackTrace(printWriter);
                printWriter.flush();
                return stringWriter.toString();
            }
        }
        return "";
    }
}
