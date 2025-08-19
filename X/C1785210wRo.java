package X;

import com.facebook.common.internal.Preconditions;
import java.io.PrintWriter;
import java.io.StringWriter;

/* renamed from: X.0wRo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1785210wRo {
    public static String LIZ(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    public static void LIZIZ(Throwable th) throws Throwable {
        Preconditions.checkNotNull(th);
        if (th != null && Error.class.isInstance(th)) {
            throw ((Throwable) Error.class.cast(th));
        }
        if (th != null && RuntimeException.class.isInstance(th)) {
            throw ((Throwable) RuntimeException.class.cast(th));
        }
        throw new RuntimeException(th);
    }
}
