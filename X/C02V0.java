package X;

import android.app.Activity;
import android.os.IBinder;
import android.util.ArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.JavaCalls;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;

/* renamed from: X.02V0, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02V0 {
    public static volatile int LIZ;
    public static ArrayMap<IBinder, Object> LIZIZ;

    public static void LIZIZ() {
        if (LIZ != 0) {
            return;
        }
        LIZ = 1;
        System.currentTimeMillis();
        try {
            Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread").getDeclaredField("sCurrentActivityThread");
            if (declaredField != null) {
                declaredField.setAccessible(true);
                LIZIZ = (ArrayMap) JavaCalls.getField(declaredField.get(null), "mActivities");
                LIZ = 2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.op.SaveInstanceStateUtils", "prepareIfNeed", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (LIZIZ == null) {
            LIZ = -1;
        }
    }

    public static boolean LIZ(Activity activity) {
        LIZIZ();
        boolean z = false;
        if (LIZIZ == null) {
            return false;
        }
        System.currentTimeMillis();
        try {
            for (Object obj : LIZIZ.values()) {
                if (JavaCalls.getField(obj, "activity") == activity) {
                    JavaCalls.setField(obj, "state", null);
                    z = true;
                }
            }
        } catch (RuntimeException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.op.SaveInstanceStateUtils", "flushState", "java/lang/RuntimeException", ProfileManager.VERSION);
        }
        return z;
    }
}
