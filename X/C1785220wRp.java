package X;

import java.io.PrintWriter;
import java.io.StringWriter;

/* renamed from: X.0wRp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1785220wRp {
    public static String LIZ(Throwable th) {
        if (th == null) {
            return "";
        }
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }
}
