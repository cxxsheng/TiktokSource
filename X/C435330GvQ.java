package X;

import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;

/* renamed from: X.0GvQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C435330GvQ {
    public static Boolean LIZ;

    public static Boolean LIZ() {
        Boolean bool = LIZ;
        if (bool != null) {
            return bool;
        }
        boolean z = false;
        try {
            Method declaredMethod = Build.class.getDeclaredMethod("getString", String.class);
            declaredMethod.setAccessible(true);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[]{"ro.vivo.os.version"});
            if ((objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof String) && !StringUtils.isEmpty((String) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke)) {
                if (!"unknown".equals((String) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke)) {
                    z = true;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.co.ut.liv590", "isviv", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        LIZ = Boolean.valueOf(z);
        return Boolean.valueOf(z);
    }
}
