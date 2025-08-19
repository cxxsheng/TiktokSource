package X;

import android.app.Application;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iQv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1246500iQv {
    public static String LIZ = "";

    public static String LIZ() {
        String strMyProcessName;
        String processName;
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        if (!TextUtils.isEmpty(LIZ)) {
            return LIZ;
        }
        int i = Build.VERSION.SDK_INT;
        String str = null;
        if (i >= 33) {
            strMyProcessName = Process.myProcessName();
        } else {
            strMyProcessName = null;
        }
        LIZ = strMyProcessName;
        if (!TextUtils.isEmpty(strMyProcessName)) {
            return LIZ;
        }
        if (i >= 28) {
            try {
                processName = Application.getProcessName();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.timonbase.ut.ProcessUtil", "gcuprnabapp2", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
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
            CatcherTrace.reportThrowable(th2, "c.b.timonbase.ut.ProcessUtil", "gcuprnabacth", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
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

    /* JADX WARN: Removed duplicated region for block: B:19:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LIZIZ() {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1246500iQv.LIZIZ():kotlin.Pair");
    }

    public static boolean LIZJ(Application application) {
        return Intrinsics.areEqual(application.getPackageName(), LIZ());
    }
}
