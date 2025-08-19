package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;

/* renamed from: X.02Pn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C626002Pn {
    public static final Method LIZ;

    static {
        try {
            Class.class.getDeclaredMethod("getDeclaredField", String.class);
            LIZ = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
            Class.class.getDeclaredMethod("getDeclaredConstructor", Class[].class);
            Class.class.getDeclaredMethod("forName", String.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.medialib.uti.TEDoubleReflector", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
