package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: X.02PU, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02PU {
    public static Method LIZ;

    public static Object LIZ(Class cls) throws SecurityException {
        try {
            if (LIZ == null) {
                LIZ = Class.class.getDeclaredMethod("getDeclaredField", String.class);
            }
            Field field = (Field) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZ, cls, new Object[]{"mUiThreadId"});
            field.setAccessible(true);
            return field;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.nit.ut.ref2", "reflectHideField", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }
}
