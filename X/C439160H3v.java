package X;

import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;

/* renamed from: X.0H3v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C439160H3v {
    public static final Method LIZ;

    static {
        Method declaredMethod;
        try {
            declaredMethod = Log.class.getDeclaredMethod("e", String.class, String.class);
            declaredMethod.setAccessible(true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.sur15", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            declaredMethod = null;
        }
        LIZ = declaredMethod;
    }

    public static void LIZ(String str) {
        Method method = LIZ;
        if (method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{"SurfaceViewHacker", str});
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.sur15", "e", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
