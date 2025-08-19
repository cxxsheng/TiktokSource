package X;

import android.app.Application;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02jB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C710202jB {
    public static String LIZ = "";

    public static String LIZ() {
        String processName;
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        if (!TextUtils.isEmpty(LIZ)) {
            return LIZ;
        }
        String str = null;
        LIZ = null;
        if (!TextUtils.isEmpty(null)) {
            return LIZ;
        }
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.ut.pro28", "gcuprnabapp2", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            processName = Application.getProcessName();
        } else {
            processName = null;
        }
        LIZ = processName;
        if (!TextUtils.isEmpty(processName)) {
            return LIZ;
        }
        try {
            objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread").getDeclaredMethod("currentProcessName", new Class[0]), null, new Object[0]);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.squirtle.sec.ut.pro28", "gcuprnabacth", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke != null) {
            str = (String) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
            LIZ = str;
            if (!TextUtils.isEmpty(str)) {
                return LIZ;
            }
            return LIZ;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
    }

    public static boolean LIZIZ(Application application) {
        String packageName;
        if (application != null) {
            packageName = application.getPackageName();
        } else {
            packageName = null;
        }
        return Intrinsics.areEqual(packageName, LIZ());
    }
}
