package X;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Binder;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scx.utils.SCXMonitor;

/* renamed from: X.0HF2, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HF2 {
    public static boolean LIZ(Context context) {
        Class cls;
        Object systemService = context.getSystemService("appops");
        try {
            cls = Integer.TYPE;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.scx.eng.sc.per.PermissionUtils", "checkOp", "java/lang/Throwable", ProfileManager.VERSION);
            SCXMonitor.LIZIZ("PermissionUtils.checkOp", th);
        }
        if (((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(AppOpsManager.class.getDeclaredMethod("checkOp", cls, cls, String.class), systemService, new Object[]{24, Integer.valueOf(Binder.getCallingUid()), context.getPackageName()})).intValue() != 0) {
            return false;
        }
        return true;
    }
}
