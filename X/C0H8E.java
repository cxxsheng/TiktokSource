package X;

import java.io.PrintWriter;
import java.io.StringWriter;

/* renamed from: X.0H8E, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H8E {
    public static String LIZ(Throwable th) {
        if (th == null) {
            return "";
        }
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }
}
