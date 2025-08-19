package X;

import android.os.Trace;
import com.GlobalProxyLancet;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.0j6r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1272500j6r {
    public static long LIZ;
    public static Method LIZIZ;

    public static boolean LIZ() throws Throwable {
        try {
            if (LIZIZ == null) {
                return Trace.isEnabled();
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        boolean zBooleanValue = false;
        try {
            if (LIZIZ == null) {
                LIZ = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                LIZIZ = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            zBooleanValue = ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZIZ, null, new Object[]{Long.valueOf(LIZ)})).booleanValue();
            return zBooleanValue;
        } catch (Exception e) {
            if (e instanceof InvocationTargetException) {
                Throwable cause = e.getCause();
                if (cause instanceof RuntimeException) {
                    throw cause;
                }
                throw new RuntimeException(cause);
            }
            return zBooleanValue;
        }
    }
}
