package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import java.util.Arrays;

/* renamed from: X.02Oa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C622102Oa {
    public static void LIZ(Object obj, Method method, Object[] objArr) throws SecurityException {
        try {
            method.setAccessible(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, Arrays.copyOf(objArr, objArr.length));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.pl.sur1.sur17", "inv1met", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
