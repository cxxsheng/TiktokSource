package X;

import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GvP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C435320GvP {
    public static Boolean LIZ;

    public static boolean LIZ() {
        Boolean bool = LIZ;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z = false;
        try {
            Method declaredMethod = Build.class.getDeclaredMethod("getString", String.class);
            declaredMethod.setAccessible(true);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[]{"ro.vivo.os.version"});
            if ((objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof String) && !TextUtils.isEmpty((CharSequence) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke)) {
                if (!Intrinsics.areEqual("unknown", objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke)) {
                    z = true;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.vs_.ba.uti.rep65", "isviv", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        LIZ = Boolean.valueOf(z);
        return z;
    }
}
