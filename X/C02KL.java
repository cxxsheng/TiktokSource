package X;

import com.GlobalProxyLancet;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: X.02KL, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02KL {
    public static Method LIZ;

    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.reflect.AccessibleObject, java.lang.reflect.Field] */
    public static <T> T LIZ(Class cls, String str) throws SecurityException {
        try {
            if (LIZ == null) {
                LIZ = Class.class.getDeclaredMethod("getDeclaredField", String.class);
            }
            ?? r0 = (T) ((Field) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZ, cls, new Object[]{str}));
            r0.setAccessible(true);
            return r0;
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }
}
