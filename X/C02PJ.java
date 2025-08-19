package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Constructor;

/* renamed from: X.02PJ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02PJ {
    public static Object LIZ(Class cls, String str) throws SecurityException {
        Object objNewInstance;
        try {
            objNewInstance = Reflect.on(str).create().get();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com.ser24", "cser", "java/lang/Throwable", ProfileManager.VERSION);
            objNewInstance = null;
        }
        if (objNewInstance == null) {
            for (Constructor<?> constructor : cls.getDeclaredConstructors()) {
                try {
                    constructor.setAccessible(true);
                    objNewInstance = constructor.newInstance(new Object[0]);
                    break;
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com.ser24", "cser", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
        if (objNewInstance != null) {
            return objNewInstance;
        }
        throw new RuntimeException(O.C("cannot find service in ", str, "  or cannot create service through ", cls.getSimpleName()));
    }
}
